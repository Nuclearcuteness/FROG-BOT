package p164T1;

import p058G5.C1315r;
import p110M5.InterfaceC3092k;
import p110M5.InterfaceC3093l;
import p181V1.AbstractC4881d;
import p199X1.AbstractC5622e;
import p349o.AbstractC10303E;

/* renamed from: T1.i */
/* loaded from: classes3.dex */
public final class C4479i implements InterfaceC3093l {

    /* renamed from: a */
    public final /* synthetic */ int f17310a;

    /* renamed from: b */
    public final /* synthetic */ C4481k f17311b;

    public /* synthetic */ C4479i(C4481k c4481k, int i8) {
        this.f17310a = i8;
        this.f17311b = c4481k;
    }

    @Override // p110M5.InterfaceC3093l
    /* renamed from: a */
    public final void mo2782a(InterfaceC3092k interfaceC3092k) {
        switch (this.f17310a) {
            case 0:
                C4481k c4481k = this.f17311b;
                if (c4481k.f17325H != null) {
                    c4481k.m7538n1(this);
                    c4481k.f17349y.m9383b();
                    break;
                }
                break;
            case 1:
                C4481k c4481k2 = this.f17311b;
                if (c4481k2.f17325H != null) {
                    c4481k2.m7537m1(this);
                    c4481k2.f17349y.m9383b();
                    break;
                }
                break;
            case 2:
                C4481k c4481k3 = this.f17311b;
                if (c4481k3.f17325H != null) {
                    c4481k3.m7539o1(this);
                    c4481k3.f17349y.m9383b();
                    break;
                }
                break;
            case 3:
                C4481k c4481k4 = this.f17311b;
                if (c4481k4.f17325H != null) {
                    c4481k4.m7541q1(this);
                    c4481k4.f17349y.m9383b();
                    break;
                }
                break;
            default:
                int i8 = ((C1315r) interfaceC3092k).mo2778a().f26697m;
                if (i8 != 0 && i8 != 2103) {
                    StringBuilder m16470x = AbstractC10303E.m16470x("Seek failed. Error code ", i8, ": ");
                    m16470x.append(AbstractC4881d.m8069C(i8));
                    AbstractC5622e.m9357d("CastPlayer", m16470x.toString());
                }
                C4481k c4481k5 = this.f17311b;
                int i9 = c4481k5.f17332O - 1;
                c4481k5.f17332O = i9;
                if (i9 == 0) {
                    c4481k5.f17330M = c4481k5.f17333P;
                    c4481k5.f17333P = -1;
                    c4481k5.f17334Q = -9223372036854775807L;
                    break;
                }
                break;
        }
    }
}
