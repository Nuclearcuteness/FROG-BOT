package p303j;

import android.os.PowerManager;
import java.util.Locale;

/* renamed from: j.m */
/* loaded from: classes3.dex */
public abstract class AbstractC8869m {
    /* renamed from: a */
    public static boolean m14706a(PowerManager powerManager) {
        return powerManager.isPowerSaveMode();
    }

    /* renamed from: b */
    public static String m14707b(Locale locale) {
        return locale.toLanguageTag();
    }
}
