package p359p0;

import java.util.Arrays;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7050q;
import p333m0.AbstractC10102f;
import p350o0.C10332b;
import p350o0.C10333c;

/* renamed from: p0.N */
/* loaded from: classes.dex */
public final class C10506N {

    /* renamed from: a */
    public final float[] f44621a;

    /* renamed from: a */
    public static float[] m16871a() {
        return new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }

    /* renamed from: b */
    public static final long m16872b(long j8, float[] fArr) {
        float m16533f = C10333c.m16533f(j8);
        float m16534g = C10333c.m16534g(j8);
        float f8 = 1 / (((fArr[7] * m16534g) + (fArr[3] * m16533f)) + fArr[15]);
        if (Float.isInfinite(f8) || Float.isNaN(f8)) {
            f8 = 0.0f;
        }
        return AbstractC10102f.m16042I(((fArr[4] * m16534g) + (fArr[0] * m16533f) + fArr[12]) * f8, ((fArr[5] * m16534g) + (fArr[1] * m16533f) + fArr[13]) * f8);
    }

    /* renamed from: c */
    public static final void m16873c(float[] fArr, C10332b c10332b) {
        long m16872b = m16872b(AbstractC10102f.m16042I(c10332b.f44129a, c10332b.f44130b), fArr);
        long m16872b2 = m16872b(AbstractC10102f.m16042I(c10332b.f44129a, c10332b.f44132d), fArr);
        long m16872b3 = m16872b(AbstractC10102f.m16042I(c10332b.f44131c, c10332b.f44130b), fArr);
        long m16872b4 = m16872b(AbstractC10102f.m16042I(c10332b.f44131c, c10332b.f44132d), fArr);
        c10332b.f44129a = Math.min(Math.min(C10333c.m16533f(m16872b), C10333c.m16533f(m16872b2)), Math.min(C10333c.m16533f(m16872b3), C10333c.m16533f(m16872b4)));
        c10332b.f44130b = Math.min(Math.min(C10333c.m16534g(m16872b), C10333c.m16534g(m16872b2)), Math.min(C10333c.m16534g(m16872b3), C10333c.m16534g(m16872b4)));
        c10332b.f44131c = Math.max(Math.max(C10333c.m16533f(m16872b), C10333c.m16533f(m16872b2)), Math.max(C10333c.m16533f(m16872b3), C10333c.m16533f(m16872b4)));
        c10332b.f44132d = Math.max(Math.max(C10333c.m16534g(m16872b), C10333c.m16534g(m16872b2)), Math.max(C10333c.m16534g(m16872b3), C10333c.m16534g(m16872b4)));
    }

    /* renamed from: d */
    public static final void m16874d(float[] fArr) {
        int i8 = 0;
        while (i8 < 4) {
            int i9 = 0;
            while (i9 < 4) {
                fArr[(i9 * 4) + i8] = i8 == i9 ? 1.0f : 0.0f;
                i9++;
            }
            i8++;
        }
    }

    /* renamed from: e */
    public static final void m16875e(float f8, float[] fArr) {
        double d8 = (f8 * 3.141592653589793d) / 180.0d;
        float cos = (float) Math.cos(d8);
        float sin = (float) Math.sin(d8);
        float f9 = fArr[0];
        float f10 = fArr[4];
        float f11 = (sin * f10) + (cos * f9);
        float f12 = -sin;
        float f13 = fArr[1];
        float f14 = fArr[5];
        float f15 = (sin * f14) + (cos * f13);
        float f16 = fArr[2];
        float f17 = fArr[6];
        float f18 = (sin * f17) + (cos * f16);
        float f19 = fArr[3];
        float f20 = fArr[7];
        fArr[0] = f11;
        fArr[1] = f15;
        fArr[2] = f18;
        fArr[3] = (sin * f20) + (cos * f19);
        fArr[4] = (f10 * cos) + (f9 * f12);
        fArr[5] = (f14 * cos) + (f13 * f12);
        fArr[6] = (f17 * cos) + (f16 * f12);
        fArr[7] = (cos * f20) + (f12 * f19);
    }

    /* renamed from: f */
    public static final void m16876f(float[] fArr, float f8, float f9) {
        fArr[0] = fArr[0] * f8;
        fArr[1] = fArr[1] * f8;
        fArr[2] = fArr[2] * f8;
        fArr[3] = fArr[3] * f8;
        fArr[4] = fArr[4] * f9;
        fArr[5] = fArr[5] * f9;
        fArr[6] = fArr[6] * f9;
        fArr[7] = fArr[7] * f9;
        fArr[8] = fArr[8] * 1.0f;
        fArr[9] = fArr[9] * 1.0f;
        fArr[10] = fArr[10] * 1.0f;
        fArr[11] = fArr[11] * 1.0f;
    }

