package p035E;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p244c1.C6454i;
import p293h7.InterfaceC7631D;
import p407v.C11363c;

/* renamed from: E.z */
/* loaded from: classes3.dex */
public final class C0715z extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f2503q;

    /* renamed from: r */
    public final /* synthetic */ C0647D f2504r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0715z(C0647D c0647d, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f2504r = c0647d;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0715z) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C0715z(this.f2504r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f2503q;
        C0647D c0647d = this.f2504r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C11363c c11363c = c0647d.f2304m;
            C6454i c6454i = new C6454i(0L);
            this.f2503q = 1;
            if (c11363c.m18568e(this, c6454i) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        int i9 = C0647D.f2291r;
        c0647d.m1514e(0L);
        c0647d.m1513d(false);
        return C0900B.f3255a;
    }
}
