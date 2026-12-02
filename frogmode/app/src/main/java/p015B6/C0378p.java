package p015B6;

import java.util.List;
import p050F6.AbstractC1148q;
import p050F6.C1157z;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p244c1.C6450e;
import p271f3.AbstractC7166j;
import p349o.AbstractC10303E;
import p359p0.C10548x;
import p395t2.AbstractC10980c;

/* renamed from: B6.p */
/* loaded from: classes3.dex */
public final class C0378p {

    /* renamed from: f */
    public static final C0378p f1291f = new C0378p(C10548x.f44721i, C1157z.f3959m, Float.NaN, -1.0f, C0380r.f1298c);

    /* renamed from: a */
    public final long f1292a;

    /* renamed from: b */
    public final List f1293b;

    /* renamed from: c */
    public final float f1294c;

    /* renamed from: d */
    public final float f1295d;

    /* renamed from: e */
    public final C0380r f1296e;

    public C0378p(long j8, List list, float f8, float f9, C0380r c0380r) {
        AbstractC5444k.m9028h(list, "tints");
        AbstractC5444k.m9028h(c0380r, "fallbackTint");
        this.f1292a = j8;
        this.f1293b = list;
        this.f1294c = f8;
        this.f1295d = f9;
        this.f1296e = c0380r;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0378p)) {
            return false;
        }
        C0378p c0378p = (C0378p) obj;
        return C10548x.m17062d(this.f1292a, c0378p.f1292a) && AbstractC5444k.m9023c(this.f1293b, c0378p.f1293b) && C6450e.m11067b(this.f1294c, c0378p.f1294c) && Float.compare(this.f1295d, c0378p.f1295d) == 0 && AbstractC5444k.m9023c(this.f1296e, c0378p.f1296e);
    }

    public final int hashCode() {
        int i8 = C10548x.f44722j;
        return this.f1296e.hashCode() + AbstractC10980c.m17928j(this.f1295d, AbstractC10980c.m17928j(this.f1294c, AbstractC10303E.m16462p(AbstractC7166j.m12518l(this.f1292a) * 31, 31, this.f1293b), 31), 31);
    }

    public final String toString() {
        String m17068j = C10548x.m17068j(this.f1292a);
        String m11068c = C6450e.m11068c(this.f1294c);
        StringBuilder m8452w = AbstractC5147m.m8452w("HazeStyle(backgroundColor=", m17068j, ", tints=");
        m8452w.append(this.f1293b);
        m8452w.append(", blurRadius=");
        m8452w.append(m11068c);
        m8452w.append(", noiseFactor=");
        m8452w.append(this.f1295d);
        m8452w.append(", fallbackTint=");
        m8452w.append(this.f1296e);
        m8452w.append(")");
        return m8452w.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0378p(long j8, C0380r c0380r, float f8, float f9) {
        this(j8, AbstractC1148q.m2347j0(c0380r), f8, f9, r6);
        C0380r c0380r2 = C0380r.f1298c;
        AbstractC5444k.m9028h(c0380r2, "fallbackTint");
    }
}
