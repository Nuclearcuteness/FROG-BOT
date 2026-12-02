package p437y4;

import com.anilili.data.model.EpisodesResult;
import java.util.Set;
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

/* renamed from: y4.b0 */
/* loaded from: classes3.dex */
public final class C12190b0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f51445q;

    /* renamed from: r */
    public /* synthetic */ Object f51446r;

    /* renamed from: s */
    public final /* synthetic */ C12221l1 f51447s;

    /* renamed from: t */
    public final /* synthetic */ int f51448t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12190b0(C12221l1 c12221l1, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f51447s = c12221l1;
        this.f51448t = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12190b0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C12190b0 c12190b0 = new C12190b0(this.f51447s, this.f51448t, interfaceC2717d);
        c12190b0.f51446r = obj;
        return c12190b0;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f51445q;
        int i9 = this.f51448t;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C12221l1 c12221l1 = this.f51447s;
                this.f51445q = 1;
                Set set = C12221l1.f51585q;
                obj = c12221l1.m19407F(i9, false, this);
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
            C3057n0.f11008a.m5419t("Miruro episodes failed id=" + i9, m1988a);
        }
        return m7903z instanceof C0913l ? new EpisodesResult(C1157z.f3959m, null, 2, null) : m7903z;
    }
}