    /* renamed from: g */
    public static final void m16877g(float[] fArr, float[] fArr2) {
        float m16902l = AbstractC10513V.m16902l(0, 0, fArr, fArr2);
        float m16902l2 = AbstractC10513V.m16902l(0, 1, fArr, fArr2);
        float m16902l3 = AbstractC10513V.m16902l(0, 2, fArr, fArr2);
        float m16902l4 = AbstractC10513V.m16902l(0, 3, fArr, fArr2);
        float m16902l5 = AbstractC10513V.m16902l(1, 0, fArr, fArr2);
        float m16902l6 = AbstractC10513V.m16902l(1, 1, fArr, fArr2);
        float m16902l7 = AbstractC10513V.m16902l(1, 2, fArr, fArr2);
        float m16902l8 = AbstractC10513V.m16902l(1, 3, fArr, fArr2);
        float m16902l9 = AbstractC10513V.m16902l(2, 0, fArr, fArr2);
        float m16902l10 = AbstractC10513V.m16902l(2, 1, fArr, fArr2);
        float m16902l11 = AbstractC10513V.m16902l(2, 2, fArr, fArr2);
        float m16902l12 = AbstractC10513V.m16902l(2, 3, fArr, fArr2);
        float m16902l13 = AbstractC10513V.m16902l(3, 0, fArr, fArr2);
        float m16902l14 = AbstractC10513V.m16902l(3, 1, fArr, fArr2);
        float m16902l15 = AbstractC10513V.m16902l(3, 2, fArr, fArr2);
        float m16902l16 = AbstractC10513V.m16902l(3, 3, fArr, fArr2);
        fArr[0] = m16902l;
        fArr[1] = m16902l2;
        fArr[2] = m16902l3;
        fArr[3] = m16902l4;
        fArr[4] = m16902l5;
        fArr[5] = m16902l6;
        fArr[6] = m16902l7;
        fArr[7] = m16902l8;
        fArr[8] = m16902l9;
        fArr[9] = m16902l10;
        fArr[10] = m16902l11;
        fArr[11] = m16902l12;
        fArr[12] = m16902l13;
        fArr[13] = m16902l14;
        fArr[14] = m16902l15;
        fArr[15] = m16902l16;
    }

    /* renamed from: h */
    public static final void m16878h(float[] fArr, float f8, float f9) {
        float f10 = (fArr[8] * 0.0f) + (fArr[4] * f9) + (fArr[0] * f8) + fArr[12];
        float f11 = (fArr[9] * 0.0f) + (fArr[5] * f9) + (fArr[1] * f8) + fArr[13];
        float f12 = (fArr[10] * 0.0f) + (fArr[6] * f9) + (fArr[2] * f8) + fArr[14];
        float f13 = (fArr[11] * 0.0f) + (fArr[7] * f9) + (fArr[3] * f8) + fArr[15];
        fArr[12] = f10;
        fArr[13] = f11;
        fArr[14] = f12;
        fArr[15] = f13;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C10506N) {
            return AbstractC5444k.m9023c(this.f44621a, ((C10506N) obj).f44621a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f44621a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |");
        float[] fArr = this.f44621a;
        sb.append(fArr[0]);
        sb.append(' ');
        sb.append(fArr[1]);
        sb.append(' ');
        sb.append(fArr[2]);
        sb.append(' ');
        sb.append(fArr[3]);
        sb.append("|\n            |");
        sb.append(fArr[4]);
        sb.append(' ');
        sb.append(fArr[5]);
        sb.append(' ');
        sb.append(fArr[6]);
        sb.append(' ');
        sb.append(fArr[7]);
        sb.append("|\n            |");
        sb.append(fArr[8]);
        sb.append(' ');
        sb.append(fArr[9]);
        sb.append(' ');
        sb.append(fArr[10]);
        sb.append(' ');
        sb.append(fArr[11]);
        sb.append("|\n            |");
        sb.append(fArr[12]);
        sb.append(' ');
        sb.append(fArr[13]);
        sb.append(' ');
        sb.append(fArr[14]);
        sb.append(' ');
        sb.append(fArr[15]);
        sb.append("|\n        ");
        return AbstractC7050q.m12378t0(sb.toString());
    }
}
