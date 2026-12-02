package p268f0;

import java.util.LinkedHashMap;
import java.util.Map;
import p008B.C0247o0;
import p041E6.C0900B;
import p044F0.C1020d0;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5157r;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p247c4.C6505n;
import p261e0.C6928a;

/* renamed from: f0.h */
/* loaded from: classes.dex */
public final class C7066h implements InterfaceC7061c {

    /* renamed from: d */
    public static final C6505n f28423d;

    /* renamed from: a */
    public final Map f28424a;

    /* renamed from: b */
    public final LinkedHashMap f28425b = new LinkedHashMap();

    /* renamed from: c */
    public InterfaceC7069k f28426c;

    static {
        C7062d c7062d = C7062d.f28410o;
        C7063e c7063e = C7063e.f28413o;
        C6505n c6505n = AbstractC7073o.f28434a;
        f28423d = new C6505n(c7062d, c7063e);
    }

    public C7066h(Map map) {
        this.f28424a = map;
    }

    @Override // p268f0.InterfaceC7061c
    /* renamed from: b */
    public final void mo1554b(Object obj, C6928a c6928a, C5155q c5155q, int i8) {
        int i9;
        c5155q.m8509a0(-1198538093);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8524i(obj) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8524i(c6928a) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8524i(this) ? 256 : 128;
        }
        if ((i9 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8511b0(obj);
            Object m8497O = c5155q.m8497O();
            Object obj2 = C5145l.f20694a;
            if (m8497O == obj2) {
                InterfaceC7069k interfaceC7069k = this.f28426c;
                if (!(interfaceC7069k != null ? interfaceC7069k.mo1553a(obj) : true)) {
                    throw new IllegalArgumentException(("Type of the key " + obj + " is not supported. On Android you can only use types which can be stored inside the Bundle.").toString());
                }
                m8497O = new C7064f(this, obj);
                c5155q.m8525i0(m8497O);
            }
            C7064f c7064f = (C7064f) m8497O;
            AbstractC5157r.m8572a(AbstractC7071m.f28433a.mo8381a(c7064f.f28418c), c6928a, c5155q, (i9 & 112) | 8);
            C0900B c0900b = C0900B.f3255a;
            boolean m8524i = c5155q.m8524i(this) | c5155q.m8524i(obj) | c5155q.m8524i(c7064f);
            Object m8497O2 = c5155q.m8497O();
            if (m8524i || m8497O2 == obj2) {
                m8497O2 = new C0247o0(this, obj, c7064f, 4);
                c5155q.m8525i0(m8497O2);
            }
            AbstractC5157r.m8576c(c0900b, (InterfaceC5042c) m8497O2, c5155q);
            if (c5155q.f20764x && c5155q.f20730F.f20527i == c5155q.f20765y) {
                c5155q.f20765y = -1;
                c5155q.f20764x = false;
            }
            c5155q.m8536q(false);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C1020d0(this, obj, c6928a, i8, 3);
        }
    }

    @Override // p268f0.InterfaceC7061c
    /* renamed from: e */
    public final void mo1557e(Object obj) {
        C7064f c7064f = (C7064f) this.f28425b.get(obj);
        if (c7064f != null) {
            c7064f.f28417b = false;
        } else {
            this.f28424a.remove(obj);
        }
    }
}
