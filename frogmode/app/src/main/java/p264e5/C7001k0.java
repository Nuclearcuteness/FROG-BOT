package p264e5;

import androidx.compose.foundation.layout.C6077c;
import p008B.InterfaceC0262w;
import p041E6.C0900B;
import p070I0.AbstractC1652w0;
import p150R4.C3926n3;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5115V0;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p244c1.C6448c;
import p244c1.InterfaceC6447b;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p300i5.AbstractC7998V2;
import p300i5.AbstractC8154l3;
import p399u.InterfaceC11202y;

/* renamed from: e5.k0 */
/* loaded from: classes3.dex */
public final class C7001k0 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f28188m;

    /* renamed from: n */
    public final /* synthetic */ C6928a f28189n;

    public /* synthetic */ C7001k0(C6928a c6928a, int i8) {
        this.f28188m = i8;
        this.f28189n = c6928a;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        float f8;
        switch (this.f28188m) {
            case 0:
                ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC11202y) obj, "$this$AnimatedVisibility");
                this.f28189n.mo3i((C5155q) obj2, 6);
                break;
            case 1:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0262w) obj, "$this$BadgedBox");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    this.f28189n.mo3i(c5155q, 0);
                }
                break;
            case 2:
                C6077c c6077c = (C6077c) obj;
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h(c6077c, "$this$BoxWithConstraints");
                if ((intValue2 & 6) == 0) {
                    intValue2 |= c5155q2.m8520g(c6077c) ? 4 : 2;
                }
                if ((intValue2 & 19) == 18 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    C5115V0 c5115v0 = AbstractC1652w0.f5726f;
                    InterfaceC6447b interfaceC6447b = (InterfaceC6447b) c5155q2.m8530l(c5115v0);
                    float m10204c = c6077c.m10204c();
                    if (Float.compare(m10204c, 0) > 0) {
                        float f9 = AbstractC7998V2.f33540d;
                        if (Float.compare(m10204c, f9) < 0) {
                            f8 = m10204c / f9;
                            if (f8 < 0.75f) {
                                f8 = 0.75f;
                            }
                            AbstractC5157r.m8572a(c5115v0.mo8381a(new C6448c(interfaceC6447b.mo615b() * f8, interfaceC6447b.mo625p())), AbstractC6929b.m12224b(-75276732, new C3926n3(this.f28189n, 6), c5155q2), c5155q2, 56);
                        }
                    }
                    f8 = 1.0f;
                    AbstractC5157r.m8572a(c5115v0.mo8381a(new C6448c(interfaceC6447b.mo615b() * f8, interfaceC6447b.mo625p())), AbstractC6929b.m12224b(-75276732, new C3926n3(this.f28189n, 6), c5155q2), c5155q2, 56);
                }
                break;
            default:
                C6077c c6077c2 = (C6077c) obj;
                C5155q c5155q3 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h(c6077c2, "$this$PlayerChromeBox");
                if ((intValue3 & 6) == 0) {
                    intValue3 |= c5155q3.m8520g(c6077c2) ? 4 : 2;
                }
                if ((intValue3 & 19) == 18 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    this.f28189n.mo358l(c6077c2, Boolean.valueOf(AbstractC8154l3.m13772a((int) c6077c2.m10204c(), (int) c6077c2.m10203b()).f34703l), c5155q3, Integer.valueOf(intValue3 & 14));
                }
                break;
        }
        return C0900B.f3255a;
    }
}
