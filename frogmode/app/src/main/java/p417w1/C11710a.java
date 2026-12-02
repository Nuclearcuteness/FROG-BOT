package p417w1;

/* renamed from: w1.a */
/* loaded from: classes3.dex */
public final class C11710a {

    /* renamed from: a */
    public int f49552a;

    /* renamed from: b */
    public int f49553b;

    /* renamed from: c */
    public float f49554c;

    /* renamed from: d */
    public float f49555d;

    /* renamed from: e */
    public long f49556e;

    /* renamed from: f */
    public long f49557f;

    /* renamed from: g */
    public long f49558g;

    /* renamed from: h */
    public float f49559h;

    /* renamed from: i */
    public int f49560i;

    /* renamed from: a */
    public final float m18922a(long j8) {
        if (j8 < this.f49556e) {
            return 0.0f;
        }
        long j9 = this.f49558g;
        if (j9 < 0 || j8 < j9) {
            return ViewOnTouchListenerC11713d.m18927b((j8 - r0) / this.f49552a, 0.0f, 1.0f) * 0.5f;
        }
        float f8 = this.f49559h;
        return (ViewOnTouchListenerC11713d.m18927b((j8 - j9) / this.f49560i, 0.0f, 1.0f) * f8) + (1.0f - f8);
    }
}
