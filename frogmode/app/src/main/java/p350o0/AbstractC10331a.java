package p350o0;

import p244c1.AbstractC6456k;
import p316k1.AbstractC8970b;

/* renamed from: o0.a */
/* loaded from: classes.dex */
public abstract class AbstractC10331a {

    /* renamed from: a */
    public static final long f44127a = AbstractC8970b.m15017b(0.0f, 0.0f);

    /* renamed from: b */
    public static final /* synthetic */ int f44128b = 0;

    /* renamed from: a */
    public static final boolean m16522a(long j8, long j9) {
        return j8 == j9;
    }

    /* renamed from: b */
    public static final float m16523b(long j8) {
        return Float.intBitsToFloat((int) (j8 >> 32));
    }

    /* renamed from: c */
    public static final float m16524c(long j8) {
        return Float.intBitsToFloat((int) (j8 & 4294967295L));
    }

    /* renamed from: d */
    public static String m16525d(long j8) {
        if (m16523b(j8) == m16524c(j8)) {
            return "CornerRadius.circular(" + AbstractC6456k.m11115D(m16523b(j8)) + ')';
        }
        return "CornerRadius.elliptical(" + AbstractC6456k.m11115D(m16523b(j8)) + ", " + AbstractC6456k.m11115D(m16524c(j8)) + ')';
    }
}
