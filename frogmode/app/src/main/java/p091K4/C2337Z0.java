package p091K4;

import com.anilili.data.model.GqlMediaListResponse;
import com.anilili.data.model.MediaListCollectionData;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p266e7.AbstractC7050q;
import p293h7.InterfaceC7631D;
import p333m0.AbstractC10108l;
import p423w7.C11837A;
import p423w7.C11869z;

/* renamed from: K4.Z0 */
/* loaded from: classes3.dex */
public final class C2337Z0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f8427q;

    /* renamed from: r */
    public final /* synthetic */ C2379c1 f8428r;

    /* renamed from: s */
    public final /* synthetic */ int f8429s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2337Z0(C2379c1 c2379c1, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f8428r = c2379c1;
        this.f8429s = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2337Z0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2337Z0(this.f8428r, this.f8429s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f8427q;
        C2379c1 c2379c1 = this.f8428r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            String m12378t0 = AbstractC7050q.m12378t0("\n            query ($userId: Int) {\n              MediaListCollection(userId: $userId, type: ANIME, status_in: [CURRENT, REPEATING, PLANNING, PAUSED, COMPLETED, DROPPED]) {\n                user { mediaListOptions { animeList { customLists } } }\n                lists {\n                  name\n                  status\n                  isCustomList\n                  entries {\n                    id updatedAt progress score(format: POINT_10_DECIMAL) status\n                    hiddenFromStatusLists customLists(asArray: true)\n                    media { " + c2379c1.f8585l + " }\n                  }\n                }\n              }\n            }\n        ");
            C11837A c11837a = new C11837A();
            AbstractC10108l.m16138q0(c11837a, "userId", new Integer(this.f8429s));
            C11869z m19033a = c11837a.m19033a();
            this.f8427q = 1;
            obj = c2379c1.m4516k(m12378t0, m19033a, true, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        MediaListCollectionData data = ((GqlMediaListResponse) c2379c1.f8575b.m19038b((String) obj, GqlMediaListResponse.Companion.serializer())).getData();
        if (data != null) {
            return data.getCollection();
        }
        return null;
    }
}
