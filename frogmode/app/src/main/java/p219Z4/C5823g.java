package p219Z4;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p293h7.C7636F0;
import p293h7.C7703r;
import p322k7.C9528m0;

/* renamed from: Z4.g */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5823g implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f22990m;

    /* renamed from: n */
    public final /* synthetic */ C5841y f22991n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5040a f22992o;

    public /* synthetic */ C5823g(C5841y c5841y, InterfaceC5040a interfaceC5040a, int i8) {
        this.f22990m = i8;
        this.f22991n = c5841y;
        this.f22992o = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f22990m) {
            case 0:
                C5841y c5841y = this.f22991n;
                C7636F0 c7636f0 = c5841y.f23038e;
                if (c7636f0 != null) {
                    c7636f0.mo13203c(null);
                }
                c5841y.f23038e = null;
                c5841y.m9625j();
                C5827k c5827k = C5827k.f23006a;
                C9528m0 c9528m0 = c5841y.f23035b;
                c9528m0.getClass();
                c9528m0.m15773k(null, c5827k);
                this.f22992o.mo15a();
                break;
            default:
                C7703r c7703r = this.f22991n.f23039f;
                if (c7703r != null) {
                    c7703r.m13344c0(Boolean.FALSE);
                }
                this.f22992o.mo15a();
                break;
        }
        return C0900B.f3255a;
    }
}
