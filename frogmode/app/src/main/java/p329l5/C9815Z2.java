package p329l5;

import androidx.lifecycle.EnumC6223p;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p106M1.AbstractC2997b;
import p111M6.AbstractC3103i;
import p153R7.AbstractC4002a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p407v.C11363c;

/* renamed from: l5.Z2 */
/* loaded from: classes3.dex */
public final class C9815Z2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f41662q;

    /* renamed from: r */
    public final /* synthetic */ boolean f41663r;

    /* renamed from: s */
    public final /* synthetic */ boolean f41664s;

    /* renamed from: t */
    public final /* synthetic */ AbstractC2997b f41665t;

    /* renamed from: u */
    public final /* synthetic */ C11363c f41666u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9815Z2(boolean z8, boolean z9, AbstractC2997b abstractC2997b, C11363c c11363c, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41663r = z8;
        this.f41664s = z9;
        this.f41665t = abstractC2997b;
        this.f41666u = c11363c;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9815Z2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9815Z2(this.f41663r, this.f41664s, this.f41665t, this.f41666u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f41662q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (this.f41663r && this.f41664s) {
                EnumC6223p enumC6223p = EnumC6223p.f24880q;
                C9806Y2 c9806y2 = new C9806Y2(this.f41666u, null);
                this.f41662q = 1;
                if (AbstractC4002a.m7155F(this.f41665t, enumC6223p, c9806y2, this) == enumC2975a) {
                    return enumC2975a;
                }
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
