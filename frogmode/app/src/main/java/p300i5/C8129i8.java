package p300i5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p093K6.InterfaceC2717d;
import p100L4.C2880c2;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p133P4.C3531v;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.C7636F0;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p437y4.C12263z1;
import p437y4.EnumC12257x1;

/* renamed from: i5.i8 */
/* loaded from: classes3.dex */
public final class C8129i8 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public double f34616A;

    /* renamed from: B */
    public boolean f34617B;

    /* renamed from: C */
    public int f34618C;

    /* renamed from: D */
    public /* synthetic */ Object f34619D;

    /* renamed from: E */
    public final /* synthetic */ boolean f34620E;

    /* renamed from: F */
    public final /* synthetic */ C7893J8 f34621F;

    /* renamed from: G */
    public final /* synthetic */ double f34622G;

    /* renamed from: q */
    public Set f34623q;

    /* renamed from: r */
    public List f34624r;

    /* renamed from: s */
    public Set f34625s;

    /* renamed from: t */
    public Set f34626t;

    /* renamed from: u */
    public C7893J8 f34627u;

    /* renamed from: v */
    public Iterator f34628v;

    /* renamed from: w */
    public int f34629w;

    /* renamed from: x */
    public int f34630x;

    /* renamed from: y */
    public int f34631y;

    /* renamed from: z */
    public int f34632z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8129i8(boolean z8, C7893J8 c7893j8, double d8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f34620E = z8;
        this.f34621F = c7893j8;
        this.f34622G = d8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8129i8) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C8129i8 c8129i8 = new C8129i8(this.f34620E, this.f34621F, this.f34622G, interfaceC2717d);
        c8129i8.f34619D = obj;
        return c8129i8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:200:0x0105, code lost:
    
        if (r3.f32285w == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x0114, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(10000, r0) == r2) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x0369, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x00db, code lost:
    
        if (r3.mo13201F(r0) == r2) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0193 A[EDGE_INSN: B:113:0x0193->B:114:0x0193 BREAK  A[LOOP:4: B:101:0x0157->B:109:0x0188], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01a5 A[LOOP:5: B:115:0x01a3->B:116:0x01a5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x04e1  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x04bb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x037c  */
    /* JADX WARN: Type inference failed for: r11v20, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r8v17, types: [java.util.Set] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x036a -> B:7:0x0372). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC7631D interfaceC7631D;
        C7851F6 c7851f6;
        C9528m0 c9528m0;
        List list;
        Iterator it;
        boolean hasNext;
        LinkedHashSet linkedHashSet;
        InterfaceC7631D interfaceC7631D2;
        C0900B c0900b;
        int size;
        int i8;
        int size2;
        LinkedHashSet linkedHashSet2;
        List m2326l1;
        C7851F6 c7851f62;
        Iterator it2;
        double d8;
        int i9;
        Set set;
        LinkedHashSet linkedHashSet3;
        C7893J8 c7893j8;
        int i10;
        boolean z8;
        int i11;
        List list2;
        List list3;
        C7851F6 c7851f63;
        InterfaceC7631D interfaceC7631D3;
        C7851F6 c7851f64;
        int i12;
        boolean z9;
        C8129i8 c8129i8 = this;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i13 = c8129i8.f34618C;
        C0900B c0900b2 = C0900B.f3255a;
        double d9 = c8129i8.f34622G;
        boolean z10 = c8129i8.f34620E;
        C7893J8 c7893j82 = c8129i8.f34621F;
        if (i13 == 0) {
            AbstractC4759u.m7881Y(obj);
            interfaceC7631D = (InterfaceC7631D) c8129i8.f34619D;
            if (z10 && !c7893j82.f32606l0) {
                C9528m0 c9528m02 = c7893j82.f32587c;
                Object value = c9528m02.getValue();
                C3531v c3531v = value instanceof C3531v ? (C3531v) value : null;
                if (c3531v != null && (c7851f6 = (C7851F6) c3531v.f12820a) != null) {
                    C3531v c3531v2 = new C3531v(C7851F6.m13456b(c7851f6, null, 0, null, null, null, null, null, 0L, null, 0, null, false, true, false, null, null, 260046847));
                    c9528m02.getClass();
                    c9528m02.m15773k(null, c3531v2);
                    C7636F0 c7636f0 = c7893j82.f32583Z;
                    if (c7636f0 != null) {
                        c8129i8.f34619D = interfaceC7631D;
                        c8129i8.f34618C = 1;
                    }
                }
                return c0900b2;
            }
            if (!z10) {
                c8129i8.f34619D = interfaceC7631D;
                c8129i8.f34618C = 2;
            }
            boolean z11 = AbstractC10102f.f43275g;
            Set set2 = AbstractC7913L8.f32795a;
            if (!z11) {
            }
            List m13530b = AbstractC7913L8.m13530b(c7893j82.f32610n0, d9, (List) ((C9528m0) C2880c2.f10213a2.f40064m).getValue());
            c9528m0 = c7893j82.f32587c;
            Object value2 = c9528m0.getValue();
            if (!(value2 instanceof C3531v)) {
            }
            if (r11 != null) {
            }
            list = m13530b;
            ArrayList arrayList = new ArrayList();
            it = list.iterator();
            while (true) {
                hasNext = it.hasNext();
                linkedHashSet = c7893j82.f32576S;
                if (hasNext) {
                }
                interfaceC7631D = r43;
                c0900b2 = r19;
                list = list3;
            }
            interfaceC7631D2 = interfaceC7631D;
            c0900b = c0900b2;
            List list4 = list;
            LinkedHashSet linkedHashSet4 = new LinkedHashSet();
            size = arrayList.size();
            i8 = 0;
            while (i8 < size) {
            }
            if (z10) {
            }
            ArrayList arrayList2 = new ArrayList();
            while (r14.hasNext()) {
            }
            linkedHashSet2 = linkedHashSet4;
            int i14 = size2;
            boolean z12 = z10;
            m2326l1 = AbstractC1147p.m2326l1(arrayList2, !z12 ? Integer.MAX_VALUE : 6);
            if (m2326l1.isEmpty()) {
            }
            Object value3 = c9528m0.getValue();
            if (!(value3 instanceof C3531v)) {
            }
            if (r0 == null) {
            }
            return c7851f62 != null ? c0900b : c0900b;
        }
        if (i13 == 1) {
            interfaceC7631D = (InterfaceC7631D) c8129i8.f34619D;
            AbstractC4759u.m7881Y(obj);
        } else if (i13 == 2) {
            interfaceC7631D = (InterfaceC7631D) c8129i8.f34619D;
            AbstractC4759u.m7881Y(obj);
            boolean z112 = AbstractC10102f.f43275g;
            Set set22 = AbstractC7913L8.f32795a;
            int i15 = !z112 ? 1 : 2;
            List m13530b2 = AbstractC7913L8.m13530b(c7893j82.f32610n0, d9, (List) ((C9528m0) C2880c2.f10213a2.f40064m).getValue());
            c9528m0 = c7893j82.f32587c;
            Object value22 = c9528m0.getValue();
            C3531v c3531v3 = !(value22 instanceof C3531v) ? (C3531v) value22 : null;
            String str = (c3531v3 != null || (c7851f63 = (C7851F6) c3531v3.f12820a) == null) ? null : c7851f63.f32265c;
            list = m13530b2;
            ArrayList arrayList3 = new ArrayList();
            it = list.iterator();
            while (true) {
                hasNext = it.hasNext();
                linkedHashSet = c7893j82.f32576S;
                if (hasNext) {
                    break;
                }
                Object next = it.next();
                InterfaceC7631D interfaceC7631D4 = interfaceC7631D;
                C7994U7 c7994u7 = (C7994U7) next;
                C0900B c0900b3 = c0900b2;
                if (AbstractC5444k.m9023c(c7994u7.f33519a, str)) {
                    list3 = list;
                } else {
                    list3 = list;
                    if (linkedHashSet.contains(new C7997V1(d9, c7994u7.f33519a, c7994u7.f33523e))) {
                        arrayList3.add(next);
                    }
                }
                interfaceC7631D = interfaceC7631D4;
                c0900b2 = c0900b3;
                list = list3;
            }
            interfaceC7631D2 = interfaceC7631D;
            c0900b = c0900b2;
            List list42 = list;
            LinkedHashSet linkedHashSet42 = new LinkedHashSet();
            size = arrayList3.size();
            i8 = 0;
            while (i8 < size) {
                Object obj2 = arrayList3.get(i8);
                i8++;
                linkedHashSet42.add(((C7994U7) obj2).f33519a);
            }
            if (z10) {
                size2 = 2 - linkedHashSet42.size();
                if (size2 < 0) {
                    size2 = 0;
                }
            } else {
                size2 = Integer.MAX_VALUE;
            }
            ArrayList arrayList22 = new ArrayList();
            for (Object obj3 : list42) {
                C7994U7 c7994u72 = (C7994U7) obj3;
                LinkedHashSet linkedHashSet5 = linkedHashSet42;
                int i16 = size2;
                boolean z13 = z10;
                C7997V1 c7997v1 = new C7997V1(d9, c7994u72.f33519a, c7994u72.f33523e);
                if (!linkedHashSet.contains(c7997v1) && !c7893j82.f32575R.contains(c7997v1)) {
                    String str2 = c7994u72.f33519a;
                    AbstractC5444k.m9028h(str2, "provider");
                    if (!str2.equals("allanime") && C12263z1.m19482j(str2) != EnumC12257x1.f51789m && !C12263z1.f51820j.contains(str2) && (z13 || !str2.equals(str))) {
                        arrayList22.add(obj3);
                    }
                }
                linkedHashSet42 = linkedHashSet5;
                size2 = i16;
                z10 = z13;
            }
            linkedHashSet2 = linkedHashSet42;
            int i142 = size2;
            boolean z122 = z10;
            m2326l1 = AbstractC1147p.m2326l1(arrayList22, !z122 ? Integer.MAX_VALUE : 6);
            if (!m2326l1.isEmpty() || i142 == 0) {
                Object value32 = c9528m0.getValue();
                C3531v c3531v4 = !(value32 instanceof C3531v) ? (C3531v) value32 : null;
                c7851f62 = c3531v4 == null ? (C7851F6) c3531v4.f12820a : null;
                if (c7851f62 != null || c7851f62.m13462g().getNumber() != d9 || !c7893j82.f32606l0) {
                    return c0900b;
                }
                C3531v c3531v5 = new C3531v(C7851F6.m13456b(c7851f62, null, 0, null, null, null, null, null, 0L, null, 0, null, false, false, false, null, null, 260046847));
                c9528m0.getClass();
                c9528m0.m15773k(null, c3531v5);
                return c0900b;
            }
            Object value4 = c9528m0.getValue();
            C3531v c3531v6 = value4 instanceof C3531v ? (C3531v) value4 : null;
            C7851F6 c7851f65 = c3531v6 != null ? (C7851F6) c3531v6.f12820a : null;
            if (c7851f65 != null && c7851f65.m13462g().getNumber() == d9) {
                C3531v c3531v7 = new C3531v(C7851F6.m13456b(c7851f65, null, 0, null, null, null, null, null, 0L, null, 0, null, false, true, false, null, null, 260046847));
                c9528m0.getClass();
                c9528m0.m15773k(null, c3531v7);
            }
            Set m2337w1 = AbstractC1147p.m2337w1(c7893j82.f32610n0.getProviderNames());
            LinkedHashSet linkedHashSet6 = new LinkedHashSet();
            it2 = AbstractC1147p.m2293E0(m2326l1, i15).iterator();
            d8 = d9;
            i9 = i15;
            set = m2337w1;
            linkedHashSet3 = linkedHashSet6;
            c7893j8 = c7893j82;
            i10 = i142;
            z8 = z122;
            i11 = 0;
            list2 = m2326l1;
            interfaceC7631D3 = interfaceC7631D2;
            if (it2.hasNext()) {
            }
        } else {
            if (i13 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i17 = c8129i8.f34632z;
            int i18 = c8129i8.f34631y;
            boolean z14 = c8129i8.f34617B;
            double d10 = c8129i8.f34616A;
            int i19 = c8129i8.f34630x;
            int i20 = c8129i8.f34629w;
            Iterator it3 = c8129i8.f34628v;
            C7893J8 c7893j83 = c8129i8.f34627u;
            Set set3 = c8129i8.f34626t;
            Set set4 = c8129i8.f34625s;
            List list5 = c8129i8.f34624r;
            Set set5 = c8129i8.f34623q;
            List list6 = list5;
            interfaceC7631D3 = (InterfaceC7631D) c8129i8.f34619D;
            AbstractC4759u.m7881Y(obj);
            z8 = z14;
            int i21 = i19;
            linkedHashSet3 = set3;
            int i22 = i20;
            c0900b = c0900b2;
            i11 = i18;
            linkedHashSet2 = set5;
            d8 = d10;
            set = set4;
            EnumC2975a enumC2975a2 = enumC2975a;
            Object m13225f = obj;
            List list7 = (List) m13225f;
            int i23 = i21;
            if (c7893j83.f32561D != d8) {
                List<C0911j> list8 = list7;
                for (C0911j c0911j : list8) {
                    C7994U7 c7994u73 = (C7994U7) c0911j.f3268m;
                    boolean booleanValue = ((Boolean) c0911j.f3269n).booleanValue();
                    InterfaceC7631D interfaceC7631D5 = interfaceC7631D3;
                    List list9 = list8;
                    C7997V1 c7997v12 = new C7997V1(d8, c7994u73.f33519a, c7994u73.f33523e);
                    LinkedHashSet linkedHashSet7 = c7893j83.f32575R;
                    if (booleanValue) {
                        c7893j83.f32576S.add(c7997v12);
                        linkedHashSet7.remove(c7997v12);
                    } else {
                        linkedHashSet7.add(c7997v12);
                    }
                    interfaceC7631D3 = interfaceC7631D5;
                    list8 = list9;
                }
                interfaceC7631D2 = interfaceC7631D3;
                ArrayList arrayList4 = new ArrayList();
                for (Object obj4 : list8) {
                    if (((Boolean) ((C0911j) obj4).f3269n).booleanValue()) {
                        arrayList4.add(obj4);
                    }
                }
                int size3 = arrayList4.size();
                int i24 = 0;
                while (i24 < size3) {
                    Object obj5 = arrayList4.get(i24);
                    i24++;
                    linkedHashSet3.add(((C7994U7) ((C0911j) obj5).f3268m).f33519a);
                }
                C9528m0 c9528m03 = c7893j83.f32587c;
                Object value5 = c9528m03.getValue();
                C3531v c3531v8 = value5 instanceof C3531v ? (C3531v) value5 : null;
                if (c3531v8 == null || (c7851f64 = (C7851F6) c3531v8.f12820a) == null || c7851f64.m13462g().getNumber() != d8) {
                    return c0900b;
                }
                if (z8) {
                    i12 = i23;
                } else {
                    i12 = i23;
                    if (linkedHashSet3.size() >= i12) {
                        z9 = true;
                        C3531v c3531v9 = new C3531v(C7851F6.m13456b(c7851f64, null, 0, c7893j83.m13524a0(d8), null, null, null, null, 0L, null, 0, null, false, c7893j83.f32606l0 || (z9 && (i17 + 1) * i22 < list6.size()), false, AbstractC1125G.m2233l0(c7893j83.f32578U), null, 226492383));
                        c9528m03.getClass();
                        c9528m03.m15773k(null, c3531v9);
                        if (!z9) {
                            C3057n0.f11008a.m5415e("Watch source validation paused episode=" + C7893J8.m13486N(d8) + " confirmedFallbacks=" + (linkedHashSet3.size() + linkedHashSet2.size()));
                            return c0900b;
                        }
                        c8129i8 = this;
                        it2 = it3;
                        list2 = list6;
                        i10 = i12;
                        enumC2975a = enumC2975a2;
                        c7893j8 = c7893j83;
                        i9 = i22;
                        interfaceC7631D3 = interfaceC7631D2;
                        if (it2.hasNext()) {
                            return c0900b;
                        }
                        Object next2 = it2.next();
                        int i25 = i11 + 1;
                        if (i11 < 0) {
                            AbstractC1148q.m2353p0();
                            throw null;
                        }
                        List list10 = (List) next2;
                        int i26 = i25;
                        list6 = list2;
                        ArrayList arrayList5 = new ArrayList(AbstractC1149r.m2354q0(list10, 10));
                        for (Iterator it4 = list10.iterator(); it4.hasNext(); it4 = it4) {
                            ArrayList arrayList6 = arrayList5;
                            arrayList6.add(AbstractC7635F.m13224e(interfaceC7631D3, null, null, new C8119h8((C7994U7) it4.next(), c7893j8, d8, set, null), 3));
                            linkedHashSet3 = linkedHashSet3;
                            i26 = i26;
                            arrayList5 = arrayList6;
                            it2 = it2;
                            c7893j8 = c7893j8;
                            enumC2975a = enumC2975a;
                        }
                        LinkedHashSet linkedHashSet8 = linkedHashSet3;
                        int i27 = i26;
                        EnumC2975a enumC2975a3 = enumC2975a;
                        Iterator it5 = it2;
                        C7893J8 c7893j84 = c7893j8;
                        c8129i8.f34619D = interfaceC7631D3;
                        c8129i8.f34623q = linkedHashSet2;
                        c8129i8.f34624r = list6;
                        c8129i8.f34625s = set;
                        c8129i8.f34626t = linkedHashSet8;
                        c8129i8.f34627u = c7893j84;
                        c8129i8.f34628v = it5;
                        c8129i8.f34629w = i9;
                        c8129i8.f34630x = i10;
                        c8129i8.f34616A = d8;
                        c8129i8.f34617B = z8;
                        c8129i8.f34631y = i27;
                        c8129i8.f34632z = i11;
                        c8129i8.f34618C = 3;
                        m13225f = AbstractC7635F.m13225f(arrayList5, c8129i8);
                        enumC2975a2 = enumC2975a3;
                        if (m13225f == enumC2975a2) {
                            return enumC2975a2;
                        }
                        i22 = i9;
                        c7893j83 = c7893j84;
                        i21 = i10;
                        it3 = it5;
                        i17 = i11;
                        i11 = i27;
                        linkedHashSet3 = linkedHashSet8;
                        List list72 = (List) m13225f;
                        int i232 = i21;
                        if (c7893j83.f32561D != d8) {
                            return c0900b;
                        }
                    }
                }
                z9 = false;
                if (z9) {
                }
                C3531v c3531v92 = new C3531v(C7851F6.m13456b(c7851f64, null, 0, c7893j83.m13524a0(d8), null, null, null, null, 0L, null, 0, null, false, c7893j83.f32606l0 || (z9 && (i17 + 1) * i22 < list6.size()), false, AbstractC1125G.m2233l0(c7893j83.f32578U), null, 226492383));
                c9528m03.getClass();
                c9528m03.m15773k(null, c3531v92);
                if (!z9) {
                }
            }
        }
        Object value6 = c7893j82.f32587c.getValue();
        C3531v c3531v10 = value6 instanceof C3531v ? (C3531v) value6 : null;
        if (c3531v10 != null) {
            C7851F6 c7851f66 = (C7851F6) c3531v10.f12820a;
            if (c7851f66 != null) {
                if (c7851f66.m13462g().getNumber() == d9) {
                }
            }
        }
        return c0900b2;
    }
}
