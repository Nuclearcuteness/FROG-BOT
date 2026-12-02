package p396t3;

import android.os.Bundle;
import android.os.SystemClock;
import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;

/* renamed from: t3.w1 */
/* loaded from: classes3.dex */
public final class C11124w1 {

    /* renamed from: e */
    public static final String f47361e;

    /* renamed from: f */
    public static final String f47362f;

    /* renamed from: g */
    public static final String f47363g;

    /* renamed from: h */
    public static final String f47364h;

    /* renamed from: a */
    public final int f47365a;

    /* renamed from: b */
    public final Bundle f47366b;

    /* renamed from: c */
    public final long f47367c;

    /* renamed from: d */
    public final C11118u1 f47368d;

    static {
        String str = AbstractC5617G.f22445a;
        f47361e = Integer.toString(0, 36);
        f47362f = Integer.toString(1, 36);
        f47363g = Integer.toString(2, 36);
        f47364h = Integer.toString(3, 36);
    }

    public C11124w1(int i8) {
        this(i8, Bundle.EMPTY);
    }

    /* renamed from: a */
    public static C11124w1 m18392a(Bundle bundle) {
        int i8 = bundle.getInt(f47361e, -1);
        Bundle bundle2 = bundle.getBundle(f47362f);
        long j8 = bundle.getLong(f47363g, SystemClock.elapsedRealtime());
        Bundle bundle3 = bundle.getBundle(f47364h);
        C11118u1 m18371a = bundle3 != null ? C11118u1.m18371a(bundle3) : i8 != 0 ? new C11118u1(i8) : null;
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        return new C11124w1(i8, bundle2, j8, m18371a);
    }

    /* renamed from: b */
    public final Bundle m18393b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f47361e, this.f47365a);
        bundle.putBundle(f47362f, this.f47366b);
        bundle.putLong(f47363g, this.f47367c);
        C11118u1 c11118u1 = this.f47368d;
        if (c11118u1 != null) {
            bundle.putBundle(f47364h, c11118u1.m18372b());
        }
        return bundle;
    }

    public C11124w1(int i8, Bundle bundle) {
        this(i8, bundle, SystemClock.elapsedRealtime(), null);
    }

    public C11124w1(int i8, Bundle bundle, long j8, C11118u1 c11118u1) {
        AbstractC3489c.m6489z(c11118u1 == null || i8 < 0);
        this.f47365a = i8;
        this.f47366b = new Bundle(bundle);
        this.f47367c = j8;
        if (c11118u1 == null && i8 < 0) {
            c11118u1 = new C11118u1(i8);
        }
        this.f47368d = c11118u1;
    }
}
