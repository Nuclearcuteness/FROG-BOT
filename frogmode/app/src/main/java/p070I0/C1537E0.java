package p070I0;

import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p277g0.AbstractC7361n;
import p277g0.C7349b;
import p293h7.InterfaceC7631D;
import p313j7.C8944b;
import p313j7.C8947e;
import p313j7.InterfaceC8962t;
import p384s.C10812C;

/* renamed from: I0.E0 */
/* loaded from: classes.dex */
public final class C1537E0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public InterfaceC8962t f5388q;

    /* renamed from: r */
    public C8944b f5389r;

    /* renamed from: s */
    public int f5390s;

    /* renamed from: t */
    public final /* synthetic */ C8947e f5391t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1537E0(C8947e c8947e, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f5391t = c8947e;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C1537E0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C1537E0(this.f5391t, interfaceC2717d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0033 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003c A[Catch: all -> 0x0012, TryCatch #1 {all -> 0x0012, blocks: (B:6:0x000e, B:7:0x0034, B:9:0x003c, B:10:0x004a, B:17:0x0061, B:19:0x0027, B:23:0x0064, B:26:0x0068, B:27:0x0069, B:34:0x0021, B:12:0x004b, B:14:0x0057), top: B:2:0x0006, inners: #2 }] */
    /* JADX WARN: Type inference failed for: r4v4, types: [j7.t] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0031 -> B:7:0x0034). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C8947e c8947e;
        C8944b c8944b;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f5390s;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                c8947e = this.f5391t;
                c8944b = new C8944b(c8947e);
                this.f5388q = c8947e;
                this.f5389r = c8944b;
                this.f5390s = 1;
                obj = c8944b.m14912b(this);
                c8947e = c8947e;
                if (obj == enumC2975a) {
                }
                if (((Boolean) obj).booleanValue()) {
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c8944b = this.f5389r;
                ?? r42 = this.f5388q;
                AbstractC4759u.m7881Y(obj);
                c8947e = r42;
                if (((Boolean) obj).booleanValue()) {
                    boolean z8 = false;
                    AbstractC1540F0.f5396b.set(false);
                    synchronized (AbstractC7361n.f30185b) {
                        C10812C c10812c = ((C7349b) AbstractC7361n.f30192i.get()).f30151h;
                        if (c10812c != null && c10812c.m17358h()) {
                            z8 = true;
                        }
                    }
                    if (z8) {
                        AbstractC7361n.m12711a();
                    }
                    this.f5388q = c8947e;
                    this.f5389r = c8944b;
                    this.f5390s = 1;
                    obj = c8944b.m14912b(this);
                    c8947e = c8947e;
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                    if (((Boolean) obj).booleanValue()) {
                        c8947e.mo14929c(null);
                        return C0900B.f3255a;
                    }
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CancellationException cancellationException = th instanceof CancellationException ? th : null;
                if (cancellationException == null) {
                    cancellationException = new CancellationException("Channel was consumed, consumer had failed");
                    cancellationException.initCause(th);
                }
                c8947e.mo14929c(cancellationException);
                throw th2;
            }
        }
    }
}
