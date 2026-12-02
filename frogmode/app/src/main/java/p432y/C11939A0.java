package p432y;

import androidx.compose.foundation.gestures.AbstractC6072a;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p333m0.AbstractC10102f;

/* renamed from: y.A0 */
/* loaded from: classes3.dex */
public final class C11939A0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f50425q;

    /* renamed from: r */
    public final /* synthetic */ C11943C0 f50426r;

    /* renamed from: s */
    public final /* synthetic */ float f50427s;

    /* renamed from: t */
    public final /* synthetic */ float f50428t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11939A0(C11943C0 c11943c0, float f8, float f9, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50426r = c11943c0;
        this.f50427s = f8;
        this.f50428t = f9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11939A0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C11939A0(this.f50426r, this.f50427s, this.f50428t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f50425q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C11959K0 c11959k0 = this.f50426r.f50457O;
            long m16042I = AbstractC10102f.m16042I(this.f50427s, this.f50428t);
            this.f50425q = 1;
            if (AbstractC6072a.m10187a(c11959k0, m16042I, this) == enumC2975a) {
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
