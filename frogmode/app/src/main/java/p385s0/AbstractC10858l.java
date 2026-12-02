package p385s0;

import android.os.Build;
import java.util.Locale;
import p195W6.AbstractC5444k;

/* renamed from: s0.l */
/* loaded from: classes.dex */
public abstract class AbstractC10858l {

    /* renamed from: a */
    public static final boolean f46243a;

    static {
        String lowerCase = Build.FINGERPRINT.toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        f46243a = lowerCase.equals("robolectric");
    }
}
