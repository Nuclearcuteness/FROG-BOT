package p303j;

/* renamed from: j.z */
/* loaded from: classes3.dex */
public final class C8882z {

    /* renamed from: d */
    public static C8882z f37173d;

    /* renamed from: a */
    public long f37174a;

    /* renamed from: b */
    public long f37175b;

    /* renamed from: c */
    public int f37176c;

    /* renamed from: a */
    public final void m14745a(long j8, double d8, double d9) {
        double d10 = (0.01720197f * ((j8 - 946728000000L) / 8.64E7f)) + 6.24006f;
        double sin = (Math.sin(r3 * 3.0f) * 5.236000106378924E-6d) + (Math.sin(2.0f * r3) * 3.4906598739326E-4d) + (Math.sin(d10) * 0.03341960161924362d) + d10 + 1.796593063d + 3.141592653589793d;
        double sin2 = (Math.sin(2.0d * sin) * (-0.0069d)) + (Math.sin(d10) * 0.0053d) + Math.round((r2 - 9.0E-4f) - r6) + 9.0E-4f + ((-d9) / 360.0d);
        double asin = Math.asin(Math.sin(0.4092797040939331d) * Math.sin(sin));
        double d11 = 0.01745329238474369d * d8;
        double sin3 = (Math.sin(-0.10471975803375244d) - (Math.sin(asin) * Math.sin(d11))) / (Math.cos(asin) * Math.cos(d11));
        if (sin3 >= 1.0d) {
            this.f37176c = 1;
            this.f37174a = -1L;
            this.f37175b = -1L;
        } else {
            if (sin3 <= -1.0d) {
                this.f37176c = 0;
                this.f37174a = -1L;
                this.f37175b = -1L;
                return;
            }
            double acos = (float) (Math.acos(sin3) / 6.283185307179586d);
            this.f37174a = Math.round((sin2 + acos) * 8.64E7d) + 946728000000L;
            long round = Math.round((sin2 - acos) * 8.64E7d) + 946728000000L;
            this.f37175b = round;
            if (round >= j8 || this.f37174a <= j8) {
                this.f37176c = 1;
            } else {
                this.f37176c = 0;
            }
        }
    }
}
