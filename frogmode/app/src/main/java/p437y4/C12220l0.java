package p437y4;

import com.anilili.data.model.EpisodesResult;
import java.util.Set;
import p041E6.C0900B;
import p041E6.C0913l;
import p091K4.C2074Fa;
import p091K4.C2176N0;
import p091K4.C2379c1;
import p091K4.C2672x0;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p266e7.AbstractC7050q;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p333m0.AbstractC10108l;
import p342n0.C10257p;
import p357o7.ExecutorC10362d;
import p423w7.C11837A;

/* renamed from: y4.l0 */
/* loaded from: classes3.dex */
public final class C12220l0 extends AbstractC3103i implements InterfaceC5042c {

    /* renamed from: q */
    public final /* synthetic */ int f51581q;

    /* renamed from: r */
    public int f51582r;

    /* renamed from: s */
    public final /* synthetic */ Object f51583s;

    /* renamed from: t */
    public int f51584t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12220l0(C10257p c10257p, InterfaceC2717d interfaceC2717d) {
        super(1, interfaceC2717d);
        this.f51581q = 9;
        this.f51583s = c10257p;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        InterfaceC2717d interfaceC2717d = (InterfaceC2717d) obj;
        switch (this.f51581q) {
            case 0:
                return new C12220l0((C12221l1) this.f51583s, this.f51584t, interfaceC2717d, 0).mo5p(C0900B.f3255a);
            case 1:
                return new C12220l0((C12221l1) this.f51583s, this.f51584t, interfaceC2717d, 1).mo5p(C0900B.f3255a);
            case 2:
                return new C12220l0((C12221l1) this.f51583s, this.f51584t, interfaceC2717d, 2).mo5p(C0900B.f3255a);
            case 3:
                return new C12220l0((C12221l1) this.f51583s, this.f51584t, interfaceC2717d, 3).mo5p(C0900B.f3255a);
            case 4:
                return new C12220l0((C12221l1) this.f51583s, this.f51584t, interfaceC2717d, 4).mo5p(C0900B.f3255a);
            case 5:
                return new C12220l0((C12221l1) this.f51583s, this.f51584t, interfaceC2717d, 5).mo5p(C0900B.f3255a);
            case 6:
                return new C12220l0((C12221l1) this.f51583s, this.f51584t, interfaceC2717d, 6).mo5p(C0900B.f3255a);
            case 7:
                return new C12220l0((C12221l1) this.f51583s, this.f51584t, interfaceC2717d, 7).mo5p(C0900B.f3255a);
            case 8:
                return new C12220l0((C12221l1) this.f51583s, this.f51584t, interfaceC2717d, 8).mo5p(C0900B.f3255a);
            default:
                return new C12220l0((C10257p) this.f51583s, interfaceC2717d).mo5p(C0900B.f3255a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0046 -> B:7:0x0018). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        int i8;
        Object m7903z;
        Object obj2 = this.f51583s;
        switch (this.f51581q) {
            case 0:
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                int i9 = this.f51582r;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                C2379c1 c2379c1 = ((C12221l1) obj2).f51588a;
                this.f51582r = 1;
                Object m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2672x0(c2379c1, this.f51584t, null), this);
                return m13216H == enumC2975a ? enumC2975a : m13216H;
            case 1:
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                int i10 = this.f51582r;
                if (i10 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    C2074Fa c2074Fa = ((C12221l1) obj2).f51589b;
                    this.f51582r = 1;
                    obj = c2074Fa.m4234b(this.f51584t, this);
                    if (obj == enumC2975a2) {
                        return enumC2975a2;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                if (((EpisodesResult) obj).isEmpty()) {
                    throw new IllegalStateException("Miruro returned no episode providers");
                }
                return obj;
            case 2:
                EnumC2975a enumC2975a3 = EnumC2975a.f10724m;
                int i11 = this.f51582r;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                C2379c1 c2379c12 = ((C12221l1) obj2).f51588a;
                boolean m19401s = C12221l1.m19401s();
                this.f51582r = 1;
                Object m4511g = C2379c1.m4511g(c2379c12, "POPULARITY_DESC", null, null, this.f51584t, m19401s, this, 10);
                return m4511g == enumC2975a3 ? enumC2975a3 : m4511g;
            case 3:
                EnumC2975a enumC2975a4 = EnumC2975a.f10724m;
                int i12 = this.f51582r;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                C2379c1 c2379c13 = ((C12221l1) obj2).f51588a;
                boolean m19401s2 = C12221l1.m19401s();
                this.f51582r = 1;
                Set set = C2379c1.f8572o;
                String m12378t0 = AbstractC7050q.m12378t0("\n            query ($page: Int, $perPage: Int, $minPopularity: Int, $isAdult: Boolean) {\n              Page(page: $page, perPage: $perPage) {\n                pageInfo { hasNextPage currentPage }\n                media(\n                  type: ANIME,\n                  sort: [POPULARITY_DESC],\n                  popularity_greater: $minPopularity,\n                  format_in: [TV, MOVIE, ONA, OVA],\n                  status_not: NOT_YET_RELEASED,\n                  isAdult: $isAdult\n                ) { " + c2379c13.f8586m + " }\n              }\n            }\n        ");
                C11837A c11837a = new C11837A();
                int i13 = this.f51584t;
                AbstractC10108l.m16138q0(c11837a, "page", new Integer(i13));
                AbstractC10108l.m16138q0(c11837a, "perPage", new Integer(50));
                AbstractC10108l.m16138q0(c11837a, "minPopularity", new Integer(10000));
                if (m19401s2) {
                    AbstractC10108l.m16137p0(c11837a, "isAdult", Boolean.FALSE);
                }
                Object m13216H2 = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2176N0(c2379c13, m12378t0, c11837a.m19033a(), i13, null), this);
                return m13216H2 == enumC2975a4 ? enumC2975a4 : m13216H2;
            case 4:
                EnumC2975a enumC2975a5 = EnumC2975a.f10724m;
                int i14 = this.f51582r;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                C2379c1 c2379c14 = ((C12221l1) obj2).f51588a;
                boolean m19401s3 = C12221l1.m19401s();
                this.f51582r = 1;
                Object m4511g2 = C2379c1.m4511g(c2379c14, "START_DATE_DESC", "RELEASING", null, this.f51584t, m19401s3, this, 12);
                return m4511g2 == enumC2975a5 ? enumC2975a5 : m4511g2;
            case 5:
                EnumC2975a enumC2975a6 = EnumC2975a.f10724m;
                int i15 = this.f51582r;
                if (i15 != 0) {
                    if (i15 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                C12128E0 c12128e0 = new C12128E0((C12221l1) obj2, this.f51584t, null);
                this.f51582r = 1;
                Object m13216H3 = AbstractC7635F.m13216H(executorC10362d, c12128e0, this);
                return m13216H3 == enumC2975a6 ? enumC2975a6 : m13216H3;
            case 6:
                EnumC2975a enumC2975a7 = EnumC2975a.f10724m;
                int i16 = this.f51582r;
                if (i16 != 0) {
                    if (i16 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                C2379c1 c2379c15 = ((C12221l1) obj2).f51588a;
                boolean m19401s4 = C12221l1.m19401s();
                this.f51582r = 1;
                Object m4511g3 = C2379c1.m4511g(c2379c15, "SCORE_DESC", null, null, this.f51584t, m19401s4, this, 14);
                return m4511g3 == enumC2975a7 ? enumC2975a7 : m4511g3;
            case 7:
                EnumC2975a enumC2975a8 = EnumC2975a.f10724m;
                int i17 = this.f51582r;
                if (i17 != 0) {
                    if (i17 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                C2379c1 c2379c16 = ((C12221l1) obj2).f51588a;
                boolean m19401s5 = C12221l1.m19401s();
                this.f51582r = 1;
                Object m4511g4 = C2379c1.m4511g(c2379c16, "TRENDING_DESC", null, null, this.f51584t, m19401s5, this, 14);
                return m4511g4 == enumC2975a8 ? enumC2975a8 : m4511g4;
            case 8:
                EnumC2975a enumC2975a9 = EnumC2975a.f10724m;
                int i18 = this.f51582r;
                if (i18 != 0) {
                    if (i18 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                C2379c1 c2379c17 = ((C12221l1) obj2).f51588a;
                boolean m19401s6 = C12221l1.m19401s();
                this.f51582r = 1;
                Object m4511g5 = C2379c1.m4511g(c2379c17, "POPULARITY_DESC", "NOT_YET_RELEASED", null, this.f51584t, m19401s6, this, 12);
                return m4511g5 == enumC2975a9 ? enumC2975a9 : m4511g5;
            default:
                EnumC2975a enumC2975a10 = EnumC2975a.f10724m;
                int i19 = this.f51584t;
                if (i19 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    i8 = 0;
                    Object obj3 = C0900B.f3255a;
                    if (i8 < 5) {
                    }
                    return obj3;
                }
                if (i19 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i20 = this.f51582r;
                AbstractC4759u.m7881Y(obj);
                i8 = i20;
                Object obj32 = C0900B.f3255a;
                if (i8 < 5) {
                    try {
                    } catch (Throwable th) {
                        m7903z = AbstractC4759u.m7903z(th);
                    }
                    ((C10257p) obj2).m16366b();
                    m7903z = obj32;
                    if (m7903z instanceof C0913l) {
                        i20 = i8 + 1;
                        this.f51582r = i20;
                        this.f51584t = 1;
                        if (AbstractC7635F.m13231l(48L, this) == enumC2975a10) {
                            return enumC2975a10;
                        }
                        i8 = i20;
                        Object obj322 = C0900B.f3255a;
                        if (i8 < 5) {
                        }
                    }
                }
                return obj322;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C12220l0(C12221l1 c12221l1, int i8, InterfaceC2717d interfaceC2717d, int i9) {
        super(1, interfaceC2717d);
        this.f51581q = i9;
        this.f51583s = c12221l1;
        this.f51584t = i8;
    }
}
