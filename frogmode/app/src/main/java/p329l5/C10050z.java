package p329l5;

import java.util.List;
import p041E6.C0900B;
import p050F6.AbstractC1148q;
import p093K6.InterfaceC2717d;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p322k7.InterfaceC9519i;

/* renamed from: l5.z */
/* loaded from: classes3.dex */
public final class C10050z implements InterfaceC9519i {

    /* renamed from: m */
    public final /* synthetic */ InterfaceC5122Z f43136m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f43137n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f43138o;

    /* renamed from: p */
    public final /* synthetic */ C5130d0 f43139p;

    /* renamed from: q */
    public final /* synthetic */ C5130d0 f43140q;

    public C10050z(InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, C5130d0 c5130d0, C5130d0 c5130d02) {
        this.f43136m = interfaceC5122Z;
        this.f43137n = interfaceC5122Z2;
        this.f43138o = interfaceC5122Z3;
        this.f43139p = c5130d0;
        this.f43140q = c5130d02;
    }

    @Override // p322k7.InterfaceC9519i
    /* renamed from: j */
    public final Object mo2j(Object obj, InterfaceC2717d interfaceC2717d) {
        if (((Number) obj).intValue() >= AbstractC1148q.m2344g0((List) this.f43136m.getValue()) - 3 && ((Boolean) this.f43137n.getValue()).booleanValue() && !((Boolean) this.f43138o.getValue()).booleanValue()) {
            C5130d0 c5130d0 = this.f43139p;
            int m8389f = c5130d0.m8389f();
            C5130d0 c5130d02 = this.f43140q;
            if (m8389f > c5130d02.m8389f()) {
                c5130d02.m8390g(c5130d0.m8389f());
            }
        }
        return C0900B.f3255a;
    }
}
