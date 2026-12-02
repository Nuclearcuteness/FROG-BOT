package p159S4;

import android.content.Context;
import android.text.format.Formatter;
import com.anilili.data.model.Category;
import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.SourceVariant;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import p005A4.AbstractC0165m;
import p005A4.C0163k;
import p008B.AbstractC0203L;
import p008B.C0183B;
import p041E6.C0900B;
import p041E6.C0907f;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p066H4.C1471x;
import p100L4.EnumC2932r;
import p100L4.EnumC2935s;
import p119N6.C3208b;
import p125O4.C3388h;
import p125O4.C3393i;
import p125O4.C3398j;
import p125O4.C3403k;
import p125O4.C3473z2;
import p125O4.InterfaceC3408l;
import p141Q4.C3679c;
import p150R4.C3880e2;
import p150R4.C3906j3;
import p167T4.AbstractC4537L;
import p167T4.AbstractC4554b0;
import p167T4.AbstractC4582z;
import p167T4.EnumC4526A;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5147m;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p295i0.InterfaceC7738q;
import p300i5.C8290z;

/* renamed from: S4.S0 */
/* loaded from: classes3.dex */
public final class C4109S0 implements InterfaceC5045f {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5042c f15116A;

    /* renamed from: B */
    public final /* synthetic */ boolean f15117B;

    /* renamed from: C */
    public final /* synthetic */ InterfaceC5042c f15118C;

    /* renamed from: D */
    public final /* synthetic */ int f15119D;

    /* renamed from: E */
    public final /* synthetic */ boolean f15120E;

    /* renamed from: F */
    public final /* synthetic */ InterfaceC5042c f15121F;

    /* renamed from: G */
    public final /* synthetic */ int f15122G;

    /* renamed from: H */
    public final /* synthetic */ boolean f15123H;

    /* renamed from: I */
    public final /* synthetic */ InterfaceC5042c f15124I;

    /* renamed from: J */
    public final /* synthetic */ int f15125J;

    /* renamed from: K */
    public final /* synthetic */ int f15126K;

    /* renamed from: L */
    public final /* synthetic */ Context f15127L;

    /* renamed from: M */
    public final /* synthetic */ long f15128M;

    /* renamed from: N */
    public final /* synthetic */ C8290z f15129N;

    /* renamed from: O */
    public final /* synthetic */ String f15130O;

    /* renamed from: P */
    public final /* synthetic */ boolean f15131P;

    /* renamed from: Q */
    public final /* synthetic */ C3679c f15132Q;

    /* renamed from: R */
    public final /* synthetic */ long f15133R;

    /* renamed from: S */
    public final /* synthetic */ String f15134S;

    /* renamed from: T */
    public final /* synthetic */ String f15135T;

    /* renamed from: U */
    public final /* synthetic */ boolean f15136U;

    /* renamed from: V */
    public final /* synthetic */ InterfaceC5122Z f15137V;

    /* renamed from: W */
    public final /* synthetic */ Set f15138W;

    /* renamed from: X */
    public final /* synthetic */ InterfaceC5044e f15139X;

    /* renamed from: Y */
    public final /* synthetic */ InterfaceC5122Z f15140Y;

    /* renamed from: m */
    public final /* synthetic */ Category f15141m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5042c f15142n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5042c f15143o;

    /* renamed from: p */
    public final /* synthetic */ String f15144p;

    /* renamed from: q */
    public final /* synthetic */ boolean f15145q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5042c f15146r;

    /* renamed from: s */
    public final /* synthetic */ List f15147s;

    /* renamed from: t */
    public final /* synthetic */ boolean f15148t;

    /* renamed from: u */
    public final /* synthetic */ SourceVariant f15149u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5042c f15150v;

    /* renamed from: w */
    public final /* synthetic */ List f15151w;

    /* renamed from: x */
    public final /* synthetic */ EnumC2935s f15152x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5042c f15153y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC3408l f15154z;

