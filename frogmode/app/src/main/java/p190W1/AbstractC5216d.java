package p190W1;

import android.os.Bundle;
import android.text.Spanned;
import p199X1.AbstractC5617G;

/* renamed from: W1.d */
/* loaded from: classes3.dex */
public abstract class AbstractC5216d {

    /* renamed from: a */
    public static final String f21025a;

    /* renamed from: b */
    public static final String f21026b;

    /* renamed from: c */
    public static final String f21027c;

    /* renamed from: d */
    public static final String f21028d;

    /* renamed from: e */
    public static final String f21029e;

    static {
        String str = AbstractC5617G.f22445a;
        f21025a = Integer.toString(0, 36);
        f21026b = Integer.toString(1, 36);
        f21027c = Integer.toString(2, 36);
        f21028d = Integer.toString(3, 36);
        f21029e = Integer.toString(4, 36);
    }

    /* renamed from: a */
    public static Bundle m8699a(Spanned spanned, Object obj, int i8, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt(f21025a, spanned.getSpanStart(obj));
        bundle2.putInt(f21026b, spanned.getSpanEnd(obj));
        bundle2.putInt(f21027c, spanned.getSpanFlags(obj));
        bundle2.putInt(f21028d, i8);
        if (bundle != null) {
            bundle2.putBundle(f21029e, bundle);
        }
        return bundle2;
    }
}
