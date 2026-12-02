package p095L;

import java.util.concurrent.atomic.AtomicReference;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.C7636F0;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7692l0;

/* renamed from: L.o */
/* loaded from: classes3.dex */
public final class C2762o extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f9788q;

    /* renamed from: r */
    public final /* synthetic */ C2763p f9789r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2762o(C2763p c2763p, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f9789r = c2763p;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2762o) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2762o c2762o = new C2762o(this.f9789r, interfaceC2717d);
        c2762o.f9788q = obj;
        return c2762o;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        boolean z8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f9788q;
        C2763p c2763p = this.f9789r;
        InterfaceC7692l0 interfaceC7692l0 = (InterfaceC7692l0) c2763p.f9790a.getAndSet(null);
        AtomicReference atomicReference = c2763p.f9790a;
        C7636F0 m13243x = AbstractC7635F.m13243x(interfaceC7631D, null, null, new C2761n(interfaceC7692l0, c2763p, null), 3);
        while (true) {
            if (atomicReference.compareAndSet(null, m13243x)) {
                z8 = true;
                break;
            }
            if (atomicReference.get() != null) {
                z8 = false;
                break;
            }
        }
        return Boolean.valueOf(z8);
    }
}
