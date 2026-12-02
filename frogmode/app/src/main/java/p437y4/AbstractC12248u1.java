package p437y4;

import android.os.SystemClock;
import com.anilili.data.model.Category;
import com.anilili.data.model.DiscoverFilters;
import com.anilili.data.model.Media;
import com.anilili.data.model.SourcesResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.CancellationException;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p076I6.C1791b;
import p091K4.C2424f4;
import p093K6.InterfaceC2723j;
import p100L4.C2792A;
import p100L4.C2880c2;
import p100L4.EnumC2798C;
import p100L4.EnumC2801D;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p259d7.AbstractC6904o;
import p266e7.AbstractC7049p;
import p266e7.C7047n;
import p293h7.AbstractC7635F;
import p322k7.C9528m0;
import p329l5.C9907j0;
import p329l5.C9912j5;
import p413v6.C11553f;
import p420w4.C11826u;
import p442z0.AbstractC12295c;

/* renamed from: y4.u1 */
/* loaded from: classes.dex */
public abstract class AbstractC12248u1 {

    /* renamed from: a */
    public static final C7047n f51752a = new C7047n("\\bhttp\\s+5\\d\\d\\b");

    /* renamed from: b */
    public static final C7047n f51753b = new C7047n("^h5\\d\\d$");

    /* renamed from: c */
    public static final Set f51754c = AbstractC1130L.m2244W("h403", "h404");

    /* renamed from: d */
    public static final C1791b f51755d = AbstractC12295c.m19534k(new C11553f(18), new C11553f(19), new C11553f(20), new C11553f(21));

    /* renamed from: a */
    public static final String m19461a(String str, List list) {
        AbstractC5444k.m9028h(list, "ids");
        return AbstractC5147m.m8442m(str, AbstractC1147p.m2306R0(list, ",", null, null, 0, null, null, 62));
    }

    /* renamed from: b */
    public static final String m19462b(DiscoverFilters discoverFilters, boolean z8) {
        AbstractC5444k.m9028h(discoverFilters, "filters");
        String lowerCase = AbstractC7049p.m12333E1(discoverFilters.getQuery()).toString().toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        String m2306R0 = AbstractC1147p.m2306R0(AbstractC1147p.m2323i1(discoverFilters.getGenres()), ",", null, null, 0, null, null, 62);
        String m2306R02 = AbstractC1147p.m2306R0(AbstractC1147p.m2323i1(discoverFilters.getTags()), ",", null, null, 0, null, null, 62);
        String m2306R03 = AbstractC1147p.m2306R0(AbstractC1147p.m2323i1(discoverFilters.getExcludedGenres()), ",", null, null, 0, null, null, 62);
        String m2306R04 = AbstractC1147p.m2306R0(AbstractC1147p.m2323i1(discoverFilters.getExcludedTags()), ",", null, null, 0, null, null, 62);
        Integer studioId = discoverFilters.getStudioId();
        String num = studioId != null ? studioId.toString() : null;
        if (num == null) {
            num = "";
        }
        Integer year = discoverFilters.getYear();
        String num2 = year != null ? year.toString() : null;
        if (num2 == null) {
            num2 = "";
        }
        String season = discoverFilters.getSeason();
        if (season == null) {
            season = "";
        }
        Integer yearFrom = discoverFilters.getYearFrom();
        String num3 = yearFrom != null ? yearFrom.toString() : null;
        if (num3 == null) {
            num3 = "";
        }
        Integer yearTo = discoverFilters.getYearTo();
        String num4 = yearTo != null ? yearTo.toString() : null;
        if (num4 == null) {
            num4 = "";
        }
        String status = discoverFilters.getStatus();
        if (status == null) {
            status = "";
        }
        String format = discoverFilters.getFormat();
        if (format == null) {
            format = "";
        }
        String country = discoverFilters.getCountry();
        if (country == null) {
            country = "";
        }
        String source = discoverFilters.getSource();
        if (source == null) {
            source = "";
        }
        Integer episodesMin = discoverFilters.getEpisodesMin();
        String num5 = episodesMin != null ? episodesMin.toString() : null;
        if (num5 == null) {
            num5 = "";
        }
        Integer episodesMax = discoverFilters.getEpisodesMax();
        String num6 = episodesMax != null ? episodesMax.toString() : null;
        if (num6 == null) {
            num6 = "";
        }
        Integer minimumScore = discoverFilters.getMinimumScore();
        String num7 = minimumScore != null ? minimumScore.toString() : null;
        return AbstractC1147p.m2306R0(AbstractC1148q.m2345h0(lowerCase, m2306R0, m2306R02, m2306R03, m2306R04, num, num2, season, num3, num4, status, format, country, source, num5, num6, num7 == null ? "" : num7, discoverFilters.getDubbedOnly() ? "dub" : "", z8 ? "sfw" : "", discoverFilters.getSort()), "|", null, null, 0, null, null, 62);
    }

