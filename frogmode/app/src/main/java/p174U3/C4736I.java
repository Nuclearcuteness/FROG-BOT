package p174U3;

import android.os.Build;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p166T3.AbstractC4520u;
import p166T3.C4521v;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p247c4.C6507p;
import p247c4.C6510s;
import p256d4.AbstractC6849p;
import p256d4.C6848o;
import p256d4.C6850q;
import p263e4.ExecutorC6943a;
import p287h1.C7537k;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: U3.I */
/* loaded from: classes.dex */
public final class C4736I extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f18736q;

    /* renamed from: r */
    public final /* synthetic */ C4737J f18737r;

    /* renamed from: s */
    public final /* synthetic */ AbstractC4520u f18738s;

    /* renamed from: t */
    public final /* synthetic */ C6850q f18739t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4736I(C4737J c4737j, AbstractC4520u abstractC4520u, C6850q c6850q, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f18737r = c4737j;
        this.f18738s = abstractC4520u;
        this.f18739t = c6850q;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4736I) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4736I(this.f18737r, this.f18738s, this.f18739t, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0056, code lost:
    
        if (r10 == r0) goto L23;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object obj2 = EnumC2975a.f10724m;
        int i8 = this.f18736q;
        C4737J c4737j = this.f18737r;
        AbstractC4520u abstractC4520u = this.f18738s;
        C6510s c6510s = c4737j.f18740a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C6507p c6507p = c4737j.f18743d;
            this.f18736q = 1;
            String str = AbstractC6849p.f27398a;
            boolean z8 = c6510s.f26290q;
            Object obj3 = C0900B.f3255a;
            if (z8 && Build.VERSION.SDK_INT < 31) {
                ExecutorC6943a executorC6943a = (ExecutorC6943a) c6507p.f26252d;
                AbstractC5444k.m9027g(executorC6943a, "taskExecutor.mainThreadExecutor");
                Object m13216H = AbstractC7635F.m13216H(AbstractC7635F.m13235p(executorC6943a), new C6848o(abstractC4520u, c6510s, this.f18739t, c4737j.f18741b, null), this);
                if (m13216H == obj2) {
                    obj3 = m13216H;
                }
            }
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                return obj;
            }
            AbstractC4759u.m7881Y(obj);
        }
        String str2 = AbstractC4738K.f18753a;
        C4521v.m7575e().m7577a(str2, "Starting work for " + c6510s.f26276c);
        C7537k mo7574c = abstractC4520u.mo7574c();
        this.f18736q = 2;
        Object m7829a = AbstractC4738K.m7829a(mo7574c, abstractC4520u, this);
        return m7829a == obj2 ? obj2 : m7829a;
    }
}
