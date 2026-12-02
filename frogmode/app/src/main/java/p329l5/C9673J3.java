package p329l5;

import androidx.compose.foundation.layout.AbstractC6075a;
import com.anilili.data.model.EpisodeItem;
import java.util.List;
import java.util.Set;
import p017C.C0404d;
import p041E6.C0900B;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p059G6.C1326d;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5046g;
import p188W.AbstractC5147m;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5445l;
import p247c4.AbstractC6513v;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p320k5.C9132P2;
import p320k5.C9181U7;
import p320k5.C9295g7;

/* renamed from: l5.J3 */
/* loaded from: classes3.dex */
public final class C9673J3 extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ List f40838n;

    /* renamed from: o */
    public final /* synthetic */ C9295g7 f40839o;

    /* renamed from: p */
    public final /* synthetic */ C9181U7 f40840p;

    /* renamed from: q */
    public final /* synthetic */ int f40841q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f40842r;

    /* renamed from: s */
    public final /* synthetic */ Set f40843s;

    /* renamed from: t */
    public final /* synthetic */ Set f40844t;

    /* renamed from: u */
    public final /* synthetic */ C9132P2 f40845u;

    /* renamed from: v */
    public final /* synthetic */ List f40846v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9673J3(List list, C9295g7 c9295g7, C9181U7 c9181u7, int i8, InterfaceC5122Z interfaceC5122Z, Set set, Set set2, C9132P2 c9132p2, List list2) {
        super(4);
        this.f40838n = list;
        this.f40839o = c9295g7;
        this.f40840p = c9181u7;
        this.f40841q = i8;
        this.f40842r = interfaceC5122Z;
        this.f40843s = set;
        this.f40844t = set2;
        this.f40845u = c9132p2;
        this.f40846v = list2;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        int i8;
        Object obj5 = (C0404d) obj;
        int intValue = ((Number) obj2).intValue();
        C5155q c5155q = (C5155q) obj3;
        int intValue2 = ((Number) obj4).intValue();
        if ((intValue2 & 6) == 0) {
            i8 = (c5155q.m8520g(obj5) ? 4 : 2) | intValue2;
        } else {
            i8 = intValue2;
        }
        if ((intValue2 & 48) == 0) {
            i8 |= c5155q.m8516e(intValue) ? 32 : 16;
        }
        if ((i8 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            EpisodeItem episodeItem = (EpisodeItem) this.f40838n.get(intValue);
            c5155q.m8506Y(563141872);
            C9703M6 c9703m6 = (C9703M6) this.f40842r.getValue();
            C1326d m7859A = AbstractC4759u.m7859A();
            if (c9703m6 == null) {
                m7859A.add("CHECKING AUDIO");
            } else {
                if (c9703m6.f40999a.contains(Double.valueOf(episodeItem.getNumber()))) {
                    m7859A.add("SUB");
                }
                if (this.f40843s.contains(Double.valueOf(episodeItem.getNumber()))) {
                    m7859A.add("DUB");
                }
                if (m7859A.isEmpty()) {
                    m7859A.add((c9703m6.f41002d || !c9703m6.f41001c) ? "SOURCE UNCONFIRMED" : "NO ACTIVE SOURCE");
                }
            }
            String m2306R0 = AbstractC1147p.m2306R0(AbstractC1145n.m2276j0(new String[]{AbstractC1147p.m2306R0(AbstractC4759u.m7898t(m7859A), " + ", null, null, 0, null, null, 62), episodeItem.getFiller() ? "FILLER" : null, episodeItem.getDistinctTitle()}), "  ·  ", null, null, 0, null, null, 62);
            String m8427F = AbstractC5147m.m8427F("Episode ", episodeItem.getDisplayNumber());
            C9295g7 c9295g7 = this.f40839o;
            boolean z8 = c9295g7 != null && ((int) episodeItem.getNumber()) == c9295g7.f39192a;
            InterfaceC7738q m10199j = AbstractC6075a.m10199j(C7735n.f31624m, 20, 0.0f, 2);
            C9181U7 c9181u7 = this.f40840p;
            C6928a m12224b = AbstractC6929b.m12224b(-1153790261, new C9637F3(this.f40844t, episodeItem, c9181u7, this.f40841q, this.f40845u, this.f40846v), c5155q);
            c5155q.m8506Y(-1746271574);
            boolean m8520g = c5155q.m8520g(c9181u7);
            int i9 = this.f40841q;
            boolean m8516e = m8520g | c5155q.m8516e(i9) | c5155q.m8520g(episodeItem);
            Object m8497O = c5155q.m8497O();
            if (m8516e || m8497O == C5145l.f20694a) {
                m8497O = new C9646G3(c9181u7, i9, episodeItem);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC6513v.m11418m(m8427F, m2306R0, z8, m10199j, m12224b, (InterfaceC5040a) m8497O, c5155q, 27648, 0);
            c5155q.m8536q(false);
        }
        return C0900B.f3255a;
    }
}
