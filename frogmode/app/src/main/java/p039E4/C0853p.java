package p039E4;

import android.content.SharedPreferences;
import com.anilili.data.model.Media;
import com.anilili.data.model.MediaListCollection;
import com.anilili.data.model.MediaListEntry;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p005A4.C0153a;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p041E6.C0913l;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1133b;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1120B;
import p050F6.C1157z;
import p091K4.AbstractC2209P5;
import p091K4.C1994A0;
import p091K4.C2204P0;
import p091K4.C2231R0;
import p091K4.C2289V4;
import p100L4.C2880c2;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p259d7.AbstractC6904o;
import p259d7.C6892c;
import p259d7.C6900k;
import p259d7.C6907r;
import p266e7.C7047n;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p340m7.C10207e;
import p375q7.C10725c;
import p423w7.C11862s;
import p437y4.C12221l1;
import p437y4.C12226n0;
import p445z3.C12387i;
import p446z4.EnumC12436d;

/* renamed from: E4.p */
/* loaded from: classes3.dex */
public final class C0853p {

    /* renamed from: c */
    public static SharedPreferences f3036c;

    /* renamed from: f */
    public static final C9528m0 f3039f;

    /* renamed from: g */
    public static final C9497U f3040g;

    /* renamed from: h */
    public static final C9528m0 f3041h;

    /* renamed from: i */
    public static final C9497U f3042i;

    /* renamed from: j */
    public static volatile C0837h f3043j;

    /* renamed from: k */
    public static C0837h f3044k;

    /* renamed from: a */
    public static final C0853p f3034a = new C0853p();

    /* renamed from: b */
    public static final C11862s f3035b = AbstractC10102f.m16041H(new C0153a(3));

    /* renamed from: d */
    public static final C10207e f3037d = AbstractC7635F.m13221b(AbstractC4759u.m7874R(AbstractC7635F.m13223d(), AbstractC7655P.f31476b));

    /* renamed from: e */
    public static final C10725c f3038e = new C10725c();

