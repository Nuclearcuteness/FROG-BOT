package p078J;

import p008B.AbstractC0203L;
import p137Q0.C3625f;
import p188W.AbstractC5147m;
import p189W0.C5184J;
import p189W0.C5206t;
import p189W0.InterfaceC5186L;
import p189W0.InterfaceC5207u;

/* renamed from: J.Y0 */
/* loaded from: classes3.dex */
public abstract class AbstractC1842Y0 {

    /* renamed from: a */
    public static final C1836V0 f6591a = new C1836V0(C5206t.f20950a, 0, 0);

    /* renamed from: a */
    public static final C5184J m3894a(InterfaceC5186L interfaceC5186L, C3625f c3625f) {
        InterfaceC5207u interfaceC5207u;
        C5184J mo188h = interfaceC5186L.mo188h(c3625f);
        int length = c3625f.f13147m.length();
        C3625f c3625f2 = mo188h.f20898a;
        int length2 = c3625f2.f13147m.length();
        int min = Math.min(length, 100);
        int i8 = 0;
        while (true) {
            interfaceC5207u = mo188h.f20899b;
            if (i8 >= min) {
                break;
            }
            m3895b(interfaceC5207u.mo3886e(i8), length2, i8);
            i8++;
        }
        m3895b(interfaceC5207u.mo3886e(length), length2, length);
        int min2 = Math.min(length2, 100);
        for (int i9 = 0; i9 < min2; i9++) {
            m3896c(interfaceC5207u.mo3885d(i9), length, i9);
        }
        m3896c(interfaceC5207u.mo3885d(length2), length, length2);
        return new C5184J(c3625f2, new C1836V0(interfaceC5207u, c3625f.f13147m.length(), c3625f2.f13147m.length()));
    }

    /* renamed from: b */
    public static final void m3895b(int i8, int i9, int i10) {
        if (i8 < 0 || i8 > i9) {
            throw new IllegalStateException(AbstractC5147m.m8446q(AbstractC0203L.m517r(i10, i8, "OffsetMapping.originalToTransformed returned invalid mapping: ", " -> ", " is not in range of transformed text [0, "), i9, ']').toString());
        }
    }

    /* renamed from: c */
    public static final void m3896c(int i8, int i9, int i10) {
        if (i8 < 0 || i8 > i9) {
            throw new IllegalStateException(AbstractC5147m.m8446q(AbstractC0203L.m517r(i10, i8, "OffsetMapping.transformedToOriginal returned invalid mapping: ", " -> ", " is not in range of original text [0, "), i9, ']').toString());
        }
    }
}
