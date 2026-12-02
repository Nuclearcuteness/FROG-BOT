package p264e5;

import p041E6.C0900B;
import p141Q4.C3679c;
import p186V6.InterfaceC5040a;

/* renamed from: e5.Y */
/* loaded from: classes3.dex */
public final /* synthetic */ class C6978Y implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f28022m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f28023n;

    /* renamed from: o */
    public final /* synthetic */ C3679c f28024o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5040a f28025p;

    public /* synthetic */ C6978Y(C3679c c3679c, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2) {
        this.f28022m = 2;
        this.f28024o = c3679c;
        this.f28023n = interfaceC5040a;
        this.f28025p = interfaceC5040a2;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f28022m) {
            case 0:
                this.f28023n.mo15a();
                if (this.f28024o.m6847i()) {
                    this.f28025p.mo15a();
                }
                break;
            case 1:
                this.f28023n.mo15a();
                if (this.f28024o.m6847i()) {
                    this.f28025p.mo15a();
                }
                break;
            default:
                (this.f28024o.m6847i() ? this.f28023n : this.f28025p).mo15a();
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C6978Y(InterfaceC5040a interfaceC5040a, C3679c c3679c, InterfaceC5040a interfaceC5040a2, int i8) {
        this.f28022m = i8;
        this.f28023n = interfaceC5040a;
        this.f28024o = c3679c;
        this.f28025p = interfaceC5040a2;
    }
}
