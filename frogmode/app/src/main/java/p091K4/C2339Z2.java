package p091K4;

import android.content.Context;
import com.anilili.data.model.DiscoverFilters;
import com.anilili.data.model.Media;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p041E6.C0900B;
import p050F6.AbstractC1130L;
import p050F6.C1120B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p320k5.C9042F2;
import p320k5.C9132P2;
import p320k5.C9156S0;
import p320k5.C9190V7;
import p320k5.C9321j3;
import p320k5.C9330k2;
import p320k5.C9390q6;
import p320k5.C9422u2;
import p437y4.C12201f;
import p437y4.C12221l1;

/* renamed from: K4.Z2 */
/* loaded from: classes3.dex */
public final class C2339Z2 extends AbstractC3103i implements InterfaceC5042c {

    /* renamed from: q */
    public final /* synthetic */ int f8430q;

    /* renamed from: r */
    public int f8431r;

    /* renamed from: s */
    public final /* synthetic */ Object f8432s;

    /* renamed from: t */
    public final /* synthetic */ int f8433t;

    /* renamed from: u */
    public final /* synthetic */ Object f8434u;

    /* renamed from: v */
    public final /* synthetic */ Object f8435v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2339Z2(int i8, InterfaceC2717d interfaceC2717d, String str, String str2, String str3) {
        super(1, interfaceC2717d);
        this.f8430q = 3;
        this.f8432s = str;
        this.f8434u = str2;
        this.f8435v = str3;
        this.f8433t = i8;
    }

    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Object, java.util.Set] */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f8430q) {
            case 0:
                InterfaceC2717d interfaceC2717d = (InterfaceC2717d) obj;
                return new C2339Z2((C2382c4) this.f8434u, (String) this.f8432s, (Media) this.f8435v, this.f8433t, interfaceC2717d, 0).mo5p(C0900B.f3255a);
            case 1:
                InterfaceC2717d interfaceC2717d2 = (InterfaceC2717d) obj;
                return new C2339Z2((Context) this.f8434u, (String) this.f8432s, (String) this.f8435v, this.f8433t, interfaceC2717d2, 1).mo5p(C0900B.f3255a);
            case 2:
                InterfaceC2717d interfaceC2717d3 = (InterfaceC2717d) obj;
                return new C2339Z2((Context) this.f8434u, (C9330k2) this.f8435v, this.f8433t, (String) this.f8432s, interfaceC2717d3).mo5p(C0900B.f3255a);
            case 3:
                return new C2339Z2(this.f8433t, (InterfaceC2717d) obj, (String) this.f8432s, (String) this.f8434u, (String) this.f8435v).mo5p(C0900B.f3255a);
            default:
                InterfaceC2717d interfaceC2717d4 = (InterfaceC2717d) obj;
                return new C2339Z2((C12221l1) this.f8434u, (DiscoverFilters) this.f8432s, this.f8433t, (Set) this.f8435v, interfaceC2717d4).mo5p(C0900B.f3255a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010b  */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object, java.util.Set] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        String str;
        Object m15616k;
        String str2;
        Object m15613a;
        Object obj2;
        String str3;
        Set set;
        int i8 = this.f8433t;
        Object obj3 = this.f8435v;
        Object obj4 = this.f8432s;
        Object obj5 = this.f8434u;
        switch (this.f8430q) {
            case 0:
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                int i9 = this.f8431r;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                this.f8431r = 1;
                Object m4540c = C2382c4.m4540c(i8, (C2382c4) obj5, this, (Media) obj3, (String) obj4);
                return m4540c == enumC2975a ? enumC2975a : m4540c;
            case 1:
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                int i10 = this.f8431r;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                C9042F2 c9042f2 = C9042F2.f37831a;
                this.f8431r = 1;
                Object m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C9422u2((Context) obj5, (String) obj4, (String) obj3, this.f8433t, null), this);
                return m13216H == enumC2975a2 ? enumC2975a2 : m13216H;
            case 2:
                EnumC2975a enumC2975a3 = EnumC2975a.f10724m;
                int i11 = this.f8431r;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                C9156S0 c9156s0 = C9156S0.f38488a;
                C9330k2 c9330k2 = (C9330k2) obj3;
                String str4 = c9330k2.f39305a;
                this.f8431r = 1;
                Object m15295c = c9156s0.m15295c((Context) obj5, str4, c9330k2.f39306b, this.f8433t, (String) obj4, this);
                return m15295c == enumC2975a3 ? enumC2975a3 : m15295c;
            case 3:
                EnumC2975a enumC2975a4 = EnumC2975a.f10724m;
                int i12 = this.f8431r;
                String str5 = (String) obj3;
                String str6 = (String) obj5;
                if (i12 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    str = (String) obj4;
                    if (str == null) {
                        C9390q6 c9390q6 = C9390q6.f39626a;
                        String m8428G = AbstractC5147m.m8428G(str6, " ", str5);
                        this.f8431r = 1;
                        m15616k = c9390q6.m15616k(1, this, m8428G, "Tracks");
                        if (m15616k == enumC2975a4) {
                            return enumC2975a4;
                        }
                    }
                    str2 = str;
                    if (str2 == null) {
                        return null;
                    }
                    C9390q6 c9390q62 = C9390q6.f39626a;
                    this.f8431r = 2;
                    m15613a = c9390q62.m15613a(this.f8433t, this, str2, (String) obj3, (String) obj5);
                    if (m15613a == enumC2975a4) {
                        return enumC2975a4;
                    }
                    return (C9321j3) m15613a;
                }
                if (i12 != 1) {
                    if (i12 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    m15613a = obj;
                    return (C9321j3) m15613a;
                }
                AbstractC4759u.m7881Y(obj);
                m15616k = obj;
                Iterator it = ((C9190V7) m15616k).f38707a.iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj2 = it.next();
                        C9132P2 c9132p2 = (C9132P2) obj2;
                        C9042F2 c9042f22 = C9042F2.f37831a;
                        if (!C9042F2.m15153p(c9132p2.f38352c, c9132p2.f38367r, str5, str6) || (i8 > 0 && Math.abs(c9132p2.f38371v - i8) > Math.max(4, i8 / 50))) {
                        }
                    } else {
                        obj2 = null;
                    }
                }
                C9132P2 c9132p22 = (C9132P2) obj2;
                if (c9132p22 == null || (str3 = c9132p22.f38365p) == null) {
                    str2 = null;
                    if (str2 == null) {
                    }
                } else {
                    str = AbstractC7049p.m12375x1(':', str3, str3);
                    str2 = str;
                    if (str2 == null) {
                    }
                }
                break;
            default:
                EnumC2975a enumC2975a5 = EnumC2975a.f10724m;
                int i13 = this.f8431r;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                    return obj;
                }
                AbstractC4759u.m7881Y(obj);
                C2379c1 c2379c1 = ((C12221l1) obj5).f51588a;
                boolean m19401s = C12221l1.m19401s();
                if (((DiscoverFilters) obj4).getDubbedOnly()) {
                    C12201f c12201f = C12201f.f51503a;
                    set = AbstractC1130L.m2242U(C12201f.m19382b(), ((Map) C12201f.f51505c.getValue()).keySet());
                } else {
                    set = C1120B.f3914m;
                }
                this.f8431r = 1;
                Object m4512i = C2379c1.m4512i(c2379c1, (DiscoverFilters) obj4, this.f8433t, m19401s, set, this.f8435v, this, 4);
                return m4512i == enumC2975a5 ? enumC2975a5 : m4512i;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2339Z2(Context context, C9330k2 c9330k2, int i8, String str, InterfaceC2717d interfaceC2717d) {
        super(1, interfaceC2717d);
        this.f8430q = 2;
        this.f8434u = context;
        this.f8435v = c9330k2;
        this.f8433t = i8;
        this.f8432s = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2339Z2(Object obj, String str, Object obj2, int i8, InterfaceC2717d interfaceC2717d, int i9) {
        super(1, interfaceC2717d);
        this.f8430q = i9;
        this.f8434u = obj;
        this.f8432s = str;
        this.f8435v = obj2;
        this.f8433t = i8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2339Z2(C12221l1 c12221l1, DiscoverFilters discoverFilters, int i8, Set set, InterfaceC2717d interfaceC2717d) {
        super(1, interfaceC2717d);
        this.f8430q = 4;
        this.f8434u = c12221l1;
        this.f8432s = discoverFilters;
        this.f8433t = i8;
        this.f8435v = set;
    }
}
