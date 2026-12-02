package p159S4;

import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.EpisodeMetadataKt;
import com.anilili.data.model.Media;
import com.anilili.data.model.NextAiringEpisode;
import com.anilili.p250ui.adaptive.AbstractC6567a;
import java.util.List;
import p017C.C0404d;
import p039E4.C0799B;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p129P.AbstractC3488b;
import p141Q4.C3699w;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5046g;
import p188W.C5112U;
import p188W.C5130d0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p295i0.C7735n;

/* renamed from: S4.P1 */
/* loaded from: classes3.dex */
public final class C4102P1 extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ List f15077n;

    /* renamed from: o */
    public final /* synthetic */ Media f15078o;

    /* renamed from: p */
    public final /* synthetic */ String f15079p;

    /* renamed from: q */
    public final /* synthetic */ C0799B f15080q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5042c f15081r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5042c f15082s;

    /* renamed from: t */
    public final /* synthetic */ C5130d0 f15083t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5042c f15084u;

    /* renamed from: v */
    public final /* synthetic */ List f15085v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f15086w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4102P1(List list, Media media, String str, C0799B c0799b, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, C5130d0 c5130d0, InterfaceC5042c interfaceC5042c3, List list2, InterfaceC5122Z interfaceC5122Z) {
        super(4);
        this.f15077n = list;
        this.f15078o = media;
        this.f15079p = str;
        this.f15080q = c0799b;
        this.f15081r = interfaceC5042c;
        this.f15082s = interfaceC5042c2;
        this.f15083t = c5130d0;
        this.f15084u = interfaceC5042c3;
        this.f15085v = list2;
        this.f15086w = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        int i8;
        String str;
        boolean m8520g;
        Object m8497O;
        boolean m8520g2;
        Object m8497O2;
        boolean m8520g3;
        Object m8497O3;
        C0404d c0404d = (C0404d) obj;
        int intValue = ((Number) obj2).intValue();
        C5155q c5155q = (C5155q) obj3;
        int intValue2 = ((Number) obj4).intValue();
        if ((intValue2 & 6) == 0) {
            i8 = (c5155q.m8520g(c0404d) ? 4 : 2) | intValue2;
        } else {
            i8 = intValue2;
        }
        if ((intValue2 & 48) == 0) {
            i8 |= c5155q.m8516e(intValue) ? 32 : 16;
        }
        if ((i8 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            EpisodeItem episodeItem = (EpisodeItem) this.f15077n.get(intValue);
            c5155q.m8506Y(109806252);
            Media media = this.f15078o;
            boolean episodeIsUnaired$default = EpisodeMetadataKt.episodeIsUnaired$default(episodeItem, media, 0L, null, 12, null);
            String image = episodeItem.getImage();
            if (image == null) {
                image = this.f15079p;
            }
            boolean booleanValue = ((Boolean) this.f15086w.getValue()).booleanValue();
            double number = episodeItem.getNumber();
            C0799B c0799b = this.f15080q;
            float m6360A = AbstractC3488b.m6360A(c0799b, number);
            boolean m6413z = AbstractC3488b.m6413z(c0799b, episodeItem.getNumber());
            Long airingAt = episodeItem.getAiringAt();
            if (airingAt == null) {
                NextAiringEpisode nextAiringEpisode = media.getNextAiringEpisode();
                airingAt = null;
                if (nextAiringEpisode != null) {
                    str = image;
                    if (!AbstractC5444k.m9022b(nextAiringEpisode.getEpisode() != null ? Double.valueOf(r12.intValue()) : null, episodeItem.getNumber())) {
                        nextAiringEpisode = null;
                    }
                    if (nextAiringEpisode != null) {
                        airingAt = nextAiringEpisode.getAiringAt();
                    }
                    c5155q.m8506Y(-1633490746);
                    InterfaceC5042c interfaceC5042c = this.f15081r;
                    m8520g = c5155q.m8520g(interfaceC5042c) | c5155q.m8520g(episodeItem);
                    m8497O = c5155q.m8497O();
                    C5112U c5112u = C5145l.f20694a;
                    if (!m8520g || m8497O == c5112u) {
                        m8497O = new C4085K(interfaceC5042c, episodeItem, 5);
                        c5155q.m8525i0(m8497O);
                    }
                    InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O;
                    c5155q.m8536q(false);
                    c5155q.m8506Y(-1633490746);
                    InterfaceC5042c interfaceC5042c2 = this.f15082s;
                    m8520g2 = c5155q.m8520g(interfaceC5042c2) | c5155q.m8520g(episodeItem);
                    m8497O2 = c5155q.m8497O();
                    if (!m8520g2 || m8497O2 == c5112u) {
                        m8497O2 = new C4085K(interfaceC5042c2, episodeItem, 6);
                        c5155q.m8525i0(m8497O2);
                    }
                    InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m8497O2;
                    c5155q.m8536q(false);
                    c5155q.m8506Y(-1224400529);
                    C5130d0 c5130d0 = this.f15083t;
                    boolean m8520g4 = c5155q.m8520g(c5130d0);
                    boolean z8 = (((i8 & 112) ^ 48) <= 32 && c5155q.m8516e(intValue)) || (i8 & 48) == 32;
                    InterfaceC5042c interfaceC5042c3 = this.f15084u;
                    m8520g3 = z8 | m8520g4 | c5155q.m8520g(interfaceC5042c3) | c5155q.m8520g(episodeItem);
                    m8497O3 = c5155q.m8497O();
                    if (!m8520g3 || m8497O3 == c5112u) {
                        m8497O3 = new C4099O1(intValue, interfaceC5042c3, episodeItem, c5130d0);
                        c5155q.m8525i0(m8497O3);
                    }
                    c5155q.m8536q(false);
                    AbstractC4107R1.m7279h(episodeItem, str, booleanValue, m6360A, m6413z, episodeIsUnaired$default, airingAt, interfaceC5040a, interfaceC5040a2, (InterfaceC5040a) m8497O3, AbstractC6567a.m11596c(C7735n.f31624m, (C3699w) AbstractC1147p.m2302N0(intValue, this.f15085v)), c5155q, 0, 0);
                    c5155q.m8536q(false);
                }
            }
            str = image;
            c5155q.m8506Y(-1633490746);
            InterfaceC5042c interfaceC5042c4 = this.f15081r;
            m8520g = c5155q.m8520g(interfaceC5042c4) | c5155q.m8520g(episodeItem);
            m8497O = c5155q.m8497O();
            C5112U c5112u2 = C5145l.f20694a;
            if (!m8520g) {
            }
            m8497O = new C4085K(interfaceC5042c4, episodeItem, 5);
            c5155q.m8525i0(m8497O);
            InterfaceC5040a interfaceC5040a3 = (InterfaceC5040a) m8497O;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1633490746);
            InterfaceC5042c interfaceC5042c22 = this.f15082s;
            m8520g2 = c5155q.m8520g(interfaceC5042c22) | c5155q.m8520g(episodeItem);
            m8497O2 = c5155q.m8497O();
            if (!m8520g2) {
            }
            m8497O2 = new C4085K(interfaceC5042c22, episodeItem, 6);
            c5155q.m8525i0(m8497O2);
            InterfaceC5040a interfaceC5040a22 = (InterfaceC5040a) m8497O2;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1224400529);
            C5130d0 c5130d02 = this.f15083t;
            boolean m8520g42 = c5155q.m8520g(c5130d02);
            if (((i8 & 112) ^ 48) <= 32) {
            }
            InterfaceC5042c interfaceC5042c32 = this.f15084u;
            m8520g3 = z8 | m8520g42 | c5155q.m8520g(interfaceC5042c32) | c5155q.m8520g(episodeItem);
            m8497O3 = c5155q.m8497O();
            if (!m8520g3) {
            }
            m8497O3 = new C4099O1(intValue, interfaceC5042c32, episodeItem, c5130d02);
            c5155q.m8525i0(m8497O3);
            c5155q.m8536q(false);
            AbstractC4107R1.m7279h(episodeItem, str, booleanValue, m6360A, m6413z, episodeIsUnaired$default, airingAt, interfaceC5040a3, interfaceC5040a22, (InterfaceC5040a) m8497O3, AbstractC6567a.m11596c(C7735n.f31624m, (C3699w) AbstractC1147p.m2302N0(intValue, this.f15085v)), c5155q, 0, 0);
            c5155q.m8536q(false);
        }
        return C0900B.f3255a;
    }
}
