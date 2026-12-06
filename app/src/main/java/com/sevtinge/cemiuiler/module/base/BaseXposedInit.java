package com.sevtinge.cemiuiler.module.base;

import static com.sevtinge.cemiuiler.utils.log.AndroidLogUtils.LogD;

import com.sevtinge.cemiuiler.BuildConfig;
import com.sevtinge.cemiuiler.module.app.AiAsst;
import com.sevtinge.cemiuiler.module.app.Aod;
import com.sevtinge.cemiuiler.module.app.Barrage;
import com.sevtinge.cemiuiler.module.app.Browser;
import com.sevtinge.cemiuiler.module.app.Camera;
import com.sevtinge.cemiuiler.module.app.Clock;
import com.sevtinge.cemiuiler.module.app.ContentExtension;
import com.sevtinge.cemiuiler.module.app.Creation;
import com.sevtinge.cemiuiler.module.app.Downloads;
import com.sevtinge.cemiuiler.module.app.ExternalStorage;
import com.sevtinge.cemiuiler.module.app.FileExplorer;
import com.sevtinge.cemiuiler.module.app.Gallery;
import com.sevtinge.cemiuiler.module.app.GuardProvider;
import com.sevtinge.cemiuiler.module.app.Home;
import com.sevtinge.cemiuiler.module.app.InCallUi;
import com.sevtinge.cemiuiler.module.app.Joyose;
import com.sevtinge.cemiuiler.module.app.Lbe;
import com.sevtinge.cemiuiler.module.app.Market;
import com.sevtinge.cemiuiler.module.app.MediaEditor;
import com.sevtinge.cemiuiler.module.app.MiLink;
import com.sevtinge.cemiuiler.module.app.MiSettings;
import com.sevtinge.cemiuiler.module.app.MiShare;
import com.sevtinge.cemiuiler.module.app.MiWallpaper;
import com.sevtinge.cemiuiler.module.app.Mms;
import com.sevtinge.cemiuiler.module.app.Mtb;
import com.sevtinge.cemiuiler.module.app.Music;
import com.sevtinge.cemiuiler.module.app.NetworkBoost;
import com.sevtinge.cemiuiler.module.app.Nfc;
import com.sevtinge.cemiuiler.module.app.Notes;
import com.sevtinge.cemiuiler.module.app.PackageInstaller;
import com.sevtinge.cemiuiler.module.app.PersonalAssistant;
import com.sevtinge.cemiuiler.module.app.Phone;
import com.sevtinge.cemiuiler.module.app.PowerKeeper;
import com.sevtinge.cemiuiler.module.app.Scanner;
import com.sevtinge.cemiuiler.module.app.ScreenRecorder;
import com.sevtinge.cemiuiler.module.app.ScreenShot;
import com.sevtinge.cemiuiler.module.app.SecurityCenter;
import com.sevtinge.cemiuiler.module.app.Settings;
import com.sevtinge.cemiuiler.module.app.SystemFramework;
import com.sevtinge.cemiuiler.module.app.SystemSettings;
import com.sevtinge.cemiuiler.module.app.SystemUI;
import com.sevtinge.cemiuiler.module.app.ThemeManager;
import com.sevtinge.cemiuiler.module.app.TsmClient;
import com.sevtinge.cemiuiler.module.app.Updater;
import com.sevtinge.cemiuiler.module.app.Various;
import com.sevtinge.cemiuiler.module.app.VoiceAssist;
import com.sevtinge.cemiuiler.module.app.Weather;
import com.sevtinge.cemiuiler.module.hook.thememanager.ThemeCrackNew;
import com.sevtinge.cemiuiler.utils.Helpers;
import com.sevtinge.cemiuiler.utils.PrefsMap;
import com.sevtinge.cemiuiler.utils.PrefsUtils;
import com.sevtinge.cemiuiler.utils.ResourcesHook;
import com.sevtinge.cemiuiler.utils.ShellUtils;
import com.sevtinge.cemiuiler.utils.log.XposedLogUtils;

