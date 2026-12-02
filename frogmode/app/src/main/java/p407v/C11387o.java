package p407v;

/* renamed from: v.o */
/* loaded from: classes.dex */
public final class C11387o extends AbstractC11393r {

    /* renamed from: a */
    public float f48318a;

    /* renamed from: b */
    public float f48319b;

    public C11387o(float f8, float f9) {
        this.f48318a = f8;
        this.f48319b = f9;
    }

    @Override // p407v.AbstractC11393r
    /* renamed from: a */
    public final float mo18608a(int i8) {
        if (i8 == 0) {
            return this.f48318a;
        }
        if (i8 != 1) {
            return 0.0f;
        }
        return this.f48319b;
    }

    @Override // p407v.AbstractC11393r
    /* renamed from: b */
    public final int mo18609b() {
        return 2;
    }

    @Override // p407v.AbstractC11393r
    /* renamed from: c */
    public final AbstractC11393r mo18610c() {
        return new C11387o(0.0f, 0.0f);
    }

    @Override // p407v.AbstractC11393r
    /* renamed from: d */
    public final void mo18611d() {
        this.f48318a = 0.0f;
        this.f48319b = 0.0f;
    }

    @Override // p407v.AbstractC11393r
    /* renamed from: e */
    public final void mo18612e(int i8, float f8) {
        if (i8 == 0) {
            this.f48318a = f8;
        } else {
            if (i8 != 1) {
                return;
            }
            this.f48319b = f8;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C11387o)) {
            return false;
        }
        C11387o c11387o = (C11387o) obj;
        return c11387o.f48318a == this.f48318a && c11387o.f48319b == this.f48319b;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f48319b) + (Float.floatToIntBits(this.f48318a) * 31);
    }

    public final String toString() {
        return "AnimationVector2D: v1 = " + this.f48318a + ", v2 = " + this.f48319b;
    }
}