    /* JADX WARN: Multi-variable type inference failed */
    static {
        C1157z c1157z = C1157z.f3959m;
        C9528m0 m15748b = AbstractC9502Z.m15748b(c1157z);
        f3039f = m15748b;
        f3040g = new C9497U(m15748b);
        C9528m0 m15748b2 = AbstractC9502Z.m15748b(c1157z);
        f3041h = m15748b2;
        f3042i = new C9497U(m15748b2);
        f3043j = new C0837h(null, 0 == true ? 1 : 0, 15);
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x01cd, code lost:
    
        if (r0 == r2) goto L73;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0113 A[LOOP:2: B:54:0x010a->B:56:0x0113, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0140 A[EDGE_INSN: B:57:0x0140->B:58:0x0140 BREAK  A[LOOP:2: B:54:0x010a->B:56:0x0113], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x00b4  */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.util.List] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m1904a(C0837h c0837h, AbstractC3097c abstractC3097c) {
        C0845l c0845l;
        int i8;
        C0837h c0837h2;
        C12221l1 c12221l1;
        MediaListCollection mediaListCollection;
        List<String> customListNames;
        ArrayList m1925f;
        MediaListCollection mediaListCollection2;
        C0837h c0837h3;
        ArrayList arrayList;
        C12221l1 c12221l12;
        LinkedHashMap linkedHashMap;
        Iterator it;
        AbstractC1133b abstractC1133b;
        ArrayList arrayList2;
        int size;
        int i9;
        ArrayList arrayList3;
        int size2;
        int i10;
        int size3;
        int i11;
        Object m13216H;
        EnumC2975a enumC2975a;
        C0837h c0837h4;
        List list;
        List list2;
        List list3;
        List list4;
        Iterator it2;
        int i12;
        if (abstractC3097c instanceof C0845l) {
            c0845l = (C0845l) abstractC3097c;
            int i13 = c0845l.f3022v;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                c0845l.f3022v = i13 - Integer.MIN_VALUE;
                Object obj = c0845l.f3021u;
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                i8 = c0845l.f3022v;
                Object obj2 = C0900B.f3255a;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C12221l1 c12221l13 = AbstractC10102f.f43269a;
                    if (c12221l13 == null) {
                        AbstractC5444k.m9032l("repository");
                        throw null;
                    }
                    c0837h2 = c0837h;
                    c0845l.f3016p = c0837h2;
                    c0845l.f3017q = c12221l13;
                    c0845l.f3022v = 1;
                    Object m19424c = c12221l13.m19424c(c0845l);
                    if (m19424c != enumC2975a2) {
                        c12221l1 = c12221l13;
                        obj = m19424c;
                    }
                    return enumC2975a2;
                }
                if (i8 == 1) {
                    C12221l1 c12221l14 = (C12221l1) c0845l.f3017q;
                    C0837h c0837h5 = c0845l.f3016p;
                    AbstractC4759u.m7881Y(obj);
                    c12221l1 = c12221l14;
                    c0837h2 = c0837h5;
                } else {
                    if (i8 != 2) {
                        if (i8 != 3) {
                            if (i8 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            list2 = c0845l.f3019s;
                            list = (List) c0845l.f3018r;
                            list3 = (List) c0845l.f3017q;
                            c0837h4 = c0845l.f3016p;
                            AbstractC4759u.m7881Y(obj);
                            C3057n0 c3057n0 = C3057n0.f11008a;
                            int size4 = list3.size();
                            int size5 = list.size();
                            list4 = list;
                            if ((list4 instanceof Collection) || !list4.isEmpty()) {
                                it2 = list4.iterator();
                                i12 = 0;
                                while (it2.hasNext()) {
                                    if (((C0831e) it2.next()).f2983c == null && (i12 = i12 + 1) < 0) {
                                        AbstractC1148q.m2352o0();
                                        throw null;
                                    }
                                }
                            } else {
                                i12 = 0;
                            }
                            int size6 = list2.size();
                            StringBuilder m517r = AbstractC0203L.m517r(size4, size5, "AniList custom lists written names=", " titles=", " created=");
                            m517r.append(i12);
                            m517r.append(" listOnlyDeleted=");
                            m517r.append(size6);
                            c3057n0.m5415e(m517r.toString());
                            return m1906c(c0837h4);
                        }
                        ArrayList arrayList4 = c0845l.f3020t;
                        List list5 = c0845l.f3019s;
                        ?? r10 = (List) c0845l.f3018r;
                        c12221l12 = (C12221l1) c0845l.f3017q;
                        C0837h c0837h6 = c0845l.f3016p;
                        AbstractC4759u.m7881Y(obj);
                        arrayList2 = list5;
                        m1925f = r10;
                        arrayList3 = arrayList4;
                        c0837h2 = c0837h6;
                        ArrayList arrayList5 = new ArrayList(AbstractC1149r.m2354q0(arrayList3, 10));
                        int size7 = arrayList3.size();
                        int i14 = 0;
                        while (i14 < size7) {
                            Object obj3 = arrayList3.get(i14);
                            i14++;
                            arrayList5.add(new Integer(((C0829d) obj3).f2977b));
                        }
                        c0845l.f3016p = c0837h2;
                        c0845l.f3017q = m1925f;
                        c0845l.f3018r = arrayList2;
                        c0845l.f3019s = arrayList3;
                        c0845l.f3020t = null;
                        c0845l.f3022v = 4;
                        Object m13216H2 = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C1994A0(c12221l12.f51588a, null, arrayList5), c0845l);
                        EnumC2975a enumC2975a3 = EnumC2975a.f10724m;
                        if (m13216H2 != enumC2975a3) {
                            m13216H2 = obj2;
                        }
                        if (m13216H2 == enumC2975a3) {
                            obj2 = m13216H2;
                        }
                        if (obj2 != enumC2975a2) {
                            c0837h4 = c0837h2;
                            list = arrayList2;
                            list2 = arrayList3;
                            list3 = m1925f;
                            C3057n0 c3057n02 = C3057n0.f11008a;
                            int size42 = list3.size();
                            int size52 = list.size();
                            list4 = list;
                            if (list4 instanceof Collection) {
                            }
                            it2 = list4.iterator();
                            i12 = 0;
                            while (it2.hasNext()) {
                            }
                            int size62 = list2.size();
                            StringBuilder m517r2 = AbstractC0203L.m517r(size42, size52, "AniList custom lists written names=", " titles=", " created=");
                            m517r2.append(i12);
                            m517r2.append(" listOnlyDeleted=");
                            m517r2.append(size62);
                            c3057n02.m5415e(m517r2.toString());
                            return m1906c(c0837h4);
                        }
                        return enumC2975a2;
                    }
                    List list6 = c0845l.f3019s;
                    mediaListCollection2 = (MediaListCollection) c0845l.f3018r;
                    c12221l1 = (C12221l1) c0845l.f3017q;
                    c0837h3 = c0845l.f3016p;
                    AbstractC4759u.m7881Y(obj);
                    arrayList = list6;
                    m1925f = arrayList;
                    mediaListCollection = mediaListCollection2;
                    c0837h2 = c0837h3;
                    c12221l12 = c12221l1;
                    C6892c m12204q0 = AbstractC6904o.m12204q0(AbstractC6904o.m12205r0(new C6900k(AbstractC1147p.m2292D0(mediaListCollection.getLists()), new C0153a(4), C6907r.f27714u), new C0153a(5)), new C0153a(6));
                    linkedHashMap = new LinkedHashMap();
                    it = m12204q0.iterator();
                    while (true) {
                        abstractC1133b = (AbstractC1133b) it;
                        if (!abstractC1133b.hasNext()) {
                            break;
                        }
                        MediaListEntry mediaListEntry = (MediaListEntry) abstractC1133b.next();
                        Media media = mediaListEntry.getMedia();
                        AbstractC5444k.m9025e(media);
                        linkedHashMap.put(new Integer(media.getId()), new C0830d0(mediaListEntry.getId(), mediaListEntry.getCustomLists(), mediaListEntry.getHiddenFromStatusLists()));
                    }
                    ArrayList m1924e = AbstractC0855q.m1924e(linkedHashMap, c0837h2, m1925f, C0847m.f3024u);
                    arrayList2 = new ArrayList();
                    size = m1924e.size();
                    i9 = 0;
                    while (i9 < size) {
                        Object obj4 = m1924e.get(i9);
                        i9++;
                        if (obj4 instanceof C0831e) {
                            arrayList2.add(obj4);
                        }
                    }
                    arrayList3 = new ArrayList();
                    size2 = m1924e.size();
                    i10 = 0;
                    while (i10 < size2) {
                        Object obj5 = m1924e.get(i10);
                        i10++;
                        if (obj5 instanceof C0829d) {
                            arrayList3.add(obj5);
                        }
                    }
                    ArrayList arrayList6 = new ArrayList(AbstractC1149r.m2354q0(arrayList2, 10));
                    size3 = arrayList2.size();
                    i11 = 0;
                    while (i11 < size3) {
                        Object obj6 = arrayList2.get(i11);
                        i11++;
                        C0831e c0831e = (C0831e) obj6;
                        arrayList6.add(new C2289V4(c0831e.f2981a, c0831e.f2982b, c0831e.f2983c == null));
                    }
                    c0845l.f3016p = c0837h2;
                    c0845l.f3017q = c12221l12;
                    c0845l.f3018r = m1925f;
                    c0845l.f3019s = arrayList2;
                    c0845l.f3020t = arrayList3;
                    c0845l.f3022v = 3;
                    m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2204P0(c12221l12.f51588a, null, arrayList6), c0845l);
                    enumC2975a = EnumC2975a.f10724m;
                    if (m13216H != enumC2975a) {
                        m13216H = obj2;
                    }
                    if (m13216H != enumC2975a) {
                        m13216H = obj2;
                    }
                }
                mediaListCollection = (MediaListCollection) obj;
                customListNames = mediaListCollection.getCustomListNames();
                m1925f = AbstractC0855q.m1925f(customListNames, c0837h2);
                if (!m1925f.equals(customListNames)) {
                    c0845l.f3016p = c0837h2;
                    c0845l.f3017q = c12221l1;
                    c0845l.f3018r = mediaListCollection;
                    c0845l.f3019s = m1925f;
                    c0845l.f3022v = 2;
                    if (AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2231R0(c12221l1.f51588a, null, m1925f), c0845l) != enumC2975a2) {
                        mediaListCollection2 = mediaListCollection;
                        c0837h3 = c0837h2;
                        arrayList = m1925f;
                        m1925f = arrayList;
                        mediaListCollection = mediaListCollection2;
                        c0837h2 = c0837h3;
                    }
                    return enumC2975a2;
                }
                c12221l12 = c12221l1;
                C6892c m12204q02 = AbstractC6904o.m12204q0(AbstractC6904o.m12205r0(new C6900k(AbstractC1147p.m2292D0(mediaListCollection.getLists()), new C0153a(4), C6907r.f27714u), new C0153a(5)), new C0153a(6));
                linkedHashMap = new LinkedHashMap();
                it = m12204q02.iterator();
                while (true) {
                    abstractC1133b = (AbstractC1133b) it;
                    if (!abstractC1133b.hasNext()) {
                    }
                    MediaListEntry mediaListEntry2 = (MediaListEntry) abstractC1133b.next();
                    Media media2 = mediaListEntry2.getMedia();
                    AbstractC5444k.m9025e(media2);
                    linkedHashMap.put(new Integer(media2.getId()), new C0830d0(mediaListEntry2.getId(), mediaListEntry2.getCustomLists(), mediaListEntry2.getHiddenFromStatusLists()));
                }
                ArrayList m1924e2 = AbstractC0855q.m1924e(linkedHashMap, c0837h2, m1925f, C0847m.f3024u);
                arrayList2 = new ArrayList();
                size = m1924e2.size();
                i9 = 0;
                while (i9 < size) {
                }
                arrayList3 = new ArrayList();
                size2 = m1924e2.size();
                i10 = 0;
                while (i10 < size2) {
                }
                ArrayList arrayList62 = new ArrayList(AbstractC1149r.m2354q0(arrayList2, 10));
                size3 = arrayList2.size();
                i11 = 0;
                while (i11 < size3) {
                }
                c0845l.f3016p = c0837h2;
                c0845l.f3017q = c12221l12;
                c0845l.f3018r = m1925f;
                c0845l.f3019s = arrayList2;
                c0845l.f3020t = arrayList3;
                c0845l.f3022v = 3;
                m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2204P0(c12221l12.f51588a, null, arrayList62), c0845l);
                enumC2975a = EnumC2975a.f10724m;
                if (m13216H != enumC2975a) {
                }
                if (m13216H != enumC2975a) {
                }
            }
        }
        c0845l = new C0845l(abstractC3097c);
        Object obj7 = c0845l.f3021u;
        EnumC2975a enumC2975a22 = EnumC2975a.f10724m;
        i8 = c0845l.f3022v;
        Object obj22 = C0900B.f3255a;
        if (i8 != 0) {
        }
        mediaListCollection = (MediaListCollection) obj7;
        customListNames = mediaListCollection.getCustomListNames();
        m1925f = AbstractC0855q.m1925f(customListNames, c0837h2);
        if (!m1925f.equals(customListNames)) {
        }
        c12221l12 = c12221l1;
        C6892c m12204q022 = AbstractC6904o.m12204q0(AbstractC6904o.m12205r0(new C6900k(AbstractC1147p.m2292D0(mediaListCollection.getLists()), new C0153a(4), C6907r.f27714u), new C0153a(5)), new C0153a(6));
        linkedHashMap = new LinkedHashMap();
        it = m12204q022.iterator();
        while (true) {
            abstractC1133b = (AbstractC1133b) it;
            if (!abstractC1133b.hasNext()) {
            }
            MediaListEntry mediaListEntry22 = (MediaListEntry) abstractC1133b.next();
            Media media22 = mediaListEntry22.getMedia();
            AbstractC5444k.m9025e(media22);
            linkedHashMap.put(new Integer(media22.getId()), new C0830d0(mediaListEntry22.getId(), mediaListEntry22.getCustomLists(), mediaListEntry22.getHiddenFromStatusLists()));
        }
        ArrayList m1924e22 = AbstractC0855q.m1924e(linkedHashMap, c0837h2, m1925f, C0847m.f3024u);
        arrayList2 = new ArrayList();
        size = m1924e22.size();
        i9 = 0;
        while (i9 < size) {
        }
        arrayList3 = new ArrayList();
        size2 = m1924e22.size();
        i10 = 0;
        while (i10 < size2) {
        }
        ArrayList arrayList622 = new ArrayList(AbstractC1149r.m2354q0(arrayList2, 10));
        size3 = arrayList2.size();
        i11 = 0;
        while (i11 < size3) {
        }
        c0845l.f3016p = c0837h2;
        c0845l.f3017q = c12221l12;
        c0845l.f3018r = m1925f;
        c0845l.f3019s = arrayList2;
        c0845l.f3020t = arrayList3;
        c0845l.f3022v = 3;
        m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C2204P0(c12221l12.f51588a, null, arrayList622), c0845l);
        enumC2975a = EnumC2975a.f10724m;
        if (m13216H != enumC2975a) {
        }
        if (m13216H != enumC2975a) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x007f, code lost:
    
        if (r11 == r2) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0192, code lost:
    
        if (r0 == r2) goto L66;
     */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x00bf A[LOOP:6: B:115:0x00bd->B:116:0x00bf, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0108 A[LOOP:7: B:119:0x0102->B:121:0x0108, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0123 A[LOOP:8: B:124:0x011d->B:126:0x0123, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x019a -> B:13:0x0164). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x01e8 -> B:12:0x01ec). Please report as a decompilation issue!!! */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m1905b(C0837h c0837h, AbstractC3097c abstractC3097c) {
        C0849n c0849n;
        int i8;
        C12221l1 c12221l1;
        C0837h c0837h2;
        Object m13230k;
        int m2224c0;
        int size;
        int i9;
        Iterator it;
        Iterator it2;
        int size2;
        int i10;
        C0837h c0837h3;
        C12221l1 c12221l12;
        Iterator it3;
        Set set;
        C0831e c0831e;
        Integer num;
        if (abstractC3097c instanceof C0849n) {
            c0849n = (C0849n) abstractC3097c;
            int i11 = c0849n.f3032v;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c0849n.f3032v = i11 - Integer.MIN_VALUE;
                Object obj = c0849n.f3031u;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c0849n.f3032v;
                int i12 = 10;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c12221l1 = AbstractC10102f.f43269a;
                    if (c12221l1 == null) {
                        AbstractC5444k.m9032l("repository");
                        throw null;
                    }
                    c0837h2 = c0837h;
                    c0849n.f3026p = c0837h2;
                    c0849n.f3027q = c12221l1;
                    c0849n.f3032v = 1;
                    m13230k = AbstractC7635F.m13230k(new C12226n0(c12221l1, null), c0849n);
                } else if (i8 == 1) {
                    c12221l1 = c0849n.f3027q;
                    C0837h c0837h4 = c0849n.f3026p;
                    AbstractC4759u.m7881Y(obj);
                    m13230k = obj;
                    c0837h2 = c0837h4;
                } else if (i8 == 2) {
                    c0831e = c0849n.f3030t;
                    it3 = c0849n.f3029s;
                    set = c0849n.f3028r;
                    c12221l12 = c0849n.f3027q;
                    c0837h3 = c0849n.f3026p;
                    AbstractC4759u.m7881Y(obj);
                    num = (Integer) obj;
                    if (num == null) {
                    }
                } else {
                    if (i8 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Iterator it4 = c0849n.f3029s;
                    Set set2 = c0849n.f3028r;
                    C12221l1 c12221l13 = c0849n.f3027q;
                    C0837h c0837h5 = c0849n.f3026p;
                    AbstractC4759u.m7881Y(obj);
                    c0837h3 = c0837h5;
                    c12221l12 = c12221l13;
                    set = set2;
                    it3 = it4;
                    if (!it3.hasNext()) {
                        List list = c0837h3.f2996a;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : list) {
                            C0827c m1910i = m1910i((String) obj2);
                            List list2 = m1910i != null ? m1910i.f2972b : null;
                            if (list2 == null || list2.isEmpty()) {
                                arrayList.add(obj2);
                            }
                        }
                        Map map = c0837h3.f2998c;
                        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC1125G.m2224c0(map.size()));
                        for (Map.Entry entry : map.entrySet()) {
                            Object key = entry.getKey();
                            List list3 = (List) entry.getValue();
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj3 : list3) {
                                if (set.contains(new Integer(((Number) obj3).intValue()))) {
                                    arrayList2.add(obj3);
                                }
                            }
                            linkedHashMap.put(key, arrayList2);
                        }
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                            if (!((List) entry2.getValue()).isEmpty()) {
                                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                            }
                        }
                        C0837h m1906c = m1906c(c0837h3);
                        Set keySet = linkedHashMap2.keySet();
                        Map map2 = m1906c.f2998c;
                        LinkedHashSet m2242U = AbstractC1130L.m2242U(keySet, map2.keySet());
                        int m2224c02 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(m2242U, 10));
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap(m2224c02 < 16 ? 16 : m2224c02);
                        for (Object obj4 : m2242U) {
                            String str = (String) obj4;
                            List list4 = (List) linkedHashMap2.get(str);
                            List list5 = C1157z.f3959m;
                            if (list4 == null) {
                                list4 = list5;
                            }
                            List list6 = list4;
                            List list7 = (List) map2.get(str);
                            if (list7 != null) {
                                list5 = list7;
                            }
                            linkedHashMap3.put(obj4, AbstractC1147p.m2295G0(AbstractC1147p.m2317c1(list6, list5)));
                        }
                        return new C0837h(arrayList, linkedHashMap3, i12);
                    }
                    c0831e = (C0831e) it3.next();
                    C0830d0 c0830d0 = c0831e.f2983c;
                    if (c0830d0 != null) {
                        num = new Integer(c0830d0.f2978a);
                        if (num == null) {
                            int intValue = num.intValue();
                            ArrayList arrayList3 = c0831e.f2982b;
                            boolean z8 = c0831e.f2983c == null;
                            c0849n.f3026p = c0837h3;
                            c0849n.f3027q = c12221l12;
                            c0849n.f3028r = set;
                            c0849n.f3029s = it3;
                            c0849n.f3030t = null;
                            c0849n.f3032v = 3;
                            if (c12221l12.m19450y(intValue, arrayList3, z8, c0849n) != enumC2975a) {
                                it4 = it3;
                                set2 = set;
                                c12221l13 = c12221l12;
                                c0837h5 = c0837h3;
                                c0837h3 = c0837h5;
                                c12221l12 = c12221l13;
                                set = set2;
                                it3 = it4;
                                if (!it3.hasNext()) {
                                }
                            }
                            return enumC2975a;
                        }
                        set.add(new Integer(c0831e.f2981a));
                        C3057n0.f11008a.m5415e("MAL tags skipped id=" + c0831e.f2981a + ": no MAL id on AniList");
                        if (!it3.hasNext()) {
                        }
                    } else {
                        c0849n.f3026p = c0837h3;
                        c0849n.f3027q = c12221l12;
                        c0849n.f3028r = set;
                        c0849n.f3029s = it3;
                        c0849n.f3030t = c0831e;
                        c0849n.f3032v = 2;
                        obj = c12221l12.m19449x(c0831e.f2981a, c0849n);
                    }
                }
                List list8 = (List) m13230k;
                ArrayList arrayList4 = new ArrayList();
                for (Object obj5 : list8) {
                    if (((MediaListEntry) obj5).getMedia() != null) {
                        arrayList4.add(obj5);
                    }
                }
                m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(arrayList4, 10));
                if (m2224c0 < 16) {
                    m2224c0 = 16;
                }
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(m2224c0);
                size = arrayList4.size();
                i9 = 0;
                while (i9 < size) {
                    Object obj6 = arrayList4.get(i9);
                    i9++;
                    MediaListEntry mediaListEntry = (MediaListEntry) obj6;
                    Media media = mediaListEntry.getMedia();
                    AbstractC5444k.m9025e(media);
                    linkedHashMap4.put(new Integer(media.getId()), new C0830d0(mediaListEntry.getId(), mediaListEntry.getCustomLists(), false));
                }
                Iterable iterable = (Iterable) f3039f.getValue();
                ArrayList arrayList5 = new ArrayList(AbstractC1149r.m2354q0(iterable, 10));
                it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList5.add(((C0827c) it.next()).f2971a);
                }
                ArrayList arrayList6 = new ArrayList();
                it2 = list8.iterator();
                while (it2.hasNext()) {
                    AbstractC1154w.m2361v0(arrayList6, ((MediaListEntry) it2.next()).getCustomLists());
                }
                ArrayList m1924e = AbstractC0855q.m1924e(linkedHashMap4, c0837h2, AbstractC1147p.m2317c1(arrayList5, arrayList6), C0851o.f3033u);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                ArrayList arrayList7 = new ArrayList();
                size2 = m1924e.size();
                i10 = 0;
                while (i10 < size2) {
                    Object obj7 = m1924e.get(i10);
                    i10++;
                    if (obj7 instanceof C0831e) {
                        arrayList7.add(obj7);
                    }
                }
                c0837h3 = c0837h2;
                c12221l12 = c12221l1;
                it3 = arrayList7.iterator();
                set = linkedHashSet;
                if (!it3.hasNext()) {
                }
            }
        }
        c0849n = new C0849n(abstractC3097c);
        Object obj8 = c0849n.f3031u;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c0849n.f3032v;
        int i122 = 10;
        if (i8 != 0) {
        }
        List list82 = (List) m13230k;
        ArrayList arrayList42 = new ArrayList();
        while (r13.hasNext()) {
        }
        m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(arrayList42, 10));
        if (m2224c0 < 16) {
        }
        LinkedHashMap linkedHashMap42 = new LinkedHashMap(m2224c0);
        size = arrayList42.size();
        i9 = 0;
        while (i9 < size) {
        }
        Iterable iterable2 = (Iterable) f3039f.getValue();
        ArrayList arrayList52 = new ArrayList(AbstractC1149r.m2354q0(iterable2, 10));
        it = iterable2.iterator();
        while (it.hasNext()) {
        }
        ArrayList arrayList62 = new ArrayList();
        it2 = list82.iterator();
        while (it2.hasNext()) {
        }
        ArrayList m1924e2 = AbstractC0855q.m1924e(linkedHashMap42, c0837h2, AbstractC1147p.m2317c1(arrayList52, arrayList62), C0851o.f3033u);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        ArrayList arrayList72 = new ArrayList();
        size2 = m1924e2.size();
        i10 = 0;
        while (i10 < size2) {
        }
        c0837h3 = c0837h2;
        c12221l12 = c12221l1;
        it3 = arrayList72.iterator();
        set = linkedHashSet2;
        if (!it3.hasNext()) {
        }
    }

    /* renamed from: c */
    public static C0837h m1906c(C0837h c0837h) {
        Map map = c0837h.f2998c;
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC1125G.m2224c0(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            List list = (List) entry.getValue();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                int intValue = ((Number) obj).intValue();
                C7047n c7047n = AbstractC2209P5.f8035a;
                if (intValue < 0) {
                    arrayList.add(obj);
                }
            }
            linkedHashMap.put(key, arrayList);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            if (!((List) entry2.getValue()).isEmpty()) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        return new C0837h(null, linkedHashMap2, 11);
    }

    /* renamed from: e */
    public static C9497U m1907e() {
        return f3040g;
    }

    /* renamed from: g */
    public static final boolean m1908g(String str, Set set) {
        Set set2 = set;
        if ((set2 instanceof Collection) && set2.isEmpty()) {
            return true;
        }
        Iterator it = set2.iterator();
        while (it.hasNext()) {
            if (AbstractC0855q.m1921b((String) it.next()).equals(AbstractC0855q.m1921b(str))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: h */
    public static void m1909h(SharedPreferences sharedPreferences) {
        Object m7903z;
        Object obj;
        AbstractC5444k.m9028h(sharedPreferences, "prefs");
        f3036c = sharedPreferences;
        C9528m0 c9528m0 = f3039f;
        ArrayList arrayList = null;
        boolean z8 = false;
        try {
            String string = sharedPreferences.getString("custom_lists", null);
            m7903z = string != null ? (List) f3035b.m19038b(string, AbstractC10108l.m16108K(C0827c.Companion.serializer())) : null;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        Object obj2 = (List) m7903z;
        if (obj2 == null) {
            obj2 = C1157z.f3959m;
        }
        c9528m0.getClass();
        c9528m0.m15773k(null, obj2);
        try {
            String string2 = sharedPreferences.getString("custom_list_ops", null);
            obj = string2 != null ? (C0837h) f3035b.m19038b(string2, C0837h.Companion.serializer()) : null;
        } catch (Throwable th2) {
            obj = AbstractC4759u.m7903z(th2);
        }
        boolean z9 = obj instanceof C0913l;
        Object obj3 = obj;
        if (z9) {
            obj3 = null;
        }
        C0837h c0837h = (C0837h) obj3;
        if (c0837h == null) {
            c0837h = new C0837h(arrayList, z8 ? 1 : 0, 15);
        }
        f3043j = c0837h;
    }

    /* renamed from: i */
    public static C0827c m1910i(String str) {
        Object obj;
        AbstractC5444k.m9028h(str, "name");
        Iterator it = ((Iterable) f3039f.getValue()).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (AbstractC0855q.m1921b(((C0827c) obj).f2971a).equals(AbstractC0855q.m1921b(str))) {
                break;
            }
        }
        return (C0827c) obj;
    }

    /* renamed from: k */
    public static void m1911k() {
        SharedPreferences sharedPreferences = f3036c;
        if (sharedPreferences == null) {
            AbstractC5444k.m9032l("prefs");
            throw null;
        }
        sharedPreferences.edit().putString("custom_lists", f3035b.m19039c(AbstractC10108l.m16108K(C0827c.Companion.serializer()), f3039f.getValue())).apply();
    }

    /* renamed from: l */
    public static void m1912l() {
        SharedPreferences sharedPreferences = f3036c;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString("custom_list_ops", f3035b.m19039c(C0837h.Companion.serializer(), f3043j)).apply();
        } else {
            AbstractC5444k.m9032l("prefs");
            throw null;
        }
    }

    /* renamed from: m */
    public static void m1913m() {
        EnumC12436d.f52427n.getClass();
        EnumC12436d m19628b = C12387i.m19628b();
        if (m19628b == null || f3043j.m1897e()) {
            return;
        }
        AbstractC7635F.m13243x(f3037d, null, null, new C0843k(m19628b, null), 3);
    }

    /* renamed from: o */
    public static void m1914o(List list, C0837h c0837h) {
        f3039f.m15772i(list);
        f3043j = c0837h;
        m1911k();
        m1912l();
        m1913m();
    }

    /* renamed from: d */
    public final synchronized String m1915d(String str) {
        try {
            AbstractC5444k.m9028h(str, "rawName");
            String m1923d = AbstractC0855q.m1923d(str);
            Object obj = null;
            if (m1923d == null) {
                return null;
            }
            if (m1910i(m1923d) != null) {
                return null;
            }
            Iterator it = ((Iterable) ((C9528m0) C2880c2.f10237e2.f40064m).getValue()).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (AbstractC0855q.m1921b((String) next).equals(AbstractC0855q.m1921b(m1923d))) {
                    obj = next;
                    break;
                }
            }
            String str2 = (String) obj;
            if (str2 != null) {
                C2880c2 c2880c2 = C2880c2.f10210a;
                C2880c2.m5182p0(AbstractC1130L.m2240S((Set) ((C9528m0) C2880c2.f10237e2.f40064m).getValue(), str2));
            }
            m1914o(AbstractC1147p.m2317c1(AbstractC4759u.m7871M(new C0827c(m1923d, C1157z.f3959m, System.currentTimeMillis())), (Iterable) f3039f.getValue()), f3043j.m1895c(m1923d));
            C3057n0.f11008a.m5415e("Custom list created");
            return m1923d;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: f */
    public final synchronized void m1916f(List list, List list2, EnumC12436d enumC12436d) {
        Object obj;
        int i8 = 0;
        int i9 = 1;
        synchronized (this) {
            try {
                AbstractC5444k.m9028h(enumC12436d, "service");
                AbstractC5444k.m9028h(list, "entries");
                EnumC12436d enumC12436d2 = EnumC12436d.f52429p;
                Set set = enumC12436d == enumC12436d2 ? (Set) ((C9528m0) C2880c2.f10237e2.f40064m).getValue() : C1120B.f3914m;
                C9528m0 c9528m0 = f3041h;
                if (enumC12436d == enumC12436d2) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        AbstractC1154w.m2361v0(arrayList, ((MediaListEntry) it.next()).getCustomLists());
                    }
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj2 = arrayList.get(i10);
                        i10++;
                        if (hashSet.add(AbstractC0855q.m1921b((String) obj2))) {
                            arrayList2.add(obj2);
                        }
                    }
                    obj = AbstractC1147p.m2324j1(arrayList2, new C0839i(i8));
                } else {
                    obj = C1157z.f3959m;
                }
                c9528m0.getClass();
                c9528m0.m15773k(null, obj);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    MediaListEntry mediaListEntry = (MediaListEntry) it2.next();
                    Media media = mediaListEntry.getMedia();
                    if (media != null) {
                        List<String> customLists = mediaListEntry.getCustomLists();
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj3 : customLists) {
                            if (m1908g((String) obj3, set)) {
                                arrayList4.add(obj3);
                            }
                        }
                        int size2 = arrayList4.size();
                        int i11 = 0;
                        while (i11 < size2) {
                            Object obj4 = arrayList4.get(i11);
                            i11++;
                            String str = (String) obj4;
                            if (!AbstractC0855q.m1920a(arrayList3, str)) {
                                arrayList3.add(str);
                            }
                            String m1921b = AbstractC0855q.m1921b(str);
                            Object obj5 = linkedHashMap.get(m1921b);
                            if (obj5 == null) {
                                obj5 = new ArrayList();
                                linkedHashMap.put(m1921b, obj5);
                            }
                            ((Collection) obj5).add(new C0854p0(media.getId(), media.getTitle().getPreferred(), media.getCoverImage().getBest(), media.getFormat(), media.getAverageScore(), mediaListEntry.getUpdatedAt() * 1000));
                        }
                    }
                }
                List m2324j1 = list2 == null ? AbstractC1147p.m2324j1(arrayList3, new C0839i(i9)) : list2;
                ArrayList arrayList5 = new ArrayList();
                for (Object obj6 : m2324j1) {
                    if (m1908g((String) obj6, set)) {
                        arrayList5.add(obj6);
                    }
                }
                C9528m0 c9528m02 = f3039f;
                List list3 = (List) c9528m02.getValue();
                C0837h c0837h = f3043j;
                C0841j c0841j = C0841j.f3003u;
                ArrayList m1922c = AbstractC0855q.m1922c(list3, arrayList5, linkedHashMap, c0837h);
                if (!m1922c.equals(c9528m02.getValue())) {
                    c9528m02.getClass();
                    c9528m02.m15773k(null, m1922c);
                    m1911k();
                }
                if (!f3043j.m1897e() && !AbstractC5444k.m9023c(f3043j, f3044k)) {
                    m1913m();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j */
    public final synchronized void m1917j() {
        try {
            C9528m0 c9528m0 = f3041h;
            C1157z c1157z = C1157z.f3959m;
            c9528m0.getClass();
            c9528m0.m15773k(null, c1157z);
            C0837h c0837h = new C0837h(null, 0 == true ? 1 : 0, 15);
            for (C0827c c0827c : (Iterable) f3039f.getValue()) {
                c0837h = c0837h.m1895c(c0827c.f2971a);
                Iterator it = c0827c.f2972b.iterator();
                while (it.hasNext()) {
                    int i8 = ((C0854p0) it.next()).f3045a;
                    C7047n c7047n = AbstractC2209P5.f8035a;
                    if (i8 >= 0) {
                        c0837h = c0837h.m1894a(i8, c0827c.f2971a);
                    }
                }
            }
            f3043j = c0837h;
            m1912l();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: n */
    public final synchronized void m1918n(String str, C0854p0 c0854p0, boolean z8) {
        ArrayList arrayList;
        C0837h m1899i;
        try {
            AbstractC5444k.m9028h(str, "name");
            C0827c m1910i = m1910i(str);
            if (m1910i == null) {
                return;
            }
            List list = m1910i.f2972b;
            boolean z9 = false;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((C0854p0) it.next()).f3045a == c0854p0.f3045a) {
                            z9 = true;
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            if (z9 == z8) {
                return;
            }
            if (z8) {
                arrayList = AbstractC1147p.m2317c1(AbstractC4759u.m7871M(C0854p0.m1919a(c0854p0, System.currentTimeMillis())), m1910i.f2972b);
            } else {
                List list2 = m1910i.f2972b;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list2) {
                    if (((C0854p0) obj).f3045a != c0854p0.f3045a) {
                        arrayList2.add(obj);
                    }
                }
                arrayList = arrayList2;
            }
            int i8 = c0854p0.f3045a;
            C7047n c7047n = AbstractC2209P5.f8035a;
            if (i8 < 0) {
                m1899i = f3043j;
            } else if (z8) {
                m1899i = f3043j.m1894a(c0854p0.f3045a, m1910i.f2971a);
            } else {
                m1899i = f3043j.m1899i(c0854p0.f3045a, m1910i.f2971a);
            }
            if (!z8 && arrayList.isEmpty()) {
                EnumC12436d.f52427n.getClass();
                if (C12387i.m19628b() == EnumC12436d.f52429p) {
                    m1899i = m1899i.m1895c(m1910i.f2971a);
                }
            }
            Iterable<C0827c> iterable = (Iterable) f3039f.getValue();
            ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(iterable, 10));
            for (C0827c c0827c : iterable) {
                if (c0827c == m1910i) {
                    c0827c = C0827c.m1883a(c0827c, null, arrayList, 5);
                }
                arrayList3.add(c0827c);
            }
            m1914o(arrayList3, m1899i);
        } finally {
        }
    }
}
