package p162T;

import p041E6.C0900B;
import p044F0.AbstractC1007U;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0999L;
import p050F6.C1119A;
import p129P.AbstractC3489c;
import p186V6.InterfaceC5045f;
import p195W6.AbstractC5445l;
import p244c1.C6446a;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p359p0.C10548x;
import p377r0.InterfaceC10742d;

/* renamed from: T.Y1 */
/* loaded from: classes3.dex */
public final class C4323Y1 extends AbstractC5445l implements InterfaceC5045f {

    /* renamed from: o */
    public static final C4323Y1 f16431o = new C4323Y1(3, 0);

    /* renamed from: p */
    public static final C4323Y1 f16432p = new C4323Y1(3, 1);

    /* renamed from: n */
    public final /* synthetic */ int f16433n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4323Y1(int i8, int i9) {
        super(i8);
        this.f16433n = i9;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f16433n) {
            case 0:
                InterfaceC0999L interfaceC0999L = (InterfaceC0999L) obj;
                long j8 = ((C6446a) obj3).f25979a;
                int mo611N = interfaceC0999L.mo611N(AbstractC4352e2.f16607a);
                int i8 = mo611N * 2;
                AbstractC1007U mo2100d = ((InterfaceC0996I) obj2).mo2100d(AbstractC3489c.m6462h0(0, j8, i8));
                int i9 = mo2100d.f3639n - i8;
                return interfaceC0999L.mo1534l0(mo2100d.f3638m, i9, C1119A.f3913m, new C4319X1(mo2100d, mo611N, 0));
            default:
                InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj;
                AbstractC10303E.m16451e(interfaceC10742d, ((C10548x) obj3).f44723a, interfaceC10742d.mo627y(C4266K2.f16090c) / 2.0f, ((C10333c) obj2).f44133a, null, 120);
                return C0900B.f3255a;
        }
    }
}
