package p329l5;

import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p320k5.C9002A7;
import p320k5.C9132P2;
import p320k5.C9181U7;
import p407v.AbstractC11365d;
import p407v.C11326B0;
import p407v.C11363c;

/* renamed from: l5.O2 */
/* loaded from: classes3.dex */
public final class C9717O2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f41049q;

    /* renamed from: r */
    public final /* synthetic */ C11363c f41050r;

    /* renamed from: s */
    public final /* synthetic */ float f41051s;

    /* renamed from: t */
    public final /* synthetic */ C9181U7 f41052t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f41053u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9717O2(C11363c c11363c, float f8, C9181U7 c9181u7, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41050r = c11363c;
        this.f41051s = f8;
        this.f41052t = c9181u7;
        this.f41053u = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9717O2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9717O2(this.f41050r, this.f41051s, this.f41052t, this.f41053u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C9717O2 c9717o2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f41049q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            Float f8 = new Float(this.f41051s * 1.3f);
            C11326B0 m18587r = AbstractC11365d.m18587r(170, 0, null, 6);
            this.f41049q = 1;
            c9717o2 = this;
            if (C11363c.m18566c(this.f41050r, f8, m18587r, null, c9717o2, 12) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            c9717o2 = this;
        }
        C9181U7 c9181u7 = c9717o2.f41052t;
        List list = AbstractC9761T2.f41287a;
        InterfaceC5122Z interfaceC5122Z = c9717o2.f41053u;
        c9181u7.f38640b.m15341f((C9132P2) interfaceC5122Z.getValue());
        c9181u7.m15323t(false);
        c9181u7.m15318o(new C9002A7(((C9132P2) interfaceC5122Z.getValue()).f38350a));
        return C0900B.f3255a;
    }
}
