package p350o0;

import p244c1.AbstractC6456k;
import p333m0.AbstractC10102f;
import p395t2.AbstractC10980c;

/* renamed from: o0.d */
/* loaded from: classes.dex */
public final class C10334d {

    /* renamed from: e */
    public static final C10334d f44134e = new C10334d(0.0f, 0.0f, 0.0f, 0.0f);

    /* renamed from: a */
    public final float f44135a;

    /* renamed from: b */
    public final float f44136b;

    /* renamed from: c */
    public final float f44137c;

    /* renamed from: d */
    public final float f44138d;

    public C10334d(float f8, float f9, float f10, float f11) {
        this.f44135a = f8;
        this.f44136b = f9;
        this.f44137c = f10;
        this.f44138d = f11;
    }

    /* renamed from: a */
    public final boolean m16540a(long j8) {
        return C10333c.m16533f(j8) >= this.f44135a && C10333c.m16533f(j8) < this.f44137c && C10333c.m16534g(j8) >= this.f44136b && C10333c.m16534g(j8) < this.f44138d;
    }

    /* renamed from: b */
    public final long m16541b() {
        return AbstractC10102f.m16042I((m16543d() / 2.0f) + this.f44135a, (m16542c() / 2.0f) + this.f44136b);
    }

    /* renamed from: c */
    public final float m16542c() {
        return this.f44138d - this.f44136b;
    }

    /* renamed from: d */
    public final float m16543d() {
        return this.f44137c - this.f44135a;
    }

    /* renamed from: e */
    public final C10334d m16544e(C10334d c10334d) {
        return new C10334d(Math.max(this.f44135a, c10334d.f44135a), Math.max(this.f44136b, c10334d.f44136b), Math.min(this.f44137c, c10334d.f44137c), Math.min(this.f44138d, c10334d.f44138d));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10334d)) {
            return false;
        }
        C10334d c10334d = (C10334d) obj;
        return Float.compare(this.f44135a, c10334d.f44135a) == 0 && Float.compare(this.f44136b, c10334d.f44136b) == 0 && Float.compare(this.f44137c, c10334d.f44137c) == 0 && Float.compare(this.f44138d, c10334d.f44138d) == 0;
    }

    /* renamed from: f */
    public final boolean m16545f() {
        return this.f44135a >= this.f44137c || this.f44136b >= this.f44138d;
    }

    /* renamed from: g */
    public final boolean m16546g(C10334d c10334d) {
        return this.f44137c > c10334d.f44135a && c10334d.f44137c > this.f44135a && this.f44138d > c10334d.f44136b && c10334d.f44138d > this.f44136b;
    }

    /* renamed from: h */
    public final C10334d m16547h(float f8, float f9) {
        return new C10334d(this.f44135a + f8, this.f44136b + f9, this.f44137c + f8, this.f44138d + f9);
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f44138d) + AbstractC10980c.m17928j(this.f44137c, AbstractC10980c.m17928j(this.f44136b, Float.floatToIntBits(this.f44135a) * 31, 31), 31);
    }

    /* renamed from: i */
    public final C10334d m16548i(long j8) {
        return new C10334d(C10333c.m16533f(j8) + this.f44135a, C10333c.m16534g(j8) + this.f44136b, C10333c.m16533f(j8) + this.f44137c, C10333c.m16534g(j8) + this.f44138d);
    }

    public final String toString() {
        return "Rect.fromLTRB(" + AbstractC6456k.m11115D(this.f44135a) + ", " + AbstractC6456k.m11115D(this.f44136b) + ", " + AbstractC6456k.m11115D(this.f44137c) + ", " + AbstractC6456k.m11115D(this.f44138d) + ')';
    }
}
