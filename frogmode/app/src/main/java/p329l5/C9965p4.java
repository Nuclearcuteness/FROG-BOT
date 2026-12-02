package p329l5;

import p041E6.C0900B;
import p041E6.C0911j;
import p186V6.InterfaceC5040a;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p193W4.C5411w;
import p241b7.AbstractC6437i;
import p320k5.AbstractC9460y4;
import p320k5.C9181U7;
import p320k5.C9243b5;

/* renamed from: l5.p4 */
/* loaded from: classes3.dex */
public final class C9965p4 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f42622m = 0;

    /* renamed from: n */
    public final /* synthetic */ int f42623n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f42624o;

    /* renamed from: p */
    public final /* synthetic */ Object f42625p;

    /* renamed from: q */
    public final /* synthetic */ Object f42626q;

    /* renamed from: r */
    public final /* synthetic */ Object f42627r;

    public C9965p4(int i8, C5411w c5411w, C5130d0 c5130d0, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2) {
        this.f42623n = i8;
        this.f42625p = c5411w;
        this.f42626q = c5130d0;
        this.f42624o = interfaceC5122Z;
        this.f42627r = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f42622m) {
            case 0:
                ((C5130d0) this.f42626q).m8390g(this.f42623n);
                this.f42624o.setValue(AbstractC9460y4.m15694a((C5411w) this.f42625p));
                ((InterfaceC5122Z) this.f42627r).setValue(Boolean.FALSE);
                break;
            default:
                int i8 = ((C9243b5) this.f42625p).f38964a;
                AbstractC6437i.m11046v((C0911j) this.f42626q, (C9181U7) this.f42627r, this.f42623n, this.f42624o, i8);
                break;
        }
        return C0900B.f3255a;
    }

    public C9965p4(C9243b5 c9243b5, C0911j c0911j, C9181U7 c9181u7, int i8, InterfaceC5122Z interfaceC5122Z) {
        this.f42625p = c9243b5;
        this.f42626q = c0911j;
        this.f42627r = c9181u7;
        this.f42623n = i8;
        this.f42624o = interfaceC5122Z;
    }
}
