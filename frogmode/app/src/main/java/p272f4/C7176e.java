package p272f4;

import com.google.android.gms.internal.cast.AbstractC6773z;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p166T3.AbstractC4519t;
import p166T3.AbstractC4520u;
import p166T3.C4521v;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5144k0;
import p247c4.C6510s;
import p287h1.C7537k;
import p293h7.AbstractC7635F;
import p293h7.C7636F0;
import p293h7.InterfaceC7631D;
import p339m6.InterfaceFutureC10167G;

/* renamed from: f4.e */
/* loaded from: classes3.dex */
public final class C7176e extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public InterfaceFutureC10167G f28871q;

    /* renamed from: r */
    public C7636F0 f28872r;

    /* renamed from: s */
    public int f28873s;

    /* renamed from: t */
    public /* synthetic */ Object f28874t;

    /* renamed from: u */
    public final /* synthetic */ AbstractC4520u f28875u;

    /* renamed from: v */
    public final /* synthetic */ C5144k0 f28876v;

    /* renamed from: w */
    public final /* synthetic */ C6510s f28877w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7176e(AbstractC4520u abstractC4520u, C5144k0 c5144k0, C6510s c6510s, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f28875u = abstractC4520u;
        this.f28876v = c5144k0;
        this.f28877w = c6510s;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7176e) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C7176e c7176e = new C7176e(this.f28875u, this.f28876v, this.f28877w, interfaceC2717d);
        c7176e.f28874t = obj;
        return c7176e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c1 A[Catch: all -> 0x0086, TRY_LEAVE, TryCatch #1 {all -> 0x0086, blocks: (B:44:0x0067, B:45:0x0085, B:15:0x0089, B:18:0x00af, B:21:0x00b7, B:22:0x00c0, B:24:0x00c1, B:7:0x0019, B:8:0x005b, B:30:0x004a), top: B:2:0x000c, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ae  */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [h7.l0] */
    /* JADX WARN: Type inference failed for: r1v4, types: [h7.l0] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        CancellationException cancellationException;
        AtomicInteger atomicInteger;
        InterfaceFutureC10167G interfaceFutureC10167G;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        ?? r12 = this.f28873s;
        AbstractC4520u abstractC4520u = this.f28875u;
        boolean z8 = true;
        try {
            try {
                if (r12 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f28874t;
                    AtomicInteger atomicInteger2 = new AtomicInteger(-256);
                    C7537k mo7574c = abstractC4520u.mo7574c();
                    C7636F0 m13243x = AbstractC7635F.m13243x(interfaceC7631D, null, null, new C7175d(this.f28876v, this.f28877w, atomicInteger2, mo7574c, null), 3);
                    try {
                        this.f28874t = atomicInteger2;
                        this.f28871q = mo7574c;
                        this.f28872r = m13243x;
                        this.f28873s = 1;
                        obj = AbstractC6773z.m12088i(mo7574c, this);
                        if (obj == enumC2975a) {
                            return enumC2975a;
                        }
                        atomicInteger = atomicInteger2;
                        interfaceFutureC10167G = mo7574c;
                        r12 = m13243x;
                    } catch (CancellationException e3) {
                        cancellationException = e3;
                        atomicInteger = atomicInteger2;
                        interfaceFutureC10167G = mo7574c;
                        String str = AbstractC7182k.f28894a;
                        C4521v.m7575e().m7578b(str, "Delegated worker " + abstractC4520u.getClass() + " was cancelled", cancellationException);
                        if (atomicInteger.get() != -256) {
                        }
                        if (interfaceFutureC10167G.isCancelled()) {
                        }
                    }
                } else {
                    if (r12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C7636F0 c7636f0 = this.f28872r;
                    interfaceFutureC10167G = this.f28871q;
                    atomicInteger = (AtomicInteger) this.f28874t;
                    try {
                        AbstractC4759u.m7881Y(obj);
                        r12 = c7636f0;
                    } catch (CancellationException e8) {
                        cancellationException = e8;
                        String str2 = AbstractC7182k.f28894a;
                        C4521v.m7575e().m7578b(str2, "Delegated worker " + abstractC4520u.getClass() + " was cancelled", cancellationException);
                        if (atomicInteger.get() != -256) {
                            z8 = false;
                        }
                        if (interfaceFutureC10167G.isCancelled()) {
                            throw cancellationException;
                        }
                        if (z8) {
                            throw new C7172a(atomicInteger.get());
                        }
                        throw cancellationException;
                    }
                }
                AbstractC4519t abstractC4519t = (AbstractC4519t) obj;
                r12.mo13203c(null);
                return abstractC4519t;
            } catch (Throwable th) {
                r12.mo13203c(null);
                throw th;
            }
        } catch (Throwable th2) {
            String str3 = AbstractC7182k.f28894a;
            C4521v.m7575e().m7578b(str3, "Delegated worker " + abstractC4520u.getClass() + " threw exception in startWork.", th2);
            throw th2;
        }
    }
}
