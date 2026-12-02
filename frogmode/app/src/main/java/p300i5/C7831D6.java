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
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.C7643J;
import p437y4.C12263z1;
import p437y4.EnumC12257x1;

/* renamed from: i5.D6 */
/* loaded from: classes3.dex */
public final class C7831D6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f32107q;

    /* renamed from: r */
    public /* synthetic */ Object f32108r;

    /* renamed from: s */
    public final /* synthetic */ String f32109s;

    /* renamed from: t */
    public final /* synthetic */ Category f32110t;

    /* renamed from: u */
    public final /* synthetic */ Double f32111u;

    /* renamed from: v */
    public final /* synthetic */ boolean f32112v;

    /* renamed from: w */
    public final /* synthetic */ C7643J f32113w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7831D6(String str, Category category, Double d8, boolean z8, C7643J c7643j, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f32109s = str;
        this.f32110t = category;
        this.f32111u = d8;
        this.f32112v = z8;
        this.f32113w = c7643j;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7831D6) mo4m((InterfaceC2717d) obj2, (EpisodesResult) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C7831D6 c7831d6 = new C7831D6(this.f32109s, this.f32110t, this.f32111u, this.f32112v, this.f32113w, interfaceC2717d);
        c7831d6.f32108r = obj;
        return c7831d6;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EpisodesResult episodesResult;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f32107q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            EpisodesResult episodesResult2 = (EpisodesResult) this.f32108r;
            AbstractC5444k.m9028h(episodesResult2, "catalog");
            String str = this.f32109s;
            AbstractC5444k.m9028h(str, "preferred");
            Category category = this.f32110t;
            AbstractC5444k.m9028h(category, "category");
            C12263z1 c12263z1 = C12263z1.f51811a;
            if (C12263z1.m19482j(str) == EnumC12257x1.f51790n) {
                if (this.f32112v) {
                    category = Category.DUB;
                }
                ProviderData provider = episodesResult2.provider(str);
                List<EpisodeItem> episodes = provider != null ? provider.episodes(C12263z1.m19474b(str, category)) : null;
                if (episodes == null) {
                    episodes = C1157z.f3959m;
                }
                if (!episodes.isEmpty()) {
                    Double d8 = this.f32111u;
                    if (d8 != null) {
                        List<EpisodeItem> list = episodes;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                if (AbstractC5444k.m9021a(((EpisodeItem) it.next()).getNumber(), d8)) {
                                }
                            }
                        }
                    }
                    return new C8183o2((C0914m) null, episodesResult2, true);
                }
            }
            this.f32108r = episodesResult2;
            this.f32107q = 1;
            Object m13329C = this.f32113w.m13329C(this);
            EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
            if (m13329C == enumC2975a) {
                return enumC2975a;
            }
            episodesResult = episodesResult2;
            obj = m13329C;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            episodesResult = (EpisodesResult) this.f32108r;
            AbstractC4759u.m7881Y(obj);
        }
        return new C8183o2((C0914m) obj, episodesResult, 4);
    }
}
