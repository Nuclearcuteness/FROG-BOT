package p159S4;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.AbstractC6070f;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6076b;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.p231ui.focus.AbstractC6093a;
import androidx.compose.p231ui.input.key.AbstractC6097a;
import androidx.compose.p231ui.semantics.ClearAndSetSemanticsElement;
import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.EpisodeMetadataKt;
import com.anilili.data.model.FuzzyDate;
import com.anilili.data.model.Media;
import com.anilili.data.model.NextAiringEpisode;
import com.anilili.p250ui.adaptive.AbstractC6567a;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicInteger;
import p005A4.AbstractC0165m;
import p005A4.C0163k;
import p008B.AbstractC0203L;
import p008B.AbstractC0209Q;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0230g;
import p008B.C0253r0;
import p008B.C0265x0;
import p009B0.C0275F;
import p017C.AbstractC0400M;
import p017C.C0396I;
import p017C.InterfaceC0425y;
import p026D.C0513u;
import p039E4.C0798A;
import p039E4.C0799B;
import p039E4.C0854p0;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0911j;
import p041E6.C0913l;
import p044F0.C1029i;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1134c;
import p050F6.C1157z;
import p059G6.C1325c;
import p059G6.C1326d;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p066H4.C1471x;
import p069I.AbstractC1523g;
import p069I.C1522f;
import p091K4.C2657w;
import p093K6.C2715b;
import p100L4.C2792A;
import p100L4.C2880c2;
import p100L4.EnumC2941u;
import p109M4.C3010F;
import p109M4.C3011G;
import p119N6.C3208b;
import p121O0.AbstractC3225m;
import p121O0.AbstractC3234v;
import p121O0.C3223k;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p129P.AbstractC3489c;
import p137Q0.C3617M;
import p141Q4.AbstractC3662C;
import p141Q4.AbstractC3673N;
import p141Q4.AbstractC3682f;
import p141Q4.AbstractC3689m;
import p141Q4.AbstractC3692p;
import p141Q4.C3693q;
import p141Q4.C3699w;
import p150R4.AbstractC3780G1;
import p150R4.C3859a1;
import p150R4.C3869c1;
import p150R4.C3877e;
import p150R4.C3880e2;
import p150R4.C3904j1;
import p150R4.C3934p1;
import p150R4.C3939q1;
import p150R4.C3974x1;
import p153R7.AbstractC4002a;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4380k0;
import p162T.C4370i0;
import p174U3.AbstractC4759u;
import p180V0.C4871t;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5046g;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5115V0;
import p188W.C5130d0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.C5171y;
import p188W.InterfaceC5113U0;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p247c4.AbstractC6513v;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p290h4.AbstractC7585p;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7729h;
import p295i0.C7730i;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p304j$.time.Instant;
import p304j$.time.LocalDate;
import p304j$.time.ZoneId;
import p304j$.time.ZonedDateTime;
import p304j$.time.format.DateTimeFormatter;
import p311j5.AbstractC8939a;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p340m7.C10207e;
import p342n0.C10257p;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10548x;
import p407v.AbstractC11371g;
import p442z0.AbstractC12295c;
import p442z0.C12293a;

/* renamed from: S4.R1 */
/* loaded from: classes3.dex */
public abstract class AbstractC4107R1 {

    /* renamed from: a */
    public static final float f15105a = 48;

    /* renamed from: b */
    public static final C1522f f15106b = AbstractC3662C.f13289a;

    /* renamed from: c */
    public static final float f15107c = 204;

    /* renamed from: d */
    public static final float f15108d = 88;

    /* renamed from: e */
    public static final float f15109e = 64;

    /* renamed from: f */
    public static final float f15110f = 36;

    /* renamed from: g */
    public static final DateTimeFormatter f15111g;

    /* renamed from: h */
    public static final float f15112h;

    /* renamed from: i */
    public static final float f15113i;

    static {
        DateTimeFormatter ofPattern = DateTimeFormatter.ofPattern("MMM d, yyyy", Locale.US);
        AbstractC5444k.m9027g(ofPattern, "ofPattern(...)");
        f15111g = ofPattern;
        f15112h = 300;
        f15113i = 118;
    }

