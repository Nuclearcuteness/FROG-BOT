package p320k5;

import android.os.Build;
import android.text.Html;
import com.anilili.data.model.DiscoverFilters;
import com.anilili.data.model.FuzzyDate;
import com.anilili.data.model.HomeCollections;
import com.anilili.data.model.Media;
import com.anilili.data.model.MediaPage;
import com.anilili.data.model.NextAiringEpisode;
import com.anilili.data.model.WatchedFilter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import p041E6.C0907f;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1120B;
import p050F6.C1157z;
import p091K4.C2081G3;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p129P.AbstractC3487a;
import p159S4.AbstractC4092M0;
import p174U3.AbstractC4759u;
import p193W4.C5257D0;
import p193W4.C5379n2;
import p193W4.C5393r0;
import p193W4.C5400t;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p195W6.C5457x;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p304j$.time.LocalDate;
import p304j$.util.concurrent.ConcurrentHashMap;
import p304j$.util.concurrent.ConcurrentMap$EL;
import p307j1.AbstractC8900l;
import p333m0.AbstractC10102f;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;
import p437y4.C12221l1;
import p442z0.AbstractC12295c;

/* renamed from: k5.c8 */
/* loaded from: classes3.dex */
public final class C9256c8 {

    /* renamed from: a */
    public static final C9256c8 f39014a = new C9256c8();

    /* renamed from: b */
    public static final C7047n f39015b = new C7047n("<[^>]+>");

    /* renamed from: c */
    public static final ConcurrentHashMap f39016c = new ConcurrentHashMap();

    /* renamed from: d */
    public static final ConcurrentHashMap f39017d = new ConcurrentHashMap();

    /* renamed from: e */
    public static final ConcurrentHashMap f39018e = new ConcurrentHashMap();

    /* renamed from: f */
    public static final ConcurrentHashMap f39019f = new ConcurrentHashMap();

    /* renamed from: g */
    public static final ConcurrentHashMap f39020g = new ConcurrentHashMap();

    /* renamed from: a */
    public static InterfaceC10723a m15394a(C9124O3 c9124o3, Object obj) {
        return (InterfaceC10723a) c9124o3.mo350c(obj);
    }

