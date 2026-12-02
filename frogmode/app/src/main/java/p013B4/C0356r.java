package p013B4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;

/* renamed from: B4.r */
/* loaded from: classes.dex */
public final class C0356r extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f1216q;

    /* renamed from: r */
    public final /* synthetic */ C0358t f1217r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0356r(C0358t c0358t, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f1217r = c0358t;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0356r) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C0356r(this.f1217r, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0043, code lost:
    
        if (r7 == r0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0045, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0029, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(300000, r6) == r0) goto L18;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object obj2 = EnumC2975a.f10724m;
        int i8 = this.f1216q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f1216q = 1;
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                C0358t c0358t = this.f1217r;
                synchronized (c0358t.f1230k) {
                    c0358t.f1231l = null;
                    if (!c0358t.f1230k.isEmpty()) {
                        c0358t.f1231l = AbstractC7635F.m13243x(c0358t.f1223d, null, null, new C0356r(c0358t, null), 3);
                    }
                }
                return C0900B.f3255a;
            }
            AbstractC4759u.m7881Y(obj);
        }
        C0358t c0358t2 = this.f1217r;
        this.f1216q = 2;
        c0358t2.getClass();
        Object m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C0346h(c0358t2, null), this);
        if (m13216H != obj2) {
            m13216H = C0900B.f3255a;
        }
    }
}
