package p295i0;

import java.util.concurrent.atomic.AtomicReference;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5445l;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7692l0;

/* renamed from: i0.u */
/* loaded from: classes3.dex */
public final class C7742u extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f31641q;

    /* renamed from: r */
    public /* synthetic */ Object f31642r;

    /* renamed from: s */
    public final /* synthetic */ AbstractC5445l f31643s;

    /* renamed from: t */
    public final /* synthetic */ AtomicReference f31644t;

    /* renamed from: u */
    public final /* synthetic */ AbstractC3103i f31645u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C7742u(InterfaceC5042c interfaceC5042c, AtomicReference atomicReference, InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f31643s = (AbstractC5445l) interfaceC5042c;
        this.f31644t = atomicReference;
        this.f31645u = (AbstractC3103i) interfaceC5044e;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7742u) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [M6.i, V6.e] */
    /* JADX WARN: Type inference failed for: r3v0, types: [V6.c, W6.l] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C7742u c7742u = new C7742u(this.f31643s, this.f31644t, this.f31645u, interfaceC2717d);
        c7742u.f31642r = obj;
        return c7742u;
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0055, code lost:
    
        if (p293h7.AbstractC7635F.m13229j(r9, r8) == r0) goto L21;
     */
    /* JADX WARN: Type inference failed for: r7v0, types: [V6.c, W6.l] */
    /* JADX WARN: Type inference failed for: r9v9, types: [M6.i, V6.e] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C7741t c7741t;
        C7741t c7741t2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f31641q;
        AtomicReference atomicReference = this.f31644t;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f31642r;
                c7741t = new C7741t(AbstractC7635F.m13238s(interfaceC7631D.mo3532l()), this.f31643s.mo350c(interfaceC7631D));
                C7741t c7741t3 = (C7741t) atomicReference.getAndSet(c7741t);
                if (c7741t3 != null) {
                    InterfaceC7692l0 interfaceC7692l0 = c7741t3.f31639a;
                    this.f31642r = c7741t;
                    this.f31641q = 1;
                }
            } else {
                if (i8 != 1) {
                    if (i8 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c7741t2 = (C7741t) this.f31642r;
                    try {
                        AbstractC4759u.m7881Y(obj);
                        while (!atomicReference.compareAndSet(c7741t2, null) && atomicReference.get() == c7741t2) {
                        }
                        return obj;
                    } catch (Throwable th) {
                        th = th;
                        while (!atomicReference.compareAndSet(c7741t2, null)) {
                        }
                        throw th;
                    }
                }
                c7741t = (C7741t) this.f31642r;
                AbstractC4759u.m7881Y(obj);
            }
            ?? r9 = this.f31645u;
            Object obj2 = c7741t.f31640b;
            this.f31642r = c7741t;
            this.f31641q = 2;
            obj = r9.mo3i(obj2, this);
            if (obj != enumC2975a) {
                c7741t2 = c7741t;
                while (!atomicReference.compareAndSet(c7741t2, null)) {
                }
                return obj;
            }
            return enumC2975a;
        } catch (Throwable th2) {
            th = th2;
            c7741t2 = c7741t;
            while (!atomicReference.compareAndSet(c7741t2, null) && atomicReference.get() == c7741t2) {
            }
            throw th;
        }
    }
}
