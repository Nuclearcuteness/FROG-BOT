package p078J;

import p041E6.C0900B;
import p112N.C3117N;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p350o0.C10333c;

/* renamed from: J.u */
/* loaded from: classes3.dex */
public final class C1885u extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f6797n;

    /* renamed from: o */
    public final /* synthetic */ C3117N f6798o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1885u(C3117N c3117n, int i8) {
        super(1);
        this.f6797n = i8;
        this.f6798o = c3117n;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f6797n) {
            case 0:
                return new C1883t(0, this.f6798o);
            default:
                long j8 = ((C10333c) obj).f44133a;
                this.f6798o.m5525o();
                return C0900B.f3255a;
        }
    }
}