    /* renamed from: c */
    public static final String m19463c(Category category, boolean z8) {
        AbstractC5444k.m9028h(category, "category");
        if (z8 || category == Category.DUB) {
            C2792A c2792a = EnumC2798C.f9877p;
            return "English";
        }
        Object value = ((C9528m0) C2880c2.f10146N0.f40064m).getValue();
        if (((EnumC2801D) value) == EnumC2801D.f9893p) {
            value = null;
        }
        EnumC2801D enumC2801D = (EnumC2801D) value;
        return enumC2801D != null ? enumC2801D.f9898n : "English";
    }

    /* renamed from: d */
    public static final boolean m19464d(String str, String str2) {
        return AbstractC5444k.m9023c(str, "h429") || AbstractC7049p.m12340O0(str2, "429", false);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:(3:10|11|12)|13|14|(1:16)(2:95|(2:97|98)(1:99))|17|18|(2:19|(2:21|(2:23|(2:89|90)(1:27))(1:91))(1:94))|92|93) */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x02be, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x02bf, code lost:
    
        r30 = r6;
        r6 = r23;
        r23 = r1;
        r1 = r18;
        r18 = r23;
        r7 = r7;
        r23 = r6;
        r27 = r26;
        r6 = r30;
        r26 = r25;
        r25 = r19;
        r19 = r3;
        r3 = r4;
        r4 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x013b, code lost:
    
        r13 = r25 + 1;
        r6.mo350c(r14.m19355a());
        r27 = r1;
        r0 = ((java.lang.Number) r5.mo350c(r14.m19355a())).longValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0156, code lost:
    
        if (r0 <= r16) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0158, code lost:
    
        r22 = r3;
        r28 = r4;
        r3 = android.os.SystemClock.elapsedRealtime();
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0162, code lost:
    
        r0 = new p437y4.C12227n1(r15, r14, null);
        r2.f51626p = r27;
        r2.f51627q = r22;
        r2.f51628r = r5;
        r2.f51629s = r6;
        r2.f51630t = r7;
        r2.f51631u = r8;
        r2.f51632v = r9;
        r2.f51633w = r10;
        r2.f51634x = r11;
        r2.f51635y = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0186, code lost:
    
        r2.f51636z = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0188, code lost:
    
        r26 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x018c, code lost:
    
        r2.f51615A = r20;
        r2.f51616B = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0190, code lost:
    
        r20 = r20;
        r1 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0194, code lost:
    
        r2.f51617C = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0196, code lost:
    
        r21 = r5;
        r5 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x019a, code lost:
    
        r2.f51618D = r5;
        r2.f51619E = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x019e, code lost:
    
        r23 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x01a2, code lost:
    
        r2.f51620F = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x01a4, code lost:
    
        r28 = r28;
        r5 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x01a8, code lost:
    
        r2.f51621G = r5;
        r2.f51622H = r13;
        r2.f51623I = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01ae, code lost:
    
        r24 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x01b1, code lost:
    
