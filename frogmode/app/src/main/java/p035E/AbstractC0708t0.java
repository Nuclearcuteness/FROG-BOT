package p035E;

import android.os.Build;
import java.util.Locale;
import p195W6.AbstractC5444k;

/* renamed from: E.t0 */
/* loaded from: classes.dex */
public abstract class AbstractC0708t0 {

    /* renamed from: a */
    public static final C0659P f2490a;

    static {
        String lowerCase = Build.FINGERPRINT.toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        f2490a = lowerCase.equals("robolectric") ? new C0659P() : null;
    }
}
