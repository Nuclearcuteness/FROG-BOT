package p091K4;

import java.util.ArrayList;
import java.util.Set;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.C1119A;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p266e7.AbstractC7056w;
import p293h7.InterfaceC7631D;
import p304j$.time.Instant;
import p304j$.time.ZoneOffset;
import p333m0.AbstractC10108l;
import p423w7.AbstractC11857n;
import p423w7.AbstractC11858o;
import p423w7.C11837A;
import p423w7.C11849f;
import p423w7.C11869z;

/* renamed from: K4.t0 */
/* loaded from: classes3.dex */
public final class C2616t0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f9386q;

    /* renamed from: r */
    public final /* synthetic */ C2379c1 f9387r;

    /* renamed from: s */
    public final /* synthetic */ int f9388s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2616t0(C2379c1 c2379c1, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f9387r = c2379c1;
        this.f9388s = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2616t0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2616t0(this.f9387r, this.f9388s, interfaceC2717d);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0106 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0095 A[SYNTHETIC] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        AbstractC11857n abstractC11857n;
        String m19048e;
        Long m12395M0;
        Integer m19051h;
        C0911j c0911j;
        AbstractC11857n abstractC11857n2;
        AbstractC11857n abstractC11857n3;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f9386q;
        C2379c1 c2379c1 = this.f9387r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C11837A c11837a = new C11837A();
            AbstractC10108l.m16138q0(c11837a, "id", new Integer(this.f9388s));
            C11869z m19033a = c11837a.m19033a();
            this.f9386q = 1;
            Set set = C2379c1.f8572o;
            obj = c2379c1.m4516k("query ($id: Int) { User(id: $id) { stats { activityHistory { date amount } } } }", m19033a, true, this);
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
        AbstractC11857n abstractC11857n5 = (abstractC11857n4 == null || (abstractC11857n2 = (AbstractC11857n) AbstractC11858o.m19053j(abstractC11857n4).get("User")) == null || (abstractC11857n3 = (AbstractC11857n) AbstractC11858o.m19053j(abstractC11857n2).get("stats")) == null) ? null : (AbstractC11857n) AbstractC11858o.m19053j(abstractC11857n3).get("activityHistory");
        C11849f c11849f = abstractC11857n5 instanceof C11849f ? (C11849f) abstractC11857n5 : null;
        if (c11849f == null) {
            return C1119A.f3913m;
        }
        ArrayList arrayList = new ArrayList();
        for (AbstractC11857n abstractC11857n6 : c11849f.f50146m) {
            C11869z c11869z = abstractC11857n6 instanceof C11869z ? (C11869z) abstractC11857n6 : null;
            if (c11869z != null && (abstractC11857n = (AbstractC11857n) c11869z.get("date")) != null && (m19048e = AbstractC11858o.m19048e(AbstractC11858o.m19054k(abstractC11857n))) != null && (m12395M0 = AbstractC7056w.m12395M0(m19048e)) != null) {
                long longValue = m12395M0.longValue();
                AbstractC11857n abstractC11857n7 = (AbstractC11857n) c11869z.get("amount");
                if (abstractC11857n7 != null && (m19051h = AbstractC11858o.m19051h(AbstractC11858o.m19054k(abstractC11857n7))) != null) {
                    c0911j = new C0911j(new Long(Instant.ofEpochSecond(longValue).atZone(ZoneOffset.UTC).mo14199c().toEpochDay()), new Integer(m19051h.intValue()));
                    if (c0911j == null) {
                        arrayList.add(c0911j);
                    }
                }
            }
            c0911j = null;
            if (c0911j == null) {
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i9 = 0;
        while (i9 < size) {
            Object obj2 = arrayList.get(i9);
            i9++;
            if (((Number) ((C0911j) obj2).f3269n).intValue() > 0) {
                arrayList2.add(obj2);
            }
        }
        return AbstractC1125G.m2232k0(arrayList2);
    }
}
