package com.sevtinge.cemiuiler.module.hook.systemui.statusbar

import android.content.Context
import android.os.SystemClock
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import com.github.kyuubiran.ezxhelper.ClassUtils.loadClassOrNull
import com.github.kyuubiran.ezxhelper.HookFactory.`-Static`.createHook
import com.github.kyuubiran.ezxhelper.finders.MethodFinder.`-Static`.methodFinder
import com.sevtinge.cemiuiler.module.base.BaseHook
import com.sevtinge.cemiuiler.utils.log.XposedLogUtils
import de.robv.android.xposed.XposedHelpers
import kotlin.math.abs

/**
 * Double tap on the status bar turns the screen off.
 *
 * The hook has to install a touch listener on the status bar view. MIUI may already have one of
 * its own, and calling [View.setOnTouchListener] would silently replace it, so the existing
 * listener is captured first and every event is forwarded to it. Our own logic is wrapped in a
 * try/catch for the same reason: this code runs inside SystemUI, and a crash here takes the whole
 * status bar down with it.
 */
object DoubleTapToSleep : BaseHook() {
    private const val TAG = "DoubleTapToSleep"
    private const val DOUBLE_TAP_TIMEOUT_MS = 250L
    private const val DOUBLE_TAP_SLOP_PX = 100f

    override fun init() {
        val target = "com.android.systemui.statusbar.phone.MiuiPhoneStatusBarView"
        // Vector may invoke handleLoadPackage more than once, sometimes with a classLoader that
        // does not own SystemUI. In that pass the target is absent; skip quietly instead of
        // throwing, which would be logged as a Hook Failed even though another pass succeeded.
        val clazz = loadClassOrNull(target) ?: return
        clazz.methodFinder().firstOrNull {
            name == "onFinishInflate"
        }?.createHook {
            before {
                val view = it.thisObject as ViewGroup
                attachListener(view)
            }
        }
    }

    private fun attachListener(view: ViewGroup) {
        val previous = previousListener(view)

        // Timestamps live in the closure: the listener is re-created only when the status bar view
        // is re-inflated, so there is exactly one state slot per view and no reflection per touch.
        var lastTime = 0L
        var lastX = 0f
        var lastY = 0f

        view.setOnTouchListener { v, event ->
            try {
                if (event.action == MotionEvent.ACTION_DOWN) {
                    val now = System.currentTimeMillis()
                    val isDoubleTap = now - lastTime < DOUBLE_TAP_TIMEOUT_MS &&
                        abs(event.x - lastX) < DOUBLE_TAP_SLOP_PX &&
                        abs(event.y - lastY) < DOUBLE_TAP_SLOP_PX
                    if (isDoubleTap) {
                        // Reset so a triple tap does not count as a second double tap.
                        lastTime = 0L
                        sleep(v.context)
                    } else {
                        lastTime = now
                        lastX = event.x
                        lastY = event.y
                    }
                }
            } catch (t: Throwable) {
                // Never let this feature break normal status bar input.
                XposedLogUtils.logE(TAG, "touch handling failed", t)
            }
            previous?.onTouch(v, event) ?: false
        }
    }

    /**
     * Reads the listener already installed on the view. {@code mOnTouchListener} is a plain field
     * of {@link View}, which is not on the hidden-API blocklist, so a direct reflective read works.
     */
    private fun previousListener(view: View): View.OnTouchListener? = try {
        XposedHelpers.getObjectField(view, "mOnTouchListener") as? View.OnTouchListener
    } catch (t: Throwable) {
        null
    }

    private fun sleep(context: Context) {
        try {
            XposedHelpers.callMethod(
                context.getSystemService(Context.POWER_SERVICE),
                "goToSleep",
                SystemClock.uptimeMillis()
            )
            XposedLogUtils.logI(TAG, "double tap detected, screen off requested")
        } catch (t: Throwable) {
            // PowerManager.goToSleep needs DEVICE_POWER; SystemUI normally holds it, but a locked
            // down ROM can refuse. Report it instead of failing silently.
            XposedLogUtils.logE(TAG, "goToSleep rejected by the system", t)
        }
    }
}
