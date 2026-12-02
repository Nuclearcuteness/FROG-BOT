package p320k5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p005A4.AbstractC0165m;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p059G6.C1329g;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p125O4.AbstractC3369d0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p259d7.AbstractC6904o;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p293h7.InterfaceC7631D;
import p300i5.C7903K8;
import p304j$.util.Map;
import p317k2.C8991t;

/* renamed from: k5.Z3 */
/* loaded from: classes3.dex */
public final class C9222Z3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ List f38869q;

    /* renamed from: r */
    public final /* synthetic */ List f38870r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9222Z3(List list, List list2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f38869q = list;
        this.f38870r = list2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9222Z3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9222Z3(this.f38869q, this.f38870r, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:232:0x0428, code lost:
    
        if (r6 == null) goto L172;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        int i8;
        Object obj2;
        int i9;
        Object obj3;
        String str;
        Object obj4;
        String str2;
        ArrayList arrayList;
        Object obj5;
        Object obj6;
        String str3;
        String str4;
        String str5;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C9352m4 c9352m4 = C9352m4.f39410a;
        List list = this.f38869q;
        AbstractC5444k.m9028h(list, "rows");
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj7 : list) {
            if (AbstractC5444k.m9023c(((C9177U3) obj7).f38607g.f38676b, "famelack")) {
                arrayList2.add(obj7);
            } else {
                arrayList3.add(obj7);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it = arrayList3.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            C9352m4 c9352m42 = C9352m4.f39410a;
            if (!hasNext) {
                break;
            }
            Object next = it.next();
            if (!C9352m4.m15555J(((C9177U3) next).f38607g.f38676b)) {
                arrayList4.add(next);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        int size = arrayList4.size();
        boolean z8 = false;
        int i10 = 0;
        while (i10 < size) {
            Object obj8 = arrayList4.get(i10);
            i10++;
            if (!AbstractC7049p.m12354c1(((C9177U3) obj8).f38606f)) {
                arrayList5.add(obj8);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size2 = arrayList5.size();
        int i11 = 0;
        while (i11 < size2) {
            Object obj9 = arrayList5.get(i11);
            i11++;
            String m15568q = C9352m4.m15568q((C9177U3) obj9);
            Object obj10 = linkedHashMap.get(m15568q);
            if (obj10 == null) {
                obj10 = AbstractC5147m.m8453x(m15568q, linkedHashMap);
            }
            ((List) obj10).add(obj9);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        int size3 = arrayList3.size();
        int i12 = 0;
        while (i12 < size3) {
            Object obj11 = arrayList3.get(i12);
            i12++;
            C9177U3 c9177u3 = (C9177U3) obj11;
            if (C9352m4.m15555J(c9177u3.f38607g.f38676b)) {
                Iterable iterable = (List) linkedHashMap.get(C9352m4.m15568q(c9177u3));
                if (iterable == null) {
                    iterable = C1157z.f3959m;
                }
                Iterable iterable2 = iterable;
                ArrayList arrayList6 = new ArrayList(AbstractC1149r.m2354q0(iterable2, 10));
                Iterator it2 = iterable2.iterator();
                while (it2.hasNext()) {
                    arrayList6.add(C9352m4.m15557c(((C9177U3) it2.next()).f38602b));
                }
                str5 = (String) AbstractC1147p.m2322h1(AbstractC1147p.m2295G0(arrayList6));
                if (str5 == null) {
                    str5 = AbstractC5147m.m8427F("public-iptv|", C9352m4.m15568q(c9177u3));
                }
            } else {
                str5 = C9352m4.m15557c(c9177u3.f38602b);
            }
            Object obj12 = linkedHashMap2.get(str5);
            if (obj12 == null) {
                obj12 = AbstractC5147m.m8453x(str5, linkedHashMap2);
            }
            ((List) obj12).add(obj11);
        }
        if (!arrayList2.isEmpty()) {
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                String str6 = (String) entry.getKey();
                for (C9177U3 c9177u32 : (List) entry.getValue()) {
                    if (!AbstractC5444k.m9023c(c9177u32.f38607g.f38682h, "catalog")) {
                        C0911j c0911j = new C0911j(c9177u32.f38605e, c9177u32.f38607g.f38678d);
                        String str7 = (String) Map.EL.putIfAbsent(linkedHashMap3, c0911j, str6);
                        if (str7 != null && !str7.equals(str6)) {
                            linkedHashMap3.put(c0911j, "");
                        }
                    }
                }
            }
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            int size4 = arrayList2.size();
            int i13 = 0;
            while (i13 < size4) {
                Object obj13 = arrayList2.get(i13);
                i13++;
                String str8 = ((C9177U3) obj13).f38601a;
                Object obj14 = linkedHashMap4.get(str8);
                if (obj14 == null) {
                    obj14 = AbstractC5147m.m8453x(str8, linkedHashMap4);
                }
                ((List) obj14).add(obj13);
            }
            for (Map.Entry entry2 : linkedHashMap4.entrySet()) {
                String str9 = (String) entry2.getKey();
                List<C9177U3> list2 = (List) entry2.getValue();
                ArrayList arrayList7 = new ArrayList();
                for (C9177U3 c9177u33 : list2) {
                    String str10 = (String) linkedHashMap3.get(new C0911j(c9177u33.f38605e, c9177u33.f38607g.f38678d));
                    if (str10 != null) {
                        arrayList7.add(str10);
                    }
                }
                ArrayList arrayList8 = new ArrayList();
                int size5 = arrayList7.size();
                int i14 = 0;
                while (i14 < size5) {
                    Object obj15 = arrayList7.get(i14);
                    i14++;
                    if (((String) obj15).length() > 0) {
                        arrayList8.add(obj15);
                    }
                }
                String str11 = (String) AbstractC1147p.m2322h1(AbstractC1147p.m2295G0(arrayList8));
                if (str11 == null) {
                    str11 = AbstractC5147m.m8427F("famelack|", str9);
                }
                Object obj16 = linkedHashMap2.get(str11);
                if (obj16 == null) {
                    obj16 = AbstractC5147m.m8453x(str11, linkedHashMap2);
                }
                ((List) obj16).addAll(list2);
            }
        }
        ArrayList arrayList9 = new ArrayList(linkedHashMap2.size());
        Iterator it3 = linkedHashMap2.entrySet().iterator();
        while (it3.hasNext()) {
            Map.Entry entry3 = (Map.Entry) it3.next();
            String str12 = (String) entry3.getKey();
            List list3 = (List) entry3.getValue();
            List list4 = list3;
            Iterator it4 = list4.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    i8 = 500000000;
                    obj2 = null;
                    break;
                }
                obj2 = it4.next();
                i8 = 500000000;
                if (AbstractC5444k.m9023c(((C9177U3) obj2).f38607g.f38682h, "catalog")) {
                    break;
                }
            }
            C9177U3 c9177u34 = (C9177U3) obj2;
            Iterator it5 = list4.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    i9 = 268435455;
                    obj3 = null;
                    break;
                }
                obj3 = it5.next();
                i9 = 268435455;
                if (!AbstractC7049p.m12354c1(((C9177U3) obj3).f38603c)) {
                    break;
                }
            }
            C9177U3 c9177u35 = (C9177U3) obj3;
            if (c9177u35 == null) {
                c9177u35 = c9177u34 == null ? (C9177U3) AbstractC1147p.m2299K0(list3) : c9177u34;
            }
            ArrayList arrayList10 = new ArrayList();
            for (Object obj17 : list4) {
                C9177U3 c9177u36 = (C9177U3) obj17;
                Iterator it6 = it3;
                if (AbstractC7056w.m12391I0(c9177u36.f38607g.f38678d, "https://", z8) && !AbstractC5444k.m9023c(c9177u36.f38607g.f38682h, "catalog")) {
                    arrayList10.add(obj17);
                }
                it3 = it6;
            }
            Iterator it7 = it3;
            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
            int size6 = arrayList10.size();
            int i15 = 0;
            while (i15 < size6) {
                Object obj18 = arrayList10.get(i15);
                i15++;
                String str13 = ((C9177U3) obj18).f38607g.f38678d;
                Object obj19 = linkedHashMap5.get(str13);
                if (obj19 == null) {
                    obj19 = AbstractC5147m.m8453x(str13, linkedHashMap5);
                }
                ((List) obj19).add(obj18);
            }
            Collection values = linkedHashMap5.values();
            int i16 = 10;
            ArrayList arrayList11 = new ArrayList(AbstractC1149r.m2354q0(values, 10));
            Iterator it8 = values.iterator();
            while (it8.hasNext()) {
                List list5 = (List) it8.next();
                List<C9177U3> list6 = list5;
                ArrayList arrayList12 = new ArrayList(AbstractC1149r.m2354q0(list6, i16));
                for (C9177U3 c9177u37 : list6) {
                    String str14 = c9177u37.f38608h;
                    if (AbstractC7049p.m12354c1(str14)) {
                        str14 = c9177u37.f38607g.f38684j;
                    }
                    AbstractC0165m.m382E(str14, arrayList12);
                }
                ArrayList arrayList13 = new ArrayList();
                int size7 = arrayList12.size();
                int i17 = 0;
                while (i17 < size7) {
                    Iterator it9 = it8;
                    Object obj20 = arrayList12.get(i17);
                    i17++;
                    if (((String) obj20).length() > 0) {
                        arrayList13.add(obj20);
                    }
                    it8 = it9;
                }
                Iterator it10 = it8;
                List m2295G0 = AbstractC1147p.m2295G0(arrayList13);
                if (!m2295G0.isEmpty()) {
                    List list7 = m2295G0;
                    if (!(list7 instanceof Collection) || !list7.isEmpty()) {
                        Iterator it11 = list7.iterator();
                        while (it11.hasNext()) {
                            if (!AbstractC3369d0.m6022e((String) it11.next())) {
                            }
                        }
                    }
                    str3 = "en";
                    str4 = str3;
                    arrayList11.add(C9186V3.m15327a(((C9177U3) AbstractC1147p.m2299K0(list5)).f38607g, null, null, null, str4, 511));
                    it8 = it10;
                    i16 = 10;
                }
                str3 = (String) AbstractC1147p.m2322h1(m2295G0);
                if (str3 == null) {
                    str4 = "";
                    arrayList11.add(C9186V3.m15327a(((C9177U3) AbstractC1147p.m2299K0(list5)).f38607g, null, null, null, str4, 511));
                    it8 = it10;
                    i16 = 10;
                }
                str4 = str3;
                arrayList11.add(C9186V3.m15327a(((C9177U3) AbstractC1147p.m2299K0(list5)).f38607g, null, null, null, str4, 511));
                it8 = it10;
                i16 = 10;
            }
            if (c9177u34 == null || (str = c9177u34.f38602b) == null) {
                str = c9177u35.f38602b;
            }
            if (c9177u34 != null && (str2 = c9177u34.f38605e) != null) {
                if (str2.equals("Worldwide")) {
                    str2 = null;
                }
            }
            ArrayList arrayList14 = new ArrayList(AbstractC1149r.m2354q0(list4, 10));
            Iterator it12 = list4.iterator();
            while (it12.hasNext()) {
                arrayList14.add(((C9177U3) it12.next()).f38605e);
            }
            int size8 = arrayList14.size();
            int i18 = 0;
            while (true) {
                if (i18 >= size8) {
                    obj4 = null;
                    break;
                }
                obj4 = arrayList14.get(i18);
                i18++;
                if (!AbstractC7049p.m12354c1((String) obj4)) {
                    break;
                }
            }
            str2 = (String) obj4;
            if (str2 == null) {
                str2 = "";
            }
            int hashCode = (str12.hashCode() & i9) + i8;
            String str15 = c9177u35.f38603c;
            ArrayList arrayList15 = new ArrayList(AbstractC1149r.m2354q0(list4, 10));
            Iterator it13 = list4.iterator();
            while (it13.hasNext()) {
                arrayList15.add(((C9177U3) it13.next()).f38604d);
            }
            int size9 = arrayList15.size();
            String str16 = str;
            int i19 = 0;
            while (true) {
                if (i19 >= size9) {
                    arrayList = arrayList11;
                    obj5 = null;
                    break;
                }
                obj5 = arrayList15.get(i19);
                i19++;
                arrayList = arrayList11;
                if (!AbstractC5444k.m9023c((String) obj5, "General")) {
                    break;
                }
                arrayList11 = arrayList;
            }
            String str17 = (String) obj5;
            String str18 = str17 != null ? str17 : "General";
            ArrayList arrayList16 = new ArrayList(AbstractC1149r.m2354q0(list4, 10));
            Iterator it14 = list4.iterator();
            while (it14.hasNext()) {
                arrayList16.add(((C9177U3) it14.next()).f38606f);
            }
            int size10 = arrayList16.size();
            int i20 = 0;
            while (true) {
                if (i20 >= size10) {
                    obj6 = null;
                    break;
                }
                Object obj21 = arrayList16.get(i20);
                i20++;
                if (!AbstractC7049p.m12354c1((String) obj21)) {
                    obj6 = obj21;
                    break;
                }
            }
            String str19 = (String) obj6;
            String str20 = str19 == null ? "" : str19;
            String m2306R0 = AbstractC1147p.m2306R0(list4, " ", null, null, 0, null, new C9124O3(2), 30);
            String m2306R02 = AbstractC1147p.m2306R0(list4, " ", null, null, 0, null, new C9124O3(3), 30);
            String str21 = str18;
            ArrayList arrayList17 = new ArrayList(AbstractC1149r.m2354q0(list4, 10));
            Iterator it15 = list4.iterator();
            while (it15.hasNext()) {
                arrayList17.add(((C9177U3) it15.next()).f38608h);
            }
            String str22 = str2;
            arrayList9.add(new C9142Q3(hashCode, str12, str16, str15, str21, str22, str20, arrayList, C9352m4.m15575z(AbstractC1147p.m2306R0(AbstractC1148q.m2345h0(str16, c9177u35.f38602b, m2306R0, str22, m2306R02, c9177u35.f38606f, AbstractC1147p.m2306R0(AbstractC1147p.m2295G0(arrayList17), " ", null, null, 0, null, null, 62)), " ", null, null, 0, null, null, 62)), AbstractC6904o.m12201D0(AbstractC6904o.m12205r0(AbstractC6904o.m12210w0(AbstractC6904o.m12205r0(AbstractC6904o.m12210w0(AbstractC1147p.m2292D0(list4), C9302h4.f39205t), new C9124O3(5)), new C9023D1(20)), C9312i4.f39236u)), null, AbstractC6904o.m12201D0(AbstractC6904o.m12210w0(AbstractC6904o.m12205r0(AbstractC1147p.m2292D0(list4), new C9124O3(4)), C9322j4.f39278t)), 1024));
            it3 = it7;
            z8 = false;
        }
        ArrayList arrayList18 = new ArrayList();
        int size11 = arrayList9.size();
        int i21 = 0;
        while (i21 < size11) {
            Object obj22 = arrayList9.get(i21);
            i21++;
            if (!((C9142Q3) obj22).f38414h.isEmpty()) {
                arrayList18.add(obj22);
            }
        }
        List<C9142Q3> m2324j1 = AbstractC1147p.m2324j1(arrayList18, new C7903K8(9, new C9392r(15)));
        C1329g c1329g = new C1329g();
        for (C9142Q3 c9142q3 : m2324j1) {
            Map.EL.putIfAbsent(c1329g, new Integer(c9142q3.f38407a), c9142q3);
        }
        for (C9142Q3 c9142q32 : m2324j1) {
            for (String str23 : c9142q32.f38418l) {
                C9352m4 c9352m43 = C9352m4.f39410a;
                Map.EL.putIfAbsent(c1329g, new Integer((("famelack|" + str23).hashCode() & 268435455) + 500000000), c9142q32);
            }
        }
        return new C9133P3(m2324j1, c1329g.m2804c(), new C8991t(m2324j1), this.f38870r);
    }
}
