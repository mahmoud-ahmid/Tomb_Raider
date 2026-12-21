package com.rottr.android;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.util.Locale;

/**
 * ملف إعدادات تلقائي وخفيف لأجهزة Snapdragon 685 / Adreno 610 (vivo V40 Lite).
 * يمكن تفعيله أو تعطيله عبر المفتاح PREF_AUTO_PROFILE دون كسر الإعدادات اليدوية.
 */
final class DeviceProfile {
    static final String PREF_AUTO_PROFILE = "auto_sd685_profile";
    static final String PREF_APPLIED_ONCE = "auto_sd685_applied_v2";

    static boolean isSd685OrV40Lite() {
        String model = safe(Build.MODEL);
        String device = safe(Build.DEVICE);
        String hw = safe(Build.HARDWARE);
        String board = safe(Build.BOARD);
        String soc = Build.VERSION.SDK_INT >= 31 ? safe(Build.SOC_MODEL) : "";
        String all = model + " " + device + " " + hw + " " + board + " " + soc;
        return all.contains("sm6225")
                || all.contains("685")
                || all.contains("khaje")
                || all.contains("bengal")
                || all.contains("v40 lite")
                || all.contains("v2409")
                || all.contains("v2424")
                || all.contains("adreno 610");
    }

    private static String safe(String s) {
        return s == null ? "" : s.toLowerCase(Locale.ROOT);
    }

    static boolean isEnabled(SharedPreferences p) {
        return p.getBoolean(PREF_AUTO_PROFILE, true);
    }

    static void setEnabled(SharedPreferences p, boolean on) {
        SharedPreferences.Editor e = p.edit().putBoolean(PREF_AUTO_PROFILE, on);
        if (on) {
            applyLightPreset(e);
            e.putBoolean(PREF_APPLIED_ONCE, true);
        }
        e.apply();
    }

    static void applyIfNeeded(Context ctx, SharedPreferences p) {
        if (!isEnabled(p) || p.getBoolean(PREF_APPLIED_ONCE, false)) return;
        if (!isSd685OrV40Lite()) return;
        SharedPreferences.Editor e = p.edit();
        applyLightPreset(e);
        e.putBoolean(PREF_APPLIED_ONCE, true);
        e.apply();
    }

    private static void applyLightPreset(SharedPreferences.Editor e) {
        e.putString(Launcher.PREF_PRESET, "low");
        e.putString(Launcher.PREF_RES, "360");
        e.putString(Launcher.PREF_AA, "off");
        e.putBoolean(Launcher.PREF_MOTION_BLUR, false);
        e.putBoolean(Launcher.PREF_DOF, false);
        e.putInt(Launcher.PREF_FPS, 30);
        e.putBoolean(Launcher.PREF_WINFG, false);
        e.putString(Launcher.PREF_UPSCALE, "off");
        e.putString(Launcher.PREF_SHARPEN, "default");
    }
}
