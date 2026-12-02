package p180V0;

import p050F6.AbstractC1148q;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;

/* renamed from: V0.t */
/* loaded from: classes.dex */
public final class C4871t implements Comparable {

    /* renamed from: n */
    public static final C4871t f19467n;

    /* renamed from: o */
    public static final C4871t f19468o;

    /* renamed from: p */
    public static final C4871t f19469p;

    /* renamed from: q */
    public static final C4871t f19470q;

    /* renamed from: r */
    public static final C4871t f19471r;

    /* renamed from: s */
    public static final C4871t f19472s;

    /* renamed from: t */
    public static final C4871t f19473t;

    /* renamed from: u */
    public static final C4871t f19474u;

    /* renamed from: v */
    public static final C4871t f19475v;

    /* renamed from: w */
    public static final C4871t f19476w;

    /* renamed from: m */
    public final int f19477m;

    static {
        C4871t c4871t = new C4871t(100);
        C4871t c4871t2 = new C4871t(200);
        C4871t c4871t3 = new C4871t(300);
        C4871t c4871t4 = new C4871t(400);
        f19467n = c4871t4;
        C4871t c4871t5 = new C4871t(500);
        f19468o = c4871t5;
        C4871t c4871t6 = new C4871t(600);
        f19469p = c4871t6;
        C4871t c4871t7 = new C4871t(700);
        f19470q = c4871t7;
        C4871t c4871t8 = new C4871t(800);
        f19471r = c4871t8;
        C4871t c4871t9 = new C4871t(900);
        f19472s = c4871t4;
        f19473t = c4871t5;
        f19474u = c4871t6;
        f19475v = c4871t7;
        f19476w = c4871t9;
        AbstractC1148q.m2345h0(c4871t, c4871t2, c4871t3, c4871t4, c4871t5, c4871t6, c4871t7, c4871t8, c4871t9);
    }

    public C4871t(int i8) {
        this.f19477m = i8;
        if (1 > i8 || i8 >= 1001) {
            throw new IllegalArgumentException(AbstractC10303E.m16467u(i8, "Font weight can be in range [1, 1000]. Current value: ").toString());
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(C4871t c4871t) {
        return AbstractC5444k.m9029i(this.f19477m, c4871t.f19477m);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4871t) {
            return this.f19477m == ((C4871t) obj).f19477m;
        }
        return false;
    }

    public final int hashCode() {
        return this.f19477m;
    }

    public final String toString() {
        return AbstractC5147m.m8446q(new StringBuilder("FontWeight(weight="), this.f19477m, ')');
    }
}
