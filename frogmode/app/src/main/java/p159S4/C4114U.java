package p159S4;

import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.EpisodeMetadataKt;
import com.anilili.data.model.Media;
import java.util.List;
import p017C.C0404d;
import p039E4.C0799B;
import p041E6.C0900B;
import p125O4.C3419n0;
import p129P.AbstractC3488b;
import p150R4.AbstractC3780G1;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5046g;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5445l;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;

/* renamed from: S4.U */
/* loaded from: classes3.dex */
public final class C4114U extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ List f15170n;

    /* renamed from: o */
    public final /* synthetic */ C4115U0 f15171o;

    /* renamed from: p */
    public final /* synthetic */ C0799B f15172p;

    /* renamed from: q */
    public final /* synthetic */ List f15173q;

    /* renamed from: r */
    public final /* synthetic */ String f15174r;

    /* renamed from: s */
    public final /* synthetic */ Media f15175s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC7738q f15176t;

    /* renamed from: u */
    public final /* synthetic */ Media f15177u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5042c f15178v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5042c f15179w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f15180x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4114U(List list, C4115U0 c4115u0, C0799B c0799b, List list2, String str, Media media, InterfaceC7738q interfaceC7738q, Media media2, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5122Z interfaceC5122Z) {
        super(4);
        this.f15170n = list;
        this.f15171o = c4115u0;
        this.f15172p = c0799b;
        this.f15173q = list2;
        this.f15174r = str;
        this.f15175s = media;
        this.f15176t = interfaceC7738q;
        this.f15177u = media2;
        this.f15178v = interfaceC5042c;
        this.f15179w = interfaceC5042c2;
        this.f15180x = interfaceC5122Z;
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
            EpisodeItem episodeItem = (EpisodeItem) this.f15170n.get(intValue);
            c5155q.m8506Y(1824658259);
            C4115U0 c4115u0 = this.f15171o;
            C4095N0 c4095n0 = (C4095N0) ((InterfaceC5042c) c4115u0.f15184p).mo350c(episodeItem);
            double number = episodeItem.getNumber();
            C0799B c0799b = this.f15172p;
            boolean m6413z = AbstractC3488b.m6413z(c0799b, number);
            String str = this.f15174r;
            if (str == null) {
                Media media = this.f15175s;
                String bannerImage = media.getBannerImage();
                str = bannerImage == null ? media.getCoverImage().getBest() : bannerImage;
            }
            String m7016c0 = AbstractC3780G1.m7016c0(str, this.f15173q);
            boolean booleanValue = ((Boolean) this.f15180x.getValue()).booleanValue();
            float m6360A = AbstractC3488b.m6360A(c0799b, episodeItem.getNumber());
            C3419n0 c3419n0 = c4095n0.f15016c;
            boolean booleanValue2 = ((Boolean) ((InterfaceC5042c) c4115u0.f15185q).mo350c(episodeItem)).booleanValue();
            InterfaceC7738q interfaceC7738q = intValue == 0 ? this.f15176t : C7735n.f31624m;
            boolean episodeIsUnaired$default = EpisodeMetadataKt.episodeIsUnaired$default(episodeItem, this.f15177u, 0L, null, 12, null);
            c5155q.m8506Y(-1633490746);
            InterfaceC5042c interfaceC5042c = this.f15178v;
            boolean m8520g = c5155q.m8520g(interfaceC5042c) | c5155q.m8520g(episodeItem);
            Object m8497O = c5155q.m8497O();
            Object obj6 = C5145l.f20694a;
            if (m8520g || m8497O == obj6) {
                m8497O = new C4085K(interfaceC5042c, episodeItem, 2);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1633490746);
            InterfaceC5042c interfaceC5042c2 = this.f15179w;
            boolean m8520g2 = c5155q.m8520g(interfaceC5042c2) | c5155q.m8520g(episodeItem);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g2 || m8497O2 == obj6) {
                m8497O2 = new C4085K(interfaceC5042c2, episodeItem, 3);
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m8497O2;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1633490746);
            boolean m8520g3 = c5155q.m8520g(interfaceC5042c2) | c5155q.m8520g(episodeItem);
            Object m8497O3 = c5155q.m8497O();
            if (m8520g3 || m8497O3 == obj6) {
                m8497O3 = new C4085K(interfaceC5042c2, episodeItem, 4);
                c5155q.m8525i0(m8497O3);
            }
            InterfaceC5040a interfaceC5040a3 = (InterfaceC5040a) m8497O3;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1633490746);
            boolean m8520g4 = c5155q.m8520g(c4115u0) | c5155q.m8520g(c4095n0);
            Object m8497O4 = c5155q.m8497O();
            if (m8520g4 || m8497O4 == obj6) {
                m8497O4 = new C4088L(c4115u0, 0, c4095n0);
                c5155q.m8525i0(m8497O4);
            }
            c5155q.m8536q(false);
            AbstractC4167m0.m7347d(episodeItem, m7016c0, booleanValue, interfaceC5040a, interfaceC5040a2, m6360A, m6413z, interfaceC5040a3, c3419n0, booleanValue2, (InterfaceC5042c) m8497O4, interfaceC7738q, episodeIsUnaired$default, c5155q, 0);
            c5155q.m8536q(false);
        }
        return C0900B.f3255a;
    }
}
