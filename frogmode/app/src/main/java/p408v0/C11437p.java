package p408v0;

import p395t2.AbstractC10980c;

/* renamed from: v0.p */
/* loaded from: classes3.dex */
public final class C11437p extends AbstractC11413C {

    /* renamed from: c */
    public final float f48583c;

    /* renamed from: d */
    public final float f48584d;

    /* renamed from: e */
    public final float f48585e;

    /* renamed from: f */
    public final float f48586f;

    public C11437p(float f8, float f9, float f10, float f11) {
        super(1);
        this.f48583c = f8;
        this.f48584d = f9;
        this.f48585e = f10;
        this.f48586f = f11;
    }

    /* renamed from: a */
    public final float m18660a() {
        return this.f48583c;
    }

    /* renamed from: b */
    public final float m18661b() {
        return this.f48585e;
    }

    /* renamed from: c */
    public final float m18662c() {
        return this.f48584d;
    }

    /* renamed from: d */
    public final float m18663d() {
        return this.f48586f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11437p)) {
            return false;
        }
        C11437p c11437p = (C11437p) obj;
        return Float.compare(this.f48583c, c11437p.f48583c) == 0 && Float.compare(this.f48584d, c11437p.f48584d) == 0 && Float.compare(this.f48585e, c11437p.f48585e) == 0 && Float.compare(this.f48586f, c11437p.f48586f) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f48586f) + AbstractC10980c.m17928j(this.f48585e, AbstractC10980c.m17928j(this.f48584d, Float.floatToIntBits(this.f48583c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("QuadTo(x1=");
        sb.append(this.f48583c);
        sb.append(", y1=");
        sb.append(this.f48584d);
        sb.append(", x2=");
        sb.append(this.f48585e);
        sb.append(", y2=");
        return AbstractC10980c.m17933o(sb, this.f48586f, ')');
    }
}
