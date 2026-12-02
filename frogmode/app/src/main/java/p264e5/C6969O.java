package p264e5;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;

/* renamed from: e5.O */
/* loaded from: classes3.dex */
public final /* synthetic */ class C6969O implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f27966m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f27967n;

    /* renamed from: o */
    public final /* synthetic */ C6961I0 f27968o;

    /* renamed from: p */
    public final /* synthetic */ int f27969p;

    public /* synthetic */ C6969O(InterfaceC5040a interfaceC5040a, C6961I0 c6961i0, int i8, int i9) {
        this.f27966m = i9;
        this.f27967n = interfaceC5040a;
        this.f27968o = c6961i0;
        this.f27969p = i8;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f27966m) {
            case 0:
                this.f27967n.mo15a();
                this.f27968o.m12250E(Integer.valueOf(this.f27969p));
                break;
            default:
                this.f27967n.mo15a();
                this.f27968o.m12275z(Integer.valueOf(this.f27969p));
                break;
        }
        return C0900B.f3255a;
    }
}
