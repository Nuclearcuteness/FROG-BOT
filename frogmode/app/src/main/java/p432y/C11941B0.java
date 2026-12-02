package p432y;

import androidx.compose.foundation.gestures.AbstractC6072a;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p350o0.C10333c;

/* renamed from: y.B0 */
/* loaded from: classes.dex */
public final class C11941B0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f50432q;

    /* renamed from: r */
    public /* synthetic */ long f50433r;

    /* renamed from: s */
    public final /* synthetic */ C11943C0 f50434s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11941B0(C11943C0 c11943c0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50434s = c11943c0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        long j8 = ((C10333c) obj).f44133a;
        C11941B0 c11941b0 = new C11941B0(this.f50434s, (InterfaceC2717d) obj2);
        c11941b0.f50433r = j8;
        return c11941b0.mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C11941B0 c11941b0 = new C11941B0(this.f50434s, interfaceC2717d);
        c11941b0.f50433r = ((C10333c) obj).f44133a;
        return c11941b0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f50432q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        long j8 = this.f50433r;
        C11959K0 c11959k0 = this.f50434s.f50457O;
        this.f50432q = 1;
        Object m10187a = AbstractC6072a.m10187a(c11959k0, j8, this);
        return m10187a == enumC2975a ? enumC2975a : m10187a;
    }
}
