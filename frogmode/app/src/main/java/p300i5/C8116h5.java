package p300i5;

import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p172U1.C4662M;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p188W.C5132e0;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p396t3.C11122w;

/* renamed from: i5.h5 */
/* loaded from: classes3.dex */
public final class C8116h5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C11122w f34447q;

    /* renamed from: r */
    public int f34448r;

    /* renamed from: s */
    public /* synthetic */ Object f34449s;

    /* renamed from: t */
    public final /* synthetic */ C5136g0 f34450t;

    /* renamed from: u */
    public final /* synthetic */ C5136g0 f34451u;

    /* renamed from: v */
    public final /* synthetic */ C5132e0 f34452v;

    /* renamed from: w */
    public final /* synthetic */ C5132e0 f34453w;

    /* renamed from: x */
    public final /* synthetic */ C5132e0 f34454x;

    /* renamed from: y */
    public final /* synthetic */ C5136g0 f34455y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f34456z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8116h5(C5136g0 c5136g0, C5136g0 c5136g02, C5132e0 c5132e0, C5132e0 c5132e02, C5132e0 c5132e03, C5136g0 c5136g03, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f34450t = c5136g0;
        this.f34451u = c5136g02;
        this.f34452v = c5132e0;
        this.f34453w = c5132e02;
        this.f34454x = c5132e03;
        this.f34455y = c5136g03;
        this.f34456z = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8116h5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        InterfaceC5122Z interfaceC5122Z = this.f34456z;
        C8116h5 c8116h5 = new C8116h5(this.f34450t, this.f34451u, this.f34452v, this.f34453w, this.f34454x, this.f34455y, interfaceC5122Z, interfaceC2717d);
        c8116h5.f34449s = obj;
        return c8116h5;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C11122w c11122w;
        InterfaceC7631D interfaceC7631D;
        InterfaceC5045f interfaceC5045f;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f34448r;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D2 = (InterfaceC7631D) this.f34449s;
            List list = AbstractC8276x5.f35673a;
            c11122w = (C11122w) this.f34450t.getValue();
            if (c11122w != null) {
                interfaceC7631D = interfaceC7631D2;
            }
            return c0900b;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        c11122w = this.f34447q;
        interfaceC7631D = (InterfaceC7631D) this.f34449s;
        AbstractC4759u.m7881Y(obj);
        while (AbstractC7635F.m13242w(interfaceC7631D)) {
            List list2 = AbstractC8276x5.f35673a;
            Long l8 = (Long) this.f34451u.getValue();
            C5132e0 c5132e0 = this.f34452v;
            if (l8 == null) {
                long mo5670L0 = c11122w.mo5670L0();
                if (mo5670L0 < 0) {
                    mo5670L0 = 0;
                }
                c5132e0.m8392g(mo5670L0);
            }
            long mo5731q0 = c11122w.mo5731q0();
            if (mo5731q0 < 0) {
                mo5731q0 = 0;
            }
            C5132e0 c5132e02 = this.f34453w;
            c5132e02.m8392g(mo5731q0);
            long mo5651C = c11122w.mo5651C();
            this.f34454x.m8392g(mo5651C >= 0 ? mo5651C : 0L);
            C4662M mo5676O0 = c11122w.mo5676O0();
            String str = mo5676O0 != null ? mo5676O0.f18120a : null;
            C5136g0 c5136g0 = this.f34455y;
            if (AbstractC5444k.m9023c(str, (String) c5136g0.getValue()) || c11122w.mo5700b() == 3) {
                c5136g0.setValue(str);
            }
            if (str != null && c11122w.mo5673N() && (interfaceC5045f = (InterfaceC5045f) this.f34456z.getValue()) != null) {
                interfaceC5045f.mo360e(str, new Long(c5132e0.m8391f()), new Long(c5132e02.m8391f()));
            }
            this.f34449s = interfaceC7631D;
            this.f34447q = c11122w;
            this.f34448r = 1;
            if (AbstractC7635F.m13231l(500L, this) == enumC2975a) {
                return enumC2975a;
            }
        }
        return c0900b;
    }
}
