package p300i5;

import java.util.Set;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;

/* renamed from: i5.O0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC7934O0 implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f33117m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f33118n;

    public /* synthetic */ RunnableC7934O0(int i8, InterfaceC5122Z interfaceC5122Z) {
        this.f33117m = i8;
        this.f33118n = interfaceC5122Z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC5122Z interfaceC5122Z = this.f33118n;
        switch (this.f33117m) {
            case 0:
                Set set = AbstractC7979T1.f33363a;
                interfaceC5122Z.setValue(Boolean.TRUE);
                break;
            case 1:
                Set set2 = AbstractC7979T1.f33363a;
                ((InterfaceC5042c) interfaceC5122Z.getValue()).mo350c(-10000L);
                break;
            default:
                Set set3 = AbstractC7979T1.f33363a;
                ((InterfaceC5042c) interfaceC5122Z.getValue()).mo350c(10000L);
                break;
        }
    }
}
