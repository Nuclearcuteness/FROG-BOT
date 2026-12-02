package p415w;

import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p350o0.C10334d;
import p350o0.C10336f;
import p359p0.AbstractC10510S;
import p359p0.C10508P;
import p359p0.InterfaceC10521b0;

/* renamed from: w.a */
/* loaded from: classes.dex */
public final class C11656a implements InterfaceC10521b0 {

    /* renamed from: m */
    public final /* synthetic */ int f49374m;

    @Override // p359p0.InterfaceC10521b0
    /* renamed from: x */
    public AbstractC10510S mo1084x(long j8, EnumC6458m enumC6458m, InterfaceC6447b interfaceC6447b) {
        switch (this.f49374m) {
            case 1:
                float mo611N = interfaceC6447b.mo611N(AbstractC11626A.f49286a);
                return new C10508P(new C10334d(0.0f, -mo611N, C10336f.m16555e(j8), C10336f.m16552b(j8) + mo611N));
            default:
                float mo611N2 = interfaceC6447b.mo611N(AbstractC11626A.f49286a);
                return new C10508P(new C10334d(-mo611N2, 0.0f, C10336f.m16555e(j8) + mo611N2, C10336f.m16552b(j8)));
        }
    }
}
