package p159S4;

import java.util.List;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p188W.InterfaceC5122Z;
import p420w4.AbstractC11802e0;

/* renamed from: S4.k */
/* loaded from: classes.dex */
public final /* synthetic */ class C4160k implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f15475m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f15476n;

    public /* synthetic */ C4160k(int i8, InterfaceC5122Z interfaceC5122Z) {
        this.f15475m = i8;
        this.f15476n = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f15476n;
        switch (this.f15475m) {
            case 0:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 1:
                interfaceC5122Z.setValue(Boolean.valueOf(!((Boolean) interfaceC5122Z.getValue()).booleanValue()));
                break;
            case 2:
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
            case 3:
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            default:
                List list = AbstractC11802e0.f50029a;
                interfaceC5122Z.setValue(Boolean.FALSE);
                break;
        }
        return c0900b;
    }
}
