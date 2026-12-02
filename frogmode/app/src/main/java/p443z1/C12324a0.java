package p443z1;

import java.util.concurrent.atomic.AtomicInteger;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p247c4.C6502k;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p313j7.C8947e;

/* renamed from: z1.a0 */
/* loaded from: classes.dex */
public final class C12324a0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C12306I f52076q;

    /* renamed from: r */
    public int f52077r;

    /* renamed from: s */
    public final /* synthetic */ C6502k f52078s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12324a0(C6502k c6502k, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f52078s = c6502k;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12324a0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C12324a0(this.f52078s, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0059, code lost:
    
        if (r1.mo3i(r7, r6) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x005b, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x004d, code lost:
    
        if (r7 != r0) goto L15;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0059 -> B:6:0x005c). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C12306I c12306i;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f52077r;
        C6502k c6502k = this.f52078s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (((AtomicInteger) ((C12325b) c6502k.f26240p).f52079a).get() <= 0) {
                throw new IllegalStateException("Check failed.");
            }
            AbstractC7635F.m13232m(((InterfaceC7631D) c6502k.f26237m).mo3532l());
            c12306i = (C12306I) c6502k.f26238n;
            C8947e c8947e = (C8947e) c6502k.f26239o;
            this.f52076q = c12306i;
            this.f52077r = 1;
            obj = c8947e.mo14930d(this);
        } else if (i8 == 1) {
            c12306i = this.f52076q;
            AbstractC4759u.m7881Y(obj);
            this.f52076q = null;
            this.f52077r = 2;
        } else {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            if (((AtomicInteger) ((C12325b) c6502k.f26240p).f52079a).decrementAndGet() == 0) {
                return C0900B.f3255a;
            }
            AbstractC7635F.m13232m(((InterfaceC7631D) c6502k.f26237m).mo3532l());
            c12306i = (C12306I) c6502k.f26238n;
            C8947e c8947e2 = (C8947e) c6502k.f26239o;
            this.f52076q = c12306i;
            this.f52077r = 1;
            obj = c8947e2.mo14930d(this);
        }
    }
}
