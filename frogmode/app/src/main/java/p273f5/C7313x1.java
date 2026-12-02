package p273f5;

import p041E6.C0900B;
import p100L4.C2880c2;
import p186V6.InterfaceC5040a;
import p188W.InterfaceC5122Z;

/* renamed from: f5.x1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7313x1 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f30020m;

    /* renamed from: n */
    public final /* synthetic */ int f30021n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5040a f30022o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f30023p;

    public /* synthetic */ C7313x1(int i8, InterfaceC5040a interfaceC5040a, InterfaceC5122Z interfaceC5122Z, int i9) {
        this.f30020m = i9;
        this.f30021n = i8;
        this.f30022o = interfaceC5040a;
        this.f30023p = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5040a interfaceC5040a = this.f30022o;
        int i8 = this.f30021n;
        InterfaceC5122Z interfaceC5122Z = this.f30023p;
        switch (this.f30020m) {
            case 0:
                if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                    C2880c2 c2880c2 = C2880c2.f10210a;
                    C2880c2.m5194v0(i8);
                }
                interfaceC5040a.mo15a();
                break;
            default:
                if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                    C2880c2 c2880c22 = C2880c2.f10210a;
                    C2880c2.m5194v0(i8);
                }
                interfaceC5040a.mo15a();
                break;
        }
        return c0900b;
    }
}
