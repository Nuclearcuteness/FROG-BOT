package p432y;

import p009B0.C0305v;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p293h7.InterfaceC7631D;
import p350o0.C10333c;

/* renamed from: y.c1 */
/* loaded from: classes3.dex */
public final class C11997c1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f50651q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5045f f50652r;

    /* renamed from: s */
    public final /* synthetic */ C12008g0 f50653s;

    /* renamed from: t */
    public final /* synthetic */ C0305v f50654t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11997c1(InterfaceC5045f interfaceC5045f, C12008g0 c12008g0, C0305v c0305v, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50652r = interfaceC5045f;
        this.f50653s = c12008g0;
        this.f50654t = c0305v;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11997c1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C11997c1(this.f50652r, this.f50653s, this.f50654t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f50651q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C10333c c10333c = new C10333c(this.f50654t.f975c);
            this.f50651q = 1;
            if (this.f50652r.mo360e(this.f50653s, c10333c, this) == enumC2975a) {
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
