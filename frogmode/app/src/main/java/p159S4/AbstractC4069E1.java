package p159S4;

import android.opengl.Matrix;
import com.google.android.gms.internal.cast.C6684c2;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p169T7.AbstractC4587d;
import p170U.C4631r;
import p170U.C4632s;
import p187V7.AbstractC5065q;
import p187V7.C5060l;
import p188W.C5128c0;
import p188W.C5130d0;
import p188W.C5132e0;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p199X1.AbstractC5622e;
import p205X7.InterfaceC5698u;
import p214Z.C5780a;
import p223a0.AbstractC5855c;
import p236b2.C6332r;
import p270f2.InterfaceC7104P;
import p384s.C10825e;

/* renamed from: S4.E1 */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC4069E1 {
    /* renamed from: A */
    public static /* synthetic */ String m7214A(int i8) {
        switch (i8) {
            case 1:
                return "Doctype";
            case 2:
                return "StartTag";
            case 3:
                return "EndTag";
            case 4:
                return "Comment";
            case 5:
                return "Character";
            case 6:
                return "XmlDecl";
            case 7:
                return "EOF";
            default:
                return "null";
        }
    }

    /* renamed from: a */
    public static float[] m7215a(InterfaceC7104P interfaceC7104P, long j8) {
        float[] fArr = new float[9];
        interfaceC7104P.mo12442b().getValues(fArr);
        float[] fArr2 = new float[16];
        fArr2[10] = 1.0f;
        int i8 = 0;
        while (i8 < 3) {
            int i9 = 0;
            while (i9 < 3) {
                fArr2[((i8 == 2 ? 3 : i8) * 4) + (i9 == 2 ? 3 : i9)] = fArr[(i8 * 3) + i9];
                i9++;
            }
            i8++;
        }
        float[] fArr3 = new float[16];
        Matrix.transposeM(fArr3, 0, fArr2, 0);
        return fArr3;
    }

    /* renamed from: b */
    public static Float m7216b(C5128c0 c5128c0) {
        return Float.valueOf(c5128c0.m8386f());
    }

    /* renamed from: c */
    public static Integer m7217c(C5130d0 c5130d0) {
        return Integer.valueOf(c5130d0.m8389f());
    }

    /* renamed from: d */
    public static Long m7218d(C5132e0 c5132e0) {
        return Long.valueOf(c5132e0.m8391f());
    }

    /* renamed from: e */
    public static void m7219e(C5128c0 c5128c0, Object obj) {
        c5128c0.m8387g(((Number) obj).floatValue());
    }

    /* renamed from: f */
    public static void m7220f(C5130d0 c5130d0, Object obj) {
        c5130d0.m8390g(((Number) obj).intValue());
    }

    /* renamed from: g */
    public static void m7221g(C5132e0 c5132e0, Object obj) {
        c5132e0.m8392g(((Number) obj).longValue());
    }

    /* renamed from: h */
    public static C5780a m7222h(AbstractC5855c abstractC5855c, int i8, int i9) {
        return new C5780a(abstractC5855c, i8, i9);
    }

    /* renamed from: i */
    public static void m7223i(InterfaceC5698u interfaceC5698u, AbstractC5065q abstractC5065q) {
        AbstractC4587d.m7631I(abstractC5065q);
        AbstractC5065q abstractC5065q2 = abstractC5065q;
        int i8 = 0;
        while (abstractC5065q2 != null) {
            C5060l c5060l = abstractC5065q2.f20497m;
            int size = c5060l != null ? c5060l.f20479q.size() : 0;
            AbstractC5065q m8300x = abstractC5065q2.m8300x();
            interfaceC5698u.mo261m(i8, abstractC5065q2);
            if (c5060l == null || abstractC5065q2.f20497m != null) {
                if (abstractC5065q2.mo8270l() > 0) {
                    abstractC5065q2 = (AbstractC5065q) abstractC5065q2.mo8273q().get(0);
                    i8++;
                } else {
                    while (abstractC5065q2.m8300x() == null && i8 > 0) {
                        interfaceC5698u.mo260l(i8, abstractC5065q2);
                        abstractC5065q2 = abstractC5065q2.f20497m;
                        i8--;
                    }
                    interfaceC5698u.mo260l(i8, abstractC5065q2);
                    if (abstractC5065q2 == abstractC5065q) {
                        return;
                    } else {
                        abstractC5065q2 = abstractC5065q2.m8300x();
                    }
                }
            } else if (size == c5060l.f20479q.size()) {
                abstractC5065q2 = (AbstractC5065q) ((ArrayList) c5060l.mo8273q()).get(abstractC5065q2.m8292O());
            } else if (m8300x == null) {
                do {
                    i8--;
                    interfaceC5698u.mo260l(i8, c5060l);
                    if (c5060l == abstractC5065q) {
                        break;
                    }
                    if (c5060l.m8300x() != null) {
                        abstractC5065q2 = c5060l.m8300x();
                        break;
                    }
                    c5060l = c5060l.f20497m;
                } while (c5060l != null);
                abstractC5065q2 = c5060l;
                if (abstractC5065q2 == abstractC5065q || abstractC5065q2 == null) {
                    return;
                }
            } else {
                abstractC5065q2 = m8300x;
            }
        }
    }

    /* renamed from: j */
    public static void m7224j(C4631r c4631r, float f8) {
        C4632s c4632s = c4631r.f17948a;
        c4632s.f17958j.m8387g(f8);
        c4632s.f17959k.m8387g(0.0f);
    }

    /* renamed from: k */
    public static long m7225k(C6332r c6332r) {
        byte[] bArr = (byte[]) c6332r.f25576b.get("exo_len");
        if (bArr != null) {
            return ByteBuffer.wrap(bArr).getLong();
        }
        return -1L;
    }

    /* renamed from: l */
    public static /* synthetic */ int m7226l() {
        return (int) (((-1) & 4294967295L) / (4294967295L & 10));
    }

    /* renamed from: m */
    public static /* synthetic */ int m7227m(int i8, int i9) {
        return Integer.compare(i8 ^ Integer.MIN_VALUE, i9 ^ Integer.MIN_VALUE);
    }

    /* renamed from: n */
    public static int m7228n(int i8, int i9, int i10) {
        return C6684c2.m11915T(i8) + i9 + i10;
    }

    /* renamed from: o */
    public static Integer m7229o(C5130d0 c5130d0, C5155q c5155q, int i8) {
        Integer valueOf = Integer.valueOf(c5130d0.m8389f());
        c5155q.m8506Y(i8);
        return valueOf;
    }

    /* renamed from: p */
    public static String m7230p(long j8, String str, StringBuilder sb) {
        sb.append(j8);
        sb.append(str);
        return sb.toString();
    }

    /* renamed from: q */
    public static String m7231q(String str, int i8, String str2) {
        return str + str2 + i8;
    }

    /* renamed from: r */
    public static void m7232r(int i8, HashMap hashMap, String str, int i9, String str2) {
        hashMap.put(str, Integer.valueOf(i8));
        hashMap.put(str2, Integer.valueOf(i9));
    }

    /* renamed from: s */
    public static void m7233s(int i8, C10825e c10825e, String str, int i9, String str2) {
        c10825e.put(str, Integer.valueOf(i8));
        c10825e.put(str2, Integer.valueOf(i9));
    }

    /* renamed from: t */
    public static /* synthetic */ void m7234t(Object obj) {
        throw new ClassCastException();
    }

    /* renamed from: u */
    public static void m7235u(String str, int i8, String str2) {
        AbstractC5622e.m9364k(str2, str + i8);
    }

    /* renamed from: v */
    public static void m7236v(String str, String str2, String str3) {
        AbstractC5622e.m9364k(str3, str + str2);
    }

    /* renamed from: w */
    public static /* synthetic */ void m7237w(List list) {
        if (list != null) {
            throw new ClassCastException();
        }
    }

    /* renamed from: x */
    public static boolean m7238x(C5155q c5155q, int i8, InterfaceC5122Z interfaceC5122Z) {
        c5155q.m8536q(false);
        c5155q.m8506Y(i8);
        return c5155q.m8520g(interfaceC5122Z);
    }

    /* renamed from: y */
    public static boolean m7239y(C5155q c5155q, boolean z8, int i8, List list) {
        c5155q.m8536q(z8);
        c5155q.m8506Y(i8);
        return c5155q.m8520g(list);
    }

    /* renamed from: z */
    public static /* synthetic */ boolean m7240z(Map.Entry entry) {
        return entry != null;
    }
}
