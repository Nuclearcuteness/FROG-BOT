package p329l5;

import java.util.List;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p320k5.C9181U7;
import p320k5.EnumC9062H4;
import p442z0.AbstractC12295c;

/* renamed from: l5.C4 */
/* loaded from: classes3.dex */
public final class C9611C4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C9181U7 f40511q;

    /* renamed from: r */
    public final /* synthetic */ List f40512r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f40513s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f40514t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9611C4(C9181U7 c9181u7, List list, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f40511q = c9181u7;
        this.f40512r = list;
        this.f40513s = interfaceC5122Z;
        this.f40514t = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C9611C4 c9611c4 = (C9611C4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c9611c4.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9611C4(this.f40511q, this.f40512r, this.f40513s, this.f40514t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C9181U7 c9181u7 = this.f40511q;
        if (c9181u7.f38639a == EnumC9062H4.f37941v) {
            List list = this.f40512r;
            if (!list.isEmpty()) {
                List list2 = AbstractC9674J4.f40847a;
                InterfaceC5122Z interfaceC5122Z = this.f40513s;
                if (!((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                    this.f40514t.setValue(AbstractC12295c.m19518M(((C9887g7) AbstractC1147p.m2299K0(list)).f42159a));
                    interfaceC5122Z.setValue(Boolean.TRUE);
                }
            }
        }
        return C0900B.f3255a;
    }
}
