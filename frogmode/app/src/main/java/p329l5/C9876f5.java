package p329l5;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;

/* renamed from: l5.f5 */
/* loaded from: classes3.dex */
public final class C9876f5 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f42067m;

    /* renamed from: n */
    public final /* synthetic */ int f42068n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f42069o;

    public /* synthetic */ C9876f5(int i8, InterfaceC5122Z interfaceC5122Z, int i9) {
        this.f42067m = i9;
        this.f42068n = i8;
        this.f42069o = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f42067m) {
            case 0:
                ((InterfaceC5042c) this.f42069o.getValue()).mo350c(Integer.valueOf(this.f42068n));
                break;
            default:
                ((InterfaceC5042c) this.f42069o.getValue()).mo350c(Integer.valueOf(this.f42068n));
                break;
        }
        return C0900B.f3255a;
    }
}