import java.io.File;
import java.util.Map;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.IXposedHookZygoteInit;
import de.robv.android.xposed.XSharedPreferences;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage.LoadPackageParam;

public abstract class BaseXposedInit implements IXposedHookLoadPackage, IXposedHookZygoteInit {

    public static ResourcesHook mResHook;
    public static String mModulePath = null;
    public static PrefsMap<String, Object> mPrefsMap = new PrefsMap<>();

    public final SystemFramework mSystemFramework = new SystemFramework();
    public final SystemUI mSystemUI = new SystemUI();
    public final Home mHome = new Home();
    public final ScreenShot mScreenShot = new ScreenShot();

    public final ScreenRecorder mScreenRecorder = new ScreenRecorder();
    public final SecurityCenter mSecurityCenter = new SecurityCenter();
    public final SystemSettings mSystemSettings = new SystemSettings();
    public final Settings mSettings = new Settings();
    public final PersonalAssistant mPersonalAssistant = new PersonalAssistant();
    public final ThemeManager mThemeManager = new ThemeManager();
    public final Updater mUpdater = new Updater();
    public final Market mMarket = new Market();
    public final MediaEditor mMediaEditor = new MediaEditor();
    public final PackageInstaller mPackageInstaller = new PackageInstaller();
    public final PowerKeeper mPowerKeeper = new PowerKeeper();
    public final MiSettings mMiSettings = new MiSettings();
    public final Joyose mJoyose = new Joyose();
    public final Various mVarious = new Various();
    public final Weather mWeather = new Weather();
    public final Clock mClock = new Clock();
    public final FileExplorer mFileExplorer = new FileExplorer();
    public final Music mMusic = new Music();
    public final Gallery mGallery = new Gallery();
    public final AiAsst mAiAsst = new AiAsst();
    public final Scanner mScanner = new Scanner();
    public final MiShare mMiShare = new MiShare();
    public final MiLink mMiLink = new MiLink();
    public final GuardProvider mGuardProvider = new GuardProvider();
    public final Lbe mLbe = new Lbe();
    public final InCallUi mInCallUi = new InCallUi();
    public final TsmClient mTsmClient = new TsmClient();
    public final ContentExtension mContentExtension = new ContentExtension();
    public final VoiceAssist mVoiceAssist = new VoiceAssist();
    public final Mms mMms = new Mms();
    public final ExternalStorage mExternalStorage = new ExternalStorage();
    public final Camera mCamera = new Camera();
    public final Browser mBrowser = new Browser();
    public final Mtb mMtb = new Mtb();
    public final Phone mPhone = new Phone();
    public final MiWallpaper mMiWallpaper = new MiWallpaper();
    public final Downloads mDownloads = new Downloads();
    public final Aod mAod = new Aod();
    public final Barrage mBarrage = new Barrage();
    public final Notes mNotes = new Notes();
    public final NetworkBoost networkBoost = new NetworkBoost();
    public final Creation mCreation = new Creation();
    public final Nfc mNfc = new Nfc();

    @Override
    public void initZygote(StartupParam startupParam) throws Throwable {
        setXSharedPrefs();
        mResHook = new ResourcesHook();
        mModulePath = startupParam.modulePath;
    }

