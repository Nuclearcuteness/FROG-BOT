package p162T;

import android.window.BackEvent;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p170U.AbstractC4597I;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p407v.C11363c;

/* renamed from: T.T0 */
/* loaded from: classes3.dex */
public final class C4302T0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f16304q;

    /* renamed from: r */
    public final /* synthetic */ C11363c f16305r;

    /* renamed from: s */
    public final /* synthetic */ BackEvent f16306s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4302T0(C11363c c11363c, BackEvent backEvent, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f16305r = c11363c;
        this.f16306s = backEvent;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4302T0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4302T0(this.f16305r, this.f16306s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f16304q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            Float f8 = new Float(AbstractC4597I.f17829a.mo926a(this.f16306s.getProgress()));
            this.f16304q = 1;
            if (this.f16305r.m18568e(this, f8) == enumC2975a) {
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
