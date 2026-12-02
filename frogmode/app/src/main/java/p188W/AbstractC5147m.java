package p188W;

import androidx.lifecycle.AbstractC6201Y;
import androidx.lifecycle.InterfaceC6204a0;
import androidx.lifecycle.InterfaceC6230w;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import p001A0.C0020b;
import p008B.AbstractC0203L;
import p017C.C0399L;
import p106M1.C2998c;
import p129P.AbstractC3488b;
import p129P.AbstractC3489c;
import p195W6.AbstractC5444k;
import p195W6.C5438e;
import p222a.AbstractC5852a;
import p235b1.C6300b;
import p235b1.InterfaceC6311m;
import p244c1.AbstractC6452g;
import p244c1.AbstractC6453h;
import p244c1.C6460o;
import p244c1.C6461p;
import p244c1.InterfaceC6447b;
import p253d1.AbstractC6820b;
import p253d1.InterfaceC6819a;
import p295i0.C7732k;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p333m0.AbstractC10102f;
import p340m7.C10207e;
import p350o0.C10336f;

/* renamed from: W.m */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC5147m {
    /* renamed from: A */
    public static void m8422A(C5155q c5155q, boolean z8, boolean z9, boolean z10) {
        c5155q.m8536q(z8);
        c5155q.m8536q(z9);
        c5155q.m8536q(z10);
    }

    /* renamed from: B */
    public static void m8423B(C5130d0 c5130d0, int i8) {
        c5130d0.m8390g(c5130d0.m8389f() + i8);
    }

    /* renamed from: C */
    public static void m8424C(StringBuilder sb, int i8, String str, int i9, String str2) {
        sb.append(i8);
        sb.append(str);
        sb.append(i9);
        sb.append(str2);
    }

    /* renamed from: D */
    public static void m8425D(StringBuilder sb, int i8, String str, String str2, String str3) {
        sb.append(i8);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    /* renamed from: E */
    public static /* synthetic */ boolean m8426E(Object obj) {
        return obj != null;
    }

    /* renamed from: F */
    public static String m8427F(String str, String str2) {
        return str + str2;
    }

    /* renamed from: G */
    public static String m8428G(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    /* renamed from: H */
    public static void m8429H(StringBuilder sb, int i8, String str, String str2, String str3) {
        sb.append(i8);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        AbstractC5157r.m8585g0(sb.toString());
        throw null;
    }

    /* renamed from: a */
    public static AbstractC6201Y m8430a(InterfaceC6204a0 interfaceC6204a0, C5438e c5438e, C2998c c2998c) {
        return interfaceC6204a0.mo3668c(AbstractC3489c.m6444X(c5438e), c2998c);
    }

    /* renamed from: b */
    public static InterfaceC6311m m8431b(InterfaceC6311m interfaceC6311m, InterfaceC6311m interfaceC6311m2) {
        boolean z8 = interfaceC6311m2 instanceof C6300b;
        if (z8 && (interfaceC6311m instanceof C6300b)) {
            return new C6300b(((C6300b) interfaceC6311m2).f25475a, AbstractC5852a.m9680s(((C6300b) interfaceC6311m2).f25476b, new C0399L(17, interfaceC6311m)));
        }
        return (!z8 || (interfaceC6311m instanceof C6300b)) ? (z8 || !(interfaceC6311m instanceof C6300b)) ? interfaceC6311m2.mo10874d(new C0020b(26, interfaceC6311m)) : interfaceC6311m : interfaceC6311m2;
    }

    /* renamed from: c */
    public static void m8432c(InterfaceC6230w interfaceC6230w) {
        AbstractC5444k.m9028h(interfaceC6230w, "owner");
    }

    /* renamed from: d */
    public static int m8433d(float f8, InterfaceC6447b interfaceC6447b) {
        float mo627y = interfaceC6447b.mo627y(f8);
        if (Float.isInfinite(mo627y)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(mo627y);
    }

    /* renamed from: e */
    public static InterfaceC7738q m8434e(InterfaceC7738q interfaceC7738q, InterfaceC7738q interfaceC7738q2) {
        return interfaceC7738q2 == C7735n.f31624m ? interfaceC7738q : new C7732k(interfaceC7738q, interfaceC7738q2);
    }

    /* renamed from: f */
    public static float m8435f(long j8, InterfaceC6447b interfaceC6447b) {
        float m11153c;
        float mo625p;
        if (!C6461p.m11155a(C6460o.m11152b(j8), 4294967296L)) {
            AbstractC6453h.m11078G("Only Sp can convert to Px");
            throw null;
        }
        float[] fArr = AbstractC6820b.f27296a;
        if (interfaceC6447b.mo625p() >= 1.03f) {
            InterfaceC6819a m12140a = AbstractC6820b.m12140a(interfaceC6447b.mo625p());
            m11153c = C6460o.m11153c(j8);
            if (m12140a != null) {
                return m12140a.mo11150b(m11153c);
            }
            mo625p = interfaceC6447b.mo625p();
        } else {
            m11153c = C6460o.m11153c(j8);
            mo625p = interfaceC6447b.mo625p();
        }
        return mo625p * m11153c;
    }

    /* renamed from: g */
    public static long m8436g(long j8, InterfaceC6447b interfaceC6447b) {
        if (j8 != 9205357640488583168L) {
            return AbstractC3488b.m6390d(interfaceC6447b.mo624k0(C10336f.m16555e(j8)), interfaceC6447b.mo624k0(C10336f.m16552b(j8)));
        }
        return 9205357640488583168L;
    }

    /* renamed from: h */
    public static float m8437h(long j8, InterfaceC6447b interfaceC6447b) {
        if (C6461p.m11155a(C6460o.m11152b(j8), 4294967296L)) {
            return interfaceC6447b.mo627y(interfaceC6447b.mo610H(j8));
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    /* renamed from: i */
    public static long m8438i(long j8, InterfaceC6447b interfaceC6447b) {
        if (j8 != 9205357640488583168L) {
            return AbstractC10102f.m16043J(interfaceC6447b.mo627y(AbstractC6452g.m11071b(j8)), interfaceC6447b.mo627y(AbstractC6452g.m11070a(j8)));
        }
        return 9205357640488583168L;
    }

    /* renamed from: j */
    public static long m8439j(float f8, InterfaceC6447b interfaceC6447b) {
        float[] fArr = AbstractC6820b.f27296a;
        if (!(interfaceC6447b.mo625p() >= 1.03f)) {
            return AbstractC3488b.m6380U(f8 / interfaceC6447b.mo625p(), 4294967296L);
        }
        InterfaceC6819a m12140a = AbstractC6820b.m12140a(interfaceC6447b.mo625p());
        return AbstractC3488b.m6380U(m12140a != null ? m12140a.mo11149a(f8) : f8 / interfaceC6447b.mo625p(), 4294967296L);
    }

    /* renamed from: k */
    public static C5171y m8440k(C10207e c10207e, C5155q c5155q) {
        C5171y c5171y = new C5171y(c10207e);
        c5155q.m8525i0(c5171y);
        return c5171y;
    }

    /* renamed from: l */
    public static Object m8441l(int i8, ArrayList arrayList) {
        return arrayList.get(arrayList.size() - i8);
    }

    /* renamed from: m */
    public static String m8442m(String str, String str2) {
        return str + str2;
    }

    /* renamed from: n */
    public static String m8443n(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    /* renamed from: o */
    public static String m8444o(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    /* renamed from: p */
    public static String m8445p(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    /* renamed from: q */
    public static String m8446q(StringBuilder sb, int i8, char c6) {
        sb.append(i8);
        sb.append(c6);
        return sb.toString();
    }

    /* renamed from: r */
    public static String m8447r(StringBuilder sb, String str, char c6) {
        sb.append(str);
        sb.append(c6);
        return sb.toString();
    }

    /* renamed from: s */
    public static String m8448s(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    /* renamed from: t */
    public static StringBuilder m8449t(long j8, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(j8);
        sb.append(str2);
        return sb;
    }

    /* renamed from: u */
    public static StringBuilder m8450u(String str, int i8, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(i8);
        sb.append(str4);
        return sb;
    }

    /* renamed from: v */
    public static StringBuilder m8451v(String str, String str2) {
        AbstractC5444k.m9027g(str, str2);
        return new StringBuilder();
    }

    /* renamed from: w */
    public static StringBuilder m8452w(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    /* renamed from: x */
    public static ArrayList m8453x(String str, LinkedHashMap linkedHashMap) {
        ArrayList arrayList = new ArrayList();
        linkedHashMap.put(str, arrayList);
        return arrayList;
    }

    /* renamed from: y */
    public static /* synthetic */ void m8454y(int i8) {
        if (i8 != 0) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException();
        AbstractC5444k.m9031k(nullPointerException, AbstractC5444k.class.getName());
        throw nullPointerException;
    }

    /* renamed from: z */
    public static /* synthetic */ void m8455z(int i8, String str) {
        if (i8 == 0) {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String name = AbstractC5444k.class.getName();
            int i9 = 0;
            while (!stackTrace[i9].getClassName().equals(name)) {
                i9++;
            }
            while (stackTrace[i9].getClassName().equals(name)) {
                i9++;
            }
            StackTraceElement stackTraceElement = stackTrace[i9];
            StringBuilder m519t = AbstractC0203L.m519t("Parameter specified as non-null is null: method ", stackTraceElement.getClassName(), ".", stackTraceElement.getMethodName(), ", parameter ");
            m519t.append(str);
            NullPointerException nullPointerException = new NullPointerException(m519t.toString());
            AbstractC5444k.m9031k(nullPointerException, AbstractC5444k.class.getName());
            throw nullPointerException;
        }
    }
}