    /**
     * Populates {@link #mPrefsMap}. Two independent channels are tried in order:
     *
     * <ol>
     *   <li>{@code XSharedPreferences} - fast, and the normal path under LSPosed whose file
     *       service can cross SELinux boundaries.</li>
     *   <li>The module's own exported ContentProvider - a binder call, so it works even when the
     *       framework's file service is a plain local accessor (Vector) and the calling process
     *       has no permission on the module's private directory.</li>
     * </ol>
     *
     * Both are logged unconditionally: the old failure path was reported through
     * {@code logE}, but the success paths were silent, which made a broken preference channel
     * look identical to a broken hook.
     */
    public void setXSharedPrefs() {
        if (mPrefsMap.size() != 0) {
            logDetail("prefs already populated, " + mPrefsMap.size() + " keys, skipping reload");
            return;
        }

        final String scope = "[UID" + android.os.Process.myUid() + "][" + currentProcessName() + "]";
        logDetail(scope + " prefs init: start");

        // ---- Channel 1: XSharedPreferences ----
        // Expected to fail on Vector, whose file service is a plain local accessor. Kept as the
        // primary path because LSPosed serves it properly and it costs nothing to try.
        try {
            XSharedPreferences mXSharedPreferences =
                new XSharedPreferences(Helpers.mAppModulePkg, PrefsUtils.mPrefsName);
            mXSharedPreferences.makeWorldReadable();

            Map<String, ?> allPrefs = mXSharedPreferences.getAll();
            String via = "packageName";
            if (allPrefs == null || allPrefs.size() == 0) {
                mXSharedPreferences = new XSharedPreferences(new File(PrefsUtils.mPrefsFile));
                mXSharedPreferences.makeWorldReadable();
                allPrefs = mXSharedPreferences.getAll();
                via = "file:" + PrefsUtils.mPrefsFile;
            }
            if (allPrefs != null && allPrefs.size() > 0) {
                mPrefsMap.putAll(allPrefs);
                logDetail(scope + " prefs channel1 OK via " + via + " -> " + allPrefs.size() + " keys");
            } else {
                logDetail(scope + " prefs channel1 EMPTY via " + via);
            }
        } catch (Throwable t) {
            logDetail(scope + " prefs channel1 THREW " + t);
        }

        // ---- Channel 2: module's exported ContentProvider ----
        if (mPrefsMap.size() == 0) {
            loadPrefsFromProvider(scope);
        }

        if (mPrefsMap.size() == 0) {
            XposedLogUtils.logE(
                "[UID" + android.os.Process.myUid() + "]",
                "Cannot read module's SharedPreferences, some mods might not work!"
            );
            logRaw(scope + " prefs init: FAILED, every feature switch will read as default");
        } else {
            logDetail(scope + " prefs init: ready, " + mPrefsMap.size() + " keys");
        }
    }

