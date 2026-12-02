package p091K4;

import com.anilili.data.model.AiringSchedule;
import com.anilili.data.model.GqlScheduleResponse;
import com.anilili.data.model.Media;
import com.anilili.data.model.SchedulePage;
import com.anilili.data.model.SchedulePageData;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlinx.serialization.KSerializer;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1154w;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.C5455v;
import p266e7.AbstractC7050q;
import p293h7.InterfaceC7631D;
import p333m0.AbstractC10108l;
import p423w7.C11837A;
import p423w7.C11862s;
import p423w7.C11869z;

/* renamed from: K4.w0 */
/* loaded from: classes3.dex */
public final class C2658w0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public String f9512q;

    /* renamed from: r */
    public List f9513r;

    /* renamed from: s */
    public C5455v f9514s;

    /* renamed from: t */
    public C11862s f9515t;

    /* renamed from: u */
    public KSerializer f9516u;

    /* renamed from: v */
    public int f9517v;

    /* renamed from: w */
    public final /* synthetic */ C2379c1 f9518w;

    /* renamed from: x */
    public final /* synthetic */ long f9519x;

    /* renamed from: y */
    public final /* synthetic */ long f9520y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2658w0(C2379c1 c2379c1, long j8, long j9, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f9518w = c2379c1;
        this.f9519x = j8;
        this.f9520y = j9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2658w0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2658w0(this.f9518w, this.f9519x, this.f9520y, interfaceC2717d);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00ad A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x00bc  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x00ab -> B:5:0x00ae). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        String str;
        List list;
        C5455v c5455v;
        boolean z8;
        SchedulePage page;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f9517v;
        C2379c1 c2379c1 = this.f9518w;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            String m12378t0 = AbstractC7050q.m12378t0("\n                query ($start: Int, $end: Int, $page: Int) {\n                  Page(page: $page, perPage: 50) {\n                    pageInfo { hasNextPage currentPage }\n                    airingSchedules(airingAt_greater: $start, airingAt_lesser: $end, sort: TIME) {\n                      episode\n                      airingAt\n                      media { " + c2379c1.f8585l + " }\n                    }\n                  }\n                }\n            ");
            ArrayList arrayList = new ArrayList();
            C5455v c5455v2 = new C5455v();
            c5455v2.f22111m = 1;
            str = m12378t0;
            list = arrayList;
            c5455v = c5455v2;
            z8 = true;
            if (z8) {
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList2 = new ArrayList();
            while (r1.hasNext()) {
            }
            return arrayList2;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        KSerializer serializer = this.f9516u;
        C11862s c11862s = this.f9515t;
        c5455v = this.f9514s;
        list = this.f9513r;
        str = this.f9512q;
        AbstractC4759u.m7881Y(obj);
        SchedulePageData data = ((GqlScheduleResponse) c11862s.m19038b((String) obj, serializer)).getData();
        if (data != null && (page = data.getPage()) != null) {
            AbstractC1154w.m2361v0(list, page.getAiringSchedules());
            z8 = page.getPageInfo().getHasNextPage();
            c5455v.f22111m++;
            if (z8 && c5455v.f22111m <= 10) {
                C11837A c11837a = new C11837A();
                AbstractC10108l.m16138q0(c11837a, "start", new Long(this.f9519x - 1));
                AbstractC10108l.m16138q0(c11837a, "end", new Long(this.f9520y));
                AbstractC10108l.m16138q0(c11837a, "page", new Integer(c5455v.f22111m));
                C11869z m19033a = c11837a.m19033a();
                c11862s = c2379c1.f8575b;
                serializer = GqlScheduleResponse.Companion.serializer();
                this.f9512q = str;
                this.f9513r = list;
                this.f9514s = c5455v;
                this.f9515t = c11862s;
                this.f9516u = serializer;
                this.f9517v = 1;
                obj = c2379c1.m4516k(str, m19033a, false, this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
                SchedulePageData data2 = ((GqlScheduleResponse) c11862s.m19038b((String) obj, serializer)).getData();
                if (data2 != null) {
                    AbstractC1154w.m2361v0(list, page.getAiringSchedules());
                    z8 = page.getPageInfo().getHasNextPage();
                    c5455v.f22111m++;
                    if (z8) {
                        C11837A c11837a2 = new C11837A();
                        AbstractC10108l.m16138q0(c11837a2, "start", new Long(this.f9519x - 1));
                        AbstractC10108l.m16138q0(c11837a2, "end", new Long(this.f9520y));
                        AbstractC10108l.m16138q0(c11837a2, "page", new Integer(c5455v.f22111m));
                        C11869z m19033a2 = c11837a2.m19033a();
                        c11862s = c2379c1.f8575b;
                        serializer = GqlScheduleResponse.Companion.serializer();
                        this.f9512q = str;
                        this.f9513r = list;
                        this.f9514s = c5455v;
                        this.f9515t = c11862s;
                        this.f9516u = serializer;
                        this.f9517v = 1;
                        obj = c2379c1.m4516k(str, m19033a2, false, this);
                        if (obj == enumC2975a) {
                        }
                        SchedulePageData data22 = ((GqlScheduleResponse) c11862s.m19038b((String) obj, serializer)).getData();
                        if (data22 != null) {
                        }
                    }
                }
            }
        }
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList22 = new ArrayList();
        for (Object obj2 : list) {
            AiringSchedule airingSchedule = (AiringSchedule) obj2;
            Long l8 = new Long(airingSchedule.getAiringAt());
            Media media = airingSchedule.getMedia();
            if (hashSet2.add(new C0911j(l8, media != null ? new Integer(media.getId()) : null))) {
                arrayList22.add(obj2);
            }
        }
        return arrayList22;
    }
}
