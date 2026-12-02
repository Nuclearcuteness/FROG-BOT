package p300i5;

import com.anilili.data.model.Category;
import com.anilili.data.model.EpisodesResult;
import p041E6.C0900B;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.C7643J;

/* renamed from: i5.u6 */
/* loaded from: classes3.dex */
public final class C8247u6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f35418q;

    /* renamed from: r */
    public /* synthetic */ Object f35419r;

    /* renamed from: s */
    public final /* synthetic */ C7643J f35420s;

    /* renamed from: t */
    public final /* synthetic */ Category f35421t;

    /* renamed from: u */
    public final /* synthetic */ Double f35422u;

    /* renamed from: v */
    public final /* synthetic */ boolean f35423v;

    /* renamed from: w */
    public final /* synthetic */ long f35424w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8247u6(C7643J c7643j, Category category, Double d8, boolean z8, long j8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f35420s = c7643j;
        this.f35421t = category;
        this.f35422u = d8;
        this.f35423v = z8;
        this.f35424w = j8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8247u6) mo4m((InterfaceC2717d) obj2, (EpisodesResult) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C8247u6 c8247u6 = new C8247u6(this.f35420s, this.f35421t, this.f35422u, this.f35423v, this.f35424w, interfaceC2717d);
        c8247u6.f35419r = obj;
        return c8247u6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x003d, code lost:
    
        if (r7 == r0) goto L19;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EpisodesResult episodesResult;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f35418q;
        if (i8 != 0) {
            if (i8 == 1) {
                AbstractC4759u.m7881Y(obj);
                return (C8183o2) obj;
            }
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            episodesResult = (EpisodesResult) this.f35419r;
            AbstractC4759u.m7881Y(obj);
            return new C8183o2((C0914m) obj, episodesResult, 4);
        }
        AbstractC4759u.m7881Y(obj);
        EpisodesResult episodesResult2 = (EpisodesResult) this.f35419r;
        boolean m13451s = C7801A6.m13451s(this.f35421t, this.f35422u, this.f35423v, episodesResult2);
        C7643J c7643j = this.f35420s;
        if (m13451s) {
            this.f35418q = 1;
            obj = C7801A6.m13452t(this.f35424w, c7643j, episodesResult2, this);
        } else {
            this.f35419r = episodesResult2;
            this.f35418q = 2;
            Object m13329C = c7643j.m13329C(this);
            if (m13329C != enumC2975a) {
                episodesResult = episodesResult2;
                obj = m13329C;
                return new C8183o2((C0914m) obj, episodesResult, 4);
            }
        }
        return enumC2975a;
    }
}
