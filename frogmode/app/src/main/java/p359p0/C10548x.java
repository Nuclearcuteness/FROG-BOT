package p359p0;

import p188W.AbstractC5147m;
import p271f3.AbstractC7166j;
import p368q0.AbstractC10659c;
import p368q0.AbstractC10664h;
import p368q0.AbstractC10666j;
import p368q0.C10660d;
import p368q0.C10663g;
import p384s.C10838r;
import p442z0.AbstractC12295c;

/* renamed from: p0.x */
/* loaded from: classes.dex */
public final class C10548x {

    /* renamed from: b */
    public static final long f44714b = AbstractC10513V.m16895e(4278190080L);

    /* renamed from: c */
    public static final long f44715c;

    /* renamed from: d */
    public static final long f44716d;

    /* renamed from: e */
    public static final long f44717e;

    /* renamed from: f */
    public static final long f44718f;

    /* renamed from: g */
    public static final long f44719g;

    /* renamed from: h */
    public static final long f44720h;

    /* renamed from: i */
    public static final long f44721i;

    /* renamed from: j */
    public static final /* synthetic */ int f44722j = 0;

    /* renamed from: a */
    public final long f44723a;

    static {
        AbstractC10513V.m16895e(4282664004L);
        f44715c = AbstractC10513V.m16895e(4287137928L);
        f44716d = AbstractC10513V.m16895e(4291611852L);
        f44717e = AbstractC10513V.m16895e(4294967295L);
        f44718f = AbstractC10513V.m16895e(4294901760L);
        AbstractC10513V.m16895e(4278255360L);
        f44719g = AbstractC10513V.m16895e(4278190335L);
        AbstractC10513V.m16895e(4294967040L);
        AbstractC10513V.m16895e(4278255615L);
        AbstractC10513V.m16895e(4294902015L);
        f44720h = AbstractC10513V.m16893c(0);
        f44721i = AbstractC10513V.m16892b(0.0f, 0.0f, 0.0f, 0.0f, C10660d.f45435s);
    }

    public /* synthetic */ C10548x(long j8) {
        this.f44723a = j8;
    }

    /* renamed from: a */
    public static final /* synthetic */ C10548x m17059a(long j8) {
        return new C10548x(j8);
    }

    /* renamed from: b */
    public static final long m17060b(long j8, AbstractC10659c abstractC10659c) {
        C10663g c10663g;
        AbstractC10659c m17065g = m17065g(j8);
        int i8 = m17065g.f45416c;
        int i9 = abstractC10659c.f45416c;
        if ((i8 | i9) < 0) {
            c10663g = AbstractC10666j.m17163e(m17065g, abstractC10659c);
        } else {
            C10838r c10838r = AbstractC10664h.f45445a;
            int i10 = i8 | (i9 << 6);
            Object m17424f = c10838r.m17424f(i10);
            if (m17424f == null) {
                m17424f = AbstractC10666j.m17163e(m17065g, abstractC10659c);
                c10838r.m17427i(i10, m17424f);
            }
            c10663g = (C10663g) m17424f;
        }
        return c10663g.mo17158a(j8);
    }

    /* renamed from: c */
    public static long m17061c(float f8, long j8) {
        return AbstractC10513V.m16892b(m17067i(j8), m17066h(j8), m17064f(j8), f8, m17065g(j8));
    }

    /* renamed from: d */
    public static final boolean m17062d(long j8, long j9) {
        return j8 == j9;
    }

    /* renamed from: e */
    public static final float m17063e(long j8) {
        float m19520O;
        float f8;
        if ((63 & j8) == 0) {
            m19520O = (float) AbstractC12295c.m19520O((j8 >>> 56) & 255);
            f8 = 255.0f;
        } else {
            m19520O = (float) AbstractC12295c.m19520O((j8 >>> 6) & 1023);
            f8 = 1023.0f;
        }
        return m19520O / f8;
    }

