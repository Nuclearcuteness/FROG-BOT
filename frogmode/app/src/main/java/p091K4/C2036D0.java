package p091K4;

import com.anilili.data.model.DiscoverOptions;
import com.anilili.data.model.DiscoverOptionsData;
import com.anilili.data.model.GqlDiscoverOptionsResponse;
import com.anilili.data.model.MediaTag;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p423w7.C11869z;

/* renamed from: K4.D0 */
/* loaded from: classes3.dex */
public final class C2036D0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f7375q;

    /* renamed from: r */
    public final /* synthetic */ C2379c1 f7376r;

    /* renamed from: s */
    public final /* synthetic */ boolean f7377s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2036D0(C2379c1 c2379c1, boolean z8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f7376r = c2379c1;
        this.f7377s = z8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2036D0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2036D0(this.f7376r, this.f7377s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f7375q;
        C2379c1 c2379c1 = this.f7376r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C11869z c11869z = new C11869z(new LinkedHashMap());
            this.f7375q = 1;
            Set set = C2379c1.f8572o;
            obj = c2379c1.m4516k("query {\n  GenreCollection\n  MediaTagCollection { name description category isAdult }\n}", c11869z, false, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        DiscoverOptionsData data = ((GqlDiscoverOptionsResponse) c2379c1.f8575b.m19038b((String) obj, GqlDiscoverOptionsResponse.Companion.serializer())).getData();
        List<String> genres = data != null ? data.getGenres() : null;
        List<MediaTag> list = C1157z.f3959m;
        if (genres == null) {
            genres = list;
        }
        List m2323i1 = AbstractC1147p.m2323i1(genres);
        List<MediaTag> tags = data != null ? data.getTags() : null;
        if (tags != null) {
            list = tags;
        }
        if (this.f7377s) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                if (!((MediaTag) obj2).isAdult()) {
                    arrayList.add(obj2);
                }
            }
            list = arrayList;
        }
        return new DiscoverOptions(m2323i1, AbstractC1147p.m2324j1(list, new C2133K(4)));
    }
}
