package p407v;

import p395t2.AbstractC10980c;

/* renamed from: v.q */
/* loaded from: classes.dex */
public final class C11391q extends AbstractC11393r {

    /* renamed from: a */
    public float f48326a;

    /* renamed from: b */
    public float f48327b;

    /* renamed from: c */
    public float f48328c;

    /* renamed from: d */
    public float f48329d;

    public C11391q(float f8, float f9, float f10, float f11) {
        this.f48326a = f8;
        this.f48327b = f9;
        this.f48328c = f10;
        this.f48329d = f11;
    }

    @Override // p407v.AbstractC11393r
    /* renamed from: a */
    public final float mo18608a(int i8) {
        if (i8 == 0) {
            return this.f48326a;
        }
        if (i8 == 1) {
            return this.f48327b;
        }
        if (i8 == 2) {
            return this.f48328c;
        }
        if (i8 != 3) {
            return 0.0f;
        }
        return this.f48329d;
    }

    @Override // p407v.AbstractC11393r
    /* renamed from: b */
    public final int mo18609b() {
        return 4;
    }

    @Override // p407v.AbstractC11393r
    /* renamed from: c */
    public final AbstractC11393r mo18610c() {
        return new C11391q(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // p407v.AbstractC11393r
    /* renamed from: d */
    public final void mo18611d() {
        this.f48326a = 0.0f;
        this.f48327b = 0.0f;
        this.f48328c = 0.0f;
        this.f48329d = 0.0f;
    }

    @Override // p407v.AbstractC11393r
    /* renamed from: e */
    public final void mo18612e(int i8, float f8) {
        if (i8 == 0) {
            this.f48326a = f8;
            return;
        }
        if (i8 == 1) {
            this.f48327b = f8;
        } else if (i8 == 2) {
            this.f48328c = f8;
        } else {
            if (i8 != 3) {
                return;
            }
            this.f48329d = f8;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C11391q)) {
            return false;
        }
        C11391q c11391q = (C11391q) obj;
        return c11391q.f48326a == this.f48326a && c11391q.f48327b == this.f48327b && c11391q.f48328c == this.f48328c && c11391q.f48329d == this.f48329d;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f48329d) + AbstractC10980c.m17928j(this.f48328c, AbstractC10980c.m17928j(this.f48327b, Float.floatToIntBits(this.f48326a) * 31, 31), 31);
    }

    public final String toString() {
        return "AnimationVector4D: v1 = " + this.f48326a + ", v2 = " + this.f48327b + ", v3 = " + this.f48328c + ", v4 = " + this.f48329d;
    }
}
