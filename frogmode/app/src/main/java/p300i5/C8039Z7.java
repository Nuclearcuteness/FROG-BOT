package p300i5;

import com.anilili.data.model.EpisodesResult;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p349o.AbstractC10303E;
import p437y4.C12221l1;

/* renamed from: i5.Z7 */
/* loaded from: classes3.dex */
public final class C8039Z7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f33821q;

    /* renamed from: r */
    public /* synthetic */ Object f33822r;

    /* renamed from: s */
    public final /* synthetic */ C7893J8 f33823s;

    /* renamed from: t */
    public final /* synthetic */ int f33824t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8039Z7(int i8, InterfaceC2717d interfaceC2717d, C7893J8 c7893j8) {
        super(2, interfaceC2717d);
        this.f33823s = c7893j8;
        this.f33824t = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8039Z7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C8039Z7 c8039z7 = new C8039Z7(this.f33824t, interfaceC2717d, this.f33823s);
        c8039z7.f33822r = obj;
        return c8039z7;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f33821q;
        int i9 = this.f33824t;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C12221l1 c12221l1 = this.f33823s.f32585b;
                this.f33821q = 1;
                obj = c12221l1.m19407F(i9, true, this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            m7903z = (EpisodesResult) obj;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            AbstractC10303E.m16440D("Watch catalog refresh miruro failed id=", i9, C3057n0.f11008a, m1988a);
        }
        return m7903z instanceof C0913l ? new EpisodesResult(C1157z.f3959m, null, 2, null) : m7903z;
    }
}
