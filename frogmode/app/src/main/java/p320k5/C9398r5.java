package p320k5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.C7643J;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7641I;
import p349o.AbstractC10303E;

/* renamed from: k5.r5 */
/* loaded from: classes3.dex */
public final class C9398r5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Object f39658q;

    /* renamed from: r */
    public Object f39659r;

    /* renamed from: s */
    public Object f39660s;

    /* renamed from: t */
    public Object f39661t;

    /* renamed from: u */
    public Collection f39662u;

    /* renamed from: v */
    public Iterator f39663v;

    /* renamed from: w */
    public int f39664w;

    /* renamed from: x */
    public /* synthetic */ Object f39665x;

    /* renamed from: y */
    public final /* synthetic */ EnumC9062H4 f39666y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9398r5(EnumC9062H4 enumC9062H4, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f39666y = enumC9062H4;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9398r5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9398r5 c9398r5 = new C9398r5(this.f39666y, interfaceC2717d);
        c9398r5.f39665x = obj;
        return c9398r5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x02ce, code lost:
    
        if (r1 == r2) goto L92;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x027f A[LOOP:4: B:81:0x0279->B:83:0x027f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0152  */
    /* JADX WARN: Type inference failed for: r12v14, types: [h7.I] */
    /* JADX WARN: Type inference failed for: r17v0, types: [K6.d, h7.E, h7.z, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.Map] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x02ce -> B:9:0x02d1). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C7643J m13224e;
        Object m13329C;
        InterfaceC7631D interfaceC7631D;
        InterfaceC7641I interfaceC7641I;
        String str;
        InterfaceC7641I interfaceC7641I2;
        Object mo13253A;
        InterfaceC7641I interfaceC7641I3;
        List list;
        InterfaceC7631D interfaceC7631D2;
        Object mo13253A2;
        List list2;
        List list3;
        Object mo13253A3;
        List list4;
        List list5;
        List list6;
        InterfaceC7631D interfaceC7631D3;
        List list7;
        List list8;
        int size;
        int i8;
        Iterator it;
        Iterator it2;
        List list9;
        List list10;
        List list11;
        Collection collection;
        List list12;
        List list13;
        int i9;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i10 = this.f39664w;
        Object obj2 = null;
        EnumC9062H4 enumC9062H4 = this.f39666y;
        if (i10 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D4 = (InterfaceC7631D) this.f39665x;
            EnumC9062H4 enumC9062H42 = EnumC9062H4.f37939t;
            if (enumC9062H4 != enumC9062H42 && enumC9062H4 != EnumC9062H4.f37940u) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            String str2 = enumC9062H4 == enumC9062H42 ? "movie" : "tv";
            C7643J m13224e2 = AbstractC7635F.m13224e(interfaceC7631D4, null, null, new C9353m5(enumC9062H4, str2, null), 3);
            m13224e = AbstractC7635F.m13224e(interfaceC7631D4, null, null, new C9371o5(enumC9062H4, null), 3);
            C7643J m13224e3 = AbstractC7635F.m13224e(interfaceC7631D4, null, null, new C9362n5(enumC9062H4, str2, null), 3);
            C7643J m13224e4 = AbstractC7635F.m13224e(interfaceC7631D4, null, null, new C9389q5(enumC9062H4, str2, null), 3);
            this.f39665x = interfaceC7631D4;
            this.f39658q = str2;
            this.f39659r = m13224e;
            this.f39660s = m13224e3;
            this.f39661t = m13224e4;
            this.f39664w = 1;
            m13329C = m13224e2.m13329C(this);
            if (m13329C != enumC2975a) {
                interfaceC7631D = interfaceC7631D4;
                interfaceC7641I = m13224e4;
                str = str2;
                interfaceC7641I2 = m13224e3;
            }
            return enumC2975a;
        }
        if (i10 == 1) {
            interfaceC7641I = (InterfaceC7641I) this.f39661t;
            interfaceC7641I2 = (InterfaceC7641I) this.f39660s;
            ?? r12 = (InterfaceC7641I) this.f39659r;
            String str3 = (String) this.f39658q;
            InterfaceC7631D interfaceC7631D5 = (InterfaceC7631D) this.f39665x;
            AbstractC4759u.m7881Y(obj);
            interfaceC7631D = interfaceC7631D5;
            str = str3;
            m13224e = r12;
            m13329C = obj;
        } else {
            if (i10 == 2) {
                list = (List) this.f39661t;
                InterfaceC7641I interfaceC7641I4 = (InterfaceC7641I) this.f39660s;
                interfaceC7641I2 = (InterfaceC7641I) this.f39659r;
                String str4 = (String) this.f39658q;
                interfaceC7631D2 = (InterfaceC7631D) this.f39665x;
                AbstractC4759u.m7881Y(obj);
                str = str4;
                interfaceC7641I3 = interfaceC7641I4;
                mo13253A = obj;
                List list14 = (List) mo13253A;
                this.f39665x = interfaceC7631D2;
                this.f39658q = str;
                this.f39659r = interfaceC7641I3;
                this.f39660s = list;
                this.f39661t = list14;
                this.f39664w = 3;
                mo13253A2 = interfaceC7641I2.mo13253A(this);
                if (mo13253A2 != enumC2975a) {
                    list2 = list;
                    list3 = list14;
                    List list15 = (List) mo13253A2;
                    this.f39665x = interfaceC7631D2;
                    this.f39658q = str;
                    this.f39659r = list2;
                    this.f39660s = list3;
                    this.f39661t = list15;
                    this.f39664w = 4;
                    mo13253A3 = interfaceC7641I3.mo13253A(this);
                    if (mo13253A3 != enumC2975a) {
                    }
                }
                return enumC2975a;
            }
            if (i10 == 3) {
                list3 = (List) this.f39661t;
                list2 = (List) this.f39660s;
                InterfaceC7641I interfaceC7641I5 = (InterfaceC7641I) this.f39659r;
                String str5 = (String) this.f39658q;
                interfaceC7631D2 = (InterfaceC7631D) this.f39665x;
                AbstractC4759u.m7881Y(obj);
                str = str5;
                interfaceC7641I3 = interfaceC7641I5;
                mo13253A2 = obj;
                List list152 = (List) mo13253A2;
                this.f39665x = interfaceC7631D2;
                this.f39658q = str;
                this.f39659r = list2;
                this.f39660s = list3;
                this.f39661t = list152;
                this.f39664w = 4;
                mo13253A3 = interfaceC7641I3.mo13253A(this);
                if (mo13253A3 != enumC2975a) {
                    List list16 = list2;
                    list4 = list3;
                    list5 = list152;
                    list6 = list16;
                    interfaceC7631D3 = interfaceC7631D2;
                    list7 = (List) mo13253A3;
                    list8 = list6;
                    if (!list8.isEmpty()) {
                    }
                    ArrayList m2317c1 = AbstractC1147p.m2317c1(AbstractC1147p.m2317c1(AbstractC1147p.m2317c1(list8, list4), list5), list7);
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList = new ArrayList();
                    size = m2317c1.size();
                    i8 = 0;
                    while (i8 < size) {
                    }
                    ?? r17 = obj2;
                    C9443w5 c9443w5 = C9443w5.f39873a;
                    AbstractC5444k.m9028h(enumC9062H4, "mode");
                    if (enumC9062H4 != EnumC9062H4.f37939t) {
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    while (r4.hasNext()) {
                    }
                    ArrayList arrayList2 = arrayList;
                    List list17 = list5;
                    List m2332r1 = AbstractC1147p.m2332r1(linkedHashMap.keySet());
                    ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(m2332r1, 10));
                    it = m2332r1.iterator();
                    while (it.hasNext()) {
                    }
                    ArrayList arrayList4 = new ArrayList();
                    it2 = arrayList3.iterator();
                    List list18 = list6;
                    list9 = list7;
                    list10 = list18;
                    list11 = list17;
                    collection = arrayList4;
                    list12 = arrayList2;
                    if (!it2.hasNext()) {
                    }
                }
                return enumC2975a;
            }
            if (i10 == 4) {
                list5 = (List) this.f39661t;
                List list19 = (List) this.f39660s;
                List list20 = (List) this.f39659r;
                String str6 = (String) this.f39658q;
                interfaceC7631D3 = (InterfaceC7631D) this.f39665x;
                AbstractC4759u.m7881Y(obj);
                str = str6;
                list6 = list20;
                list4 = list19;
                mo13253A3 = obj;
                list7 = (List) mo13253A3;
                list8 = list6;
                if (!list8.isEmpty() && list4.isEmpty() && list5.isEmpty() && list7.isEmpty()) {
                    throw new IllegalStateException("Movie/TV catalogue is unavailable");
                }
                ArrayList m2317c12 = AbstractC1147p.m2317c1(AbstractC1147p.m2317c1(AbstractC1147p.m2317c1(list8, list4), list5), list7);
                HashSet hashSet2 = new HashSet();
                ArrayList arrayList5 = new ArrayList();
                size = m2317c12.size();
                i8 = 0;
                while (i8 < size) {
                    Object obj3 = m2317c12.get(i8);
                    i8++;
                    Object obj4 = obj2;
                    if (AbstractC10303E.m16444H(((C9132P2) obj3).f38350a, hashSet2)) {
                        arrayList5.add(obj3);
                    }
                    obj2 = obj4;
                }
                ?? r172 = obj2;
                C9443w5 c9443w52 = C9443w5.f39873a;
                AbstractC5444k.m9028h(enumC9062H4, "mode");
                ?? r42 = enumC9062H4 != EnumC9062H4.f37939t ? C9443w5.f39883k : C9443w5.f39884l;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : r42.entrySet()) {
                    String str7 = (String) entry.getValue();
                    if (arrayList5.isEmpty()) {
                        list13 = list5;
                        i9 = 0;
                    } else {
                        int size2 = arrayList5.size();
                        list13 = list5;
                        int i11 = 0;
                        i9 = 0;
                        while (i11 < size2) {
                            Object obj5 = arrayList5.get(i11);
                            i11++;
                            ArrayList arrayList6 = arrayList5;
                            if (AbstractC9202X1.m15360a(str7, (C9132P2) obj5) && (i9 = i9 + 1) < 0) {
                                AbstractC1148q.m2352o0();
                                throw r172;
                            }
                            arrayList5 = arrayList6;
                        }
                    }
                    ArrayList arrayList7 = arrayList5;
                    if (i9 < 6) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                    list5 = list13;
                    arrayList5 = arrayList7;
                }
                ArrayList arrayList22 = arrayList5;
                List list172 = list5;
                List m2332r12 = AbstractC1147p.m2332r1(linkedHashMap2.keySet());
                ArrayList arrayList32 = new ArrayList(AbstractC1149r.m2354q0(m2332r12, 10));
                it = m2332r12.iterator();
                while (it.hasNext()) {
                    arrayList32.add(AbstractC7635F.m13224e(interfaceC7631D3, r172, r172, new C9380p5(enumC9062H4, str, ((Number) it.next()).intValue(), r172), 3));
                }
                ArrayList arrayList42 = new ArrayList();
                it2 = arrayList32.iterator();
                List list182 = list6;
                list9 = list7;
                list10 = list182;
                list11 = list172;
                collection = arrayList42;
                list12 = arrayList22;
                if (!it2.hasNext()) {
                }
            } else {
                if (i10 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it2 = this.f39663v;
                collection = this.f39662u;
                list12 = (List) this.f39661t;
                List list21 = (List) this.f39660s;
                List list22 = (List) this.f39659r;
                List list23 = (List) this.f39658q;
                List list24 = (List) this.f39665x;
                AbstractC4759u.m7881Y(obj);
                list9 = list21;
                list10 = list24;
                list11 = list22;
                list4 = list23;
                Object mo13253A4 = obj;
                AbstractC1154w.m2361v0(collection, (Iterable) mo13253A4);
                if (!it2.hasNext()) {
                    ArrayList m2317c13 = AbstractC1147p.m2317c1(list12, (List) collection);
                    HashSet hashSet3 = new HashSet();
                    ArrayList arrayList8 = new ArrayList();
                    int size3 = m2317c13.size();
                    int i12 = 0;
                    while (i12 < size3) {
                        Object obj6 = m2317c13.get(i12);
                        i12++;
                        if (AbstractC10303E.m16444H(((C9132P2) obj6).f38350a, hashSet3)) {
                            arrayList8.add(obj6);
                        }
                    }
                    return new C9199W7(list10, list4, list11, list9, arrayList8);
                }
                InterfaceC7641I interfaceC7641I6 = (InterfaceC7641I) it2.next();
                this.f39665x = list10;
                this.f39658q = list4;
                this.f39659r = list11;
                this.f39660s = list9;
                this.f39661t = list12;
                this.f39662u = collection;
                this.f39663v = it2;
                this.f39664w = 5;
                mo13253A4 = interfaceC7641I6.mo13253A(this);
            }
        }
        List list25 = (List) m13329C;
        this.f39665x = interfaceC7631D;
        this.f39658q = str;
        this.f39659r = interfaceC7641I2;
        this.f39660s = interfaceC7641I;
        this.f39661t = list25;
        this.f39664w = 2;
        mo13253A = m13224e.mo13253A(this);
        if (mo13253A != enumC2975a) {
            interfaceC7641I3 = interfaceC7641I;
            list = list25;
            interfaceC7631D2 = interfaceC7631D;
            List list142 = (List) mo13253A;
            this.f39665x = interfaceC7631D2;
            this.f39658q = str;
            this.f39659r = interfaceC7641I3;
            this.f39660s = list;
            this.f39661t = list142;
            this.f39664w = 3;
            mo13253A2 = interfaceC7641I2.mo13253A(this);
            if (mo13253A2 != enumC2975a) {
            }
        }
        return enumC2975a;
    }
}
