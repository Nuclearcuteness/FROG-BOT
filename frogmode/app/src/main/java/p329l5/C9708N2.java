package p329l5;

import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p293h7.InterfaceC7631D;
import p395t2.AbstractC10980c;
import p407v.AbstractC11365d;
import p407v.C11326B0;
import p407v.C11363c;

/* renamed from: l5.N2 */
/* loaded from: classes3.dex */
public final class C9708N2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f41013q;

    /* renamed from: r */
    public final /* synthetic */ C11363c f41014r;

    /* renamed from: s */
    public final /* synthetic */ float f41015s;

    /* renamed from: t */
    public final /* synthetic */ C5130d0 f41016t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9708N2(C11363c c11363c, float f8, C5130d0 c5130d0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41014r = c11363c;
        this.f41015s = f8;
        this.f41016t = c5130d0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9708N2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9708N2(this.f41014r, this.f41015s, this.f41016t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C9708N2 c9708n2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f41013q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            Float f8 = new Float((-this.f41015s) * 1.3f);
            C11326B0 m18587r = AbstractC11365d.m18587r(170, 0, null, 6);
            this.f41013q = 1;
            c9708n2 = this;
            if (C11363c.m18566c(this.f41014r, f8, m18587r, null, c9708n2, 12) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            c9708n2 = this;
        }
        List list = AbstractC9761T2.f41287a;
        AbstractC10980c.m17936r(c9708n2.f41016t, 1);
        return C0900B.f3255a;
    }
}
