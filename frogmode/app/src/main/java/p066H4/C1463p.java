package p066H4;

import java.io.IOException;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: H4.p */
/* loaded from: classes3.dex */
public final class C1463p extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f5107q;

    /* renamed from: r */
    public final /* synthetic */ C1466s f5108r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1463p(C1466s c1466s, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f5108r = c1466s;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C1463p c1463p = (C1463p) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c1463p.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C1463p c1463p = new C1463p(this.f5108r, interfaceC2717d);
        c1463p.f5107q = obj;
        return c1463p;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C1466s c1466s = this.f5108r;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f5107q;
        while (AbstractC7635F.m13242w(interfaceC7631D)) {
            try {
                AbstractC7635F.m13243x(interfaceC7631D, null, null, new C1462o(c1466s, null, c1466s.f5114o.accept()), 3);
            } catch (IOException e3) {
                if (!c1466s.f5114o.isClosed()) {
                    C3057n0.f11008a.m5419t("Profile picture upload accept failed", e3);
                }
            }
        }
        return C0900B.f3255a;
    }
}