        r2.f51625K = 1;
        r0 = p293h7.AbstractC7635F.m13218J(r0, r0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01b9, code lost:
    
        r3 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01bb, code lost:
    
        if (r0 != r3) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x01bd, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01be, code lost:
    
        r29 = r3;
        r18 = r11;
        r4 = r20;
        r19 = r22;
        r3 = r26;
        r11 = r9;
        r20 = r15;
        r26 = r21;
        r9 = r7;
        r15 = r10;
        r10 = r8;
        r7 = r24;
        r24 = r27;
        r25 = r5;
        r5 = r1;
        r1 = r12;
        r12 = r23;
        r23 = r14;
        r14 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x02de, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x02df, code lost:
    
        r29 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x02e1, code lost:
    
        r19 = r26;
        r4 = r1;
        r26 = r5;
        r1 = r11;
        r18 = r12;
        r3 = r20;
        r12 = r23;
        r11 = r9;
        r23 = r14;
        r20 = r15;
        r14 = r28;
        r9 = r7;
        r15 = r10;
        r10 = r8;
        r7 = r24;
        r24 = r27;
        r27 = r21;
        r25 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0300, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0301, code lost:
    
        r24 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0304, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0305, code lost:
    
        r24 = r3;
        r28 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0309, code lost:
    
        r29 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0329, code lost:
    
        r5 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x030c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x030d, code lost:
    
        r24 = r3;
        r23 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0312, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0313, code lost:
    
        r24 = r3;
        r21 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0318, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0319, code lost:
    
        r20 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0321, code lost:
    
        r24 = r3;
        r29 = r18;
        r1 = r21;
        r21 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x031c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x031d, code lost:
    
        r26 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0320, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0391, code lost:
    
        throw new java.lang.IllegalArgumentException("provider timeout must be positive");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x03a5 A[EDGE_INSN: B:94:0x03a5->B:92:0x03a5 BREAK  A[LOOP:0: B:19:0x00f8->B:90:0x0392], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r14v15, types: [V6.e] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27, types: [V6.c] */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v6, types: [V6.e] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [V6.c] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v20, types: [V6.f] */
    /* JADX WARN: Type inference failed for: r3v21, types: [V6.c] */
    /* JADX WARN: Type inference failed for: r3v22, types: [V6.c] */
    /* JADX WARN: Type inference failed for: r3v23, types: [V6.e] */
    /* JADX WARN: Type inference failed for: r3v24, types: [V6.c] */
    /* JADX WARN: Type inference failed for: r3v25, types: [V6.c] */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v3, types: [V6.f] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11, types: [V6.f] */
    /* JADX WARN: Type inference failed for: r4v15, types: [V6.e] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r5v17, types: [V6.c] */
    /* JADX WARN: Type inference failed for: r6v12, types: [V6.c] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x01be -> B:13:0x01de). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x032c -> B:18:0x00f8). Please report as a decompilation issue!!! */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m19465e(ArrayList arrayList, Set set, Set set2, int i8, long j8, C12137H0 c12137h0, C12115A c12115a, C9912j5 c9912j5, C11826u c11826u, C11826u c11826u2, C2424f4 c2424f4, C12118B c12118b, C12121C c12121c, C12115A c12115a2, C9907j0 c9907j0, C12134G0 c12134g0, AbstractC3097c abstractC3097c) {
        C12224m1 c12224m1;
        int i9;
        long j9;
        int i10;
        C12137H0 c12137h02;
        C12115A c12115a3;
        C9912j5 c9912j52;
        C11826u c11826u3;
        C11826u c11826u4;
        C2424f4 c2424f42;
        C12118B c12118b2;
        C12121C c12121c2;
        C12115A c12115a4;
        C9907j0 c9907j02;
        C12134G0 c12134g02;
        LinkedHashSet linkedHashSet;
        EnumC2975a enumC2975a;
        Iterator it;
        int i11;
        Set set3;
        C12224m1 c12224m12;
        Set set4;
        EnumC2975a enumC2975a2;
        Set set5;
        C12134G0 c12134g03;
        C2424f4 c2424f43;
        C12120B1 c12120b1;
        int i12;
        C11826u c11826u5;
        C11826u c11826u6;
        C9912j5 c9912j53;
        int i13;
        int i14;
        C12115A c12115a5;
        Object m13218J;
        C12118B c12118b3;
        ?? r42;
        ?? r3;
        C12137H0 c12137h03;
        int i15;
        LinkedHashSet linkedHashSet2;
        ?? r12;
        C12117A1 c12117a1;
        C12115A c12115a6;
        C12121C c12121c3;
        C12224m1 c12224m13;
        if (abstractC3097c instanceof C12224m1) {
            c12224m1 = (C12224m1) abstractC3097c;
            int i16 = c12224m1.f51625K;
            if ((i16 & Integer.MIN_VALUE) != 0) {
                c12224m1.f51625K = i16 - Integer.MIN_VALUE;
                Object obj = c12224m1.f51624J;
                EnumC2975a enumC2975a3 = EnumC2975a.f10724m;
                i9 = c12224m1.f51625K;
                if (i9 != 0) {
                    j9 = 0;
                    AbstractC4759u.m7881Y(obj);
                    if (i8 < 0) {
                        throw new IllegalArgumentException("maxAttempts must not be negative");
                    }
                    if (j8 <= 0) {
                        throw new IllegalArgumentException("attemptTimeoutMs must be positive");
                    }
                    i10 = i8;
                    c12137h02 = c12137h0;
                    c12115a3 = c12115a;
                    c9912j52 = c9912j5;
                    c11826u3 = c11826u;
                    c11826u4 = c11826u2;
                    c2424f42 = c2424f4;
                    c12118b2 = c12118b;
                    c12121c2 = c12121c;
                    c12115a4 = c12115a2;
                    c9907j02 = c9907j0;
                    c12134g02 = c12134g0;
                    linkedHashSet = new LinkedHashSet();
                    enumC2975a = enumC2975a3;
                    it = arrayList.iterator();
                    i11 = 0;
                    set3 = set2;
                    c12224m12 = c12224m1;
                    set4 = set;
                    while (true) {
                        C9907j0 c9907j03 = c9907j02;
                        if (!it.hasNext()) {
                        }
                        i11 = i14;
                        c12115a4 = c12115a5;
                        enumC2975a = enumC2975a;
                        i10 = i13;
                        c9907j02 = c9907j03;
                        c12137h02 = c12137h02;
                        set3 = set3;
                        linkedHashSet = linkedHashSet;
                        set4 = set4;
                    }
                    return new C12254w1(null, linkedHashSet);
                }
                if (i9 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j10 = c12224m1.f51623I;
                int i17 = c12224m1.f51622H;
                int i18 = c12224m1.f51621G;
                C12120B1 c12120b12 = c12224m1.f51620F;
                C12117A1 c12117a12 = c12224m1.f51619E;
                Iterator it2 = c12224m1.f51618D;
                LinkedHashSet linkedHashSet3 = c12224m1.f51617C;
                ?? r14 = c12224m1.f51616B;
                InterfaceC5045f interfaceC5045f = c12224m1.f51615A;
                j9 = 0;
                ?? r52 = c12224m1.f51636z;
                ?? r62 = c12224m1.f51635y;
                ?? r43 = c12224m1.f51634x;
                ?? r32 = c12224m1.f51633w;
                ?? r33 = c12224m1.f51632v;
                ?? r34 = c12224m1.f51631u;
                ?? r35 = c12224m1.f51630t;
                ?? r36 = c12224m1.f51629s;
                ?? r37 = c12224m1.f51628r;
                Set set6 = c12224m1.f51627q;
                Set set7 = c12224m1.f51626p;
                try {
                    try {
                        AbstractC4759u.m7881Y(obj);
                        enumC2975a2 = enumC2975a3;
                        m13218J = obj;
                        c12224m12 = c12224m1;
                        c12118b3 = r43;
                        r12 = r62;
                        r42 = interfaceC5045f;
                        c2424f43 = r32;
                        c12115a3 = r36;
                        set5 = set7;
                        c12134g03 = r14;
                        c12120b1 = c12120b12;
                        c11826u6 = r34;
                        c12137h03 = r37;
                        r3 = r52;
                        linkedHashSet2 = linkedHashSet3;
                        i12 = i17;
                        c12117a1 = c12117a12;
                        c11826u5 = r33;
                        i15 = i18;
                        c9912j53 = r35;
                    } catch (Exception e3) {
                        Exception e8 = e3;
                        c2424f43 = r32;
                        set5 = set7;
                        c12134g03 = r14;
                        c12120b1 = c12120b12;
                        c11826u6 = r34;
                        int i19 = i18;
                        c9912j53 = r35;
                        C12137H0 c12137h04 = r37;
                        ?? r38 = interfaceC5045f;
                        enumC2975a2 = enumC2975a3;
                        C12121C c12121c4 = r62;
                        c12115a3 = r36;
                        c12224m12 = c12224m1;
                        ?? r13 = r43;
                        LinkedHashSet linkedHashSet4 = linkedHashSet3;
                        i12 = i17;
                        C12117A1 c12117a13 = c12117a12;
                        c11826u5 = r33;
                        Set set8 = set6;
                        C12115A c12115a7 = r52;
                        InterfaceC2723j interfaceC2723j = c12224m12.f11112n;
                        AbstractC5444k.m9025e(interfaceC2723j);
                        AbstractC7635F.m13232m(interfaceC2723j);
                        linkedHashSet4.add(c12120b1);
                        String m19355a = c12117a13.m19355a();
                        EnumC12147K1 enumC12147K1 = EnumC12147K1.f51243p;
                        long j11 = j10;
                        c2424f43.mo360e(m19355a, enumC12147K1, new Long(SystemClock.elapsedRealtime() - j11));
                        C12117A1 c12117a14 = c12117a13;
                        r38.mo360e(c12117a14, enumC12147K1, new Long(SystemClock.elapsedRealtime() - j11));
                        c9912j53.mo3i(c12117a14.m19355a(), e8);
                        r13.mo3i(c12117a14, e8);
                        c12137h02 = c12137h04;
                        c9907j02 = r38;
                        c9912j52 = c9912j53;
                        c11826u3 = c11826u6;
                        c11826u4 = c11826u5;
                        it = it2;
                        i11 = i12;
                        c2424f42 = c2424f43;
                        c12121c2 = c12121c4;
                        c12115a4 = c12115a7;
                        c12134g02 = c12134g03;
                        c12224m12 = c12224m12;
                        set3 = set8;
                        enumC2975a = enumC2975a2;
                        c12118b2 = r13;
                        linkedHashSet = linkedHashSet4;
                        set4 = set5;
                        i10 = i19;
                        while (true) {
                            C9907j0 c9907j032 = c9907j02;
                            if (!it.hasNext()) {
                            }
                            i11 = i14;
                            c12115a4 = c12115a5;
                            enumC2975a = enumC2975a;
                            i10 = i13;
                            c9907j02 = c9907j032;
                            c12137h02 = c12137h02;
                            set3 = set3;
                            linkedHashSet = linkedHashSet;
                            set4 = set4;
                        }
                        return new C12254w1(null, linkedHashSet);
                    }
                    SourcesResult sourcesResult = (SourcesResult) m13218J;
                    if (sourcesResult == null) {
                        linkedHashSet2.add(c12120b1);
                        String m19355a2 = c12117a1.m19355a();
                        EnumC12147K1 enumC12147K12 = EnumC12147K1.f51242o;
                        long j12 = j10;
                        c12115a6 = c12115a3;
                        c2424f43.mo360e(m19355a2, enumC12147K12, new Long(SystemClock.elapsedRealtime() - j12));
                        C12117A1 c12117a15 = c12117a1;
                        r42.mo360e(c12117a15, enumC12147K12, new Long(SystemClock.elapsedRealtime() - j12));
                        c11826u6.mo350c(c12117a15.m19355a());
                        r12.mo350c(c12117a15);
                        c12121c3 = r12;
                        c12224m13 = c12224m12;
                    } else {
                        c12115a6 = c12115a3;
                        long j13 = j10;
                        C12117A1 c12117a16 = c12117a1;
                        if (!sourcesResult.getStreams().isEmpty()) {
                            String m19355a3 = c12117a16.m19355a();
                            EnumC12147K1 enumC12147K13 = EnumC12147K1.f51240m;
                            c2424f43.mo360e(m19355a3, enumC12147K13, new Long(SystemClock.elapsedRealtime() - j13));
                            r42.mo360e(c12117a16, enumC12147K13, new Long(SystemClock.elapsedRealtime() - j13));
                            return new C12254w1(new C12123C1(c12117a16.m19356b(), sourcesResult, c12117a16.m19355a()), linkedHashSet2);
                        }
                        InterfaceC2723j interfaceC2723j2 = c12224m12.f11112n;
                        AbstractC5444k.m9025e(interfaceC2723j2);
                        AbstractC7635F.m13232m(interfaceC2723j2);
                        linkedHashSet2.add(c12120b1);
                        String m19355a4 = c12117a16.m19355a();
                        EnumC12147K1 enumC12147K14 = EnumC12147K1.f51241n;
                        c12121c3 = r12;
                        c12224m13 = c12224m12;
                        c2424f43.mo360e(m19355a4, enumC12147K14, new Long(SystemClock.elapsedRealtime() - j13));
                        r42.mo360e(c12117a16, enumC12147K14, new Long(SystemClock.elapsedRealtime() - j13));
                        c11826u5.mo350c(c12117a16.m19355a());
                        r3.mo350c(c12117a16);
                    }
                    Iterator it3 = it2;
                    c12121c2 = c12121c3;
                    it = it3;
                    set4 = set5;
                    c12115a3 = c12115a6;
                    c9907j02 = r42;
                    linkedHashSet = linkedHashSet2;
                    c12224m12 = c12224m13;
                    c9912j52 = c9912j53;
                    c11826u3 = c11826u6;
                    c11826u4 = c11826u5;
                    i11 = i12;
                    c2424f42 = c2424f43;
                    c12118b2 = c12118b3;
                    c12134g02 = c12134g03;
                    i10 = i15;
                    c12137h02 = c12137h03;
                    enumC2975a = enumC2975a2;
                    c12115a4 = r3;
                    set3 = set6;
                    while (true) {
                        C9907j0 c9907j0322 = c9907j02;
                        if (!it.hasNext()) {
                            break;
                        }
                        C12117A1 c12117a17 = (C12117A1) it.next();
                        if (i11 >= i10) {
                            break;
                        }
                        i13 = i10;
                        i14 = i11;
                        c12115a5 = c12115a4;
                        C12120B1 c12120b13 = new C12120B1(c12117a17.m19355a(), c12117a17.m19356b());
                        if (!set4.contains(c12117a17.m19355a()) && !set3.contains(c12120b13)) {
                            break;
                        }
                        i11 = i14;
                        c12115a4 = c12115a5;
                        enumC2975a = enumC2975a;
                        i10 = i13;
                        c9907j02 = c9907j0322;
                        c12137h02 = c12137h02;
                        set3 = set3;
                        linkedHashSet = linkedHashSet;
                        set4 = set4;
                    }
                    return new C12254w1(null, linkedHashSet);
                } catch (CancellationException e9) {
                    throw e9;
                }
            }
        }
        c12224m1 = new C12224m1(abstractC3097c);
        Object obj2 = c12224m1.f51624J;
        EnumC2975a enumC2975a32 = EnumC2975a.f10724m;
        i9 = c12224m1.f51625K;
        if (i9 != 0) {
        }
    }

    /* renamed from: f */
    public static final List m19466f(Media media) {
        return AbstractC6904o.m12199B0(AbstractC6904o.m12204q0(AbstractC6904o.m12211x0(AbstractC6904o.m12205r0(AbstractC1147p.m2292D0(media.getRelations().getEdges()), new C11553f(22)), new C11553f(23)), C12245t1.f51743t));
    }
}