    /* renamed from: a */
    public static final void m7272a(final String str, final float f8, InterfaceC7738q interfaceC7738q, C5155q c5155q, final int i8) {
        int i9;
        final InterfaceC7738q interfaceC7738q2;
        C5155q c5155q2;
        c5155q.m8509a0(-1591198538);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(str) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8516e(2) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8514d(f8) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i9 |= c5155q.m8520g(interfaceC7738q) ? 2048 : 1024;
        }
        if ((i9 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
            interfaceC7738q2 = interfaceC7738q;
            c5155q2 = c5155q;
        } else {
            interfaceC7738q2 = interfaceC7738q;
            c5155q2 = c5155q;
            AbstractC12295c.m19524a(interfaceC7738q2, null, false, AbstractC6929b.m12224b(-190631028, new C4072F1(f8, 0, str), c5155q), c5155q2, ((i9 >> 9) & 14) | 3072, 6);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e() { // from class: S4.A1
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                    float f9 = f8;
                    InterfaceC7738q interfaceC7738q3 = interfaceC7738q2;
                    AbstractC4107R1.m7272a(str, f9, interfaceC7738q3, (C5155q) obj, m8587h0);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:519:0x03b3, code lost:
    
        if (r0 == null) goto L144;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x03cb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x04fe A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0530 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0554  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0598  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x05a6  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x05b9  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x05bd  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x05ca  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x05d6  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x05e8  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0619 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x064b  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x065a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x067d  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0691 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x06bc  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x06eb  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x06f9  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0704  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0762  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x078a A[LOOP:7: B:223:0x0788->B:224:0x078a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x07b2  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x07f9  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0844 A[EDGE_INSN: B:262:0x0844->B:263:0x0844 BREAK  A[LOOP:9: B:239:0x07ef->B:248:0x083b], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0850  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0861  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x08d5  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x093f  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x095a A[EDGE_INSN: B:299:0x095a->B:300:0x095a BREAK  A[LOOP:13: B:290:0x0936->B:297:0x0936], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0992  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0ee0  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x08e4  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x08cd  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x0857  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x06fc  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x06c1  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x067f  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x064d  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x0528  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:526:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:554:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:556:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:557:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x037f  */
    /* JADX WARN: Type inference failed for: r37v1 */
    /* JADX WARN: Type inference failed for: r37v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r37v4 */
    /* JADX WARN: Type inference failed for: r87v0, types: [W.q] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7273b(C4148g c4148g, final boolean z8, final String str, final List list, final InterfaceC5046g interfaceC5046g, final InterfaceC5042c interfaceC5042c, final InterfaceC5042c interfaceC5042c2, final InterfaceC5042c interfaceC5042c3, final InterfaceC5044e interfaceC5044e, final C10257p c10257p, final InterfaceC5040a interfaceC5040a, final String str2, C5155q c5155q, final int i8) {
        Object obj;
        EpisodeItem episodeItem;
        boolean m8520g;
        Object m8497O;
        EpisodeItem episodeItem2;
        boolean m8516e;
        Object m8497O2;
        int m6486w;
        int i9;
        boolean m8516e2;
        Object m8497O3;
        boolean m8516e3;
        Object m8497O4;
        boolean m8516e4;
        Object m8497O5;
        boolean m8516e5;
        Object m8497O6;
        InterfaceC5122Z interfaceC5122Z;
        List list2;
        boolean m8520g2;
        Object m8497O7;
        NextAiringEpisode nextAiringEpisode;
        Integer episode;
        Long airingAt;
        InterfaceC5122Z interfaceC5122Z2;
        EpisodeItem episodeItem3;
        InterfaceC5122Z interfaceC5122Z3;
        List list3;
        EpisodeItem episodeItem4;
        boolean m8516e6;
        Object m8497O8;
        InterfaceC5122Z interfaceC5122Z4;
        boolean m8520g3;
        Object m8497O9;
        String str3;
        EpisodeItem episodeItem5;
        InterfaceC5122Z m8606z;
        String bannerImage;
        Object m8497O10;
        Object m413y;
        Object m413y2;
        boolean m8524i;
        Object c2657w;
        List list4;
        int i10;
        ?? r37;
        Media media;
        boolean m8524i2;
        Object m8497O11;
        boolean m8524i3;
        Object m8497O12;
        C0799B c0799b;
        List list5;
        List list6;
        List m6470l0;
        List list7;
        String str4;
        int size;
        int i11;
        int size2;
        int i12;
        ArrayList arrayList;
        int size3;
        int i13;
        Iterator it;
        C1134c c1134c;
        EnumC4098O0 enumC4098O0;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int size4;
        int i14;
        Iterator it2;
        C1325c c1325c;
        InterfaceC7738q m10176b;
        C4148g c4148g2;
        int i15;
        boolean z9;
        int i16;
        InterfaceC5040a interfaceC5040a2;
        ArrayList arrayList4;
        boolean z10;
        int i17;
        Iterator it3;
        String image;
        Object obj2;
        Object obj3;
        AbstractC5444k.m9028h(c4148g, "data");
        AbstractC5444k.m9028h(list, "history");
        AbstractC5444k.m9028h(interfaceC5046g, "onPlay");
        AbstractC5444k.m9028h(interfaceC5042c, "onAnimeClick");
        AbstractC5444k.m9028h(interfaceC5042c2, "onStudioClick");
        AbstractC5444k.m9028h(interfaceC5042c3, "onSelectSeason");
        AbstractC5444k.m9028h(interfaceC5044e, "loadProviderCatalog");
        AbstractC5444k.m9028h(c10257p, "primaryActionFocusRequester");
        AbstractC5444k.m9028h(interfaceC5040a, "onPrimaryFocusAcquired");
        c5155q.m8509a0(-1633473262);
        int i18 = i8 | (c5155q.m8524i(c4148g) ? 4 : 2) | (c5155q.m8522h(z8) ? 32 : 16) | (c5155q.m8520g(str) ? 256 : 128) | (c5155q.m8524i(list) ? 2048 : 1024) | (c5155q.m8524i(interfaceC5046g) ? 16384 : 8192) | (c5155q.m8524i(interfaceC5042c) ? 131072 : 65536) | (c5155q.m8524i(interfaceC5042c2) ? 1048576 : 524288) | (c5155q.m8524i(interfaceC5042c3) ? 8388608 : 4194304) | (c5155q.m8524i(interfaceC5044e) ? 67108864 : 33554432);
        int i19 = (c5155q.m8524i(interfaceC5040a) ? 4 : 2) | (c5155q.m8520g(str2) ? 32 : 16);
        if ((i18 & 306783379) == 306783378 && (i19 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
            c4148g2 = c4148g;
            C5154p0 m8541v = c5155q.m8541v();
            if (m8541v != null) {
                final C4148g c4148g3 = c4148g2;
                m8541v.m8481f(new InterfaceC5044e(z8, str, list, interfaceC5046g, interfaceC5042c, interfaceC5042c2, interfaceC5042c3, interfaceC5044e, c10257p, interfaceC5040a, str2, i8) { // from class: S4.C1

                    /* renamed from: n */
                    public final /* synthetic */ boolean f14871n;

                    /* renamed from: o */
                    public final /* synthetic */ String f14872o;

                    /* renamed from: p */
                    public final /* synthetic */ List f14873p;

                    /* renamed from: q */
                    public final /* synthetic */ InterfaceC5046g f14874q;

                    /* renamed from: r */
                    public final /* synthetic */ InterfaceC5042c f14875r;

                    /* renamed from: s */
                    public final /* synthetic */ InterfaceC5042c f14876s;

                    /* renamed from: t */
                    public final /* synthetic */ InterfaceC5042c f14877t;

                    /* renamed from: u */
                    public final /* synthetic */ InterfaceC5044e f14878u;

                    /* renamed from: v */
                    public final /* synthetic */ C10257p f14879v;

                    /* renamed from: w */
                    public final /* synthetic */ InterfaceC5040a f14880w;

                    /* renamed from: x */
                    public final /* synthetic */ String f14881x;

                    @Override // p186V6.InterfaceC5044e
                    /* renamed from: i */
                    public final Object mo3i(Object obj4, Object obj5) {
                        ((Integer) obj5).getClass();
                        int m8587h0 = AbstractC5157r.m8587h0(805306369);
                        InterfaceC5040a interfaceC5040a3 = this.f14880w;
                        String str5 = this.f14881x;
                        AbstractC4107R1.m7273b(C4148g.this, this.f14871n, this.f14872o, this.f14873p, this.f14874q, this.f14875r, this.f14876s, this.f14877t, this.f14878u, this.f14879v, interfaceC5040a3, str5, (C5155q) obj4, m8587h0);
                        return C0900B.f3255a;
                    }
                });
                return;
            }
            return;
        }
        Media m7335d = c4148g.m7335d();
        boolean m6374O = AbstractC3488b.m6374O(m7335d.getFormat());
        List list8 = c4148g.f15381b;
        Iterator it4 = list.iterator();
        while (true) {
            if (it4.hasNext()) {
                obj = it4.next();
                if (((C0799B) obj).m1833b() == c4148g.m7336e()) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        C0799B c0799b2 = (C0799B) obj;
        List list9 = list8;
        ArrayList arrayList5 = new ArrayList(AbstractC1149r.m2354q0(list9, 10));
        Iterator it5 = list9.iterator();
        while (it5.hasNext()) {
            arrayList5.add(((EpisodeItem) it5.next()).getPipeId());
        }
        C2880c2 c2880c2 = C2880c2.f10210a;
        InterfaceC5122Z m8606z2 = AbstractC5157r.m8606z(C2880c2.f10147N1, c5155q);
        EnumC2941u m7274c = m7274c(m8606z2);
        c5155q.m8506Y(-1633490746);
        boolean m8520g4 = c5155q.m8520g(list8) | c5155q.m8516e(m7274c.ordinal());
        Object m8497O13 = c5155q.m8497O();
        Object obj4 = C5145l.f20694a;
        if (m8520g4 || m8497O13 == obj4) {
            m8497O13 = AbstractC3489c.m6468k0(AbstractC3489c.m6435O(list8), m7274c(m8606z2));
            c5155q.m8525i0(m8497O13);
        }
        List list10 = (List) m8497O13;
        c5155q.m8539t();
        if (str2 != null) {
            String str5 = !m6374O ? str2 : null;
            if (str5 != null) {
                Iterator it6 = list9.iterator();
                while (true) {
                    if (it6.hasNext()) {
                        obj3 = it6.next();
                        if (AbstractC5444k.m9023c(((EpisodeItem) obj3).getDisplayNumber(), str5)) {
                            break;
                        }
                    } else {
                        obj3 = null;
                        break;
                    }
                }
                episodeItem = (EpisodeItem) obj3;
                Double valueOf = c0799b2 == null ? Double.valueOf(c0799b2.f2864d) : null;
                c5155q.m8506Y(-1746271574);
                m8520g = c5155q.m8520g(valueOf) | c5155q.m8520g(list8) | c5155q.m8520g(m7335d);
                m8497O = c5155q.m8497O();
                if (!m8520g || m8497O == obj4) {
                    m8497O = AbstractC3489c.m6466j0(list8, c0799b2 == null ? Double.valueOf(c0799b2.f2864d) : null, new C3877e(1, m7335d));
                    c5155q.m8525i0(m8497O);
                }
                episodeItem2 = (EpisodeItem) m8497O;
                c5155q.m8539t();
                int m7336e = c4148g.m7336e();
                EnumC2941u m7274c2 = m7274c(m8606z2);
                c5155q.m8506Y(-1746271574);
                m8516e = c5155q.m8516e(m7274c2.ordinal()) | c5155q.m8516e(m7336e) | c5155q.m8520g(arrayList5);
                m8497O2 = c5155q.m8497O();
                if (!m8516e || m8497O2 == obj4) {
                    if (episodeItem != null) {
                        Iterator it7 = list10.iterator();
                        int i20 = 0;
                        loop19: while (true) {
                            if (!it7.hasNext()) {
                                i9 = -1;
                                break;
                            }
                            Iterator it8 = it7;
                            List list11 = ((C3934p1) it7.next()).f14394b;
                            int i21 = i20;
                            if (!(list11 instanceof Collection) || !list11.isEmpty()) {
                                Iterator it9 = list11.iterator();
                                while (it9.hasNext()) {
                                    Iterator it10 = it9;
                                    if (AbstractC5444k.m9023c(((EpisodeItem) it9.next()).getPipeId(), episodeItem.getPipeId())) {
                                        i9 = i21;
                                        break loop19;
                                    }
                                    it9 = it10;
                                }
                            }
                            i20 = i21 + 1;
                            it7 = it8;
                        }
                        Integer valueOf2 = Integer.valueOf(i9);
                        if (i9 < 0) {
                            valueOf2 = null;
                        }
                        if (valueOf2 != null) {
                            m6486w = valueOf2.intValue();
                            m8497O2 = AbstractC5157r.m8562Q(m6486w);
                            c5155q.m8525i0(m8497O2);
                        }
                    }
                    m6486w = AbstractC3489c.m6486w(list10, episodeItem2);
                    m8497O2 = AbstractC5157r.m8562Q(m6486w);
                    c5155q.m8525i0(m8497O2);
                }
                C5130d0 c5130d0 = (C5130d0) m8497O2;
                c5155q.m8539t();
                int m6301E = AbstractC3487a.m6301E(c5130d0.m8389f(), 0, AbstractC3487a.m6297A(list10.size() - 1, 0));
                int m7336e2 = c4148g.m7336e();
                c5155q.m8506Y(-1633490746);
                m8516e2 = c5155q.m8516e(m7336e2) | c5155q.m8520g(arrayList5);
                m8497O3 = c5155q.m8497O();
                if (!m8516e2 || m8497O3 == obj4) {
                    m8497O3 = AbstractC5157r.m8564S("", C5112U.f20651r);
                    c5155q.m8525i0(m8497O3);
                }
                InterfaceC5122Z interfaceC5122Z5 = (InterfaceC5122Z) m8497O3;
                c5155q.m8539t();
                int m7336e3 = c4148g.m7336e();
                c5155q.m8506Y(5004770);
                m8516e3 = c5155q.m8516e(m7336e3);
                m8497O4 = c5155q.m8497O();
                if (!m8516e3 || m8497O4 == obj4) {
                    m8497O4 = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                    c5155q.m8525i0(m8497O4);
                }
                InterfaceC5122Z interfaceC5122Z6 = (InterfaceC5122Z) m8497O4;
                c5155q.m8539t();
                Media media2 = c4148g.f15380a;
                int id = media2.getId();
                c5155q.m8506Y(5004770);
                m8516e4 = c5155q.m8516e(id);
                m8497O5 = c5155q.m8497O();
                if (!m8516e4 || m8497O5 == obj4) {
                    m8497O5 = AbstractC5157r.m8564S(EnumC4110S1.f15155n, C5112U.f20651r);
                    c5155q.m8525i0(m8497O5);
                }
                InterfaceC5122Z interfaceC5122Z7 = (InterfaceC5122Z) m8497O5;
                c5155q.m8539t();
                int id2 = media2.getId();
                c5155q.m8506Y(5004770);
                m8516e5 = c5155q.m8516e(id2);
                m8497O6 = c5155q.m8497O();
                if (!m8516e5 || m8497O6 == obj4) {
                    m8497O6 = AbstractC5157r.m8564S(EnumC4098O0.f15028o, C5112U.f20651r);
                    c5155q.m8525i0(m8497O6);
                }
                InterfaceC5122Z interfaceC5122Z8 = (InterfaceC5122Z) m8497O6;
                c5155q.m8539t();
                List list12 = C1157z.f3959m;
                if (m6374O) {
                    if (AbstractC7049p.m12354c1(m7275d(interfaceC5122Z5))) {
                        interfaceC5122Z = interfaceC5122Z8;
                        C3934p1 c3934p1 = (C3934p1) AbstractC1147p.m2302N0(m6301E, list10);
                        list2 = c3934p1 != null ? c3934p1.f14394b : null;
                    } else {
                        interfaceC5122Z = interfaceC5122Z8;
                        list2 = AbstractC3489c.m6470l0(AbstractC3489c.m6438R(m7275d(interfaceC5122Z5), list8), m7274c(m8606z2));
                    }
                    c5155q.m8506Y(-1633490746);
                    m8520g2 = c5155q.m8520g(m7335d) | c5155q.m8520g(list8);
                    List list13 = list2;
                    m8497O7 = c5155q.m8497O();
                    if (!m8520g2 || m8497O7 == obj4) {
                        nextAiringEpisode = m7335d.getNextAiringEpisode();
                        if (nextAiringEpisode != null && (episode = nextAiringEpisode.getEpisode()) != null) {
                            int intValue = episode.intValue();
                            airingAt = nextAiringEpisode.getAiringAt();
                            if (airingAt != null) {
                                List list14 = list8;
                                interfaceC5122Z2 = interfaceC5122Z5;
                                if (!(list14 instanceof Collection) || !list14.isEmpty()) {
                                    Iterator it11 = list14.iterator();
                                    while (it11.hasNext()) {
                                        if (((EpisodeItem) it11.next()).getNumber() == intValue) {
                                            m8497O7 = null;
                                            break;
                                        }
                                    }
                                }
                                m8497O7 = new EpisodeItem(AbstractC0203L.m509j(m7335d.getId(), intValue, "upcoming:", ":"), intValue, (String) null, (String) null, false, (String) null, (String) null, (Integer) null, (Double) null, false, airingAt, 992, (AbstractC5439f) null);
                                c5155q.m8525i0(m8497O7);
                            }
                        }
                        interfaceC5122Z2 = interfaceC5122Z5;
                        m8497O7 = null;
                        c5155q.m8525i0(m8497O7);
                    } else {
                        interfaceC5122Z2 = interfaceC5122Z5;
                    }
                    episodeItem3 = (EpisodeItem) m8497O7;
                    c5155q.m8539t();
                    if (episodeItem3 != null) {
                        if (m6374O || !AbstractC7049p.m12354c1(m7275d(interfaceC5122Z2))) {
                            episodeItem3 = null;
                        }
                        if (episodeItem3 != null) {
                            if (list8.isEmpty()) {
                                interfaceC5122Z3 = m8606z2;
                                list3 = list10;
                            } else {
                                List list15 = list13;
                                if (!(list15 instanceof Collection) || !list15.isEmpty()) {
                                    Iterator it12 = list15.iterator();
                                    while (it12.hasNext()) {
                                        double number = ((EpisodeItem) it12.next()).getNumber();
                                        Iterator it13 = list9.iterator();
                                        if (!it13.hasNext()) {
                                            throw new NoSuchElementException();
                                        }
                                        double number2 = ((EpisodeItem) it13.next()).getNumber();
                                        while (it13.hasNext()) {
                                            number2 = Math.max(number2, ((EpisodeItem) it13.next()).getNumber());
                                            m8606z2 = m8606z2;
                                            list10 = list10;
                                        }
                                        interfaceC5122Z3 = m8606z2;
                                        list3 = list10;
                                        if (number != number2) {
                                            m8606z2 = interfaceC5122Z3;
                                            list10 = list3;
                                        }
                                    }
                                }
                            }
                            episodeItem4 = episodeItem3;
                            int m7336e4 = c4148g.m7336e();
                            c5155q.m8506Y(5004770);
                            m8516e6 = c5155q.m8516e(m7336e4);
                            m8497O8 = c5155q.m8497O();
                            if (!m8516e6 || m8497O8 == obj4) {
                                m8497O8 = AbstractC5157r.m8564S(null, C5112U.f20651r);
                                c5155q.m8525i0(m8497O8);
                            }
                            interfaceC5122Z4 = (InterfaceC5122Z) m8497O8;
                            c5155q.m8539t();
                            String pipeId = episodeItem == null ? episodeItem.getPipeId() : null;
                            c5155q.m8506Y(-1746271574);
                            m8520g3 = c5155q.m8520g(episodeItem) | c5155q.m8520g(interfaceC5122Z4) | ((i19 & 14) != 4);
                            m8497O9 = c5155q.m8497O();
                            if (!m8520g3 || m8497O9 == obj4) {
                                m8497O9 = new C4075G1(episodeItem, interfaceC5040a, interfaceC5122Z4, null);
                                c5155q.m8525i0(m8497O9);
                            }
                            c5155q.m8539t();
                            AbstractC5157r.m8584g((InterfaceC5044e) m8497O9, c5155q, pipeId);
                            str3 = (String) interfaceC5122Z4.getValue();
                            if (str3 != null) {
                                Iterator it14 = list9.iterator();
                                while (true) {
                                    if (it14.hasNext()) {
                                        obj2 = it14.next();
                                        if (AbstractC5444k.m9023c(((EpisodeItem) obj2).getPipeId(), str3)) {
                                            break;
                                        }
                                    } else {
                                        obj2 = null;
                                        break;
                                    }
                                }
                                episodeItem5 = (EpisodeItem) obj2;
                                if (episodeItem5 == null) {
                                    if (episodeItem4 != null && AbstractC5444k.m9023c(episodeItem4.getPipeId(), str3)) {
                                        episodeItem5 = episodeItem4;
                                    }
                                }
                                C2880c2 c2880c22 = C2880c2.f10210a;
                                m8606z = AbstractC5157r.m8606z(C2880c2.f10145N, c5155q);
                                bannerImage = m7335d.getBannerImage();
                                if (bannerImage == null) {
                                    bannerImage = m7335d.getCoverImage().getBest();
                                }
                                String m7016c0 = AbstractC3780G1.m7016c0(bannerImage, list8);
                                if (episodeItem5 != null && (image = episodeItem5.getImage()) != null) {
                                    if (((Boolean) m8606z.getValue()).booleanValue()) {
                                        image = null;
                                    }
                                    if (image != null) {
                                        bannerImage = image;
                                    }
                                }
                                c5155q.m8506Y(1849434622);
                                m8497O10 = c5155q.m8497O();
                                if (m8497O10 == obj4) {
                                    m8497O10 = AbstractC0203L.m520u(c5155q);
                                }
                                C10257p c10257p2 = (C10257p) m8497O10;
                                m413y = AbstractC0165m.m413y(1849434622, c5155q);
                                if (m413y == obj4) {
                                    m413y = new C3699w();
                                    c5155q.m8525i0(m413y);
                                }
                                C3699w c3699w = (C3699w) m413y;
                                m413y2 = AbstractC0165m.m413y(1849434622, c5155q);
                                if (m413y2 == obj4) {
                                    m413y2 = new C3699w();
                                    c5155q.m8525i0(m413y2);
                                }
                                C3699w c3699w2 = (C3699w) m413y2;
                                c5155q.m8539t();
                                c5155q.m8506Y(-1224400529);
                                m8524i = c5155q.m8524i(c4148g) | c5155q.m8524i(c0799b2) | c5155q.m8524i(m7335d) | c5155q.m8524i(list8);
                                Object m8497O14 = c5155q.m8497O();
                                if (!m8524i || m8497O14 == obj4) {
                                    list4 = list13;
                                    i10 = 16384;
                                    r37 = 0;
                                    c2657w = new C2657w(c4148g, c0799b2, m7335d, list8, 4);
                                    media = m7335d;
                                    c5155q.m8525i0(c2657w);
                                } else {
                                    media = m7335d;
                                    c2657w = m8497O14;
                                    list4 = list13;
                                    i10 = 16384;
                                    r37 = 0;
                                }
                                InterfaceC5042c interfaceC5042c4 = (InterfaceC5042c) c2657w;
                                c5155q.m8539t();
                                c5155q.m8506Y(-1633490746);
                                int i22 = i18 & 57344;
                                m8524i2 = (i22 == i10) | c5155q.m8524i(c4148g);
                                m8497O11 = c5155q.m8497O();
                                if (!m8524i2 || m8497O11 == obj4) {
                                    m8497O11 = new C0163k(interfaceC5046g, 19, c4148g);
                                    c5155q.m8525i0(m8497O11);
                                }
                                InterfaceC5042c interfaceC5042c5 = (InterfaceC5042c) m8497O11;
                                c5155q.m8539t();
                                c5155q.m8506Y(-1224400529);
                                m8524i3 = c5155q.m8524i(c0799b2) | (i22 == i10) | c5155q.m8524i(c4148g) | c5155q.m8524i(list8);
                                m8497O12 = c5155q.m8497O();
                                if (!m8524i3 || m8497O12 == obj4) {
                                    C4066D1 c4066d1 = new C4066D1(c0799b2, interfaceC5046g, c4148g, list8, 0);
                                    c0799b = c0799b2;
                                    list5 = list8;
                                    c5155q.m8525i0(c4066d1);
                                    m8497O12 = c4066d1;
                                } else {
                                    c0799b = c0799b2;
                                    list5 = list8;
                                }
                                InterfaceC5040a interfaceC5040a3 = (InterfaceC5040a) m8497O12;
                                c5155q.m8539t();
                                if (m6374O) {
                                    m6470l0 = list5;
                                    list6 = list4;
                                } else {
                                    list6 = list4;
                                    m6470l0 = AbstractC3489c.m6470l0(list6, m7274c(interfaceC5122Z3));
                                }
                                Object obj5 = c4148g.m7333b().get(Integer.valueOf(c4148g.m7336e()));
                                if (c4148g.m7334c().size() <= 1) {
                                    obj5 = r37;
                                }
                                String str6 = (String) obj5;
                                list7 = list3;
                                C3934p1 c3934p12 = (C3934p1) AbstractC1147p.m2302N0(m6301E, list7);
                                str4 = c3934p12 != null ? c3934p12.f14393a : r37;
                                if (list7.size() > 1 || !AbstractC7049p.m12354c1(m7275d(interfaceC5122Z2))) {
                                    str4 = r37;
                                }
                                List list16 = list6;
                                Media media3 = media;
                                String str7 = bannerImage;
                                C4115U0 m7152C = AbstractC4002a.m7152C(c4148g, media3, m6470l0, AbstractC4112T0.m7291c(m6470l0.size(), str6, str4, m7275d(interfaceC5122Z2)), interfaceC5044e, c5155q, (i18 & 14) | 196608 | (Media.$stable << 3) | ((i18 >> 12) & 57344), 0);
                                List list17 = m6470l0;
                                ArrayList m7338g = c4148g.m7338g();
                                ArrayList arrayList6 = new ArrayList();
                                size = m7338g.size();
                                i11 = 0;
                                while (i11 < size) {
                                    Object obj6 = m7338g.get(i11);
                                    i11++;
                                    if (((C4119V1) obj6).m7324b().getId() != media3.getId()) {
                                        arrayList6.add(obj6);
                                    }
                                }
                                HashSet hashSet = new HashSet();
                                size2 = arrayList6.size();
                                i12 = 0;
                                while (i12 < size2) {
                                    Object obj7 = arrayList6.get(i12);
                                    i12++;
                                    hashSet.add(Integer.valueOf(((C4119V1) obj7).m7324b().getId()));
                                }
                                ArrayList m7337f = c4148g.m7337f();
                                arrayList = new ArrayList();
                                size3 = m7337f.size();
                                i13 = 0;
                                while (i13 < size3) {
                                    Object obj8 = m7337f.get(i13);
                                    i13++;
                                    Media media4 = (Media) obj8;
                                    ArrayList arrayList7 = m7337f;
                                    C4115U0 c4115u0 = m7152C;
                                    if (media4.getId() != media3.getId() && !hashSet.contains(Integer.valueOf(media4.getId()))) {
                                        arrayList.add(obj8);
                                    }
                                    m7337f = arrayList7;
                                    m7152C = c4115u0;
                                }
                                C4115U0 c4115u02 = m7152C;
                                C3208b m7271a = EnumC4098O0.m7271a();
                                ArrayList arrayList8 = new ArrayList();
                                it = m7271a.iterator();
                                while (true) {
                                    c1134c = (C1134c) it;
                                    if (!c1134c.hasNext()) {
                                        break;
                                    }
                                    Object next = c1134c.next();
                                    EnumC4098O0 enumC4098O02 = (EnumC4098O0) next;
                                    int ordinal = enumC4098O02.ordinal();
                                    if (ordinal != 0) {
                                        if (ordinal != 6) {
                                            if (!arrayList6.isEmpty()) {
                                                int size5 = arrayList6.size();
                                                int i23 = 0;
                                                while (i23 < size5) {
                                                    Object obj9 = arrayList6.get(i23);
                                                    i23++;
                                                    it3 = it;
                                                    EnumC4122W1 m7323a = ((C4119V1) obj9).m7323a();
                                                    int i24 = size5;
                                                    if (m7323a != enumC4098O02.f15033n) {
                                                        size5 = i24;
                                                        it = it3;
                                                    }
                                                }
                                            }
                                            it3 = it;
                                        } else {
                                            it3 = it;
                                            if (arrayList.isEmpty()) {
                                            }
                                        }
                                        it = it3;
                                    } else {
                                        it3 = it;
                                    }
                                    arrayList8.add(next);
                                    it = it3;
                                }
                                enumC4098O0 = arrayList8.contains((EnumC4098O0) interfaceC5122Z.getValue()) ? (EnumC4098O0) interfaceC5122Z.getValue() : EnumC4098O0.f15028o;
                                C1326d m7859A = AbstractC4759u.m7859A();
                                if (enumC4098O0 != EnumC4098O0.f15029p) {
                                    ArrayList arrayList9 = new ArrayList();
                                    int size6 = arrayList6.size();
                                    int i25 = 0;
                                    while (i25 < size6) {
                                        ArrayList arrayList10 = arrayList8;
                                        Object obj10 = arrayList6.get(i25);
                                        int i26 = i25 + 1;
                                        C4119V1 c4119v1 = (C4119V1) obj10;
                                        ArrayList arrayList11 = arrayList6;
                                        if (enumC4098O0 != EnumC4098O0.f15028o) {
                                            EnumC4122W1 m7323a2 = c4119v1.m7323a();
                                            i17 = i26;
                                            if (m7323a2 != enumC4098O0.f15033n) {
                                                arrayList8 = arrayList10;
                                                i25 = i17;
                                                arrayList6 = arrayList11;
                                            }
                                        } else {
                                            i17 = i26;
                                        }
                                        arrayList9.add(obj10);
                                        arrayList8 = arrayList10;
                                        i25 = i17;
                                        arrayList6 = arrayList11;
                                    }
                                    arrayList2 = arrayList6;
                                    arrayList3 = arrayList8;
                                    int size7 = arrayList9.size();
                                    int i27 = 0;
                                    while (i27 < size7) {
                                        C4119V1 c4119v12 = (C4119V1) arrayList9.get(i27);
                                        m7859A.add(new C4116U1(c4119v12.m7324b(), "Release order", AbstractC4125X1.m7329c(c4119v12), AbstractC4125X1.m7328b(c4119v12)));
                                        size7 = size7;
                                        i27++;
                                        arrayList9 = arrayList9;
                                    }
                                } else {
                                    arrayList2 = arrayList6;
                                    arrayList3 = arrayList8;
                                }
                                if (enumC4098O0 != EnumC4098O0.f15028o || enumC4098O0 == EnumC4098O0.f15029p) {
                                    i14 = 0;
                                    for (size4 = arrayList.size(); i14 < size4; size4 = size4) {
                                        Object obj11 = arrayList.get(i14);
                                        i14++;
                                        Media media5 = (Media) obj11;
                                        String str8 = EnumC4098O0.f15029p.f15032m;
                                        String format = media5.getFormat();
                                        m7859A.add(new C4116U1(media5, str8, format != null ? AbstractC4167m0.m7369z(format) : r37, AbstractC1147p.m2306R0(AbstractC4125X1.m7331e(media5), " · ", null, null, 0, null, null, 62)));
                                        enumC4098O0 = enumC4098O0;
                                    }
                                }
                                EnumC4098O0 enumC4098O03 = enumC4098O0;
                                C1326d m7898t = AbstractC4759u.m7898t(m7859A);
                                HashSet hashSet2 = new HashSet();
                                ArrayList arrayList12 = new ArrayList();
                                it2 = m7898t.iterator();
                                while (true) {
                                    c1325c = (C1325c) it2;
                                    if (!c1325c.hasNext()) {
                                        break;
                                    }
                                    Object next2 = c1325c.next();
                                    if (hashSet2.add(Integer.valueOf(((C4116U1) next2).f15188a.getId()))) {
                                        arrayList12.add(next2);
                                    }
                                }
                                long j8 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16781n;
                                m10176b = AbstractC6065a.m10176b(AbstractC6079e.f24408c, j8, AbstractC10513V.f44630a);
                                InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
                                int m8555J = AbstractC5157r.m8555J(c5155q);
                                InterfaceC5142j0 m8483A = c5155q.m8483A();
                                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10176b);
                                InterfaceC1392l.f4899d.getClass();
                                C1388j m3068a = C1390k.m3068a();
                                if (!AbstractC0165m.m385H(c5155q.m8545z())) {
                                    AbstractC5157r.m8558M();
                                    throw r37;
                                }
                                c5155q.m8513c0();
                                if (c5155q.m8486D()) {
                                    c5155q.m8532m(m3068a);
                                } else {
                                    c5155q.m8531l0();
                                }
                                AbstractC5157r.m8579d0(C1390k.m3070c(), c5155q, m587e);
                                AbstractC5157r.m8579d0(C1390k.m3072e(), c5155q, m8483A);
                                C1386i m3069b = C1390k.m3069b();
                                if (c5155q.m8486D() || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(m8555J))) {
                                    AbstractC10303E.m16437A(m8555J, c5155q, m8555J, m3069b);
                                }
                                AbstractC5157r.m8579d0(C1390k.m3071d(), c5155q, m13360c);
                                ArrayList arrayList13 = arrayList12;
                                c4148g2 = c4148g;
                                EpisodeItem episodeItem6 = episodeItem;
                                ArrayList arrayList14 = arrayList3;
                                AbstractC7585p.m13184c(str7, null, AbstractC6079e.f24408c, null, C1029i.f3679a, c5155q, 1573296, 4024);
                                AbstractC0254s.m583a(AbstractC6065a.m10175a(AbstractC6079e.f24408c, C2792A.m5114t(new C0911j[]{AbstractC5779a.m9579W(Float.valueOf(0.0f), C10548x.m17059a(C10548x.m17061c(0.93f, j8))), AbstractC5779a.m9579W(Float.valueOf(0.52f), C10548x.m17059a(C10548x.m17061c(0.72f, j8))), AbstractC5779a.m9579W(Float.valueOf(1.0f), C10548x.m17059a(C10548x.m17061c(0.38f, j8)))}, 0.0f, 0.0f, 14)), c5155q, 0);
                                AbstractC0254s.m583a(AbstractC6065a.m10175a(AbstractC6079e.f24408c, C2792A.m5119z(new C0911j[]{AbstractC5779a.m9579W(Float.valueOf(0.0f), C10548x.m17059a(C10548x.m17061c(0.46f, j8))), AbstractC5779a.m9579W(Float.valueOf(0.38f), C10548x.m17059a(C10548x.m17061c(0.3f, j8))), AbstractC5779a.m9579W(Float.valueOf(0.7f), C10548x.m17059a(C10548x.m17061c(0.42f, j8))), AbstractC5779a.m9579W(Float.valueOf(1.0f), C10548x.m17059a(C10548x.m17061c(0.55f, j8)))}, 0.0f, 0.0f, 14)), c5155q, 0);
                                InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC6079e.f24408c, 0.0f, 62, 0.0f, 12, 5);
                                C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
                                int m8555J2 = AbstractC5157r.m8555J(c5155q);
                                InterfaceC5142j0 m8483A2 = c5155q.m8483A();
                                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10201l);
                                C1388j m3068a2 = C1390k.m3068a();
                                if (!AbstractC0165m.m385H(c5155q.m8545z())) {
                                    AbstractC5157r.m8558M();
                                    throw r37;
                                }
                                c5155q.m8513c0();
                                if (c5155q.m8486D()) {
                                    c5155q.m8532m(m3068a2);
                                } else {
                                    c5155q.m8531l0();
                                }
                                AbstractC5157r.m8579d0(C1390k.m3070c(), c5155q, m591a);
                                AbstractC5157r.m8579d0(C1390k.m3072e(), c5155q, m8483A2);
                                C1386i m3069b2 = C1390k.m3069b();
                                if (c5155q.m8486D() || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(m8555J2))) {
                                    AbstractC10303E.m16437A(m8555J2, c5155q, m8555J2, m3069b2);
                                }
                                AbstractC5157r.m8579d0(C1390k.m3071d(), c5155q, m13360c2);
                                if (1.0f <= 0.0d) {
                                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero");
                                }
                                LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, false);
                                String str9 = c4148g2.f15389j;
                                EpisodeItem episodeItem7 = !m6374O ? episodeItem5 : r37;
                                if (list5.isEmpty() && c0799b == null) {
                                    i15 = m6301E;
                                    z9 = false;
                                } else {
                                    i15 = m6301E;
                                    z9 = true;
                                }
                                boolean z11 = c4115u02.f15183o;
                                EnumC2941u m7274c3 = m7274c(interfaceC5122Z3);
                                if (((EnumC4110S1) interfaceC5122Z7.getValue()) != EnumC4110S1.f15155n || m6374O || list5.size() <= 1) {
                                    m7274c3 = r37;
                                }
                                c5155q.m8506Y(5004770);
                                InterfaceC5122Z interfaceC5122Z9 = interfaceC5122Z3;
                                boolean m8520g5 = c5155q.m8520g(interfaceC5122Z9);
                                Object m8497O15 = c5155q.m8497O();
                                if (m8520g5 || m8497O15 == obj4) {
                                    m8497O15 = new C3880e2(17, interfaceC5122Z9);
                                    c5155q.m8525i0(m8497O15);
                                }
                                InterfaceC5040a interfaceC5040a4 = (InterfaceC5040a) m8497O15;
                                c5155q.m8539t();
                                InterfaceC5040a interfaceC5040a5 = (InterfaceC5040a) c4115u02.f15187s;
                                if (list17.isEmpty()) {
                                    i16 = i19;
                                    interfaceC5040a2 = r37;
                                } else {
                                    interfaceC5040a2 = interfaceC5040a5;
                                    i16 = i19;
                                }
                                int i28 = Media.$stable << 3;
                                C0798A c0798a = C0799B.Companion;
                                int i29 = i18 << 15;
                                C0799B c0799b3 = c0799b;
                                InterfaceC5122Z interfaceC5122Z10 = interfaceC5122Z2;
                                int i30 = 18;
                                EpisodeItem episodeItem8 = episodeItem7;
                                int i31 = i15;
                                m7277f(layoutWeightElement, media3, str9, episodeItem8, m6374O, c0799b3, z8, str, z9, interfaceC5040a3, interfaceC5042c2, z11, m7274c3, interfaceC5040a4, interfaceC5040a2, c10257p, c10257p2, interfaceC5040a, c5155q, i28 | 262144 | (i29 & 3670016) | (i29 & 29360128), ((i18 >> 18) & 14) | 1769472 | ((i16 << 21) & 29360128));
                                EnumC4110S1 enumC4110S1 = (EnumC4110S1) interfaceC5122Z7.getValue();
                                C3208b c3208b = EnumC4110S1.f15158q;
                                ArrayList arrayList15 = new ArrayList();
                                Iterator it15 = c3208b.iterator();
                                while (true) {
                                    C1134c c1134c2 = (C1134c) it15;
                                    if (c1134c2.hasNext()) {
                                        Object next3 = c1134c2.next();
                                        int ordinal2 = ((EnumC4110S1) next3).ordinal();
                                        if (ordinal2 == 0) {
                                            if (m6374O) {
                                            }
                                            arrayList15.add(next3);
                                        } else {
                                            if (ordinal2 != 1) {
                                                throw new C0907f();
                                            }
                                            if (arrayList2.isEmpty() && arrayList.isEmpty()) {
                                            }
                                            arrayList15.add(next3);
                                        }
                                    } else {
                                        c5155q.m8506Y(5004770);
                                        boolean m8520g6 = c5155q.m8520g(interfaceC5122Z7);
                                        Object m8497O16 = c5155q.m8497O();
                                        if (m8520g6 || m8497O16 == obj4) {
                                            m8497O16 = new C3010F(i30, interfaceC5122Z7);
                                            c5155q.m8525i0(m8497O16);
                                        }
                                        InterfaceC5042c interfaceC5042c6 = (InterfaceC5042c) m8497O16;
                                        c5155q.m8539t();
                                        List m7334c = (((EnumC4110S1) interfaceC5122Z7.getValue()) != EnumC4110S1.f15155n || m6374O) ? list12 : c4148g2.m7334c();
                                        Map m7333b = c4148g2.m7333b();
                                        int m7336e5 = c4148g2.m7336e();
                                        if (((EnumC4110S1) interfaceC5122Z7.getValue()) != EnumC4110S1.f15156o || arrayList14.size() <= 2) {
                                            arrayList14 = r37;
                                        }
                                        List list18 = arrayList14 == null ? list12 : arrayList14;
                                        c5155q.m8506Y(5004770);
                                        InterfaceC5122Z interfaceC5122Z11 = interfaceC5122Z;
                                        boolean m8520g7 = c5155q.m8520g(interfaceC5122Z11);
                                        Object m8497O17 = c5155q.m8497O();
                                        if (m8520g7 || m8497O17 == obj4) {
                                            m8497O17 = new C3010F(19, interfaceC5122Z11);
                                            c5155q.m8525i0(m8497O17);
                                        }
                                        c5155q.m8539t();
                                        m7278g(enumC4110S1, arrayList15, interfaceC5042c6, c3699w, m7334c, m7333b, m7336e5, interfaceC5042c3, c3699w2, list18, enumC4098O03, (InterfaceC5042c) m8497O17, c5155q, (i18 & 29360128) | 100666368);
                                        int ordinal3 = ((EnumC4110S1) interfaceC5122Z7.getValue()).ordinal();
                                        if (ordinal3 == 0) {
                                            c5155q.m8506Y(756159279);
                                            int size8 = list5.size();
                                            List list19 = list7;
                                            ArrayList arrayList16 = new ArrayList(AbstractC1149r.m2354q0(list19, 10));
                                            Iterator it16 = list19.iterator();
                                            while (it16.hasNext()) {
                                                arrayList16.add(((C3934p1) it16.next()).f14393a);
                                            }
                                            String m7275d = m7275d(interfaceC5122Z10);
                                            boolean booleanValue = ((Boolean) interfaceC5122Z6.getValue()).booleanValue();
                                            boolean z12 = c4148g2.f15388i;
                                            c5155q.m8506Y(-1633490746);
                                            boolean m8520g8 = c5155q.m8520g(interfaceC5122Z10) | c5155q.m8520g(c5130d0);
                                            Object m8497O18 = c5155q.m8497O();
                                            if (m8520g8 || m8497O18 == obj4) {
                                                m8497O18 = new C4156i1(interfaceC5122Z10, c5130d0, 0);
                                                c5155q.m8525i0(m8497O18);
                                            }
                                            InterfaceC5042c interfaceC5042c7 = (InterfaceC5042c) m8497O18;
                                            boolean m7238x = AbstractC4069E1.m7238x(c5155q, 5004770, interfaceC5122Z10);
                                            Object m8497O19 = c5155q.m8497O();
                                            if (m7238x || m8497O19 == obj4) {
                                                m8497O19 = new C3010F(20, interfaceC5122Z10);
                                                c5155q.m8525i0(m8497O19);
                                            }
                                            InterfaceC5042c interfaceC5042c8 = (InterfaceC5042c) m8497O19;
                                            boolean m7238x2 = AbstractC4069E1.m7238x(c5155q, 5004770, interfaceC5122Z6);
                                            Object m8497O20 = c5155q.m8497O();
                                            if (m7238x2 || m8497O20 == obj4) {
                                                m8497O20 = new C3010F(21, interfaceC5122Z6);
                                                c5155q.m8525i0(m8497O20);
                                            }
                                            InterfaceC5042c interfaceC5042c9 = (InterfaceC5042c) m8497O20;
                                            boolean m7238x3 = AbstractC4069E1.m7238x(c5155q, 5004770, interfaceC5122Z4);
                                            Object m8497O21 = c5155q.m8497O();
                                            if (m7238x3 || m8497O21 == obj4) {
                                                m8497O21 = new C3010F(22, interfaceC5122Z4);
                                                c5155q.m8525i0(m8497O21);
                                            }
                                            InterfaceC5042c interfaceC5042c10 = (InterfaceC5042c) m8497O21;
                                            c5155q.m8539t();
                                            String pipeId2 = episodeItem6 != null ? episodeItem6.getPipeId() : r37;
                                            String pipeId3 = episodeItem2 != null ? episodeItem2.getPipeId() : r37;
                                            ArrayList m7334c2 = c4148g2.m7334c();
                                            Map m7333b2 = c4148g2.m7333b();
                                            int m7336e6 = c4148g2.m7336e();
                                            boolean z13 = m7274c(interfaceC5122Z9) == EnumC2941u.f10624p;
                                            int i32 = Media.$stable << 6;
                                            C0798A c0798a2 = C0799B.Companion;
                                            m7281j(list16, size8, media3, arrayList16, i31, m7275d, booleanValue, m7016c0, c0799b3, z12, interfaceC5042c7, interfaceC5042c8, interfaceC5042c9, interfaceC5042c10, interfaceC5042c5, interfaceC5042c4, pipeId2, pipeId3, c3699w, m7334c2, m7333b2, m7336e6, interfaceC5042c3, c3699w2, episodeItem4, z13, c5155q, i32 | 134217728, ((i18 >> 15) & 896) | 3072);
                                            c5155q.m8539t();
                                        } else {
                                            if (ordinal3 != 1) {
                                                c5155q.m8506Y(756158332);
                                                c5155q.m8539t();
                                                throw new C0907f();
                                            }
                                            c5155q.m8506Y(756207856);
                                            if (enumC4098O03 == EnumC4098O0.f15028o) {
                                                HashSet hashSet3 = new HashSet();
                                                ArrayList arrayList17 = new ArrayList();
                                                int size9 = arrayList13.size();
                                                int i33 = 0;
                                                while (i33 < size9) {
                                                    ArrayList arrayList18 = arrayList13;
                                                    Object obj12 = arrayList18.get(i33);
                                                    i33++;
                                                    if (hashSet3.add(((C4116U1) obj12).f15189b)) {
                                                        arrayList17.add(obj12);
                                                    }
                                                    arrayList13 = arrayList18;
                                                }
                                                arrayList4 = arrayList13;
                                                if (arrayList17.size() > 1) {
                                                    z10 = true;
                                                    m7285n(arrayList4, z10, enumC4098O03, interfaceC5042c, c5155q, (i18 >> 6) & 7168);
                                                    c5155q.m8539t();
                                                }
                                            } else {
                                                arrayList4 = arrayList13;
                                            }
                                            z10 = false;
                                            m7285n(arrayList4, z10, enumC4098O03, interfaceC5042c, c5155q, (i18 >> 6) & 7168);
                                            c5155q.m8539t();
                                        }
                                        c5155q.m8538s();
                                        c5155q.m8538s();
                                    }
                                }
                            }
                            episodeItem5 = null;
                            C2880c2 c2880c222 = C2880c2.f10210a;
                            m8606z = AbstractC5157r.m8606z(C2880c2.f10145N, c5155q);
                            bannerImage = m7335d.getBannerImage();
                            if (bannerImage == null) {
                            }
                            String m7016c02 = AbstractC3780G1.m7016c0(bannerImage, list8);
                            if (episodeItem5 != null) {
                                if (((Boolean) m8606z.getValue()).booleanValue()) {
                                }
                                if (image != null) {
                                }
                            }
                            c5155q.m8506Y(1849434622);
                            m8497O10 = c5155q.m8497O();
                            if (m8497O10 == obj4) {
                            }
                            C10257p c10257p22 = (C10257p) m8497O10;
                            m413y = AbstractC0165m.m413y(1849434622, c5155q);
                            if (m413y == obj4) {
                            }
                            C3699w c3699w3 = (C3699w) m413y;
                            m413y2 = AbstractC0165m.m413y(1849434622, c5155q);
                            if (m413y2 == obj4) {
                            }
                            C3699w c3699w22 = (C3699w) m413y2;
                            c5155q.m8539t();
                            c5155q.m8506Y(-1224400529);
                            m8524i = c5155q.m8524i(c4148g) | c5155q.m8524i(c0799b2) | c5155q.m8524i(m7335d) | c5155q.m8524i(list8);
                            Object m8497O142 = c5155q.m8497O();
                            if (m8524i) {
                            }
                            list4 = list13;
                            i10 = 16384;
                            r37 = 0;
                            c2657w = new C2657w(c4148g, c0799b2, m7335d, list8, 4);
                            media = m7335d;
                            c5155q.m8525i0(c2657w);
                            InterfaceC5042c interfaceC5042c42 = (InterfaceC5042c) c2657w;
                            c5155q.m8539t();
                            c5155q.m8506Y(-1633490746);
                            int i222 = i18 & 57344;
                            m8524i2 = (i222 == i10) | c5155q.m8524i(c4148g);
                            m8497O11 = c5155q.m8497O();
                            if (!m8524i2) {
                            }
                            m8497O11 = new C0163k(interfaceC5046g, 19, c4148g);
                            c5155q.m8525i0(m8497O11);
                            InterfaceC5042c interfaceC5042c52 = (InterfaceC5042c) m8497O11;
                            c5155q.m8539t();
                            c5155q.m8506Y(-1224400529);
                            m8524i3 = c5155q.m8524i(c0799b2) | (i222 == i10) | c5155q.m8524i(c4148g) | c5155q.m8524i(list8);
                            m8497O12 = c5155q.m8497O();
                            if (m8524i3) {
                            }
                            C4066D1 c4066d12 = new C4066D1(c0799b2, interfaceC5046g, c4148g, list8, 0);
                            c0799b = c0799b2;
                            list5 = list8;
                            c5155q.m8525i0(c4066d12);
                            m8497O12 = c4066d12;
                            InterfaceC5040a interfaceC5040a32 = (InterfaceC5040a) m8497O12;
                            c5155q.m8539t();
                            if (m6374O) {
                            }
                            Object obj52 = c4148g.m7333b().get(Integer.valueOf(c4148g.m7336e()));
                            if (c4148g.m7334c().size() <= 1) {
                            }
                            String str62 = (String) obj52;
                            list7 = list3;
                            C3934p1 c3934p122 = (C3934p1) AbstractC1147p.m2302N0(m6301E, list7);
                            if (c3934p122 != null) {
                            }
                            if (list7.size() > 1) {
                            }
                            str4 = r37;
                            List list162 = list6;
                            Media media32 = media;
                            String str72 = bannerImage;
                            C4115U0 m7152C2 = AbstractC4002a.m7152C(c4148g, media32, m6470l0, AbstractC4112T0.m7291c(m6470l0.size(), str62, str4, m7275d(interfaceC5122Z2)), interfaceC5044e, c5155q, (i18 & 14) | 196608 | (Media.$stable << 3) | ((i18 >> 12) & 57344), 0);
                            List list172 = m6470l0;
                            ArrayList m7338g2 = c4148g.m7338g();
                            ArrayList arrayList62 = new ArrayList();
                            size = m7338g2.size();
                            i11 = 0;
                            while (i11 < size) {
                            }
                            HashSet hashSet4 = new HashSet();
                            size2 = arrayList62.size();
                            i12 = 0;
                            while (i12 < size2) {
                            }
                            ArrayList m7337f2 = c4148g.m7337f();
                            arrayList = new ArrayList();
                            size3 = m7337f2.size();
                            i13 = 0;
                            while (i13 < size3) {
                            }
                            C4115U0 c4115u022 = m7152C2;
                            C3208b m7271a2 = EnumC4098O0.m7271a();
                            ArrayList arrayList82 = new ArrayList();
                            it = m7271a2.iterator();
                            while (true) {
                                c1134c = (C1134c) it;
                                if (!c1134c.hasNext()) {
                                }
                                it = it3;
                            }
                            if (arrayList82.contains((EnumC4098O0) interfaceC5122Z.getValue())) {
                            }
                            C1326d m7859A2 = AbstractC4759u.m7859A();
                            if (enumC4098O0 != EnumC4098O0.f15029p) {
                            }
                            if (enumC4098O0 != EnumC4098O0.f15028o) {
                            }
                            i14 = 0;
                            while (i14 < size4) {
                            }
                            EnumC4098O0 enumC4098O032 = enumC4098O0;
                            C1326d m7898t2 = AbstractC4759u.m7898t(m7859A2);
                            HashSet hashSet22 = new HashSet();
                            ArrayList arrayList122 = new ArrayList();
                            it2 = m7898t2.iterator();
                            while (true) {
                                c1325c = (C1325c) it2;
                                if (!c1325c.hasNext()) {
                                }
                            }
                            long j82 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16781n;
                            m10176b = AbstractC6065a.m10176b(AbstractC6079e.f24408c, j82, AbstractC10513V.f44630a);
                            InterfaceC0997J m587e2 = AbstractC0254s.m587e(C7723b.f31599m, false);
                            int m8555J3 = AbstractC5157r.m8555J(c5155q);
                            InterfaceC5142j0 m8483A3 = c5155q.m8483A();
                            InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, m10176b);
                            InterfaceC1392l.f4899d.getClass();
                            C1388j m3068a3 = C1390k.m3068a();
                            if (!AbstractC0165m.m385H(c5155q.m8545z())) {
                            }
                        }
                    }
                    interfaceC5122Z3 = m8606z2;
                    list3 = list10;
                    episodeItem4 = null;
                    int m7336e42 = c4148g.m7336e();
                    c5155q.m8506Y(5004770);
                    m8516e6 = c5155q.m8516e(m7336e42);
                    m8497O8 = c5155q.m8497O();
                    if (!m8516e6) {
                    }
                    m8497O8 = AbstractC5157r.m8564S(null, C5112U.f20651r);
                    c5155q.m8525i0(m8497O8);
                    interfaceC5122Z4 = (InterfaceC5122Z) m8497O8;
                    c5155q.m8539t();
                    if (episodeItem == null) {
                    }
                    c5155q.m8506Y(-1746271574);
                    m8520g3 = c5155q.m8520g(episodeItem) | c5155q.m8520g(interfaceC5122Z4) | ((i19 & 14) != 4);
                    m8497O9 = c5155q.m8497O();
                    if (!m8520g3) {
                    }
                    m8497O9 = new C4075G1(episodeItem, interfaceC5040a, interfaceC5122Z4, null);
                    c5155q.m8525i0(m8497O9);
                    c5155q.m8539t();
                    AbstractC5157r.m8584g((InterfaceC5044e) m8497O9, c5155q, pipeId);
                    str3 = (String) interfaceC5122Z4.getValue();
                    if (str3 != null) {
                    }
                    episodeItem5 = null;
                    C2880c2 c2880c2222 = C2880c2.f10210a;
                    m8606z = AbstractC5157r.m8606z(C2880c2.f10145N, c5155q);
                    bannerImage = m7335d.getBannerImage();
                    if (bannerImage == null) {
                    }
                    String m7016c022 = AbstractC3780G1.m7016c0(bannerImage, list8);
                    if (episodeItem5 != null) {
                    }
                    c5155q.m8506Y(1849434622);
                    m8497O10 = c5155q.m8497O();
                    if (m8497O10 == obj4) {
                    }
                    C10257p c10257p222 = (C10257p) m8497O10;
                    m413y = AbstractC0165m.m413y(1849434622, c5155q);
                    if (m413y == obj4) {
                    }
                    C3699w c3699w32 = (C3699w) m413y;
                    m413y2 = AbstractC0165m.m413y(1849434622, c5155q);
                    if (m413y2 == obj4) {
                    }
                    C3699w c3699w222 = (C3699w) m413y2;
                    c5155q.m8539t();
                    c5155q.m8506Y(-1224400529);
                    m8524i = c5155q.m8524i(c4148g) | c5155q.m8524i(c0799b2) | c5155q.m8524i(m7335d) | c5155q.m8524i(list8);
                    Object m8497O1422 = c5155q.m8497O();
                    if (m8524i) {
                    }
                    list4 = list13;
                    i10 = 16384;
                    r37 = 0;
                    c2657w = new C2657w(c4148g, c0799b2, m7335d, list8, 4);
                    media = m7335d;
                    c5155q.m8525i0(c2657w);
                    InterfaceC5042c interfaceC5042c422 = (InterfaceC5042c) c2657w;
                    c5155q.m8539t();
                    c5155q.m8506Y(-1633490746);
                    int i2222 = i18 & 57344;
                    m8524i2 = (i2222 == i10) | c5155q.m8524i(c4148g);
                    m8497O11 = c5155q.m8497O();
                    if (!m8524i2) {
                    }
                    m8497O11 = new C0163k(interfaceC5046g, 19, c4148g);
                    c5155q.m8525i0(m8497O11);
                    InterfaceC5042c interfaceC5042c522 = (InterfaceC5042c) m8497O11;
                    c5155q.m8539t();
                    c5155q.m8506Y(-1224400529);
                    m8524i3 = c5155q.m8524i(c0799b2) | (i2222 == i10) | c5155q.m8524i(c4148g) | c5155q.m8524i(list8);
                    m8497O12 = c5155q.m8497O();
                    if (m8524i3) {
                    }
                    C4066D1 c4066d122 = new C4066D1(c0799b2, interfaceC5046g, c4148g, list8, 0);
                    c0799b = c0799b2;
                    list5 = list8;
                    c5155q.m8525i0(c4066d122);
                    m8497O12 = c4066d122;
                    InterfaceC5040a interfaceC5040a322 = (InterfaceC5040a) m8497O12;
                    c5155q.m8539t();
                    if (m6374O) {
                    }
                    Object obj522 = c4148g.m7333b().get(Integer.valueOf(c4148g.m7336e()));
                    if (c4148g.m7334c().size() <= 1) {
                    }
                    String str622 = (String) obj522;
                    list7 = list3;
                    C3934p1 c3934p1222 = (C3934p1) AbstractC1147p.m2302N0(m6301E, list7);
                    if (c3934p1222 != null) {
                    }
                    if (list7.size() > 1) {
                    }
                    str4 = r37;
                    List list1622 = list6;
                    Media media322 = media;
                    String str722 = bannerImage;
                    C4115U0 m7152C22 = AbstractC4002a.m7152C(c4148g, media322, m6470l0, AbstractC4112T0.m7291c(m6470l0.size(), str622, str4, m7275d(interfaceC5122Z2)), interfaceC5044e, c5155q, (i18 & 14) | 196608 | (Media.$stable << 3) | ((i18 >> 12) & 57344), 0);
                    List list1722 = m6470l0;
                    ArrayList m7338g22 = c4148g.m7338g();
                    ArrayList arrayList622 = new ArrayList();
                    size = m7338g22.size();
                    i11 = 0;
                    while (i11 < size) {
                    }
                    HashSet hashSet42 = new HashSet();
                    size2 = arrayList622.size();
                    i12 = 0;
                    while (i12 < size2) {
                    }
                    ArrayList m7337f22 = c4148g.m7337f();
                    arrayList = new ArrayList();
                    size3 = m7337f22.size();
                    i13 = 0;
                    while (i13 < size3) {
                    }
                    C4115U0 c4115u0222 = m7152C22;
                    C3208b m7271a22 = EnumC4098O0.m7271a();
                    ArrayList arrayList822 = new ArrayList();
                    it = m7271a22.iterator();
                    while (true) {
                        c1134c = (C1134c) it;
                        if (!c1134c.hasNext()) {
                        }
                        it = it3;
                    }
                    if (arrayList822.contains((EnumC4098O0) interfaceC5122Z.getValue())) {
                    }
                    C1326d m7859A22 = AbstractC4759u.m7859A();
                    if (enumC4098O0 != EnumC4098O0.f15029p) {
                    }
                    if (enumC4098O0 != EnumC4098O0.f15028o) {
                    }
                    i14 = 0;
                    while (i14 < size4) {
                    }
                    EnumC4098O0 enumC4098O0322 = enumC4098O0;
                    C1326d m7898t22 = AbstractC4759u.m7898t(m7859A22);
                    HashSet hashSet222 = new HashSet();
                    ArrayList arrayList1222 = new ArrayList();
                    it2 = m7898t22.iterator();
                    while (true) {
                        c1325c = (C1325c) it2;
                        if (!c1325c.hasNext()) {
                        }
                    }
                    long j822 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16781n;
                    m10176b = AbstractC6065a.m10176b(AbstractC6079e.f24408c, j822, AbstractC10513V.f44630a);
                    InterfaceC0997J m587e22 = AbstractC0254s.m587e(C7723b.f31599m, false);
                    int m8555J32 = AbstractC5157r.m8555J(c5155q);
                    InterfaceC5142j0 m8483A32 = c5155q.m8483A();
                    InterfaceC7738q m13360c32 = AbstractC7739r.m13360c(c5155q, m10176b);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j m3068a32 = C1390k.m3068a();
                    if (!AbstractC0165m.m385H(c5155q.m8545z())) {
                    }
                } else {
                    interfaceC5122Z = interfaceC5122Z8;
                }
                list2 = list12;
                c5155q.m8506Y(-1633490746);
                m8520g2 = c5155q.m8520g(m7335d) | c5155q.m8520g(list8);
                List list132 = list2;
                m8497O7 = c5155q.m8497O();
                if (m8520g2) {
                }
                nextAiringEpisode = m7335d.getNextAiringEpisode();
                if (nextAiringEpisode != null) {
                    int intValue2 = episode.intValue();
                    airingAt = nextAiringEpisode.getAiringAt();
                    if (airingAt != null) {
                    }
                }
                interfaceC5122Z2 = interfaceC5122Z5;
                m8497O7 = null;
                c5155q.m8525i0(m8497O7);
                episodeItem3 = (EpisodeItem) m8497O7;
                c5155q.m8539t();
                if (episodeItem3 != null) {
                }
                interfaceC5122Z3 = m8606z2;
                list3 = list10;
                episodeItem4 = null;
                int m7336e422 = c4148g.m7336e();
                c5155q.m8506Y(5004770);
                m8516e6 = c5155q.m8516e(m7336e422);
                m8497O8 = c5155q.m8497O();
                if (!m8516e6) {
                }
                m8497O8 = AbstractC5157r.m8564S(null, C5112U.f20651r);
                c5155q.m8525i0(m8497O8);
                interfaceC5122Z4 = (InterfaceC5122Z) m8497O8;
                c5155q.m8539t();
                if (episodeItem == null) {
                }
                c5155q.m8506Y(-1746271574);
                m8520g3 = c5155q.m8520g(episodeItem) | c5155q.m8520g(interfaceC5122Z4) | ((i19 & 14) != 4);
                m8497O9 = c5155q.m8497O();
                if (!m8520g3) {
                }
                m8497O9 = new C4075G1(episodeItem, interfaceC5040a, interfaceC5122Z4, null);
                c5155q.m8525i0(m8497O9);
                c5155q.m8539t();
                AbstractC5157r.m8584g((InterfaceC5044e) m8497O9, c5155q, pipeId);
                str3 = (String) interfaceC5122Z4.getValue();
                if (str3 != null) {
                }
                episodeItem5 = null;
                C2880c2 c2880c22222 = C2880c2.f10210a;
                m8606z = AbstractC5157r.m8606z(C2880c2.f10145N, c5155q);
                bannerImage = m7335d.getBannerImage();
                if (bannerImage == null) {
                }
                String m7016c0222 = AbstractC3780G1.m7016c0(bannerImage, list8);
                if (episodeItem5 != null) {
                }
                c5155q.m8506Y(1849434622);
                m8497O10 = c5155q.m8497O();
                if (m8497O10 == obj4) {
                }
                C10257p c10257p2222 = (C10257p) m8497O10;
                m413y = AbstractC0165m.m413y(1849434622, c5155q);
                if (m413y == obj4) {
                }
                C3699w c3699w322 = (C3699w) m413y;
                m413y2 = AbstractC0165m.m413y(1849434622, c5155q);
                if (m413y2 == obj4) {
                }
                C3699w c3699w2222 = (C3699w) m413y2;
                c5155q.m8539t();
                c5155q.m8506Y(-1224400529);
                m8524i = c5155q.m8524i(c4148g) | c5155q.m8524i(c0799b2) | c5155q.m8524i(m7335d) | c5155q.m8524i(list8);
                Object m8497O14222 = c5155q.m8497O();
                if (m8524i) {
                }
                list4 = list132;
                i10 = 16384;
                r37 = 0;
                c2657w = new C2657w(c4148g, c0799b2, m7335d, list8, 4);
                media = m7335d;
                c5155q.m8525i0(c2657w);
                InterfaceC5042c interfaceC5042c4222 = (InterfaceC5042c) c2657w;
                c5155q.m8539t();
                c5155q.m8506Y(-1633490746);
                int i22222 = i18 & 57344;
                m8524i2 = (i22222 == i10) | c5155q.m8524i(c4148g);
                m8497O11 = c5155q.m8497O();
                if (!m8524i2) {
                }
                m8497O11 = new C0163k(interfaceC5046g, 19, c4148g);
                c5155q.m8525i0(m8497O11);
                InterfaceC5042c interfaceC5042c5222 = (InterfaceC5042c) m8497O11;
                c5155q.m8539t();
                c5155q.m8506Y(-1224400529);
                m8524i3 = c5155q.m8524i(c0799b2) | (i22222 == i10) | c5155q.m8524i(c4148g) | c5155q.m8524i(list8);
                m8497O12 = c5155q.m8497O();
                if (m8524i3) {
                }
                C4066D1 c4066d1222 = new C4066D1(c0799b2, interfaceC5046g, c4148g, list8, 0);
                c0799b = c0799b2;
                list5 = list8;
                c5155q.m8525i0(c4066d1222);
                m8497O12 = c4066d1222;
                InterfaceC5040a interfaceC5040a3222 = (InterfaceC5040a) m8497O12;
                c5155q.m8539t();
                if (m6374O) {
                }
                Object obj5222 = c4148g.m7333b().get(Integer.valueOf(c4148g.m7336e()));
                if (c4148g.m7334c().size() <= 1) {
                }
                String str6222 = (String) obj5222;
                list7 = list3;
                C3934p1 c3934p12222 = (C3934p1) AbstractC1147p.m2302N0(m6301E, list7);
                if (c3934p12222 != null) {
                }
                if (list7.size() > 1) {
                }
                str4 = r37;
                List list16222 = list6;
                Media media3222 = media;
                String str7222 = bannerImage;
                C4115U0 m7152C222 = AbstractC4002a.m7152C(c4148g, media3222, m6470l0, AbstractC4112T0.m7291c(m6470l0.size(), str6222, str4, m7275d(interfaceC5122Z2)), interfaceC5044e, c5155q, (i18 & 14) | 196608 | (Media.$stable << 3) | ((i18 >> 12) & 57344), 0);
                List list17222 = m6470l0;
                ArrayList m7338g222 = c4148g.m7338g();
                ArrayList arrayList6222 = new ArrayList();
                size = m7338g222.size();
                i11 = 0;
                while (i11 < size) {
                }
                HashSet hashSet422 = new HashSet();
                size2 = arrayList6222.size();
                i12 = 0;
                while (i12 < size2) {
                }
                ArrayList m7337f222 = c4148g.m7337f();
                arrayList = new ArrayList();
                size3 = m7337f222.size();
                i13 = 0;
                while (i13 < size3) {
                }
                C4115U0 c4115u02222 = m7152C222;
                C3208b m7271a222 = EnumC4098O0.m7271a();
                ArrayList arrayList8222 = new ArrayList();
                it = m7271a222.iterator();
                while (true) {
                    c1134c = (C1134c) it;
                    if (!c1134c.hasNext()) {
                    }
                    it = it3;
                }
                if (arrayList8222.contains((EnumC4098O0) interfaceC5122Z.getValue())) {
                }
                C1326d m7859A222 = AbstractC4759u.m7859A();
                if (enumC4098O0 != EnumC4098O0.f15029p) {
                }
                if (enumC4098O0 != EnumC4098O0.f15028o) {
                }
                i14 = 0;
                while (i14 < size4) {
                }
                EnumC4098O0 enumC4098O03222 = enumC4098O0;
                C1326d m7898t222 = AbstractC4759u.m7898t(m7859A222);
                HashSet hashSet2222 = new HashSet();
                ArrayList arrayList12222 = new ArrayList();
                it2 = m7898t222.iterator();
                while (true) {
                    c1325c = (C1325c) it2;
                    if (!c1325c.hasNext()) {
                    }
                }
                long j8222 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16781n;
                m10176b = AbstractC6065a.m10176b(AbstractC6079e.f24408c, j8222, AbstractC10513V.f44630a);
                InterfaceC0997J m587e222 = AbstractC0254s.m587e(C7723b.f31599m, false);
                int m8555J322 = AbstractC5157r.m8555J(c5155q);
                InterfaceC5142j0 m8483A322 = c5155q.m8483A();
                InterfaceC7738q m13360c322 = AbstractC7739r.m13360c(c5155q, m10176b);
                InterfaceC1392l.f4899d.getClass();
                C1388j m3068a322 = C1390k.m3068a();
                if (!AbstractC0165m.m385H(c5155q.m8545z())) {
                }
            }
        }
        episodeItem = null;
        if (c0799b2 == null) {
        }
        c5155q.m8506Y(-1746271574);
        m8520g = c5155q.m8520g(valueOf) | c5155q.m8520g(list8) | c5155q.m8520g(m7335d);
        m8497O = c5155q.m8497O();
        if (!m8520g) {
        }
        m8497O = AbstractC3489c.m6466j0(list8, c0799b2 == null ? Double.valueOf(c0799b2.f2864d) : null, new C3877e(1, m7335d));
        c5155q.m8525i0(m8497O);
        episodeItem2 = (EpisodeItem) m8497O;
        c5155q.m8539t();
        int m7336e7 = c4148g.m7336e();
        EnumC2941u m7274c22 = m7274c(m8606z2);
        c5155q.m8506Y(-1746271574);
        m8516e = c5155q.m8516e(m7274c22.ordinal()) | c5155q.m8516e(m7336e7) | c5155q.m8520g(arrayList5);
        m8497O2 = c5155q.m8497O();
        if (!m8516e) {
        }
        if (episodeItem != null) {
        }
        m6486w = AbstractC3489c.m6486w(list10, episodeItem2);
        m8497O2 = AbstractC5157r.m8562Q(m6486w);
        c5155q.m8525i0(m8497O2);
        C5130d0 c5130d02 = (C5130d0) m8497O2;
        c5155q.m8539t();
        int m6301E2 = AbstractC3487a.m6301E(c5130d02.m8389f(), 0, AbstractC3487a.m6297A(list10.size() - 1, 0));
        int m7336e22 = c4148g.m7336e();
        c5155q.m8506Y(-1633490746);
        m8516e2 = c5155q.m8516e(m7336e22) | c5155q.m8520g(arrayList5);
        m8497O3 = c5155q.m8497O();
        if (!m8516e2) {
        }
        m8497O3 = AbstractC5157r.m8564S("", C5112U.f20651r);
        c5155q.m8525i0(m8497O3);
        InterfaceC5122Z interfaceC5122Z52 = (InterfaceC5122Z) m8497O3;
        c5155q.m8539t();
        int m7336e32 = c4148g.m7336e();
        c5155q.m8506Y(5004770);
        m8516e3 = c5155q.m8516e(m7336e32);
        m8497O4 = c5155q.m8497O();
        if (!m8516e3) {
        }
        m8497O4 = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
        c5155q.m8525i0(m8497O4);
        InterfaceC5122Z interfaceC5122Z62 = (InterfaceC5122Z) m8497O4;
        c5155q.m8539t();
        Media media22 = c4148g.f15380a;
        int id3 = media22.getId();
        c5155q.m8506Y(5004770);
        m8516e4 = c5155q.m8516e(id3);
        m8497O5 = c5155q.m8497O();
        if (!m8516e4) {
        }
        m8497O5 = AbstractC5157r.m8564S(EnumC4110S1.f15155n, C5112U.f20651r);
        c5155q.m8525i0(m8497O5);
        InterfaceC5122Z interfaceC5122Z72 = (InterfaceC5122Z) m8497O5;
        c5155q.m8539t();
        int id22 = media22.getId();
        c5155q.m8506Y(5004770);
        m8516e5 = c5155q.m8516e(id22);
        m8497O6 = c5155q.m8497O();
        if (!m8516e5) {
        }
        m8497O6 = AbstractC5157r.m8564S(EnumC4098O0.f15028o, C5112U.f20651r);
        c5155q.m8525i0(m8497O6);
        InterfaceC5122Z interfaceC5122Z82 = (InterfaceC5122Z) m8497O6;
        c5155q.m8539t();
        List list122 = C1157z.f3959m;
        if (m6374O) {
        }
        list2 = list122;
        c5155q.m8506Y(-1633490746);
        m8520g2 = c5155q.m8520g(m7335d) | c5155q.m8520g(list8);
        List list1322 = list2;
        m8497O7 = c5155q.m8497O();
        if (m8520g2) {
        }
        nextAiringEpisode = m7335d.getNextAiringEpisode();
        if (nextAiringEpisode != null) {
        }
        interfaceC5122Z2 = interfaceC5122Z52;
        m8497O7 = null;
        c5155q.m8525i0(m8497O7);
        episodeItem3 = (EpisodeItem) m8497O7;
        c5155q.m8539t();
        if (episodeItem3 != null) {
        }
        interfaceC5122Z3 = m8606z2;
        list3 = list10;
        episodeItem4 = null;
        int m7336e4222 = c4148g.m7336e();
        c5155q.m8506Y(5004770);
        m8516e6 = c5155q.m8516e(m7336e4222);
        m8497O8 = c5155q.m8497O();
        if (!m8516e6) {
        }
        m8497O8 = AbstractC5157r.m8564S(null, C5112U.f20651r);
        c5155q.m8525i0(m8497O8);
        interfaceC5122Z4 = (InterfaceC5122Z) m8497O8;
        c5155q.m8539t();
        if (episodeItem == null) {
        }
        c5155q.m8506Y(-1746271574);
        m8520g3 = c5155q.m8520g(episodeItem) | c5155q.m8520g(interfaceC5122Z4) | ((i19 & 14) != 4);
        m8497O9 = c5155q.m8497O();
        if (!m8520g3) {
        }
        m8497O9 = new C4075G1(episodeItem, interfaceC5040a, interfaceC5122Z4, null);
        c5155q.m8525i0(m8497O9);
        c5155q.m8539t();
        AbstractC5157r.m8584g((InterfaceC5044e) m8497O9, c5155q, pipeId);
        str3 = (String) interfaceC5122Z4.getValue();
        if (str3 != null) {
        }
        episodeItem5 = null;
        C2880c2 c2880c222222 = C2880c2.f10210a;
        m8606z = AbstractC5157r.m8606z(C2880c2.f10145N, c5155q);
        bannerImage = m7335d.getBannerImage();
        if (bannerImage == null) {
        }
        String m7016c02222 = AbstractC3780G1.m7016c0(bannerImage, list8);
        if (episodeItem5 != null) {
        }
        c5155q.m8506Y(1849434622);
        m8497O10 = c5155q.m8497O();
        if (m8497O10 == obj4) {
        }
        C10257p c10257p22222 = (C10257p) m8497O10;
        m413y = AbstractC0165m.m413y(1849434622, c5155q);
        if (m413y == obj4) {
        }
        C3699w c3699w3222 = (C3699w) m413y;
        m413y2 = AbstractC0165m.m413y(1849434622, c5155q);
        if (m413y2 == obj4) {
        }
        C3699w c3699w22222 = (C3699w) m413y2;
        c5155q.m8539t();
        c5155q.m8506Y(-1224400529);
        m8524i = c5155q.m8524i(c4148g) | c5155q.m8524i(c0799b2) | c5155q.m8524i(m7335d) | c5155q.m8524i(list8);
        Object m8497O142222 = c5155q.m8497O();
        if (m8524i) {
        }
        list4 = list1322;
        i10 = 16384;
        r37 = 0;
        c2657w = new C2657w(c4148g, c0799b2, m7335d, list8, 4);
        media = m7335d;
        c5155q.m8525i0(c2657w);
        InterfaceC5042c interfaceC5042c42222 = (InterfaceC5042c) c2657w;
        c5155q.m8539t();
        c5155q.m8506Y(-1633490746);
        int i222222 = i18 & 57344;
        m8524i2 = (i222222 == i10) | c5155q.m8524i(c4148g);
        m8497O11 = c5155q.m8497O();
        if (!m8524i2) {
        }
        m8497O11 = new C0163k(interfaceC5046g, 19, c4148g);
        c5155q.m8525i0(m8497O11);
        InterfaceC5042c interfaceC5042c52222 = (InterfaceC5042c) m8497O11;
        c5155q.m8539t();
        c5155q.m8506Y(-1224400529);
        m8524i3 = c5155q.m8524i(c0799b2) | (i222222 == i10) | c5155q.m8524i(c4148g) | c5155q.m8524i(list8);
        m8497O12 = c5155q.m8497O();
        if (m8524i3) {
        }
        C4066D1 c4066d12222 = new C4066D1(c0799b2, interfaceC5046g, c4148g, list8, 0);
        c0799b = c0799b2;
        list5 = list8;
        c5155q.m8525i0(c4066d12222);
        m8497O12 = c4066d12222;
        InterfaceC5040a interfaceC5040a32222 = (InterfaceC5040a) m8497O12;
        c5155q.m8539t();
        if (m6374O) {
        }
        Object obj52222 = c4148g.m7333b().get(Integer.valueOf(c4148g.m7336e()));
        if (c4148g.m7334c().size() <= 1) {
        }
        String str62222 = (String) obj52222;
        list7 = list3;
        C3934p1 c3934p122222 = (C3934p1) AbstractC1147p.m2302N0(m6301E2, list7);
        if (c3934p122222 != null) {
        }
        if (list7.size() > 1) {
        }
        str4 = r37;
        List list162222 = list6;
        Media media32222 = media;
        String str72222 = bannerImage;
        C4115U0 m7152C2222 = AbstractC4002a.m7152C(c4148g, media32222, m6470l0, AbstractC4112T0.m7291c(m6470l0.size(), str62222, str4, m7275d(interfaceC5122Z2)), interfaceC5044e, c5155q, (i18 & 14) | 196608 | (Media.$stable << 3) | ((i18 >> 12) & 57344), 0);
        List list172222 = m6470l0;
        ArrayList m7338g2222 = c4148g.m7338g();
        ArrayList arrayList62222 = new ArrayList();
        size = m7338g2222.size();
        i11 = 0;
        while (i11 < size) {
        }
        HashSet hashSet4222 = new HashSet();
        size2 = arrayList62222.size();
        i12 = 0;
        while (i12 < size2) {
        }
        ArrayList m7337f2222 = c4148g.m7337f();
        arrayList = new ArrayList();
        size3 = m7337f2222.size();
        i13 = 0;
        while (i13 < size3) {
        }
        C4115U0 c4115u022222 = m7152C2222;
        C3208b m7271a2222 = EnumC4098O0.m7271a();
        ArrayList arrayList82222 = new ArrayList();
        it = m7271a2222.iterator();
        while (true) {
            c1134c = (C1134c) it;
            if (!c1134c.hasNext()) {
            }
            it = it3;
        }
        if (arrayList82222.contains((EnumC4098O0) interfaceC5122Z.getValue())) {
        }
        C1326d m7859A2222 = AbstractC4759u.m7859A();
        if (enumC4098O0 != EnumC4098O0.f15029p) {
        }
        if (enumC4098O0 != EnumC4098O0.f15028o) {
        }
        i14 = 0;
        while (i14 < size4) {
        }
        EnumC4098O0 enumC4098O032222 = enumC4098O0;
        C1326d m7898t2222 = AbstractC4759u.m7898t(m7859A2222);
        HashSet hashSet22222 = new HashSet();
        ArrayList arrayList122222 = new ArrayList();
        it2 = m7898t2222.iterator();
        while (true) {
            c1325c = (C1325c) it2;
            if (!c1325c.hasNext()) {
            }
        }
        long j82222 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16781n;
        m10176b = AbstractC6065a.m10176b(AbstractC6079e.f24408c, j82222, AbstractC10513V.f44630a);
        InterfaceC0997J m587e2222 = AbstractC0254s.m587e(C7723b.f31599m, false);
        int m8555J3222 = AbstractC5157r.m8555J(c5155q);
        InterfaceC5142j0 m8483A3222 = c5155q.m8483A();
        InterfaceC7738q m13360c3222 = AbstractC7739r.m13360c(c5155q, m10176b);
        InterfaceC1392l.f4899d.getClass();
        C1388j m3068a3222 = C1390k.m3068a();
        if (!AbstractC0165m.m385H(c5155q.m8545z())) {
        }
    }

    /* renamed from: c */
    public static final EnumC2941u m7274c(InterfaceC5122Z interfaceC5122Z) {
        return (EnumC2941u) interfaceC5122Z.getValue();
    }

    /* renamed from: d */
    public static final String m7275d(InterfaceC5122Z interfaceC5122Z) {
        return (String) interfaceC5122Z.getValue();
    }

    /* renamed from: e */
    public static final void m7276e(int i8, int i9, InterfaceC5040a interfaceC5040a, C5155q c5155q, InterfaceC7738q interfaceC7738q, String str, boolean z8, boolean z9) {
        int i10;
        int i11;
        boolean z10;
        int i12;
        InterfaceC7738q interfaceC7738q2;
        boolean z11;
        c5155q.m8509a0(1384258166);
        if ((i8 & 6) == 0) {
            i10 = i8 | (c5155q.m8520g(str) ? 4 : 2);
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= c5155q.m8522h(z8) ? 32 : 16;
        }
        int i13 = i10 | (c5155q.m8524i(interfaceC5040a) ? 256 : 128);
        int i14 = i9 & 8;
        if (i14 != 0) {
            i11 = i13 | 3072;
        } else {
            i11 = i13 | (c5155q.m8520g(interfaceC7738q) ? 2048 : 1024);
        }
        int i15 = i9 & 16;
        if (i15 != 0) {
            i12 = i11 | 24576;
            z10 = z9;
        } else {
            z10 = z9;
            i12 = i11 | (c5155q.m8522h(z10) ? 16384 : 8192);
        }
        int i16 = i12;
        if ((i16 & 9363) == 9362 && c5155q.m8487E()) {
            c5155q.m8500S();
            interfaceC7738q2 = interfaceC7738q;
            z11 = z10;
        } else {
            InterfaceC7738q interfaceC7738q3 = i14 != 0 ? C7735n.f31624m : interfaceC7738q;
            boolean z12 = i15 != 0 ? true : z10;
            C3693q m6858c = AbstractC3692p.m6858c(c5155q);
            long m17061c = (m6858c.m6865g() || z8) ? C10548x.f44717e : !z12 ? C10548x.m17061c(0.26f, C10548x.f44717e) : C10548x.m17061c(0.58f, C10548x.f44717e);
            C4871t c4871t = (m6858c.m6865g() || z8) ? C4871t.f19475v : C4871t.f19474u;
            long m6368I = AbstractC3488b.m6368I(13);
            C1522f c1522f = AbstractC1523g.f5359a;
            InterfaceC7738q interfaceC7738q4 = interfaceC7738q3;
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC3692p.m6856a(interfaceC7738q3, m6858c, c1522f, 1.05f, c5155q, ((i16 >> 9) & 14) | 3072, 0), c1522f);
            c5155q.m8506Y(-1167724574);
            long m17061c2 = z8 ? C10548x.m17061c(0.2f, AbstractC3692p.m6857b(c5155q)) : m6858c.m6865g() ? C10548x.m17061c(0.1f, C10548x.f44717e) : C10548x.f44720h;
            c5155q.m8536q(false);
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(m16047N, m17061c2, AbstractC10513V.f44630a);
            boolean z13 = z12;
            AbstractC4237E3.m7395b(str, AbstractC6075a.m10198i(AbstractC6065a.m10179e(m10176b, z13, null, null, interfaceC5040a, 6), 17, 6), m17061c, m6368I, c4871t, null, 0L, null, 0L, 0, false, 1, 0, null, null, c5155q, (i16 & 14) | 3072, 3072, 122832);
            interfaceC7738q2 = interfaceC7738q4;
            z11 = z13;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4195v1(str, z8, interfaceC5040a, interfaceC7738q2, z11, i8, i9);
        }
    }

    /* renamed from: f */
    public static final void m7277f(final InterfaceC7738q interfaceC7738q, final Media media, final String str, final EpisodeItem episodeItem, final boolean z8, final C0799B c0799b, final boolean z9, final String str2, final boolean z10, final InterfaceC5040a interfaceC5040a, final InterfaceC5042c interfaceC5042c, final boolean z11, final EnumC2941u enumC2941u, final InterfaceC5040a interfaceC5040a2, final InterfaceC5040a interfaceC5040a3, final C10257p c10257p, final C10257p c10257p2, final InterfaceC5040a interfaceC5040a4, C5155q c5155q, final int i8, final int i9) {
        int i10;
        int i11;
        Object obj;
        String str3;
        boolean z12;
        String str4;
        InterfaceC5122Z interfaceC5122Z;
        boolean z13;
        C7735n c7735n;
        boolean z14;
        C5155q c5155q2;
        String str5;
        Integer num;
        C5155q c5155q3 = c5155q;
        c5155q3.m8509a0(-947596260);
        if ((i8 & 6) == 0) {
            i10 = (c5155q3.m8520g(interfaceC7738q) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            i10 |= (i8 & 64) == 0 ? c5155q3.m8520g(media) : c5155q3.m8524i(media) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i10 |= c5155q3.m8520g(str) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i10 |= c5155q3.m8520g(episodeItem) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i10 |= c5155q3.m8522h(z8) ? 16384 : 8192;
        }
        if ((i8 & 196608) == 0) {
            i10 |= (i8 & 262144) == 0 ? c5155q3.m8520g(c0799b) : c5155q3.m8524i(c0799b) ? 131072 : 65536;
        }
        if ((i8 & 1572864) == 0) {
            i10 |= c5155q3.m8522h(z9) ? 1048576 : 524288;
        }
        if ((i8 & 12582912) == 0) {
            i10 |= c5155q3.m8520g(str2) ? 8388608 : 4194304;
        }
        if ((i8 & 100663296) == 0) {
            i10 |= c5155q3.m8522h(z10) ? 67108864 : 33554432;
        }
        if ((i8 & 805306368) == 0) {
            i10 |= c5155q3.m8524i(interfaceC5040a) ? 536870912 : 268435456;
        }
        int i12 = i10;
        if ((i9 & 6) == 0) {
            i11 = i9 | (c5155q3.m8524i(interfaceC5042c) ? 4 : 2);
        } else {
            i11 = i9;
        }
        if ((i9 & 48) == 0) {
            i11 |= c5155q3.m8522h(z11) ? 32 : 16;
        }
        if ((i9 & 384) == 0) {
            i11 |= c5155q3.m8516e(enumC2941u == null ? -1 : enumC2941u.ordinal()) ? 256 : 128;
        }
        if ((i9 & 3072) == 0) {
            i11 |= c5155q3.m8524i(interfaceC5040a2) ? 2048 : 1024;
        }
        if ((i9 & 24576) == 0) {
            i11 |= c5155q3.m8524i(interfaceC5040a3) ? 16384 : 8192;
        }
        if ((196608 & i9) == 0) {
            i11 |= c5155q3.m8520g(c10257p) ? 131072 : 65536;
        }
        if ((i9 & 1572864) == 0) {
            i11 |= c5155q3.m8520g(c10257p2) ? 1048576 : 524288;
        }
        if ((i9 & 12582912) == 0) {
            i11 |= c5155q3.m8524i(interfaceC5040a4) ? 8388608 : 4194304;
        }
        if ((i12 & 306783379) == 306783378 && (4793491 & i11) == 4793490 && c5155q3.m8487E()) {
            c5155q3.m8500S();
        } else {
            String description = media.getDescription();
            c5155q3.m8506Y(5004770);
            boolean m8520g = c5155q3.m8520g(description);
            Object m8497O = c5155q3.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8520g || m8497O == c5112u) {
                String description2 = media.getDescription();
                if (description2 != null) {
                    obj = "";
                    str3 = AbstractC7049p.m12333E1(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC8939a.m14907a("<[^>]*>").m12327g(description2, ""), "&amp;", "&", false), "&quot;", "\"", false)).toString();
                } else {
                    obj = "";
                    str3 = null;
                }
                m8497O = str3 == null ? obj : str3;
                c5155q3.m8525i0(m8497O);
            }
            String str6 = (String) m8497O;
            c5155q3.m8536q(false);
            int id = media.getId();
            c5155q3.m8506Y(5004770);
            boolean m8516e = c5155q3.m8516e(id);
            Object m8497O2 = c5155q3.m8497O();
            C5112U c5112u2 = C5112U.f20651r;
            if (m8516e || m8497O2 == c5112u) {
                m8497O2 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u2);
                c5155q3.m8525i0(m8497O2);
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O2;
            int i13 = i11;
            if (((Boolean) AbstractC10303E.m16465s(c5155q3, false, -106895078, interfaceC5122Z2)).booleanValue()) {
                String preferred = media.getTitle().getPreferred();
                c5155q3.m8506Y(5004770);
                boolean m8520g2 = c5155q3.m8520g(interfaceC5122Z2);
                Object m8497O3 = c5155q3.m8497O();
                if (m8520g2 || m8497O3 == c5112u) {
                    m8497O3 = new C3880e2(15, interfaceC5122Z2);
                    c5155q3.m8525i0(m8497O3);
                }
                z12 = false;
                c5155q3.m8536q(false);
                AbstractC3780G1.m7001Q(preferred, str6, (InterfaceC5040a) m8497O3, c5155q3, 0);
            } else {
                z12 = false;
            }
            c5155q3.m8536q(z12);
            int id2 = media.getId();
            c5155q3.m8506Y(5004770);
            boolean m8516e2 = c5155q3.m8516e(id2);
            Object m8497O4 = c5155q3.m8497O();
            if (m8516e2 || m8497O4 == c5112u) {
                m8497O4 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u2);
                c5155q3.m8525i0(m8497O4);
            }
            InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) m8497O4;
            if (((Boolean) AbstractC10303E.m16465s(c5155q3, false, -106886532, interfaceC5122Z3)).booleanValue()) {
                int id3 = media.getId();
                String preferred2 = media.getTitle().getPreferred();
                String best = media.getCoverImage().getBest();
                String format = media.getFormat();
                str4 = str6;
                if (format != null) {
                    interfaceC5122Z = interfaceC5122Z2;
                    str5 = AbstractC7056w.m12389G0(format, '_', ' ');
                } else {
                    interfaceC5122Z = interfaceC5122Z2;
                    str5 = null;
                }
                Integer seasonYear = media.getSeasonYear();
                String m2306R0 = AbstractC1147p.m2306R0(AbstractC1145n.m2276j0(new String[]{str5, seasonYear != null ? seasonYear.toString() : null}), " · ", null, null, 0, null, null, 62);
                if (AbstractC7049p.m12354c1(m2306R0)) {
                    m2306R0 = null;
                }
                Integer episodes = media.getEpisodes();
                if (episodes == null) {
                    num = z8 ? 1 : null;
                } else {
                    num = episodes;
                }
                C0854p0 c0854p0 = new C0854p0(media.getId(), 32, media.getAverageScore(), media.getTitle().getPreferred(), media.getCoverImage().getBest(), media.getFormat());
                c5155q3.m8506Y(5004770);
                boolean m8520g3 = c5155q3.m8520g(interfaceC5122Z3);
                Object m8497O5 = c5155q3.m8497O();
                if (m8520g3 || m8497O5 == c5112u) {
                    m8497O5 = new C3880e2(16, interfaceC5122Z3);
                    c5155q3.m8525i0(m8497O5);
                }
                InterfaceC5040a interfaceC5040a5 = (InterfaceC5040a) m8497O5;
                z13 = false;
                c5155q3.m8536q(false);
                AbstractC3780G1.m7013b(id3, preferred2, best, m2306R0, interfaceC5040a5, "This anime", null, c0854p0, true, num, c5155q3, 100859904, 64);
            } else {
                str4 = str6;
                interfaceC5122Z = interfaceC5122Z2;
                z13 = false;
            }
            c5155q3.m8536q(z13);
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(interfaceC7738q, 1.0f);
            float f8 = f15105a;
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(m10214e, f8, 0.0f, f8, 0.0f, 10);
            c5155q3.m8506Y(1849434622);
            Object m8497O6 = c5155q3.m8497O();
            if (m8497O6 == c5112u) {
                m8497O6 = C4078H1.f14945a;
                c5155q3.m8525i0(m8497O6);
            }
            InterfaceC0997J interfaceC0997J = (InterfaceC0997J) m8497O6;
            c5155q3.m8536q(false);
            int i14 = c5155q3.f20740P;
            InterfaceC5142j0 m8533n = c5155q3.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q3, m10201l);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q3.m8513c0();
            if (c5155q3.f20739O) {
                c5155q3.m8532m(c1388j);
            } else {
                c5155q3.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q3, interfaceC0997J);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q3, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i14))) {
                AbstractC10303E.m16437A(i14, c5155q3, i14, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q3, m13360c);
            C7735n c7735n2 = C7735n.f31624m;
            C7730i c7730i = C7723b.f31599m;
            InterfaceC0997J m587e = AbstractC0254s.m587e(c7730i, false);
            int i15 = c5155q3.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q3.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q3, c7735n2);
            c5155q3.m8513c0();
            if (c5155q3.f20739O) {
                c5155q3.m8532m(c1388j);
            } else {
                c5155q3.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q3, m587e);
            AbstractC5157r.m8579d0(c1386i2, c5155q3, m8533n2);
            if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i15))) {
                AbstractC10303E.m16437A(i15, c5155q3, i15, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q3, m13360c2);
            AbstractC3488b.m6400i(str, media.getTitle().getPreferred(), AbstractC6079e.m10225p(AbstractC6079e.m10212c(c7735n2, 1.0f), 400), null, AbstractC6929b.m12224b(-1856795284, new C4120W(3, media), c5155q3), c5155q3, ((i12 >> 6) & 14) | 24960, 8);
            c5155q3.m8536q(true);
            InterfaceC0997J m587e2 = AbstractC0254s.m587e(c7730i, false);
            int i16 = c5155q3.f20740P;
            InterfaceC5142j0 m8533n3 = c5155q3.m8533n();
            InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q3, c7735n2);
            c5155q3.m8513c0();
            if (c5155q3.f20739O) {
                c5155q3.m8532m(c1388j);
            } else {
                c5155q3.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q3, m587e2);
            AbstractC5157r.m8579d0(c1386i2, c5155q3, m8533n3);
            if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i16))) {
                AbstractC10303E.m16437A(i16, c5155q3, i16, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q3, m13360c3);
            if (episodeItem != null) {
                c5155q3.m8506Y(-87876662);
                c7735n = c7735n2;
                z14 = true;
                m7283l(episodeItem, EpisodeMetadataKt.episodeIsUnaired$default(episodeItem, media, 0L, null, 12, null), AbstractC6075a.m10201l(c7735n, 0.0f, 10, 0.0f, 0.0f, 13), c5155q3, ((i12 >> 9) & 14) | 384);
                c5155q3.m8536q(false);
                c5155q2 = c5155q3;
            } else {
                c7735n = c7735n2;
                z14 = true;
                c5155q3.m8506Y(-87607985);
                m7286o(media, str4, interfaceC5042c, AbstractC6075a.m10201l(c7735n, 0.0f, 10, 0.0f, 0.0f, 13), c5155q3, Media.$stable | 3072 | ((i12 >> 3) & 14) | ((i13 << 6) & 896));
                c5155q2 = c5155q3;
                c5155q2.m8536q(false);
            }
            c5155q2.m8536q(z14);
            C5155q c5155q4 = c5155q2;
            AbstractC0209Q.m529a(AbstractC6075a.m10201l(c7735n, 0.0f, 12, 0.0f, 0.0f, 13), AbstractC0240l.m577h(11), AbstractC0240l.m577h(9), 0, 0, null, AbstractC6929b.m12224b(835192056, new C4087K1(c10257p, c10257p2, interfaceC5040a4, interfaceC5040a, z10, interfaceC5040a3, z8, media, c0799b, interfaceC5122Z3, enumC2941u, str4, interfaceC5122Z, str2, z9, z11, interfaceC5040a2), c5155q2), c5155q4, 1573302, 56);
            c5155q3 = c5155q4;
            c5155q3.m8536q(true);
        }
        C5154p0 m8541v = c5155q3.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e() { // from class: S4.k1
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                    int m8587h02 = AbstractC5157r.m8587h0(i9);
                    InterfaceC7738q interfaceC7738q2 = InterfaceC7738q.this;
                    Media media2 = media;
                    C10257p c10257p3 = c10257p2;
                    InterfaceC5040a interfaceC5040a6 = interfaceC5040a4;
                    AbstractC4107R1.m7277f(interfaceC7738q2, media2, str, episodeItem, z8, c0799b, z9, str2, z10, interfaceC5040a, interfaceC5042c, z11, enumC2941u, interfaceC5040a2, interfaceC5040a3, c10257p, c10257p3, interfaceC5040a6, (C5155q) obj2, m8587h0, m8587h02);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v13, types: [i0.q] */
    /* renamed from: g */
    public static final void m7278g(final EnumC4110S1 enumC4110S1, final ArrayList arrayList, final InterfaceC5042c interfaceC5042c, final C3699w c3699w, final List list, final Map map, final int i8, final InterfaceC5042c interfaceC5042c2, final C3699w c3699w2, final List list2, final EnumC4098O0 enumC4098O0, InterfaceC5042c interfaceC5042c3, C5155q c5155q, final int i9) {
        InterfaceC5042c interfaceC5042c4;
        Map map2;
        C5155q c5155q2;
        InterfaceC5042c interfaceC5042c5;
        boolean z8;
        InterfaceC7738q interfaceC7738q;
        C7735n c7735n;
        final InterfaceC5042c interfaceC5042c6 = interfaceC5042c3;
        C5155q c5155q3 = c5155q;
        c5155q3.m8509a0(-776431467);
        int i10 = (i9 & 6) == 0 ? (c5155q3.m8516e(enumC4110S1.ordinal()) ? 4 : 2) | i9 : i9;
        if ((i9 & 48) == 0) {
            i10 |= c5155q3.m8524i(arrayList) ? 32 : 16;
        }
        int i11 = 256;
        if ((i9 & 384) == 0) {
            i10 |= c5155q3.m8524i(interfaceC5042c) ? 256 : 128;
        }
        if ((i9 & 3072) == 0) {
            i10 |= c5155q3.m8520g(c3699w) ? 2048 : 1024;
        }
        if ((i9 & 24576) == 0) {
            i10 |= c5155q3.m8524i(list) ? 16384 : 8192;
        }
        if ((196608 & i9) == 0) {
            i10 |= c5155q3.m8524i(map) ? 131072 : 65536;
        }
        if ((1572864 & i9) == 0) {
            i10 |= c5155q3.m8516e(i8) ? 1048576 : 524288;
        }
        if ((12582912 & i9) == 0) {
            i10 |= c5155q3.m8524i(interfaceC5042c2) ? 8388608 : 4194304;
        }
        if ((100663296 & i9) == 0) {
            i10 |= c5155q3.m8520g(c3699w2) ? 67108864 : 33554432;
        }
        if ((805306368 & i9) == 0) {
            i10 |= c5155q3.m8524i(list2) ? 536870912 : 268435456;
        }
        int i12 = i10;
        int i13 = (c5155q3.m8516e(enumC4098O0 == null ? -1 : enumC4098O0.ordinal()) ? (char) 4 : (char) 2) | (c5155q3.m8524i(interfaceC5042c6) ? ' ' : (char) 16);
        if ((306783379 & i12) == 306783378 && (i13 & 19) == 18 && c5155q3.m8487E()) {
            c5155q3.m8500S();
            interfaceC5042c4 = interfaceC5042c;
            map2 = map;
            interfaceC5042c5 = interfaceC5042c2;
            c5155q2 = c5155q3;
        } else {
            C5112U c5112u = C5145l.f20694a;
            boolean z9 = arrayList.size() > 1;
            boolean z10 = list.size() > 1;
            boolean isEmpty = list2.isEmpty();
            if (!z9 && !z10 && isEmpty) {
                C5154p0 m8541v = c5155q3.m8541v();
                if (m8541v != null) {
                    final int i14 = 0;
                    m8541v.f20721d = new InterfaceC5044e() { // from class: S4.j1
                        /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, java.util.List] */
                        /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object, java.util.List] */
                        /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, java.util.Map] */
                        /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, java.util.Map] */
                        @Override // p186V6.InterfaceC5044e
                        /* renamed from: i */
                        public final Object mo3i(Object obj, Object obj2) {
                            C5155q c5155q4 = (C5155q) obj;
                            switch (i14) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int m8587h0 = AbstractC5157r.m8587h0(i9 | 1);
                                    AbstractC4107R1.m7278g(enumC4110S1, arrayList, interfaceC5042c, c3699w, list, map, i8, interfaceC5042c2, c3699w2, list2, enumC4098O0, interfaceC5042c6, c5155q4, m8587h0);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int m8587h02 = AbstractC5157r.m8587h0(i9 | 1);
                                    AbstractC4107R1.m7278g(enumC4110S1, arrayList, interfaceC5042c, c3699w, list, map, i8, interfaceC5042c2, c3699w2, list2, enumC4098O0, interfaceC5042c6, c5155q4, m8587h02);
                                    break;
                            }
                            return C0900B.f3255a;
                        }
                    };
                    return;
                }
                return;
            }
            EnumC4110S1 enumC4110S12 = enumC4110S1;
            ArrayList arrayList2 = arrayList;
            interfaceC5042c4 = interfaceC5042c;
            C3699w c3699w3 = c3699w;
            map2 = map;
            C7735n c7735n2 = C7735n.f31624m;
            float f8 = f15105a;
            InterfaceC7738q m10200k = AbstractC6075a.m10200k(AbstractC8970b.m15002C(AbstractC6070f.m10182a(AbstractC6079e.m10214e(c7735n2, 1.0f)), AbstractC8970b.m15009J(c5155q3)), f8, 11, f8, 5);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(9), C7723b.f31609w, c5155q3, 54);
            int i15 = c5155q3.f20740P;
            InterfaceC5142j0 m8533n = c5155q3.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q3, m10200k);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q3.m8513c0();
            if (c5155q3.f20739O) {
                c5155q3.m8532m(c1388j);
            } else {
                c5155q3.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q3, m589b);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q3, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i15))) {
                AbstractC10303E.m16437A(i15, c5155q3, i15, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q3, m13360c);
            c5155q3.m8506Y(-709739144);
            int i16 = -1633490746;
            if (z9) {
                int size = arrayList2.size();
                int i17 = 0;
                while (i17 < size) {
                    int i18 = i17 + 1;
                    EnumC4110S1 enumC4110S13 = (EnumC4110S1) arrayList2.get(i17);
                    String str = enumC4110S13.f15159m;
                    boolean z11 = enumC4110S13 == enumC4110S12;
                    c5155q3.m8506Y(i16);
                    boolean m8516e = c5155q3.m8516e(enumC4110S13.ordinal()) | ((i12 & 896) == i11);
                    Object m8497O = c5155q3.m8497O();
                    if (m8516e || m8497O == c5112u) {
                        m8497O = new C1471x(interfaceC5042c4, 10, enumC4110S13);
                        c5155q3.m8525i0(m8497O);
                    }
                    InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O;
                    c5155q3.m8536q(false);
                    if (enumC4110S13 == enumC4110S12) {
                        interfaceC7738q = AbstractC6567a.m11596c(c7735n2, c3699w3);
                        c7735n = c7735n2;
                    } else {
                        interfaceC7738q = c7735n2;
                        c7735n = interfaceC7738q;
                    }
                    m7276e(0, 16, interfaceC5040a, c5155q, interfaceC7738q, str, z11, false);
                    enumC4110S12 = enumC4110S1;
                    arrayList2 = arrayList;
                    c3699w3 = c3699w;
                    c5155q3 = c5155q;
                    c7735n2 = c7735n;
                    size = size;
                    i17 = i18;
                    i16 = -1633490746;
                    i11 = 256;
                }
            }
            C3699w c3699w4 = c3699w2;
            interfaceC5042c6 = interfaceC5042c3;
            c5155q2 = c5155q3;
            C7735n c7735n3 = c7735n2;
            boolean z12 = false;
            c5155q2.m8536q(false);
            c5155q2.m8506Y(-709726339);
            if (z10) {
                c5155q2.m8506Y(-709725956);
                if (z9) {
                    m7288q(0, c5155q2);
                }
                c5155q2.m8536q(false);
                int i19 = 0;
                for (Object obj : list) {
                    int i20 = i19 + 1;
                    Integer num = null;
                    if (i19 < 0) {
                        AbstractC1148q.m2353p0();
                        throw null;
                    }
                    Media media = (Media) obj;
                    boolean z13 = media.getId() == i8;
                    String str2 = (String) map2.get(Integer.valueOf(media.getId()));
                    if (str2 == null) {
                        str2 = AbstractC10303E.m16467u(i20, "Season ");
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(str2);
                    Integer seasonYear = media.getSeasonYear();
                    if (seasonYear == null) {
                        FuzzyDate startDate = media.getStartDate();
                        if (startDate != null) {
                            num = startDate.getYear();
                        }
                    } else {
                        num = seasonYear;
                    }
                    if (num != null) {
                        sb.append("  •  " + num.intValue());
                    }
                    if (AbstractC4092M0.m7266e(media)) {
                        sb.append("  •  Upcoming");
                    }
                    String sb2 = sb.toString();
                    boolean m7270i = AbstractC4092M0.m7270i(i8, media);
                    InterfaceC7738q m11596c = z13 ? AbstractC6567a.m11596c(c7735n3, c3699w4) : c7735n3;
                    c5155q2.m8506Y(-1633490746);
                    boolean m8524i = ((i12 & 29360128) == 8388608) | c5155q2.m8524i(media);
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8524i || m8497O2 == c5112u) {
                        m8497O2 = new C4161k0(interfaceC5042c2, media, 1);
                        c5155q2.m8525i0(m8497O2);
                    }
                    z12 = false;
                    c5155q2.m8536q(false);
                    m7276e(0, 0, (InterfaceC5040a) m8497O2, c5155q2, m11596c, sb2, z13, m7270i);
                    c3699w4 = c3699w2;
                    i19 = i20;
                }
            }
            interfaceC5042c5 = interfaceC5042c2;
            c5155q2.m8536q(z12);
            c5155q2.m8506Y(-709705710);
            if (!isEmpty) {
                c5155q2.m8506Y(-709705045);
                if (z9 || z10) {
                    z8 = false;
                    m7288q(0, c5155q2);
                } else {
                    z8 = false;
                }
                c5155q2.m8536q(z8);
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    EnumC4098O0 enumC4098O02 = (EnumC4098O0) it.next();
                    String str3 = enumC4098O02.f15032m;
                    boolean z14 = enumC4098O02 == enumC4098O0;
                    c5155q2.m8506Y(-1633490746);
                    boolean m8516e2 = c5155q2.m8516e(enumC4098O02.ordinal()) | ((i13 & 112) == 32);
                    Object m8497O3 = c5155q2.m8497O();
                    if (m8516e2 || m8497O3 == c5112u) {
                        m8497O3 = new C1471x(interfaceC5042c6, 11, enumC4098O02);
                        c5155q2.m8525i0(m8497O3);
                    }
                    c5155q2.m8536q(false);
                    m7276e(0, 24, (InterfaceC5040a) m8497O3, c5155q2, null, str3, z14, false);
                }
            }
            c5155q2.m8536q(false);
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v2 = c5155q2.m8541v();
        if (m8541v2 != null) {
            final int i21 = 1;
            final InterfaceC5042c interfaceC5042c7 = interfaceC5042c5;
            final InterfaceC5042c interfaceC5042c8 = interfaceC5042c4;
            final Map map3 = map2;
            m8541v2.f20721d = new InterfaceC5044e() { // from class: S4.j1
                /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, java.util.List] */
                /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Object, java.util.List] */
                /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Object, java.util.Map] */
                /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, java.util.Map] */
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj2, Object obj22) {
                    C5155q c5155q4 = (C5155q) obj2;
                    switch (i21) {
                        case 0:
                            ((Integer) obj22).getClass();
                            int m8587h0 = AbstractC5157r.m8587h0(i9 | 1);
                            AbstractC4107R1.m7278g(enumC4110S1, arrayList, interfaceC5042c8, c3699w, list, map3, i8, interfaceC5042c7, c3699w2, list2, enumC4098O0, interfaceC5042c6, c5155q4, m8587h0);
                            break;
                        default:
                            ((Integer) obj22).getClass();
                            int m8587h02 = AbstractC5157r.m8587h0(i9 | 1);
                            AbstractC4107R1.m7278g(enumC4110S1, arrayList, interfaceC5042c8, c3699w, list, map3, i8, interfaceC5042c7, c3699w2, list2, enumC4098O0, interfaceC5042c6, c5155q4, m8587h02);
                            break;
                    }
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: h */
    public static final void m7279h(final EpisodeItem episodeItem, final String str, final boolean z8, float f8, final boolean z9, final boolean z10, final Long l8, final InterfaceC5040a interfaceC5040a, final InterfaceC5040a interfaceC5040a2, final InterfaceC5040a interfaceC5040a3, InterfaceC7738q interfaceC7738q, C5155q c5155q, final int i8, final int i9) {
        boolean z11;
        C4113T1 c4113t1;
        InterfaceC5122Z interfaceC5122Z;
        boolean z12;
        float f9;
        boolean z13;
        C7735n c7735n;
        final InterfaceC7738q interfaceC7738q2;
        final float f10 = f8;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(6755466);
        char c6 = 4;
        int i10 = (c5155q2.m8520g(episodeItem) ? 4 : 2) | i8 | (c5155q2.m8520g(str) ? 32 : 16) | (c5155q2.m8522h(z8) ? 256 : 128);
        if ((i8 & 3072) == 0) {
            i10 |= c5155q2.m8514d(f10) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i10 |= c5155q2.m8522h(z9) ? 16384 : 8192;
        }
        if ((196608 & i8) == 0) {
            i10 |= c5155q2.m8522h(z10) ? 131072 : 65536;
        }
        int i11 = (c5155q2.m8520g(l8) ? 1048576 : 524288) | i10;
        if ((12582912 & i8) == 0) {
            i11 |= c5155q2.m8524i(interfaceC5040a) ? 8388608 : 4194304;
        }
        if ((100663296 & i8) == 0) {
            i11 |= c5155q2.m8524i(interfaceC5040a2) ? 67108864 : 33554432;
        }
        int i12 = i11 | (c5155q2.m8524i(interfaceC5040a3) ? 536870912 : 268435456);
        int i13 = 1024 & i9;
        if (i13 != 0) {
            c6 = 6;
        } else if (!c5155q2.m8520g(interfaceC7738q)) {
            c6 = 2;
        }
        if ((i12 & 306783379) == 306783378 && (c6 & 3) == 2 && c5155q2.m8487E()) {
            c5155q2.m8500S();
            interfaceC7738q2 = interfaceC7738q;
        } else {
            C7735n c7735n2 = C7735n.f31624m;
            InterfaceC7738q interfaceC7738q3 = i13 != 0 ? c7735n2 : interfaceC7738q;
            c5155q2.m8506Y(1849434622);
            Object m8497O = c5155q2.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q2.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O;
            c5155q2.m8536q(false);
            InterfaceC5113U0 m18591b = AbstractC11371g.m18591b(((Boolean) interfaceC5122Z2.getValue()).booleanValue() ? 1.045f : 1.0f, null, "tv-episode-card-scale", c5155q2, 3072, 22);
            Long l9 = (l8 == null || !z10) ? null : l8;
            c5155q2.m8506Y(-2097901560);
            if (l9 == null) {
                c4113t1 = null;
                z11 = false;
            } else {
                long longValue = l9.longValue();
                c5155q2.m8506Y(376762237);
                long j8 = longValue + EpisodeMetadataKt.EPISODE_WATCHABLE_AFTER_SEC;
                z11 = false;
                long m7024g0 = AbstractC3780G1.m7024g0(j8, c5155q2, 0);
                C4113T1 c4113t12 = m7024g0 < longValue ? new C4113T1(longValue - m7024g0, "NEXT EPISODE IN", false) : m7024g0 < j8 ? new C4113T1(j8 - m7024g0, "ON SERVERS IN", true) : null;
                c5155q2.m8536q(false);
                c4113t1 = c4113t12;
            }
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q2, z11);
            if (m507h == c5112u) {
                m507h = new C3699w();
                c5155q2.m8525i0(m507h);
            }
            C3699w c3699w = (C3699w) m507h;
            c5155q2.m8536q(z11);
            InterfaceC7738q m11426u = AbstractC6513v.m11426u(AbstractC10108l.m16142u0(AbstractC7739r.m13361d(AbstractC6079e.m10225p(interfaceC7738q3, f15107c), ((Boolean) interfaceC5122Z2.getValue()).booleanValue() ? 1.0f : 0.0f), ((Number) m18591b.getValue()).floatValue()), (z10 && c4113t1 == null) ? 0.38f : 1.0f);
            c5155q2.m8506Y(-1633490746);
            boolean z14 = (i12 & 1879048192) == 536870912;
            Object m8497O2 = c5155q2.m8497O();
            if (z14 || m8497O2 == c5112u) {
                interfaceC5122Z = interfaceC5122Z2;
                z12 = false;
                f9 = 0.0f;
                m8497O2 = new C4204y1(interfaceC5040a3, interfaceC5122Z, 0);
                c5155q2.m8525i0(m8497O2);
            } else {
                interfaceC5122Z = interfaceC5122Z2;
                z12 = false;
                f9 = 0.0f;
            }
            c5155q2.m8536q(z12);
            InterfaceC7738q m10258c = AbstractC6093a.m10258c(m11426u, (InterfaceC5042c) m8497O2);
            boolean booleanValue = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
            C1522f c1522f = f15106b;
            InterfaceC7738q interfaceC7738q4 = interfaceC7738q3;
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC3682f.m6848a(m10258c, booleanValue, c1522f, 0.0f, c5155q, 384, 4), c1522f);
            c5155q.m8506Y(-1633490746);
            int i14 = i12 & 458752;
            int i15 = i12 & 29360128;
            boolean z15 = (i14 == 131072) | (i15 == 8388608);
            Object m8497O3 = c5155q.m8497O();
            if (z15 || m8497O3 == c5112u) {
                m8497O3 = new C3011G(z10, interfaceC5040a, 2);
                c5155q.m8525i0(m8497O3);
            }
            InterfaceC5040a interfaceC5040a4 = (InterfaceC5040a) m8497O3;
            c5155q.m8536q(false);
            InterfaceC7738q m11595b = AbstractC6567a.m11595b(C12293a.f51931d, !z10 ? c3699w : null, AbstractC3689m.m6855a(m16047N, interfaceC5040a4, interfaceC5040a2, !(c3699w.f13424c.m8389f() > 0), c5155q, (i12 >> 18) & 896, 0));
            String m8427F = AbstractC5147m.m8427F("Play episode ", episodeItem.getDisplayNumber());
            String str2 = z9 ? "Mark unwatched" : "Mark watched";
            c5155q.m8506Y(-1633490746);
            boolean z16 = (i15 == 8388608) | (i14 == 131072);
            Object m8497O4 = c5155q.m8497O();
            if (z16 || m8497O4 == c5112u) {
                m8497O4 = new C3011G(z10, interfaceC5040a, 3);
                c5155q.m8525i0(m8497O4);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10181g = AbstractC6065a.m10181g(m11595b, m8427F, null, str2, interfaceC5040a2, (InterfaceC5040a) m8497O4, 37);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
            int i16 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10181g);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q, m591a);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i16))) {
                AbstractC10303E.m16437A(i16, c5155q, i16, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c);
            InterfaceC7738q m16047N2 = AbstractC10102f.m16047N(AbstractC6075a.m10193d(AbstractC6079e.m10214e(c7735n2, 1.0f), 1.7777778f), c1522f);
            long j9 = ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16785r;
            C2792A c2792a = AbstractC10513V.f44630a;
            InterfaceC7738q m16044K = AbstractC10102f.m16044K(AbstractC6065a.m10176b(m16047N2, j9, c2792a), 1, C10548x.m17061c(0.08f, C10548x.f44717e), c1522f);
            C7730i c7730i = C7723b.f31599m;
            InterfaceC0997J m587e = AbstractC0254s.m587e(c7730i, false);
            int i17 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m16044K);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q, m587e);
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n2);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i17))) {
                AbstractC10303E.m16437A(i17, c5155q, i17, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
            C6076b c6076b = C6076b.f24403a;
            FillElement fillElement = AbstractC6079e.f24408c;
            int i18 = i12 >> 3;
            AbstractC3780G1.m7041u(str, z8, fillElement, C1029i.f3679a, false, c5155q, (i18 & 112) | (i18 & 14) | 3456, 16);
            Float valueOf = Float.valueOf(f9);
            long j10 = C10548x.f44714b;
            AbstractC0254s.m583a(AbstractC6065a.m10175a(fillElement, C2792A.m5119z(new C0911j[]{new C0911j(valueOf, new C10548x(C10548x.m17061c(0.02f, j10))), new C0911j(Float.valueOf(0.5f), new C10548x(C10548x.m17061c(0.08f, j10))), new C0911j(Float.valueOf(1.0f), new C10548x(C10548x.m17061c(0.86f, j10)))}, 0.0f, 0.0f, 14)), c5155q, 6);
            c5155q.m8506Y(-982735417);
            if (c4113t1 != null) {
                m7280i(c4113t1, episodeItem.getDisplayNumber(), c5155q, 6);
            }
            c5155q.m8536q(false);
            float f11 = 7;
            InterfaceC7738q m10197h = AbstractC6075a.m10197h(c6076b.mo590a(c7735n2, C7723b.f31601o), f11);
            float f12 = 5;
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(f12), C7723b.f31609w, c5155q, 54);
            int i19 = c5155q.f20740P;
            InterfaceC5142j0 m8533n3 = c5155q.m8533n();
            InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q, m10197h);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q, m589b);
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n3);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i19))) {
                AbstractC10303E.m16437A(i19, c5155q, i19, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c3);
            c5155q.m8506Y(1773848978);
            if (episodeItem.getFiller()) {
                z13 = false;
                AbstractC3488b.m6392e(0, 3, c5155q, null, false);
            } else {
                z13 = false;
            }
            c5155q.m8536q(z13);
            String displayNumber = episodeItem.getDisplayNumber();
            if (displayNumber.length() == 1) {
                int i20 = 0;
                while (true) {
                    if (i20 >= displayNumber.length()) {
                        displayNumber = "0".concat(displayNumber);
                        break;
                    } else if (!Character.isDigit(displayNumber.charAt(i20))) {
                        break;
                    } else {
                        i20++;
                    }
                }
            }
            AbstractC4237E3.m7395b(AbstractC5147m.m8427F("E", displayNumber), AbstractC6075a.m10198i(AbstractC6065a.m10176b(AbstractC10102f.m16047N(c7735n2, AbstractC1523g.m3266b(f12)), C10548x.m17061c(0.7f, C10548x.f44714b), c2792a), f11, 3), C10548x.f44717e, AbstractC3488b.m6368I(11), C4871t.f19475v, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 200064, 0, 131024);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
            c5155q2.m8506Y(-982699122);
            if (z10) {
                c7735n = c7735n2;
            } else {
                c7735n = c7735n2;
                AbstractC3487a.m6330f(z9, interfaceC5040a2, AbstractC6567a.m11596c(AbstractC6075a.m10197h(c6076b.mo590a(c7735n2, c7730i), f12), c3699w), 0.0f, c5155q2, ((i12 >> 12) & 14) | ((i12 >> 21) & 112));
            }
            c5155q2.m8536q(false);
            f10 = f8;
            AbstractC3488b.m6402j(f10, (i12 >> 9) & 14, c5155q2, AbstractC6075a.m10201l(AbstractC6075a.m10199j(AbstractC6079e.m10214e(c6076b.mo590a(c7735n, C7723b.f31605s), 1.0f), 9, 0.0f, 2), 0.0f, 0.0f, 0.0f, 8, 7));
            c5155q2.m8536q(true);
            c5155q2.m8536q(true);
            interfaceC7738q2 = interfaceC7738q4;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new InterfaceC5044e() { // from class: S4.z1
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(i8 | 1);
                    InterfaceC7738q interfaceC7738q5 = interfaceC7738q2;
                    AbstractC4107R1.m7279h(EpisodeItem.this, str, z8, f10, z9, z10, l8, interfaceC5040a, interfaceC5040a2, interfaceC5040a3, interfaceC7738q5, (C5155q) obj, m8587h0, i9);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: i */
    public static final void m7280i(C4113T1 c4113t1, final String str, C5155q c5155q, int i8) {
        int i9;
        String format;
        C5155q c5155q2 = c5155q;
        C6076b c6076b = C6076b.f24403a;
        c5155q2.m8509a0(-1304436420);
        int i10 = i8 | (c5155q2.m8520g(c4113t1) ? 32 : 16) | (c5155q2.m8520g(str) ? 256 : 128);
        if ((i10 & 147) == 146 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            String str2 = c4113t1.f15167a;
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(c6076b.m10202b(), C10548x.m17061c(0.72f, C10548x.f44714b), AbstractC10513V.f44630a);
            c5155q2.m8506Y(-1746271574);
            final boolean z8 = c4113t1.f15169c;
            boolean m8522h = ((i10 & 896) == 256) | c5155q2.m8522h(z8);
            final long j8 = c4113t1.f15168b;
            boolean m8518f = m8522h | c5155q2.m8518f(j8);
            Object m8497O = c5155q2.m8497O();
            if (m8518f || m8497O == C5145l.f20694a) {
                m8497O = new InterfaceC5042c() { // from class: S4.B1
                    @Override // p186V6.InterfaceC5042c
                    /* renamed from: c */
                    public final Object mo350c(Object obj) {
                        C3223k c3223k = (C3223k) obj;
                        AbstractC5444k.m9028h(c3223k, "$this$clearAndSetSemantics");
                        boolean z9 = z8;
                        String str3 = str;
                        long j9 = j8;
                        AbstractC3234v.m5635f(c3223k, z9 ? AbstractC5147m.m8444o("Episode ", str3, " has aired and reaches the servers in ", AbstractC3780G1.m7028i0(j9)) : AbstractC3780G1.m7026h0(j9, AbstractC7056w.m12394L0(str3)));
                        return C0900B.f3255a;
                    }
                };
                c5155q2.m8525i0(m8497O);
            }
            c5155q2.m8536q(false);
            AtomicInteger atomicInteger = AbstractC3225m.f11625a;
            InterfaceC7738q mo483j = m10176b.mo483j(new ClearAndSetSemanticsElement((InterfaceC5042c) m8497O));
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f810e, C7723b.f31612z, c5155q2, 54);
            int i11 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, mo483j);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m591a);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            long j9 = C10548x.f44717e;
            long j10 = j8;
            AbstractC4237E3.m7395b(str2, null, C10548x.m17061c(0.78f, j9), AbstractC3488b.m6368I(10), C4871t.f19474u, null, AbstractC3488b.m6367H(1.2d), null, 0L, 0, false, 0, 0, null, null, c5155q, 12782976, 0, 130898);
            if (j10 < 0) {
                j10 = 0;
            }
            long j11 = j10 / 86400;
            long j12 = (j10 % 86400) / 3600;
            long j13 = (j10 % 3600) / 60;
            long j14 = j10 % 60;
            if (j11 > 0) {
                i9 = 2;
                format = String.format(Locale.US, "%dd %02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j11), Long.valueOf(j12), Long.valueOf(j13)}, 3));
            } else {
                i9 = 2;
                format = String.format(Locale.US, "%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j12), Long.valueOf(j13), Long.valueOf(j14)}, 3));
            }
            AbstractC4237E3.m7395b(format, AbstractC6075a.m10201l(c7735n, 0.0f, i9, 0.0f, 0.0f, 13), j9, AbstractC3488b.m6368I(28), C4871t.f19475v, null, 0L, null, AbstractC3488b.m6368I(32), 0, false, 0, 0, null, new C3617M(0L, 0L, null, null, 0L, null, null, 0, 0L, 16777151), c5155q, 200112, 1572870, 64464);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3859a1(c4113t1, str, i8, 3);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:245:0x05d1, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r11.m8497O(), java.lang.Integer.valueOf(r5)) == false) goto L305;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x08e4, code lost:
    
        if (r0.m8524i(r10) != false) goto L423;
     */
    /* JADX WARN: Code restructure failed: missing block: B:280:0x08ff, code lost:
    
        if (r0.m8524i(r7) != false) goto L434;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:277:0x08f5  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0910  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x091a  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x092e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:296:0x091c  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0912  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0906  */
    /* JADX WARN: Type inference failed for: r2v78, types: [i0.q] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7281j(final List list, final int i8, final Media media, final ArrayList arrayList, final int i9, String str, final boolean z8, final String str2, final C0799B c0799b, final boolean z9, final InterfaceC5042c interfaceC5042c, final InterfaceC5042c interfaceC5042c2, final InterfaceC5042c interfaceC5042c3, final InterfaceC5042c interfaceC5042c4, final InterfaceC5042c interfaceC5042c5, final InterfaceC5042c interfaceC5042c6, final String str3, final String str4, final C3699w c3699w, final List list2, final Map map, final int i10, final InterfaceC5042c interfaceC5042c7, final C3699w c3699w2, final EpisodeItem episodeItem, final boolean z10, C5155q c5155q, final int i11, final int i12) {
        int i13;
        int i14;
        int i15;
        InterfaceC5122Z interfaceC5122Z;
        C3699w c3699w3;
        C0396I c0396i;
        InterfaceC5122Z interfaceC5122Z2;
        int i16;
        C3699w c3699w4;
        C5155q c5155q2;
        boolean z11;
        int i17;
        Object obj;
        int i18;
        C10207e c10207e;
        C0396I c0396i2;
        C3699w c3699w5;
        List list3;
        int i19;
        int i20;
        C3699w c3699w6;
        int i21;
        C5112U c5112u;
        List list4;
        C3699w c3699w7;
        boolean z12;
        String str5;
        List list5;
        C5130d0 c5130d0;
        C0396I c0396i3;
        List list6;
        C0396I c0396i4;
        C3699w c3699w8;
        boolean z13;
        String str6;
        C5130d0 c5130d02;
        C7735n c7735n;
        InterfaceC5042c interfaceC5042c8;
        int i22;
        boolean z14;
        C5155q c5155q3;
        boolean z15;
        String str7;
        C7735n c7735n2;
        C5155q c5155q4;
        boolean z16;
        Media media2;
        boolean z17;
        C0799B c0799b2;
        boolean z18;
        boolean m8520g;
        Object m8497O;
        C0253r0 c0253r0;
        InterfaceC7738q interfaceC7738q;
        boolean z19;
        C5155q c5155q5;
        c5155q.m8509a0(1807257956);
        if ((i11 & 6) == 0) {
            i13 = (c5155q.m8524i(list) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c5155q.m8516e(i8) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= (i11 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) == 0 ? c5155q.m8520g(media) : c5155q.m8524i(media) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= c5155q.m8524i(arrayList) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            i13 |= c5155q.m8516e(i9) ? 16384 : 8192;
        }
        if ((i11 & 196608) == 0) {
            i13 |= c5155q.m8520g(str) ? 131072 : 65536;
        }
        if ((i11 & 1572864) == 0) {
            i13 |= c5155q.m8522h(z8) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i13 |= c5155q.m8520g(str2) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i13 |= (i11 & 134217728) == 0 ? c5155q.m8520g(c0799b) : c5155q.m8524i(c0799b) ? 67108864 : 33554432;
        }
        if ((i11 & 805306368) == 0) {
            i13 |= c5155q.m8522h(z9) ? 536870912 : 268435456;
        }
        int i23 = 100663296 | (c5155q.m8524i(interfaceC5042c) ? 4 : 2) | (c5155q.m8524i(interfaceC5042c2) ? 32 : 16) | (c5155q.m8524i(interfaceC5042c3) ? 256 : 128) | (c5155q.m8524i(interfaceC5042c4) ? 2048 : 1024) | (c5155q.m8524i(interfaceC5042c5) ? 16384 : 8192) | (c5155q.m8524i(interfaceC5042c6) ? 131072 : 65536) | (c5155q.m8520g(str3) ? 1048576 : 524288) | (c5155q.m8520g(str4) ? 8388608 : 4194304) | (c5155q.m8524i(list2) ? 536870912 : 268435456);
        if ((i12 & 3072) == 0) {
            i14 = i12 | (c5155q.m8520g(c3699w2) ? 2048 : 1024);
        } else {
            i14 = i12;
        }
        if ((i12 & 24576) == 0) {
            i14 |= c5155q.m8520g(episodeItem) ? 16384 : 8192;
        }
        if ((i12 & 196608) == 0) {
            i14 |= c5155q.m8522h(z10) ? 131072 : 65536;
        }
        int i24 = i14;
        if ((i13 & 306783379) == 306783378 && (i23 & 306783379) == 306783378 && (i24 & 74753) == 74752 && c5155q.m8487E()) {
            c5155q.m8500S();
            str6 = str;
            c5155q4 = c5155q;
        } else {
            C5112U c5112u2 = C5145l.f20694a;
            C2880c2 c2880c2 = C2880c2.f10210a;
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C2880c2.f10145N, c5155q);
            int i25 = (episodeItem == null || !z10) ? 0 : 1;
            C0396I m974a = AbstractC0400M.m974a(0, 3, c5155q);
            c5155q.m8506Y(1849434622);
            Object m8497O2 = c5155q.m8497O();
            if (m8497O2 == c5112u2) {
                m8497O2 = new C3699w();
                c5155q.m8525i0(m8497O2);
            }
            C3699w c3699w9 = (C3699w) m8497O2;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h == c5112u2) {
                m507h = new C3699w();
                c5155q.m8525i0(m507h);
            }
            C3699w c3699w10 = (C3699w) m507h;
            Object m507h2 = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h2 == c5112u2) {
                m507h2 = new C3699w();
                c5155q.m8525i0(m507h2);
            }
            C3699w c3699w11 = (C3699w) m507h2;
            Object m507h3 = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h3 == c5112u2) {
                m507h3 = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q.m8525i0(m507h3);
            }
            InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) m507h3;
            c5155q.m8536q(false);
            Boolean valueOf = Boolean.valueOf(z8);
            c5155q.m8506Y(-1224400529);
            int i26 = i13 & 3670016;
            boolean z20 = i26 == 1048576;
            Object m8497O3 = c5155q.m8497O();
            if (z20 || m8497O3 == c5112u2) {
                C5155q c5155q6 = c5155q;
                i15 = i13;
                interfaceC5122Z = m8606z;
                c3699w3 = c3699w9;
                c0396i = m974a;
                interfaceC5122Z2 = interfaceC5122Z3;
                i16 = 1;
                m8497O3 = new C4090L1(z8, c3699w10, c3699w11, interfaceC5122Z2, null);
                c3699w4 = c3699w11;
                c5155q6.m8525i0(m8497O3);
                c5155q2 = c5155q6;
            } else {
                i15 = i13;
                c5155q2 = c5155q;
                interfaceC5122Z = m8606z;
                c3699w3 = c3699w9;
                c0396i = m974a;
                interfaceC5122Z2 = interfaceC5122Z3;
                i16 = 1;
                c3699w4 = c3699w11;
            }
            c5155q2.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O3, c5155q2, valueOf);
            c5155q2.m8506Y(-1633490746);
            int i27 = i23 & 896;
            boolean z21 = i27 == 256;
            Object m8497O4 = c5155q2.m8497O();
            if (z21 || m8497O4 == c5112u2) {
                z11 = false;
                m8497O4 = new C4165l1(0, interfaceC5042c3, interfaceC5122Z2);
                c5155q2.m8525i0(m8497O4);
            } else {
                z11 = false;
            }
            InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O4;
            c5155q2.m8536q(z11);
            C3699w c3699w12 = list2.size() > i16 ? c3699w2 : c3699w;
            boolean z22 = i8 >= 30;
            C3699w c3699w13 = z8 ? null : z22 ? c3699w3 : c3699w12;
            Object m8497O5 = c5155q2.m8497O();
            if (m8497O5 == c5112u2) {
                m8497O5 = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q2), c5155q2);
            }
            C10207e c10207e2 = ((C5171y) m8497O5).f20858m;
            EpisodeItem episodeItem2 = (EpisodeItem) AbstractC1147p.m2301M0(list);
            String pipeId = episodeItem2 != null ? episodeItem2.getPipeId() : null;
            int size = list.size();
            c5155q2.m8506Y(-1633490746);
            boolean m8520g2 = c5155q2.m8520g(pipeId) | c5155q2.m8516e(size);
            Object m8497O6 = c5155q2.m8497O();
            if (m8520g2 || m8497O6 == c5112u2) {
                int size2 = list.size();
                ArrayList arrayList2 = new ArrayList(size2);
                int i28 = 0;
                while (i28 < size2) {
                    arrayList2.add(new C3699w());
                    i28++;
                    i27 = i27;
                }
                i17 = i27;
                c5155q2.m8525i0(arrayList2);
                obj = arrayList2;
            } else {
                i17 = i27;
                obj = m8497O6;
            }
            List list7 = (List) obj;
            c5155q2.m8536q(false);
            EpisodeItem episodeItem3 = (EpisodeItem) AbstractC1147p.m2301M0(list);
            String pipeId2 = episodeItem3 != null ? episodeItem3.getPipeId() : null;
            c5155q2.m8506Y(5004770);
            boolean m8520g3 = c5155q2.m8520g(pipeId2);
            Object m8497O7 = c5155q2.m8497O();
            if (m8520g3 || m8497O7 == c5112u2) {
                if (str4 != null) {
                    Iterator it = list.iterator();
                    int i29 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i29 = -1;
                            break;
                        } else if (AbstractC5444k.m9023c(((EpisodeItem) it.next()).getPipeId(), str4)) {
                            break;
                        } else {
                            i29++;
                        }
                    }
                    Integer valueOf2 = Integer.valueOf(i29);
                    if (!(i29 >= 0)) {
                        valueOf2 = null;
                    }
                    if (valueOf2 != null) {
                        i18 = valueOf2.intValue();
                        m8497O7 = AbstractC5157r.m8562Q(i18);
                        c5155q2.m8525i0(m8497O7);
                    }
                }
                i18 = 0;
                m8497O7 = AbstractC5157r.m8562Q(i18);
                c5155q2.m8525i0(m8497O7);
            }
            C5130d0 c5130d03 = (C5130d0) m8497O7;
            c5155q2.m8536q(false);
            List list8 = list;
            C3699w c3699w14 = c3699w4;
            ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(list8, 10));
            Iterator it2 = list8.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((EpisodeItem) it2.next()).getPipeId());
            }
            Integer valueOf3 = Integer.valueOf(i25);
            c5155q2.m8506Y(-1224400529);
            C3699w c3699w15 = c3699w13;
            int i30 = i15 & 234881024;
            int i31 = i25;
            boolean m8524i = ((i23 & 29360128) == 8388608) | c5155q2.m8524i(list) | (i30 == 67108864 || ((i15 & 134217728) != 0 && c5155q2.m8524i(c0799b))) | c5155q2.m8520g(c0396i) | c5155q2.m8516e(i31);
            Object m8497O8 = c5155q2.m8497O();
            if (m8524i || m8497O8 == c5112u2) {
                C0396I c0396i5 = c0396i;
                c10207e = c10207e2;
                c0396i2 = c0396i5;
                c3699w5 = c3699w3;
                list3 = list8;
                i19 = i30;
                i20 = i23;
                c3699w6 = c3699w15;
                i21 = i31;
                c5112u = c5112u2;
                m8497O8 = new C4093M1(str4, list, c0799b, c0396i2, i21, null);
                list4 = list;
                c5155q2.m8525i0(m8497O8);
            } else {
                C0396I c0396i6 = c0396i;
                c10207e = c10207e2;
                c0396i2 = c0396i6;
                c3699w5 = c3699w3;
                list3 = list8;
                i19 = i30;
                i20 = i23;
                c3699w6 = c3699w15;
                i21 = i31;
                c5112u = c5112u2;
                list4 = list;
            }
            c5155q2.m8536q(false);
            AbstractC5157r.m8586h(arrayList3, valueOf3, (InterfaceC5044e) m8497O8, c5155q2);
            EpisodeItem episodeItem4 = (EpisodeItem) AbstractC1147p.m2301M0(list4);
            String pipeId3 = episodeItem4 != null ? episodeItem4.getPipeId() : null;
            c5155q2.m8506Y(5004770);
            boolean m8520g4 = c5155q2.m8520g(pipeId3);
            Object m8497O9 = c5155q2.m8497O();
            if (m8520g4 || m8497O9 == c5112u) {
                m8497O9 = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q2.m8525i0(m8497O9);
            }
            InterfaceC5122Z interfaceC5122Z4 = (InterfaceC5122Z) m8497O9;
            c5155q2.m8536q(false);
            ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(list3, 10));
            Iterator it3 = list3.iterator();
            while (it3.hasNext()) {
                arrayList4.add(((EpisodeItem) it3.next()).getPipeId());
            }
            c5155q2.m8506Y(-1224400529);
            boolean m8524i2 = ((i20 & 3670016) == 1048576) | c5155q2.m8524i(list4) | c5155q2.m8520g(interfaceC5122Z4) | c5155q2.m8520g(c0396i2) | c5155q2.m8516e(i21) | c5155q2.m8524i(list7);
            Object m8497O10 = c5155q2.m8497O();
            if (m8524i2 || m8497O10 == c5112u) {
                C0396I c0396i7 = c0396i2;
                int i32 = i21;
                c3699w7 = c3699w14;
                z12 = z8;
                List list9 = list4;
                C4096N1 c4096n1 = new C4096N1(str3, c0396i7, i32, list7, list9, interfaceC5122Z4, null);
                str5 = str3;
                list5 = list7;
                list4 = list9;
                c0396i2 = c0396i7;
                i21 = i32;
                c5155q2.m8525i0(c4096n1);
                m8497O10 = c4096n1;
            } else {
                str5 = str3;
                list5 = list7;
                c3699w7 = c3699w14;
                z12 = z8;
            }
            c5155q2.m8536q(false);
            AbstractC5157r.m8586h(arrayList4, str5, (InterfaceC5044e) m8497O10, c5155q2);
            c5155q2.m8506Y(-1224400529);
            boolean m8524i3 = c5155q2.m8524i(list4) | c5155q2.m8520g(c5130d03) | c5155q2.m8524i(c10207e) | c5155q2.m8520g(c0396i2) | c5155q2.m8516e(i21) | c5155q2.m8524i(list5);
            Object m8497O11 = c5155q2.m8497O();
            if (m8524i3 || m8497O11 == c5112u) {
                c5130d0 = c5130d03;
                C4168m1 c4168m1 = new C4168m1(list4, c10207e, c5130d0, c0396i2, i21, list5);
                c0396i3 = c0396i2;
                list6 = list5;
                c5155q2.m8525i0(c4168m1);
                m8497O11 = c4168m1;
            } else {
                c0396i3 = c0396i2;
                list6 = list5;
                c5130d0 = c5130d03;
            }
            InterfaceC5042c interfaceC5042c9 = (InterfaceC5042c) m8497O11;
            c5155q2.m8536q(false);
            C7735n c7735n3 = C7735n.f31624m;
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(c7735n3, 1.0f);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q2, 0);
            int i33 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10214e);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            C5130d0 c5130d04 = c5130d0;
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q2, m591a);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q2.f20739O) {
                c0396i4 = c0396i3;
            } else {
                c0396i4 = c0396i3;
            }
            AbstractC10303E.m16437A(i33, c5155q2, i33, c1386i3);
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c);
            c5155q2.m8506Y(-2090870666);
            if (z12 || z22) {
                InterfaceC7738q m10214e2 = AbstractC6079e.m10214e(c7735n3, 1.0f);
                c5155q2.m8506Y(-1633490746);
                boolean z23 = i26 == 1048576;
                Object m8497O12 = c5155q2.m8497O();
                if (z23 || m8497O12 == c5112u) {
                    c3699w8 = c3699w5;
                    z13 = false;
                    m8497O12 = new C4171n1(z12, c3699w8, 0);
                    c5155q2.m8525i0(m8497O12);
                } else {
                    c3699w8 = c3699w5;
                    z13 = false;
                }
                c5155q2.m8536q(z13);
                InterfaceC7738q m15002C = AbstractC8970b.m15002C(AbstractC6567a.m11595b(C12293a.f51930c, z8 ? null : c3699w12, AbstractC6070f.m10182a(AbstractC6093a.m10256a(m10214e2, (InterfaceC5042c) m8497O12))), AbstractC8970b.m15009J(c5155q2));
                float f8 = f15105a;
                InterfaceC7738q m10201l = AbstractC6075a.m10201l(m15002C, f8, 0.0f, f8, 0.0f, 10);
                C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(8), C7723b.f31609w, c5155q2, 54);
                int i34 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, m10201l);
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8532m(c1388j);
                } else {
                    c5155q2.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i, c5155q2, m589b);
                AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n2);
                if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i34))) {
                    AbstractC10303E.m16437A(i34, c5155q2, i34, c1386i3);
                }
                AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c2);
                if (z8) {
                    c5155q2.m8506Y(-1452432369);
                    int i35 = i20 & 112;
                    C5155q c5155q7 = c5155q2;
                    AbstractC3673N.m6832a(str, interfaceC5042c2, "Find episode number or title", AbstractC6079e.m10225p(c7735n3, 360), null, 3, interfaceC5040a, null, null, null, c3699w10, false, true, Boolean.valueOf(z8), 0.0f, null, c5155q7, ((i15 >> 15) & 14) | 200064 | i35, ((i15 >> 9) & 7168) | 390, 52112);
                    str6 = str;
                    c5155q7.m8506Y(-1633490746);
                    boolean m8520g5 = c5155q7.m8520g(interfaceC5040a) | (i35 == 32);
                    Object m8497O13 = c5155q7.m8497O();
                    if (m8520g5 || m8497O13 == c5112u) {
                        m8497O13 = new C4174o1(interfaceC5042c2, interfaceC5040a);
                        c5155q7.m8525i0(m8497O13);
                    }
                    c5155q7.m8536q(false);
                    c7735n = c7735n3;
                    m7276e(54, 24, (InterfaceC5040a) m8497O13, c5155q7, null, "Done", false, false);
                    c5155q7.m8536q(false);
                    c5155q3 = c5155q7;
                    interfaceC5042c8 = interfaceC5042c9;
                    c5130d02 = c5130d04;
                    i22 = 256;
                    z14 = false;
                } else {
                    str6 = str;
                    C5155q c5155q8 = c5155q2;
                    c5130d02 = c5130d04;
                    c7735n = c7735n3;
                    c5155q8.m8506Y(-1451556774);
                    if (z22) {
                        c5155q8.m8506Y(91730653);
                        int size3 = arrayList.size();
                        int i36 = 0;
                        int i37 = 0;
                        while (i36 < size3) {
                            Object obj2 = arrayList.get(i36);
                            int i38 = i36 + 1;
                            int i39 = i37 + 1;
                            if (i37 < 0) {
                                AbstractC1148q.m2353p0();
                                throw null;
                            }
                            String str8 = (String) obj2;
                            boolean z24 = i37 == i9;
                            c5155q8.m8506Y(-1633490746);
                            int i40 = size3;
                            boolean m8516e = ((i20 & 14) == 4) | c5155q8.m8516e(i37);
                            Object m8497O14 = c5155q8.m8497O();
                            if (m8516e || m8497O14 == c5112u) {
                                z15 = false;
                                m8497O14 = new C4177p1(i37, 0, interfaceC5042c);
                                c5155q8.m8525i0(m8497O14);
                            } else {
                                z15 = false;
                            }
                            InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m8497O14;
                            c5155q8.m8536q(z15);
                            if (i37 == i9) {
                                str7 = str8;
                                c7735n2 = AbstractC6567a.m11596c(c7735n, c3699w8);
                            } else {
                                str7 = str8;
                                c7735n2 = c7735n;
                            }
                            m7276e(0, 16, interfaceC5040a2, c5155q8, c7735n2, str7, z24, false);
                            i36 = i38;
                            i37 = i39;
                            size3 = i40;
                            c3699w8 = c3699w8;
                        }
                        interfaceC5042c8 = interfaceC5042c9;
                        c5155q8.m8536q(false);
                        boolean z25 = !AbstractC7049p.m12354c1(str6);
                        c5155q8.m8506Y(5004770);
                        boolean z26 = i17 == 256;
                        Object m8497O15 = c5155q8.m8497O();
                        if (z26 || m8497O15 == c5112u) {
                            m8497O15 = new C3974x1(interfaceC5042c3, 4);
                            c5155q8.m8525i0(m8497O15);
                        }
                        z14 = false;
                        c5155q8.m8536q(false);
                        InterfaceC7738q m11596c = AbstractC6567a.m11596c(c7735n, c3699w7);
                        i22 = 256;
                        m7276e(6, 16, (InterfaceC5040a) m8497O15, c5155q8, m11596c, "Find", z25, false);
                    } else {
                        interfaceC5042c8 = interfaceC5042c9;
                        i22 = 256;
                        z14 = false;
                    }
                    c5155q3 = c5155q8;
                    c5155q3.m8536q(z14);
                }
                c5155q3.m8536q(true);
            } else {
                C5155q c5155q9 = c5155q2;
                c7735n = c7735n3;
                c5155q3 = c5155q9;
                str6 = str;
                interfaceC5042c8 = interfaceC5042c9;
                c5130d02 = c5130d04;
                i22 = 256;
                z14 = false;
            }
            c5155q3.m8536q(z14);
            if (list.isEmpty()) {
                c5155q4 = c5155q3;
                if (!AbstractC7049p.m12354c1(str6)) {
                    c5155q4.m8506Y(-2090649342);
                    m7282k("No episode matches “" + str6 + "”.", c5155q4, 0);
                    c5155q4.m8536q(false);
                } else if (z9) {
                    c5155q4.m8506Y(-2090646921);
                    m7282k("Loading episodes…", c5155q4, 6);
                    c5155q4.m8536q(false);
                } else {
                    c5155q4.m8506Y(-2090644913);
                    m7282k("Episode information is not available yet.", c5155q4, 6);
                    c5155q4.m8536q(false);
                }
            } else {
                c5155q3.m8506Y(-388752834);
                InterfaceC7738q m10269b = AbstractC6097a.m10269b(AbstractC6075a.m10201l(AbstractC6079e.m10214e(c7735n, 1.0f), 0.0f, 8, 0.0f, 0.0f, 13), new C0275F(2, interfaceC5042c8));
                c5155q3.m8506Y(-1633490746);
                boolean m8524i4 = c5155q3.m8524i(list6) | c5155q3.m8520g(c5130d02);
                Object m8497O16 = c5155q3.m8497O();
                if (m8524i4 || m8497O16 == c5112u) {
                    z16 = false;
                    m8497O16 = new C4180q1(false ? 1 : 0, c5130d02, list6);
                    c5155q3.m8525i0(m8497O16);
                } else {
                    z16 = false;
                }
                c5155q3.m8536q(z16);
                InterfaceC7738q m11595b = AbstractC6567a.m11595b(C12293a.f51930c, c3699w6, AbstractC6070f.m10182a(AbstractC6093a.m10256a(m10269b, (InterfaceC5042c) m8497O16)));
                float f9 = 6;
                float f10 = f15105a;
                C0253r0 c0253r02 = new C0253r0(f10, f9, f10, f9);
                C0230g m577h = AbstractC0240l.m577h(16);
                c5155q3.m8506Y(-1224400529);
                final InterfaceC5122Z interfaceC5122Z5 = interfaceC5122Z;
                int i41 = i20;
                boolean m8520g6 = ((i15 & 29360128) == 8388608) | ((i24 & 57344) == 16384) | c5155q3.m8520g(interfaceC5122Z5) | ((i41 & 7168) == 2048) | ((i24 & 458752) == 131072) | c5155q3.m8524i(list);
                int i42 = i15;
                if ((i42 & 896) != i22) {
                    if ((i42 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0) {
                        media2 = media;
                    } else {
                        media2 = media;
                    }
                    z17 = false;
                    boolean z27 = m8520g6 | z17;
                    if (i19 == 67108864) {
                        if ((i42 & 134217728) != 0) {
                            c0799b2 = c0799b;
                        } else {
                            c0799b2 = c0799b;
                        }
                        z18 = false;
                        m8520g = z27 | z18 | ((i41 & 57344) == 16384) | ((i41 & 458752) == 131072) | c5155q3.m8520g(c5130d02) | c5155q3.m8524i(list6);
                        m8497O = c5155q3.m8497O();
                        if (!m8520g || m8497O == c5112u) {
                            c0253r0 = c0253r02;
                            final C0799B c0799b3 = c0799b2;
                            final C5130d0 c5130d05 = c5130d02;
                            final Media media3 = media2;
                            final List list10 = list6;
                            interfaceC7738q = m11595b;
                            z19 = false;
                            c5155q5 = c5155q;
                            InterfaceC5042c interfaceC5042c10 = new InterfaceC5042c() { // from class: S4.r1
                                @Override // p186V6.InterfaceC5042c
                                /* renamed from: c */
                                public final Object mo350c(Object obj3) {
                                    InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj3;
                                    AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyRow");
                                    EpisodeItem episodeItem5 = episodeItem;
                                    String str9 = str2;
                                    InterfaceC5042c interfaceC5042c11 = interfaceC5042c4;
                                    InterfaceC5122Z interfaceC5122Z6 = interfaceC5122Z5;
                                    boolean z28 = z10;
                                    if (z28 && episodeItem5 != null) {
                                        AbstractC0203L.m501b(interfaceC0425y, episodeItem5.getPipeId(), new C6928a(new C3869c1(2, episodeItem5, str9, interfaceC5042c11, interfaceC5122Z6, false), true, -223733793), 2);
                                    }
                                    C2715b c2715b = new C2715b(11);
                                    List list11 = list;
                                    interfaceC0425y.mo988c(list11.size(), new C0513u(c2715b, 20, list11), new C4108S(2, list11, false), new C6928a(new C4102P1(list11, media3, str9, c0799b3, interfaceC5042c5, interfaceC5042c6, c5130d05, interfaceC5042c11, list10, interfaceC5122Z6), true, -1091073711));
                                    if (!z28 && episodeItem5 != null) {
                                        AbstractC0203L.m501b(interfaceC0425y, episodeItem5.getPipeId(), new C6928a(new C3869c1(2, episodeItem5, str9, interfaceC5042c11, interfaceC5122Z6, false), true, -223733793), 2);
                                    }
                                    return C0900B.f3255a;
                                }
                            };
                            c5155q5.m8525i0(interfaceC5042c10);
                            m8497O = interfaceC5042c10;
                        } else {
                            c5155q5 = c5155q3;
                            c0253r0 = c0253r02;
                            interfaceC7738q = m11595b;
                            z19 = false;
                        }
                        c5155q5.m8536q(z19);
                        C5155q c5155q10 = c5155q5;
                        AbstractC12295c.m19527d(interfaceC7738q, c0396i4, c0253r0, false, m577h, null, null, false, (InterfaceC5042c) m8497O, c5155q10, 24960, 232);
                        c5155q4 = c5155q10;
                        c5155q4.m8536q(z19);
                    } else {
                        c0799b2 = c0799b;
                    }
                    z18 = true;
                    m8520g = z27 | z18 | ((i41 & 57344) == 16384) | ((i41 & 458752) == 131072) | c5155q3.m8520g(c5130d02) | c5155q3.m8524i(list6);
                    m8497O = c5155q3.m8497O();
                    if (m8520g) {
                    }
                    c0253r0 = c0253r02;
                    final C0799B c0799b32 = c0799b2;
                    final C5130d0 c5130d052 = c5130d02;
                    final Media media32 = media2;
                    final List list102 = list6;
                    interfaceC7738q = m11595b;
                    z19 = false;
                    c5155q5 = c5155q;
                    InterfaceC5042c interfaceC5042c102 = new InterfaceC5042c() { // from class: S4.r1
                        @Override // p186V6.InterfaceC5042c
                        /* renamed from: c */
                        public final Object mo350c(Object obj3) {
                            InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj3;
                            AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyRow");
                            EpisodeItem episodeItem5 = episodeItem;
                            String str9 = str2;
                            InterfaceC5042c interfaceC5042c11 = interfaceC5042c4;
                            InterfaceC5122Z interfaceC5122Z6 = interfaceC5122Z5;
                            boolean z28 = z10;
                            if (z28 && episodeItem5 != null) {
                                AbstractC0203L.m501b(interfaceC0425y, episodeItem5.getPipeId(), new C6928a(new C3869c1(2, episodeItem5, str9, interfaceC5042c11, interfaceC5122Z6, false), true, -223733793), 2);
                            }
                            C2715b c2715b = new C2715b(11);
                            List list11 = list;
                            interfaceC0425y.mo988c(list11.size(), new C0513u(c2715b, 20, list11), new C4108S(2, list11, false), new C6928a(new C4102P1(list11, media32, str9, c0799b32, interfaceC5042c5, interfaceC5042c6, c5130d052, interfaceC5042c11, list102, interfaceC5122Z6), true, -1091073711));
                            if (!z28 && episodeItem5 != null) {
                                AbstractC0203L.m501b(interfaceC0425y, episodeItem5.getPipeId(), new C6928a(new C3869c1(2, episodeItem5, str9, interfaceC5042c11, interfaceC5122Z6, false), true, -223733793), 2);
                            }
                            return C0900B.f3255a;
                        }
                    };
                    c5155q5.m8525i0(interfaceC5042c102);
                    m8497O = interfaceC5042c102;
                    c5155q5.m8536q(z19);
                    C5155q c5155q102 = c5155q5;
                    AbstractC12295c.m19527d(interfaceC7738q, c0396i4, c0253r0, false, m577h, null, null, false, (InterfaceC5042c) m8497O, c5155q102, 24960, 232);
                    c5155q4 = c5155q102;
                    c5155q4.m8536q(z19);
                } else {
                    media2 = media;
                }
                z17 = true;
                boolean z272 = m8520g6 | z17;
                if (i19 == 67108864) {
                }
                z18 = true;
                m8520g = z272 | z18 | ((i41 & 57344) == 16384) | ((i41 & 458752) == 131072) | c5155q3.m8520g(c5130d02) | c5155q3.m8524i(list6);
                m8497O = c5155q3.m8497O();
                if (m8520g) {
                }
                c0253r0 = c0253r02;
                final C0799B c0799b322 = c0799b2;
                final C5130d0 c5130d0522 = c5130d02;
                final Media media322 = media2;
                final List list1022 = list6;
                interfaceC7738q = m11595b;
                z19 = false;
                c5155q5 = c5155q;
                InterfaceC5042c interfaceC5042c1022 = new InterfaceC5042c() { // from class: S4.r1
                    @Override // p186V6.InterfaceC5042c
                    /* renamed from: c */
                    public final Object mo350c(Object obj3) {
                        InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj3;
                        AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyRow");
                        EpisodeItem episodeItem5 = episodeItem;
                        String str9 = str2;
                        InterfaceC5042c interfaceC5042c11 = interfaceC5042c4;
                        InterfaceC5122Z interfaceC5122Z6 = interfaceC5122Z5;
                        boolean z28 = z10;
                        if (z28 && episodeItem5 != null) {
                            AbstractC0203L.m501b(interfaceC0425y, episodeItem5.getPipeId(), new C6928a(new C3869c1(2, episodeItem5, str9, interfaceC5042c11, interfaceC5122Z6, false), true, -223733793), 2);
                        }
                        C2715b c2715b = new C2715b(11);
                        List list11 = list;
                        interfaceC0425y.mo988c(list11.size(), new C0513u(c2715b, 20, list11), new C4108S(2, list11, false), new C6928a(new C4102P1(list11, media322, str9, c0799b322, interfaceC5042c5, interfaceC5042c6, c5130d0522, interfaceC5042c11, list1022, interfaceC5122Z6), true, -1091073711));
                        if (!z28 && episodeItem5 != null) {
                            AbstractC0203L.m501b(interfaceC0425y, episodeItem5.getPipeId(), new C6928a(new C3869c1(2, episodeItem5, str9, interfaceC5042c11, interfaceC5122Z6, false), true, -223733793), 2);
                        }
                        return C0900B.f3255a;
                    }
                };
                c5155q5.m8525i0(interfaceC5042c1022);
                m8497O = interfaceC5042c1022;
                c5155q5.m8536q(z19);
                C5155q c5155q1022 = c5155q5;
                AbstractC12295c.m19527d(interfaceC7738q, c0396i4, c0253r0, false, m577h, null, null, false, (InterfaceC5042c) m8497O, c5155q1022, 24960, 232);
                c5155q4 = c5155q1022;
                c5155q4.m8536q(z19);
            }
            c5155q4.m8536q(true);
        }
        C5154p0 m8541v = c5155q4.m8541v();
        if (m8541v != null) {
            final String str9 = str6;
            m8541v.f20721d = new InterfaceC5044e() { // from class: S4.s1
                /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, java.util.Map] */
                @Override // p186V6.InterfaceC5044e
                /* renamed from: i */
                public final Object mo3i(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int m8587h0 = AbstractC5157r.m8587h0(i11 | 1);
                    int m8587h02 = AbstractC5157r.m8587h0(i12);
                    List list11 = list;
                    Media media4 = media;
                    ArrayList arrayList5 = arrayList;
                    List list12 = list2;
                    ?? r52 = map;
                    EpisodeItem episodeItem5 = episodeItem;
                    boolean z28 = z10;
                    AbstractC4107R1.m7281j(list11, i8, media4, arrayList5, i9, str9, z8, str2, c0799b, z9, interfaceC5042c, interfaceC5042c2, interfaceC5042c3, interfaceC5042c4, interfaceC5042c5, interfaceC5042c6, str3, str4, c3699w, list12, r52, i10, interfaceC5042c7, c3699w2, episodeItem5, z28, (C5155q) obj3, m8587h0, m8587h02);
                    return C0900B.f3255a;
                }
            };
        }
    }

    /* renamed from: k */
    public static final void m7282k(String str, C5155q c5155q, int i8) {
        int i9;
        c5155q.m8509a0(-564501433);
        if ((i8 & 6) == 0) {
            i9 = i8 | (c5155q.m8520g(str) ? 4 : 2);
        } else {
            i9 = i8;
        }
        if ((i9 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC4237E3.m7395b(str, AbstractC6075a.m10198i(C7735n.f31624m, f15105a, 34), C10548x.m17061c(0.58f, C10548x.f44717e), 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, (i9 & 14) | 432, 0, 131064);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4201x1(i8, 0, str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x01b2  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7283l(EpisodeItem episodeItem, boolean z8, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        int i9;
        String str;
        String obj;
        Object obj2;
        long j8;
        C7735n c7735n;
        long j9;
        String str2;
        boolean z9;
        boolean z10;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(1330658146);
        if ((i8 & 6) == 0) {
            i9 = (c5155q2.m8520g(episodeItem) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q2.m8522h(z8) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q2.m8520g(interfaceC7738q) ? 256 : 128;
        }
        if ((i9 & 147) == 146 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C7735n c7735n2 = C7735n.f31624m;
            InterfaceC7738q m10225p = AbstractC6079e.m10225p(interfaceC7738q, 760);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q2, 0);
            int i10 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10225p);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m591a);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            StringBuilder sb = new StringBuilder("E");
            sb.append(episodeItem.getDisplayNumber());
            String distinctTitle = episodeItem.getDistinctTitle();
            if (distinctTitle != null) {
                sb.append(" - ");
                sb.append(distinctTitle);
            }
            AbstractC4237E3.m7395b(sb.toString(), null, C10548x.f44717e, AbstractC3488b.m6368I(26), C4871t.f19475v, null, 0L, null, AbstractC3488b.m6368I(30), 2, false, 1, 0, null, null, c5155q, 200064, 3126, 119762);
            C1326d m7859A = AbstractC4759u.m7859A();
            Long airingAt = episodeItem.getAiringAt();
            if (airingAt == null || !z8) {
                airingAt = null;
            }
            if (airingAt != null) {
                long longValue = airingAt.longValue();
                ZonedDateTime atZone = Instant.ofEpochSecond(longValue).atZone(ZoneId.systemDefault());
                Locale locale = Locale.US;
                String format = atZone.format(DateTimeFormatter.ofPattern("h:mm a", locale));
                m7859A.add(longValue > System.currentTimeMillis() / ((long) 1000) ? AbstractC5147m.m8444o("Airs ", atZone.format(DateTimeFormatter.ofPattern("EEE, MMM d", locale)), " at ", format) : AbstractC5147m.m8427F("Aired at ", format));
            } else {
                String airDate = episodeItem.getAirDate();
                if (airDate != null && (obj = AbstractC7049p.m12333E1(airDate).toString()) != null) {
                    String m12332D1 = AbstractC7049p.m12332D1(10, obj);
                    if (m12332D1.length() != 10) {
                        m12332D1 = null;
                    }
                    if (m12332D1 != null) {
                        try {
                            obj2 = LocalDate.parse(m12332D1);
                        } catch (Throwable th) {
                            obj2 = AbstractC4759u.m7903z(th);
                        }
                        boolean z11 = obj2 instanceof C0913l;
                        Object obj3 = obj2;
                        if (z11) {
                            obj3 = null;
                        }
                        LocalDate localDate = (LocalDate) obj3;
                        if (localDate != null) {
                            str = localDate.format(f15111g);
                            if (str != null) {
                                if (z8) {
                                    str = "Airs ".concat(str);
                                }
                                m7859A.add(str);
                            }
                        }
                    }
                }
                str = null;
                if (str != null) {
                }
            }
            Integer runtime = episodeItem.getRuntime();
            if (runtime != null) {
                if (runtime.intValue() <= 0) {
                    runtime = null;
                }
                if (runtime != null) {
                    m7859A.add(runtime.intValue() + " min");
                }
            }
            if (episodeItem.getFiller()) {
                m7859A.add("Filler");
            }
            if (episodeItem.getDubbed()) {
                m7859A.add("Dub");
            }
            String m2306R0 = AbstractC1147p.m2306R0(AbstractC4759u.m7898t(m7859A), "  •  ", null, null, 0, null, null, 62);
            Double rating = episodeItem.getRating();
            c5155q.m8506Y(-120598243);
            if (AbstractC7049p.m12354c1(m2306R0) && rating == null) {
                c5155q2 = c5155q;
                z9 = true;
                z10 = false;
            } else {
                C7729h c7729h = C7723b.f31609w;
                InterfaceC7738q m10201l = AbstractC6075a.m10201l(c7735n2, 0.0f, 5, 0.0f, 0.0f, 13);
                C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, c7729h, c5155q, 48);
                int i11 = c5155q.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10201l);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j2 = C1390k.f4891b;
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8532m(c1388j2);
                } else {
                    c5155q.m8531l0();
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m589b);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n2);
                C1386i c1386i2 = C1390k.f4896g;
                if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i11))) {
                    AbstractC10303E.m16437A(i11, c5155q, i11, c1386i2);
                }
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c2);
                long j10 = C10548x.f44717e;
                long m17061c = C10548x.m17061c(0.62f, j10);
                c5155q.m8506Y(813633304);
                if (AbstractC7049p.m12354c1(m2306R0)) {
                    j8 = j10;
                    c7735n = c7735n2;
                    j9 = m17061c;
                    c5155q2 = c5155q;
                    str2 = m2306R0;
                } else {
                    j9 = m17061c;
                    c7735n = c7735n2;
                    j8 = j10;
                    str2 = m2306R0;
                    AbstractC4237E3.m7395b(str2, null, j9, AbstractC3488b.m6368I(13), null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 3456, 0, 131058);
                    c5155q2 = c5155q;
                }
                c5155q2.m8536q(false);
                c5155q2.m8506Y(813636888);
                if (rating != null) {
                    c5155q2.m8506Y(813637594);
                    if (AbstractC7049p.m12354c1(str2)) {
                        z10 = false;
                    } else {
                        z10 = false;
                        AbstractC4237E3.m7395b("  •  ", null, j9, AbstractC3488b.m6368I(13), null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 3462, 0, 131058);
                        c5155q2 = c5155q;
                    }
                    c5155q2.m8536q(z10);
                    AbstractC4239F0.m7398b(AbstractC3488b.m6369J(), null, AbstractC6079e.m10221l(c7735n, 14), ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16768a, c5155q2, 432, 0);
                    Locale locale2 = Locale.US;
                    Object[] objArr = new Object[1];
                    objArr[z10 ? 1 : 0] = rating;
                    C7735n c7735n3 = c7735n;
                    z9 = true;
                    AbstractC4237E3.m7395b(String.format(locale2, "%.1f", Arrays.copyOf(objArr, 1)), AbstractC6075a.m10201l(c7735n3, 3, 0.0f, 0.0f, 0.0f, 14), j8, AbstractC3488b.m6368I(13), C4871t.f19475v, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 200112, 0, 131024);
                    c5155q2 = c5155q;
                } else {
                    z9 = true;
                    z10 = false;
                }
                c5155q2.m8536q(z10);
                c5155q2.m8536q(z9);
            }
            c5155q2.m8536q(z10);
            String overview = episodeItem.getOverview();
            if (overview == null || AbstractC7049p.m12354c1(overview)) {
                overview = null;
            }
            c5155q2.m8506Y(-120562003);
            if (overview != null) {
                float f8 = 6;
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                m7272a(overview, f8, new LayoutWeightElement(1.0f, z10), c5155q2, 432);
            }
            c5155q2.m8536q(z10);
            c5155q2.m8536q(z9);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3904j1(episodeItem, z8, interfaceC7738q, i8, 1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0196, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r42.m8497O(), java.lang.Integer.valueOf(r4)) == false) goto L51;
     */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m7284m(C4116U1 c4116u1, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8) {
        int i9;
        char c6;
        C1388j c1388j;
        C1386i c1386i;
        C7735n c7735n;
        String str;
        long j8;
        long m17061c;
        float f8;
        Media media;
        boolean z8;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(1473475389);
        if ((i8 & 6) == 0) {
            i9 = i8 | ((i8 & 8) == 0 ? c5155q2.m8520g(c4116u1) : c5155q2.m8524i(c4116u1) ? 4 : 2);
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q2.m8524i(interfaceC5040a) ? 32 : 16;
        }
        if ((i9 & 19) == 18 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            c5155q2.m8506Y(1849434622);
            Object m8497O = c5155q2.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = AbstractC5157r.m8564S(Boolean.FALSE, C5112U.f20651r);
                c5155q2.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
            c5155q2.m8536q(false);
            C5115V0 c5115v0 = AbstractC4380k0.f16860a;
            long j9 = ((C4370i0) c5155q2.m8530l(c5115v0)).f16768a;
            InterfaceC5113U0 m18591b = AbstractC11371g.m18591b(((Boolean) interfaceC5122Z.getValue()).booleanValue() ? 1.045f : 1.0f, null, "tv-related-card-scale", c5155q2, 3072, 22);
            C7735n c7735n2 = C7735n.f31624m;
            InterfaceC7738q m16142u0 = AbstractC10108l.m16142u0(AbstractC7739r.m13361d(AbstractC6079e.m10216g(AbstractC6079e.m10225p(c7735n2, f15112h), f15113i), ((Boolean) interfaceC5122Z.getValue()).booleanValue() ? 1.0f : 0.0f), ((Number) m18591b.getValue()).floatValue());
            c5155q2.m8506Y(5004770);
            Object m8497O2 = c5155q2.m8497O();
            if (m8497O2 == c5112u) {
                m8497O2 = new C3010F(23, interfaceC5122Z);
                c5155q2.m8525i0(m8497O2);
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m10258c = AbstractC6093a.m10258c(m16142u0, (InterfaceC5042c) m8497O2);
            boolean booleanValue = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
            C1522f c1522f = AbstractC3662C.f13289a;
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC3682f.m6848a(m10258c, booleanValue, c1522f, 0.0f, c5155q, 0, 4), c1522f);
            Media media2 = c4116u1.f15188a;
            InterfaceC7738q m10179e = AbstractC6065a.m10179e(m16047N, false, AbstractC5147m.m8427F("Open ", media2.getTitle().getPreferred()), null, interfaceC5040a, 5);
            long j10 = ((C4370i0) c5155q.m8530l(c5115v0)).f16785r;
            C2792A c2792a = AbstractC10513V.f44630a;
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(m10179e, j10, c2792a);
            C7730i c7730i = C7723b.f31599m;
            InterfaceC0997J m587e = AbstractC0254s.m587e(c7730i, false);
            int i10 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10176b);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j2 = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j2);
            } else {
                c5155q.m8531l0();
            }
            C1386i c1386i2 = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i2, c5155q, m587e);
            C1386i c1386i3 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i3, c5155q, m8533n);
            C1386i c1386i4 = C1390k.f4896g;
            if (c5155q.f20739O) {
                c6 = 2;
            } else {
                c6 = 2;
            }
            AbstractC10303E.m16437A(i10, c5155q, i10, c1386i4);
            C1386i c1386i5 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i5, c5155q, m13360c);
            String bannerImage = media2.getBannerImage();
            if (bannerImage == null) {
                bannerImage = media2.getCoverImage().getBest();
            }
            FillElement fillElement = AbstractC6079e.f24408c;
            C5155q c5155q3 = c5155q;
            AbstractC7585p.m13184c(bannerImage, null, fillElement, new C7730i(0.0f, -0.45f), C1029i.f3679a, c5155q3, 1573296, 3992);
            Float valueOf = Float.valueOf(0.0f);
            long j11 = C10548x.f44714b;
            C0911j c0911j = new C0911j(valueOf, new C10548x(C10548x.m17061c(0.94f, j11)));
            C0911j c0911j2 = new C0911j(Float.valueOf(0.5f), new C10548x(C10548x.m17061c(((Boolean) interfaceC5122Z.getValue()).booleanValue() ? 0.68f : 0.78f, j11)));
            C0911j c0911j3 = new C0911j(Float.valueOf(1.0f), new C10548x(C10548x.m17061c(((Boolean) interfaceC5122Z.getValue()).booleanValue() ? 0.1f : 0.35f, j11)));
            C0911j[] c0911jArr = new C0911j[3];
            c0911jArr[0] = c0911j;
            c0911jArr[1] = c0911j2;
            c0911jArr[c6] = c0911j3;
            AbstractC0254s.m583a(AbstractC6065a.m10175a(fillElement, C2792A.m5114t(c0911jArr, 0.0f, 0.0f, 14)), c5155q3, 0);
            InterfaceC7738q m10200k = AbstractC6075a.m10200k(fillElement, 18, 14, 28, 16);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q3, 0);
            int i11 = c5155q3.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q3.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q3, m10200k);
            c5155q3.m8513c0();
            if (c5155q3.f20739O) {
                c1388j = c1388j2;
                c5155q3.m8532m(c1388j);
            } else {
                c1388j = c1388j2;
                c5155q3.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i2, c5155q3, m591a);
            AbstractC5157r.m8579d0(c1386i3, c5155q3, m8533n2);
            if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i11))) {
                c1386i = c1386i4;
                AbstractC10303E.m16437A(i11, c5155q3, i11, c1386i);
            } else {
                c1386i = c1386i4;
            }
            AbstractC5157r.m8579d0(c1386i5, c5155q3, m13360c2);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q3, 48);
            int i12 = c5155q3.f20740P;
            InterfaceC5142j0 m8533n3 = c5155q3.m8533n();
            InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q3, c7735n2);
            c5155q3.m8513c0();
            if (c5155q3.f20739O) {
                c5155q3.m8532m(c1388j);
            } else {
                c5155q3.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i2, c5155q3, m589b);
            AbstractC5157r.m8579d0(c1386i3, c5155q3, m8533n3);
            if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i12))) {
                AbstractC10303E.m16437A(i12, c5155q3, i12, c1386i);
            }
            AbstractC5157r.m8579d0(c1386i5, c5155q3, m13360c3);
            c5155q3.m8506Y(-1145878850);
            String str2 = c4116u1.f15190c;
            if (str2 == null) {
                c7735n = c7735n2;
                media = media2;
            } else {
                C1522f m3266b = AbstractC1523g.m3266b(6);
                c7735n = c7735n2;
                InterfaceC7738q m16047N2 = AbstractC10102f.m16047N(AbstractC6075a.m10201l(c7735n2, 0.0f, 0.0f, 8, 0.0f, 11), m3266b);
                if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                    j8 = j9;
                    str = str2;
                    m17061c = C10548x.m17061c(0.24f, j8);
                } else {
                    str = str2;
                    j8 = j9;
                    m17061c = C10548x.m17061c(0.1f, C10548x.f44717e);
                }
                InterfaceC7738q m10176b2 = AbstractC6065a.m10176b(m16047N2, m17061c, c2792a);
                float f9 = 1;
                if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                    f8 = 0.5f;
                } else {
                    j8 = C10548x.f44717e;
                    f8 = 0.22f;
                }
                InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC10102f.m16044K(m10176b2, f9, C10548x.m17061c(f8, j8), m3266b), 7, 2);
                InterfaceC0997J m587e2 = AbstractC0254s.m587e(c7730i, false);
                int i13 = c5155q3.f20740P;
                InterfaceC5142j0 m8533n4 = c5155q3.m8533n();
                InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q3, m10198i);
                c5155q3.m8513c0();
                if (c5155q3.f20739O) {
                    c5155q3.m8532m(c1388j);
                } else {
                    c5155q3.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i2, c5155q3, m587e2);
                AbstractC5157r.m8579d0(c1386i3, c5155q3, m8533n4);
                if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i13))) {
                    AbstractC10303E.m16437A(i13, c5155q3, i13, c1386i);
                }
                AbstractC5157r.m8579d0(c1386i5, c5155q3, m13360c4);
                String upperCase = str.toUpperCase(Locale.ROOT);
                AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
                media = media2;
                AbstractC4237E3.m7395b(upperCase, null, C10548x.f44717e, AbstractC3488b.m6368I(11), C4871t.f19476w, null, 0L, null, 0L, 0, false, 1, 0, null, null, c5155q, 200064, 3072, 122834);
                c5155q3 = c5155q;
                c5155q3.m8536q(true);
            }
            c5155q3.m8536q(false);
            c5155q3.m8506Y(-1145848185);
            if (c4116u1.f15191d.length() > 0) {
                z8 = false;
                AbstractC4237E3.m7395b(c4116u1.f15191d, null, C10548x.m17061c(0.75f, C10548x.f44717e), AbstractC3488b.m6368I(12), null, null, 0L, null, 0L, 2, false, 1, 0, null, null, c5155q, 3456, 3120, 120818);
                c5155q3 = c5155q;
            } else {
                z8 = false;
            }
            c5155q3.m8536q(z8);
            c5155q3.m8536q(true);
            AbstractC4759u.m7893n(c5155q3, AbstractC0165m.m388K(c7735n));
            AbstractC4237E3.m7395b(media.getTitle().getPreferred(), null, C10548x.f44717e, AbstractC3488b.m6368I(17), C4871t.f19475v, null, 0L, null, AbstractC3488b.m6368I(20), 2, false, 2, 0, null, null, c5155q, 200064, 3126, 119762);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3939q1(c4116u1, interfaceC5040a, i8, 5);
        }
    }

    /* renamed from: n */
    public static final void m7285n(ArrayList arrayList, boolean z8, EnumC4098O0 enumC4098O0, InterfaceC5042c interfaceC5042c, C5155q c5155q, int i8) {
        int i9;
        c5155q.m8509a0(783003112);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8524i(arrayList) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8522h(z8) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8524i(enumC4098O0) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i9 |= c5155q.m8524i(interfaceC5042c) ? 2048 : 1024;
        }
        if ((i9 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8506Y(5004770);
            boolean m8520g = c5155q.m8520g(enumC4098O0);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8520g || m8497O == c5112u) {
                m8497O = new C0396I(0, 0);
                c5155q.m8525i0(m8497O);
            }
            C0396I c0396i = (C0396I) m8497O;
            c5155q.m8536q(false);
            InterfaceC7738q m10182a = AbstractC6070f.m10182a(AbstractC6075a.m10199j(AbstractC6079e.m10214e(C7735n.f31624m, 1.0f), 0.0f, 10, 1));
            C0253r0 m10190a = AbstractC6075a.m10190a(2, f15105a);
            C0230g m577h = AbstractC0240l.m577h(16);
            c5155q.m8506Y(-1746271574);
            boolean m8524i = ((i9 & 112) == 32) | c5155q.m8524i(arrayList) | ((i9 & 7168) == 2048);
            Object m8497O2 = c5155q.m8497O();
            if (m8524i || m8497O2 == c5112u) {
                m8497O2 = new C4189t1(arrayList, z8, interfaceC5042c, 0);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC12295c.m19527d(m10182a, c0396i, m10190a, false, m577h, null, null, false, (InterfaceC5042c) m8497O2, c5155q, 24966, 232);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4192u1(arrayList, z8, enumC4098O0, interfaceC5042c, i8);
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    /* renamed from: o */
    public static final void m7286o(com.anilili.data.model.Media r50, java.lang.String r51, p186V6.InterfaceC5042c r52, p295i0.InterfaceC7738q r53, p188W.C5155q r54, int r55) {
        /*
            Method dump skipped, instructions count: 1990
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p159S4.AbstractC4107R1.m7286o(com.anilili.data.model.Media, java.lang.String, V6.c, i0.q, W.q, int):void");
    }

    /* renamed from: p */
    public static final void m7287p(int i8, C5155q c5155q) {
        c5155q.m8509a0(1425724972);
        if ((i8 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            long j8 = C10548x.f44717e;
            float f8 = 7;
            AbstractC4237E3.m7395b("18+", AbstractC6075a.m10198i(AbstractC10102f.m16044K(AbstractC10102f.m16047N(C7735n.f31624m, AbstractC1523g.m3266b(f8)), 1, C10548x.m17061c(0.3f, j8), AbstractC1523g.m3266b(f8)), 9, 4), C10548x.m17061c(0.88f, j8), AbstractC3488b.m6368I(12), C4871t.f19475v, null, AbstractC3488b.m6367H(0.6d), null, 0L, 0, false, 0, 0, null, null, c5155q, 12782982, 0, 130896);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C2715b(i8, 14);
        }
    }

    /* renamed from: q */
    public static final void m7288q(int i8, C5155q c5155q) {
        c5155q.m8509a0(594933164);
        if (i8 == 0 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC0254s.m583a(AbstractC6065a.m10176b(AbstractC6079e.m10222m(AbstractC6075a.m10199j(C7735n.f31624m, 2, 0.0f, 2), 1, 17), C10548x.m17061c(0.26f, C10548x.f44717e), AbstractC10513V.f44630a), c5155q, 6);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C2715b(i8, 13);
        }
    }
}
