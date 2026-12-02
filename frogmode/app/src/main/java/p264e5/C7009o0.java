package p264e5;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p244c1.C6450e;
import p244c1.C6457l;
import p244c1.InterfaceC6447b;

/* renamed from: e5.o0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7009o0 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f28244m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC6447b f28245n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f28246o;

    public /* synthetic */ C7009o0(InterfaceC6447b interfaceC6447b, InterfaceC5122Z interfaceC5122Z, int i8) {
        this.f28244m = i8;
        this.f28245n = interfaceC6447b;
        this.f28246o = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f28246o;
        InterfaceC6447b interfaceC6447b = this.f28245n;
        C6457l c6457l = (C6457l) obj;
        switch (this.f28244m) {
            case 0:
                float mo622i0 = interfaceC6447b.mo622i0((int) (4294967295L & c6457l.f25998a));
                float f8 = AbstractC7027x0.f28337a;
                interfaceC5122Z.setValue(new C6450e(mo622i0));
                break;
            default:
                interfaceC5122Z.setValue(new C6450e(interfaceC6447b.mo622i0((int) (4294967295L & c6457l.f25998a))));
                break;
        }
        return c0900b;
    }
}
