package p150R4;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;

/* renamed from: R4.u1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3959u1 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f14536m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5042c f14537n;

    /* renamed from: o */
    public final /* synthetic */ int f14538o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f14539p;

    public /* synthetic */ C3959u1(int i8, int i9, InterfaceC5042c interfaceC5042c, InterfaceC5122Z interfaceC5122Z) {
        this.f14536m = i9;
        this.f14537n = interfaceC5042c;
        this.f14538o = i8;
        this.f14539p = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f14536m) {
            case 0:
                this.f14537n.mo350c(Integer.valueOf(this.f14538o));
                this.f14539p.setValue(Boolean.FALSE);
                break;
            default:
                this.f14539p.setValue(Boolean.FALSE);
                this.f14537n.mo350c(Integer.valueOf(this.f14538o));
                break;
        }
        return C0900B.f3255a;
    }
}
