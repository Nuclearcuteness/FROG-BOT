package p329l5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p395t2.AbstractC10980c;

/* renamed from: l5.w */
/* loaded from: classes3.dex */
public final class C10023w extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f42978q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f42979r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f42980s;

    /* renamed from: t */
    public final /* synthetic */ C5130d0 f42981t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10023w(InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, C5130d0 c5130d0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42979r = interfaceC5122Z;
        this.f42980s = interfaceC5122Z2;
        this.f42981t = c5130d0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C10023w) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C10023w(this.f42979r, this.f42980s, this.f42981t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f42978q;
        InterfaceC5122Z interfaceC5122Z = this.f42979r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                this.f42978q = 1;
                if (AbstractC7635F.m13231l(650L, this) == enumC2975a) {
                    return enumC2975a;
                }
            }
            return C0900B.f3255a;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        Boolean bool = Boolean.FALSE;
        this.f42980s.setValue(bool);
        interfaceC5122Z.setValue(bool);
        AbstractC10980c.m17936r(this.f42981t, 1);
        return C0900B.f3255a;
    }
}
