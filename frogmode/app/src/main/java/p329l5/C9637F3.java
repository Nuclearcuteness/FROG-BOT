package p329l5;

import com.anilili.data.model.EpisodeItem;
import com.google.android.gms.internal.cast.AbstractC6577C;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p041E6.C0900B;
import p091K4.C2172Ma;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p247c4.AbstractC6513v;
import p277g0.C7368u;
import p320k5.C9132P2;
import p320k5.C9181U7;

/* renamed from: l5.F3 */
/* loaded from: classes3.dex */
public final class C9637F3 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f40651m = 1;

    /* renamed from: n */
    public final /* synthetic */ List f40652n;

    /* renamed from: o */
    public final /* synthetic */ int f40653o;

    /* renamed from: p */
    public final /* synthetic */ Object f40654p;

    /* renamed from: q */
    public final /* synthetic */ Object f40655q;

    /* renamed from: r */
    public final /* synthetic */ Object f40656r;

    /* renamed from: s */
    public final /* synthetic */ Object f40657s;

    public C9637F3(List list, int i8, Map map, Map map2, C7368u c7368u, InterfaceC5122Z interfaceC5122Z) {
        this.f40652n = list;
        this.f40653o = i8;
        this.f40654p = map;
        this.f40655q = map2;
        this.f40656r = c7368u;
        this.f40657s = interfaceC5122Z;
    }

    /* JADX WARN: Type inference failed for: r3v10, types: [java.lang.Object, java.util.Map] */
    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f40651m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    EpisodeItem episodeItem = (EpisodeItem) this.f40655q;
                    boolean contains = ((Set) this.f40654p).contains(Double.valueOf(episodeItem.getNumber()));
                    String str = episodeItem.getDisplayNumber().toString();
                    c5155q.m8506Y(-1224400529);
                    C9181U7 c9181u7 = (C9181U7) this.f40656r;
                    boolean m8520g = c5155q.m8520g(c9181u7) | c5155q.m8516e(this.f40653o);
                    C9132P2 c9132p2 = (C9132P2) this.f40657s;
                    boolean m8520g2 = m8520g | c5155q.m8520g(c9132p2) | c5155q.m8520g(episodeItem) | c5155q.m8522h(contains) | c5155q.m8524i(this.f40652n);
                    Object m8497O = c5155q.m8497O();
                    if (m8520g2 || m8497O == C5145l.f20694a) {
                        C9628E3 c9628e3 = new C9628E3(c9181u7, this.f40653o, c9132p2, episodeItem, contains, this.f40652n);
                        c5155q.m8525i0(c9628e3);
                        m8497O = c9628e3;
                    }
                    c5155q.m8536q(false);
                    AbstractC6513v.m11414i(0, (InterfaceC5040a) m8497O, c5155q, str, contains);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    List list = this.f40652n;
                    int i8 = this.f40653o;
                    String str2 = (String) list.get(i8);
                    String str3 = (String) ((Map) this.f40654p).get(Integer.valueOf(i8));
                    c5155q2.m8506Y(-1633490746);
                    Object obj3 = (C7368u) this.f40656r;
                    boolean m8520g3 = c5155q2.m8520g(obj3) | c5155q2.m8516e(i8);
                    Object m8497O2 = c5155q2.m8497O();
                    Object obj4 = C5145l.f20694a;
                    if (m8520g3 || m8497O2 == obj4) {
                        m8497O2 = new C2172Ma(obj3, i8, 5);
                        c5155q2.m8525i0(m8497O2);
                    }
                    InterfaceC5042c interfaceC5042c = (InterfaceC5042c) m8497O2;
                    c5155q2.m8536q(false);
                    c5155q2.m8506Y(-1633490746);
                    InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) this.f40657s;
                    boolean m8520g4 = c5155q2.m8520g(interfaceC5122Z) | c5155q2.m8516e(i8);
                    Object m8497O3 = c5155q2.m8497O();
                    if (m8520g4 || m8497O3 == obj4) {
                        m8497O3 = new C9980r1(i8, interfaceC5122Z, 1);
                        c5155q2.m8525i0(m8497O3);
                    }
                    InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O3;
                    c5155q2.m8536q(false);
                    AbstractC6577C.m11722j(str2, this.f40653o, this.f40655q, true, str3, interfaceC5042c, interfaceC5040a, null, null, c5155q2, 3072, 384);
                }
                break;
        }
        return C0900B.f3255a;
    }

    public C9637F3(Set set, EpisodeItem episodeItem, C9181U7 c9181u7, int i8, C9132P2 c9132p2, List list) {
        this.f40654p = set;
        this.f40655q = episodeItem;
        this.f40656r = c9181u7;
        this.f40653o = i8;
        this.f40657s = c9132p2;
        this.f40652n = list;
    }
}
