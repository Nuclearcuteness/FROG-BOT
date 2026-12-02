package p091K4;

import com.anilili.data.model.GqlPageResponse;
import com.anilili.data.model.Media;
import com.anilili.data.model.MediaPage;
import com.anilili.data.model.Page;
import com.anilili.data.model.PageData;
import com.anilili.data.model.PageInfo;
import java.util.List;
import java.util.Set;
import p041E6.C0900B;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p423w7.C11869z;

/* renamed from: K4.N0 */
/* loaded from: classes3.dex */
public final class C2176N0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f7914q;

    /* renamed from: r */
    public final /* synthetic */ C2379c1 f7915r;

    /* renamed from: s */
    public final /* synthetic */ String f7916s;

    /* renamed from: t */
    public final /* synthetic */ C11869z f7917t;

    /* renamed from: u */
    public final /* synthetic */ int f7918u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2176N0(C2379c1 c2379c1, String str, C11869z c11869z, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f7915r = c2379c1;
        this.f7916s = str;
        this.f7917t = c11869z;
        this.f7918u = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2176N0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2176N0(this.f7915r, this.f7916s, this.f7917t, this.f7918u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        List<Media> list;
        PageInfo pageInfo;
        PageInfo pageInfo2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f7914q;
        int i9 = 0;
        C2379c1 c2379c1 = this.f7915r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            this.f7914q = 1;
            C11869z c11869z = this.f7917t;
            Set set = C2379c1.f8572o;
            obj = c2379c1.m4516k(this.f7916s, c11869z, false, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        PageData data = ((GqlPageResponse) c2379c1.f8575b.m19038b((String) obj, GqlPageResponse.Companion.serializer())).getData();
        Page page = data != null ? data.getPage() : null;
        if (page == null || (list = page.getMedia()) == null) {
            list = C1157z.f3959m;
        }
        boolean hasNextPage = (page == null || (pageInfo2 = page.getPageInfo()) == null) ? false : pageInfo2.getHasNextPage();
        if (page != null && (pageInfo = page.getPageInfo()) != null) {
            i9 = pageInfo.getTotal();
        }
        return new MediaPage(list, hasNextPage, this.f7918u, i9);
    }
}
