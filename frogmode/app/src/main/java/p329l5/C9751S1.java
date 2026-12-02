package p329l5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p407v.AbstractC11365d;
import p407v.C11326B0;
import p407v.C11363c;

/* renamed from: l5.S1 */
/* loaded from: classes3.dex */
public final class C9751S1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f41246q;

    /* renamed from: r */
    public final /* synthetic */ C11363c f41247r;

    /* renamed from: s */
    public final /* synthetic */ int f41248s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9751S1(int i8, InterfaceC2717d interfaceC2717d, C11363c c11363c) {
        super(2, interfaceC2717d);
        this.f41247r = c11363c;
        this.f41248s = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9751S1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9751S1(this.f41248s, interfaceC2717d, this.f41247r);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f41246q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            Float f8 = new Float(this.f41248s / 100.0f);
            C11326B0 m18587r = AbstractC11365d.m18587r(700, 0, null, 6);
            this.f41246q = 1;
            if (C11363c.m18566c(this.f41247r, f8, m18587r, null, this, 12) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return C0900B.f3255a;
    }
}
