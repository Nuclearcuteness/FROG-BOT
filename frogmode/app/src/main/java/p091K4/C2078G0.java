package p091K4;

import com.anilili.data.model.GqlPageResponse;
import com.anilili.data.model.Media;
import com.anilili.data.model.Page;
import com.anilili.data.model.PageData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlinx.serialization.KSerializer;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p266e7.AbstractC7050q;
import p293h7.InterfaceC7631D;
import p423w7.AbstractC11847d;
import p423w7.AbstractC11858o;
import p423w7.C11869z;

/* renamed from: K4.G0 */
/* loaded from: classes3.dex */
public final class C2078G0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public String f7554q;

    /* renamed from: r */
    public C2379c1 f7555r;

    /* renamed from: s */
    public Collection f7556s;

    /* renamed from: t */
    public Iterator f7557t;

    /* renamed from: u */
    public KSerializer f7558u;

    /* renamed from: v */
    public AbstractC11847d f7559v;

    /* renamed from: w */
    public int f7560w;

    /* renamed from: x */
    public final /* synthetic */ C2379c1 f7561x;

    /* renamed from: y */
    public final /* synthetic */ List f7562y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2078G0(C2379c1 c2379c1, List list, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f7561x = c2379c1;
        this.f7562y = list;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2078G0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2078G0(this.f7561x, this.f7562y, interfaceC2717d);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00fd  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00d5 -> B:5:0x00d8). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C2379c1 c2379c1;
        String str;
        Collection arrayList;
        Iterator it;
        Page page;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f7560w;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C2379c1 c2379c12 = this.f7561x;
            String m12378t0 = AbstractC7050q.m12378t0("\n            query ($ids: [Int]) {\n              Page(page: 1, perPage: 50) {\n                media(type: ANIME, idMal_in: $ids) { " + c2379c12.f8585l + " }\n              }\n            }\n        ");
            ArrayList m2293E0 = AbstractC1147p.m2293E0(AbstractC1147p.m2295G0(this.f7562y), 50);
            c2379c1 = c2379c12;
            str = m12378t0;
            arrayList = new ArrayList();
            it = m2293E0.iterator();
            if (it.hasNext()) {
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC11847d abstractC11847d = this.f7559v;
            KSerializer serializer = this.f7558u;
            it = this.f7557t;
            arrayList = this.f7556s;
            c2379c1 = this.f7555r;
            str = this.f7554q;
            AbstractC4759u.m7881Y(obj);
            PageData data = ((GqlPageResponse) abstractC11847d.m19038b((String) obj, serializer)).getData();
            List<Media> media = (data != null || (page = data.getPage()) == null) ? null : page.getMedia();
            if (media == null) {
                media = C1157z.f3959m;
            }
            AbstractC1154w.m2361v0(arrayList, media);
            if (it.hasNext()) {
                List list = (List) it.next();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                List list2 = list;
                ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(AbstractC11858o.m19044a(new Integer(((Number) it2.next()).intValue())));
                }
                C11869z c11869z = new C11869z(linkedHashMap);
                abstractC11847d = c2379c1.f8575b;
                serializer = GqlPageResponse.Companion.serializer();
                this.f7554q = str;
                this.f7555r = c2379c1;
                this.f7556s = arrayList;
                this.f7557t = it;
                this.f7558u = serializer;
                this.f7559v = abstractC11847d;
                this.f7560w = 1;
                obj = c2379c1.m4516k(str, c11869z, false, this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
                PageData data2 = ((GqlPageResponse) abstractC11847d.m19038b((String) obj, serializer)).getData();
                if (data2 != null) {
                }
                if (media == null) {
                }
                AbstractC1154w.m2361v0(arrayList, media);
                if (it.hasNext()) {
                    return (List) arrayList;
                }
            }
        }
    }
}
