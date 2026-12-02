package p300i5;

import java.util.List;
import java.util.Set;
import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p188W.C5136g0;
import p195W6.AbstractC5444k;

/* renamed from: i5.W0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C8005W0 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f33572m;

    /* renamed from: n */
    public final /* synthetic */ C7847F2 f33573n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5042c f33574o;

    /* renamed from: p */
    public final /* synthetic */ C5136g0 f33575p;

    public /* synthetic */ C8005W0(C7847F2 c7847f2, InterfaceC5042c interfaceC5042c, C5136g0 c5136g0, int i8) {
        this.f33572m = i8;
        this.f33573n = c7847f2;
        this.f33574o = interfaceC5042c;
        this.f33575p = c5136g0;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5042c interfaceC5042c = this.f33574o;
        C5136g0 c5136g0 = this.f33575p;
        C7847F2 c7847f2 = this.f33573n;
        C7837E2 c7837e2 = (C7837E2) obj;
        switch (this.f33572m) {
            case 0:
                AbstractC5444k.m9028h(c7837e2, "choice");
                if (!c7837e2.equals(c7847f2 != null ? c7847f2.f32228b : null)) {
                    Set set = AbstractC7979T1.f33363a;
                    c5136g0.setValue(Boolean.FALSE);
                    interfaceC5042c.mo350c(c7837e2);
                    break;
                }
                break;
            default:
                AbstractC5444k.m9028h(c7837e2, "choice");
                if (!c7837e2.equals(c7847f2 != null ? c7847f2.f32228b : null)) {
                    List list = AbstractC8276x5.f35673a;
                    c5136g0.setValue(Boolean.FALSE);
                    interfaceC5042c.mo350c(c7837e2);
                    break;
                }
                break;
        }
        return c0900b;
    }
}
