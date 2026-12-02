package p407v;

import p043F.C0972k;
import p129P.AbstractC3488b;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5113U0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p244c1.C6450e;
import p313j7.InterfaceC8951i;
import p333m0.AbstractC10102f;

/* renamed from: v.g */
/* loaded from: classes.dex */
public abstract class AbstractC11371g {

    /* renamed from: a */
    public static final C11368e0 f48261a = AbstractC11365d.m18586q(0.0f, 0.0f, 7, null);

    /* renamed from: b */
    public static final C11368e0 f48262b;

    static {
        Object obj = AbstractC11344K0.f48129a;
        f48262b = AbstractC11365d.m18586q(0.0f, 0.0f, 3, new C6450e(0.1f));
        AbstractC10102f.m16043J(0.5f, 0.5f);
        AbstractC10102f.m16042I(0.5f, 0.5f);
        Object obj2 = AbstractC11344K0.f48129a;
    }

    /* renamed from: a */
    public static final InterfaceC5113U0 m18590a(float f8, C11326B0 c11326b0, String str, C5155q c5155q, int i8, int i9) {
        InterfaceC11381l interfaceC11381l = c11326b0;
        if ((i9 & 2) != 0) {
            interfaceC11381l = f48262b;
        }
        InterfaceC11381l interfaceC11381l2 = interfaceC11381l;
        if ((i9 & 4) != 0) {
            str = "DpAnimation";
        }
        return m18592c(new C6450e(f8), AbstractC11330D0.f48072c, interfaceC11381l2, null, str, c5155q, ((i8 << 3) & 896) | ((i8 << 6) & 57344), 8);
    }

    /* renamed from: b */
    public static final InterfaceC5113U0 m18591b(float f8, InterfaceC11325B interfaceC11325B, String str, C5155q c5155q, int i8, int i9) {
        int i10 = i9 & 2;
        C11368e0 c11368e0 = f48261a;
        if (i10 != 0) {
            interfaceC11325B = c11368e0;
        }
        if ((i9 & 8) != 0) {
            str = "FloatAnimation";
        }
        String str2 = str;
        if (interfaceC11325B == c11368e0) {
            c5155q.m8506Y(1125598679);
            boolean m8514d = c5155q.m8514d(0.01f);
            Object m8497O = c5155q.m8497O();
            if (m8514d || m8497O == C5145l.f20694a) {
                m8497O = AbstractC11365d.m18586q(0.0f, 0.0f, 3, Float.valueOf(0.01f));
                c5155q.m8525i0(m8497O);
            }
            interfaceC11325B = (C11368e0) m8497O;
            c5155q.m8536q(false);
        } else {
            c5155q.m8506Y(1125708605);
            c5155q.m8536q(false);
        }
        return m18592c(Float.valueOf(f8), AbstractC11330D0.f48070a, interfaceC11325B, Float.valueOf(0.01f), str2, c5155q, (i8 & 14) | ((i8 << 3) & 57344), 0);
    }

    /* renamed from: c */
    public static final InterfaceC5113U0 m18592c(Object obj, C11328C0 c11328c0, InterfaceC11381l interfaceC11381l, Float f8, String str, C5155q c5155q, int i8, int i9) {
        Object obj2 = C5145l.f20694a;
        if ((i9 & 8) != 0) {
            f8 = null;
        }
        Object m8497O = c5155q.m8497O();
        if (m8497O == obj2) {
            m8497O = AbstractC5157r.m8564S(null, C5112U.f20651r);
            c5155q.m8525i0(m8497O);
        }
        InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
        Object m8497O2 = c5155q.m8497O();
        if (m8497O2 == obj2) {
            m8497O2 = new C11363c(obj, c11328c0, f8);
            c5155q.m8525i0(m8497O2);
        }
        C11363c c11363c = (C11363c) m8497O2;
        InterfaceC5122Z m8571Z = AbstractC5157r.m8571Z(null, c5155q);
        if (f8 != null && (interfaceC11381l instanceof C11368e0)) {
            C11368e0 c11368e0 = (C11368e0) interfaceC11381l;
            if (!AbstractC5444k.m9023c(c11368e0.f48251c, f8)) {
                interfaceC11381l = new C11368e0(c11368e0.f48249a, c11368e0.f48250b, f8);
            }
        }
        InterfaceC5122Z m8571Z2 = AbstractC5157r.m8571Z(interfaceC11381l, c5155q);
        Object m8497O3 = c5155q.m8497O();
        if (m8497O3 == obj2) {
            m8497O3 = AbstractC3488b.m6384a(-1, 6, null);
            c5155q.m8525i0(m8497O3);
        }
        InterfaceC8951i interfaceC8951i = (InterfaceC8951i) m8497O3;
        boolean m8524i = c5155q.m8524i(interfaceC8951i) | ((((i8 & 14) ^ 6) > 4 && c5155q.m8524i(obj)) || (6 & i8) == 4);
        Object m8497O4 = c5155q.m8497O();
        if (m8524i || m8497O4 == obj2) {
            m8497O4 = new C0972k(interfaceC8951i, 8, obj);
            c5155q.m8525i0(m8497O4);
        }
        AbstractC5157r.m8591k((InterfaceC5040a) m8497O4, c5155q);
        boolean m8524i2 = c5155q.m8524i(interfaceC8951i) | c5155q.m8524i(c11363c) | c5155q.m8520g(m8571Z2) | c5155q.m8520g(m8571Z);
        Object m8497O5 = c5155q.m8497O();
        if (m8524i2 || m8497O5 == obj2) {
            Object c11369f = new C11369f(interfaceC8951i, c11363c, m8571Z2, m8571Z, null);
            c5155q.m8525i0(c11369f);
            m8497O5 = c11369f;
        }
        AbstractC5157r.m8584g((InterfaceC5044e) m8497O5, c5155q, interfaceC8951i);
        InterfaceC5113U0 interfaceC5113U0 = (InterfaceC5113U0) interfaceC5122Z.getValue();
        return interfaceC5113U0 == null ? c11363c.f48220c : interfaceC5113U0;
    }
}
