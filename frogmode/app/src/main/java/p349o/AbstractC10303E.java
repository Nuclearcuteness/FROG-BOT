package p349o;

import android.graphics.RectF;
import android.os.Bundle;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import p000A.C0013n;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.C1134c;
import p062H0.C1353I;
import p062H0.C1386i;
import p109M4.C3057n0;
import p119N6.C3208b;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5042c;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p247c4.C6491A;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p350o0.AbstractC10331a;
import p350o0.C10333c;
import p350o0.C10334d;
import p350o0.C10335e;
import p350o0.C10336f;
import p359p0.AbstractC10513V;
import p359p0.AbstractC10543s;
import p359p0.AbstractC10549y;
import p359p0.C10532h;
import p359p0.C10535k;
import p359p0.C10539o;
import p359p0.InterfaceC10511T;
import p377r0.AbstractC10743e;
import p377r0.C10745g;
import p377r0.C10746h;
import p377r0.InterfaceC10742d;
import p385s0.C10849c;

/* renamed from: o.E */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC10303E {
    /* renamed from: A */
    public static void m16437A(int i8, C5155q c5155q, int i9, C1386i c1386i) {
        c5155q.m8525i0(Integer.valueOf(i8));
        c5155q.m8510b(Integer.valueOf(i9), c1386i);
    }

    /* renamed from: B */
    public static void m16438B(C6491A c6491a, long j8) {
        c6491a.m11306w().mo17009k();
        c6491a.m11287X(j8);
    }

    /* renamed from: C */
    public static void m16439C(String str, int i8, C3057n0 c3057n0) {
        c3057n0.m5415e(str + i8);
    }

    /* renamed from: D */
    public static void m16440D(String str, int i8, C3057n0 c3057n0, Throwable th) {
        c3057n0.m5419t(str + i8, th);
    }

    /* renamed from: E */
    public static void m16441E(StringBuilder sb, int i8, C3057n0 c3057n0) {
        sb.append(i8);
        c3057n0.m5415e(sb.toString());
    }

    /* renamed from: F */
    public static void m16442F(StringBuilder sb, String str, C3057n0 c3057n0) {
        sb.append(str);
        c3057n0.m5415e(sb.toString());
    }

    /* renamed from: G */
    public static void m16443G(boolean z8, C9528m0 c9528m0, Object obj) {
        Boolean valueOf = Boolean.valueOf(z8);
        c9528m0.getClass();
        c9528m0.m15773k(obj, valueOf);
    }

    /* renamed from: H */
    public static boolean m16444H(int i8, HashSet hashSet) {
        return hashSet.add(new Integer(i8));
    }

    /* renamed from: I */
    public static boolean m16445I(C5155q c5155q, boolean z8, int i8, InterfaceC5122Z interfaceC5122Z) {
        c5155q.m8536q(z8);
        c5155q.m8506Y(i8);
        return c5155q.m8520g(interfaceC5122Z);
    }

    /* renamed from: J */
    public static void m16446J(C1353I c1353i, C10849c c10849c, InterfaceC5042c interfaceC5042c) {
        long mo2902c = c1353i.mo2902c();
        c1353i.m2905f((((int) C10336f.m16555e(mo2902c)) << 32) | (((int) C10336f.m16552b(mo2902c)) & 4294967295L), interfaceC5042c, c10849c);
    }

    /* renamed from: a */
    public static long m16447a(long j8, long j9) {
        return AbstractC10102f.m16043J(C10336f.m16555e(j8) - C10333c.m16533f(j9), C10336f.m16552b(j8) - C10333c.m16534g(j9));
    }

    /* renamed from: b */
    public static void m16448b(C10535k c10535k, InterfaceC10511T interfaceC10511T) {
        if (!(interfaceC10511T instanceof C10535k)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        c10535k.f44698a.addPath(((C10535k) interfaceC10511T).f44698a, C10333c.m16533f(0L), C10333c.m16534g(0L));
    }

    /* renamed from: c */
    public static void m16449c(InterfaceC10511T interfaceC10511T, C10334d c10334d) {
        C10535k c10535k = (C10535k) interfaceC10511T;
        float f8 = c10334d.f44135a;
        if (!Float.isNaN(f8)) {
            float f9 = c10334d.f44136b;
            if (!Float.isNaN(f9)) {
                float f10 = c10334d.f44137c;
                if (!Float.isNaN(f10)) {
                    float f11 = c10334d.f44138d;
                    if (!Float.isNaN(f11)) {
                        if (c10535k.f44699b == null) {
                            c10535k.f44699b = new RectF();
                        }
                        RectF rectF = c10535k.f44699b;
                        AbstractC5444k.m9025e(rectF);
                        rectF.set(f8, f9, f10, f11);
                        RectF rectF2 = c10535k.f44699b;
                        AbstractC5444k.m9025e(rectF2);
                        c10535k.f44698a.addRect(rectF2, AbstractC10513V.m16903m(1));
                        return;
                    }
                }
            }
        }
        throw new IllegalStateException("Invalid rectangle, make sure no value is NaN");
    }

    /* renamed from: d */
    public static void m16450d(InterfaceC10511T interfaceC10511T, C10335e c10335e) {
        C10535k c10535k = (C10535k) interfaceC10511T;
        if (c10535k.f44699b == null) {
            c10535k.f44699b = new RectF();
        }
        RectF rectF = c10535k.f44699b;
        AbstractC5444k.m9025e(rectF);
        float f8 = c10335e.f44142d;
        rectF.set(c10335e.f44139a, c10335e.f44140b, c10335e.f44141c, f8);
        if (c10535k.f44700c == null) {
            c10535k.f44700c = new float[8];
        }
        float[] fArr = c10535k.f44700c;
        AbstractC5444k.m9025e(fArr);
        long j8 = c10335e.f44143e;
        fArr[0] = AbstractC10331a.m16523b(j8);
        fArr[1] = AbstractC10331a.m16524c(j8);
        long j9 = c10335e.f44144f;
        fArr[2] = AbstractC10331a.m16523b(j9);
        fArr[3] = AbstractC10331a.m16524c(j9);
        long j10 = c10335e.f44145g;
        fArr[4] = AbstractC10331a.m16523b(j10);
        fArr[5] = AbstractC10331a.m16524c(j10);
        long j11 = c10335e.f44146h;
        fArr[6] = AbstractC10331a.m16523b(j11);
        fArr[7] = AbstractC10331a.m16524c(j11);
        RectF rectF2 = c10535k.f44699b;
        AbstractC5444k.m9025e(rectF2);
        float[] fArr2 = c10535k.f44700c;
        AbstractC5444k.m9025e(fArr2);
        c10535k.f44698a.addRoundRect(rectF2, fArr2, AbstractC10513V.m16903m(1));
    }

    /* renamed from: e */
    public static /* synthetic */ void m16451e(InterfaceC10742d interfaceC10742d, long j8, float f8, long j9, C10746h c10746h, int i8) {
        if ((i8 & 4) != 0) {
            j9 = interfaceC10742d.mo2898R();
        }
        long j10 = j9;
        AbstractC10743e abstractC10743e = c10746h;
        if ((i8 & 16) != 0) {
            abstractC10743e = C10745g.f45705a;
        }
        interfaceC10742d.mo2907w(j8, f8, j10, abstractC10743e);
    }

    /* renamed from: f */
    public static void m16452f(InterfaceC10742d interfaceC10742d, C10532h c10532h, long j8, long j9, long j10, float f8, AbstractC10549y abstractC10549y, int i8, int i9) {
        long m6332g = (i9 & 4) != 0 ? AbstractC3487a.m6332g(c10532h.f44691a.getWidth(), c10532h.f44691a.getHeight()) : j8;
        interfaceC10742d.mo2906f0(c10532h, 0L, m6332g, (i9 & 8) != 0 ? 0L : j9, (i9 & 16) != 0 ? m6332g : j10, (i9 & 32) != 0 ? 1.0f : f8, (i9 & 128) != 0 ? null : abstractC10549y, (i9 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? 1 : i8);
    }

    /* renamed from: i */
    public static /* synthetic */ void m16455i(InterfaceC10742d interfaceC10742d, InterfaceC10511T interfaceC10511T, AbstractC10543s abstractC10543s, float f8, C10746h c10746h, int i8) {
        float f9 = (i8 & 4) != 0 ? 1.0f : f8;
        AbstractC10743e abstractC10743e = c10746h;
        if ((i8 & 8) != 0) {
            abstractC10743e = C10745g.f45705a;
        }
        interfaceC10742d.mo2901b0(interfaceC10511T, abstractC10543s, f9, abstractC10743e, (i8 & 32) != 0 ? 3 : 0);
    }

    /* renamed from: j */
    public static /* synthetic */ void m16456j(InterfaceC10742d interfaceC10742d, InterfaceC10511T interfaceC10511T, long j8, AbstractC10743e abstractC10743e, int i8) {
        if ((i8 & 8) != 0) {
            abstractC10743e = C10745g.f45705a;
        }
        interfaceC10742d.mo2891D(interfaceC10511T, j8, abstractC10743e);
    }

    /* renamed from: k */
    public static /* synthetic */ void m16457k(InterfaceC10742d interfaceC10742d, AbstractC10543s abstractC10543s, long j8, long j9, float f8, AbstractC10743e abstractC10743e, C10539o c10539o, int i8) {
        if ((i8 & 2) != 0) {
            j8 = 0;
        }
        long j10 = j8;
        interfaceC10742d.mo2893G(abstractC10543s, j10, (i8 & 4) != 0 ? m16447a(interfaceC10742d.mo2902c(), j10) : j9, (i8 & 8) != 0 ? 1.0f : f8, (i8 & 16) != 0 ? C10745g.f45705a : abstractC10743e, (i8 & 32) != 0 ? null : c10539o, (i8 & 64) != 0 ? 3 : 6);
    }

    /* renamed from: l */
    public static /* synthetic */ void m16458l(InterfaceC10742d interfaceC10742d, long j8, long j9, long j10, float f8, C10746h c10746h, int i8, int i9) {
        long j11 = (i9 & 2) != 0 ? 0L : j9;
        interfaceC10742d.mo2899X(j8, j11, (i9 & 4) != 0 ? m16447a(interfaceC10742d.mo2902c(), j11) : j10, (i9 & 8) != 0 ? 1.0f : f8, (i9 & 16) != 0 ? C10745g.f45705a : c10746h, (i9 & 64) != 0 ? 3 : i8);
    }

    /* renamed from: m */
    public static void m16459m(C1353I c1353i, AbstractC10543s abstractC10543s, long j8, long j9, long j10, AbstractC10743e abstractC10743e, int i8) {
        if ((i8 & 2) != 0) {
            j8 = 0;
        }
        long j11 = j8;
        c1353i.m2904e(abstractC10543s, j11, (i8 & 4) != 0 ? m16447a(c1353i.mo2902c(), j11) : j9, j10, 1.0f, (i8 & 32) != 0 ? C10745g.f45705a : abstractC10743e);
    }

    /* renamed from: n */
    public static void m16460n(InterfaceC10742d interfaceC10742d, long j8, long j9, long j10, long j11, C10746h c10746h, int i8) {
        long j12 = (i8 & 2) != 0 ? 0L : j9;
        interfaceC10742d.mo2896P(j8, j12, (i8 & 4) != 0 ? m16447a(interfaceC10742d.mo2902c(), j12) : j10, j11, (i8 & 16) != 0 ? C10745g.f45705a : c10746h, (i8 & 128) != 0 ? 3 : 8);
    }

    /* renamed from: o */
    public static float m16461o(float f8, float f9, float f10, float f11) {
        return ((f8 * f9) + f10) * f11;
    }

    /* renamed from: p */
    public static int m16462p(int i8, int i9, List list) {
        return (list.hashCode() + i8) * i9;
    }

    /* renamed from: q */
    public static C0013n m16463q(C5155q c5155q) {
        C0013n c0013n = new C0013n();
        c5155q.m8525i0(c0013n);
        return c0013n;
    }

    /* renamed from: r */
    public static C1134c m16464r(C3208b c3208b, C3208b c3208b2) {
        c3208b.getClass();
        return new C1134c(0, c3208b2);
    }

    /* renamed from: s */
    public static Object m16465s(C5155q c5155q, boolean z8, int i8, InterfaceC5122Z interfaceC5122Z) {
        c5155q.m8536q(z8);
        c5155q.m8506Y(i8);
        return interfaceC5122Z.getValue();
    }

    /* renamed from: t */
    public static Object m16466t(Bundle bundle, String str, String str2, String str3, String str4) {
        AbstractC5444k.m9028h(bundle, str);
        AbstractC5444k.m9028h(str2, str3);
        return bundle.get(str4);
    }

    /* renamed from: u */
    public static String m16467u(int i8, String str) {
        return str + i8;
    }

    /* renamed from: v */
    public static String m16468v(long j8, String str) {
        return str + j8;
    }

    /* renamed from: w */
    public static String m16469w(String str, float f8, String str2) {
        return str + f8 + str2;
    }

    /* renamed from: x */
    public static StringBuilder m16470x(String str, int i8, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i8);
        sb.append(str2);
        return sb;
    }

    /* renamed from: y */
    public static Map m16471y(String str, String str2) {
        return AbstractC1125G.m2225d0(new C0911j(str, str2));
    }

    /* renamed from: z */
    public static void m16472z(int i8, int i9, int i10, int i11, int i12) {
        AbstractC10108l.m16107J(i8);
        AbstractC10108l.m16107J(i9);
        AbstractC10108l.m16107J(i10);
        AbstractC10108l.m16107J(i11);
        AbstractC10108l.m16107J(i12);
    }
}
