package p300i5;

import com.anilili.data.model.Category;
import com.anilili.data.model.EpisodesResult;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.C7643J;
import p322k7.C9528m0;

/* renamed from: i5.s6 */
/* loaded from: classes3.dex */
public final class C8227s6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f35293q;

    /* renamed from: r */
    public /* synthetic */ Object f35294r;

    /* renamed from: s */
    public final /* synthetic */ C9528m0 f35295s;

    /* renamed from: t */
    public final /* synthetic */ C7643J f35296t;

    /* renamed from: u */
    public final /* synthetic */ Category f35297u;

    /* renamed from: v */
    public final /* synthetic */ Double f35298v;

    /* renamed from: w */
    public final /* synthetic */ boolean f35299w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8227s6(C9528m0 c9528m0, C7643J c7643j, Category category, Double d8, boolean z8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f35295s = c9528m0;
        this.f35296t = c7643j;
        this.f35297u = category;
        this.f35298v = d8;
        this.f35299w = z8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8227s6) mo4m((InterfaceC2717d) obj2, new C0914m(((C0914m) obj).f3271m))).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C8227s6 c8227s6 = new C8227s6(this.f35295s, this.f35296t, this.f35297u, this.f35298v, this.f35299w, interfaceC2717d);
        c8227s6.f35294r = obj;
        return c8227s6;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C0914m c0914m;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f35293q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            Object obj2 = ((C0914m) this.f35294r).f3271m;
            EpisodesResult episodesResult = (EpisodesResult) (obj2 instanceof C0913l ? null : obj2);
            if (episodesResult != null) {
                if (C7801A6.m13451s(this.f35297u, this.f35298v, this.f35299w, episodesResult)) {
                    C0914m c0914m2 = new C0914m(obj2);
                    Object value = this.f35295s.getValue();
                    return new C8183o2(c0914m2, (EpisodesResult) (((EpisodesResult) value).isEmpty() ? null : value), 4);
                }
            }
            C0914m c0914m3 = new C0914m(obj2);
            this.f35294r = c0914m3;
            this.f35293q = 1;
            obj = this.f35296t.m13329C(this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
            c0914m = c0914m3;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0914m = (C0914m) this.f35294r;
            AbstractC4759u.m7881Y(obj);
        }
        return new C8183o2(c0914m, (EpisodesResult) obj, 4);
    }
}
