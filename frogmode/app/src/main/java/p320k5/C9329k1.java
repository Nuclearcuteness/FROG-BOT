package p320k5;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p293h7.C7643J;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7641I;
import p349o.AbstractC10303E;

/* renamed from: k5.k1 */
/* loaded from: classes3.dex */
public final class C9329k1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Object f39299q;

    /* renamed from: r */
    public Object f39300r;

    /* renamed from: s */
    public int f39301s;

    /* renamed from: t */
    public /* synthetic */ Object f39302t;

    /* renamed from: u */
    public final /* synthetic */ EnumC9062H4 f39303u;

    /* renamed from: v */
    public final /* synthetic */ AbstractC3103i f39304v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C9329k1(EnumC9062H4 enumC9062H4, InterfaceC5044e interfaceC5044e, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f39303u = enumC9062H4;
        this.f39304v = (AbstractC3103i) interfaceC5044e;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9329k1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [M6.i, V6.e] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9329k1 c9329k1 = new C9329k1(this.f39303u, this.f39304v, interfaceC2717d);
        c9329k1.f39302t = obj;
        return c9329k1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:110:0x0162, code lost:
    
        if (r5 == r1) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0119, code lost:
    
        if (r10 == r1) goto L85;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x026a  */
    /* JADX WARN: Type inference failed for: r10v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v4, types: [M6.i, V6.e] */
    /* JADX WARN: Type inference failed for: r9v13, types: [java.util.List] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC7641I m13224e;
        Object m13329C;
        InterfaceC7641I interfaceC7641I;
        InterfaceC7641I interfaceC7641I2;
        ArrayList arrayList;
        InterfaceC7641I m13224e2;
        InterfaceC7641I m13224e3;
        Object mo13253A;
        InterfaceC7641I interfaceC7641I3;
        ArrayList arrayList2;
        Object m13225f;
        Object mo13253A2;
        InterfaceC7641I interfaceC7641I4;
        List list;
        Object mo13253A3;
        List list2;
        ArrayList arrayList3;
        int size;
        int i8;
        Object mo13253A4;
        InterfaceC7641I interfaceC7641I5;
        List list3;
        Object mo13253A5;
        List list4;
        List list5;
        InterfaceC7641I interfaceC7641I6;
        Object mo13253A6;
        List list6;
        List list7;
        ArrayList arrayList4;
        int size2;
        int i9;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        switch (this.f39301s) {
            case 0:
                AbstractC4759u.m7881Y(obj);
                InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f39302t;
                EnumC9062H4 enumC9062H4 = EnumC9062H4.f37944y;
                EnumC9062H4 enumC9062H42 = this.f39303u;
                if (enumC9062H42 == enumC9062H4) {
                    List list8 = C9466z1.f39972f;
                    arrayList = new ArrayList(AbstractC1149r.m2354q0(list8, 10));
                    Iterator it = list8.iterator();
                    while (it.hasNext()) {
                        arrayList.add(AbstractC7635F.m13224e(interfaceC7631D, null, null, new C9279f1(enumC9062H42, (String) it.next(), null), 3));
                    }
                    m13224e2 = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C9309i1(2, null), 3);
                    m13224e3 = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C9299h1(2, null), 3);
                    InterfaceC7641I interfaceC7641I7 = (InterfaceC7641I) AbstractC1147p.m2299K0(arrayList);
                    this.f39302t = arrayList;
                    this.f39299q = m13224e2;
                    this.f39300r = m13224e3;
                    this.f39301s = 1;
                    mo13253A = interfaceC7641I7.mo13253A(this);
                    break;
                } else {
                    C7643J m13224e4 = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C9259d1(enumC9062H42, null), 3);
                    C7643J m13224e5 = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C9319j1(enumC9062H42, null), 3);
                    C7643J m13224e6 = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C9269e1(enumC9062H42, null), 3);
                    m13224e = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C9289g1(enumC9062H42, null), 3);
                    this.f39302t = m13224e5;
                    this.f39299q = m13224e6;
                    this.f39300r = m13224e;
                    this.f39301s = 6;
                    m13329C = m13224e4.m13329C(this);
                    if (m13329C != enumC2975a) {
                        interfaceC7641I = m13224e5;
                        interfaceC7641I2 = m13224e6;
                        List list9 = (List) m13329C;
                        this.f39302t = interfaceC7641I2;
                        this.f39299q = m13224e;
                        this.f39300r = list9;
                        this.f39301s = 7;
                        mo13253A4 = interfaceC7641I.mo13253A(this);
                        if (mo13253A4 != enumC2975a) {
                            interfaceC7641I5 = m13224e;
                            list3 = list9;
                            List list10 = (List) mo13253A4;
                            this.f39302t = interfaceC7641I5;
                            this.f39299q = list3;
                            this.f39300r = list10;
                            this.f39301s = 8;
                            mo13253A5 = interfaceC7641I2.mo13253A(this);
                            if (mo13253A5 != enumC2975a) {
                                InterfaceC7641I interfaceC7641I8 = interfaceC7641I5;
                                list4 = list3;
                                list5 = list10;
                                interfaceC7641I6 = interfaceC7641I8;
                                List list11 = (List) mo13253A5;
                                this.f39302t = list4;
                                this.f39299q = list5;
                                this.f39300r = list11;
                                this.f39301s = 9;
                                mo13253A6 = interfaceC7641I6.mo13253A(this);
                                if (mo13253A6 != enumC2975a) {
                                    list6 = list4;
                                    list7 = list11;
                                    List list12 = list5;
                                    ArrayList m2317c1 = AbstractC1147p.m2317c1(AbstractC1147p.m2317c1(AbstractC1147p.m2317c1(list12, list6), list7), (List) mo13253A6);
                                    HashSet hashSet = new HashSet();
                                    arrayList4 = new ArrayList();
                                    size2 = m2317c1.size();
                                    i9 = 0;
                                    while (i9 < size2) {
                                        Object obj2 = m2317c1.get(i9);
                                        i9++;
                                        if (AbstractC10303E.m16444H(((C9132P2) obj2).f38350a, hashSet)) {
                                            arrayList4.add(obj2);
                                        }
                                    }
                                    if (!arrayList4.isEmpty()) {
                                        throw new IllegalStateException("The music catalogue is unavailable.");
                                    }
                                    List list13 = list6;
                                    if (list13.isEmpty()) {
                                        list13 = list12;
                                    }
                                    ArrayList arrayList5 = new ArrayList();
                                    for (Object obj3 : list13) {
                                        if (!AbstractC7049p.m12354c1(((C9132P2) obj3).f38361l)) {
                                            arrayList5.add(obj3);
                                        }
                                    }
                                    return new C9199W7(AbstractC1147p.m2326l1(arrayList5, 12), list12, list6, list7, arrayList4);
                                }
                            }
                        }
                    }
                }
                return enumC2975a;
            case 1:
                m13224e3 = (InterfaceC7641I) this.f39300r;
                m13224e2 = (InterfaceC7641I) this.f39299q;
                ?? r10 = (List) this.f39302t;
                AbstractC4759u.m7881Y(obj);
                arrayList = r10;
                mo13253A = obj;
                List list14 = (List) mo13253A;
                if (!list14.isEmpty()) {
                    List m2326l1 = AbstractC1147p.m2326l1(list14, 12);
                    C1157z c1157z = C1157z.f3959m;
                    C9199W7 c9199w7 = new C9199W7(m2326l1, c1157z, c1157z, c1157z, list14);
                    this.f39302t = arrayList;
                    this.f39299q = m13224e2;
                    this.f39300r = m13224e3;
                    this.f39301s = 2;
                    if (this.f39304v.mo3i(c9199w7, this) != enumC2975a) {
                        interfaceC7641I3 = m13224e2;
                        arrayList2 = arrayList;
                        arrayList = arrayList2;
                        this.f39302t = interfaceC7641I3;
                        this.f39299q = m13224e3;
                        this.f39300r = null;
                        this.f39301s = 3;
                        m13225f = AbstractC7635F.m13225f(arrayList, this);
                        break;
                    }
                    return enumC2975a;
                }
                interfaceC7641I3 = m13224e2;
                this.f39302t = interfaceC7641I3;
                this.f39299q = m13224e3;
                this.f39300r = null;
                this.f39301s = 3;
                m13225f = AbstractC7635F.m13225f(arrayList, this);
            case 2:
                m13224e3 = (InterfaceC7641I) this.f39300r;
                interfaceC7641I3 = (InterfaceC7641I) this.f39299q;
                ?? r9 = (List) this.f39302t;
                AbstractC4759u.m7881Y(obj);
                arrayList2 = r9;
                arrayList = arrayList2;
                this.f39302t = interfaceC7641I3;
                this.f39299q = m13224e3;
                this.f39300r = null;
                this.f39301s = 3;
                m13225f = AbstractC7635F.m13225f(arrayList, this);
                break;
            case 3:
                m13224e3 = (InterfaceC7641I) this.f39299q;
                InterfaceC7641I interfaceC7641I9 = (InterfaceC7641I) this.f39302t;
                AbstractC4759u.m7881Y(obj);
                interfaceC7641I3 = interfaceC7641I9;
                m13225f = obj;
                List list15 = (List) m13225f;
                this.f39302t = m13224e3;
                this.f39299q = list15;
                this.f39301s = 4;
                mo13253A2 = interfaceC7641I3.mo13253A(this);
                if (mo13253A2 != enumC2975a) {
                    interfaceC7641I4 = m13224e3;
                    list = list15;
                    List list16 = (List) mo13253A2;
                    this.f39302t = list;
                    this.f39299q = list16;
                    this.f39301s = 5;
                    mo13253A3 = interfaceC7641I4.mo13253A(this);
                    if (mo13253A3 != enumC2975a) {
                        list2 = list16;
                        List list17 = (List) mo13253A3;
                        ArrayList m2317c12 = AbstractC1147p.m2317c1(AbstractC1147p.m2317c1(AbstractC9053G4.m15182m(list), list2), list17);
                        HashSet hashSet2 = new HashSet();
                        arrayList3 = new ArrayList();
                        size = m2317c12.size();
                        i8 = 0;
                        while (i8 < size) {
                            Object obj4 = m2317c12.get(i8);
                            i8++;
                            if (AbstractC10303E.m16444H(((C9132P2) obj4).f38350a, hashSet2)) {
                                arrayList3.add(obj4);
                            }
                        }
                        if (!arrayList3.isEmpty()) {
                            throw new IllegalStateException("The audiobook catalogues are unavailable.");
                        }
                        ArrayList arrayList6 = new ArrayList();
                        int size3 = arrayList3.size();
                        int i10 = 0;
                        while (i10 < size3) {
                            Object obj5 = arrayList3.get(i10);
                            i10++;
                            if (!AbstractC7049p.m12354c1(((C9132P2) obj5).f38361l)) {
                                arrayList6.add(obj5);
                            }
                        }
                        HashSet hashSet3 = new HashSet();
                        ArrayList arrayList7 = new ArrayList();
                        int size4 = arrayList6.size();
                        int i11 = 0;
                        while (i11 < size4) {
                            Object obj6 = arrayList6.get(i11);
                            i11++;
                            String lowerCase = ((C9132P2) obj6).f38352c.toLowerCase(Locale.ROOT);
                            AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                            if (hashSet3.add(lowerCase)) {
                                arrayList7.add(obj6);
                            }
                        }
                        List m2326l12 = AbstractC1147p.m2326l1(arrayList7, 12);
                        ArrayList m15182m = AbstractC9053G4.m15182m(AbstractC1147p.m2296H0(list, 1));
                        HashSet hashSet4 = new HashSet();
                        ArrayList arrayList8 = new ArrayList();
                        int size5 = m15182m.size();
                        int i12 = 0;
                        while (i12 < size5) {
                            Object obj7 = m15182m.get(i12);
                            i12++;
                            String lowerCase2 = ((C9132P2) obj7).f38352c.toLowerCase(Locale.ROOT);
                            AbstractC5444k.m9027g(lowerCase2, "toLowerCase(...)");
                            if (hashSet4.add(lowerCase2)) {
                                arrayList8.add(obj7);
                            }
                        }
                        return new C9199W7(m2326l12, AbstractC1147p.m2326l1(arrayList8, 24), list2, list17, arrayList3);
                    }
                }
                return enumC2975a;
            case 4:
                list = (List) this.f39299q;
                interfaceC7641I4 = (InterfaceC7641I) this.f39302t;
                AbstractC4759u.m7881Y(obj);
                mo13253A2 = obj;
                List list162 = (List) mo13253A2;
                this.f39302t = list;
                this.f39299q = list162;
                this.f39301s = 5;
                mo13253A3 = interfaceC7641I4.mo13253A(this);
                if (mo13253A3 != enumC2975a) {
                }
                return enumC2975a;
            case 5:
                List list18 = (List) this.f39299q;
                list = (List) this.f39302t;
                AbstractC4759u.m7881Y(obj);
                mo13253A3 = obj;
                list2 = list18;
                List list172 = (List) mo13253A3;
                ArrayList m2317c122 = AbstractC1147p.m2317c1(AbstractC1147p.m2317c1(AbstractC9053G4.m15182m(list), list2), list172);
                HashSet hashSet22 = new HashSet();
                arrayList3 = new ArrayList();
                size = m2317c122.size();
                i8 = 0;
                while (i8 < size) {
                }
                if (!arrayList3.isEmpty()) {
                }
                break;
            case 6:
                m13224e = (InterfaceC7641I) this.f39300r;
                interfaceC7641I2 = (InterfaceC7641I) this.f39299q;
                interfaceC7641I = (InterfaceC7641I) this.f39302t;
                AbstractC4759u.m7881Y(obj);
                m13329C = obj;
                List list92 = (List) m13329C;
                this.f39302t = interfaceC7641I2;
                this.f39299q = m13224e;
                this.f39300r = list92;
                this.f39301s = 7;
                mo13253A4 = interfaceC7641I.mo13253A(this);
                if (mo13253A4 != enumC2975a) {
                }
                return enumC2975a;
            case 7:
                list3 = (List) this.f39300r;
                InterfaceC7641I interfaceC7641I10 = (InterfaceC7641I) this.f39299q;
                InterfaceC7641I interfaceC7641I11 = (InterfaceC7641I) this.f39302t;
                AbstractC4759u.m7881Y(obj);
                interfaceC7641I5 = interfaceC7641I10;
                interfaceC7641I2 = interfaceC7641I11;
                mo13253A4 = obj;
                List list102 = (List) mo13253A4;
                this.f39302t = interfaceC7641I5;
                this.f39299q = list3;
                this.f39300r = list102;
                this.f39301s = 8;
                mo13253A5 = interfaceC7641I2.mo13253A(this);
                if (mo13253A5 != enumC2975a) {
                }
                return enumC2975a;
            case 8:
                list5 = (List) this.f39300r;
                List list19 = (List) this.f39299q;
                interfaceC7641I6 = (InterfaceC7641I) this.f39302t;
                AbstractC4759u.m7881Y(obj);
                list4 = list19;
                mo13253A5 = obj;
                List list112 = (List) mo13253A5;
                this.f39302t = list4;
                this.f39299q = list5;
                this.f39300r = list112;
                this.f39301s = 9;
                mo13253A6 = interfaceC7641I6.mo13253A(this);
                if (mo13253A6 != enumC2975a) {
                }
                return enumC2975a;
            case 9:
                List list20 = (List) this.f39300r;
                list5 = (List) this.f39299q;
                List list21 = (List) this.f39302t;
                AbstractC4759u.m7881Y(obj);
                mo13253A6 = obj;
                list7 = list20;
                list6 = list21;
                List list122 = list5;
                ArrayList m2317c13 = AbstractC1147p.m2317c1(AbstractC1147p.m2317c1(AbstractC1147p.m2317c1(list122, list6), list7), (List) mo13253A6);
                HashSet hashSet5 = new HashSet();
                arrayList4 = new ArrayList();
                size2 = m2317c13.size();
                i9 = 0;
                while (i9 < size2) {
                }
                if (!arrayList4.isEmpty()) {
                }
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