    /* renamed from: f */
    public static final float m17064f(long j8) {
        int i8;
        int i9;
        if ((63 & j8) == 0) {
            return ((float) AbstractC12295c.m19520O((j8 >>> 32) & 255)) / 255.0f;
        }
        short s7 = (short) ((j8 >>> 16) & 65535);
        int i10 = 32768 & s7;
        int i11 = ((65535 & s7) >>> 10) & 31;
        int i12 = s7 & 1023;
        if (i11 != 0) {
            int i13 = i12 << 13;
            if (i11 == 31) {
                if (i13 != 0) {
                    i13 |= 4194304;
                }
                i8 = i13;
                i9 = 255;
            } else {
                int i14 = i11 + 112;
                i8 = i13;
                i9 = i14;
            }
        } else {
            if (i12 != 0) {
                float intBitsToFloat = Float.intBitsToFloat(i12 + 1056964608) - AbstractC10500H.f44611a;
                return i10 == 0 ? intBitsToFloat : -intBitsToFloat;
            }
            i9 = 0;
            i8 = 0;
        }
        return Float.intBitsToFloat((i9 << 23) | (i10 << 16) | i8);
    }

    /* renamed from: g */
    public static final AbstractC10659c m17065g(long j8) {
        float[] fArr = C10660d.f45417a;
        return C10660d.f45437u[(int) (j8 & 63)];
    }

    /* renamed from: h */
    public static final float m17066h(long j8) {
        int i8;
        int i9;
        if ((63 & j8) == 0) {
            return ((float) AbstractC12295c.m19520O((j8 >>> 40) & 255)) / 255.0f;
        }
        short s7 = (short) ((j8 >>> 32) & 65535);
        int i10 = 32768 & s7;
        int i11 = ((65535 & s7) >>> 10) & 31;
        int i12 = s7 & 1023;
        if (i11 != 0) {
            int i13 = i12 << 13;
            if (i11 == 31) {
                if (i13 != 0) {
                    i13 |= 4194304;
                }
                i8 = i13;
                i9 = 255;
            } else {
                int i14 = i11 + 112;
                i8 = i13;
                i9 = i14;
            }
        } else {
            if (i12 != 0) {
                float intBitsToFloat = Float.intBitsToFloat(i12 + 1056964608) - AbstractC10500H.f44611a;
                return i10 == 0 ? intBitsToFloat : -intBitsToFloat;
            }
            i9 = 0;
            i8 = 0;
        }
        return Float.intBitsToFloat((i9 << 23) | (i10 << 16) | i8);
    }

    /* renamed from: i */
    public static final float m17067i(long j8) {
        int i8;
        int i9;
        if ((63 & j8) == 0) {
            return ((float) AbstractC12295c.m19520O((j8 >>> 48) & 255)) / 255.0f;
        }
        short s7 = (short) ((j8 >>> 48) & 65535);
        int i10 = 32768 & s7;
        int i11 = ((65535 & s7) >>> 10) & 31;
        int i12 = s7 & 1023;
        if (i11 != 0) {
            int i13 = i12 << 13;
            if (i11 == 31) {
                if (i13 != 0) {
                    i13 |= 4194304;
                }
                i8 = i13;
                i9 = 255;
            } else {
                int i14 = i11 + 112;
                i8 = i13;
                i9 = i14;
            }
        } else {
            if (i12 != 0) {
                float intBitsToFloat = Float.intBitsToFloat(i12 + 1056964608) - AbstractC10500H.f44611a;
                return i10 == 0 ? intBitsToFloat : -intBitsToFloat;
            }
            i9 = 0;
            i8 = 0;
        }
        return Float.intBitsToFloat((i9 << 23) | (i10 << 16) | i8);
    }

    /* renamed from: j */
    public static String m17068j(long j8) {
        StringBuilder sb = new StringBuilder("Color(");
        sb.append(m17067i(j8));
        sb.append(", ");
        sb.append(m17066h(j8));
        sb.append(", ");
        sb.append(m17064f(j8));
        sb.append(", ");
        sb.append(m17063e(j8));
        sb.append(", ");
        return AbstractC5147m.m8447r(sb, m17065g(j8).f45414a, ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C10548x) {
            return this.f44723a == ((C10548x) obj).f44723a;
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC7166j.m12518l(this.f44723a);
    }

    public final String toString() {
        return m17068j(this.f44723a);
    }
}
