package p078J;

import p000A.C0013n;
import p000A.C0014o;
import p000A.C0015p;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;

/* renamed from: J.E0 */
/* loaded from: classes3.dex */
public final class C1803E0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Object f6448q;

    /* renamed from: r */
    public int f6449r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f6450s;

    /* renamed from: t */
    public final /* synthetic */ long f6451t;

    /* renamed from: u */
    public final /* synthetic */ C0013n f6452u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1803E0(InterfaceC5122Z interfaceC5122Z, long j8, C0013n c0013n, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f6450s = interfaceC5122Z;
        this.f6451t = j8;
        this.f6452u = c0013n;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C1803E0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C1803E0(this.f6450s, this.f6451t, this.f6452u, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0042, code lost:
    
        if (r2.m7b(r1, r8) == r0) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC5122Z interfaceC5122Z;
        C0015p c0015p;
        C0015p c0015p2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f6449r;
        C0013n c0013n = this.f6452u;
        InterfaceC5122Z interfaceC5122Z2 = this.f6450s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C0015p c0015p3 = (C0015p) interfaceC5122Z2.getValue();
            if (c0015p3 != null) {
                C0014o c0014o = new C0014o(c0015p3);
                if (c0013n != null) {
                    this.f6448q = interfaceC5122Z2;
                    this.f6449r = 1;
                }
                interfaceC5122Z = interfaceC5122Z2;
            }
            c0015p = new C0015p(this.f6451t);
            if (c0013n != null) {
                this.f6448q = c0015p;
                this.f6449r = 2;
                if (c0013n.m7b(c0015p, this) != enumC2975a) {
                    c0015p2 = c0015p;
                    c0015p = c0015p2;
                }
                return enumC2975a;
            }
            interfaceC5122Z2.setValue(c0015p);
            return C0900B.f3255a;
        }
        if (i8 != 1) {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0015p2 = (C0015p) this.f6448q;
            AbstractC4759u.m7881Y(obj);
            c0015p = c0015p2;
            interfaceC5122Z2.setValue(c0015p);
            return C0900B.f3255a;
        }
        interfaceC5122Z = (InterfaceC5122Z) this.f6448q;
        AbstractC4759u.m7881Y(obj);
        interfaceC5122Z.setValue(null);
        c0015p = new C0015p(this.f6451t);
        if (c0013n != null) {
        }
        interfaceC5122Z2.setValue(c0015p);
        return C0900B.f3255a;
    }
}
