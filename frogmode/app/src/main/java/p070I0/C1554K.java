package p070I0;

import com.anilili.data.model.SubtitleItem;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.chromium.net.UrlRequest;
import p029D2.C0562c;
import p041E6.C0911j;
import p050F6.AbstractC1147p;
import p062H0.C1351G;
import p091K4.AbstractC2017B9;
import p091K4.AbstractC2209P5;
import p091K4.C2130Ja;
import p091K4.C2133K;
import p091K4.C2158La;
import p091K4.C2188Nc;
import p091K4.C2205P1;
import p091K4.C2228Qa;
import p091K4.C2243Rc;
import p091K4.C2260T1;
import p091K4.C2296Vb;
import p091K4.C2308Wa;
import p091K4.C2321Xa;
import p091K4.C2370b6;
import p091K4.C2376bc;
import p091K4.C2417eb;
import p091K4.C2473ib;
import p091K4.C2555o9;
import p091K4.C2560p0;
import p091K4.C2574q0;
import p091K4.C2576q2;
import p091K4.C2584qa;
import p091K4.C2598ra;
import p091K4.C2612sa;
import p091K4.C2646v2;
import p109M4.C3068t;
import p109M4.C3070u;
import p121O0.C3228p;
import p125O4.C3444s1;
import p186V6.InterfaceC5042c;
import p193W4.C5359i2;
import p193W4.C5367k2;
import p195W6.AbstractC5444k;
import p221Z6.C5850c;
import p228a5.C5984g;
import p266e7.AbstractC7049p;
import p266e7.C7047n;
import p300i5.C7911L6;
import p300i5.C7994U7;
import p300i5.C8184o3;
import p437y4.C12263z1;
import p442z0.AbstractC12295c;

/* renamed from: I0.K */
/* loaded from: classes3.dex */
public final class C1554K implements Comparator {

    /* renamed from: m */
    public final /* synthetic */ int f5454m;

    /* renamed from: n */
    public final /* synthetic */ Object f5455n;

