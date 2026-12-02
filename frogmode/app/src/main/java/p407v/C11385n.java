package p407v;

/* renamed from: v.n */
/* loaded from: classes.dex */
public final class C11385n extends AbstractC11393r {

    /* renamed from: a */
    public float f48313a;

    public C11385n(float f8) {
        this.f48313a = f8;
    }

    @Override // p407v.AbstractC11393r
    /* renamed from: a */
    public final float mo18608a(int i8) {
        if (i8 == 0) {
            return this.f48313a;
        }
        return 0.0f;
    }

    @Override // p407v.AbstractC11393r
    /* renamed from: b */
    public final int mo18609b() {
        return 1;
    }

    @Override // p407v.AbstractC11393r
    /* renamed from: c */
    public final AbstractC11393r mo18610c() {
        return new C11385n(0.0f);
    }

    @Override // p407v.AbstractC11393r
    /* renamed from: d */
    public final void mo18611d() {
        this.f48313a = 0.0f;
    }

    @Override // p407v.AbstractC11393r
    /* renamed from: e */
    public final void mo18612e(int i8, float f8) {
        if (i8 == 0) {
            this.f48313a = f8;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C11385n) && ((C11385n) obj).f48313a == this.f48313a;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f48313a);
    }

    public final String toString() {
        return "AnimationVector1D: value = " + this.f48313a;
    }
}
