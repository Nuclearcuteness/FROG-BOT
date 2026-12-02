package p112N;

import p235b1.EnumC6306h;

/* renamed from: N.n */
/* loaded from: classes3.dex */
public final class C3140n {

    /* renamed from: a */
    public final EnumC6306h f11245a;

    /* renamed from: b */
    public final int f11246b;

    /* renamed from: c */
    public final long f11247c;

    public C3140n(EnumC6306h enumC6306h, int i8, long j8) {
        this.f11245a = enumC6306h;
        this.f11246b = i8;
        this.f11247c = j8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3140n)) {
            return false;
        }
        C3140n c3140n = (C3140n) obj;
        return this.f11245a == c3140n.f11245a && this.f11246b == c3140n.f11246b && this.f11247c == c3140n.f11247c;
    }

    public final int hashCode() {
        int hashCode = ((this.f11245a.hashCode() * 31) + this.f11246b) * 31;
        long j8 = this.f11247c;
        return hashCode + ((int) (j8 ^ (j8 >>> 32)));
    }

    public final String toString() {
        return "AnchorInfo(direction=" + this.f11245a + ", offset=" + this.f11246b + ", selectableId=" + this.f11247c + ')';
    }
}
