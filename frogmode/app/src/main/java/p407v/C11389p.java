package p407v;

import p395t2.AbstractC10980c;

/* renamed from: v.p */
/* loaded from: classes.dex */
public final class C11389p extends AbstractC11393r {

    /* renamed from: a */
    public float f48323a;

    /* renamed from: b */
    public float f48324b;

    /* renamed from: c */
    public float f48325c;

    public C11389p(float f8, float f9, float f10) {
        this.f48323a = f8;
        this.f48324b = f9;
        this.f48325c = f10;
    }

    @Override // p407v.AbstractC11393r
    /* renamed from: a */
    public final float mo18608a(int i8) {
        if (i8 == 0) {
            return this.f48323a;
        }
        if (i8 == 1) {
            return this.f48324b;
        }
        if (i8 != 2) {
            return 0.0f;
        }
        return this.f48325c;
    }

    @Override // p407v.AbstractC11393r
    /* renamed from: b */
    public final int mo18609b() {
        return 3;
    }

    @Override // p407v.AbstractC11393r
    /* renamed from: c */
    public final AbstractC11393r mo18610c() {
        return new C11389p(0.0f, 0.0f, 0.0f);
    }

    @Override // p407v.AbstractC11393r
    /* renamed from: d */
    public final void mo18611d() {
        this.f48323a = 0.0f;
        this.f48324b = 0.0f;
        this.f48325c = 0.0f;
    }

    @Override // p407v.AbstractC11393r
    /* renamed from: e */
    public final void mo18612e(int i8, float f8) {
        if (i8 == 0) {
            this.f48323a = f8;
        } else if (i8 == 1) {
            this.f48324b = f8;
        } else {
            if (i8 != 2) {
                return;
            }
            this.f48325c = f8;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C11389p)) {
            return false;
        }
        C11389p c11389p = (C11389p) obj;
        return c11389p.f48323a == this.f48323a && c11389p.f48324b == this.f48324b && c11389p.f48325c == this.f48325c;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f48325c) + AbstractC10980c.m17928j(this.f48324b, Float.floatToIntBits(this.f48323a) * 31, 31);
    }

    public final String toString() {
        return "AnimationVector3D: v1 = " + this.f48323a + ", v2 = " + this.f48324b + ", v3 = " + this.f48325c;
    }
}
