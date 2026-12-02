package p228a5;

import java.util.List;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;

/* renamed from: a5.k0 */
/* loaded from: classes3.dex */
public final class C5993k0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ boolean f23784q;

    /* renamed from: r */
    public final /* synthetic */ C5945M0 f23785r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f23786s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5993k0(boolean z8, C5945M0 c5945m0, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f23784q = z8;
        this.f23785r = c5945m0;
        this.f23786s = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5993k0 c5993k0 = (C5993k0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c5993k0.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5993k0(this.f23784q, this.f23785r, this.f23786s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        if (!this.f23784q) {
            String m2306R0 = AbstractC1147p.m2306R0(AbstractC1148q.m2345h0(EnumC6012u.f23893o, EnumC6012u.f23895q), ",", null, null, 0, null, new C5963W(3), 30);
            List list = AbstractC5927D0.f23408a;
            this.f23786s.setValue(m2306R0);
        }
        this.f23785r.m9850f(false);
        return C0900B.f3255a;
    }
}
