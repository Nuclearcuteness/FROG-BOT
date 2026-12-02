package p350o0;

import p188W.AbstractC5147m;
import p244c1.AbstractC6456k;
import p271f3.AbstractC7166j;
import p316k1.AbstractC8970b;
import p395t2.AbstractC10980c;

/* renamed from: o0.e */
/* loaded from: classes.dex */
public final class C10335e {

    /* renamed from: a */
    public final float f44139a;

    /* renamed from: b */
    public final float f44140b;

    /* renamed from: c */
    public final float f44141c;

    /* renamed from: d */
    public final float f44142d;

    /* renamed from: e */
    public final long f44143e;

    /* renamed from: f */
    public final long f44144f;

    /* renamed from: g */
    public final long f44145g;

    /* renamed from: h */
    public final long f44146h;

    static {
        long j8 = AbstractC10331a.f44127a;
        AbstractC8970b.m15017b(AbstractC10331a.m16523b(j8), AbstractC10331a.m16524c(j8));
    }

    public C10335e(float f8, float f9, float f10, float f11, long j8, long j9, long j10, long j11) {
        this.f44139a = f8;
        this.f44140b = f9;
        this.f44141c = f10;
        this.f44142d = f11;
        this.f44143e = j8;
        this.f44144f = j9;
        this.f44145g = j10;
        this.f44146h = j11;
    }

    /* renamed from: a */
    public final float m16549a() {
        return this.f44142d - this.f44140b;
    }

    /* renamed from: b */
    public final float m16550b() {
        return this.f44141c - this.f44139a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10335e)) {
            return false;
        }
        C10335e c10335e = (C10335e) obj;
        return Float.compare(this.f44139a, c10335e.f44139a) == 0 && Float.compare(this.f44140b, c10335e.f44140b) == 0 && Float.compare(this.f44141c, c10335e.f44141c) == 0 && Float.compare(this.f44142d, c10335e.f44142d) == 0 && AbstractC10331a.m16522a(this.f44143e, c10335e.f44143e) && AbstractC10331a.m16522a(this.f44144f, c10335e.f44144f) && AbstractC10331a.m16522a(this.f44145g, c10335e.f44145g) && AbstractC10331a.m16522a(this.f44146h, c10335e.f44146h);
    }

    public final int hashCode() {
        int m17928j = AbstractC10980c.m17928j(this.f44142d, AbstractC10980c.m17928j(this.f44141c, AbstractC10980c.m17928j(this.f44140b, Float.floatToIntBits(this.f44139a) * 31, 31), 31), 31);
        int i8 = AbstractC10331a.f44128b;
        return AbstractC7166j.m12518l(this.f44146h) + ((AbstractC7166j.m12518l(this.f44145g) + ((AbstractC7166j.m12518l(this.f44144f) + ((AbstractC7166j.m12518l(this.f44143e) + m17928j) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String str = AbstractC6456k.m11115D(this.f44139a) + ", " + AbstractC6456k.m11115D(this.f44140b) + ", " + AbstractC6456k.m11115D(this.f44141c) + ", " + AbstractC6456k.m11115D(this.f44142d);
        long j8 = this.f44143e;
        long j9 = this.f44144f;
        boolean m16522a = AbstractC10331a.m16522a(j8, j9);
        long j10 = this.f44145g;
        long j11 = this.f44146h;
        if (!m16522a || !AbstractC10331a.m16522a(j9, j10) || !AbstractC10331a.m16522a(j10, j11)) {
            StringBuilder m8452w = AbstractC5147m.m8452w("RoundRect(rect=", str, ", topLeft=");
            m8452w.append((Object) AbstractC10331a.m16525d(j8));
            m8452w.append(", topRight=");
            m8452w.append((Object) AbstractC10331a.m16525d(j9));
            m8452w.append(", bottomRight=");
            m8452w.append((Object) AbstractC10331a.m16525d(j10));
            m8452w.append(", bottomLeft=");
            m8452w.append((Object) AbstractC10331a.m16525d(j11));
            m8452w.append(')');
            return m8452w.toString();
        }
        if (AbstractC10331a.m16523b(j8) == AbstractC10331a.m16524c(j8)) {
            StringBuilder m8452w2 = AbstractC5147m.m8452w("RoundRect(rect=", str, ", radius=");
            m8452w2.append(AbstractC6456k.m11115D(AbstractC10331a.m16523b(j8)));
            m8452w2.append(')');
            return m8452w2.toString();
        }
        StringBuilder m8452w3 = AbstractC5147m.m8452w("RoundRect(rect=", str, ", x=");
        m8452w3.append(AbstractC6456k.m11115D(AbstractC10331a.m16523b(j8)));
        m8452w3.append(", y=");
        m8452w3.append(AbstractC6456k.m11115D(AbstractC10331a.m16524c(j8)));
        m8452w3.append(')');
        return m8452w3.toString();
    }
}
