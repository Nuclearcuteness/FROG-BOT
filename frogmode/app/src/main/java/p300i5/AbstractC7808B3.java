package p300i5;

import androidx.compose.foundation.layout.AbstractC6079e;
import p041E6.C0900B;
import p129P.AbstractC3488b;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5115V0;
import p188W.C5154p0;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p239b5.C6365P;
import p261e0.C6928a;
import p295i0.InterfaceC7738q;

/* renamed from: i5.B3 */
/* loaded from: classes3.dex */
public abstract class AbstractC7808B3 {

    /* renamed from: a */
    public static final C5115V0 f31995a = new C5115V0(new C6365P(14));

    /* renamed from: a */
    public static final void m13453a(final String str, final float f8, final float f9, final InterfaceC7738q interfaceC7738q, final C6928a c6928a, C5155q c5155q, final int i8) {
        int i9;
        AbstractC5444k.m9028h(str, "title");
        c5155q.m8509a0(-1085933861);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(str) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8514d(f8) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8514d(f9) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i9 |= c5155q.m8520g(interfaceC7738q) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i9 |= c5155q.m8524i(c6928a) ? 16384 : 8192;
        }
        if ((i9 & 9363) == 9362 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC3488b.m6400i((String) c5155q.m8530l(f31995a), str, AbstractC6079e.m10227r(AbstractC6079e.m10218i(interfaceC7738q, 0.0f, f8, 1), 0.0f, f9, 1), null, c6928a, c5155q, ((i9 << 3) & 112) | (i9 & 57344), 8);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e() { // from class: i5.A3
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                    C6928a c6928a2 = c6928a;
                    AbstractC7808B3.m13453a(str, f8, f9, interfaceC7738q, c6928a2, (C5155q) obj, m8587h0);
                    return C0900B.f3255a;
                }
            };
        }
    }
}
