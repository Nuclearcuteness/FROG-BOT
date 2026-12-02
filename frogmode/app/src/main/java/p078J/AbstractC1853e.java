package p078J;

import androidx.compose.foundation.layout.AbstractC6079e;
import p008B.C0208P;
import p112N.InterfaceC3138l;
import p121O0.AbstractC3225m;
import p153R7.AbstractC4002a;
import p170U.C4602N;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p261e0.AbstractC6929b;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;

/* renamed from: J.e */
/* loaded from: classes3.dex */
public abstract class AbstractC1853e {

    /* renamed from: a */
    public static final float f6617a;

    /* renamed from: b */
    public static final float f6618b;

    static {
        float f8 = 25;
        f6617a = f8;
        f6618b = (f8 * 2.0f) / 2.4142137f;
    }

    /* renamed from: a */
    public static final void m3913a(InterfaceC3138l interfaceC3138l, InterfaceC7738q interfaceC7738q, long j8, C5155q c5155q, int i8) {
        int i9;
        c5155q.m8509a0(1776202187);
        int i10 = (c5155q.m8520g(interfaceC3138l) ? 4 : 2) | i8 | (c5155q.m8520g(interfaceC7738q) ? 32 : 16) | 128;
        if ((i10 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8502U();
            if ((i8 & 1) == 0 || c5155q.m8485C()) {
                i9 = i10 & (-897);
                j8 = 9205357640488583168L;
            } else {
                c5155q.m8500S();
                i9 = i10 & (-897);
            }
            c5155q.m8537r();
            int i11 = i9 & 14;
            boolean z8 = i11 == 4;
            Object m8497O = c5155q.m8497O();
            if (z8 || m8497O == C5145l.f20694a) {
                m8497O = new C0208P(10, interfaceC3138l);
                c5155q.m8525i0(m8497O);
            }
            AbstractC4002a.m7159a(interfaceC3138l, C7723b.f31600n, AbstractC6929b.m12224b(-1653527038, new C4602N(j8, AbstractC3225m.m5612a(interfaceC7738q, false, (InterfaceC5042c) m8497O), 2), c5155q), c5155q, i11 | 432);
        }
        long j9 = j8;
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C1845a(interfaceC3138l, interfaceC7738q, j9, i8);
        }
    }

    /* renamed from: b */
    public static final void m3914b(int i8, int i9, C5155q c5155q, InterfaceC7738q interfaceC7738q) {
        int i10;
        c5155q.m8509a0(694251107);
        int i11 = i9 & 1;
        if (i11 != 0) {
            i10 = i8 | 6;
        } else if ((i8 & 6) == 0) {
            i10 = (c5155q.m8520g(interfaceC7738q) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i10 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            if (i11 != 0) {
                interfaceC7738q = C7735n.f31624m;
            }
            AbstractC4759u.m7893n(c5155q, AbstractC7739r.m13358a(AbstractC6079e.m10222m(interfaceC7738q, f6618b, f6617a), C1851d.f6612o));
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C1847b(interfaceC7738q, i8, i9);
        }
    }
}
