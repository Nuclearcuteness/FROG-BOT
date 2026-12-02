package p091K4;

import android.os.SystemClock;
import com.anilili.data.model.EpisodesResult;
import com.anilili.data.model.SkipTimes;
import com.anilili.data.model.SourceVariant;
import com.anilili.data.model.SourcesResult;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p008B.AbstractC0203L;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1154w;
import p050F6.C1157z;
import p059G6.C1329g;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p195W6.C5457x;
import p266e7.AbstractC7055v;
import p304j$.util.concurrent.ConcurrentHashMap;
import p349o.AbstractC10303E;
import p423w7.AbstractC11857n;
import p423w7.C11862s;
import p423w7.C11869z;
import p437y4.C12263z1;
import p449z7.C12470D;

/* renamed from: K4.Fa */
/* loaded from: classes.dex */
public final class C2074Fa {

    /* renamed from: a */
    public final C11862s f7539a;

    /* renamed from: b */
    public final C2695y9 f7540b;

    /* renamed from: c */
    public volatile C0911j f7541c;

    /* renamed from: d */
    public final ConcurrentHashMap f7542d = new ConcurrentHashMap();

    /* renamed from: e */
    public final ConcurrentHashMap f7543e = new ConcurrentHashMap();

    /* renamed from: f */
    public final ConcurrentHashMap f7544f = new ConcurrentHashMap();

