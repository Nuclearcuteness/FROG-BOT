package p396t3;

import android.os.Bundle;
import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;
import p304j$.util.Objects;

/* renamed from: t3.u1 */
/* loaded from: classes3.dex */
public final class C11118u1 {

    /* renamed from: d */
    public static final String f47320d;

    /* renamed from: e */
    public static final String f47321e;

    /* renamed from: f */
    public static final String f47322f;

    /* renamed from: a */
    public final int f47323a;

    /* renamed from: b */
    public final String f47324b;

    /* renamed from: c */
    public final Bundle f47325c;

    static {
        String str = AbstractC5617G.f22445a;
        f47320d = Integer.toString(0, 36);
        f47321e = Integer.toString(1, 36);
        f47322f = Integer.toString(2, 36);
    }

    public C11118u1(int i8) {
        this("no error message provided", i8, Bundle.EMPTY);
    }

    /* renamed from: a */
    public static C11118u1 m18371a(Bundle bundle) {
        int i8 = bundle.getInt(f47320d, 1000);
        String string = bundle.getString(f47321e, "");
        Bundle bundle2 = bundle.getBundle(f47322f);
        if (bundle2 == null) {
            bundle2 = Bundle.EMPTY;
        }
        return new C11118u1(string, i8, bundle2);
    }

    /* renamed from: b */
    public final Bundle m18372b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f47320d, this.f47323a);
        bundle.putString(f47321e, this.f47324b);
        Bundle bundle2 = this.f47325c;
        if (!bundle2.isEmpty()) {
            bundle.putBundle(f47322f, bundle2);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11118u1)) {
            return false;
        }
        C11118u1 c11118u1 = (C11118u1) obj;
        return this.f47323a == c11118u1.f47323a && Objects.equals(this.f47324b, c11118u1.f47324b);
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f47323a), this.f47324b);
    }

    public C11118u1(String str, int i8, Bundle bundle) {
        boolean z8 = true;
        if (i8 >= 0 && i8 != 1) {
            z8 = false;
        }
        AbstractC3489c.m6489z(z8);
        this.f47323a = i8;
        this.f47324b = str;
        this.f47325c = bundle;
    }
}
