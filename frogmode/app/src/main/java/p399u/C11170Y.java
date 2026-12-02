package p399u;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p244c1.C6457l;
import p293h7.InterfaceC7631D;
import p407v.C11363c;
import p407v.C11368e0;
import p407v.C11377j;

/* renamed from: u.Y */
/* loaded from: classes3.dex */
public final class C11170Y extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f47517q;

    /* renamed from: r */
    public final /* synthetic */ C11169X f47518r;

    /* renamed from: s */
    public final /* synthetic */ long f47519s;

    /* renamed from: t */
    public final /* synthetic */ C11173a0 f47520t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11170Y(C11169X c11169x, long j8, C11173a0 c11173a0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f47518r = c11169x;
        this.f47519s = j8;
        this.f47520t = c11173a0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11170Y) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C11170Y(this.f47518r, this.f47519s, this.f47520t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f47517q;
        C11169X c11169x = this.f47518r;
        C11173a0 c11173a0 = this.f47520t;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C11363c c11363c = c11169x.f47515a;
            C6457l c6457l = new C6457l(this.f47519s);
            C11368e0 c11368e0 = c11173a0.f47533z;
            this.f47517q = 1;
            obj = C11363c.m18566c(c11363c, c6457l, c11368e0, null, this, 12);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        if (((C11377j) obj).f48275b == 2) {
            c11173a0.getClass();
        }
        return C0900B.f3255a;
    }
}
