package p162T;

import p041E6.C0900B;
import p129P.AbstractC3489c;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5113U0;
import p195W6.AbstractC5445l;
import p244c1.C6450e;
import p244c1.C6454i;
import p244c1.InterfaceC6447b;
import p359p0.C10516Y;

/* renamed from: T.w1 */
/* loaded from: classes3.dex */
public final class C4441w1 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f17152n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5113U0 f17153o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4441w1(InterfaceC5113U0 interfaceC5113U0, int i8) {
        super(1);
        this.f17152n = i8;
        this.f17153o = interfaceC5113U0;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f17152n) {
            case 0:
                ((C10516Y) obj).m16921a(((Number) this.f17153o.getValue()).floatValue());
                return C0900B.f3255a;
            default:
                return new C6454i(AbstractC3489c.m6465j(((InterfaceC6447b) obj).mo611N(((C6450e) this.f17153o.getValue()).f25985m), 0));
        }
    }
}
