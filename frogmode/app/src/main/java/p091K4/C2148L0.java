package p091K4;

import java.util.ArrayList;
import java.util.Set;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p266e7.AbstractC7049p;
import p293h7.InterfaceC7631D;
import p333m0.AbstractC10108l;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11837A;
import p423w7.C11849f;
import p423w7.C11869z;

/* renamed from: K4.L0 */
/* loaded from: classes3.dex */
public final class C2148L0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f7786q;

    /* renamed from: r */
    public final /* synthetic */ C2379c1 f7787r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2148L0(C2379c1 c2379c1, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f7787r = c2379c1;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2148L0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2148L0(this.f7787r, interfaceC2717d);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x010b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0088 A[SYNTHETIC] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C0911j c0911j;
        AbstractC11857n abstractC11857n;
        AbstractC11857n abstractC11857n2;
        AbstractC11857n abstractC11857n3;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f7786q;
        C2379c1 c2379c1 = this.f7787r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C11837A c11837a = new C11837A();
            AbstractC10108l.m16138q0(c11837a, "perPage", new Integer(36));
            C11869z m19033a = c11837a.m19033a();
            this.f7786q = 1;
            Set set = C2379c1.f8572o;
            obj = c2379c1.m4516k("query ($perPage: Int) {\n  Page(perPage: $perPage) {\n    characters(sort: FAVOURITES_DESC) { name { full } image { large } }\n  }\n}", m19033a, false, this);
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
        AbstractC11857n abstractC11857n5 = (abstractC11857n4 == null || (abstractC11857n3 = (AbstractC11857n) AbstractC11858o.m19053j(abstractC11857n4).get("Page")) == null) ? null : (AbstractC11857n) AbstractC11858o.m19053j(abstractC11857n3).get("characters");
        C11849f c11849f = abstractC11857n5 instanceof C11849f ? (C11849f) abstractC11857n5 : null;
        if (c11849f == null) {
            return C1157z.f3959m;
        }
        ArrayList arrayList = new ArrayList();
        for (AbstractC11857n abstractC11857n6 : c11849f.f50146m) {
            C11869z c11869z = abstractC11857n6 instanceof C11869z ? (C11869z) abstractC11857n6 : null;
            if (c11869z != null) {
                Object obj2 = c11869z.get("name");
                C11869z c11869z2 = obj2 instanceof C11869z ? (C11869z) obj2 : null;
                String m19048e = (c11869z2 == null || (abstractC11857n2 = (AbstractC11857n) c11869z2.get("full")) == null) ? null : AbstractC11858o.m19048e(AbstractC11858o.m19054k(abstractC11857n2));
                Object obj3 = c11869z.get("image");
                C11869z c11869z3 = obj3 instanceof C11869z ? (C11869z) obj3 : null;
                String m19048e2 = (c11869z3 == null || (abstractC11857n = (AbstractC11857n) c11869z3.get("large")) == null) ? null : AbstractC11858o.m19048e(AbstractC11858o.m19054k(abstractC11857n));
                if (m19048e != null && !AbstractC7049p.m12354c1(m19048e) && m19048e2 != null && !AbstractC7049p.m12354c1(m19048e2) && !AbstractC7049p.m12340O0(m19048e2, "/default.", false)) {
                    c0911j = new C0911j(m19048e, m19048e2);
                    if (c0911j == null) {
                        arrayList.add(c0911j);
                    }
                }
            }
            c0911j = null;
            if (c0911j == null) {
            }
        }
        return arrayList;
    }
}