    /**
     * Rebuilds the whole preference map over binder. The provider side answers {@code /dump} with
     * three columns (key, type, value) so the entire file arrives in a single transaction instead
     * of one round trip per key.
     */
    private void loadPrefsFromProvider(String scope) {
        long start = System.currentTimeMillis();
        try {
            Class<?> atClass = Class.forName("android.app.ActivityThread");
            Object activityThread = null;
            try {
                java.lang.reflect.Method m = atClass.getDeclaredMethod("currentActivityThread");
                m.setAccessible(true);
                activityThread = m.invoke(null);
            } catch (Throwable ignored) {
            }
            if (activityThread == null) {
                // Normal during initZygote: this channel is meant for per-process use.
                logDetail(scope + " prefs channel2 SKIP: no ActivityThread in this process yet");
                return;
            }

            android.content.Context context = null;
            for (String name : new String[]{"getSystemContext", "getSystemUiContext"}) {
                try {
                    java.lang.reflect.Method m = atClass.getDeclaredMethod(name);
                    m.setAccessible(true);
                    context = (android.content.Context) m.invoke(activityThread);
                } catch (Throwable ignored) {
                }
                if (context != null) {
                    logDetail(scope + " prefs channel2 context via " + name);
                    break;
                }
            }
            if (context == null) {
                logDetail(scope + " prefs channel2 SKIP: no system context");
                return;
            }

            android.net.Uri uri =
                android.net.Uri.parse("content://"
                    + com.sevtinge.cemiuiler.provider.SharedPrefsProvider.AUTHORITY + "/dump");
            android.database.Cursor c =
                context.getContentResolver().query(uri, null, null, null, null);
            if (c == null) {
                logRaw(scope + " prefs channel2 FAIL: provider returned null for " + uri);
                return;
            }

            int loaded = 0;
            int skipped = 0;
            try {
                int ki = c.getColumnIndex("key");
                int ti = c.getColumnIndex("type");
                int vi = c.getColumnIndex("value");
                if (ki < 0 || ti < 0 || vi < 0) {
                    logRaw(scope + " prefs channel2 FAIL: unexpected columns "
                        + java.util.Arrays.toString(c.getColumnNames()));
                    return;
                }
                while (c.moveToNext()) {
                    String key = c.getString(ki);
                    String type = c.getString(ti);
                    String value = c.getString(vi);
                    if (key == null || type == null) {
                        skipped++;
                        continue;
                    }
                    try {
                        switch (type) {
                            case "boolean" -> mPrefsMap.put(key, Boolean.parseBoolean(value));
                            case "int" -> mPrefsMap.put(key, Integer.valueOf(value));
                            case "long" -> mPrefsMap.put(key, Long.valueOf(value));
                            case "float" -> mPrefsMap.put(key, Float.valueOf(value));
                            case "string" -> mPrefsMap.put(key, value == null ? "" : value);
                            case "stringset" -> {
                                java.util.Set<String> set = new java.util.LinkedHashSet<>();
                                if (value != null && !value.isEmpty()) {
                                    for (String item : value.split("\u0000")) set.add(item);
                                }
                                mPrefsMap.put(key, set);
                            }
                            default -> {
                                skipped++;
                                continue;
                            }
                        }
                        loaded++;
                    } catch (Throwable badValue) {
                        skipped++;
                    }
                }
            } finally {
                c.close();
            }
            logDetail(scope + " prefs channel2 OK -> " + loaded + " keys"
                + (skipped > 0 ? ", skipped " + skipped : "")
                + " in " + (System.currentTimeMillis() - start) + "ms");
            // Full key list, only for troubleshooting: it is the one thing that distinguishes
            // "switch never saved" from "saved under a different name".
            if (!mPrefsMap.getBoolean("settings_disable_detailed_log")) {
                logDetail(scope + " prefs keys[" + mPrefsMap.size() + "] = " + summarizeKeys());
            }
        } catch (Throwable t) {
            logRaw(scope + " prefs channel2 THREW " + t);
        }
    }

    /**
     * Flat list of the keys actually received, with their values for primitive types. Long values
     * are clipped so a single line stays readable in the manager UI.
     */
    private static String summarizeKeys() {
        StringBuilder sb = new StringBuilder();
        for (java.util.Map.Entry<String, ?> e : new java.util.TreeMap<>(mPrefsMap).entrySet()) {
            if (sb.length() > 1500) {
                sb.append("...");
                break;
            }
            if (sb.length() > 0) sb.append(", ");
            sb.append(e.getKey());
            Object v = e.getValue();
            if (v instanceof Boolean || v instanceof Integer || v instanceof Long) {
                sb.append('=').append(v);
            }
        }
        return sb.toString();
    }

    /** Current process name, used purely to make the log lines identifiable. */
    private static String currentProcessName() {
        try {
            Class<?> atClass = Class.forName("android.app.ActivityThread");
            java.lang.reflect.Method m = atClass.getDeclaredMethod("currentProcessName");
            m.setAccessible(true);
            Object value = m.invoke(null);
            if (value != null) return value.toString();
        } catch (Throwable ignored) {
        }
        return "?";
    }

    /**
     * Diagnostics must survive both release builds and the user-facing "disable detailed log"
     * switch, otherwise a preference-channel failure is invisible. Prefixed so it is easy to grep.
     */
    /**
     * Always printed, once per process. This is the only line that proves the module reached a
     * given process, so it must not depend on the user-facing "disable detailed log" switch.
     */
    private static void logRaw(String msg) {
        try {
            de.robv.android.xposed.XposedBridge.log("[Cemiuiler][D]: " + msg);
        } catch (Throwable ignored) {
        }
    }

