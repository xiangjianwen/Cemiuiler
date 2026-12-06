package com.sevtinge.cemiuiler

import com.github.kyuubiran.ezxhelper.EzXHelper
import com.sevtinge.cemiuiler.module.app.SystemFrameworkForCorePatch
import com.sevtinge.cemiuiler.module.base.BaseXposedInit
import com.sevtinge.cemiuiler.module.hook.home.title.EnableIconMonetColor
import com.sevtinge.cemiuiler.module.hook.securitycenter.SidebarLineCustom
import com.sevtinge.cemiuiler.module.hook.settings.VolumeSeparateControlForSettings
import com.sevtinge.cemiuiler.module.hook.systemframework.*
import com.sevtinge.cemiuiler.module.hook.systemui.navigation.HandleLineCustom
import com.sevtinge.cemiuiler.module.hook.tsmclient.AutoNfc
import com.sevtinge.cemiuiler.utils.log.XposedLogUtils
import de.robv.android.xposed.IXposedHookInitPackageResources
import de.robv.android.xposed.IXposedHookZygoteInit
import de.robv.android.xposed.callbacks.XC_InitPackageResources
import de.robv.android.xposed.callbacks.XC_LoadPackage.LoadPackageParam

private const val TAG = "Cemiuiler"

class XposedInit : BaseXposedInit(), IXposedHookInitPackageResources {
    @Throws(Throwable::class)
    override fun initZygote(startupParam: IXposedHookZygoteInit.StartupParam?) {
        // Printed before anything else so a log always identifies which APK is actually installed
        // and which framework bootstrap is in use.
        de.robv.android.xposed.XposedBridge.log(
            "[Cemiuiler]: boot ${BuildConfig.VERSION_NAME}(${BuildConfig.VERSION_CODE})" +
                " stamp=${BuildConfig.BUILD_STAMP}" +
                " sdk=${android.os.Build.VERSION.SDK_INT}" +
                " pid=${android.os.Process.myPid()}" +
                " path=${startupParam?.modulePath}"
        )
        super.initZygote(startupParam)
        if (mPrefsMap.getBoolean("system_framework_allow_uninstall")) AllowUninstall().initZygote(startupParam)
        if (mPrefsMap.getBoolean("system_framework_screen_all_rotations")) ScreenRotation.initRes()
        if (mPrefsMap.getBoolean("system_framework_clean_share_menu")) CleanShareMenu.initRes()
        if (mPrefsMap.getBoolean("system_framework_clean_open_menu")) CleanOpenMenu.initRes()
        if (mPrefsMap.getBoolean("system_framework_volume_separate_control")) VolumeSeparateControlForSettings.initRes()
        // if (mPrefsMap.getBoolean("various_theme_crack")) ThemeCrack.initRes()
        if (startupParam != null) {
            // Probe for the class instead of trusting Build.VERSION.SDK_INT. In Vector's legacy
            // bootstrap the SDK field has been observed to read 0, which silently defeated the
            // version guard and let HookUtils log a spurious "is NOT found" error on Android 11.
            if (blurDrawableExists()) {
                BackgroundBlurDrawable().initZygote(startupParam)
            } else {
                // Expected on Android 11: the blur drawable only exists since Android 12.
                // Reported at detail level so it does not look like a failure on every boot.
                XposedLogUtils.logI(TAG, "blur drawable absent on this ROM, blur hook skipped")
            }
            SystemFrameworkForCorePatch().initZygote(startupParam)
        }
    }

    /** True when the ROM actually ships the Android 12+ blur drawable class. */
    private fun blurDrawableExists(): Boolean = try {
        Class.forName(
            "com.android.internal.graphics.drawable.BackgroundBlurDrawable",
            false,
            XposedInit::class.java.classLoader
        )
        true
    } catch (t: Throwable) {
        false
    }

    @Throws(Throwable::class)
    override fun handleLoadPackage(lpparam: LoadPackageParam) {
        // Init EzXHelper
        EzXHelper.apply {
            initHandleLoadPackage(lpparam)
            setLogTag(TAG)
            setToastTag(TAG)
        }

        // Vector's legacy bridge can run initZygote in a process that has no usable file service,
        // which leaves the preference map empty and silently turns every switch into its default.
        // Retry here, before any feature flag is read.
        if (mPrefsMap.size == 0) {
            setXSharedPrefs()
        }

        // One line per process. This is the only reliable proof that the module reached a given
        // process, so it stays independent of the "disable detailed log" switch. appInfo.uid is
        // the target package's uid; Process.myUid() reports the host process, which is misleading
        // when the framework loads packages parasitically.
        val targetUid = try {
            lpparam.appInfo?.uid ?: -1
        } catch (t: Throwable) {
            -1
        }
        de.robv.android.xposed.XposedBridge.log(
            "[Cemiuiler][D]: handleLoadPackage pkg=${lpparam.packageName}" +
                " proc=${lpparam.processName} uid=$targetUid prefs=${mPrefsMap.size}"
        )

        init(lpparam)
        SystemFrameworkForCorePatch().handleLoadPackage(lpparam)
    }

    override fun handleInitPackageResources(resparam: XC_InitPackageResources.InitPackageResourcesParam) {
        when (resparam.packageName) {
            "com.miui.tsmclient" ->
                if (mPrefsMap.getBoolean("tsmclient_auto_nfc")) {
                    AutoNfc.initResource(resparam)
                }

            "com.miui.home" ->
                if (mPrefsMap.getBoolean("home_other_icon_monet_color")) {
                    EnableIconMonetColor.initResource(resparam)
                }

            "com.miui.securitycenter" ->
                if (mPrefsMap.getBoolean("security_center_sidebar_line_color")) {
                    SidebarLineCustom.initResource(resparam)
                }

            "com.android.systemui" ->
                if (mPrefsMap.getBoolean("system_ui_navigation_handle_custom")) {
                    HandleLineCustom.initResource(resparam)
                }

        }
    }
}
