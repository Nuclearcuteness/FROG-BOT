package p172U1;

import android.os.Bundle;
import p199X1.AbstractC5617G;

/* renamed from: U1.G */
/* loaded from: classes3.dex */
public final class C4654G {

    /* renamed from: f */
    public static final C4654G f18051f = new C4654G(new C4652F());

    /* renamed from: g */
    public static final String f18052g;

    /* renamed from: h */
    public static final String f18053h;

    /* renamed from: i */
    public static final String f18054i;

    /* renamed from: j */
    public static final String f18055j;

    /* renamed from: k */
    public static final String f18056k;

    /* renamed from: a */
    public final long f18057a;

    /* renamed from: b */
    public final long f18058b;

    /* renamed from: c */
    public final long f18059c;

    /* renamed from: d */
    public final float f18060d;

    /* renamed from: e */
    public final float f18061e;

    static {
        String str = AbstractC5617G.f22445a;
        f18052g = Integer.toString(0, 36);
        f18053h = Integer.toString(1, 36);
        f18054i = Integer.toString(2, 36);
        f18055j = Integer.toString(3, 36);
        f18056k = Integer.toString(4, 36);
    }

    public C4654G(C4652F c4652f) {
        long j8 = c4652f.f18046a;
        long j9 = c4652f.f18047b;
        long j10 = c4652f.f18048c;
        float f8 = c4652f.f18049d;
        float f9 = c4652f.f18050e;
        this.f18057a = j8;
        this.f18058b = j9;
        this.f18059c = j10;
        this.f18060d = f8;
        this.f18061e = f9;
    }

    /* renamed from: b */
    public static C4654G m7694b(Bundle bundle) {
        C4652F c4652f = new C4652F();
        C4654G c4654g = f18051f;
        c4652f.f18046a = bundle.getLong(f18052g, c4654g.f18057a);
        c4652f.f18047b = bundle.getLong(f18053h, c4654g.f18058b);
        c4652f.f18048c = bundle.getLong(f18054i, c4654g.f18059c);
        c4652f.f18049d = bundle.getFloat(f18055j, c4654g.f18060d);
        c4652f.f18050e = bundle.getFloat(f18056k, c4654g.f18061e);
        return new C4654G(c4652f);
    }

    /* renamed from: a */
    public final C4652F m7695a() {
        C4652F c4652f = new C4652F();
        c4652f.f18046a = this.f18057a;
        c4652f.f18047b = this.f18058b;
        c4652f.f18048c = this.f18059c;
        c4652f.f18049d = this.f18060d;
        c4652f.f18050e = this.f18061e;
        return c4652f;
    }

    /* renamed from: c */
    public final Bundle m7696c() {
        Bundle bundle = new Bundle();
        C4654G c4654g = f18051f;
        long j8 = c4654g.f18057a;
        long j9 = this.f18057a;
        if (j9 != j8) {
            bundle.putLong(f18052g, j9);
        }
        long j10 = c4654g.f18058b;
        long j11 = this.f18058b;
        if (j11 != j10) {
            bundle.putLong(f18053h, j11);
        }
        long j12 = c4654g.f18059c;
        long j13 = this.f18059c;
        if (j13 != j12) {
            bundle.putLong(f18054i, j13);
        }
        float f8 = c4654g.f18060d;
        float f9 = this.f18060d;
        if (f9 != f8) {
            bundle.putFloat(f18055j, f9);
        }
        float f10 = c4654g.f18061e;
        float f11 = this.f18061e;
        if (f11 != f10) {
            bundle.putFloat(f18056k, f11);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4654G)) {
            return false;
        }
        C4654G c4654g = (C4654G) obj;
        return this.f18057a == c4654g.f18057a && this.f18058b == c4654g.f18058b && this.f18059c == c4654g.f18059c && this.f18060d == c4654g.f18060d && this.f18061e == c4654g.f18061e;
    }

    public final int hashCode() {
        long j8 = this.f18057a;
        long j9 = this.f18058b;
        int i8 = ((((int) (j8 ^ (j8 >>> 32))) * 31) + ((int) (j9 ^ (j9 >>> 32)))) * 31;
        long j10 = this.f18059c;
        int i9 = (i8 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        float f8 = this.f18060d;
        int floatToIntBits = (i9 + (f8 != 0.0f ? Float.floatToIntBits(f8) : 0)) * 31;
        float f9 = this.f18061e;
        return floatToIntBits + (f9 != 0.0f ? Float.floatToIntBits(f9) : 0);
    }
}
