package p320k5;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import p041E6.C0900B;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p091K4.C2221Q3;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p247c4.C6491A;
import p248c5.C6554s;
import p259d7.AbstractC6904o;
import p266e7.AbstractC7049p;
import p266e7.C7047n;
import p293h7.InterfaceC7631D;

/* renamed from: k5.a4 */
/* loaded from: classes3.dex */
public final class C9232a4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f38909q;

    /* renamed from: r */
    public final /* synthetic */ C9370o4 f38910r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9232a4(C9370o4 c9370o4, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f38910r = c9370o4;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9232a4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9232a4(this.f38910r, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
    
        if (r13 == null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0049, code lost:
    
        r12 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x016e, code lost:
    
        if (r13 == null) goto L65;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m7903z;
        Object obj2;
        String m15567p;
        C6491A m15602f;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f38909q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        C9352m4 c9352m4 = C9352m4.f39410a;
        this.f38909q = 1;
        C9379p4 c9379p4 = C9379p4.f39575a;
        C9370o4 c9370o4 = this.f38910r;
        boolean m15601e = C9379p4.m15601e(c9370o4);
        Object obj3 = C1157z.f3959m;
        String str = c9370o4.f39535a;
        if (!m15601e) {
            if (AbstractC5444k.m9023c(str, "daddy-live")) {
                String m15583x = c9352m4.m15583x(c9370o4);
                if (m15583x != null) {
                    String m15583x2 = c9352m4.m15583x(C9370o4.m15589a(c9370o4, "daddy-live-artwork", "https://raw.githubusercontent.com/popularblog/tivimate/main/playlist.m3u", null, 56));
                    if (m15583x2 == null) {
                        m15583x2 = "";
                    }
                    List m12199B0 = AbstractC6904o.m12199B0(AbstractC6904o.m12204q0(AbstractC6904o.m12211x0(AbstractC7049p.m12358g1(m15583x2), new C9124O3(0)), new C9124O3(1)));
                    int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(m12199B0, 10));
                    if (m2224c0 < 16) {
                        m2224c0 = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
                    for (Object obj4 : m12199B0) {
                        linkedHashMap.put(C9352m4.m15575z(((C9168T3) obj4).f38559a), obj4);
                    }
                    obj3 = AbstractC6904o.m12199B0(AbstractC6904o.m12204q0(AbstractC6904o.m12211x0(C7047n.m12321c(C9352m4.f39422m, m15583x), new C6554s(linkedHashMap, 17, c9370o4)), new C9023D1(29)));
                }
            } else if (AbstractC5444k.m9023c(str, "public-iptv")) {
                obj3 = C9355m7.f39447a.m15586b(c9370o4, this);
            } else {
                C2221Q3 c2221q3 = AbstractC5444k.m9023c(str, "famelack") ? new C2221Q3(2, C9290g2.f39159a, C9290g2.class, "parse", "parse(Ljava/lang/String;Lcom/frogmode/skeleton/LiveTvSourceStore$Definition;)Ljava/util/List;", 0, 7) : new C2221Q3(2, c9352m4, C9352m4.class, "parseM3u", "parseM3u$app_mobileRelease(Ljava/lang/String;Lcom/frogmode/skeleton/LiveTvSourceStore$Definition;)Ljava/util/List;", 0, 8);
                C9361n4 m15599b = C9379p4.m15599b(c9370o4);
                if (m15599b != null && m15599b.f39479b) {
                    List list = (List) c2221q3.mo3i(m15599b.f39478a, c9370o4);
                    if (!list.isEmpty()) {
                        obj3 = list;
                    }
                }
                try {
                    m15567p = C9352m4.m15567p(c9352m4, c9370o4.f39537c);
                    m7903z = (List) c2221q3.mo3i(m15567p, c9370o4);
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                if (((Collection) m7903z).isEmpty()) {
                    throw new IllegalStateException("The playlist returned no channels");
                }
                C9379p4.m15598a(m15567p, c9370o4);
                if (C0914m.m1988a(m7903z) == null) {
                    obj3 = m7903z;
                } else {
                    obj2 = m15599b != null ? (List) c2221q3.mo3i(m15599b.f39478a, c9370o4) : null;
                }
            }
            return obj3 == enumC2975a ? enumC2975a : obj3;
        }
        String m11275I = (!C9379p4.m15601e(c9370o4) || (m15602f = C9379p4.m15602f(str)) == null) ? null : m15602f.m11275I();
        obj2 = m11275I != null ? C9352m4.m15549B(m11275I, c9370o4) : null;
    }
}
