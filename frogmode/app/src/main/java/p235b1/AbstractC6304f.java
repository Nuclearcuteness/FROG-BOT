package p235b1;

/* renamed from: b1.f */
/* loaded from: classes.dex */
public abstract class AbstractC6304f {

    /* renamed from: a */
    public static final float f25481a;

    /* renamed from: b */
    public static final float f25482b;

    /* renamed from: c */
    public static final float f25483c;

    static {
        m10878a(0.0f);
        m10878a(0.5f);
        f25481a = 0.5f;
        m10878a(-1.0f);
        f25482b = -1.0f;
        m10878a(1.0f);
        f25483c = 1.0f;
    }

    /* renamed from: a */
    public static void m10878a(float f8) {
        if ((0.0f > f8 || f8 > 1.0f) && f8 != -1.0f) {
            throw new IllegalStateException("topRatio should be in [0..1] range or -1");
        }
    }
}