    public C2074Fa(C11862s c11862s, C2695y9 c2695y9) {
        this.f7539a = c11862s;
        this.f7540b = c2695y9;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0094 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0095 -> B:10:0x0097). Please report as a decompilation issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4233a(String str, AbstractC3097c abstractC3097c) {
        C2710za c2710za;
        int i8;
        List arrayList;
        C5457x c5457x;
        String str2;
        C2597r9 c2597r9;
        if (abstractC3097c instanceof C2710za) {
            c2710za = (C2710za) abstractC3097c;
            int i9 = c2710za.f9689w;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2710za.f9689w = i9 - Integer.MIN_VALUE;
                Object obj = c2710za.f9687u;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c2710za.f9689w;
                ConcurrentHashMap concurrentHashMap = this.f7543e;
                if (i8 == 0) {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C11862s c11862s = c2710za.f9686t;
                    c2597r9 = c2710za.f9685s;
                    c5457x = c2710za.f9684r;
                    arrayList = c2710za.f9683q;
                    String str3 = c2710za.f9682p;
                    AbstractC4759u.m7881Y(obj);
                    c2597r9.getClass();
                    C0911j m4841h = C2597r9.m4841h(c11862s, (String) obj);
                    List list = (List) m4841h.f3268m;
                    String str4 = (String) m4841h.f3269n;
                    List list2 = arrayList;
                    AbstractC1154w.m2361v0(list2, list);
                    c5457x.f22113m = str4;
                    if (str4 != null || arrayList.size() >= 20000) {
                        if (!list2.isEmpty()) {
                            concurrentHashMap.put(str3, arrayList);
                        }
                        return arrayList;
                    }
                    str = str3;
                    C1329g c1329g = new C1329g();
                    c1329g.put("limit", "10000");
                    str2 = (String) c5457x.f22113m;
                    if (str2 != null) {
                        c1329g.put("cursor", str2);
                    }
                    C1329g m2804c = c1329g.m2804c();
                    c2597r9 = C2597r9.f9341a;
                    C12470D c12470d = C2639u9.f9460a;
                    String m8443n = AbstractC5147m.m8443n("v1/anime/", str, "/episodes");
                    c2710za.f9682p = str;
                    c2710za.f9683q = arrayList;
                    c2710za.f9684r = c5457x;
                    c2710za.f9685s = c2597r9;
                    C11862s c11862s2 = this.f7539a;
                    c2710za.f9686t = c11862s2;
                    c2710za.f9689w = 1;
                    obj = C2639u9.m4883c(m8443n, m2804c, c2710za, 4);
                    if (obj != enumC2975a) {
                        return enumC2975a;
                    }
                    str3 = str;
                    c11862s = c11862s2;
                    c2597r9.getClass();
                    C0911j m4841h2 = C2597r9.m4841h(c11862s, (String) obj);
                    List list3 = (List) m4841h2.f3268m;
                    String str42 = (String) m4841h2.f3269n;
                    List list22 = arrayList;
                    AbstractC1154w.m2361v0(list22, list3);
                    c5457x.f22113m = str42;
                    if (str42 != null) {
                    }
                    if (!list22.isEmpty()) {
                    }
                    return arrayList;
                }
                AbstractC4759u.m7881Y(obj);
                List list4 = (List) concurrentHashMap.get(str);
                if (list4 != null) {
                    return list4;
                }
                arrayList = new ArrayList();
                c5457x = new C5457x();
                C1329g c1329g2 = new C1329g();
                c1329g2.put("limit", "10000");
                str2 = (String) c5457x.f22113m;
                if (str2 != null) {
                }
                C1329g m2804c2 = c1329g2.m2804c();
                c2597r9 = C2597r9.f9341a;
                C12470D c12470d2 = C2639u9.f9460a;
                String m8443n2 = AbstractC5147m.m8443n("v1/anime/", str, "/episodes");
                c2710za.f9682p = str;
                c2710za.f9683q = arrayList;
                c2710za.f9684r = c5457x;
                c2710za.f9685s = c2597r9;
                C11862s c11862s22 = this.f7539a;
                c2710za.f9686t = c11862s22;
                c2710za.f9689w = 1;
                obj = C2639u9.m4883c(m8443n2, m2804c2, c2710za, 4);
                if (obj != enumC2975a) {
                }
            }
        }
        c2710za = new C2710za(this, abstractC3097c);
        Object obj2 = c2710za.f9687u;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2710za.f9689w;
        ConcurrentHashMap concurrentHashMap2 = this.f7543e;
        if (i8 == 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x007e, code lost:
    
        if (r4 == r3) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ce A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4234b(int i8, AbstractC3097c abstractC3097c) {
        C2004Aa c2004Aa;
        Object obj;
        int i9;
        int i10;
        Object m4237e;
        List list;
        Object m4238f;
        int i11;
        C2569p9 c2569p9;
        C2569p9 c2569p92;
        List list2;
        int i12;
        C2569p9 c2569p93;
        List list3;
        List list4;
        Object m7903z;
        Throwable m1988a;
        if (abstractC3097c instanceof C2004Aa) {
            c2004Aa = (C2004Aa) abstractC3097c;
            int i13 = c2004Aa.f7241v;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                c2004Aa.f7241v = i13 - Integer.MIN_VALUE;
                Object obj2 = c2004Aa.f7239t;
                obj = EnumC2975a.f10724m;
                i9 = c2004Aa.f7241v;
                C1157z c1157z = C1157z.f3959m;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    i10 = i8;
                    c2004Aa.f7235p = i10;
                    c2004Aa.f7241v = 1;
                    m4237e = m4237e(c2004Aa);
                } else {
                    if (i9 != 1) {
                        if (i9 == 2) {
                            i11 = c2004Aa.f7235p;
                            list = c2004Aa.f7236q;
                            AbstractC4759u.m7881Y(obj2);
                            c2569p9 = (C2569p9) obj2;
                            if (c2569p9 != null) {
                                return new EpisodesResult(c1157z, null, 2, null);
                            }
                            String m4802a = c2569p9.m4802a();
                            c2004Aa.f7236q = list;
                            c2004Aa.f7237r = c2569p9;
                            c2004Aa.f7235p = i11;
                            c2004Aa.f7241v = 3;
                            Object m4233a = m4233a(m4802a, c2004Aa);
                            if (m4233a != obj) {
                                c2569p92 = c2569p9;
                                obj2 = m4233a;
                                list2 = (List) obj2;
                                if (!list2.isEmpty()) {
                                }
                            }
                            return obj;
                        }
                        if (i9 != 3) {
                            if (i9 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            i12 = c2004Aa.f7235p;
                            list4 = c2004Aa.f7238s;
                            c2569p93 = c2004Aa.f7237r;
                            list3 = c2004Aa.f7236q;
                            try {
                                AbstractC4759u.m7881Y(obj2);
                                m7903z = (C11869z) obj2;
                            } catch (Throwable th) {
                                th = th;
                                m7903z = AbstractC4759u.m7903z(th);
                                m1988a = C0914m.m1988a(m7903z);
                                if (m1988a != null) {
                                }
                                if (m7903z instanceof C0913l) {
                                }
                                C11869z c11869z = (C11869z) m7903z;
                                List m2324j1 = AbstractC1147p.m2324j1(C2597r9.m4844k(list3, c2569p93, list4, c11869z), new C2133K(27));
                                C3057n0 c3057n0 = C3057n0.f11008a;
                                int size = list4.size();
                                String m2306R0 = AbstractC1147p.m2306R0(m2324j1, ",", null, null, 0, null, new C2171M9(4), 30);
                                if (c11869z != null) {
                                }
                                StringBuilder m517r = AbstractC0203L.m517r(i12, size, "Miruro catalog episodes id=", " episodes=", " providers=");
                                m517r.append(m2306R0);
                                m517r.append(" sampled=");
                                m517r.append(r8);
                                c3057n0.m5415e(m517r.toString());
                                return new EpisodesResult(m2324j1, null, 2, null);
                            }
                            m1988a = C0914m.m1988a(m7903z);
                            if (m1988a != null) {
                                AbstractC10303E.m16440D("Miruro catalog sample play failed id=", i12, C3057n0.f11008a, m1988a);
                            }
                            if (m7903z instanceof C0913l) {
                                m7903z = null;
                            }
                            C11869z c11869z2 = (C11869z) m7903z;
                            List m2324j12 = AbstractC1147p.m2324j1(C2597r9.m4844k(list3, c2569p93, list4, c11869z2), new C2133K(27));
                            C3057n0 c3057n02 = C3057n0.f11008a;
                            int size2 = list4.size();
                            String m2306R02 = AbstractC1147p.m2306R0(m2324j12, ",", null, null, 0, null, new C2171M9(4), 30);
                            boolean z8 = c11869z2 != null;
                            StringBuilder m517r2 = AbstractC0203L.m517r(i12, size2, "Miruro catalog episodes id=", " episodes=", " providers=");
                            m517r2.append(m2306R02);
                            m517r2.append(" sampled=");
                            m517r2.append(z8);
                            c3057n02.m5415e(m517r2.toString());
                            return new EpisodesResult(m2324j12, null, 2, null);
                        }
                        i11 = c2004Aa.f7235p;
                        c2569p92 = c2004Aa.f7237r;
                        list = c2004Aa.f7236q;
                        AbstractC4759u.m7881Y(obj2);
                        list2 = (List) obj2;
                        if (!list2.isEmpty()) {
                            return new EpisodesResult(c1157z, null, 2, null);
                        }
                        try {
                            String m4802a2 = c2569p92.m4802a();
                            String m4838e = C2597r9.m4838e(((C2541n9) AbstractC1147p.m2299K0(list2)).m4760a());
                            c2004Aa.f7236q = list;
                            c2004Aa.f7237r = c2569p92;
                            c2004Aa.f7238s = list2;
                            c2004Aa.f7235p = i11;
                            c2004Aa.f7241v = 4;
                            obj2 = m4236d(m4802a2, m4838e, c2004Aa);
                        } catch (Throwable th2) {
                            th = th2;
                            i12 = i11;
                            c2569p93 = c2569p92;
                            list3 = list;
                            list4 = list2;
                            m7903z = AbstractC4759u.m7903z(th);
                            m1988a = C0914m.m1988a(m7903z);
                            if (m1988a != null) {
                            }
                            if (m7903z instanceof C0913l) {
                            }
                            C11869z c11869z22 = (C11869z) m7903z;
                            List m2324j122 = AbstractC1147p.m2324j1(C2597r9.m4844k(list3, c2569p93, list4, c11869z22), new C2133K(27));
                            C3057n0 c3057n022 = C3057n0.f11008a;
                            int size22 = list4.size();
                            String m2306R022 = AbstractC1147p.m2306R0(m2324j122, ",", null, null, 0, null, new C2171M9(4), 30);
                            if (c11869z22 != null) {
                            }
                            StringBuilder m517r22 = AbstractC0203L.m517r(i12, size22, "Miruro catalog episodes id=", " episodes=", " providers=");
                            m517r22.append(m2306R022);
                            m517r22.append(" sampled=");
                            m517r22.append(z8);
                            c3057n022.m5415e(m517r22.toString());
                            return new EpisodesResult(m2324j122, null, 2, null);
                        }
                        if (obj2 != obj) {
                            i12 = i11;
                            c2569p93 = c2569p92;
                            list3 = list;
                            list4 = list2;
                            m7903z = (C11869z) obj2;
                            m1988a = C0914m.m1988a(m7903z);
                            if (m1988a != null) {
                            }
                            if (m7903z instanceof C0913l) {
                            }
                            C11869z c11869z222 = (C11869z) m7903z;
                            List m2324j1222 = AbstractC1147p.m2324j1(C2597r9.m4844k(list3, c2569p93, list4, c11869z222), new C2133K(27));
                            C3057n0 c3057n0222 = C3057n0.f11008a;
                            int size222 = list4.size();
                            String m2306R0222 = AbstractC1147p.m2306R0(m2324j1222, ",", null, null, 0, null, new C2171M9(4), 30);
                            if (c11869z222 != null) {
                            }
                            StringBuilder m517r222 = AbstractC0203L.m517r(i12, size222, "Miruro catalog episodes id=", " episodes=", " providers=");
                            m517r222.append(m2306R0222);
                            m517r222.append(" sampled=");
                            m517r222.append(z8);
                            c3057n0222.m5415e(m517r222.toString());
                            return new EpisodesResult(m2324j1222, null, 2, null);
                        }
                        return obj;
                    }
                    int i14 = c2004Aa.f7235p;
                    AbstractC4759u.m7881Y(obj2);
                    m4237e = obj2;
                    i10 = i14;
                }
                list = (List) m4237e;
                c2004Aa.f7236q = list;
                c2004Aa.f7235p = i10;
                c2004Aa.f7241v = 2;
                m4238f = m4238f(i10, c2004Aa);
                if (m4238f != obj) {
                    i11 = i10;
                    obj2 = m4238f;
                    c2569p9 = (C2569p9) obj2;
                    if (c2569p9 != null) {
                    }
                }
                return obj;
            }
        }
        c2004Aa = new C2004Aa(this, abstractC3097c);
        Object obj22 = c2004Aa.f7239t;
        obj = EnumC2975a.f10724m;
        i9 = c2004Aa.f7241v;
        C1157z c1157z2 = C1157z.f3959m;
        if (i9 != 0) {
        }
        list = (List) m4237e;
        c2004Aa.f7236q = list;
        c2004Aa.f7235p = i10;
        c2004Aa.f7241v = 2;
        m4238f = m4238f(i10, c2004Aa);
        if (m4238f != obj) {
        }
        return obj;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|1|(2:3|(8:5|6|(1:(1:(1:(1:(3:12|13|(1:18)(2:15|16))(2:19|20))(3:21|22|(2:24|(1:26)(3:27|(3:30|13|(0)(0))|29))(2:31|32)))(13:33|34|35|36|(2:37|(2:39|(2:42|43)(1:41))(2:56|57))|44|(1:46)(1:55)|47|48|(1:50)|51|(3:53|22|(0)(0))|29))(1:60))(2:69|(3:71|(1:73)|29)(2:74|75))|61|62|63|(10:65|36|(3:37|(0)(0)|41)|44|(0)(0)|47|48|(0)|51|(0))|29))|76|6|(0)(0)|61|62|63|(0)|29|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0113, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x010d, code lost:
    
        r8 = r12;
        r12 = r11;
        r11 = r8;
        r8 = r4;
        r4 = r13;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e6 A[Catch: all -> 0x0079, TryCatch #1 {all -> 0x0079, blocks: (B:35:0x0074, B:36:0x00da, B:37:0x00e0, B:39:0x00e6, B:44:0x00ff, B:46:0x0103), top: B:34:0x0074 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0103 A[Catch: all -> 0x0079, TRY_LEAVE, TryCatch #1 {all -> 0x0079, blocks: (B:35:0x0074, B:36:0x00da, B:37:0x00e0, B:39:0x00e6, B:44:0x00ff, B:46:0x0103), top: B:34:0x0074 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4235c(String str, String str2, SourceVariant sourceVariant, AbstractC3097c abstractC3097c) {
        C2018Ba c2018Ba;
        Object obj;
        Object obj2;
        int i8;
        String str3;
        SourceVariant sourceVariant2;
        String str4;
        String str5;
        String str6;
        SourceVariant sourceVariant3;
        String str7;
        List list;
        Object m7903z;
        SourceVariant sourceVariant4;
        String str8;
        Object m4236d;
        SkipTimes skipTimes;
        String str9;
        List list2;
        SourceVariant sourceVariant5;
        Iterator it;
        Object obj3;
        SourcesResult m4846m;
        SourcesResult sourcesResult;
        if (abstractC3097c instanceof C2018Ba) {
            c2018Ba = (C2018Ba) abstractC3097c;
            int i9 = c2018Ba.f7309z;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2018Ba.f7309z = i9 - Integer.MIN_VALUE;
                obj = c2018Ba.f7307x;
                obj2 = EnumC2975a.f10724m;
                i8 = c2018Ba.f7309z;
                C2597r9 c2597r9 = C2597r9.f9341a;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C0911j m4840g = C2597r9.m4840g(str);
                    if (m4840g == null) {
                        throw new IOException("Miruro episode id from the retired pipe; refresh the episode list");
                    }
                    String str10 = (String) m4840g.f3268m;
                    String str11 = (String) m4840g.f3269n;
                    str3 = str2;
                    c2018Ba.f7299p = str3;
                    sourceVariant2 = sourceVariant;
                    c2018Ba.f7300q = sourceVariant2;
                    c2018Ba.f7301r = str10;
                    c2018Ba.f7302s = str11;
                    c2018Ba.f7309z = 1;
                    Object m4237e = m4237e(c2018Ba);
                    if (m4237e != obj2) {
                        str4 = str11;
                        obj = m4237e;
                        str5 = str10;
                    }
                    return obj2;
                }
                if (i8 != 1) {
                    if (i8 != 2) {
                        if (i8 != 3) {
                            if (i8 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            sourcesResult = (SourcesResult) c2018Ba.f7299p;
                            AbstractC4759u.m7881Y(obj);
                            SourcesResult sourcesResult2 = (SourcesResult) obj;
                            return sourcesResult2 != null ? sourcesResult : sourcesResult2;
                        }
                        sourceVariant4 = c2018Ba.f7306w;
                        String str12 = c2018Ba.f7305v;
                        list2 = c2018Ba.f7304u;
                        C2597r9 c2597r92 = (C2597r9) c2018Ba.f7303t;
                        skipTimes = (SkipTimes) c2018Ba.f7302s;
                        str8 = c2018Ba.f7301r;
                        SourceVariant sourceVariant6 = c2018Ba.f7300q;
                        str9 = (String) c2018Ba.f7299p;
                        AbstractC4759u.m7881Y(obj);
                        sourceVariant5 = sourceVariant6;
                        str6 = str12;
                        c2597r9 = c2597r92;
                        c2597r9.getClass();
                        m4846m = C2597r9.m4846m(list2, str6, sourceVariant4, (C11869z) obj, skipTimes);
                        if (!m4846m.getStreams().isEmpty()) {
                            StringBuilder m519t = AbstractC0203L.m519t("Miruro has no ", sourceVariant5.getLabel(), " source on ", str9, " for episode ");
                            m519t.append(str8);
                            throw new IOException(m519t.toString());
                        }
                        C12263z1 c12263z1 = C12263z1.f51811a;
                        AbstractC5444k.m9028h(str9, "provider");
                        if (!C12263z1.f51812b.contains(str9)) {
                            return m4846m;
                        }
                        C2695y9 c2695y9 = this.f7540b;
                        c2018Ba.f7299p = m4846m;
                        c2018Ba.f7300q = null;
                        c2018Ba.f7301r = null;
                        c2018Ba.f7302s = null;
                        c2018Ba.f7303t = null;
                        c2018Ba.f7304u = null;
                        c2018Ba.f7305v = null;
                        c2018Ba.f7306w = null;
                        c2018Ba.f7309z = 4;
                        Object m4901c = c2695y9.m4901c(m4846m, c2018Ba);
                        if (m4901c != obj2) {
                            sourcesResult = m4846m;
                            obj = m4901c;
                            SourcesResult sourcesResult22 = (SourcesResult) obj;
                            if (sourcesResult22 != null) {
                            }
                        }
                        return obj2;
                    }
                    list = (List) c2018Ba.f7303t;
                    str7 = (String) c2018Ba.f7302s;
                    str5 = c2018Ba.f7301r;
                    sourceVariant3 = c2018Ba.f7300q;
                    str6 = (String) c2018Ba.f7299p;
                    try {
                        AbstractC4759u.m7881Y(obj);
                        it = ((Iterable) obj).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                obj3 = null;
                                break;
                            }
                            obj3 = it.next();
                            if (AbstractC5444k.m9021a(((C2541n9) obj3).m4760a(), AbstractC7055v.m12381w0(str7))) {
                                break;
                            }
                        }
                        C2541n9 c2541n9 = (C2541n9) obj3;
                        m7903z = c2541n9 == null ? c2541n9.m4761b() : null;
                    } catch (Throwable th) {
                        th = th;
                        m7903z = AbstractC4759u.m7903z(th);
                        List list3 = list;
                        sourceVariant4 = sourceVariant3;
                        str8 = str7;
                        if (m7903z instanceof C0913l) {
                        }
                        SkipTimes skipTimes2 = (SkipTimes) m7903z;
                        c2018Ba.f7299p = str6;
                        c2018Ba.f7300q = sourceVariant4;
                        c2018Ba.f7301r = str8;
                        c2018Ba.f7302s = skipTimes2;
                        c2018Ba.f7303t = c2597r9;
                        c2018Ba.f7304u = list3;
                        c2018Ba.f7305v = str6;
                        c2018Ba.f7306w = sourceVariant4;
                        c2018Ba.f7309z = 3;
                        m4236d = m4236d(str5, str8, c2018Ba);
                        if (m4236d != obj2) {
                        }
                        return obj2;
                    }
                    List list32 = list;
                    sourceVariant4 = sourceVariant3;
                    str8 = str7;
                    if (m7903z instanceof C0913l) {
                        m7903z = null;
                    }
                    SkipTimes skipTimes22 = (SkipTimes) m7903z;
                    c2018Ba.f7299p = str6;
                    c2018Ba.f7300q = sourceVariant4;
                    c2018Ba.f7301r = str8;
                    c2018Ba.f7302s = skipTimes22;
                    c2018Ba.f7303t = c2597r9;
                    c2018Ba.f7304u = list32;
                    c2018Ba.f7305v = str6;
                    c2018Ba.f7306w = sourceVariant4;
                    c2018Ba.f7309z = 3;
                    m4236d = m4236d(str5, str8, c2018Ba);
                    if (m4236d != obj2) {
                        skipTimes = skipTimes22;
                        obj = m4236d;
                        str9 = str6;
                        list2 = list32;
                        sourceVariant5 = sourceVariant4;
                        c2597r9.getClass();
                        m4846m = C2597r9.m4846m(list2, str6, sourceVariant4, (C11869z) obj, skipTimes);
                        if (!m4846m.getStreams().isEmpty()) {
                        }
                    }
                    return obj2;
                }
                str4 = (String) c2018Ba.f7302s;
                str5 = c2018Ba.f7301r;
                SourceVariant sourceVariant7 = c2018Ba.f7300q;
                String str13 = (String) c2018Ba.f7299p;
                AbstractC4759u.m7881Y(obj);
                sourceVariant2 = sourceVariant7;
                str3 = str13;
                List list4 = (List) obj;
                c2018Ba.f7299p = str3;
                c2018Ba.f7300q = sourceVariant2;
                c2018Ba.f7301r = str5;
                c2018Ba.f7302s = str4;
                c2018Ba.f7303t = list4;
                c2018Ba.f7309z = 2;
                obj = m4233a(str5, c2018Ba);
                if (obj != obj2) {
                    SourceVariant sourceVariant8 = sourceVariant2;
                    str6 = str3;
                    sourceVariant3 = sourceVariant8;
                    str7 = str4;
                    list = list4;
                    it = ((Iterable) obj).iterator();
                    while (true) {
                        if (it.hasNext()) {
                        }
                    }
                    C2541n9 c2541n92 = (C2541n9) obj3;
                    if (c2541n92 == null) {
                    }
                    List list322 = list;
                    sourceVariant4 = sourceVariant3;
                    str8 = str7;
                    if (m7903z instanceof C0913l) {
                    }
                    SkipTimes skipTimes222 = (SkipTimes) m7903z;
                    c2018Ba.f7299p = str6;
                    c2018Ba.f7300q = sourceVariant4;
                    c2018Ba.f7301r = str8;
                    c2018Ba.f7302s = skipTimes222;
                    c2018Ba.f7303t = c2597r9;
                    c2018Ba.f7304u = list322;
                    c2018Ba.f7305v = str6;
                    c2018Ba.f7306w = sourceVariant4;
                    c2018Ba.f7309z = 3;
                    m4236d = m4236d(str5, str8, c2018Ba);
                    if (m4236d != obj2) {
                    }
                }
                return obj2;
            }
        }
        c2018Ba = new C2018Ba(this, abstractC3097c);
        obj = c2018Ba.f7307x;
        obj2 = EnumC2975a.f10724m;
        i8 = c2018Ba.f7309z;
        C2597r9 c2597r93 = C2597r9.f9341a;
        if (i8 != 0) {
        }
        List list42 = (List) obj;
        c2018Ba.f7299p = str3;
        c2018Ba.f7300q = sourceVariant2;
        c2018Ba.f7301r = str5;
        c2018Ba.f7302s = str4;
        c2018Ba.f7303t = list42;
        c2018Ba.f7309z = 2;
        obj = m4233a(str5, c2018Ba);
        if (obj != obj2) {
        }
        return obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4236d(String str, String str2, AbstractC3097c abstractC3097c) {
        C2032Ca c2032Ca;
        int i8;
        String str3;
        C11869z c11869z;
        if (abstractC3097c instanceof C2032Ca) {
            c2032Ca = (C2032Ca) abstractC3097c;
            int i9 = c2032Ca.f7366s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2032Ca.f7366s = i9 - Integer.MIN_VALUE;
                Object obj = c2032Ca.f7364q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c2032Ca.f7366s;
                ConcurrentHashMap concurrentHashMap = this.f7544f;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    String str4 = str + ":" + str2;
                    C0911j c0911j = (C0911j) concurrentHashMap.get(str4);
                    if (c0911j != null) {
                        if (SystemClock.elapsedRealtime() - ((Number) c0911j.f3268m).longValue() >= 120000) {
                            c0911j = null;
                        }
                        if (c0911j != null) {
                            return c0911j.f3269n;
                        }
                    }
                    C12470D c12470d = C2639u9.f9460a;
                    String m8445p = AbstractC5147m.m8445p("v1/anime/", str, "/episodes/", str2, "/play");
                    c2032Ca.f7363p = str4;
                    c2032Ca.f7366s = 1;
                    Object m4883c = C2639u9.m4883c(m8445p, null, c2032Ca, 2);
                    if (m4883c == enumC2975a) {
                        return enumC2975a;
                    }
                    obj = m4883c;
                    str3 = str4;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str3 = c2032Ca.f7363p;
                    AbstractC4759u.m7881Y(obj);
                }
                AbstractC11857n m19040d = this.f7539a.m19040d((String) obj);
                c11869z = m19040d instanceof C11869z ? (C11869z) m19040d : null;
                if (c11869z != null) {
                    throw new IOException("Miruro play response was not an object");
                }
                concurrentHashMap.put(str3, new C0911j(new Long(SystemClock.elapsedRealtime()), c11869z));
                return c11869z;
            }
        }
        c2032Ca = new C2032Ca(this, abstractC3097c);
        Object obj2 = c2032Ca.f7364q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2032Ca.f7366s;
        ConcurrentHashMap concurrentHashMap2 = this.f7544f;
        if (i8 != 0) {
        }
        AbstractC11857n m19040d2 = this.f7539a.m19040d((String) obj2);
        if (m19040d2 instanceof C11869z) {
        }
        if (c11869z != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4237e(AbstractC3097c abstractC3097c) {
        C2046Da c2046Da;
        int i8;
        C2597r9 c2597r9;
        C11862s c11862s;
        List m4839f;
        if (abstractC3097c instanceof C2046Da) {
            c2046Da = (C2046Da) abstractC3097c;
            int i9 = c2046Da.f7416t;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c2046Da.f7416t = i9 - Integer.MIN_VALUE;
                Object obj = c2046Da.f7414r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c2046Da.f7416t;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C0911j c0911j = this.f7541c;
                    if (c0911j != null) {
                        if (SystemClock.elapsedRealtime() - ((Number) c0911j.f3268m).longValue() >= 1800000) {
                            c0911j = null;
                        }
                        if (c0911j != null) {
                            return c0911j.f3269n;
                        }
                    }
                    C2597r9 c2597r92 = C2597r9.f9341a;
                    C11862s c11862s2 = this.f7539a;
                    C12470D c12470d = C2639u9.f9460a;
                    c2046Da.f7412p = c2597r92;
                    c2046Da.f7413q = c11862s2;
                    c2046Da.f7416t = 1;
                    Object m4883c = C2639u9.m4883c("config", null, c2046Da, 6);
                    if (m4883c == enumC2975a) {
                        return enumC2975a;
                    }
                    c2597r9 = c2597r92;
                    obj = m4883c;
                    c11862s = c11862s2;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c11862s = c2046Da.f7413q;
                    c2597r9 = c2046Da.f7412p;
                    AbstractC4759u.m7881Y(obj);
                }
                c2597r9.getClass();
                m4839f = C2597r9.m4839f(c11862s, (String) obj);
                if (!m4839f.isEmpty()) {
                    throw new IllegalStateException("Miruro streaming config listed no providers");
                }
                this.f7541c = new C0911j(new Long(SystemClock.elapsedRealtime()), m4839f);
                return m4839f;
            }
        }
        c2046Da = new C2046Da(this, abstractC3097c);
        Object obj2 = c2046Da.f7414r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c2046Da.f7416t;
        if (i8 != 0) {
        }
        c2597r9.getClass();
        m4839f = C2597r9.m4839f(c11862s, (String) obj2);
        if (!m4839f.isEmpty()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0087 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m4238f(int i8, AbstractC3097c abstractC3097c) {
        C2060Ea c2060Ea;
        int i9;
        C2569p9 m4842i;
        if (abstractC3097c instanceof C2060Ea) {
            c2060Ea = (C2060Ea) abstractC3097c;
            int i10 = c2060Ea.f7486s;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c2060Ea.f7486s = i10 - Integer.MIN_VALUE;
                Object obj = c2060Ea.f7484q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c2060Ea.f7486s;
                ConcurrentHashMap concurrentHashMap = this.f7542d;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C2569p9 c2569p9 = (C2569p9) concurrentHashMap.get(new Integer(i8));
                    if (c2569p9 != null) {
                        return c2569p9;
                    }
                    C12470D c12470d = C2639u9.f9460a;
                    Map m2226e0 = AbstractC1125G.m2226e0(new C0911j("anilist_id_in", String.valueOf(i8)), new C0911j("limit", "100"));
                    c2060Ea.f7483p = i8;
                    c2060Ea.f7486s = 1;
                    obj = C2639u9.m4883c("v1/anime", m2226e0, c2060Ea, 4);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i9 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i8 = c2060Ea.f7483p;
                    AbstractC4759u.m7881Y(obj);
                }
                m4842i = C2597r9.m4842i((String) obj, this.f7539a);
                if (m4842i != null) {
                    return null;
                }
                concurrentHashMap.put(new Integer(i8), m4842i);
                return m4842i;
            }
        }
        c2060Ea = new C2060Ea(this, abstractC3097c);
        Object obj2 = c2060Ea.f7484q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c2060Ea.f7486s;
        ConcurrentHashMap concurrentHashMap2 = this.f7542d;
        if (i9 != 0) {
        }
        m4842i = C2597r9.m4842i((String) obj2, this.f7539a);
        if (m4842i != null) {
        }
    }
}