    /* renamed from: b */
    public static InterfaceC10723a m15395b(C9124O3 c9124o3, Object obj) {
        return (InterfaceC10723a) c9124o3.mo350c(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00af  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C9132P2 m15396c(int i8, Media media) {
        Integer seasonYear;
        int i9;
        String best;
        String bannerImage;
        AbstractC5444k.m9028h(media, "<this>");
        List<String> genres = media.getGenres();
        ArrayList arrayList = new ArrayList();
        for (Object obj : genres) {
            if (!AbstractC7049p.m12354c1((String) obj)) {
                arrayList.add(obj);
            }
        }
        FuzzyDate startDate = media.getStartDate();
        int intValue = ((startDate == null || (seasonYear = startDate.getYear()) == null) && (seasonYear = media.getSeasonYear()) == null) ? 0 : seasonYear.intValue();
        int id = media.getId();
        String preferred = media.getTitle().getPreferred();
        String str = (String) AbstractC1147p.m2301M0(arrayList);
        if (str == null) {
            str = "Other";
        }
        String str2 = str;
        String format = media.getFormat();
        if (format == null) {
            format = "TV";
        }
        String str3 = format;
        Integer averageScore = media.getAverageScore();
        int m6301E = AbstractC3487a.m6301E((averageScore == null && (averageScore = media.getMeanScore()) == null) ? 0 : averageScore.intValue(), 0, 100);
        Integer episodes = media.getEpisodes();
        if (episodes == null) {
            NextAiringEpisode nextAiringEpisode = media.getNextAiringEpisode();
            episodes = nextAiringEpisode != null ? nextAiringEpisode.getEpisode() : null;
            if (episodes == null) {
                i9 = 1;
                if (i9 < 1) {
                    i9 = 1;
                }
                Integer duration = media.getDuration();
                int intValue2 = duration == null ? duration.intValue() : 24;
                boolean z8 = !AbstractC5444k.m9023c(media.getStatus(), "FINISHED") || AbstractC5444k.m9023c(media.getStatus(), "CANCELLED");
                int m15186q = AbstractC9053G4.m15186q(media.getId(), 1);
                best = media.getCoverImage().getBest();
                if (best == null) {
                    best = "";
                }
                bannerImage = media.getBannerImage();
                if (bannerImage == null) {
                    bannerImage = "";
                }
                String description = media.getDescription();
                String m12327g = f39015b.m12327g(description != null ? description : "", " ");
                int i10 = i9;
                String obj2 = (Build.VERSION.SDK_INT < 24 ? AbstractC8900l.m14810c(m12327g) : Html.fromHtml(m12327g)).toString();
                Pattern compile = Pattern.compile("\\s+");
                AbstractC5444k.m9027g(compile, "compile(...)");
                AbstractC5444k.m9028h(obj2, "input");
                String replaceAll = compile.matcher(obj2).replaceAll(" ");
                AbstractC5444k.m9027g(replaceAll, "replaceAll(...)");
                return new C9132P2(id, i8, preferred, str2, str3, intValue, m6301E, i10, intValue2, z8, m15186q, best, bannerImage, AbstractC7049p.m12333E1(replaceAll).toString(), arrayList, null, null, null, AbstractC4092M0.m7266e(media), false, null, 16482304);
            }
        }
        i9 = episodes.intValue();
        if (i9 < 1) {
        }
        Integer duration2 = media.getDuration();
        if (duration2 == null) {
        }
        if (AbstractC5444k.m9023c(media.getStatus(), "FINISHED")) {
        }
        int m15186q2 = AbstractC9053G4.m15186q(media.getId(), 1);
        best = media.getCoverImage().getBest();
        if (best == null) {
        }
        bannerImage = media.getBannerImage();
        if (bannerImage == null) {
        }
        String description2 = media.getDescription();
        String m12327g2 = f39015b.m12327g(description2 != null ? description2 : "", " ");
        int i102 = i9;
        String obj22 = (Build.VERSION.SDK_INT < 24 ? AbstractC8900l.m14810c(m12327g2) : Html.fromHtml(m12327g2)).toString();
        Pattern compile2 = Pattern.compile("\\s+");
        AbstractC5444k.m9027g(compile2, "compile(...)");
        AbstractC5444k.m9028h(obj22, "input");
        String replaceAll2 = compile2.matcher(obj22).replaceAll(" ");
        AbstractC5444k.m9027g(replaceAll2, "replaceAll(...)");
        return new C9132P2(id, i8, preferred, str2, str3, intValue, m6301E, i102, intValue2, z8, m15186q2, best, bannerImage, AbstractC7049p.m12333E1(replaceAll2).toString(), arrayList, null, null, null, AbstractC4092M0.m7266e(media), false, null, 16482304);
    }

    /* renamed from: d */
    public static C9132P2 m15397d(C5379n2 c5379n2, int i8) {
        AbstractC5444k.m9028h(c5379n2, "<this>");
        String str = (String) AbstractC1147p.m2301M0(c5379n2.f21850g);
        if (str == null) {
            str = "Other";
        }
        String str2 = str;
        int i9 = c5379n2.f21856m;
        Integer valueOf = Integer.valueOf(i9);
        if (i9 <= 0) {
            valueOf = null;
        }
        int intValue = valueOf != null ? valueOf.intValue() : 0;
        int m6301E = AbstractC3487a.m6301E(c5379n2.f21851h, 0, 100);
        int i10 = c5379n2.f21852i;
        return new C9132P2(c5379n2.f21844a, i8, c5379n2.f21845b, str2, "MANGA", intValue, m6301E, i10 < 1 ? 1 : i10, 0, AbstractC7056w.m12384B0(c5379n2.f21857n, "FINISHED", true), AbstractC9053G4.m15186q(c5379n2.f21844a, 2), c5379n2.f21847d, c5379n2.f21848e, c5379n2.f21849f, c5379n2.f21850g, null, null, null, false, false, null, 16744448);
    }

    /* renamed from: h */
    public static final ArrayList m15398h(List list) {
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (hashSet.add(Integer.valueOf(((Media) obj).getId()))) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
        int size = arrayList.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            Object obj2 = arrayList.get(i9);
            i9++;
            int i10 = i8 + 1;
            if (i8 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            arrayList2.add(m15396c(i10, (Media) obj2));
            i8 = i10;
        }
        return arrayList2;
    }

    /* renamed from: i */
    public static final ArrayList m15399i(List list) {
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (hashSet.add(Integer.valueOf(((C5379n2) obj).f21844a))) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i8 = 0;
        int i9 = 0;
        while (i9 < size) {
            Object obj2 = arrayList.get(i9);
            i9++;
            C5379n2 c5379n2 = (C5379n2) obj2;
            f39016c.put(Integer.valueOf(c5379n2.f21844a), c5379n2);
        }
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
        int size2 = arrayList.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj3 = arrayList.get(i10);
            i10++;
            int i11 = i8 + 1;
            if (i8 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            arrayList2.add(m15397d((C5379n2) obj3, i11));
            i8 = i11;
        }
        return arrayList2;
    }

    /* renamed from: j */
    public static C5379n2 m15400j(C9132P2 c9132p2) {
        AbstractC5444k.m9028h(c9132p2, "item");
        C5379n2 c5379n2 = (C5379n2) f39016c.get(Integer.valueOf(c9132p2.f38350a));
        if (c5379n2 != null) {
            return c5379n2;
        }
        String str = c9132p2.f38359j ? "FINISHED" : "";
        int i8 = c9132p2.f38350a;
        String str2 = c9132p2.f38352c;
        return new C5379n2(i8, str2, str2, c9132p2.f38361l, c9132p2.f38362m, c9132p2.f38363n, c9132p2.f38364o, c9132p2.f38356g, c9132p2.f38357h, null, 0L, null, c9132p2.f38355f, str, 3584);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0343 A[Catch: all -> 0x0055, TryCatch #0 {all -> 0x0055, blocks: (B:126:0x004c, B:85:0x02e6, B:86:0x02f7, B:88:0x02fd, B:90:0x0309, B:96:0x031a, B:100:0x0313, B:102:0x031e, B:105:0x0336, B:109:0x0343, B:110:0x0349, B:79:0x0283, B:81:0x028a, B:115:0x04ad, B:116:0x04b2), top: B:7:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x04ad A[Catch: all -> 0x0055, TRY_ENTER, TryCatch #0 {all -> 0x0055, blocks: (B:126:0x004c, B:85:0x02e6, B:86:0x02f7, B:88:0x02fd, B:90:0x0309, B:96:0x031a, B:100:0x0313, B:102:0x031e, B:105:0x0336, B:109:0x0343, B:110:0x0349, B:79:0x0283, B:81:0x028a, B:115:0x04ad, B:116:0x04b2), top: B:7:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x04b3 A[Catch: all -> 0x020d, TRY_ENTER, TryCatch #3 {all -> 0x020d, blocks: (B:13:0x01e7, B:15:0x01f4, B:17:0x01f9, B:19:0x01fd, B:28:0x0213, B:74:0x021f, B:76:0x022b, B:117:0x04b3, B:118:0x04b8), top: B:12:0x01e7 }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0367 A[Catch: all -> 0x0416, TryCatch #1 {all -> 0x0416, blocks: (B:41:0x03dd, B:42:0x03f5, B:44:0x03fb, B:46:0x0403, B:48:0x041a, B:49:0x041f, B:51:0x0420, B:53:0x0426, B:54:0x0443, B:56:0x0449, B:59:0x045b, B:32:0x035c, B:34:0x0367, B:36:0x036b, B:69:0x0487, B:70:0x048c, B:71:0x048d, B:64:0x0434), top: B:40:0x03dd }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x03fb A[Catch: all -> 0x0416, TryCatch #1 {all -> 0x0416, blocks: (B:41:0x03dd, B:42:0x03f5, B:44:0x03fb, B:46:0x0403, B:48:0x041a, B:49:0x041f, B:51:0x0420, B:53:0x0426, B:54:0x0443, B:56:0x0449, B:59:0x045b, B:32:0x035c, B:34:0x0367, B:36:0x036b, B:69:0x0487, B:70:0x048c, B:71:0x048d, B:64:0x0434), top: B:40:0x03dd }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0426 A[Catch: all -> 0x0416, TryCatch #1 {all -> 0x0416, blocks: (B:41:0x03dd, B:42:0x03f5, B:44:0x03fb, B:46:0x0403, B:48:0x041a, B:49:0x041f, B:51:0x0420, B:53:0x0426, B:54:0x0443, B:56:0x0449, B:59:0x045b, B:32:0x035c, B:34:0x0367, B:36:0x036b, B:69:0x0487, B:70:0x048c, B:71:0x048d, B:64:0x0434), top: B:40:0x03dd }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0449 A[Catch: all -> 0x0416, TryCatch #1 {all -> 0x0416, blocks: (B:41:0x03dd, B:42:0x03f5, B:44:0x03fb, B:46:0x0403, B:48:0x041a, B:49:0x041f, B:51:0x0420, B:53:0x0426, B:54:0x0443, B:56:0x0449, B:59:0x045b, B:32:0x035c, B:34:0x0367, B:36:0x036b, B:69:0x0487, B:70:0x048c, B:71:0x048d, B:64:0x0434), top: B:40:0x03dd }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0434 A[Catch: all -> 0x0416, TryCatch #1 {all -> 0x0416, blocks: (B:41:0x03dd, B:42:0x03f5, B:44:0x03fb, B:46:0x0403, B:48:0x041a, B:49:0x041f, B:51:0x0420, B:53:0x0426, B:54:0x0443, B:56:0x0449, B:59:0x045b, B:32:0x035c, B:34:0x0367, B:36:0x036b, B:69:0x0487, B:70:0x048c, B:71:0x048d, B:64:0x0434), top: B:40:0x03dd }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x048d A[Catch: all -> 0x0416, TRY_LEAVE, TryCatch #1 {all -> 0x0416, blocks: (B:41:0x03dd, B:42:0x03f5, B:44:0x03fb, B:46:0x0403, B:48:0x041a, B:49:0x041f, B:51:0x0420, B:53:0x0426, B:54:0x0443, B:56:0x0449, B:59:0x045b, B:32:0x035c, B:34:0x0367, B:36:0x036b, B:69:0x0487, B:70:0x048c, B:71:0x048d, B:64:0x0434), top: B:40:0x03dd }] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x022b A[Catch: all -> 0x020d, TRY_LEAVE, TryCatch #3 {all -> 0x020d, blocks: (B:13:0x01e7, B:15:0x01f4, B:17:0x01f9, B:19:0x01fd, B:28:0x0213, B:74:0x021f, B:76:0x022b, B:117:0x04b3, B:118:0x04b8), top: B:12:0x01e7 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x028a A[Catch: all -> 0x0055, TryCatch #0 {all -> 0x0055, blocks: (B:126:0x004c, B:85:0x02e6, B:86:0x02f7, B:88:0x02fd, B:90:0x0309, B:96:0x031a, B:100:0x0313, B:102:0x031e, B:105:0x0336, B:109:0x0343, B:110:0x0349, B:79:0x0283, B:81:0x028a, B:115:0x04ad, B:116:0x04b2), top: B:7:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02fd A[Catch: all -> 0x0055, TryCatch #0 {all -> 0x0055, blocks: (B:126:0x004c, B:85:0x02e6, B:86:0x02f7, B:88:0x02fd, B:90:0x0309, B:96:0x031a, B:100:0x0313, B:102:0x031e, B:105:0x0336, B:109:0x0343, B:110:0x0349, B:79:0x0283, B:81:0x028a, B:115:0x04ad, B:116:0x04b2), top: B:7:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x031a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02f7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0034  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [q7.a] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r11v15, types: [W6.x, com.anilili.data.model.MediaPage] */
    /* JADX WARN: Type inference failed for: r12v28, types: [k5.V7] */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r22v2 */
    /* JADX WARN: Type inference failed for: r22v3, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r22v4 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x047f -> B:32:0x035c). Please report as a decompilation issue!!! */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15401e(int i8, AbstractC3097c abstractC3097c, String str, String str2) {
        C9226Z7 c9226z7;
        int i9;
        Throwable th;
        Set set;
        String lowerCase;
        InterfaceC10723a interfaceC10723a;
        Set set2;
        int i10;
        int i11;
        C5457x c5457x;
        MediaPage mediaPage;
        int i12;
        InterfaceC10723a interfaceC10723a2;
        Set set3;
        String str3;
        int i13;
        InterfaceC10723a interfaceC10723a3;
        int i14;
        C5457x c5457x2;
        Integer seasonYear;
        Integer num;
        Set set4;
        int i15;
        C12221l1 c12221l1;
        int i16;
        Set set5;
        MediaPage mediaPage2;
        ArrayList arrayList;
        Object obj;
        C5457x c5457x3;
        C12221l1 c12221l12;
        C9208X7 c9208x7;
        ?? r12;
        int i17;
        Throwable th2;
        try {
            if (abstractC3097c instanceof C9226Z7) {
                c9226z7 = (C9226Z7) abstractC3097c;
                int i18 = c9226z7.f38886y;
                if ((i18 & Integer.MIN_VALUE) != 0) {
                    c9226z7.f38886y = i18 - Integer.MIN_VALUE;
                    Object obj2 = c9226z7.f38884w;
                    EnumC2975a enumC2975a = EnumC2975a.f10724m;
                    i9 = c9226z7.f38886y;
                    ConcurrentHashMap concurrentHashMap = f39019f;
                    ?? r10 = 5000;
                    if (i9 != 0) {
                        th = null;
                        AbstractC4759u.m7881Y(obj2);
                        int i19 = i8;
                        if (i19 < 1) {
                            i19 = 1;
                        }
                        if (str2 != null) {
                            String str4 = !AbstractC7049p.m12354c1(str2) ? str2 : null;
                            if (str4 != null) {
                                set = AbstractC12295c.m19518M(str4);
                                if (set == null) {
                                    set = C1120B.f3914m;
                                }
                                Set set6 = set;
                                if (AbstractC7049p.m12354c1(str)) {
                                    C12221l1 c12221l13 = AbstractC10102f.f43269a;
                                    if (c12221l13 == null) {
                                        AbstractC5444k.m9032l("repository");
                                        throw null;
                                    }
                                    DiscoverFilters discoverFilters = new DiscoverFilters(str, set6, (Set) null, (Set) null, (Set) null, (Integer) null, (String) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (Integer) null, false, (WatchedFilter) null, (String) null, 2097148, (AbstractC5439f) null);
                                    c9226z7.f38877p = i19;
                                    c9226z7.f38886y = 1;
                                    Set set7 = C12221l1.f51585q;
                                    Object m19440n = c12221l13.m19440n(discoverFilters, i19, false, c9226z7);
                                    if (m19440n != enumC2975a) {
                                        i11 = i19;
                                        obj2 = m19440n;
                                        MediaPage mediaPage3 = (MediaPage) obj2;
                                        List<Media> items = mediaPage3.getItems();
                                        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(items, 10));
                                        int i20 = 0;
                                        while (r2.hasNext()) {
                                        }
                                        boolean hasNextPage = mediaPage3.getHasNextPage();
                                        Integer num2 = new Integer(mediaPage3.getTotal());
                                        return new C9190V7(arrayList2, i11, hasNextPage, (Integer) (num2.intValue() <= 0 ? num2 : th), mediaPage3.getTotal() < 5000);
                                    }
                                } else {
                                    lowerCase = (str2 == null ? "" : str2).toLowerCase(Locale.ROOT);
                                    AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                                    Object computeIfAbsent = ConcurrentMap$EL.computeIfAbsent(f39017d, lowerCase, new C2081G3(6, new C9124O3(25)));
                                    AbstractC5444k.m9027g(computeIfAbsent, "computeIfAbsent(...)");
                                    InterfaceC10723a interfaceC10723a4 = (InterfaceC10723a) computeIfAbsent;
                                    c9226z7.f38879r = set6;
                                    c9226z7.f38880s = lowerCase;
                                    c9226z7.f38881t = interfaceC10723a4;
                                    c9226z7.f38877p = i19;
                                    c9226z7.f38886y = 2;
                                    if (((C10725c) interfaceC10723a4).m17199d(c9226z7) != enumC2975a) {
                                        interfaceC10723a = interfaceC10723a4;
                                        set2 = set6;
                                        i10 = i19;
                                        c5457x3 = new C5457x();
                                        Object obj3 = concurrentHashMap.get(lowerCase);
                                        c5457x3.f22113m = obj3;
                                        if (i10 > 1) {
                                            i17 = r12.f38708b;
                                            th2 = r12;
                                            if (i17 != i10) {
                                            }
                                            if (th2 != null) {
                                            }
                                        }
                                        if (i10 != 1) {
                                            c5457x2 = c5457x3;
                                            i14 = i10;
                                            interfaceC10723a3 = interfaceC10723a;
                                        }
                                        int year = LocalDate.now().getYear();
                                        c12221l12 = AbstractC10102f.f43269a;
                                        if (c12221l12 != null) {
                                        }
                                    }
                                }
                                return enumC2975a;
                            }
                        }
                        set = null;
                        if (set == null) {
                        }
                        Set set62 = set;
                        if (AbstractC7049p.m12354c1(str)) {
                        }
                        return enumC2975a;
                    }
                    if (i9 == 1) {
                        th = null;
                        int i21 = c9226z7.f38877p;
                        AbstractC4759u.m7881Y(obj2);
                        i11 = i21;
                        MediaPage mediaPage32 = (MediaPage) obj2;
                        List<Media> items2 = mediaPage32.getItems();
                        ArrayList arrayList22 = new ArrayList(AbstractC1149r.m2354q0(items2, 10));
                        int i202 = 0;
                        for (Object obj4 : items2) {
                            int i22 = i202 + 1;
                            if (i202 < 0) {
                                AbstractC1148q.m2353p0();
                                throw th;
                            }
                            arrayList22.add(m15396c(((i11 - 1) * 30) + i202 + 1, (Media) obj4));
                            i202 = i22;
                        }
                        boolean hasNextPage2 = mediaPage32.getHasNextPage();
                        Integer num22 = new Integer(mediaPage32.getTotal());
                        return new C9190V7(arrayList22, i11, hasNextPage2, (Integer) (num22.intValue() <= 0 ? num22 : th), mediaPage32.getTotal() < 5000);
                    }
                    if (i9 == 2) {
                        th = null;
                        i10 = c9226z7.f38877p;
                        interfaceC10723a = (InterfaceC10723a) c9226z7.f38881t;
                        lowerCase = (String) c9226z7.f38880s;
                        Set set8 = c9226z7.f38879r;
                        AbstractC4759u.m7881Y(obj2);
                        set2 = set8;
                        try {
                            c5457x3 = new C5457x();
                            Object obj32 = concurrentHashMap.get(lowerCase);
                            c5457x3.f22113m = obj32;
                            if (i10 > 1 && (c9208x7 = (C9208X7) obj32) != null && (r12 = c9208x7.f38814f) != 0) {
                                i17 = r12.f38708b;
                                th2 = r12;
                                if (i17 != i10) {
                                    th2 = th;
                                }
                                if (th2 != null) {
                                    ((C10725c) interfaceC10723a).m17201f(null);
                                    return th2;
                                }
                            }
                            if (i10 != 1 && obj32 != null && ((C9208X7) obj32).f38811c == i10) {
                                c5457x2 = c5457x3;
                                i14 = i10;
                                interfaceC10723a3 = interfaceC10723a;
                            }
                            int year2 = LocalDate.now().getYear();
                            c12221l12 = AbstractC10102f.f43269a;
                            if (c12221l12 != null) {
                                AbstractC5444k.m9032l("repository");
                                throw null;
                            }
                            DiscoverFilters discoverFilters2 = new DiscoverFilters((String) null, set2, (Set) null, (Set) null, (Set) null, (Integer) null, (String) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (Integer) null, false, (WatchedFilter) null, (String) null, 2097149, (AbstractC5439f) null);
                            c9226z7.f38879r = set2;
                            c9226z7.f38880s = lowerCase;
                            c9226z7.f38881t = interfaceC10723a;
                            c9226z7.f38882u = c5457x3;
                            c9226z7.f38877p = i10;
                            c9226z7.f38878q = year2;
                            c9226z7.f38886y = 3;
                            Set set9 = C12221l1.f51585q;
                            Object m19440n2 = c12221l12.m19440n(discoverFilters2, 1, false, c9226z7);
                            if (m19440n2 != enumC2975a) {
                                c5457x = c5457x3;
                                obj2 = m19440n2;
                                set4 = set2;
                                interfaceC10723a2 = interfaceC10723a;
                                str3 = lowerCase;
                                i15 = i10;
                                i13 = year2;
                                mediaPage = (MediaPage) obj2;
                                c12221l1 = AbstractC10102f.f43269a;
                                if (c12221l1 != null) {
                                }
                            }
                            return enumC2975a;
                        } catch (Throwable th3) {
                            th = th3;
                            r10 = interfaceC10723a;
                            ((C10725c) r10).m17201f(null);
                            throw th;
                        }
                    }
                    try {
                        if (i9 == 3) {
                            th = null;
                            i13 = c9226z7.f38878q;
                            int i23 = c9226z7.f38877p;
                            C5457x c5457x4 = c9226z7.f38882u;
                            InterfaceC10723a interfaceC10723a5 = (InterfaceC10723a) c9226z7.f38881t;
                            String str5 = (String) c9226z7.f38880s;
                            Set set10 = c9226z7.f38879r;
                            AbstractC4759u.m7881Y(obj2);
                            interfaceC10723a2 = interfaceC10723a5;
                            set4 = set10;
                            c5457x = c5457x4;
                            i15 = i23;
                            str3 = str5;
                            mediaPage = (MediaPage) obj2;
                            c12221l1 = AbstractC10102f.f43269a;
                            if (c12221l1 != null) {
                                AbstractC5444k.m9032l("repository");
                                throw null;
                            }
                            DiscoverFilters discoverFilters3 = new DiscoverFilters((String) null, set4, (Set) null, (Set) null, (Set) null, (Integer) null, (String) null, (Integer) null, (String) null, new Integer(i13 + 1), (Integer) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (Integer) null, false, (WatchedFilter) null, "START_DATE_DESC", 1048061, (AbstractC5439f) null);
                            c9226z7.f38879r = set4;
                            c9226z7.f38880s = str3;
                            c9226z7.f38881t = interfaceC10723a2;
                            c9226z7.f38882u = c5457x;
                            c9226z7.f38883v = mediaPage;
                            c9226z7.f38877p = i15;
                            c9226z7.f38878q = i13;
                            c9226z7.f38886y = 4;
                            Set set11 = C12221l1.f51585q;
                            obj2 = c12221l1.m19440n(discoverFilters3, 1, false, c9226z7);
                            if (obj2 == enumC2975a) {
                                return enumC2975a;
                            }
                            i12 = i15;
                            set3 = set4;
                            List<Media> items3 = ((MediaPage) obj2).getItems();
                            ArrayList arrayList3 = new ArrayList();
                            while (r0.hasNext()) {
                            }
                            Integer num3 = (Integer) AbstractC1147p.m2309U0(arrayList3);
                            Integer num4 = new Integer(mediaPage.getTotal());
                            C9208X7 c9208x72 = new C9208X7(Math.max(i13, num3 == null ? num3.intValue() : 0), num4.intValue() <= 0 ? num4 : th, mediaPage.getTotal() < 5000);
                            c5457x.f22113m = c9208x72;
                            concurrentHashMap.put(str3, c9208x72);
                            set2 = set3;
                            interfaceC10723a3 = interfaceC10723a2;
                            i14 = i12;
                            c5457x2 = c5457x;
                        } else if (i9 == 4) {
                            i13 = c9226z7.f38878q;
                            i12 = c9226z7.f38877p;
                            mediaPage = c9226z7.f38883v;
                            c5457x = c9226z7.f38882u;
                            InterfaceC10723a interfaceC10723a6 = (InterfaceC10723a) c9226z7.f38881t;
                            th = null;
                            str3 = (String) c9226z7.f38880s;
                            set3 = c9226z7.f38879r;
                            AbstractC4759u.m7881Y(obj2);
                            interfaceC10723a2 = interfaceC10723a6;
                            List<Media> items32 = ((MediaPage) obj2).getItems();
                            ArrayList arrayList32 = new ArrayList();
                            for (Media media : items32) {
                                FuzzyDate startDate = media.getStartDate();
                                if (startDate != null) {
                                    seasonYear = startDate.getYear();
                                    if (seasonYear == null) {
                                    }
                                    num = seasonYear;
                                    if (num == null) {
                                        arrayList32.add(num);
                                    }
                                }
                                seasonYear = media.getSeasonYear();
                                num = seasonYear;
                                if (num == null) {
                                }
                            }
                            Integer num32 = (Integer) AbstractC1147p.m2309U0(arrayList32);
                            Integer num42 = new Integer(mediaPage.getTotal());
                            C9208X7 c9208x722 = new C9208X7(Math.max(i13, num32 == null ? num32.intValue() : 0), num42.intValue() <= 0 ? num42 : th, mediaPage.getTotal() < 5000);
                            c5457x.f22113m = c9208x722;
                            concurrentHashMap.put(str3, c9208x722);
                            set2 = set3;
                            interfaceC10723a3 = interfaceC10723a2;
                            i14 = i12;
                            c5457x2 = c5457x;
                        } else {
                            if (i9 != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            int i24 = c9226z7.f38877p;
                            c5457x2 = (C5457x) c9226z7.f38881t;
                            InterfaceC10723a interfaceC10723a7 = (InterfaceC10723a) c9226z7.f38880s;
                            set5 = c9226z7.f38879r;
                            AbstractC4759u.m7881Y(obj2);
                            i16 = i24;
                            interfaceC10723a3 = interfaceC10723a7;
                            try {
                                mediaPage2 = (MediaPage) obj2;
                                List<Media> items4 = mediaPage2.getItems();
                                arrayList = new ArrayList(AbstractC1149r.m2354q0(items4, 10));
                                int i25 = 0;
                                for (Object obj5 : items4) {
                                    int i26 = i25 + 1;
                                    if (i25 < 0) {
                                        AbstractC1148q.m2353p0();
                                        throw null;
                                    }
                                    arrayList.add(m15396c(((i16 - 1) * 30) + i25 + 1, (Media) obj5));
                                    i25 = i26;
                                }
                                if (mediaPage2.getHasNextPage()) {
                                    Object obj6 = c5457x2.f22113m;
                                    C9208X7 c9208x73 = (C9208X7) obj6;
                                    c9208x73.f38812d--;
                                    ((C9208X7) obj6).f38813e = 1;
                                } else {
                                    C9208X7 c9208x74 = (C9208X7) c5457x2.f22113m;
                                    int i27 = c9208x74.f38813e;
                                    c9208x74.f38813e = i27 + 1;
                                    AbstractC12295c.m19530g(i27);
                                }
                                if (arrayList.isEmpty()) {
                                    Object obj7 = c5457x2.f22113m;
                                    C9190V7 c9190v7 = new C9190V7(arrayList, i16, ((C9208X7) obj7).f38812d >= 1900, ((C9208X7) obj7).f38809a, ((C9208X7) obj7).f38810b);
                                    ((C9208X7) obj7).f38814f = c9190v7;
                                    ((C9208X7) obj7).f38811c = i16 + 1;
                                    ((C10725c) interfaceC10723a3).m17201f(null);
                                    return c9190v7;
                                }
                                i14 = i16;
                                th = null;
                                set2 = set5;
                            } catch (Throwable th4) {
                                th = th4;
                                r10 = interfaceC10723a3;
                                ((C10725c) r10).m17201f(null);
                                throw th;
                            }
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        r10 = 5;
                        ((C10725c) r10).m17201f(null);
                        throw th;
                    }
                    obj = c5457x2.f22113m;
                    if (((C9208X7) obj).f38812d < 1900) {
                        C9190V7 c9190v72 = new C9190V7((List) C1157z.f3959m, i14, false, ((C9208X7) obj).f38809a, ((C9208X7) obj).f38810b);
                        ((C9208X7) obj).f38814f = c9190v72;
                        ((C9208X7) obj).f38811c = i14 + 1;
                        ((C10725c) interfaceC10723a3).m17201f(null);
                        return c9190v72;
                    }
                    C12221l1 c12221l14 = AbstractC10102f.f43269a;
                    if (c12221l14 == null) {
                        AbstractC5444k.m9032l("repository");
                        throw null;
                    }
                    DiscoverFilters discoverFilters4 = new DiscoverFilters((String) null, set2, (Set) null, (Set) null, (Set) null, (Integer) null, (String) null, (Integer) null, (String) null, new Integer(((C9208X7) c5457x2.f22113m).f38812d), new Integer(((C9208X7) c5457x2.f22113m).f38812d), (String) null, (String) null, (String) null, (String) null, (Integer) null, (Integer) null, (Integer) null, false, (WatchedFilter) null, "POPULARITY_DESC", 1047037, (AbstractC5439f) null);
                    int i28 = ((C9208X7) c5457x2.f22113m).f38813e;
                    c9226z7.f38879r = set2;
                    c9226z7.f38880s = interfaceC10723a3;
                    c9226z7.f38881t = c5457x2;
                    ?? r11 = th;
                    c9226z7.f38882u = r11;
                    c9226z7.f38883v = r11;
                    c9226z7.f38877p = i14;
                    c9226z7.f38886y = 5;
                    Set set12 = C12221l1.f51585q;
                    obj2 = c12221l14.m19440n(discoverFilters4, i28, false, c9226z7);
                    if (obj2 != enumC2975a) {
                        set5 = set2;
                        i16 = i14;
                        mediaPage2 = (MediaPage) obj2;
                        List<Media> items42 = mediaPage2.getItems();
                        arrayList = new ArrayList(AbstractC1149r.m2354q0(items42, 10));
                        int i252 = 0;
                        while (r8.hasNext()) {
                        }
                        if (mediaPage2.getHasNextPage()) {
                        }
                        if (arrayList.isEmpty()) {
                        }
                    }
                    return enumC2975a;
                }
            }
            if (i9 != 0) {
            }
            obj = c5457x2.f22113m;
            if (((C9208X7) obj).f38812d < 1900) {
            }
        } catch (Throwable th6) {
            th = th6;
        }
        c9226z7 = new C9226Z7(this, abstractC3097c);
        Object obj22 = c9226z7.f38884w;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c9226z7.f38886y;
        ConcurrentHashMap concurrentHashMap2 = f39019f;
        ?? r102 = 5000;
    }

    /* JADX WARN: Code restructure failed: missing block: B:196:0x00f4, code lost:
    
        if (r6 == r3) goto L149;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x033c A[Catch: all -> 0x034d, LOOP:0: B:21:0x0336->B:23:0x033c, LOOP_END, TryCatch #6 {all -> 0x034d, blocks: (B:20:0x032c, B:21:0x0336, B:23:0x033c, B:25:0x0351, B:26:0x0365, B:28:0x036b, B:30:0x0373, B:32:0x0386, B:33:0x038b, B:36:0x038c, B:38:0x0392, B:39:0x03b0, B:41:0x03b6, B:44:0x03c5, B:63:0x03a0), top: B:19:0x032c }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x036b A[Catch: all -> 0x034d, TryCatch #6 {all -> 0x034d, blocks: (B:20:0x032c, B:21:0x0336, B:23:0x033c, B:25:0x0351, B:26:0x0365, B:28:0x036b, B:30:0x0373, B:32:0x0386, B:33:0x038b, B:36:0x038c, B:38:0x0392, B:39:0x03b0, B:41:0x03b6, B:44:0x03c5, B:63:0x03a0), top: B:19:0x032c }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0392 A[Catch: all -> 0x034d, TryCatch #6 {all -> 0x034d, blocks: (B:20:0x032c, B:21:0x0336, B:23:0x033c, B:25:0x0351, B:26:0x0365, B:28:0x036b, B:30:0x0373, B:32:0x0386, B:33:0x038b, B:36:0x038c, B:38:0x0392, B:39:0x03b0, B:41:0x03b6, B:44:0x03c5, B:63:0x03a0), top: B:19:0x032c }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x03b6 A[Catch: all -> 0x034d, TryCatch #6 {all -> 0x034d, blocks: (B:20:0x032c, B:21:0x0336, B:23:0x033c, B:25:0x0351, B:26:0x0365, B:28:0x036b, B:30:0x0373, B:32:0x0386, B:33:0x038b, B:36:0x038c, B:38:0x0392, B:39:0x03b0, B:41:0x03b6, B:44:0x03c5, B:63:0x03a0), top: B:19:0x032c }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x02e3 A[Catch: all -> 0x0059, TryCatch #3 {all -> 0x0059, blocks: (B:16:0x004e, B:49:0x02d8, B:51:0x02e3, B:54:0x02f1, B:59:0x03eb), top: B:15:0x004e }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x03eb A[Catch: all -> 0x0059, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0059, blocks: (B:16:0x004e, B:49:0x02d8, B:51:0x02e3, B:54:0x02f1, B:59:0x03eb), top: B:15:0x004e }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x03a0 A[Catch: all -> 0x034d, TryCatch #6 {all -> 0x034d, blocks: (B:20:0x032c, B:21:0x0336, B:23:0x033c, B:25:0x0351, B:26:0x0365, B:28:0x036b, B:30:0x0373, B:32:0x0386, B:33:0x038b, B:36:0x038c, B:38:0x0392, B:39:0x03b0, B:41:0x03b6, B:44:0x03c5, B:63:0x03a0), top: B:19:0x032c }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0285 A[Catch: all -> 0x007d, TryCatch #5 {all -> 0x007d, blocks: (B:73:0x0076, B:75:0x0270, B:76:0x027f, B:78:0x0285, B:83:0x029c, B:89:0x02a0, B:92:0x02b5, B:96:0x02c0, B:97:0x02c6), top: B:72:0x0076 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02c0 A[Catch: all -> 0x007d, TryCatch #5 {all -> 0x007d, blocks: (B:73:0x0076, B:75:0x0270, B:76:0x027f, B:78:0x0285, B:83:0x029c, B:89:0x02a0, B:92:0x02b5, B:96:0x02c0, B:97:0x02c6), top: B:72:0x0076 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0038  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x0328 -> B:18:0x0055). Please report as a decompilation issue!!! */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15402f(int i8, AbstractC3097c abstractC3097c, String str, String str2) {
        C9236a8 c9236a8;
        int i9;
        int i10;
        int i11;
        String str3;
        InterfaceC10723a interfaceC10723a;
        int i12;
        int i13;
        Object m8761i;
        InterfaceC10723a interfaceC10723a2;
        InterfaceC10723a interfaceC10723a3;
        Object obj;
        C9190V7 c9190v7;
        int year;
        String str4;
        int i14;
        Object m8761i2;
        String str5;
        String str6;
        int i15;
        InterfaceC10723a interfaceC10723a4;
        C5457x c5457x;
        C5457x c5457x2;
        String str7;
        int i16;
        C5400t c5400t;
        int i17;
        InterfaceC10723a interfaceC10723a5;
        String str8;
        String str9;
        C5457x c5457x3;
        Iterator it;
        Integer num;
        Object obj2;
        Object m8761i3;
        int i18;
        InterfaceC10723a interfaceC10723a6;
        C5400t c5400t2;
        ArrayList arrayList;
        String str10 = str2;
        if (abstractC3097c instanceof C9236a8) {
            c9236a8 = (C9236a8) abstractC3097c;
            int i19 = c9236a8.f38937y;
            if ((i19 & Integer.MIN_VALUE) != 0) {
                c9236a8.f38937y = i19 - Integer.MIN_VALUE;
                C9236a8 c9236a82 = c9236a8;
                Object obj3 = c9236a82.f38935w;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c9236a82.f38937y;
                ConcurrentHashMap concurrentHashMap = f39020g;
                ConcurrentHashMap concurrentHashMap2 = f39016c;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj3);
                    i10 = i8 < 1 ? 1 : i8;
                    if (AbstractC7049p.m12354c1(str)) {
                        String lowerCase = (str10 == null ? "" : str10).toLowerCase(Locale.ROOT);
                        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                        Object computeIfAbsent = ConcurrentMap$EL.computeIfAbsent(f39018e, lowerCase, new C2081G3(7, new C9124O3(26)));
                        AbstractC5444k.m9027g(computeIfAbsent, "computeIfAbsent(...)");
                        InterfaceC10723a interfaceC10723a7 = (InterfaceC10723a) computeIfAbsent;
                        c9236a82.f38930r = str10;
                        c9236a82.f38931s = lowerCase;
                        c9236a82.f38932t = interfaceC10723a7;
                        c9236a82.f38928p = i10;
                        c9236a82.f38937y = 2;
                        if (((C10725c) interfaceC10723a7).m17199d(c9236a82) != enumC2975a) {
                            i11 = i10;
                            str3 = lowerCase;
                            interfaceC10723a = interfaceC10723a7;
                            C5457x c5457x4 = new C5457x();
                            obj = concurrentHashMap.get(str3);
                            c5457x4.f22113m = obj;
                            if (i11 > 1) {
                            }
                            if (i11 != 1) {
                                if (((C9208X7) obj).f38811c == i11) {
                                }
                            }
                            year = LocalDate.now().getYear();
                            C5257D0 c5257d0 = C5257D0.f21180a;
                            if (str10 != null) {
                            }
                            c9236a82.f38930r = str10;
                            c9236a82.f38931s = str3;
                            c9236a82.f38932t = interfaceC10723a;
                            c9236a82.f38933u = c5457x4;
                            c9236a82.f38928p = i11;
                            c9236a82.f38929q = year;
                            c9236a82.f38937y = 3;
                            interfaceC10723a2 = interfaceC10723a;
                            i14 = 4;
                            m8761i2 = C5257D0.m8761i(1, null, str4, null, null, c9236a82, 58);
                            if (m8761i2 != enumC2975a) {
                            }
                        }
                    } else {
                        C5257D0 c5257d02 = C5257D0.f21180a;
                        String str11 = str10 == null ? "" : str10;
                        c9236a82.f38928p = i10;
                        c9236a82.f38937y = 1;
                        i12 = 5000;
                        i13 = 10;
                        m8761i = C5257D0.m8761i(i10, str, str11, null, null, c9236a82, 56);
                    }
                    return enumC2975a;
                }
                if (i9 == 1) {
                    int i20 = c9236a82.f38928p;
                    AbstractC4759u.m7881Y(obj3);
                    m8761i = obj3;
                    i10 = i20;
                    i12 = 5000;
                    i13 = 10;
                    C5400t c5400t3 = (C5400t) m8761i;
                    for (C5379n2 c5379n2 : c5400t3.f21976a) {
                        concurrentHashMap2.put(new Integer(c5379n2.f21844a), c5379n2);
                    }
                    List list = c5400t3.f21976a;
                    ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(list, i13));
                    int i21 = 0;
                    for (Object obj4 : list) {
                        int i22 = i21 + 1;
                        if (i21 < 0) {
                            AbstractC1148q.m2353p0();
                            throw null;
                        }
                        arrayList2.add(m15397d((C5379n2) obj4, ((i10 - 1) * 24) + i21 + 1));
                        i21 = i22;
                    }
                    int i23 = c5400t3.f21979d;
                    Integer num2 = new Integer(i23);
                    return new C9190V7(arrayList2, c5400t3.f21977b, c5400t3.f21978c, num2.intValue() > 0 ? num2 : null, i23 >= i12);
                }
                if (i9 == 2) {
                    int i24 = c9236a82.f38928p;
                    interfaceC10723a = (InterfaceC10723a) c9236a82.f38932t;
                    String str12 = (String) c9236a82.f38931s;
                    String str13 = c9236a82.f38930r;
                    AbstractC4759u.m7881Y(obj3);
                    i11 = i24;
                    str3 = str12;
                    str10 = str13;
                    try {
                        C5457x c5457x42 = new C5457x();
                        obj = concurrentHashMap.get(str3);
                        c5457x42.f22113m = obj;
                        if (i11 > 1) {
                            try {
                                C9208X7 c9208x7 = (C9208X7) obj;
                                if (c9208x7 != null && (c9190v7 = c9208x7.f38814f) != null) {
                                    if (c9190v7.f38708b != i11) {
                                        c9190v7 = null;
                                    }
                                    if (c9190v7 != null) {
                                        ((C10725c) interfaceC10723a).m17201f(null);
                                        return c9190v7;
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                interfaceC10723a3 = interfaceC10723a;
                                ((C10725c) interfaceC10723a3).m17201f(null);
                                throw th;
                            }
                        }
                        try {
                            if (i11 != 1 && obj != null) {
                                if (((C9208X7) obj).f38811c == i11) {
                                    interfaceC10723a3 = interfaceC10723a;
                                    c5457x2 = c5457x42;
                                    str7 = str10;
                                    i16 = i11;
                                }
                            }
                            m8761i2 = C5257D0.m8761i(1, null, str4, null, null, c9236a82, 58);
                            if (m8761i2 != enumC2975a) {
                                str5 = str10;
                                str6 = str3;
                                i15 = year;
                                interfaceC10723a4 = interfaceC10723a2;
                                c5457x = c5457x42;
                                C5400t c5400t4 = (C5400t) m8761i2;
                                C5257D0 c5257d03 = C5257D0.f21180a;
                                if (str5 != null) {
                                }
                                Integer num3 = new Integer(i15 + 1);
                                c9236a82.f38930r = str5;
                                c9236a82.f38931s = str6;
                                c9236a82.f38932t = interfaceC10723a4;
                                c9236a82.f38933u = c5457x;
                                c9236a82.f38934v = c5400t4;
                                c9236a82.f38928p = i11;
                                c9236a82.f38929q = i15;
                                c9236a82.f38937y = i14;
                                String str14 = str6;
                                String str15 = str5;
                                C5457x c5457x5 = c5457x;
                                obj3 = C5257D0.m8761i(1, null, r9, num3, null, c9236a82, 34);
                                if (obj3 != enumC2975a) {
                                }
                            }
                            return enumC2975a;
                        } catch (Throwable th2) {
                            th = th2;
                            interfaceC10723a3 = interfaceC10723a2;
                            ((C10725c) interfaceC10723a3).m17201f(null);
                            throw th;
                        }
                        year = LocalDate.now().getYear();
                        C5257D0 c5257d04 = C5257D0.f21180a;
                        str4 = str10 != null ? "" : str10;
                        c9236a82.f38930r = str10;
                        c9236a82.f38931s = str3;
                        c9236a82.f38932t = interfaceC10723a;
                        c9236a82.f38933u = c5457x42;
                        c9236a82.f38928p = i11;
                        c9236a82.f38929q = year;
                        c9236a82.f38937y = 3;
                        interfaceC10723a2 = interfaceC10723a;
                        i14 = 4;
                    } catch (Throwable th3) {
                        th = th3;
                        interfaceC10723a2 = interfaceC10723a;
                    }
                } else {
                    if (i9 == 3) {
                        i15 = c9236a82.f38929q;
                        int i25 = c9236a82.f38928p;
                        C5457x c5457x6 = c9236a82.f38933u;
                        InterfaceC10723a interfaceC10723a8 = (InterfaceC10723a) c9236a82.f38932t;
                        String str16 = (String) c9236a82.f38931s;
                        String str17 = c9236a82.f38930r;
                        try {
                            AbstractC4759u.m7881Y(obj3);
                            c5457x = c5457x6;
                            str6 = str16;
                            i11 = i25;
                            interfaceC10723a4 = interfaceC10723a8;
                            str5 = str17;
                            i14 = 4;
                            m8761i2 = obj3;
                        } catch (Throwable th4) {
                            th = th4;
                            interfaceC10723a3 = interfaceC10723a8;
                            ((C10725c) interfaceC10723a3).m17201f(null);
                            throw th;
                        }
                        try {
                            C5400t c5400t42 = (C5400t) m8761i2;
                            C5257D0 c5257d032 = C5257D0.f21180a;
                            String str18 = str5 != null ? "" : str5;
                            Integer num32 = new Integer(i15 + 1);
                            c9236a82.f38930r = str5;
                            c9236a82.f38931s = str6;
                            c9236a82.f38932t = interfaceC10723a4;
                            c9236a82.f38933u = c5457x;
                            c9236a82.f38934v = c5400t42;
                            c9236a82.f38928p = i11;
                            c9236a82.f38929q = i15;
                            c9236a82.f38937y = i14;
                            String str142 = str6;
                            String str152 = str5;
                            C5457x c5457x52 = c5457x;
                            obj3 = C5257D0.m8761i(1, null, str18, num32, null, c9236a82, 34);
                            if (obj3 != enumC2975a) {
                                c5400t = c5400t42;
                                i17 = i11;
                                interfaceC10723a5 = interfaceC10723a4;
                                str8 = str152;
                                str9 = str142;
                                c5457x3 = c5457x52;
                                List list2 = ((C5400t) obj3).f21976a;
                                ArrayList arrayList3 = new ArrayList();
                                it = list2.iterator();
                                while (it.hasNext()) {
                                }
                                Integer num4 = (Integer) AbstractC1147p.m2309U0(arrayList3);
                                num = new Integer(c5400t.f21979d);
                                if (num.intValue() > 0) {
                                }
                                C9208X7 c9208x72 = new C9208X7(Math.max(i15, num4 == null ? num4.intValue() : 0), num, c5400t.f21979d < 5000);
                                c5457x3.f22113m = c9208x72;
                                concurrentHashMap.put(str9, c9208x72);
                                i16 = i17;
                                c5457x2 = c5457x3;
                                interfaceC10723a3 = interfaceC10723a5;
                                str7 = str8;
                            }
                            return enumC2975a;
                        } catch (Throwable th5) {
                            th = th5;
                            interfaceC10723a3 = interfaceC10723a4;
                            ((C10725c) interfaceC10723a3).m17201f(null);
                            throw th;
                        }
                    }
                    if (i9 == 4) {
                        i15 = c9236a82.f38929q;
                        i17 = c9236a82.f38928p;
                        c5400t = c9236a82.f38934v;
                        c5457x3 = c9236a82.f38933u;
                        interfaceC10723a5 = (InterfaceC10723a) c9236a82.f38932t;
                        str9 = (String) c9236a82.f38931s;
                        str8 = c9236a82.f38930r;
                        try {
                            AbstractC4759u.m7881Y(obj3);
                            List list22 = ((C5400t) obj3).f21976a;
                            ArrayList arrayList32 = new ArrayList();
                            it = list22.iterator();
                            while (it.hasNext()) {
                                Integer num5 = new Integer(((C5379n2) it.next()).f21856m);
                                if (num5.intValue() <= 0) {
                                    num5 = null;
                                }
                                if (num5 != null) {
                                    arrayList32.add(num5);
                                }
                            }
                            Integer num42 = (Integer) AbstractC1147p.m2309U0(arrayList32);
                            num = new Integer(c5400t.f21979d);
                            if (num.intValue() > 0) {
                                num = null;
                            }
                            C9208X7 c9208x722 = new C9208X7(Math.max(i15, num42 == null ? num42.intValue() : 0), num, c5400t.f21979d < 5000);
                            c5457x3.f22113m = c9208x722;
                            concurrentHashMap.put(str9, c9208x722);
                            i16 = i17;
                            c5457x2 = c5457x3;
                            interfaceC10723a3 = interfaceC10723a5;
                            str7 = str8;
                        } catch (Throwable th6) {
                            th = th6;
                            interfaceC10723a3 = interfaceC10723a5;
                            ((C10725c) interfaceC10723a3).m17201f(null);
                            throw th;
                        }
                    } else {
                        if (i9 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        i16 = c9236a82.f38928p;
                        c5457x2 = (C5457x) c9236a82.f38932t;
                        interfaceC10723a3 = (InterfaceC10723a) c9236a82.f38931s;
                        str7 = c9236a82.f38930r;
                        try {
                            AbstractC4759u.m7881Y(obj3);
                            m8761i3 = obj3;
                            i18 = i16;
                            interfaceC10723a6 = interfaceC10723a3;
                        } catch (Throwable th7) {
                            th = th7;
                            ((C10725c) interfaceC10723a3).m17201f(null);
                            throw th;
                        }
                        try {
                            c5400t2 = (C5400t) m8761i3;
                            for (C5379n2 c5379n22 : c5400t2.f21976a) {
                                concurrentHashMap2.put(new Integer(c5379n22.f21844a), c5379n22);
                            }
                            List list3 = c5400t2.f21976a;
                            arrayList = new ArrayList(AbstractC1149r.m2354q0(list3, 10));
                            int i26 = 0;
                            for (Object obj5 : list3) {
                                int i27 = i26 + 1;
                                if (i26 < 0) {
                                    AbstractC1148q.m2353p0();
                                    throw null;
                                }
                                arrayList.add(m15397d((C5379n2) obj5, ((i18 - 1) * 24) + i26 + 1));
                                i26 = i27;
                            }
                            if (c5400t2.f21978c) {
                                Object obj6 = c5457x2.f22113m;
                                C9208X7 c9208x73 = (C9208X7) obj6;
                                c9208x73.f38812d--;
                                ((C9208X7) obj6).f38813e = 1;
                            } else {
                                C9208X7 c9208x74 = (C9208X7) c5457x2.f22113m;
                                int i28 = c9208x74.f38813e;
                                c9208x74.f38813e = i28 + 1;
                                AbstractC12295c.m19530g(i28);
                            }
                            if (arrayList.isEmpty()) {
                                Object obj7 = c5457x2.f22113m;
                                C9190V7 c9190v72 = new C9190V7(arrayList, i18, ((C9208X7) obj7).f38812d >= 1900, ((C9208X7) obj7).f38809a, ((C9208X7) obj7).f38810b);
                                ((C9208X7) obj7).f38814f = c9190v72;
                                ((C9208X7) obj7).f38811c = i18 + 1;
                                ((C10725c) interfaceC10723a6).m17201f(null);
                                return c9190v72;
                            }
                            interfaceC10723a3 = interfaceC10723a6;
                            i16 = i18;
                        } catch (Throwable th8) {
                            th = th8;
                            interfaceC10723a3 = interfaceC10723a6;
                            ((C10725c) interfaceC10723a3).m17201f(null);
                            throw th;
                        }
                    }
                }
                obj2 = c5457x2.f22113m;
                if (((C9208X7) obj2).f38812d >= 1900) {
                    int i29 = i16;
                    C9190V7 c9190v73 = new C9190V7((List) C1157z.f3959m, i29, false, ((C9208X7) obj2).f38809a, ((C9208X7) obj2).f38810b);
                    ((C9208X7) obj2).f38814f = c9190v73;
                    ((C9208X7) obj2).f38811c = i29 + 1;
                    ((C10725c) interfaceC10723a3).m17201f(null);
                    return c9190v73;
                }
                C5257D0 c5257d05 = C5257D0.f21180a;
                int i30 = ((C9208X7) obj2).f38813e;
                String str19 = str7 == null ? "" : str7;
                Integer num6 = new Integer(((C9208X7) obj2).f38812d);
                Integer num7 = new Integer(((C9208X7) c5457x2.f22113m).f38812d);
                c9236a82.f38930r = str7;
                c9236a82.f38931s = interfaceC10723a3;
                c9236a82.f38932t = c5457x2;
                c9236a82.f38933u = null;
                c9236a82.f38934v = null;
                c9236a82.f38928p = i16;
                c9236a82.f38937y = 5;
                C9236a8 c9236a83 = c9236a82;
                m8761i3 = C5257D0.m8761i(i30, null, str19, num6, num7, c9236a83, 10);
                if (m8761i3 != enumC2975a) {
                    c9236a82 = c9236a83;
                    i18 = i16;
                    interfaceC10723a6 = interfaceC10723a3;
                    c5400t2 = (C5400t) m8761i3;
                    while (r6.hasNext()) {
                    }
                    List list32 = c5400t2.f21976a;
                    arrayList = new ArrayList(AbstractC1149r.m2354q0(list32, 10));
                    int i262 = 0;
                    while (r6.hasNext()) {
                    }
                    if (c5400t2.f21978c) {
                    }
                    if (arrayList.isEmpty()) {
                    }
                }
                return enumC2975a;
            }
        }
        c9236a8 = new C9236a8(this, abstractC3097c);
        C9236a8 c9236a822 = c9236a8;
        Object obj32 = c9236a822.f38935w;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c9236a822.f38937y;
        ConcurrentHashMap concurrentHashMap3 = f39020g;
        ConcurrentHashMap concurrentHashMap22 = f39016c;
        if (i9 != 0) {
        }
        obj2 = c5457x2.f22113m;
        if (((C9208X7) obj2).f38812d >= 1900) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x00b0, code lost:
    
        if (r9 == r1) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0112, code lost:
    
        if (r9 == r1) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0114 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15403g(EnumC9062H4 enumC9062H4, boolean z8, AbstractC3097c abstractC3097c) {
        C9246b8 c9246b8;
        if (abstractC3097c instanceof C9246b8) {
            c9246b8 = (C9246b8) abstractC3097c;
            int i8 = c9246b8.f38984r;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                c9246b8.f38984r = i8 - Integer.MIN_VALUE;
                Object obj = c9246b8.f38982p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                switch (c9246b8.f38984r) {
                    case 0:
                        AbstractC4759u.m7881Y(obj);
                        switch (enumC9062H4.ordinal()) {
                            case 0:
                                C12221l1 c12221l1 = AbstractC10102f.f43269a;
                                if (c12221l1 == null) {
                                    AbstractC5444k.m9032l("repository");
                                    throw null;
                                }
                                c9246b8.f38984r = 1;
                                obj = C12221l1.m19402v(c12221l1, z8, null, c9246b8, 2);
                                break;
                            case 1:
                                C5257D0 c5257d0 = C5257D0.f21180a;
                                c9246b8.f38984r = 2;
                                obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C5393r0(z8, null), c9246b8);
                                break;
                            case 2:
                            case 3:
                                C9443w5 c9443w5 = C9443w5.f39873a;
                                c9246b8.f38984r = 3;
                                Object m13230k = AbstractC7635F.m13230k(new C9398r5(enumC9062H4, null), c9246b8);
                                return m13230k == enumC2975a ? enumC2975a : m13230k;
                            case 4:
                                C9352m4 c9352m4 = C9352m4.f39410a;
                                c9246b8.f38984r = 4;
                                Object m15582r = c9352m4.m15582r(c9246b8);
                                if (m15582r != enumC2975a) {
                                    return m15582r;
                                }
                                break;
                            case 5:
                                C9278f0 c9278f0 = C9278f0.f39110a;
                                c9246b8.f38984r = 6;
                                Object m13230k2 = AbstractC7635F.m13230k(new C9084K(2, null), c9246b8);
                                if (m13230k2 != enumC2975a) {
                                    return m13230k2;
                                }
                                break;
                            case 6:
                            case 7:
                                C9466z1 c9466z1 = C9466z1.f39967a;
                                c9246b8.f38984r = 5;
                                Object m13212D = AbstractC7635F.m13212D(new C9329k1(enumC9062H4, new C9239b1(2, null), null), c9246b8);
                                if (m13212D != enumC2975a) {
                                    return m13212D;
                                }
                                break;
                            default:
                                throw new C0907f();
                        }
                    case 1:
                        AbstractC4759u.m7881Y(obj);
                        HomeCollections homeCollections = (HomeCollections) obj;
                        return new C9199W7(m15398h(homeCollections.getSpotlight()), m15398h(homeCollections.getNewest()), m15398h(homeCollections.getPopular()), m15398h(homeCollections.getTopRated()), m15398h(AbstractC1147p.m2317c1(AbstractC1147p.m2317c1(AbstractC1147p.m2317c1(AbstractC1147p.m2317c1(AbstractC1147p.m2317c1(homeCollections.getSpotlight(), homeCollections.getNewest()), homeCollections.getPopular()), homeCollections.getMovies()), homeCollections.getTopRated()), homeCollections.getUpcoming())));
                    case 2:
                        AbstractC4759u.m7881Y(obj);
                        Map map = (Map) obj;
                        List list = (List) map.get("Popular");
                        List list2 = C1157z.f3959m;
                        if (list == null) {
                            list = list2;
                        }
                        ArrayList m15399i = m15399i(list);
                        List list3 = (List) map.get("Recently Updated");
                        if (list3 == null) {
                            list3 = list2;
                        }
                        ArrayList m15399i2 = m15399i(list3);
                        List list4 = (List) map.get("Popular");
                        if (list4 == null) {
                            list4 = list2;
                        }
                        ArrayList m15399i3 = m15399i(list4);
                        List list5 = (List) map.get("Top Rated");
                        if (list5 != null) {
                            list2 = list5;
                        }
                        return new C9199W7(m15399i, m15399i2, m15399i3, m15399i(list2), m15399i(AbstractC1149r.m2355r0(map.values())));
                    case 3:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 4:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 5:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 6:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c9246b8 = new C9246b8(this, abstractC3097c);
        Object obj2 = c9246b8.f38982p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        switch (c9246b8.f38984r) {
        }
    }
}
