package p272f4;

import java.util.concurrent.atomic.AtomicInteger;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5144k0;
import p247c4.C6510s;
import p293h7.InterfaceC7631D;
import p339m6.InterfaceFutureC10167G;

/* renamed from: f4.d */
/* loaded from: classes3.dex */
public final class C7175d extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f28866q;

    /* renamed from: r */
    public final /* synthetic */ C5144k0 f28867r;

    /* renamed from: s */
    public final /* synthetic */ C6510s f28868s;

    /* renamed from: t */
    public final /* synthetic */ AtomicInteger f28869t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceFutureC10167G f28870u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7175d(C5144k0 c5144k0, C6510s c6510s, AtomicInteger atomicInteger, InterfaceFutureC10167G interfaceFutureC10167G, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f28867r = c5144k0;
        this.f28868s = c6510s;
        this.f28869t = atomicInteger;
        this.f28870u = interfaceFutureC10167G;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7175d) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7175d(this.f28867r, this.f28868s, this.f28869t, this.f28870u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f28866q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f28866q = 1;
            obj = AbstractC7182k.m12535a(this.f28867r, this.f28868s, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        this.f28869t.set(((Number) obj).intValue());
        this.f28870u.cancel(true);
        return C0900B.f3255a;
    }
}
