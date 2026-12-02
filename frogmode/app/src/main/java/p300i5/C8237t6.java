package p300i5;

import com.anilili.data.model.EpisodesResult;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.C7643J;
import p322k7.C9528m0;

/* renamed from: i5.t6 */
/* loaded from: classes3.dex */
public final class C8237t6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f35346q;

    /* renamed from: r */
    public final /* synthetic */ C9528m0 f35347r;

    /* renamed from: s */
    public final /* synthetic */ long f35348s;

    /* renamed from: t */
    public final /* synthetic */ C7643J f35349t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8237t6(C9528m0 c9528m0, long j8, C7643J c7643j, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f35347r = c9528m0;
        this.f35348s = j8;
        this.f35349t = c7643j;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8237t6) mo4m((InterfaceC2717d) obj2, (EpisodesResult) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8237t6(this.f35347r, this.f35348s, this.f35349t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f35346q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        EpisodesResult episodesResult = (EpisodesResult) this.f35347r.getValue();
        this.f35346q = 1;
        Object m13452t = C7801A6.m13452t(this.f35348s, this.f35349t, episodesResult, this);
        return m13452t == enumC2975a ? enumC2975a : m13452t;
    }
}
