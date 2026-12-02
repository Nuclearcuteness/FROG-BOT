package p300i5;

import p058G5.C1315r;
import p109M4.C3057n0;
import p110M5.InterfaceC3092k;
import p110M5.InterfaceC3093l;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;

/* renamed from: i5.k */
/* loaded from: classes3.dex */
public final class C8140k implements InterfaceC3093l {

    /* renamed from: a */
    public static final C8140k f34682a = new C8140k();

    @Override // p110M5.InterfaceC3093l
    /* renamed from: a */
    public final void mo2782a(InterfaceC3092k interfaceC3092k) {
        C1315r c1315r = (C1315r) interfaceC3092k;
        AbstractC5444k.m9028h(c1315r, "result");
        if (c1315r.mo2778a().f26697m <= 0) {
            return;
        }
        AbstractC10303E.m16439C("PlayerSurface Cast subtitle selection failed status=", c1315r.mo2778a().f26697m, C3057n0.f11008a);
    }
}
