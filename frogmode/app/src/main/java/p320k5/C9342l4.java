package p320k5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1122D;
import p050F6.C1123E;
import p050F6.C1127I;
import p050F6.C1134c;
import p068H7.C1497g;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p241b7.C6434f;
import p259d7.AbstractC6904o;
import p259d7.C6900k;
import p259d7.C6908s;
import p266e7.AbstractC7049p;
import p266e7.C7045l;
import p266e7.C7047n;
import p273f5.C7200F0;
import p293h7.InterfaceC7631D;
import p304j$.time.Instant;
import p304j$.time.LocalDate;
import p304j$.time.ZoneId;
import p304j$.time.format.DateTimeFormatter;
import p304j$.util.concurrent.ConcurrentHashMap;
import p333m0.AbstractC10102f;
import p442z0.AbstractC12295c;
import p449z7.C12470D;

/* renamed from: k5.l4 */
/* loaded from: classes3.dex */
public final class C9342l4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f39348q;

    /* renamed from: r */
    public final /* synthetic */ LocalDate f39349r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9342l4(LocalDate localDate, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f39349r = localDate;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9342l4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9342l4(this.f39349r, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:181:0x005a, code lost:
    
        if (r0 == r7) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x040e, code lost:
    
        if (r0 == r7) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0410, code lost:
    
        return r7;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        int i8;
        Object m15176g;
        C9150R3 m15282a;
        String str;
        Object m15628g;
        LocalDate localDate;
        C6434f m12318b;
        Object m7903z;
        int i9 = 0;
        int i10 = 1;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i11 = this.f39348q;
        if (i11 == 0) {
            AbstractC4759u.m7881Y(obj);
            C12470D c12470d = AbstractC10102f.f43270b;
            if (c12470d == null) {
                AbstractC5444k.m9032l("httpClient");
                throw null;
            }
            C9352m4 c9352m4 = C9352m4.f39410a;
            C1497g m15553H = C9352m4.m15553H("https://thedaddy.li/", true);
            i8 = 3;
            C7200F0 c7200f0 = new C7200F0(1, c9352m4, C9352m4.class, "readText", "readText(Lokhttp3/Response;)Ljava/lang/String;", 0, 18);
            this.f39348q = 1;
            m15176g = AbstractC9053G4.m15176g(c12470d, m15553H, c7200f0, this);
        } else {
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                m15628g = obj;
                C9352m4 c9352m42 = C9352m4.f39410a;
                ArrayList m15554I = C9352m4.m15554I(Instant.now().getEpochSecond(), (List) m15628g);
                C9352m4.f39415f = m15554I;
                LocalDate localDate2 = this.f39349r;
                ArrayList arrayList = new ArrayList();
                int size = m15554I.size();
                int i12 = 0;
                while (i12 < size) {
                    Object obj2 = m15554I.get(i12);
                    i12++;
                    C9150R3 c9150r3 = (C9150R3) obj2;
                    C9352m4 c9352m43 = C9352m4.f39410a;
                    LocalDate mo14199c = Instant.ofEpochSecond(C9352m4.m15566o(c9150r3, localDate2)).atZone(ZoneId.systemDefault()).mo14199c();
                    if (AbstractC5444k.m9023c(mo14199c, localDate2) || (localDate2.equals(LocalDate.now()) && AbstractC5444k.m9023c(mo14199c, localDate2.minusDays(1L)) && C9352m4.m15571u(c9150r3, Instant.now().getEpochSecond()))) {
                        arrayList.add(obj2);
                    }
                }
                return arrayList;
            }
            AbstractC4759u.m7881Y(obj);
            m15176g = obj;
            i8 = 3;
        }
        String str2 = (String) m15176g;
        C9352m4 c9352m44 = C9352m4.f39410a;
        AbstractC5444k.m9028h(str2, "html");
        List m12199B0 = AbstractC6904o.m12199B0(C7047n.m12321c(C9352m4.f39431v, str2));
        List list = m12199B0;
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(list, 10));
        int i13 = 0;
        for (Object obj3 : list) {
            int i14 = i13 + 1;
            if (i13 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            C7045l c7045l = (C7045l) obj3;
            C9352m4 c9352m45 = C9352m4.f39410a;
            String m15559h = C9352m4.m15559h((String) ((C1127I) c7045l.m12317a()).get(i10));
            String m12377z1 = AbstractC7049p.m12377z1(m15559h, " - ", m15559h);
            String m12327g = C9352m4.f39432w.m12327g(AbstractC7049p.m12373v1(' ', m12377z1, m12377z1), "$1");
            Iterator it = AbstractC1148q.m2345h0("d MMM uuuu", "d MMMM uuuu").iterator();
            while (true) {
                if (!it.hasNext()) {
                    localDate = null;
                    break;
                }
                try {
                    m7903z = LocalDate.parse(m12327g, DateTimeFormatter.ofPattern((String) it.next(), Locale.ENGLISH));
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                if (m7903z instanceof C0913l) {
                    m7903z = null;
                }
                localDate = (LocalDate) m7903z;
                if (localDate != null) {
                    break;
                }
            }
            int i15 = c7045l.m12318b().f25936n + 1;
            C7045l c7045l2 = (C7045l) AbstractC1147p.m2302N0(i14, m12199B0);
            String substring = str2.substring(i15, (c7045l2 == null || (m12318b = c7045l2.m12318b()) == null) ? str2.length() : m12318b.f25935m);
            AbstractC5444k.m9027g(substring, "substring(...)");
            arrayList2.add(new C0911j(localDate, substring));
            i13 = i14;
            i10 = 1;
        }
        boolean isEmpty = arrayList2.isEmpty();
        Collection collection = arrayList2;
        if (isEmpty) {
            collection = AbstractC4759u.m7871M(new C0911j(null, str2));
        }
        List m12199B02 = AbstractC6904o.m12199B0(AbstractC6904o.m12198A0(AbstractC6904o.m12204q0(new C6900k(AbstractC1147p.m2292D0((List) collection), new C9023D1(24), C6908s.f27715u), new C9023D1(25)), 2000));
        if (m12199B02.size() >= 2) {
            C1123E m2338x1 = AbstractC1147p.m2338x1(m12199B02);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it2 = m2338x1.iterator();
            while (true) {
                C1134c c1134c = (C1134c) it2;
                boolean hasNext = ((Iterator) c1134c.f3941o).hasNext();
                C9352m4 c9352m46 = C9352m4.f39410a;
                if (!hasNext) {
                    break;
                }
                Object next = c1134c.next();
                C1122D c1122d = (C1122D) next;
                C9150R3 c9150r32 = (C9150R3) c1122d.f3916b;
                C7045l m12323b = C9352m4.f39399A.m12323b(c9150r32.f38452b, i9);
                if (m12323b == null) {
                    str = null;
                } else {
                    int i16 = m12323b.m12318b().f25935m;
                    String str3 = c9150r32.f38452b;
                    String substring2 = str3.substring(i9, i16);
                    AbstractC5444k.m9027g(substring2, "substring(...)");
                    String m12375x1 = AbstractC7049p.m12375x1(':', substring2, substring2);
                    int m12356e1 = AbstractC7049p.m12356e1(i9, 6, m12375x1, " - ");
                    if (m12356e1 != -1) {
                        m12375x1 = m12375x1.substring(i8 + m12356e1, m12375x1.length());
                        AbstractC5444k.m9027g(m12375x1, "substring(...)");
                    }
                    String substring3 = str3.substring(m12323b.m12318b().f25936n + 1);
                    AbstractC5444k.m9027g(substring3, "substring(...)");
                    String m12377z12 = AbstractC7049p.m12377z1(substring3, " - ", substring3);
                    String m15558d = C9352m4.m15558d(m12375x1);
                    String m15558d2 = C9352m4.m15558d(m12377z12);
                    if (m15558d.length() < 3 || m15558d2.length() < 3) {
                        str = null;
                    } else {
                        String m2306R0 = AbstractC1147p.m2306R0(AbstractC1147p.m2323i1(AbstractC1148q.m2345h0(m15558d, m15558d2)), "|", null, null, 0, null, null, 62);
                        LocalDate localDate3 = c9150r32.f38463m;
                        if (localDate3 == null) {
                            localDate3 = c9150r32.f38458h;
                        }
                        StringBuilder sb = new StringBuilder();
                        sb.append(localDate3);
                        sb.append("|");
                        sb.append(c9150r32.f38451a);
                        sb.append("|");
                        str = AbstractC0203L.m515p(sb, c9150r32.f38454d, "|", m2306R0);
                    }
                }
                if (str == null) {
                    str = "row:" + c1122d.f3915a;
                }
                Object obj4 = linkedHashMap.get(str);
                if (obj4 == null) {
                    obj4 = AbstractC5147m.m8453x(str, linkedHashMap);
                }
                ((List) obj4).add(next);
                i9 = 0;
                i8 = 3;
            }
            List<List> m2324j1 = AbstractC1147p.m2324j1(linkedHashMap.values(), new C9392r(10));
            ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(m2324j1, 10));
            for (List list2 : m2324j1) {
                if (list2.size() == 1) {
                    m15282a = (C9150R3) ((C1122D) AbstractC1147p.m2321g1(list2)).f3916b;
                } else {
                    List list3 = list2;
                    ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(list3, 10));
                    Iterator it3 = list3.iterator();
                    while (it3.hasNext()) {
                        arrayList4.add((C9150R3) ((C1122D) it3.next()).f3916b);
                    }
                    C9150R3 c9150r33 = (C9150R3) AbstractC1147p.m2312X0(arrayList4, AbstractC12295c.m19534k(new C9023D1(21), new C9023D1(22), new C9023D1(23)));
                    if (c9150r33 == null) {
                        c9150r33 = (C9150R3) AbstractC1147p.m2299K0(arrayList4);
                    }
                    C9150R3 c9150r34 = c9150r33;
                    ArrayList arrayList5 = new ArrayList();
                    int size2 = arrayList4.size();
                    int i17 = 0;
                    while (i17 < size2) {
                        Object obj5 = arrayList4.get(i17);
                        i17++;
                        AbstractC1154w.m2361v0(arrayList5, ((C9150R3) obj5).m15285d());
                    }
                    ArrayList arrayList6 = new ArrayList();
                    int size3 = arrayList5.size();
                    int i18 = 0;
                    while (i18 < size3) {
                        Object obj6 = arrayList5.get(i18);
                        i18++;
                        if (C9352m4.m15552G(((C9159S3) obj6).f38506b) > 0) {
                            arrayList6.add(obj6);
                        }
                    }
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList7 = new ArrayList();
                    int size4 = arrayList6.size();
                    int i19 = 0;
                    while (i19 < size4) {
                        Object obj7 = arrayList6.get(i19);
                        i19++;
                        if (hashSet.add(((C9159S3) obj7).f38505a)) {
                            arrayList7.add(obj7);
                        }
                    }
                    if (arrayList7.isEmpty()) {
                        ArrayList arrayList8 = new ArrayList();
                        int size5 = arrayList4.size();
                        int i20 = 0;
                        while (i20 < size5) {
                            Object obj8 = arrayList4.get(i20);
                            i20++;
                            AbstractC1154w.m2361v0(arrayList8, ((C9150R3) obj8).m15285d());
                        }
                        HashSet hashSet2 = new HashSet();
                        arrayList7 = new ArrayList();
                        int size6 = arrayList8.size();
                        int i21 = 0;
                        while (i21 < size6) {
                            Object obj9 = arrayList8.get(i21);
                            i21++;
                            if (hashSet2.add(((C9159S3) obj9).f38505a)) {
                                arrayList7.add(obj9);
                            }
                        }
                    }
                    ArrayList arrayList9 = arrayList7;
                    C9159S3 c9159s3 = (C9159S3) AbstractC1147p.m2301M0(arrayList9);
                    String str4 = c9159s3 != null ? c9159s3.f38505a : null;
                    String str5 = str4 == null ? "" : str4;
                    C9159S3 c9159s32 = (C9159S3) AbstractC1147p.m2301M0(arrayList9);
                    String str6 = c9159s32 != null ? c9159s32.f38506b : null;
                    m15282a = C9150R3.m15282a(c9150r34, str6 == null ? "" : str6, str5, arrayList9, null, null, null, null, 8139);
                }
                arrayList3.add(m15282a);
            }
            m12199B02 = arrayList3;
        }
        ConcurrentHashMap concurrentHashMap = C9396r3.f39652a;
        LocalDate localDate4 = this.f39349r;
        this.f39348q = 2;
        m15628g = C9396r3.m15628g(m12199B02, localDate4, this);
    }
}
