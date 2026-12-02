package p150R4;

import p041E6.C0900B;
import p109M4.C3057n0;
import p186V6.InterfaceC5040a;
import p188W.InterfaceC5122Z;

/* renamed from: R4.f */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3882f implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f14134m;

    /* renamed from: n */
    public final /* synthetic */ boolean f14135n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5040a f14136o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f14137p;

    public /* synthetic */ C3882f(boolean z8, InterfaceC5040a interfaceC5040a, InterfaceC5122Z interfaceC5122Z, int i8) {
        this.f14134m = i8;
        this.f14135n = z8;
        this.f14136o = interfaceC5040a;
        this.f14137p = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f14134m) {
            case 0:
                if (this.f14135n) {
                    InterfaceC5040a interfaceC5040a = this.f14136o;
                    if (interfaceC5040a != null) {
                        interfaceC5040a.mo15a();
                    }
                } else {
                    this.f14137p.setValue(Boolean.TRUE);
                }
                break;
            case 1:
                if (this.f14135n) {
                    InterfaceC5040a interfaceC5040a2 = this.f14136o;
                    if (interfaceC5040a2 != null) {
                        interfaceC5040a2.mo15a();
                    }
                } else {
                    this.f14137p.setValue(Boolean.TRUE);
                }
                break;
            default:
                if (this.f14135n) {
                    InterfaceC5122Z interfaceC5122Z = this.f14137p;
                    if (!((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                        C3057n0.f11008a.m5415e("WatchScreen TV back armed");
                        interfaceC5122Z.setValue(Boolean.TRUE);
                        break;
                    }
                }
                this.f14136o.mo15a();
        }
        return C0900B.f3255a;
    }
}
