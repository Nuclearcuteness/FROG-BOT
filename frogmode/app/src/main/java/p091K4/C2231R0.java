package p091K4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11849f;
import p423w7.C11869z;

/* renamed from: K4.R0 */
/* loaded from: classes3.dex */
public final class C2231R0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f8095q;

    /* renamed from: r */
    public final /* synthetic */ C2379c1 f8096r;

    /* renamed from: s */
    public final /* synthetic */ ArrayList f8097s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2231R0(C2379c1 c2379c1, InterfaceC2717d interfaceC2717d, ArrayList arrayList) {
        super(2, interfaceC2717d);
        this.f8096r = c2379c1;
        this.f8097s = arrayList;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2231R0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2231R0(this.f8096r, interfaceC2717d, this.f8097s);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        AbstractC11857n abstractC11857n;
        AbstractC11857n abstractC11857n2;
        AbstractC11857n abstractC11857n3;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f8095q;
        ArrayList arrayList = this.f8097s;
        C2379c1 c2379c1 = this.f8096r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i9 = 0;
            while (i9 < size) {
                Object obj2 = arrayList.get(i9);
                i9++;
                AbstractC11841E m19045b = AbstractC11858o.m19045b((String) obj2);
                AbstractC5444k.m9028h(m19045b, "element");
                arrayList2.add(m19045b);
            }
            C11869z c11869z = new C11869z(linkedHashMap);
            this.f8095q = 1;
            Set set = C2379c1.f8572o;
            obj = c2379c1.m4516k("mutation ($names: [String]) {\n  UpdateUser(animeListOptions: { customLists: $names }) {\n    mediaListOptions { animeList { customLists } }\n  }\n}", c11869z, true, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        AbstractC11857n abstractC11857n4 = (AbstractC11857n) AbstractC11858o.m19053j(c2379c1.f8575b.m19040d((String) obj)).get("data");
        Object obj3 = (abstractC11857n4 == null || (abstractC11857n = (AbstractC11857n) AbstractC11858o.m19053j(abstractC11857n4).get("UpdateUser")) == null || (abstractC11857n2 = (AbstractC11857n) AbstractC11858o.m19053j(abstractC11857n).get("mediaListOptions")) == null || (abstractC11857n3 = (AbstractC11857n) AbstractC11858o.m19053j(abstractC11857n2).get("animeList")) == null) ? null : (AbstractC11857n) AbstractC11858o.m19053j(abstractC11857n3).get("customLists");
        C11849f c11849f = obj3 instanceof C11849f ? (C11849f) obj3 : null;
        if (c11849f == null) {
            return arrayList;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = c11849f.f50146m.iterator();
        while (it.hasNext()) {
            String m19048e = AbstractC11858o.m19048e(AbstractC11858o.m19054k((AbstractC11857n) it.next()));
            if (m19048e != null) {
                arrayList3.add(m19048e);
            }
        }
        return arrayList3;
    }
}
