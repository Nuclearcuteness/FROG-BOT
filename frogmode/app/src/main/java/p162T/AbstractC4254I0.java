package p162T;

import androidx.compose.foundation.AbstractC6073h;
import p004A3.C0149w;
import p112N.AbstractC3126X;
import p112N.C3125W;
import p154S.AbstractC4033z;
import p188W.AbstractC5157r;
import p188W.C5108S;
import p188W.C5145l;
import p188W.C5150n0;
import p188W.C5154p0;
import p188W.C5155q;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p359p0.C10548x;
import p415w.InterfaceC11657a0;

/* renamed from: T.I0 */
/* loaded from: classes.dex */
public abstract class AbstractC4254I0 {
    static {
        new C5108S(C4375j0.f16822t);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x003e  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7402a(C4370i0 c4370i0, C4442w2 c4442w2, C4272L3 c4272l3, C6928a c6928a, C5155q c5155q, int i8, int i9) {
        C4442w2 c4442w22;
        int i10;
        C4272L3 c4272l32;
        int i11;
        int i12;
        C4442w2 c4442w23;
        C4272L3 c4272l33;
        boolean m8518f;
        Object m8497O;
        char c6;
        char c8;
        C4442w2 c4442w24;
        C4272L3 c4272l34;
        c5155q.m8509a0(-2127166334);
        int i13 = (c5155q.m8520g(c4370i0) ? 4 : 2) | i8;
        if ((i9 & 2) == 0) {
            c4442w22 = c4442w2;
            if (c5155q.m8520g(c4442w22)) {
                i10 = 32;
                int i14 = i13 | i10;
                if ((i9 & 4) != 0) {
                    c4272l32 = c4272l3;
                    if (c5155q.m8520g(c4272l32)) {
                        i11 = 256;
                        i12 = i14 | i11;
                        if ((i8 & 3072) == 0) {
                            i12 |= c5155q.m8524i(c6928a) ? 2048 : 1024;
                        }
                        if ((i12 & 1171) == 1170 || !c5155q.m8487E()) {
                            c5155q.m8502U();
                            if ((i8 & 1) != 0 || c5155q.m8485C()) {
                                C4442w2 c4442w25 = (i9 & 2) != 0 ? (C4442w2) c5155q.m8530l(AbstractC4447x2.f17182a) : c4442w22;
                                if ((i9 & 4) != 0) {
                                    c4442w23 = c4442w25;
                                    c4272l33 = (C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a);
                                    c5155q.m8537r();
                                    InterfaceC11657a0 m7481a = AbstractC4367h2.m7481a(false, 0.0f, 0L, c5155q, 0, 7);
                                    long j8 = c4370i0.f16768a;
                                    m8518f = c5155q.m8518f(j8);
                                    m8497O = c5155q.m8497O();
                                    if (!m8518f || m8497O == C5145l.f20694a) {
                                        c6 = 1;
                                        c8 = 2;
                                        m8497O = new C3125W(j8, C10548x.m17061c(0.4f, j8));
                                        c5155q.m8525i0(m8497O);
                                    } else {
                                        c6 = 1;
                                        c8 = 2;
                                    }
                                    C5150n0 mo8381a = AbstractC4380k0.f16860a.mo8381a(c4370i0);
                                    C5150n0 mo8381a2 = AbstractC6073h.f24371a.mo8381a(m7481a);
                                    C5150n0 mo8381a3 = AbstractC4033z.f14806a.mo8381a(C4385l0.f16884a);
                                    C5150n0 mo8381a4 = AbstractC4447x2.f17182a.mo8381a(c4442w23);
                                    C5150n0 mo8381a5 = AbstractC3126X.f11199a.mo8381a((C3125W) m8497O);
                                    C5150n0 mo8381a6 = AbstractC4277M3.f16205a.mo8381a(c4272l33);
                                    C5150n0[] c5150n0Arr = new C5150n0[6];
                                    c5150n0Arr[0] = mo8381a;
                                    c5150n0Arr[c6] = mo8381a2;
                                    c5150n0Arr[c8] = mo8381a3;
                                    c5150n0Arr[3] = mo8381a4;
                                    c5150n0Arr[4] = mo8381a5;
                                    c5150n0Arr[5] = mo8381a6;
                                    AbstractC5157r.m8574b(c5150n0Arr, AbstractC6929b.m12224b(-1066563262, new C0149w(c4272l33, 11, c6928a), c5155q), c5155q, 56);
                                    c4442w24 = c4442w23;
                                    c4272l34 = c4272l33;
                                } else {
                                    c4442w23 = c4442w25;
                                }
                            } else {
                                c5155q.m8500S();
                                c4442w23 = c4442w22;
                            }
                            c4272l33 = c4272l32;
                            c5155q.m8537r();
                            InterfaceC11657a0 m7481a2 = AbstractC4367h2.m7481a(false, 0.0f, 0L, c5155q, 0, 7);
                            long j82 = c4370i0.f16768a;
                            m8518f = c5155q.m8518f(j82);
                            m8497O = c5155q.m8497O();
                            if (m8518f) {
                            }
                            c6 = 1;
                            c8 = 2;
                            m8497O = new C3125W(j82, C10548x.m17061c(0.4f, j82));
                            c5155q.m8525i0(m8497O);
                            C5150n0 mo8381a7 = AbstractC4380k0.f16860a.mo8381a(c4370i0);
                            C5150n0 mo8381a22 = AbstractC6073h.f24371a.mo8381a(m7481a2);
                            C5150n0 mo8381a32 = AbstractC4033z.f14806a.mo8381a(C4385l0.f16884a);
                            C5150n0 mo8381a42 = AbstractC4447x2.f17182a.mo8381a(c4442w23);
                            C5150n0 mo8381a52 = AbstractC3126X.f11199a.mo8381a((C3125W) m8497O);
                            C5150n0 mo8381a62 = AbstractC4277M3.f16205a.mo8381a(c4272l33);
                            C5150n0[] c5150n0Arr2 = new C5150n0[6];
                            c5150n0Arr2[0] = mo8381a7;
                            c5150n0Arr2[c6] = mo8381a22;
                            c5150n0Arr2[c8] = mo8381a32;
                            c5150n0Arr2[3] = mo8381a42;
                            c5150n0Arr2[4] = mo8381a52;
                            c5150n0Arr2[5] = mo8381a62;
                            AbstractC5157r.m8574b(c5150n0Arr2, AbstractC6929b.m12224b(-1066563262, new C0149w(c4272l33, 11, c6928a), c5155q), c5155q, 56);
                            c4442w24 = c4442w23;
                            c4272l34 = c4272l33;
                        } else {
                            c5155q.m8500S();
                            c4442w24 = c4442w22;
                            c4272l34 = c4272l32;
                        }
                        C5154p0 m8541v = c5155q.m8541v();
                        if (m8541v != null) {
                            m8541v.f20721d = new C4249H0(c4370i0, c4442w24, c4272l34, c6928a, i8, i9, 0);
                            return;
                        }
                        return;
                    }
                } else {
                    c4272l32 = c4272l3;
                }
                i11 = 128;
                i12 = i14 | i11;
                if ((i8 & 3072) == 0) {
                }
                if ((i12 & 1171) == 1170) {
                }
                c5155q.m8502U();
                if ((i8 & 1) != 0) {
                }
                if ((i9 & 2) != 0) {
                }
                if ((i9 & 4) != 0) {
                }
            }
        } else {
            c4442w22 = c4442w2;
        }
        i10 = 16;
        int i142 = i13 | i10;
        if ((i9 & 4) != 0) {
        }
        i11 = 128;
        i12 = i142 | i11;
        if ((i8 & 3072) == 0) {
        }
        if ((i12 & 1171) == 1170) {
        }
        c5155q.m8502U();
        if ((i8 & 1) != 0) {
        }
        if ((i9 & 2) != 0) {
        }
        if ((i9 & 4) != 0) {
        }
    }
}