    public C4109S0(Category category, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, String str, boolean z8, InterfaceC5042c interfaceC5042c3, List list, boolean z9, SourceVariant sourceVariant, InterfaceC5042c interfaceC5042c4, List list2, EnumC2935s enumC2935s, InterfaceC5042c interfaceC5042c5, InterfaceC3408l interfaceC3408l, InterfaceC5042c interfaceC5042c6, boolean z10, InterfaceC5042c interfaceC5042c7, int i8, boolean z11, InterfaceC5042c interfaceC5042c8, int i9, boolean z12, InterfaceC5042c interfaceC5042c9, int i10, int i11, Context context, long j8, C8290z c8290z, String str2, boolean z13, C3679c c3679c, long j9, String str3, String str4, boolean z14, InterfaceC5122Z interfaceC5122Z, Set set, InterfaceC5044e interfaceC5044e, InterfaceC5122Z interfaceC5122Z2) {
        this.f15141m = category;
        this.f15142n = interfaceC5042c;
        this.f15143o = interfaceC5042c2;
        this.f15144p = str;
        this.f15145q = z8;
        this.f15146r = interfaceC5042c3;
        this.f15147s = list;
        this.f15148t = z9;
        this.f15149u = sourceVariant;
        this.f15150v = interfaceC5042c4;
        this.f15151w = list2;
        this.f15152x = enumC2935s;
        this.f15153y = interfaceC5042c5;
        this.f15154z = interfaceC3408l;
        this.f15116A = interfaceC5042c6;
        this.f15117B = z10;
        this.f15118C = interfaceC5042c7;
        this.f15119D = i8;
        this.f15120E = z11;
        this.f15121F = interfaceC5042c8;
        this.f15122G = i9;
        this.f15123H = z12;
        this.f15124I = interfaceC5042c9;
        this.f15125J = i10;
        this.f15126K = i11;
        this.f15127L = context;
        this.f15128M = j8;
        this.f15129N = c8290z;
        this.f15130O = str2;
        this.f15131P = z13;
        this.f15132Q = c3679c;
        this.f15133R = j9;
        this.f15134S = str3;
        this.f15135T = str4;
        this.f15136U = z14;
        this.f15137V = interfaceC5122Z;
        this.f15138W = set;
        this.f15139X = interfaceC5044e;
        this.f15140Y = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        int i8;
        String str;
        EnumC2935s enumC2935s;
        int i9;
        long j8;
        Context context;
        Context context2;
        int i10;
        InterfaceC7738q interfaceC7738q;
        int i11;
        long j9;
        String m8442m;
        String str2;
        String str3;
        String str4;
        boolean z8;
        String str5;
        String str6;
        String str7;
        String str8;
        String m514o;
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC4537L.m7586d(6, 2, c5155q, null, "Audio");
            Category category = Category.SUB;
            List m2345h0 = AbstractC1148q.m2345h0(category, Category.DUB);
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = new C3906j3(8);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC4537L.m7590h(m2345h0, this.f15141m, this.f15142n, (InterfaceC5042c) m8497O, null, false, c5155q, 3078, 48);
            String str9 = this.f15144p;
            InterfaceC5042c interfaceC5042c = this.f15143o;
            String str10 = (String) interfaceC5042c.mo350c(str9);
            c5155q.m8506Y(5004770);
            Object m8497O2 = c5155q.m8497O();
            if (m8497O2 == c5112u) {
                m8497O2 = new C3880e2(11, this.f15137V);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC4554b0.m7596b("First-choice server", null, null, str10, (InterfaceC5040a) m8497O2, false, false, false, false, null, null, null, c5155q, 24582, 0, 8166);
            C5155q c5155q2 = c5155q;
            AbstractC4537L.m7584b(6, 2, c5155q2, null, "Applies to this batch. If the server fails, another may be tried with the same sub/dub selection.");
            c5155q2.m8506Y(-1260774470);
            if (this.f15141m == category) {
                AbstractC4554b0.m7599e("Hard subs only", this.f15145q, this.f15146r, null, "Subtitles burned into the picture, so they show in any player. Soft-sub servers are skipped, and an episode no hard-sub server has fails.", false, c5155q2, 6, 40);
            }
            c5155q2.m8536q(false);
            c5155q2.m8506Y(-1260751650);
            List list = this.f15147s;
            if (list.size() <= 1 || this.f15148t) {
                i8 = 1849434622;
            } else {
                AbstractC4537L.m7586d(6, 2, c5155q2, null, "Subtitles");
                i8 = 1849434622;
                c5155q2.m8506Y(1849434622);
                Object m8497O3 = c5155q2.m8497O();
                if (m8497O3 == c5112u) {
                    m8497O3 = new C3906j3(9);
                    c5155q2.m8525i0(m8497O3);
                }
                c5155q2.m8536q(false);
                AbstractC4537L.m7590h(list, this.f15149u, this.f15150v, (InterfaceC5042c) m8497O3, null, false, c5155q2, 3072, 48);
                AbstractC4537L.m7584b(0, 2, c5155q2, null, "Hard sub is burned into the picture. Soft sub is a track you can restyle or turn off, and it is exported beside the MP4.");
            }
            c5155q2.m8536q(false);
            c5155q2.m8506Y(-1260734739);
            List list2 = this.f15151w;
            if (list2.isEmpty()) {
                AbstractC4582z.m7610i("Every episode on this list is already in your offline library.", null, EnumC4526A.f17483p, c5155q2, 390, 2);
                c5155q2.m8536q(false);
            } else {
                c5155q2.m8536q(false);
                AbstractC4537L.m7586d(6, 2, c5155q2, null, "Quality");
                C3208b c3208b = EnumC2935s.f10604s;
                c5155q2.m8506Y(i8);
                Object m8497O4 = c5155q2.m8497O();
                if (m8497O4 == c5112u) {
                    m8497O4 = new C3906j3(10);
                    c5155q2.m8525i0(m8497O4);
                }
                c5155q2.m8536q(false);
                AbstractC4537L.m7590h(c3208b, this.f15152x, this.f15153y, (InterfaceC5042c) m8497O4, null, false, c5155q2, 3072, 48);
                AbstractC4537L.m7584b(6, 2, c5155q2, null, "Best available rendition at or below the selected resolution.");
                EnumC2935s enumC2935s2 = this.f15152x;
                InterfaceC3408l interfaceC3408l = this.f15154z;
                if (interfaceC3408l == null || interfaceC3408l.equals(C3403k.f12299a)) {
                    str = ".";
                    enumC2935s = enumC2935s2;
                    i9 = -1633490746;
                    c5155q2.m8506Y(-1260704429);
                    c5155q2.m8536q(false);
                } else if (interfaceC3408l.equals(C3388h.f12230a)) {
                    c5155q2.m8506Y(-1260702806);
                    i9 = -1633490746;
                    str = ".";
                    enumC2935s = enumC2935s2;
                    AbstractC4554b0.m7596b("Checking what this server offers…", null, null, null, null, false, false, true, false, null, null, null, c5155q2, 12582918, 0, 8062);
                    c5155q2 = c5155q2;
                    c5155q2.m8536q(false);
                } else {
                    enumC2935s = enumC2935s2;
                    if (interfaceC3408l instanceof C3393i) {
                        c5155q2.m8506Y(-1260697471);
                        C3393i c3393i = (C3393i) interfaceC3408l;
                        Object mo350c = interfaceC5042c.mo350c(c3393i.f12260a);
                        StringBuilder sb = new StringBuilder();
                        sb.append(mo350c);
                        sb.append(" will download at ");
                        AbstractC4537L.m7584b(0, 2, c5155q2, null, AbstractC0203L.m514o(sb, c3393i.f12261b, "p (checked on one episode)."));
                        c5155q2.m8536q(false);
                        str = ".";
                        i9 = -1633490746;
                    } else {
                        if (!(interfaceC3408l instanceof C3398j)) {
                            throw AbstractC0165m.m411w(-1260704507, c5155q2, false);
                        }
                        c5155q2.m8506Y(-426650978);
                        C3398j c3398j = (C3398j) interfaceC3408l;
                        List list3 = c3398j.f12283c;
                        List list4 = list3;
                        c5155q2.m8506Y(i8);
                        Object m8497O5 = c5155q2.m8497O();
                        if (m8497O5 == c5112u) {
                            m8497O5 = new C3906j3(11);
                            c5155q2.m8525i0(m8497O5);
                        }
                        c5155q2.m8536q(false);
                        String m2306R0 = AbstractC1147p.m2306R0(list4, " / ", null, null, 0, null, (InterfaceC5042c) m8497O5, 30);
                        int size = list3.size();
                        String str11 = c3398j.f12281a;
                        String str12 = c3398j.f12282b;
                        if (size == 1) {
                            Object mo350c2 = interfaceC5042c.mo350c(str11);
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(mo350c2);
                            sb2.append(" only has ");
                            sb2.append(m2306R0);
                            sb2.append(" for episode ");
                            sb2.append(str12);
                            m514o = AbstractC0203L.m515p(sb2, ", so it would download at ", m2306R0, ".");
                        } else {
                            Object mo350c3 = interfaceC5042c.mo350c(str11);
                            String str13 = enumC2935s.f10606n;
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(mo350c3);
                            sb3.append(" has ");
                            sb3.append(m2306R0);
                            sb3.append(" for episode ");
                            sb3.append(str12);
                            sb3.append(" — no ");
                            sb3.append(str13);
                            sb3.append(", so it would download at ");
                            m514o = AbstractC0203L.m514o(sb3, c3398j.f12284d, "p.");
                        }
                        AbstractC4582z.m7610i(m514o, null, EnumC4526A.f17481n, c5155q2, 384, 2);
                        C3473z2 c3473z2 = c3398j.f12286f;
                        if (c3473z2 != null) {
                            c5155q2.m8506Y(-1260662098);
                            String str14 = "Use " + interfaceC5042c.mo350c(c3473z2.f12583a) + " instead";
                            String str15 = "Has " + c3473z2.f12584b + "p for episode " + str12;
                            c5155q2.m8506Y(-1633490746);
                            InterfaceC5042c interfaceC5042c2 = this.f15116A;
                            boolean m8520g = c5155q2.m8520g(interfaceC5042c2) | c5155q2.m8520g(c3473z2);
                            Object m8497O6 = c5155q2.m8497O();
                            if (m8520g || m8497O6 == c5112u) {
                                m8497O6 = new C1471x(interfaceC5042c2, 9, c3473z2);
                                c5155q2.m8525i0(m8497O6);
                            }
                            c5155q2.m8536q(false);
                            str = ".";
                            i9 = -1633490746;
                            AbstractC4554b0.m7596b(str14, null, str15, "Switch", (InterfaceC5040a) m8497O6, false, false, false, false, null, null, null, c5155q2, 3072, 0, 8162);
                            c5155q2 = c5155q2;
                            c5155q2.m8536q(false);
                        } else {
                            str = ".";
                            i9 = -1633490746;
                            if (c3398j.f12285e) {
                                c5155q2.m8506Y(-1260649556);
                                AbstractC4554b0.m7596b(AbstractC5147m.m8443n("Looking for a server with ", enumC2935s.f10606n, "…"), null, null, null, null, false, false, true, false, null, null, null, c5155q2, 12582912, 0, 8062);
                                c5155q2 = c5155q2;
                                c5155q2.m8536q(false);
                            } else {
                                c5155q2.m8506Y(-1260643634);
                                AbstractC4537L.m7584b(0, 2, c5155q2, null, AbstractC5147m.m8443n("No other server checked has ", enumC2935s.f10606n, " for this episode."));
                                c5155q2.m8536q(false);
                            }
                        }
                        c5155q2.m8536q(false);
                    }
                }
                c5155q2.m8506Y(-1260637640);
                if (enumC2935s != EnumC2935s.f10602q) {
                    AbstractC4554b0.m7599e("Switch servers per episode", this.f15117B, this.f15118C, null, AbstractC5147m.m8443n("When an episode's server has no ", enumC2935s.f10606n, ", try others for that episode. Slower, and the sub style may differ."), false, c5155q2, 6, 40);
                }
                c5155q2.m8536q(false);
                AbstractC4537L.m7586d(6, 2, c5155q2, null, "Choose episodes");
                int i12 = this.f15119D;
                AbstractC4554b0.m7599e("Skip filler episodes", this.f15120E, this.f15121F, null, i12 == 0 ? "No episodes in this list are marked as filler" : AbstractC0203L.m511l(i12, " marked as filler"), i12 > 0, c5155q2, 6, 8);
                int i13 = this.f15122G;
                String m513n = i13 == 1 ? "Select the episode" : AbstractC0203L.m513n("Select all ", i13, " available");
                boolean z9 = this.f15123H;
                C5155q c5155q3 = c5155q2;
                AbstractC4537L.m7587e(m513n, z9, this.f15124I, null, z9 ? "Clear selection" : "Include every episode allowed below", null, false, false, c5155q3, 12582912, 104);
                C5155q c5155q4 = c5155q3;
                c5155q4.m8506Y(-1260596329);
                Iterator it = list2.iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    j8 = this.f15133R;
                    context = this.f15127L;
                    if (!hasNext) {
                        break;
                    }
                    EpisodeItem episodeItem = (EpisodeItem) it.next();
                    boolean z10 = this.f15120E && episodeItem.getFiller();
                    String m2306R02 = AbstractC1147p.m2306R0(AbstractC1145n.m2276j0(new String[]{episodeItem.getDistinctTitle(), z10 ? "Filler · skipped" : episodeItem.getFiller() ? "Filler" : null}), " · ", null, null, 0, null, null, 62);
                    String str16 = m2306R02.length() > 0 ? m2306R02 : null;
                    String m8427F = AbstractC5147m.m8427F("Episode ", episodeItem.getDisplayNumber());
                    boolean z11 = !z10 && this.f15138W.contains(episodeItem.getPipeId());
                    boolean z12 = !z10;
                    String formatShortFileSize = Formatter.formatShortFileSize(context, j8);
                    c5155q4.m8506Y(i9);
                    InterfaceC5044e interfaceC5044e = this.f15139X;
                    boolean m8520g2 = c5155q4.m8520g(interfaceC5044e) | c5155q4.m8520g(episodeItem);
                    Object m8497O7 = c5155q4.m8497O();
                    if (m8520g2 || m8497O7 == c5112u) {
                        m8497O7 = new C0163k(interfaceC5044e, 18, episodeItem);
                        c5155q4.m8525i0(m8497O7);
                    }
                    c5155q4.m8536q(false);
                    C5155q c5155q5 = c5155q4;
                    AbstractC4537L.m7587e(m8427F, z11, (InterfaceC5042c) m8497O7, null, str16, formatShortFileSize, z12, false, c5155q5, 12582912, 8);
                    c5155q4 = c5155q5;
                }
                c5155q4.m8536q(false);
                c5155q4.m8506Y(-1260568815);
                int i14 = this.f15125J;
                if (i14 == 0) {
                    context2 = context;
                    AbstractC4582z.m7610i("Choose at least one episode to start a download.", null, EnumC4526A.f17481n, c5155q4, 390, 2);
                } else {
                    context2 = context;
                }
                c5155q4.m8536q(false);
                int i15 = this.f15126K;
                if (i15 > 0) {
                    c5155q4.m8506Y(-422532349);
                    i10 = 2;
                    interfaceC7738q = null;
                    AbstractC4537L.m7584b(0, 2, c5155q4, null, i15 + " already saved and skipped. Fetched one at a time — you can keep using the app while it runs.");
                    c5155q4.m8536q(false);
                    i11 = 6;
                } else {
                    i10 = 2;
                    interfaceC7738q = null;
                    c5155q4.m8506Y(-422323192);
                    i11 = 6;
                    AbstractC4537L.m7584b(6, 2, c5155q4, null, "Fetched one at a time — you can keep using the app while it runs.");
                    c5155q4.m8536q(false);
                }
                AbstractC4537L.m7586d(i11, i10, c5155q4, interfaceC7738q, "Storage");
                String m8427F2 = AbstractC5147m.m8427F("≈ ", Formatter.formatShortFileSize(context2, this.f15128M));
                String m511l = i14 == 1 ? "1 episode" : AbstractC0203L.m511l(i14, " episodes");
                C8290z c8290z = this.f15129N;
                long j10 = c8290z.f35806c;
                String str17 = this.f15130O;
                if (j10 <= 0) {
                    m8442m = "Free space unreadable";
                    j9 = 0;
                } else if (str17 != null) {
                    j9 = 0;
                    m8442m = AbstractC5147m.m8428G(Formatter.formatShortFileSize(context2, j10), " free on ", str17);
                } else {
                    j9 = 0;
                    m8442m = AbstractC5147m.m8442m(Formatter.formatShortFileSize(context2, j10), " free");
                }
                long j11 = c8290z.f35807d;
                boolean z13 = this.f15131P;
                if (z13) {
                    str2 = m8427F2;
                    str3 = m511l;
                    str4 = AbstractC5147m.m8442m(Formatter.formatShortFileSize(context2, j11 - j10), " short");
                } else {
                    str2 = m8427F2;
                    str3 = m511l;
                    if (j10 > j9) {
                        long j12 = j10 - j11;
                        if (j12 < j9) {
                            j12 = j9;
                        }
                        str4 = AbstractC5147m.m8442m(Formatter.formatShortFileSize(context2, j12), " after");
                    } else {
                        str4 = "";
                    }
                }
                float f8 = j10 > j9 ? j11 / j10 : 0.0f;
                C5155q c5155q6 = c5155q4;
                AbstractC4582z.m7618q(str2, str3, m8442m, str4, f8, this.f15131P, null, c5155q6, 0);
                c5155q6.m8506Y(-1260495164);
                if (!this.f15132Q.m6847i() || j10 <= j9 || z13) {
                    z8 = false;
                } else {
                    z8 = false;
                    AbstractC4537L.m7584b(0, 2, c5155q6, null, AbstractC0203L.m512m(j10 / (j8 >= 1 ? j8 : 1L), "Room for about ", " episodes in total"));
                }
                c5155q6.m8536q(z8);
                String str18 = this.f15135T;
                if (z13) {
                    c5155q6.m8506Y(-1260486228);
                    int ordinal = c8290z.f35805b.ordinal();
                    if (ordinal == 0) {
                        str8 = "Not enough room — choose fewer episodes, a lower resolution, or free some storage.";
                    } else if (ordinal == 1) {
                        str8 = AbstractC5147m.m8443n("Not enough room on internal storage — episodes are fetched there before being saved to ", str18, ", so a little room is needed on both. Free some storage or choose a lower resolution.");
                    } else {
                        if (ordinal != 2) {
                            throw new C0907f();
                        }
                        str8 = AbstractC5147m.m8448s(new StringBuilder("Not enough room on "), this.f15134S, " — choose fewer episodes, a lower resolution, or free some storage.");
                    }
                    AbstractC4582z.m7610i(str8, null, EnumC4526A.f17482o, c5155q6, 384, 2);
                    c5155q6.m8536q(false);
                } else if (this.f15136U) {
                    c5155q6.m8506Y(-1260451440);
                    if (str17 != null) {
                        if (str17.length() > 0) {
                            StringBuilder sb4 = new StringBuilder();
                            String valueOf = String.valueOf(str17.charAt(0));
                            AbstractC5444k.m9026f(valueOf, "null cannot be cast to non-null type java.lang.String");
                            String upperCase = valueOf.toUpperCase(Locale.ROOT);
                            AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
                            sb4.append((Object) upperCase);
                            String substring = str17.substring(1);
                            AbstractC5444k.m9027g(substring, "substring(...)");
                            sb4.append(substring);
                            str6 = sb4.toString();
                        } else {
                            str6 = str17;
                        }
                        str5 = AbstractC5147m.m8442m(str6, " is nearly full — the download may fail part-way or crowd out other apps.");
                    } else {
                        str5 = "Storage is nearly full — the download may fail part-way or crowd out other apps.";
                    }
                    AbstractC4582z.m7610i(str5, null, EnumC4526A.f17481n, c5155q6, 384, 2);
                    c5155q6.m8536q(false);
                } else {
                    c5155q6.m8506Y(-418847565);
                    c5155q6.m8536q(false);
                }
                int ordinal2 = ((EnumC2932r) this.f15140Y.getValue()).ordinal();
                if (ordinal2 == 0) {
                    str7 = "Kept in the Frog Anime offline library.";
                } else if (ordinal2 == 1) {
                    str7 = AbstractC5147m.m8443n("Saved as MP4 files in ", str18, str);
                } else {
                    if (ordinal2 != 2) {
                        throw new C0907f();
                    }
                    str7 = AbstractC5147m.m8443n("Kept in the Frog Anime library and saved as MP4 files in ", str18, str);
                }
                AbstractC4582z.m7610i(str7, null, null, c5155q6, 0, 6);
            }
        }
        return C0900B.f3255a;
    }
}
