package p170U;

import p008B.AbstractC0203L;
import p137Q0.C3617M;
import p137Q0.C3642w;
import p137Q0.C3644y;
import p162T.AbstractC4237E3;
import p162T.AbstractC4425t0;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5150n0;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.C5173z;

/* renamed from: U.t */
/* loaded from: classes.dex */
public abstract class AbstractC4633t {

    /* renamed from: a */
    public static final C3644y f17963a = new C3644y(null, new C3642w());

    /* renamed from: a */
    public static final void m7683a(long j8, C3617M c3617m, InterfaceC5044e interfaceC5044e, C5155q c5155q, int i8) {
        int i9;
        c5155q.m8509a0(-716124955);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8518f(j8) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8520g(c3617m) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8524i(interfaceC5044e) ? 256 : 128;
        }
        if ((i9 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C5173z c5173z = AbstractC4237E3.f15929a;
            AbstractC5157r.m8574b(new C5150n0[]{AbstractC0203L.m505f(j8, AbstractC4425t0.f17068a), c5173z.mo8381a(((C3617M) c5155q.m8530l(c5173z)).m6727d(c3617m))}, interfaceC5044e, c5155q, ((i9 >> 3) & 112) | 8);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4598J(j8, c3617m, interfaceC5044e, i8);
        }
    }
}
