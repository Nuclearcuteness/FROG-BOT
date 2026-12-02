package p015B6;

import p188W.AbstractC5147m;
import p271f3.AbstractC7166j;
import p359p0.AbstractC10513V;
import p359p0.C10548x;

/* renamed from: B6.r */
/* loaded from: classes3.dex */
public final class C0380r {

    /* renamed from: c */
    public static final C0380r f1298c = new C0380r(3, C10548x.f44721i);

    /* renamed from: a */
    public final long f1299a;

    /* renamed from: b */
    public final int f1300b;

    public C0380r(int i8, long j8) {
        this.f1299a = j8;
        this.f1300b = i8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0380r)) {
            return false;
        }
        C0380r c0380r = (C0380r) obj;
        return C10548x.m17062d(this.f1299a, c0380r.f1299a) && this.f1300b == c0380r.f1300b;
    }

    public final int hashCode() {
        int i8 = C10548x.f44722j;
        return (AbstractC7166j.m12518l(this.f1299a) * 31) + this.f1300b;
    }

    public final String toString() {
        return AbstractC5147m.m8445p("HazeTint(color=", C10548x.m17068j(this.f1299a), ", blendMode=", AbstractC10513V.m16887H(this.f1300b), ")");
    }

    public /* synthetic */ C0380r(long j8) {
        this(3, j8);
    }
}
