package p396t3;

import android.os.Bundle;
import p199X1.AbstractC5617G;

/* renamed from: t3.h0 */
/* loaded from: classes3.dex */
public final class C11078h0 {

    /* renamed from: e */
    public static final String f47092e;

    /* renamed from: f */
    public static final String f47093f;

    /* renamed from: g */
    public static final String f47094g;

    /* renamed from: h */
    public static final String f47095h;

    /* renamed from: a */
    public final Bundle f47096a;

    /* renamed from: b */
    public final boolean f47097b;

    /* renamed from: c */
    public final boolean f47098c;

    /* renamed from: d */
    public final boolean f47099d;

    static {
        String str = AbstractC5617G.f22445a;
        f47092e = Integer.toString(0, 36);
        f47093f = Integer.toString(1, 36);
        f47094g = Integer.toString(2, 36);
        f47095h = Integer.toString(3, 36);
    }

    public C11078h0(Bundle bundle, boolean z8, boolean z9, boolean z10) {
        this.f47096a = new Bundle(bundle);
        this.f47097b = z8;
        this.f47098c = z9;
        this.f47099d = z10;
    }

    /* renamed from: a */
    public static C11078h0 m18223a(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(f47092e);
        boolean z8 = bundle.getBoolean(f47093f, false);
        boolean z9 = bundle.getBoolean(f47094g, false);
        boolean z10 = bundle.getBoolean(f47095h, false);
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        return new C11078h0(bundle2, z8, z9, z10);
    }
}
