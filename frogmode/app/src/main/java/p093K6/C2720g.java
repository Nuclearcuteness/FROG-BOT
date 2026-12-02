package p093K6;

import p041E6.C0900B;
import p129P.AbstractC3487a;
import p133P4.AbstractC3524o;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p420w4.AbstractC11802e0;

/* renamed from: K6.g */
/* loaded from: classes.dex */
public final /* synthetic */ class C2720g implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f9705m;

    public /* synthetic */ C2720g() {
        this.f9705m = 0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C2716c c2716c;
        switch (this.f9705m) {
            case 0:
                InterfaceC2723j interfaceC2723j = (InterfaceC2723j) obj;
                InterfaceC2721h interfaceC2721h = (InterfaceC2721h) obj2;
                AbstractC5444k.m9028h(interfaceC2723j, "acc");
                AbstractC5444k.m9028h(interfaceC2721h, "element");
                InterfaceC2723j mo3359E = interfaceC2723j.mo3359E(interfaceC2721h.getKey());
                C2724k c2724k = C2724k.f9706m;
                if (mo3359E != c2724k) {
                    C2718e c2718e = C2718e.f9704m;
                    InterfaceC2719f interfaceC2719f = (InterfaceC2719f) mo3359E.mo3363z(c2718e);
                    if (interfaceC2719f == null) {
                        c2716c = new C2716c(interfaceC2721h, mo3359E);
                    } else {
                        InterfaceC2723j mo3359E2 = mo3359E.mo3359E(c2718e);
                        if (mo3359E2 == c2724k) {
                            break;
                        } else {
                            c2716c = new C2716c(interfaceC2719f, new C2716c(interfaceC2721h, mo3359E2));
                        }
                    }
                    break;
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                AbstractC3487a.m6322b(AbstractC5157r.m8587h0(1), (C5155q) obj);
                break;
            case 2:
                ((Integer) obj2).getClass();
                AbstractC3524o.m6506b(AbstractC5157r.m8587h0(1), (C5155q) obj);
                break;
            default:
                ((Integer) obj2).getClass();
                AbstractC11802e0.m19020e(AbstractC5157r.m8587h0(1), (C5155q) obj);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C2720g(int i8, int i9) {
        this.f9705m = i9;
    }
}
