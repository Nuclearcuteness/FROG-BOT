package p091K4;

import com.anilili.data.model.GqlRecommendationsResponse;
import com.anilili.data.model.Media;
import com.anilili.data.model.MediaRecommendationConnection;
import com.anilili.data.model.MediaRecommendationNode;
import com.anilili.data.model.RecommendedMedia;
import com.anilili.data.model.RecommendedMediaData;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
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
import p423w7.C11869z;

/* renamed from: K4.O0 */
/* loaded from: classes.dex */
public final class C2190O0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f7978q;

    /* renamed from: r */
    public final /* synthetic */ C2379c1 f7979r;

    /* renamed from: s */
    public final /* synthetic */ int f7980s;

    /* renamed from: t */
    public final /* synthetic */ boolean f7981t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2190O0(C2379c1 c2379c1, int i8, boolean z8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f7979r = c2379c1;
        this.f7980s = i8;
        this.f7981t = z8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2190O0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2190O0(this.f7979r, this.f7980s, this.f7981t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        RecommendedMedia media;
        MediaRecommendationConnection recommendations;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f7978q;
        C2379c1 c2379c1 = this.f7979r;
        int i9 = 0;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            String m12378t0 = AbstractC7050q.m12378t0("\n            query ($id: Int, $perPage: Int) {\n              Media(id: $id, type: ANIME) {\n                recommendations(sort: [RATING_DESC], perPage: $perPage) {\n                  nodes {\n                    rating\n                    mediaRecommendation { " + c2379c1.f8585l + " }\n                  }\n                }\n              }\n            }\n        ");
            C11837A c11837a = new C11837A();
            AbstractC10108l.m16138q0(c11837a, "id", new Integer(this.f7980s));
            AbstractC10108l.m16138q0(c11837a, "perPage", new Integer(24));
            C11869z m19033a = c11837a.m19033a();
            this.f7978q = 1;
            obj = c2379c1.m4516k(m12378t0, m19033a, false, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        RecommendedMediaData data = ((GqlRecommendationsResponse) c2379c1.f8575b.m19038b((String) obj, GqlRecommendationsResponse.Companion.serializer())).getData();
        List<MediaRecommendationNode> nodes = (data == null || (media = data.getMedia()) == null || (recommendations = media.getRecommendations()) == null) ? null : recommendations.getNodes();
        if (nodes == null) {
            nodes = C1157z.f3959m;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = nodes.iterator();
        while (it.hasNext()) {
            Media mediaRecommendation = ((MediaRecommendationNode) it.next()).getMediaRecommendation();
            if (mediaRecommendation != null) {
                arrayList.add(mediaRecommendation);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            if (!AbstractC1147p.m2294F0(C2379c1.f8573p, ((Media) obj2).getFormat())) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i11 = 0;
        while (i11 < size2) {
            Object obj3 = arrayList2.get(i11);
            i11++;
            Media media2 = (Media) obj3;
            if (!this.f7981t || !media2.isAdult()) {
                arrayList3.add(obj3);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        int size3 = arrayList3.size();
        while (i9 < size3) {
            Object obj4 = arrayList3.get(i9);
            i9++;
            if (AbstractC10303E.m16444H(((Media) obj4).getId(), hashSet)) {
                arrayList4.add(obj4);
            }
        }
        return arrayList4;
    }
}
