package p104M;

/* renamed from: M.a */
/* loaded from: classes.dex */
public abstract class AbstractC2981a {

    /* renamed from: a */
    public static final long f10735a = m5265a(Float.NaN, Float.NaN);

    /* renamed from: b */
    public static final /* synthetic */ int f10736b = 0;

    /* renamed from: a */
    public static long m5265a(float f8, float f9) {
        return (Float.floatToRawIntBits(f9) & 4294967295L) | (Float.floatToRawIntBits(f8) << 32);
    }
}
