package p320k5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1157z;
import p091K4.C2620t4;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p304j$.time.LocalDate;
import p304j$.util.concurrent.ConcurrentHashMap;
import p449z7.C12470D;

/* renamed from: k5.q3 */
/* loaded from: classes3.dex */
public final class C9387q3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f39617q;

    /* renamed from: r */
    public final /* synthetic */ List f39618r;

    /* renamed from: s */
    public final /* synthetic */ LocalDate f39619s;

    /* renamed from: t */
    public final /* synthetic */ C12470D f39620t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9387q3(List list, LocalDate localDate, C12470D c12470d, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f39618r = list;
        this.f39619s = localDate;
        this.f39620t = c12470d;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9387q3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9387q3(this.f39618r, this.f39619s, this.f39620t, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0184, code lost:
    
        if (p320k5.C9396r3.m15626e((java.lang.String) r12.get(1), (java.util.Set) r8.get(1)) == false) goto L67;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m13230k;
        LinkedHashMap linkedHashMap;
        int i8;
        String str;
        C9150R3 m15282a;
        Object m7903z;
        Object next;
        int i9 = 1;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i10 = this.f39617q;
        List list = this.f39618r;
        if (i10 == 0) {
            AbstractC4759u.m7881Y(obj);
            ConcurrentHashMap concurrentHashMap = C9396r3.f39652a;
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String m15625d = C9396r3.m15625d((C9150R3) it.next());
                if (m15625d != null) {
                    arrayList.add(m15625d);
                }
            }
            List m2295G0 = AbstractC1147p.m2295G0(arrayList);
            if (m2295G0.isEmpty()) {
                ConcurrentHashMap concurrentHashMap2 = C9396r3.f39652a;
                return C9396r3.m15623b(list);
            }
            long currentTimeMillis = System.currentTimeMillis();
            Set entrySet = C9396r3.f39652a.entrySet();
            AbstractC5444k.m9027g(entrySet, "<get-entries>(...)");
            AbstractC1154w.m2365z0(entrySet, new C2620t4(15, currentTimeMillis));
            C9378p3 c9378p3 = new C9378p3(m2295G0, this.f39619s, currentTimeMillis, this.f39620t, null);
            this.f39617q = 1;
            m13230k = AbstractC7635F.m13230k(c9378p3, this);
            if (m13230k == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            m13230k = obj;
        }
        List list2 = (List) m13230k;
        ConcurrentHashMap concurrentHashMap3 = C9396r3.f39652a;
        AbstractC5444k.m9028h(list2, "fixtures");
        List list3 = list;
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(list3, 10));
        Iterator it2 = list3.iterator();
        while (true) {
            boolean hasNext = it2.hasNext();
            ConcurrentHashMap concurrentHashMap4 = C9396r3.f39652a;
            String str2 = ":";
            if (!hasNext) {
                List list4 = list2;
                int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(list4, 10));
                if (m2224c0 < 16) {
                    m2224c0 = 16;
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(m2224c0);
                for (Object obj2 : list4) {
                    C9331k3 c9331k3 = (C9331k3) obj2;
                    StringBuilder m518s = AbstractC0203L.m518s(c9331k3.f39309b, ":");
                    m518s.append(c9331k3.f39308a);
                    linkedHashMap2.put(m518s.toString(), obj2);
                }
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList2.size();
                int i11 = 0;
                while (i11 < size) {
                    Object obj3 = arrayList2.get(i11);
                    i11++;
                    if (!AbstractC7049p.m12354c1(((C9150R3) obj3).f38462l)) {
                        arrayList3.add(obj3);
                    }
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                int size2 = arrayList3.size();
                int i12 = 0;
                while (i12 < size2) {
                    Object obj4 = arrayList3.get(i12);
                    i12++;
                    C9150R3 c9150r3 = (C9150R3) obj4;
                    C0911j c0911j = new C0911j(c9150r3.f38463m, c9150r3.f38451a);
                    Object obj5 = linkedHashMap3.get(c0911j);
                    if (obj5 == null) {
                        obj5 = new ArrayList();
                        linkedHashMap3.put(c0911j, obj5);
                    }
                    ((List) obj5).add(obj4);
                }
                ArrayList arrayList4 = new ArrayList();
                int size3 = arrayList2.size();
                int i13 = 0;
                while (i13 < size3) {
                    Object obj6 = arrayList2.get(i13);
                    i13++;
                    C9150R3 c9150r32 = (C9150R3) obj6;
                    if (AbstractC7049p.m12354c1(c9150r32.f38462l)) {
                        Iterable iterable = (List) linkedHashMap3.get(new C0911j(c9150r32.f38463m, c9150r32.f38451a));
                        if (iterable == null) {
                            iterable = C1157z.f3959m;
                        }
                        Iterable<C9150R3> iterable2 = iterable;
                        if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                            for (C9150R3 c9150r33 : iterable2) {
                                if (!c9150r33.f38454d.equals(c9150r32.f38454d)) {
                                    ArrayList m15285d = c9150r33.m15285d();
                                    if (!m15285d.isEmpty()) {
                                        int size4 = m15285d.size();
                                        int i14 = 0;
                                        while (i14 < size4) {
                                            Object obj7 = m15285d.get(i14);
                                            i14++;
                                            C9159S3 c9159s3 = (C9159S3) obj7;
                                            ArrayList m15285d2 = c9150r32.m15285d();
                                            if (m15285d2.isEmpty()) {
                                                linkedHashMap = linkedHashMap3;
                                            } else {
                                                int size5 = m15285d2.size();
                                                linkedHashMap = linkedHashMap3;
                                                int i15 = 0;
                                                while (i15 < size5) {
                                                    Object obj8 = m15285d2.get(i15);
                                                    i15++;
                                                    int i16 = size5;
                                                    String str3 = ((C9159S3) obj8).f38505a;
                                                    ArrayList arrayList5 = m15285d2;
                                                    if (AbstractC5444k.m9023c(str3, c9159s3.f38505a)) {
                                                        C9331k3 c9331k32 = (C9331k3) linkedHashMap2.get(c9150r33.f38462l);
                                                        if (c9331k32 != null) {
                                                            ArrayList m15627f = C9396r3.m15627f(c9150r32.f38452b);
                                                            if (m15627f.size() == 2) {
                                                                String str4 = (String) m15627f.get(0);
                                                                ArrayList arrayList6 = c9331k32.f39312e;
                                                                if (C9396r3.m15626e(str4, (Set) arrayList6.get(0))) {
                                                                    i8 = 1;
                                                                    if (C9396r3.m15626e((String) m15627f.get(1), (Set) arrayList6.get(1))) {
                                                                        break;
                                                                    }
                                                                } else {
                                                                    i8 = 1;
                                                                }
                                                                if (C9396r3.m15626e((String) m15627f.get(i8), (Set) arrayList6.get(0)) && C9396r3.m15626e((String) m15627f.get(0), (Set) arrayList6.get(i8))) {
                                                                    break;
                                                                }
                                                                linkedHashMap3 = linkedHashMap;
                                                            }
                                                        }
                                                        linkedHashMap3 = linkedHashMap;
                                                    } else {
                                                        m15285d2 = arrayList5;
                                                        size5 = i16;
                                                    }
                                                }
                                            }
                                            linkedHashMap3 = linkedHashMap;
                                        }
                                    }
                                }
                                linkedHashMap = linkedHashMap3;
                                linkedHashMap3 = linkedHashMap;
                            }
                        }
                    }
                    linkedHashMap = linkedHashMap3;
                    arrayList4.add(obj6);
                    linkedHashMap3 = linkedHashMap;
                }
                return C9396r3.m15623b(arrayList4);
            }
            C9150R3 c9150r34 = (C9150R3) it2.next();
            String m15625d2 = C9396r3.m15625d(c9150r34);
            if (m15625d2 != null) {
                if (c9150r34.f38460j == EnumC9351m3.f39396p) {
                    str = m15625d2;
                    m15282a = c9150r34;
                } else {
                    str = m15625d2;
                    m15282a = C9150R3.m15282a(c9150r34, null, null, null, null, null, "", "", 4351);
                }
                ArrayList m15627f2 = C9396r3.m15627f(c9150r34.f38452b);
                if (m15627f2.size() == 2) {
                    if (!m15627f2.isEmpty()) {
                        int size6 = m15627f2.size();
                        int i17 = 0;
                        while (true) {
                            if (i17 < size6) {
                                Object obj9 = m15627f2.get(i17);
                                i17 += i9;
                                if (AbstractC7049p.m12354c1((String) obj9)) {
                                    break;
                                }
                            }
                        }
                    }
                    try {
                        C9352m4 c9352m4 = C9352m4.f39410a;
                        LocalDate localDate = c9150r34.f38458h;
                        if (localDate == null) {
                            localDate = LocalDate.now();
                        }
                        AbstractC5444k.m9025e(localDate);
                        m7903z = Long.valueOf(C9352m4.m15566o(c9150r34, localDate));
                    } catch (Throwable th) {
                        m7903z = AbstractC4759u.m7903z(th);
                    }
                    if (m7903z instanceof C0913l) {
                        m7903z = null;
                    }
                    Long l8 = (Long) m7903z;
                    if (l8 != null) {
                        long longValue = l8.longValue();
                        ArrayList arrayList7 = new ArrayList();
                        for (Object obj10 : list2) {
                            C9331k3 c9331k33 = (C9331k3) obj10;
                            String str5 = str2;
                            if (AbstractC5444k.m9023c(c9331k33.f39309b, str) && Math.abs(c9331k33.f39310c - longValue) < 93600) {
                                String str6 = (String) m15627f2.get(0);
                                ArrayList arrayList8 = c9331k33.f39312e;
                                int i18 = C9396r3.m15626e(str6, (Set) arrayList8.get(0)) ? 1 : 1;
                                if (C9396r3.m15626e((String) m15627f2.get(i18), (Set) arrayList8.get(0))) {
                                    if (!C9396r3.m15626e((String) m15627f2.get(0), (Set) arrayList8.get(1))) {
                                    }
                                    arrayList7.add(obj10);
                                }
                            }
                            str2 = str5;
                        }
                        String str7 = str2;
                        Iterator it3 = arrayList7.iterator();
                        if (it3.hasNext()) {
                            next = it3.next();
                            if (it3.hasNext()) {
                                long abs = Math.abs(((C9331k3) next).f39310c - longValue);
                                do {
                                    Object next2 = it3.next();
                                    long abs2 = Math.abs(((C9331k3) next2).f39310c - longValue);
                                    if (abs > abs2) {
                                        next = next2;
                                        abs = abs2;
                                    }
                                } while (it3.hasNext());
                            }
                        } else {
                            next = null;
                        }
                        C9331k3 c9331k34 = (C9331k3) next;
                        if (c9331k34 != null) {
                            Long valueOf = Long.valueOf(c9331k34.f39310c);
                            EnumC9351m3 enumC9351m3 = c9331k34.f39311d;
                            int ordinal = enumC9351m3.ordinal();
                            String str8 = c9331k34.f39313f;
                            if (ordinal != 0) {
                                if (ordinal == 1) {
                                    str8 = "Not started";
                                } else if (ordinal == 2) {
                                    str8 = "Delayed";
                                } else if (ordinal == 3) {
                                    str8 = "Finished";
                                } else {
                                    if (ordinal != 4) {
                                        throw new C0907f();
                                    }
                                    if (AbstractC7049p.m12354c1(str8)) {
                                        str8 = "Postponed";
                                    }
                                }
                            } else if (AbstractC7049p.m12354c1(str8)) {
                                str8 = "Live";
                            }
                            String str9 = str8;
                            StringBuilder m518s2 = AbstractC0203L.m518s(str, str7);
                            m518s2.append(c9331k34.f39308a);
                            c9150r34 = C9150R3.m15282a(c9150r34, null, null, null, valueOf, enumC9351m3, str9, m518s2.toString(), 4351);
                        }
                    }
                }
                c9150r34 = m15282a;
            }
            arrayList2.add(c9150r34);
            i9 = 1;
        }
    }
}
