package p162T;

import p179V.AbstractC4837r;
import p188W.C5154p0;
import p188W.C5155q;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p295i0.InterfaceC7738q;
import p316k1.AbstractC8970b;
import p407v.AbstractC11323A;
import p407v.AbstractC11365d;
import p407v.C11326B0;
import p407v.C11401v;
import p415w.C11633D0;

/* renamed from: T.x3 */
/* loaded from: classes3.dex */
public abstract class AbstractC4448x3 {

    /* renamed from: a */
    public static final float f17183a = 90;

    /* renamed from: b */
    public static final C11326B0 f17184b;

    /* renamed from: c */
    public static final C11326B0 f17185c;

    static {
        C11401v c11401v = AbstractC11323A.f48058a;
        f17184b = AbstractC11365d.m18587r(250, 0, c11401v, 2);
        f17185c = AbstractC11365d.m18587r(250, 0, c11401v, 2);
    }

    /* renamed from: a */
    public static final void m7518a(int i8, InterfaceC7738q interfaceC7738q, long j8, long j9, float f8, C6928a c6928a, C6928a c6928a2, C6928a c6928a3, C5155q c5155q, int i9) {
        long m7493d;
        int i10;
        C6928a m12224b;
        C6928a c6928a4;
        c5155q.m8509a0(-497821003);
        int i11 = i9 | (c5155q.m8516e(i8) ? 4 : 2) | 197632;
        if ((4793491 & i11) == 4793490 && c5155q.m8487E()) {
            c5155q.m8500S();
            m7493d = j9;
            c6928a4 = c6928a;
        } else {
            c5155q.m8502U();
            if ((i9 & 1) == 0 || c5155q.m8485C()) {
                C4418r3 c4418r3 = C4418r3.f17048a;
                m7493d = AbstractC4380k0.m7493d(AbstractC4837r.f19387c, c5155q);
                i10 = i11 & (-7169);
                m12224b = AbstractC6929b.m12224b(-913748678, new C4423s3(i8), c5155q);
            } else {
                c5155q.m8500S();
                m7493d = j9;
                i10 = i11 & (-7169);
                m12224b = c6928a;
            }
            c5155q.m8537r();
            m7519b(i8, m12224b, interfaceC7738q, j8, m7493d, f8, c6928a2, c6928a3, AbstractC8970b.m15009J(c5155q), c5155q, (i10 & 14) | 14355888);
            c6928a4 = m12224b;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4428t3(i8, interfaceC7738q, j8, m7493d, f8, c6928a4, c6928a2, c6928a3, i9);
        }
    }

    /* renamed from: b */
    public static final void m7519b(int i8, C6928a c6928a, InterfaceC7738q interfaceC7738q, long j8, long j9, float f8, C6928a c6928a2, C6928a c6928a3, C11633D0 c11633d0, C5155q c5155q, int i9) {
        int i10;
        c5155q.m8509a0(-955409947);
        if ((i9 & 6) == 0) {
            i10 = (c5155q.m8516e(i8) ? 4 : 2) | i9;
        } else {
            i10 = i9;
        }
        if ((i9 & 48) == 0) {
            i10 |= c5155q.m8524i(c6928a) ? 32 : 16;
        }
        if ((i9 & 384) == 0) {
            i10 |= c5155q.m8520g(interfaceC7738q) ? 256 : 128;
        }
        if ((i9 & 3072) == 0) {
            i10 |= c5155q.m8518f(j8) ? 2048 : 1024;
        }
        if ((i9 & 24576) == 0) {
            i10 |= c5155q.m8518f(j9) ? 16384 : 8192;
        }
        if ((196608 & i9) == 0) {
            i10 |= c5155q.m8514d(f8) ? 131072 : 65536;
        }
        if ((1572864 & i9) == 0) {
            i10 |= c5155q.m8524i(c6928a2) ? 1048576 : 524288;
        }
        if ((i9 & 12582912) == 0) {
            i10 |= c5155q.m8524i(c6928a3) ? 8388608 : 4194304;
        }
        if ((100663296 & i9) == 0) {
            i10 |= c5155q.m8520g(c11633d0) ? 67108864 : 33554432;
        }
        if ((38347923 & i10) == 38347922 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8502U();
            if ((i9 & 1) != 0 && !c5155q.m8485C()) {
                c5155q.m8500S();
            }
            c5155q.m8537r();
            int i11 = ((i10 >> 6) & 14) | 12582912;
            int i12 = i10 >> 3;
            AbstractC4358f3.m7462a(interfaceC7738q, null, j8, j9, 0.0f, 0.0f, null, AbstractC6929b.m12224b(-1572959552, new C4438v3(c11633d0, f8, c6928a3, c6928a2, c6928a, i8), c5155q), c5155q, (i12 & 7168) | i11 | (i12 & 896), 114);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4443w3(i8, c6928a, interfaceC7738q, j8, j9, f8, c6928a2, c6928a3, c11633d0, i9);
        }
    }
}
