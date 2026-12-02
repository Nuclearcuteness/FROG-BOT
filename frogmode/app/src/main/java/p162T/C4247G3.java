package p162T;

import androidx.compose.material3.AbstractC6090a;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p407v.C11363c;
import p407v.InterfaceC11381l;

/* renamed from: T.G3 */
/* loaded from: classes3.dex */
public final class C4247G3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f15972q;

    /* renamed from: r */
    public final /* synthetic */ C4257I3 f15973r;

    /* renamed from: s */
    public final /* synthetic */ float f15974s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4247G3(C4257I3 c4257i3, float f8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f15973r = c4257i3;
        this.f15974s = f8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4247G3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4247G3(this.f15973r, this.f15974s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f15972q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C4257I3 c4257i3 = this.f15973r;
            C11363c c11363c = c4257i3.f16027C;
            if (c11363c != null) {
                Float f8 = new Float(this.f15974s);
                InterfaceC11381l interfaceC11381l = c4257i3.f16026B ? AbstractC6090a.f24490f : AbstractC6090a.f24491g;
                this.f15972q = 1;
                obj = C11363c.m18566c(c11363c, f8, interfaceC11381l, null, this, 12);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            }
            return C0900B.f3255a;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC4759u.m7881Y(obj);
        return C0900B.f3255a;
    }
}