    public /* synthetic */ C1554K(int i8, Object obj) {
        this.f5454m = i8;
        this.f5455n = obj;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Integer valueOf;
        ?? r42 = this.f5455n;
        switch (this.f5454m) {
            case 0:
                int compare = ((Comparator) r42).compare(obj, obj2);
                if (compare != 0) {
                    return compare;
                }
                return C1351G.f4641Y.compare(((C3228p) obj).f11630c, ((C3228p) obj2).f11630c);
            case 1:
                int compare2 = ((C1554K) r42).compare(obj, obj2);
                return compare2 != 0 ? compare2 : AbstractC12295c.m19535l(Integer.valueOf(((C3228p) obj).f11634g), Integer.valueOf(((C3228p) obj2).f11634g));
            case 2:
                int[] iArr = (int[]) r42;
                return AbstractC12295c.m19535l(Integer.valueOf(iArr[((Number) obj).intValue()]), Integer.valueOf(iArr[((Number) obj2).intValue()]));
            case 3:
                int compare3 = ((C2560p0) r42).compare(obj, obj2);
                return compare3 != 0 ? compare3 : AbstractC12295c.m19535l(Double.valueOf(((Number) ((C0911j) obj2).f3269n).doubleValue()), Double.valueOf(((Number) ((C0911j) obj).f3269n).doubleValue()));
            case 4:
                int compare4 = ((C2574q0) r42).compare(obj, obj2);
                return compare4 != 0 ? compare4 : AbstractC12295c.m19535l(Double.valueOf(((Number) ((C0911j) obj2).f3269n).doubleValue()), Double.valueOf(((Number) ((C0911j) obj).f3269n).doubleValue()));
            case 5:
                C2260T1 c2260t1 = (C2260T1) r42;
                return AbstractC12295c.m19535l(Integer.valueOf(C2260T1.m4417a(c2260t1, ((C2205P1) obj2).f8018c)), Integer.valueOf(C2260T1.m4417a(c2260t1, ((C2205P1) obj).f8018c)));
            case 6:
                int compare5 = ((C2133K) r42).compare(obj, obj2);
                return compare5 != 0 ? compare5 : AbstractC12295c.m19535l(((SubtitleItem) obj).getLabel(), ((SubtitleItem) obj2).getLabel());
            case 7:
                C2576q2 c2576q2 = (C2576q2) r42;
                return AbstractC12295c.m19535l(Integer.valueOf(!c2576q2.f9271b.contains((String) obj) ? 1 : 0), Integer.valueOf(!c2576q2.f9271b.contains((String) obj2) ? 1 : 0));
            case 8:
                int compare6 = ((C2133K) r42).compare(obj, obj2);
                return compare6 != 0 ? compare6 : AbstractC12295c.m19535l(((C2646v2) obj).f9491b, ((C2646v2) obj2).f9491b);
            case 9:
                int compare7 = ((C2133K) r42).compare(obj, obj2);
                return compare7 != 0 ? compare7 : AbstractC12295c.m19535l((String) obj, (String) obj2);
            case 10:
                int compare8 = ((C2133K) r42).compare(obj, obj2);
                return compare8 != 0 ? compare8 : AbstractC12295c.m19535l(AbstractC2209P5.m4363e(((C2370b6) AbstractC1147p.m2299K0((List) ((C0911j) obj).f3268m)).f8542b), AbstractC2209P5.m4363e(((C2370b6) AbstractC1147p.m2299K0((List) ((C0911j) obj2).f3268m)).f8542b));
            case 11:
                int indexOf = r42.indexOf(((C2555o9) obj).f9209a);
                if (indexOf < 0) {
                    indexOf = Integer.MAX_VALUE;
                }
                Integer valueOf2 = Integer.valueOf(indexOf);
                int indexOf2 = r42.indexOf(((C2555o9) obj2).f9209a);
                return AbstractC12295c.m19535l(valueOf2, Integer.valueOf(indexOf2 >= 0 ? indexOf2 : Integer.MAX_VALUE));
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                int compare9 = ((C2612sa) r42).compare(obj, obj2);
                if (compare9 != 0) {
                    return compare9;
                }
                int i8 = ((C2584qa) obj).f9300c;
                if (i8 == null) {
                    i8 = 0;
                }
                int i9 = ((C2584qa) obj2).f9300c;
                if (i9 == null) {
                    i9 = 0;
                }
                return AbstractC12295c.m19535l(i8, i9);
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                int compare10 = ((C2574q0) r42).compare(obj, obj2);
                if (compare10 != 0) {
                    return compare10;
                }
                C7047n c7047n = C2158La.f7839a;
                int m4173m = AbstractC2017B9.m4173m(((C2130Ja) obj).f7714b);
                if (m4173m == null) {
                    m4173m = 1;
                }
                int m4173m2 = AbstractC2017B9.m4173m(((C2130Ja) obj2).f7714b);
                if (m4173m2 == null) {
                    m4173m2 = 1;
                }
                return AbstractC12295c.m19535l(m4173m, m4173m2);
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                int compare11 = ((C2321Xa) r42).compare(obj, obj2);
                return compare11 != 0 ? compare11 : AbstractC12295c.m19535l(((C2308Wa) obj).f8358a.getLabel(), ((C2308Wa) obj2).f8358a.getLabel());
            case AbstractC12295c.f51960e /* 15 */:
                int compare12 = ((C2228Qa) r42).compare(obj, obj2);
                return compare12 != 0 ? compare12 : AbstractC12295c.m19535l(Integer.valueOf(((C2417eb) obj).f8760f), Integer.valueOf(((C2417eb) obj2).f8760f));
            case 16:
                int compare13 = ((C1554K) r42).compare(obj, obj2);
                if (compare13 != 0) {
                    return compare13;
                }
                return AbstractC12295c.m19535l(AbstractC7049p.m12354c1(((C2417eb) obj).f8758d) ? 1 : 0, AbstractC7049p.m12354c1(((C2417eb) obj2).f8758d) ? 1 : 0);
            case 17:
                int compare14 = ((C1554K) r42).compare(obj, obj2);
                if (compare14 != 0) {
                    return compare14;
                }
                Iterator it = ((C2417eb) obj2).f8759e.iterator();
                Integer num = null;
                if (it.hasNext()) {
                    String str = (String) it.next();
                    C5850c c5850c = C2473ib.f8947a;
                    Integer m4689c = C2473ib.m4689c(str);
                    valueOf = Integer.valueOf(m4689c != null ? m4689c.intValue() : 0);
                    while (it.hasNext()) {
                        String str2 = (String) it.next();
                        C5850c c5850c2 = C2473ib.f8947a;
                        Integer m4689c2 = C2473ib.m4689c(str2);
                        Integer valueOf3 = Integer.valueOf(m4689c2 != null ? m4689c2.intValue() : 0);
                        if (valueOf.compareTo(valueOf3) < 0) {
                            valueOf = valueOf3;
                        }
                    }
                } else {
                    valueOf = null;
                }
                if (valueOf == null) {
                    valueOf = 0;
                }
                Iterator it2 = ((C2417eb) obj).f8759e.iterator();
                if (it2.hasNext()) {
                    String str3 = (String) it2.next();
                    C5850c c5850c3 = C2473ib.f8947a;
                    Integer m4689c3 = C2473ib.m4689c(str3);
                    Integer valueOf4 = Integer.valueOf(m4689c3 != null ? m4689c3.intValue() : 0);
                    while (true) {
                        num = valueOf4;
                        while (it2.hasNext()) {
                            String str4 = (String) it2.next();
                            C5850c c5850c4 = C2473ib.f8947a;
                            Integer m4689c4 = C2473ib.m4689c(str4);
                            valueOf4 = Integer.valueOf(m4689c4 != null ? m4689c4.intValue() : 0);
                            if (num.compareTo(valueOf4) < 0) {
                                break;
                            }
                        }
                    }
                }
                if (num == null) {
                    num = 0;
                }
                return AbstractC12295c.m19535l(valueOf, num);
            case 18:
                int compare15 = ((C2228Qa) r42).compare(obj, obj2);
                return compare15 != 0 ? compare15 : AbstractC12295c.m19535l(Double.valueOf(((C2376bc) obj2).f8562c), Double.valueOf(((C2376bc) obj).f8562c));
            case 19:
                int compare16 = ((C2228Qa) r42).compare(obj, obj2);
                return compare16 != 0 ? compare16 : AbstractC12295c.m19535l(Integer.valueOf(((C2296Vb) obj2).f8320d), Integer.valueOf(((C2296Vb) obj).f8320d));
            case 20:
                ((C2243Rc) r42).getClass();
                return AbstractC12295c.m19535l(Boolean.valueOf(C2243Rc.m4402e((String) obj)), Boolean.valueOf(C2243Rc.m4402e((String) obj2)));
            case 21:
                int compare17 = ((C3070u) r42).compare(obj, obj2);
                return compare17 != 0 ? compare17 : AbstractC12295c.m19535l(Integer.valueOf(((C3068t) obj).f11053b), Integer.valueOf(((C3068t) obj2).f11053b));
            case 22:
                int compare18 = ((C2598ra) r42).compare(obj, obj2);
                if (compare18 != 0) {
                    return compare18;
                }
                String str5 = ((C3444s1) obj).f12439b;
                Locale locale = Locale.ROOT;
                String lowerCase = str5.toLowerCase(locale);
                AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                String lowerCase2 = ((C3444s1) obj2).f12439b.toLowerCase(locale);
                AbstractC5444k.m9027g(lowerCase2, "toLowerCase(...)");
                return AbstractC12295c.m19535l(lowerCase, lowerCase2);
            case 23:
                int compare19 = ((C5367k2) r42).compare(obj, obj2);
                return compare19 != 0 ? compare19 : AbstractC12295c.m19535l(((C5359i2) obj).f21755a, ((C5359i2) obj2).f21755a);
            case 24:
                int compare20 = ((C5984g) r42).compare(obj, obj2);
                return compare20 != 0 ? compare20 : AbstractC12295c.m19535l((Comparable) ((Map.Entry) obj).getKey(), (Comparable) ((Map.Entry) obj2).getKey());
            case 25:
                int compare21 = ((C5984g) r42).compare(obj, obj2);
                return compare21 != 0 ? compare21 : AbstractC12295c.m19535l((Comparable) ((Map.Entry) obj).getKey(), (Comparable) ((Map.Entry) obj2).getKey());
            case 26:
                return ((C0562c) r42).compare(((C8184o3) obj).f34927c, ((C8184o3) obj2).f34927c);
            case 27:
                InterfaceC5042c interfaceC5042c = (InterfaceC5042c) r42;
                return AbstractC12295c.m19535l((Comparable) interfaceC5042c.mo350c(obj2), (Comparable) interfaceC5042c.mo350c(obj));
            case 28:
                C7911L6 c7911l6 = (C7911L6) r42;
                return AbstractC12295c.m19535l((Comparable) c7911l6.mo350c(obj2), (Comparable) c7911l6.mo350c(obj));
            default:
                int compare22 = ((C2188Nc) r42).compare(obj, obj2);
                if (compare22 != 0) {
                    return compare22;
                }
                C12263z1 c12263z1 = C12263z1.f51811a;
                String str6 = ((C7994U7) obj).f33519a;
                AbstractC5444k.m9028h(str6, "provider");
                Locale locale2 = Locale.ROOT;
                String lowerCase3 = str6.toLowerCase(locale2);
                AbstractC5444k.m9027g(lowerCase3, "toLowerCase(...)");
                List list = C12263z1.f51825o;
                int indexOf3 = list.indexOf(lowerCase3);
                if (indexOf3 < 0) {
                    indexOf3 = Integer.MAX_VALUE;
                }
                Integer valueOf5 = Integer.valueOf(indexOf3);
                String str7 = ((C7994U7) obj2).f33519a;
                AbstractC5444k.m9028h(str7, "provider");
                String lowerCase4 = str7.toLowerCase(locale2);
                AbstractC5444k.m9027g(lowerCase4, "toLowerCase(...)");
                int indexOf4 = list.indexOf(lowerCase4);
                return AbstractC12295c.m19535l(valueOf5, Integer.valueOf(indexOf4 >= 0 ? indexOf4 : Integer.MAX_VALUE));
        }
    }

    public C1554K(Comparator comparator) {
        this.f5454m = 0;
        this.f5455n = comparator;
    }
}
