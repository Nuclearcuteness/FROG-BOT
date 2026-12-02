package p329l5;

import androidx.lifecycle.EnumC6223p;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p106M1.AbstractC2997b;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;

/* renamed from: l5.l2 */
/* loaded from: classes3.dex */
public final class C9927l2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f42412q;

    /* renamed from: r */
    public final /* synthetic */ AbstractC2997b f42413r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5042c f42414s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f42415t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f42416u;

    /* renamed from: v */
    public final /* synthetic */ C5130d0 f42417v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9927l2(AbstractC2997b abstractC2997b, InterfaceC5042c interfaceC5042c, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, C5130d0 c5130d0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42413r = abstractC2997b;
        this.f42414s = interfaceC5042c;
        this.f42415t = interfaceC5122Z;
        this.f42416u = interfaceC5122Z2;
        this.f42417v = c5130d0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9927l2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9927l2(this.f42413r, this.f42414s, this.f42415t, this.f42416u, this.f42417v, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f42412q;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f42415t;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                this.f42412q = 1;
                if (AbstractC7635F.m13231l(1200L, this) == enumC2975a) {
                    return enumC2975a;
                }
            }
            return c0900b;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        if (this.f42413r.mo5283b().compareTo(EnumC6223p.f24880q) >= 0) {
            try {
                this.f42414s.mo350c(AbstractC7049p.m12336H1("https://frogmode.finalant8.chatgpt.site", '/') + "/donate/");
            } catch (Exception unused) {
                this.f42416u.setValue("Couldn't open a browser. Tap the frog to try again.");
            }
        }
        this.f42417v.m8390g(0);
        interfaceC5122Z.setValue(Boolean.FALSE);
        return c0900b;
    }
}
