package p300i5;

import com.anilili.data.model.Category;
import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.EpisodesResult;
import com.anilili.data.model.ProviderData;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p041E6.C0900B;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.C7643J;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p437y4.C12263z1;

/* renamed from: i5.A6 */
/* loaded from: classes3.dex */
public final class C7801A6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f31958q;

    /* renamed from: r */
    public final /* synthetic */ C9528m0 f31959r;

    /* renamed from: s */
    public final /* synthetic */ Category f31960s;

    /* renamed from: t */
    public final /* synthetic */ Double f31961t;

    /* renamed from: u */
    public final /* synthetic */ boolean f31962u;

    /* renamed from: v */
    public final /* synthetic */ C7643J f31963v;

    /* renamed from: w */
    public final /* synthetic */ C7643J f31964w;

    /* renamed from: x */
    public final /* synthetic */ long f31965x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7801A6(C9528m0 c9528m0, Category category, Double d8, boolean z8, C7643J c7643j, C7643J c7643j2, long j8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f31959r = c9528m0;
        this.f31960s = category;
        this.f31961t = d8;
        this.f31962u = z8;
        this.f31963v = c7643j;
        this.f31964w = c7643j2;
        this.f31965x = j8;
    }

    /* renamed from: s */
    public static final boolean m13451s(Category category, Double d8, boolean z8, EpisodesResult episodesResult) {
        AbstractC5444k.m9028h(episodesResult, "catalog");
        AbstractC5444k.m9028h(category, "category");
        if (z8) {
            category = Category.DUB;
        }
        List<ProviderData> providers = episodesResult.getProviders();
        if ((providers instanceof Collection) && providers.isEmpty()) {
            return false;
        }
        for (ProviderData providerData : providers) {
            C12263z1 c12263z1 = C12263z1.f51811a;
            List<EpisodeItem> episodes = providerData.episodes(C12263z1.m19474b(providerData.getName(), category));
            if (!episodes.isEmpty()) {
                if (d8 == null) {
                    return true;
                }
                List<EpisodeItem> list = episodes;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (AbstractC5444k.m9021a(((EpisodeItem) it.next()).getNumber(), d8)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m13452t(long j8, C7643J c7643j, EpisodesResult episodesResult, AbstractC3097c abstractC3097c) {
        C8287y6 c8287y6;
        int i8;
        if (abstractC3097c instanceof C8287y6) {
            c8287y6 = (C8287y6) abstractC3097c;
            int i9 = c8287y6.f35780r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c8287y6.f35780r = i9 - Integer.MIN_VALUE;
                Object obj = c8287y6.f35779q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c8287y6.f35780r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C8297z6 c8297z6 = new C8297z6(c7643j, null);
                    c8287y6.f35778p = episodesResult;
                    c8287y6.f35780r = 1;
                    obj = AbstractC7635F.m13218J(j8, c8297z6, c8287y6);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    episodesResult = c8287y6.f35778p;
                    AbstractC4759u.m7881Y(obj);
                }
                return new C8183o2((C0914m) obj, episodesResult, true);
            }
        }
        c8287y6 = new C8287y6(abstractC3097c);
        Object obj2 = c8287y6.f35779q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c8287y6.f35780r;
        if (i8 != 0) {
        }
        return new C8183o2((C0914m) obj2, episodesResult, true);
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7801A6) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7801A6(this.f31959r, this.f31960s, this.f31961t, this.f31962u, this.f31963v, this.f31964w, this.f31965x, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f31958q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        C8277x6 c8277x6 = new C8277x6(this.f31959r, this.f31960s, this.f31961t, this.f31962u, this.f31963v, this.f31964w, this.f31965x, null);
        this.f31958q = 1;
        Object m13230k = AbstractC7635F.m13230k(c8277x6, this);
        return m13230k == enumC2975a ? enumC2975a : m13230k;
    }
}