    /** Step-by-step trace, suppressed once the user turns detailed logging off. */
    private static void logDetail(String msg) {
        try {
            if (!mPrefsMap.getBoolean("settings_disable_detailed_log")) {
                de.robv.android.xposed.XposedBridge.log("[Cemiuiler][D]: " + msg);
            }
        } catch (Throwable ignored) {
        }
    }

    public void init(LoadPackageParam lpparam) {
        String packageName = lpparam.packageName;
        switch (packageName) {
            case "android" -> {
                mSystemFramework.init(lpparam);
                mVarious.init(lpparam);
            }
            case "com.android.systemui" -> {
                if (isSystemUIModuleEnable()) {
                    mSystemUI.init(lpparam);
                    mVarious.init(lpparam);
                }
            }
            case "com.miui.home" -> {
                if (isHomeModuleEnable()) {
                    mHome.init(lpparam);
                    mVarious.init(lpparam);
                }
            }
            case "com.miui.securitycenter" -> {
                if (isSecurityCenterModuleEnable()) {
                    mSecurityCenter.init(lpparam);
                    mVarious.init(lpparam);
                }
            }
            case "com.android.settings" -> {
                mSystemSettings.init(lpparam);
                mSettings.init(lpparam);
                mVarious.init(lpparam);
            }
            case "com.miui.personalassistant" -> {
                mPersonalAssistant.init(lpparam);
                mVarious.init(lpparam);
            }
            case "com.android.thememanager" -> {
                new ThemeCrackNew().init(lpparam);
                mThemeManager.init(lpparam);
                mVarious.init(lpparam);
            }
            case "com.android.browser" -> {
                mBrowser.init(lpparam);
                mVarious.init(lpparam);
            }
            case "com.android.nfc" -> {
                mNfc.init(lpparam);
                mVarious.init(lpparam);
            }
            case "com.android.updater" -> {
                mUpdater.init(lpparam);
                mVarious.init(lpparam);
            }
            case "com.xiaomi.market" -> mMarket.init(lpparam);

            case "com.miui.packageinstaller" -> {
                mPackageInstaller.init(lpparam);
                mVarious.init(lpparam);
            }
            case "com.miui.powerkeeper" -> mPowerKeeper.init(lpparam);

            case "com.xiaomi.misettings" -> {
                mMiSettings.init(lpparam);
                mVarious.init(lpparam);
            }
            case "com.xiaomi.joyose" -> mJoyose.init(lpparam);

            case "com.miui.screenshot" -> mScreenShot.init(lpparam);

            case "com.miui.screenrecorder" -> {
                mScreenRecorder.init(lpparam);
                mVarious.init(lpparam);
            }
            case "com.miui.mediaeditor" -> mMediaEditor.init(lpparam);

            case "com.miui.miwallpaper" -> {
                mMiWallpaper.init(lpparam);
                mVarious.init(lpparam);
            }
            case "com.miui.weather2" -> {
                mWeather.init(lpparam);
                mVarious.init(lpparam);
            }
            case "com.android.deskclock" -> {
                mClock.init(lpparam);
                mVarious.init(lpparam);
            }
            case "com.miui.player" -> mMusic.init(lpparam);

            case "com.miui.gallery" -> {
                mGallery.init(lpparam);
                mVarious.init(lpparam);
            }
            case "com.miui.aod" -> {
                mAod.init(lpparam);
                mVarious.init(lpparam);
            }
            case "com.xiaomi.barrage" -> mBarrage.init(lpparam);

            case "com.xiaomi.aiasst.vision" -> {
                mAiAsst.init(lpparam);
                mVarious.init(lpparam);
            }
            case "com.xiaomi.scanner" -> {
                mScanner.init(lpparam);
                mVarious.init(lpparam);
            }
            case "com.miui.mishare.connectivity" -> {
                mMiShare.init(lpparam);
                mVarious.init(lpparam);
            }
            case "com.milink.service" -> mMiLink.init(lpparam);

            case "com.miui.guardprovider" -> mGuardProvider.init(lpparam);

            case "com.lbe.security.miui" -> {
                mLbe.init(lpparam);
                mVarious.init(lpparam);
            }
            case "com.android.incallui" -> {
                mInCallUi.init(lpparam);
                mVarious.init(lpparam);
            }
            case "com.miui.notes" -> {
                mNotes.init(lpparam);
                mVarious.init(lpparam);
            }
            case "com.miui.tsmclient" -> {
                mTsmClient.init(lpparam);
                mVarious.init(lpparam);
            }
            case "com.miui.contentextension" -> {
                mContentExtension.init(lpparam);
                mVarious.init(lpparam);
            }
            case "com.miui.voiceassist" -> {
                mVoiceAssist.init(lpparam);
                mVarious.init(lpparam);
            }
            case "com.android.mms" -> {
                mMms.init(lpparam);
                mVarious.init(lpparam);
            }
            case "com.android.fileexplorer" -> {
                mFileExplorer.init(lpparam);
                mVarious.init(lpparam);
            }
            case "com.android.phone" -> mPhone.init(lpparam);

            case "com.xiaomi.mtb" -> mMtb.init(lpparam);

            case "com.android.externalstorage" -> {
                mExternalStorage.init(lpparam);
                mVarious.init(lpparam);
            }
            case "com.android.camera" -> {
                mCamera.init(lpparam);
                mVarious.init(lpparam);
            }
            case "com.android.providers.downloads" -> mDownloads.init(lpparam);

            case "com.miui.creation" -> {
                mCreation.init(lpparam);
                mVarious.init(lpparam);
            }
            case "com.xiaomi.NetworkBoost" -> networkBoost.init(lpparam);
            case BuildConfig.APPLICATION_ID -> {
                ModuleActiveHook(lpparam);
                XSharedPreferences mXSharedPreferences = new XSharedPreferences(Helpers.mAppModulePkg, PrefsUtils.mPrefsName);
                String sharedPreferencePath = mXSharedPreferences.getFile().getPath();
                sharedPreferencePath = sharedPreferencePath.replace("/com.sevtinge.cemiuiler/cemiuiler_prefs.xml", "");
                XposedLogUtils.logD(sharedPreferencePath);
                File folder = new File(sharedPreferencePath+"/com.sevtinge.hyperceiler");
                if (folder.exists() && folder.isDirectory()) {
                    ShellUtils.execCommand("dd if="+sharedPreferencePath+"/com.sevtinge.cemiuiler/cemiuiler_prefs.xml of="+sharedPreferencePath+"/com.sevtinge.hyperceiler/hyperceiler_prefs.xml", true, false);
                } else {
                    ShellUtils.execCommand("mkdir "+sharedPreferencePath+"/com.sevtinge.hyperceiler", true, false);

                }
                ShellUtils.execCommand("dd if="+sharedPreferencePath+"/com.sevtinge.cemiuiler/cemiuiler_prefs.xml of="+sharedPreferencePath+"/com.sevtinge.hyperceiler/hyperceiler_prefs.xml", true, false);
            }
            default -> mVarious.init(lpparam);
        }
    }

    public void ModuleActiveHook(LoadPackageParam lpparam) {
        Class<?> mHelpers = XposedHelpers.findClassIfExists(Helpers.mAppModulePkg + ".utils.Helpers", lpparam.classLoader);

        XposedHelpers.setStaticBooleanField(mHelpers, "isModuleActive", true);
        XposedHelpers.setStaticIntField(mHelpers, "XposedVersion", XposedBridge.getXposedVersion());
    }


    public boolean isSafeModeEnable(String key) {
        return !mPrefsMap.getBoolean(key);
    }

    public boolean isSystemUIModuleEnable() {
        return isSafeModeEnable("system_ui_safe_mode_enable");
    }

    public boolean isHomeModuleEnable() {
        return isSafeModeEnable("home_safe_mode_enable");
    }

    public boolean isSecurityCenterModuleEnable() {
        return isSafeModeEnable("security_center_safe_mode_enable");
    }

}
