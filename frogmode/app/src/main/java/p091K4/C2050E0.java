package p091K4;

import com.anilili.data.model.AiringSchedule;
import com.anilili.data.model.GqlHomeCollectionsResponse;
import com.anilili.data.model.HomeCollections;
import com.anilili.data.model.HomeCollectionsData;
import com.anilili.data.model.Media;
import com.anilili.data.model.Page;
import com.anilili.data.model.SchedulePage;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.KSerializer;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p266e7.AbstractC7050q;
import p293h7.InterfaceC7631D;
import p333m0.AbstractC10108l;
import p349o.AbstractC10303E;
import p423w7.C11837A;
import p423w7.C11862s;
import p423w7.C11869z;

/* renamed from: K4.E0 */
/* loaded from: classes.dex */
public final class C2050E0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C11862s f7440q;

    /* renamed from: r */
    public KSerializer f7441r;

    /* renamed from: s */
    public int f7442s;

    /* renamed from: t */
    public final /* synthetic */ C2379c1 f7443t;

    /* renamed from: u */
    public final /* synthetic */ boolean f7444u;

    /* renamed from: v */
    public final /* synthetic */ C2349a f7445v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2050E0(C2379c1 c2379c1, boolean z8, C2349a c2349a, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f7443t = c2379c1;
        this.f7444u = z8;
        this.f7445v = c2349a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2050E0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2050E0(this.f7443t, this.f7444u, this.f7445v, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C11862s c11862s;
        KSerializer kSerializer;
        Page upcoming;
        Page topRated;
        Page movies;
        Page popular;
        SchedulePage newest;
        Page spotlight;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f7442s;
        int i9 = 0;
        boolean z8 = this.f7444u;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C2379c1 c2379c1 = this.f7443t;
            StringBuilder sb = new StringBuilder("\n            query ($isAdult: Boolean, $airedBefore: Int, $season: MediaSeason, $seasonYear: Int) {\n              spotlight: Page(page: 1, perPage: 30) {\n                media(type: ANIME, sort: [TRENDING_DESC], isAdult: $isAdult) { ");
            sb.append(c2379c1.f8586m);
            sb.append(" }\n              }\n              newest: Page(page: 1, perPage: 50) {\n                airingSchedules(airingAt_lesser: $airedBefore, sort: TIME_DESC) {\n                  media { ");
            String str = c2379c1.f8585l;
            AbstractC0203L.m525z(sb, str, " }\n                }\n              }\n              popular: Page(page: 1, perPage: 30) {\n                media(type: ANIME, season: $season, seasonYear: $seasonYear, sort: [POPULARITY_DESC], isAdult: $isAdult) { ", str, " }\n              }\n              movies: Page(page: 1, perPage: 30) {\n                media(type: ANIME, format: MOVIE, sort: [POPULARITY_DESC], isAdult: $isAdult) { ");
            AbstractC0203L.m525z(sb, str, " }\n              }\n              topRated: Page(page: 1, perPage: 30) {\n                media(type: ANIME, sort: [SCORE_DESC], isAdult: $isAdult) { ", str, " }\n              }\n              upcoming: Page(page: 1, perPage: 30) {\n                media(type: ANIME, status: NOT_YET_RELEASED, sort: [POPULARITY_DESC], isAdult: $isAdult) { ");
            sb.append(str);
            sb.append(" }\n              }\n            }\n        ");
            String m12378t0 = AbstractC7050q.m12378t0(sb.toString());
            C11837A c11837a = new C11837A();
            if (z8) {
                AbstractC10108l.m16137p0(c11837a, "isAdult", Boolean.FALSE);
            }
            C2349a c2349a = this.f7445v;
            AbstractC10108l.m16139r0(c11837a, "season", c2349a.m4492a());
            AbstractC10108l.m16138q0(c11837a, "seasonYear", new Integer(c2349a.m4493b()));
            AbstractC10108l.m16138q0(c11837a, "airedBefore", new Long((System.currentTimeMillis() / 1000) - 5400));
            C11869z m19033a = c11837a.m19033a();
            C11862s c11862s2 = c2379c1.f8575b;
            KSerializer serializer = GqlHomeCollectionsResponse.Companion.serializer();
            this.f7440q = c11862s2;
            this.f7441r = serializer;
            this.f7442s = 1;
            obj = c2379c1.m4516k(m12378t0, m19033a, false, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
            c11862s = c11862s2;
            kSerializer = serializer;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kSerializer = this.f7441r;
            c11862s = this.f7440q;
            AbstractC4759u.m7881Y(obj);
        }
        HomeCollectionsData data = ((GqlHomeCollectionsResponse) c11862s.m19038b((String) obj, kSerializer)).getData();
        List<Media> list = null;
        List<Media> media = (data == null || (spotlight = data.getSpotlight()) == null) ? null : spotlight.getMedia();
        C1157z c1157z = C1157z.f3959m;
        List<Media> list2 = media == null ? c1157z : media;
        List<AiringSchedule> airingSchedules = (data == null || (newest = data.getNewest()) == null) ? null : newest.getAiringSchedules();
        if (airingSchedules == null) {
            airingSchedules = c1157z;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = airingSchedules.iterator();
        while (it.hasNext()) {
            Media media2 = ((AiringSchedule) it.next()).getMedia();
            if (media2 != null) {
                arrayList.add(media2);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            if (AbstractC10303E.m16444H(((Media) obj2).getId(), hashSet)) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        while (i9 < size2) {
            Object obj3 = arrayList2.get(i9);
            i9++;
            Media media3 = (Media) obj3;
            if (!z8 || !media3.isAdult()) {
                arrayList3.add(obj3);
            }
        }
        List<Media> media4 = (data == null || (popular = data.getPopular()) == null) ? null : popular.getMedia();
        List<Media> list3 = media4 == null ? c1157z : media4;
        List<Media> media5 = (data == null || (movies = data.getMovies()) == null) ? null : movies.getMedia();
        List<Media> list4 = media5 == null ? c1157z : media5;
        List<Media> media6 = (data == null || (topRated = data.getTopRated()) == null) ? null : topRated.getMedia();
        List<Media> list5 = media6 == null ? c1157z : media6;
        if (data != null && (upcoming = data.getUpcoming()) != null) {
            list = upcoming.getMedia();
        }
        return new HomeCollections(list2, arrayList3, list3, list4, list5, list == null ? c1157z : list);
    }
}
