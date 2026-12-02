package p078J;

import p009B0.AbstractC0277H;
import p009B0.C0305v;
import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p350o0.C10333c;

/* renamed from: J.o0 */
/* loaded from: classes3.dex */
public final class C1874o0 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f6738n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC1886u0 f6739o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1874o0(InterfaceC1886u0 interfaceC1886u0, int i8) {
        super(1);
        this.f6738n = i8;
        this.f6739o = interfaceC1886u0;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f6738n) {
            case 0:
                this.f6739o.mo3929c(((C10333c) obj).f44133a);
                break;
            default:
                C0305v c0305v = (C0305v) obj;
                this.f6739o.mo3931e(AbstractC0277H.m607l(c0305v, false));
                c0305v.m695a();
                break;
        }
        return C0900B.f3255a;
    }
}
