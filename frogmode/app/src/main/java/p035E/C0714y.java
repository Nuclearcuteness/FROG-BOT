package p035E;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p244c1.C6454i;
import p293h7.InterfaceC7631D;
import p407v.C11363c;
import p407v.C11368e0;
import p407v.InterfaceC11325B;

/* renamed from: E.y */
/* loaded from: classes3.dex */
public final class C0714y extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public InterfaceC11325B f2498q;

    /* renamed from: r */
    public int f2499r;

    /* renamed from: s */
    public final /* synthetic */ C0647D f2500s;

    /* renamed from: t */
    public final /* synthetic */ C11368e0 f2501t;

    /* renamed from: u */
    public final /* synthetic */ long f2502u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0714y(C0647D c0647d, C11368e0 c11368e0, long j8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f2500s = c0647d;
        this.f2501t = c11368e0;
        this.f2502u = j8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0714y) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C0714y(this.f2500s, this.f2501t, this.f2502u, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0088, code lost:
    
        if (p407v.C11363c.m18566c(r8, r9, r1, r11, r14, 4) != r0) goto L30;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC11325B interfaceC11325B;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f2499r;
        C0647D c0647d = this.f2500s;
        long j8 = this.f2502u;
        C11363c c11363c = c0647d.f2304m;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            boolean booleanValue = ((Boolean) c11363c.f48221d.getValue()).booleanValue();
            interfaceC11325B = this.f2501t;
            if (booleanValue && !AbstractC5147m.m8426E(interfaceC11325B)) {
                interfaceC11325B = AbstractC0648E.f2308a;
            }
            if (!((Boolean) c11363c.f48221d.getValue()).booleanValue()) {
                C6454i c6454i = new C6454i(j8);
                this.f2498q = interfaceC11325B;
                this.f2499r = 1;
                if (c11363c.m18568e(this, c6454i) == enumC2975a) {
                    return enumC2975a;
                }
            }
            long m11109c = C6454i.m11109c(((C6454i) c11363c.m18567d()).f25992a, j8);
            C11363c c11363c2 = c0647d.f2304m;
            C6454i c6454i2 = new C6454i(m11109c);
            C0713x c0713x = new C0713x(c0647d, m11109c);
            this.f2498q = null;
            this.f2499r = 2;
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                int i9 = C0647D.f2291r;
                c0647d.m1513d(false);
                c0647d.f2296e = false;
                return C0900B.f3255a;
            }
            interfaceC11325B = this.f2498q;
            AbstractC4759u.m7881Y(obj);
        }
        c0647d.f2294c.mo15a();
        long m11109c2 = C6454i.m11109c(((C6454i) c11363c.m18567d()).f25992a, j8);
        C11363c c11363c22 = c0647d.f2304m;
        C6454i c6454i22 = new C6454i(m11109c2);
        C0713x c0713x2 = new C0713x(c0647d, m11109c2);
        this.f2498q = null;
        this.f2499r = 2;
    }
}
