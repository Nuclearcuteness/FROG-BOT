package p228a5;

import com.anilili.data.model.Media;
import com.anilili.data.model.MediaListEntry;
import com.anilili.data.model.Viewer;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p039E4.C0799B;
import p039E4.C0815S;
import p039E4.C0816T;
import p039E4.C0817U;
import p039E4.C0854p0;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p195W6.C5455v;
import p293h7.InterfaceC7631D;
import p304j$.time.LocalDate;
import p304j$.time.format.DateTimeFormatter;
import p437y4.C12221l1;
import p442z0.AbstractC12295c;

/* renamed from: a5.F0 */
/* loaded from: classes3.dex */
public final class C5931F0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ List f23433A;

    /* renamed from: B */
    public final /* synthetic */ C5945M0 f23434B;

    /* renamed from: q */
    public LinkedHashMap f23435q;

    /* renamed from: r */
    public C5455v f23436r;

    /* renamed from: s */
    public Object f23437s;

    /* renamed from: t */
    public Object f23438t;

    /* renamed from: u */
    public Object f23439u;

    /* renamed from: v */
    public C0854p0 f23440v;

    /* renamed from: w */
    public int f23441w;

    /* renamed from: x */
    public /* synthetic */ Object f23442x;

    /* renamed from: y */
    public final /* synthetic */ C5990j f23443y;

    /* renamed from: z */
    public final /* synthetic */ List f23444z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5931F0(C5990j c5990j, List list, List list2, C5945M0 c5945m0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f23443y = c5990j;
        this.f23444z = list;
        this.f23433A = list2;
        this.f23434B = c5945m0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m9837s(C5945M0 c5945m0, C5455v c5455v, LinkedHashMap linkedHashMap, MediaListEntry mediaListEntry, AbstractC3097c abstractC3097c) {
        C5929E0 c5929e0;
        int i8;
        Media media;
        Media media2;
        Media media3;
        String status;
        C0911j c0911j;
        C0816T m1879a;
        if (abstractC3097c instanceof C5929E0) {
            c5929e0 = (C5929E0) abstractC3097c;
            int i9 = c5929e0.f23430u;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c5929e0.f23430u = i9 - Integer.MIN_VALUE;
                C5929E0 c5929e02 = c5929e0;
                Object obj = c5929e02.f23429t;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c5929e02.f23430u;
                C0900B c0900b = C0900B.f3255a;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    media = mediaListEntry.getMedia();
                    if (media == null) {
                        c5455v.f22111m++;
                        return c0900b;
                    }
                    if (media.getIdMal() == null) {
                        C12221l1 c12221l1 = c5945m0.f23519b;
                        int id = media.getId();
                        c5929e02.f23425p = c5455v;
                        c5929e02.f23426q = linkedHashMap;
                        c5929e02.f23427r = mediaListEntry;
                        c5929e02.f23428s = media;
                        c5929e02.f23430u = 1;
                        Object m19395f = C12221l1.m19395f(c12221l1, id, false, null, c5929e02, 6);
                        if (m19395f == enumC2975a) {
                            return enumC2975a;
                        }
                        obj = m19395f;
                        media2 = media;
                    }
                    media3 = media;
                    status = mediaListEntry.getStatus();
                    if (status != null) {
                        switch (status.hashCode()) {
                            case -1941992146:
                                if (status.equals("PAUSED")) {
                                    c0911j = new C0911j("On-Hold", Boolean.FALSE);
                                    break;
                                }
                                break;
                            case -1651248224:
                                if (status.equals("DROPPED")) {
                                    c0911j = new C0911j("Dropped", Boolean.FALSE);
                                    break;
                                }
                                break;
                            case 1383663147:
                                if (status.equals("COMPLETED")) {
                                    c0911j = new C0911j("Completed", Boolean.FALSE);
                                    break;
                                }
                                break;
                            case 1844922713:
                                if (status.equals("CURRENT")) {
                                    c0911j = new C0911j("Watching", Boolean.FALSE);
                                    break;
                                }
                                break;
                            case 2131284039:
                                if (status.equals("REPEATING")) {
                                    c0911j = new C0911j("Watching", Boolean.TRUE);
                                    break;
                                }
                                break;
                        }
                        m1879a = C0815S.m1879a(media3, (String) c0911j.f3268m, mediaListEntry.getProgress(), mediaListEntry.getScore(), ((Boolean) c0911j.f3269n).booleanValue());
                        if (m1879a != null) {
                            linkedHashMap.put(new Integer(media3.getId()), m1879a);
                            return c0900b;
                        }
                        int i10 = c5455v.f22111m;
                        c5455v.f22111m = i10 + 1;
                        AbstractC12295c.m19530g(i10);
                        return c0900b;
                    }
                    c0911j = new C0911j("Plan to Watch", Boolean.FALSE);
                    m1879a = C0815S.m1879a(media3, (String) c0911j.f3268m, mediaListEntry.getProgress(), mediaListEntry.getScore(), ((Boolean) c0911j.f3269n).booleanValue());
                    if (m1879a != null) {
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    media2 = c5929e02.f23428s;
                    mediaListEntry = c5929e02.f23427r;
                    linkedHashMap = c5929e02.f23426q;
                    c5455v = c5929e02.f23425p;
                    AbstractC4759u.m7881Y(obj);
                }
                media = (Media) obj;
                if (media == null) {
                    media3 = media2;
                    status = mediaListEntry.getStatus();
                    if (status != null) {
                    }
                    c0911j = new C0911j("Plan to Watch", Boolean.FALSE);
                    m1879a = C0815S.m1879a(media3, (String) c0911j.f3268m, mediaListEntry.getProgress(), mediaListEntry.getScore(), ((Boolean) c0911j.f3269n).booleanValue());
                    if (m1879a != null) {
                    }
                }
                media3 = media;
                status = mediaListEntry.getStatus();
                if (status != null) {
                }
                c0911j = new C0911j("Plan to Watch", Boolean.FALSE);
                m1879a = C0815S.m1879a(media3, (String) c0911j.f3268m, mediaListEntry.getProgress(), mediaListEntry.getScore(), ((Boolean) c0911j.f3269n).booleanValue());
                if (m1879a != null) {
                }
            }
        }
        c5929e0 = new C5929E0(abstractC3097c);
        C5929E0 c5929e022 = c5929e0;
        Object obj2 = c5929e022.f23429t;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c5929e022.f23430u;
        C0900B c0900b2 = C0900B.f3255a;
        if (i8 != 0) {
        }
        media = (Media) obj2;
        if (media == null) {
        }
        media3 = media;
        status = mediaListEntry.getStatus();
        if (status != null) {
        }
        c0911j = new C0911j("Plan to Watch", Boolean.FALSE);
        m1879a = C0815S.m1879a(media3, (String) c0911j.f3268m, mediaListEntry.getProgress(), mediaListEntry.getScore(), ((Boolean) c0911j.f3269n).booleanValue());
        if (m1879a != null) {
        }
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5931F0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5931F0 c5931f0 = new C5931F0(this.f23443y, this.f23444z, this.f23433A, this.f23434B, interfaceC2717d);
        c5931f0.f23442x = obj;
        return c5931f0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0127, code lost:
    
        if (m9837s(r3, r5, r6, r8, r4) == r10) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x03e7, code lost:
    
        if (r6.equals("OVA") == false) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x03ea, code lost:
    
        r6 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x03f2, code lost:
    
        if (r6.equals("ONA") == false) goto L166;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0451 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0299  */
    /* JADX WARN: Type inference failed for: r8v28, types: [java.util.Map] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:123:0x0127 -> B:119:0x012b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x028f -> B:7:0x0293). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:97:0x01be -> B:86:0x01c4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:98:0x022d -> B:90:0x0233). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C5455v c5455v;
        Iterator it;
        InterfaceC7631D interfaceC7631D;
        LinkedHashMap linkedHashMap;
        C5945M0 c5945m0;
        C5455v c5455v2;
        LinkedHashMap linkedHashMap2;
        LinkedHashMap linkedHashMap3;
        Iterator it2;
        InterfaceC7631D interfaceC7631D2;
        C5945M0 c5945m02;
        C5990j c5990j;
        LinkedHashMap linkedHashMap4;
        C5945M0 c5945m03;
        Iterator it3;
        InterfaceC7631D interfaceC7631D3;
        C5455v c5455v3;
        String str;
        String str2;
        int i8;
        String str3;
        Viewer viewer;
        C5931F0 c5931f0 = this;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = c5931f0.f23441w;
        C5945M0 c5945m04 = c5931f0.f23434B;
        List list = c5931f0.f23444z;
        C5990j c5990j2 = c5931f0.f23443y;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D4 = (InterfaceC7631D) c5931f0.f23442x;
            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
            c5455v = new C5455v();
            List list2 = c5990j2 != null ? c5990j2.f23761b : null;
            List list3 = C1157z.f3959m;
            if (list2 == null) {
                list2 = list3;
            }
            List list4 = c5990j2 != null ? c5990j2.f23762c : null;
            if (list4 == null) {
                list4 = list3;
            }
            List list5 = c5990j2 != null ? c5990j2.f23765f : null;
            if (list5 == null) {
                list5 = list3;
            }
            List list6 = c5990j2 != null ? c5990j2.f23764e : null;
            if (list6 == null) {
                list6 = list3;
            }
            List list7 = c5990j2 != null ? c5990j2.f23766g : null;
            if (list7 == null) {
                list7 = list3;
            }
            List list8 = list7;
            List list9 = c5990j2 != null ? c5990j2.f23763d : null;
            if (list9 != null) {
                list3 = list9;
            }
            it = AbstractC1149r.m2355r0(AbstractC1148q.m2345h0(list2, list4, list5, list6, list8, list3)).iterator();
            interfaceC7631D = interfaceC7631D4;
            linkedHashMap = linkedHashMap5;
            c5945m0 = c5945m04;
            if (it.hasNext()) {
            }
        } else if (i9 == 1) {
            it = (Iterator) c5931f0.f23438t;
            c5945m0 = (C5945M0) c5931f0.f23437s;
            c5455v = c5931f0.f23436r;
            linkedHashMap = c5931f0.f23435q;
            interfaceC7631D = (InterfaceC7631D) c5931f0.f23442x;
            AbstractC4759u.m7881Y(obj);
            if (it.hasNext()) {
                List list10 = list;
                int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(list10, 10));
                if (m2224c0 < 16) {
                    m2224c0 = 16;
                }
                LinkedHashMap linkedHashMap6 = new LinkedHashMap(m2224c0);
                for (Object obj2 : list10) {
                    linkedHashMap6.put(new Integer(((C0799B) obj2).f2861a), obj2);
                }
                c5455v2 = c5455v;
                linkedHashMap2 = linkedHashMap6;
                linkedHashMap3 = linkedHashMap;
                it2 = c5931f0.f23433A.iterator();
                interfaceC7631D2 = interfaceC7631D;
                c5945m02 = c5945m04;
                if (!it2.hasNext()) {
                }
            } else {
                MediaListEntry mediaListEntry = (MediaListEntry) it.next();
                c5931f0.f23442x = interfaceC7631D;
                c5931f0.f23435q = linkedHashMap;
                c5931f0.f23436r = c5455v;
                c5931f0.f23437s = c5945m0;
                c5931f0.f23438t = it;
                c5931f0.f23441w = 1;
            }
        } else if (i9 == 2) {
            C0854p0 c0854p0 = c5931f0.f23440v;
            Iterator it4 = (Iterator) c5931f0.f23439u;
            C5945M0 c5945m05 = (C5945M0) c5931f0.f23438t;
            ?? r8 = (Map) c5931f0.f23437s;
            C5455v c5455v4 = c5931f0.f23436r;
            LinkedHashMap linkedHashMap7 = c5931f0.f23435q;
            InterfaceC7631D interfaceC7631D5 = (InterfaceC7631D) c5931f0.f23442x;
            AbstractC4759u.m7881Y(obj);
            List list11 = list;
            C5990j c5990j3 = c5990j2;
            InterfaceC7631D interfaceC7631D6 = interfaceC7631D5;
            C0854p0 c0854p02 = c0854p0;
            linkedHashMap2 = r8;
            Object m19395f = obj;
            linkedHashMap3 = linkedHashMap7;
            Media media = (Media) m19395f;
            if (media != null) {
                c5455v4.f22111m++;
                c5455v3 = c5455v4;
            } else {
                C0799B c0799b = (C0799B) linkedHashMap2.get(new Integer(c0854p02.f3045a));
                c5455v3 = c5455v4;
                int i10 = c0799b != null ? (int) c0799b.f2864d : 0;
                Integer episodes = media.getEpisodes();
                C0816T m1879a = C0815S.m1879a(media, i10 > 0 ? (episodes == null || episodes.intValue() <= 0 || i10 < episodes.intValue()) ? "Watching" : "Completed" : "Plan to Watch", i10, 0.0d, false);
                if (m1879a == null) {
                    int i11 = c5455v3.f22111m;
                    c5455v3.f22111m = i11 + 1;
                    AbstractC12295c.m19530g(i11);
                } else {
                    linkedHashMap3.put(new Integer(c0854p02.f3045a), m1879a);
                }
            }
            c5455v2 = c5455v3;
            it2 = it4;
            c5945m02 = c5945m05;
            interfaceC7631D2 = interfaceC7631D6;
            list = list11;
            c5990j2 = c5990j3;
            if (!it2.hasNext()) {
                C0854p0 c0854p03 = (C0854p0) it2.next();
                list11 = list;
                if (!linkedHashMap3.containsKey(new Integer(c0854p03.f3045a))) {
                    C12221l1 c12221l1 = c5945m02.f23519b;
                    c5931f0.f23442x = interfaceC7631D2;
                    c5931f0.f23435q = linkedHashMap3;
                    c5931f0.f23436r = c5455v2;
                    c5931f0.f23437s = linkedHashMap2;
                    c5931f0.f23438t = c5945m02;
                    c5931f0.f23439u = it2;
                    c5931f0.f23440v = c0854p03;
                    c5931f0.f23441w = 2;
                    interfaceC7631D6 = interfaceC7631D2;
                    Iterator it5 = it2;
                    c5990j3 = c5990j2;
                    m19395f = C12221l1.m19395f(c12221l1, c0854p03.f3045a, false, null, c5931f0, 6);
                    if (m19395f != enumC2975a) {
                        it4 = it5;
                        c5945m05 = c5945m02;
                        c5455v4 = c5455v2;
                        c0854p02 = c0854p03;
                        Media media2 = (Media) m19395f;
                        if (media2 != null) {
                        }
                        c5455v2 = c5455v3;
                        it2 = it4;
                        c5945m02 = c5945m05;
                        interfaceC7631D2 = interfaceC7631D6;
                        list = list11;
                        c5990j2 = c5990j3;
                        if (!it2.hasNext()) {
                            c5990j = c5990j2;
                            linkedHashMap4 = linkedHashMap3;
                            c5945m03 = c5945m04;
                            it3 = list.iterator();
                            interfaceC7631D3 = interfaceC7631D2;
                            if (!it3.hasNext()) {
                            }
                        }
                    }
                    return enumC2975a;
                }
                c5990j3 = c5990j2;
                list = list11;
                c5990j2 = c5990j3;
                if (!it2.hasNext()) {
                }
            }
        } else {
            if (i9 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C0799B c0799b2 = (C0799B) c5931f0.f23439u;
            Iterator it6 = (Iterator) c5931f0.f23438t;
            C5945M0 c5945m06 = (C5945M0) c5931f0.f23437s;
            C5455v c5455v5 = c5931f0.f23436r;
            linkedHashMap4 = c5931f0.f23435q;
            InterfaceC7631D interfaceC7631D7 = (InterfaceC7631D) c5931f0.f23442x;
            AbstractC4759u.m7881Y(obj);
            C0799B c0799b3 = c0799b2;
            c5990j = c5990j2;
            Object m19395f2 = obj;
            Media media3 = (Media) m19395f2;
            if (media3 != null) {
                c5455v5.f22111m++;
            } else {
                int i12 = (int) c0799b3.f2864d;
                Integer episodes2 = media3.getEpisodes();
                C0816T m1879a2 = C0815S.m1879a(media3, i12 > 0 ? (episodes2 == null || episodes2.intValue() <= 0 || i12 < episodes2.intValue()) ? "Watching" : "Completed" : "Plan to Watch", i12, 0.0d, false);
                if (m1879a2 == null) {
                    int i13 = c5455v5.f22111m;
                    c5455v5.f22111m = i13 + 1;
                    AbstractC12295c.m19530g(i13);
                } else {
                    linkedHashMap4.put(new Integer(c0799b3.f2861a), m1879a2);
                }
            }
            interfaceC7631D3 = interfaceC7631D7;
            c5945m03 = c5945m06;
            c5455v2 = c5455v5;
            it3 = it6;
            c5931f0 = this;
            if (!it3.hasNext()) {
                c0799b3 = (C0799B) it3.next();
                if (!c0799b3.f2872l && !linkedHashMap4.containsKey(new Integer(c0799b3.f2861a))) {
                    C12221l1 c12221l12 = c5945m03.f23519b;
                    c5931f0.f23442x = interfaceC7631D3;
                    c5931f0.f23435q = linkedHashMap4;
                    c5931f0.f23436r = c5455v2;
                    c5931f0.f23437s = c5945m03;
                    c5931f0.f23438t = it3;
                    c5931f0.f23439u = c0799b3;
                    c5931f0.f23440v = null;
                    c5931f0.f23441w = 3;
                    m19395f2 = C12221l1.m19395f(c12221l12, c0799b3.f2861a, false, null, c5931f0, 6);
                    if (m19395f2 != enumC2975a) {
                        it6 = it3;
                        interfaceC7631D7 = interfaceC7631D3;
                        c5945m06 = c5945m03;
                        c5455v5 = c5455v2;
                        Media media32 = (Media) m19395f2;
                        if (media32 != null) {
                        }
                        interfaceC7631D3 = interfaceC7631D7;
                        c5945m03 = c5945m06;
                        c5455v2 = c5455v5;
                        it3 = it6;
                        c5931f0 = this;
                        if (!it3.hasNext()) {
                        }
                    }
                    return enumC2975a;
                }
                c5931f0 = this;
                if (!it3.hasNext()) {
                    C5990j c5990j4 = c5990j;
                    String name = (c5990j4 == null || (viewer = c5990j4.f23760a) == null) ? null : viewer.getName();
                    Collection values = linkedHashMap4.values();
                    AbstractC5444k.m9027g(values, "<get-values>(...)");
                    List<C0816T> m2332r1 = AbstractC1147p.m2332r1(values);
                    int i14 = c5455v2.f22111m;
                    String m8443n = AbstractC5147m.m8443n("Frog Anime-mal-export-", LocalDate.now().format(DateTimeFormatter.BASIC_ISO_DATE), ".xml");
                    StringBuilder sb = new StringBuilder("<?xml version=\"1.0\" encoding=\"UTF-8\" ?>\n<myanimelist>\n  <myinfo>\n    <user_id>0</user_id>\n");
                    if (name == null) {
                        name = "Frog Anime";
                    }
                    sb.append("    <user_name>" + C0815S.m1880b(name) + "</user_name>");
                    sb.append("\n    <user_export_type>1</user_export_type>\n  </myinfo>\n");
                    for (C0816T c0816t : m2332r1) {
                        sb.append("  <anime>\n");
                        sb.append("    <series_animedb_id>" + c0816t.f2948a + "</series_animedb_id>");
                        sb.append('\n');
                        sb.append("    <series_title>" + C0815S.m1880b(c0816t.f2949b) + "</series_title>");
                        sb.append('\n');
                        String str4 = c0816t.f2950c;
                        if (str4 != null) {
                            Locale locale = Locale.US;
                            AbstractC5444k.m9027g(locale, "US");
                            str = str4.toUpperCase(locale);
                            AbstractC5444k.m9027g(str, "toUpperCase(...)");
                        } else {
                            str = null;
                        }
                        if (str != null) {
                            switch (str.hashCode()) {
                                case -2113236897:
                                    str.equals("TV_SHORT");
                                    break;
                                case -1290482535:
                                    if (str.equals("SPECIAL")) {
                                        str2 = "Special";
                                        break;
                                    }
                                    break;
                                case 78402:
                                    str3 = "ONA";
                                    break;
                                case 78650:
                                    str3 = "OVA";
                                    break;
                                case 73549584:
                                    if (str.equals("MOVIE")) {
                                        str2 = "Movie";
                                        break;
                                    }
                                    break;
                                case 73725445:
                                    if (str.equals("MUSIC")) {
                                        str2 = "Music";
                                        break;
                                    }
                                    break;
                            }
                            sb.append("    <series_type>" + C0815S.m1880b(str2) + "</series_type>");
                            sb.append('\n');
                            Integer num = c0816t.f2951d;
                            sb.append("    <series_episodes>" + (num == null ? num.intValue() : 0) + "</series_episodes>");
                            sb.append("\n    <my_id>0</my_id>\n");
                            i8 = c0816t.f2952e;
                            if (i8 >= 0) {
                                i8 = 0;
                            }
                            sb.append("    <my_watched_episodes>" + i8 + "</my_watched_episodes>");
                            sb.append("\n    <my_start_date>0000-00-00</my_start_date>\n    <my_finish_date>0000-00-00</my_finish_date>\n");
                            sb.append("    <my_score>" + AbstractC3487a.m6301E(c0816t.f2953f, 0, 10) + "</my_score>");
                            sb.append('\n');
                            sb.append("    <my_status>" + C0815S.m1880b(c0816t.f2954g) + "</my_status>");
                            sb.append("\n    <my_comments></my_comments>\n    <my_times_watched>0</my_times_watched>\n    <my_rewatch_value></my_rewatch_value>\n    <my_tags></my_tags>\n");
                            sb.append("    <my_rewatching>" + (c0816t.f2955h ? 1 : 0) + "</my_rewatching>");
                            sb.append("\n    <my_rewatching_ep>0</my_rewatching_ep>\n    <update_on_import>1</update_on_import>\n  </anime>\n");
                        }
                        str2 = "TV";
                        sb.append("    <series_type>" + C0815S.m1880b(str2) + "</series_type>");
                        sb.append('\n');
                        Integer num2 = c0816t.f2951d;
                        if (num2 == null) {
                        }
                        sb.append("    <series_episodes>" + (num2 == null ? num2.intValue() : 0) + "</series_episodes>");
                        sb.append("\n    <my_id>0</my_id>\n");
                        i8 = c0816t.f2952e;
                        if (i8 >= 0) {
                        }
                        sb.append("    <my_watched_episodes>" + i8 + "</my_watched_episodes>");
                        sb.append("\n    <my_start_date>0000-00-00</my_start_date>\n    <my_finish_date>0000-00-00</my_finish_date>\n");
                        sb.append("    <my_score>" + AbstractC3487a.m6301E(c0816t.f2953f, 0, 10) + "</my_score>");
                        sb.append('\n');
                        sb.append("    <my_status>" + C0815S.m1880b(c0816t.f2954g) + "</my_status>");
                        sb.append("\n    <my_comments></my_comments>\n    <my_times_watched>0</my_times_watched>\n    <my_rewatch_value></my_rewatch_value>\n    <my_tags></my_tags>\n");
                        sb.append("    <my_rewatching>" + (c0816t.f2955h ? 1 : 0) + "</my_rewatching>");
                        sb.append("\n    <my_rewatching_ep>0</my_rewatching_ep>\n    <update_on_import>1</update_on_import>\n  </anime>\n");
                    }
                    sb.append("</myanimelist>\n");
                    return new C0817U(m2332r1.size(), i14, m8443n, sb.toString());
                }
            }
        }
    }
}
