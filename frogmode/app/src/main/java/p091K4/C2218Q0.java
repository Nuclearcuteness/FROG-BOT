package p091K4;

import com.anilili.data.model.GqlStudioPageResponse;
import com.anilili.data.model.StudioNode;
import com.anilili.data.model.StudioPage;
import com.anilili.data.model.StudioPageData;
import java.util.ArrayList;
import java.util.Collection;
import kotlinx.serialization.KSerializer;
import p041E6.C0900B;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p266e7.AbstractC7049p;
import p293h7.InterfaceC7631D;
import p333m0.AbstractC10108l;
import p423w7.C11837A;
import p423w7.C11862s;
import p423w7.C11869z;

/* renamed from: K4.Q0 */
/* loaded from: classes3.dex */
public final class C2218Q0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C11862s f8066q;

    /* renamed from: r */
    public KSerializer f8067r;

    /* renamed from: s */
    public int f8068s;

    /* renamed from: t */
    public final /* synthetic */ String f8069t;

    /* renamed from: u */
    public final /* synthetic */ C2379c1 f8070u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2218Q0(String str, C2379c1 c2379c1, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f8069t = str;
        this.f8070u = c2379c1;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2218Q0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2218Q0(this.f8069t, this.f8070u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        C11862s c11862s;
        KSerializer kSerializer;
        String name;
        StudioPage page;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f8068s;
        Collection collection = C1157z.f3959m;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            String obj2 = AbstractC7049p.m12333E1(this.f8069t).toString();
            if (obj2.length() == 0) {
                return collection;
            }
            C11837A c11837a = new C11837A();
            AbstractC10108l.m16139r0(c11837a, "search", obj2);
            AbstractC10108l.m16138q0(c11837a, "perPage", new Integer(AbstractC3487a.m6301E(12, 1, 25)));
            C11869z m19033a = c11837a.m19033a();
            C2379c1 c2379c1 = this.f8070u;
            C11862s c11862s2 = c2379c1.f8575b;
            KSerializer serializer = GqlStudioPageResponse.Companion.serializer();
            this.f8066q = c11862s2;
            this.f8067r = serializer;
            this.f8068s = 1;
            obj = c2379c1.m4516k("query ($search: String, $perPage: Int) {\n  Page(page: 1, perPage: $perPage) {\n    studios(search: $search, sort: [SEARCH_MATCH]) {\n      id\n      name\n      isAnimationStudio\n    }\n  }\n}", m19033a, false, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
            c11862s = c11862s2;
            kSerializer = serializer;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kSerializer = this.f8067r;
            c11862s = this.f8066q;
            AbstractC4759u.m7881Y(obj);
        }
        StudioPageData data = ((GqlStudioPageResponse) c11862s.m19038b((String) obj, kSerializer)).getData();
        Collection studios = (data == null || (page = data.getPage()) == null) ? null : page.getStudios();
        if (studios != null) {
            collection = studios;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj3 : collection) {
            StudioNode studioNode = (StudioNode) obj3;
            if (studioNode.getId() > 0 && studioNode.isAnimationStudio() && (name = studioNode.getName()) != null && !AbstractC7049p.m12354c1(name)) {
                arrayList.add(obj3);
            }
        }
        return arrayList;
    }
}
