package p078J;

import java.util.List;
import p017C.C0414n;
import p041E6.C0911j;
import p050F6.C1157z;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p137Q0.AbstractC3626g;
import p137Q0.C3623d;
import p137Q0.C3625f;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7739r;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;

/* renamed from: J.g */
/* loaded from: classes3.dex */
public abstract class AbstractC1857g {

    /* renamed from: a */
    public static final C0911j f6626a;

    static {
        C1157z c1157z = C1157z.f3959m;
        f6626a = new C0911j(c1157z, c1157z);
    }

    /* renamed from: a */
    public static final void m3916a(C3625f c3625f, List list, C5155q c5155q, int i8) {
        c5155q.m8509a0(-1794596951);
        int i9 = (i8 & 6) == 0 ? (c5155q.m8520g(c3625f) ? 4 : 2) | i8 : i8;
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8524i(list) ? 32 : 16;
        }
        if ((i9 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                C3623d c3623d = (C3623d) list.get(i10);
                InterfaceC5045f interfaceC5045f = (InterfaceC5045f) c3623d.f13143a;
                C1855f c1855f = C1855f.f6622a;
                C7735n c7735n = C7735n.f31624m;
                int i11 = c5155q.f20740P;
                InterfaceC5142j0 m8533n = c5155q.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, c7735n);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j = C1390k.f4891b;
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8532m(c1388j);
                } else {
                    c5155q.m8531l0();
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, c1855f);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
                C1386i c1386i = C1390k.f4896g;
                if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i11))) {
                    AbstractC10303E.m16437A(i11, c5155q, i11, c1386i);
                }
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                interfaceC5045f.mo360e(c3625f.subSequence(c3623d.f13144b, c3623d.f13145c).f13147m, c5155q, 0);
                c5155q.m8536q(true);
            }
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0414n(c3625f, list, i8, 3);
        }
    }

    /* renamed from: b */
    public static final boolean m3917b(C3625f c3625f) {
        int length = c3625f.f13147m.length();
        List list = c3625f.f13150p;
        if (list != null) {
            int size = list.size();
            for (int i8 = 0; i8 < size; i8++) {
                C3623d c3623d = (C3623d) list.get(i8);
                if ((c3623d.f13143a instanceof String) && AbstractC5444k.m9023c("androidx.compose.foundation.text.inlineContent", c3623d.f13146d) && AbstractC3626g.m6749c(0, length, c3623d.f13144b, c3623d.f13145c)) {
                    return true;
                }
            }
        }
        return false;
    }
}
