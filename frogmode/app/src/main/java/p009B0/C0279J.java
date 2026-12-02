package p009B0;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.C7691l;
import p293h7.InterfaceC7631D;

/* renamed from: B0.J */
/* loaded from: classes3.dex */
public final class C0279J extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f906q;

    /* renamed from: r */
    public final /* synthetic */ long f907r;

    /* renamed from: s */
    public final /* synthetic */ C0281L f908s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0279J(long j8, C0281L c0281l, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f907r = j8;
        this.f908s = c0281l;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0279J) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C0279J(this.f907r, this.f908s, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(1, r10) == r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x002b, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(r4 - 1, r10) == r0) goto L15;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f906q;
        long j8 = this.f907r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f906q = 1;
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                C7691l c7691l = this.f908s.f914o;
                if (c7691l != null) {
                    c7691l.mo623k(AbstractC4759u.m7903z(new C0295l(j8)));
                }
                return C0900B.f3255a;
            }
            AbstractC4759u.m7881Y(obj);
        }
        this.f906q = 2;
    }
}
