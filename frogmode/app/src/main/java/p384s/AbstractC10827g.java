package p384s;

import p050F6.AbstractC1145n;

/* renamed from: s.g */
/* loaded from: classes3.dex */
public abstract class AbstractC10827g {

    /* renamed from: a */
    public static final float[] f46050a;

    static {
        long[] jArr = AbstractC10815F.f46021a;
        int m17367f = AbstractC10815F.m17367f(0);
        int max = m17367f > 0 ? Math.max(7, AbstractC10815F.m17366e(m17367f)) : 0;
        if (max != 0) {
            jArr = new long[((max + 15) & (-8)) >> 3];
            AbstractC1145n.m2274h0(jArr);
        }
        int i8 = max >> 3;
        long j8 = 255 << ((max & 7) << 3);
        jArr[i8] = (jArr[i8] & (~j8)) | j8;
        float[] fArr = new float[max];
        f46050a = new float[0];
    }
}
