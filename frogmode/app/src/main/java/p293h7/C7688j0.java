package p293h7;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p273f5.C7200F0;

/* renamed from: h7.j0 */
/* loaded from: classes.dex */
public final class C7688j0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f31517q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5040a f31518r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7688j0(InterfaceC5040a interfaceC5040a, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f31518r = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7688j0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C7688j0 c7688j0 = new C7688j0(this.f31518r, interfaceC2717d);
        c7688j0.f31517q = obj;
        return c7688j0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        InterfaceC2723j mo3532l = ((InterfaceC7631D) this.f31517q).mo3532l();
        InterfaceC5040a interfaceC5040a = this.f31518r;
        try {
            InterfaceC7692l0 m13238s = AbstractC7635F.m13238s(mo3532l);
            C7646K0 c7646k0 = new C7646K0(m13238s);
            c7646k0.f31464n = m13238s instanceof C7716x0 ? ((C7716x0) m13238s).m13341Z(true, true, c7646k0) : m13238s.mo13206u(true, true, new C7200F0(c7646k0));
            try {
                do {
                    atomicIntegerFieldUpdater = C7646K0.f31462o;
                    i8 = atomicIntegerFieldUpdater.get(c7646k0);
                    if (i8 != 0) {
                        if (i8 != 2 && i8 != 3) {
                            C7646K0.m13257b(i8);
                            throw null;
                        }
                    }
                    return interfaceC5040a.mo15a();
                } while (!atomicIntegerFieldUpdater.compareAndSet(c7646k0, i8, 0));
                return interfaceC5040a.mo15a();
            } finally {
                c7646k0.m13258a();
            }
        } catch (InterruptedException e3) {
            throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e3);
        }
    }
}
