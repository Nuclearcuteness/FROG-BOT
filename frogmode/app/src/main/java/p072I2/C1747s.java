package p072I2;

/* renamed from: I2.s */
/* loaded from: classes3.dex */
public final class C1747s {

    /* renamed from: a */
    public long f6238a;

    /* renamed from: a */
    public float m3827a() {
        return m3828b() / 2.1474836E9f;
    }

    /* renamed from: b */
    public int m3828b() {
        long j8 = (this.f6238a * 6364136223846793005L) + 1442695040888963407L;
        this.f6238a = j8;
        return Integer.MAX_VALUE & ((int) (j8 >>> 33));
    }

    /* renamed from: c */
    public float m3829c(float f8, float f9) {
        return (m3827a() * (f9 - f8)) + f8;
    }
}
