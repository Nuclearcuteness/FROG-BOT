package p437y4;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p041E6.C0900B;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p091K4.C2377c;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p241b7.C6434f;
import p248c5.AbstractC6537b;
import p266e7.AbstractC7056w;
import p293h7.InterfaceC7631D;
import p442z0.AbstractC12295c;

/* renamed from: y4.o */
/* loaded from: classes3.dex */
public final class C12228o extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C12167R1 f51654q;

    /* renamed from: r */
    public final /* synthetic */ String f51655r;

    /* renamed from: s */
    public final /* synthetic */ boolean f51656s;

    /* renamed from: t */
    public final /* synthetic */ int f51657t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12228o(C12167R1 c12167r1, String str, boolean z8, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f51654q = c12167r1;
        this.f51655r = str;
        this.f51656s = z8;
        this.f51657t = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12228o) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C12228o(this.f51654q, this.f51655r, this.f51656s, this.f51657t, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:181:0x043f, code lost:
    
        if ((r12 ? r10.f51318c : r10.f51317b) > 0) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0089, code lost:
    
        r8 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x008d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x038a A[LOOP:9: B:135:0x02e4->B:159:0x038a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00af  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        HashMap hashMap;
        boolean z8;
        C12170S1 c12170s1;
        Object next;
        ArrayList arrayList;
        String str;
        int i8;
        String[][] strArr;
        int i9;
        int length;
        int i10;
        HashMap hashMap2;
        boolean z9;
        int i11;
        String[] strArr2;
        ArrayList arrayList2;
        long j8;
        boolean z10;
        int i12;
        int i13;
        C12167R1 c12167r1;
        int i14;
        int i15;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        C12167R1 c12167r12;
        ArrayList arrayList6;
        int i16;
        ArrayList arrayList7;
        boolean z11;
        List[] listArr;
        Iterator it;
        int[] iArr;
        int i17;
        int i18;
        long j9;
        C12228o c12228o = this;
        int i19 = 2;
        int i20 = 1;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C12167R1 c12167r13 = c12228o.f51654q;
        c12167r13.getClass();
        String str2 = c12228o.f51655r;
        AbstractC5444k.m9028h(str2, "query");
        ArrayList m11492K = AbstractC6537b.m11492K(str2);
        if (m11492K.isEmpty() || m11492K.size() > 8) {
            return null;
        }
        ArrayList arrayList8 = new ArrayList(AbstractC1149r.m2354q0(m11492K, 10));
        int size = m11492K.size();
        int i21 = 0;
        int i22 = 0;
        while (true) {
            hashMap = c12167r13.f51325a;
            z8 = c12228o.f51656s;
            if (i22 >= size) {
                break;
            }
            Object obj2 = m11492K.get(i22);
            int i23 = i22 + i20;
            String str3 = (String) obj2;
            HashMap hashMap3 = new HashMap();
            C12165Q1 c12165q1 = (C12165Q1) hashMap.get(str3);
            if (c12165q1 != null) {
                if (z8) {
                    j8 = 0;
                    j9 = c12165q1.f51318c;
                } else {
                    j8 = 0;
                    j9 = c12165q1.f51317b;
                }
                if (j9 > j8) {
                    z10 = true;
                    if (z10) {
                        hashMap3.put(str3, Integer.valueOf(i21));
                    }
                    i12 = 0;
                    while (true) {
                        if (i12 >= str3.length()) {
                            if (Character.isDigit(str3.charAt(i12))) {
                                break;
                            }
                            i12 += i20;
                        } else if (str3.length() > i19) {
                            i13 = str3.length() <= 4 ? 1 : 2;
                        }
                    }
                    if (i13 != 0) {
                        c12167r1 = c12167r13;
                        arrayList4 = arrayList8;
                        i14 = size;
                        i15 = i23;
                        arrayList3 = m11492K;
                    } else {
                        int length2 = str3.length() - i13;
                        if (length2 < i20) {
                            length2 = 1;
                        }
                        int length3 = str3.length() + i13;
                        List[] listArr2 = c12167r13.f51326b;
                        int min = Math.min(length3, AbstractC1145n.m2278l0(listArr2));
                        if (length2 <= min) {
                            while (true) {
                                Iterator it2 = listArr2[length2].iterator();
                                while (it2.hasNext()) {
                                    C12165Q1 c12165q12 = (C12165Q1) it2.next();
                                    if (C12167R1.m19377a(c12165q12, z8) != j8) {
                                        String str4 = c12165q12.f51316a;
                                        if (!AbstractC5444k.m9023c(str4, str3)) {
                                            int i24 = size;
                                            int i25 = 0;
                                            while (true) {
                                                if (i25 >= str4.length()) {
                                                    if (Math.abs(str3.length() - str4.length()) > i13) {
                                                        i17 = i13 + 1;
                                                        c12167r12 = c12167r13;
                                                        arrayList6 = arrayList8;
                                                        i16 = i23;
                                                        arrayList7 = m11492K;
                                                        z11 = z8;
                                                        listArr = listArr2;
                                                        it = it2;
                                                    } else {
                                                        int[] iArr2 = new int[str4.length() + 1];
                                                        int length4 = str4.length() + 1;
                                                        int[] iArr3 = iArr2;
                                                        int[] iArr4 = new int[length4];
                                                        for (int i26 = 0; i26 < length4; i26++) {
                                                            iArr4[i26] = i26;
                                                        }
                                                        int[] iArr5 = new int[str4.length() + 1];
                                                        int length5 = str3.length();
                                                        int[] iArr6 = iArr5;
                                                        int i27 = 1;
                                                        if (1 <= length5) {
                                                            while (true) {
                                                                iArr6[0] = i27;
                                                                i16 = i23;
                                                                int length6 = str4.length();
                                                                arrayList7 = m11492K;
                                                                int i28 = 1;
                                                                if (1 <= length6) {
                                                                    z11 = z8;
                                                                    listArr = listArr2;
                                                                    i18 = i27;
                                                                    while (true) {
                                                                        int i29 = i27 - 1;
                                                                        it = it2;
                                                                        int i30 = i28 - 1;
                                                                        c12167r12 = c12167r13;
                                                                        arrayList6 = arrayList8;
                                                                        int min2 = Math.min(iArr4[i28] + 1, Math.min(iArr6[i30] + 1, iArr4[i30] + (str3.charAt(i29) == str4.charAt(i30) ? 0 : 1)));
                                                                        if (i27 > 1 && i28 > 1) {
                                                                            int i31 = i28 - 2;
                                                                            if (str3.charAt(i29) == str4.charAt(i31) && str3.charAt(i27 - 2) == str4.charAt(i30)) {
                                                                                min2 = Math.min(min2, iArr3[i31] + 1);
                                                                            }
                                                                        }
                                                                        iArr6[i28] = min2;
                                                                        if (min2 < i18) {
                                                                            i18 = min2;
                                                                        }
                                                                        if (i28 == length6) {
                                                                            break;
                                                                        }
                                                                        i28++;
                                                                        it2 = it;
                                                                        c12167r13 = c12167r12;
                                                                        arrayList8 = arrayList6;
                                                                    }
                                                                } else {
                                                                    c12167r12 = c12167r13;
                                                                    arrayList6 = arrayList8;
                                                                    z11 = z8;
                                                                    listArr = listArr2;
                                                                    it = it2;
                                                                    i18 = i27;
                                                                }
                                                                if (i18 > i13) {
                                                                    i17 = i13 + 1;
                                                                    break;
                                                                }
                                                                if (i27 == length5) {
                                                                    iArr = iArr6;
                                                                    break;
                                                                }
                                                                i27++;
                                                                int[] iArr7 = iArr6;
                                                                iArr6 = iArr3;
                                                                iArr3 = iArr4;
                                                                iArr4 = iArr7;
                                                                i23 = i16;
                                                                m11492K = arrayList7;
                                                                z8 = z11;
                                                                listArr2 = listArr;
                                                                it2 = it;
                                                                c12167r13 = c12167r12;
                                                                arrayList8 = arrayList6;
                                                            }
                                                        } else {
                                                            c12167r12 = c12167r13;
                                                            arrayList6 = arrayList8;
                                                            i16 = i23;
                                                            arrayList7 = m11492K;
                                                            z11 = z8;
                                                            listArr = listArr2;
                                                            it = it2;
                                                            iArr = iArr4;
                                                        }
                                                        i17 = iArr[str4.length()];
                                                    }
                                                    if (i17 <= i13) {
                                                        hashMap3.put(str4, Integer.valueOf(i17));
                                                    }
                                                    size = i24;
                                                    i23 = i16;
                                                    m11492K = arrayList7;
                                                    z8 = z11;
                                                    listArr2 = listArr;
                                                    it2 = it;
                                                    c12167r13 = c12167r12;
                                                    arrayList8 = arrayList6;
                                                } else {
                                                    if (Character.isDigit(str4.charAt(i25))) {
                                                        size = i24;
                                                        break;
                                                    }
                                                    i25++;
                                                }
                                            }
                                        }
                                    }
                                }
                                c12167r1 = c12167r13;
                                arrayList5 = arrayList8;
                                i14 = size;
                                i15 = i23;
                                arrayList3 = m11492K;
                                boolean z12 = z8;
                                List[] listArr3 = listArr2;
                                if (length2 == min) {
                                    break;
                                }
                                length2++;
                                size = i14;
                                i23 = i15;
                                m11492K = arrayList3;
                                z8 = z12;
                                listArr2 = listArr3;
                                c12167r13 = c12167r1;
                                arrayList8 = arrayList5;
                            }
                            arrayList4 = arrayList5;
                        } else {
                            c12167r1 = c12167r13;
                            i14 = size;
                            i15 = i23;
                            arrayList3 = m11492K;
                            arrayList4 = arrayList8;
                        }
                    }
                    arrayList4.add(hashMap3);
                    arrayList8 = arrayList4;
                    size = i14;
                    i22 = i15;
                    m11492K = arrayList3;
                    c12167r13 = c12167r1;
                    i19 = 2;
                    i20 = 1;
                    i21 = 0;
                    c12228o = this;
                }
            } else {
                j8 = 0;
            }
            z10 = false;
            if (z10) {
            }
            i12 = 0;
            while (true) {
                if (i12 >= str3.length()) {
                }
                i12 += i20;
            }
            if (i13 != 0) {
            }
            arrayList4.add(hashMap3);
            arrayList8 = arrayList4;
            size = i14;
            i22 = i15;
            m11492K = arrayList3;
            c12167r13 = c12167r1;
            i19 = 2;
            i20 = 1;
            i21 = 0;
            c12228o = this;
        }
        C12167R1 c12167r14 = c12167r13;
        ArrayList arrayList9 = arrayList8;
        ArrayList arrayList10 = m11492K;
        boolean z13 = z8;
        String str5 = (String) AbstractC1147p.m2307S0(arrayList10);
        ArrayList arrayList11 = new ArrayList();
        String[][] strArr3 = c12167r14.f51327c;
        int length7 = strArr3.length;
        int i32 = Integer.MAX_VALUE;
        String str6 = null;
        int i33 = -1;
        int i34 = 0;
        while (i34 < length7) {
            if (z13 && c12167r14.f51331g[i34]) {
                strArr = strArr3;
                i9 = length7;
                i8 = i33;
            } else {
                i8 = i33;
                String[] strArr4 = strArr3[i34];
                if (strArr4.length < arrayList10.size() || (length = strArr4.length - arrayList10.size()) < 0) {
                    strArr = strArr3;
                    i9 = length7;
                } else {
                    HashMap hashMap4 = hashMap;
                    int i35 = 0;
                    while (true) {
                        int size2 = arrayList10.size();
                        int i36 = 0;
                        int i37 = 0;
                        while (true) {
                            if (i36 >= size2) {
                                strArr = strArr3;
                                i9 = length7;
                                i10 = i37;
                                break;
                            }
                            strArr = strArr3;
                            String str7 = strArr4[i35 + i36];
                            i9 = length7;
                            Integer num = (i36 == AbstractC1148q.m2344g0(arrayList10) && AbstractC7056w.m12391I0(str7, str5, false)) ? 0 : (Integer) ((Map) arrayList9.get(i36)).get(str7);
                            if (num == null) {
                                i10 = -1;
                                break;
                            }
                            i37 = num.intValue() + i37;
                            i36++;
                            length7 = i9;
                            strArr3 = strArr;
                        }
                        if (i10 >= 0 && i10 <= i32) {
                            if (i10 < i32) {
                                arrayList11.clear();
                                str6 = null;
                                i32 = i10;
                                i8 = -1;
                            }
                            Integer num2 = (Integer) AbstractC1147p.m2308T0(arrayList11);
                            if (num2 == null || num2.intValue() != i34) {
                                arrayList11.add(Integer.valueOf(i34));
                            }
                            int i38 = c12167r14.f51330f[i34];
                            if (i38 > i8) {
                                C6434f m2343f0 = AbstractC1148q.m2343f0(arrayList10);
                                hashMap2 = hashMap4;
                                ArrayList arrayList12 = arrayList10;
                                z9 = z13;
                                C2377c c2377c = new C2377c(strArr4, i35, arrayList12, str5, 14);
                                i11 = i35;
                                strArr2 = strArr4;
                                arrayList2 = arrayList12;
                                str6 = AbstractC1147p.m2306R0(m2343f0, " ", null, null, 0, null, c2377c, 30);
                                i8 = i38;
                                if (i11 == length) {
                                    int i39 = i11 + 1;
                                    hashMap4 = hashMap2;
                                    arrayList10 = arrayList2;
                                    strArr4 = strArr2;
                                    z13 = z9;
                                    length7 = i9;
                                    i35 = i39;
                                    strArr3 = strArr;
                                }
                            }
                        }
                        hashMap2 = hashMap4;
                        z9 = z13;
                        i11 = i35;
                        strArr2 = strArr4;
                        arrayList2 = arrayList10;
                        if (i11 == length) {
                            break;
                        }
                    }
                    i34++;
                    hashMap = hashMap2;
                    arrayList10 = arrayList2;
                    i33 = i8;
                    z13 = z9;
                    length7 = i9;
                    strArr3 = strArr;
                }
            }
            hashMap2 = hashMap;
            arrayList2 = arrayList10;
            z9 = z13;
            i34++;
            hashMap = hashMap2;
            arrayList10 = arrayList2;
            i33 = i8;
            z13 = z9;
            length7 = i9;
            strArr3 = strArr;
        }
        HashMap hashMap5 = hashMap;
        ArrayList arrayList13 = arrayList10;
        boolean z14 = z13;
        if (i32 == 0 || str6 == null) {
            c12170s1 = null;
        } else {
            List m2326l1 = AbstractC1147p.m2326l1(AbstractC1147p.m2324j1(arrayList11, new C12246u(2, c12167r14)), this.f51657t);
            ArrayList arrayList14 = new ArrayList(AbstractC1149r.m2354q0(m2326l1, 10));
            Iterator it3 = m2326l1.iterator();
            while (it3.hasNext()) {
                int intValue = ((Number) it3.next()).intValue();
                arrayList14.add(new C12173T1(c12167r14.f51328d[intValue], c12167r14.f51329e[intValue]));
            }
            c12170s1 = new C12170S1(str6, arrayList14);
        }
        if (c12170s1 != null) {
            return c12170s1;
        }
        ArrayList arrayList15 = new ArrayList(AbstractC1149r.m2354q0(arrayList13, 10));
        int size3 = arrayList13.size();
        int i40 = 0;
        int i41 = 0;
        while (i41 < size3) {
            Object obj3 = arrayList13.get(i41);
            i41++;
            int i42 = i40 + 1;
            if (i40 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            String str8 = (String) obj3;
            C12165Q1 c12165q13 = (C12165Q1) hashMap5.get(str8);
            if (c12165q13 != null) {
            }
            if (i40 == AbstractC1148q.m2344g0(arrayList13)) {
                Collection values = hashMap5.values();
                AbstractC5444k.m9027g(values, "<get-values>(...)");
                Collection<C12165Q1> collection = values;
                if (!collection.isEmpty()) {
                    for (C12165Q1 c12165q14 : collection) {
                        if (AbstractC7056w.m12391I0(c12165q14.f51316a, str8, false)) {
                            if ((z14 ? c12165q14.f51318c : c12165q14.f51317b) > 0) {
                                arrayList = arrayList9;
                                break;
                            }
                        }
                    }
                }
            }
            Set entrySet = ((Map) arrayList9.get(i40)).entrySet();
            AbstractC5444k.m9028h(entrySet, "<this>");
            Iterator it4 = entrySet.iterator();
            if (it4.hasNext()) {
                next = it4.next();
                while (it4.hasNext()) {
                    Object next2 = it4.next();
                    Map.Entry entry = (Map.Entry) next;
                    Map.Entry entry2 = (Map.Entry) next2;
                    ArrayList arrayList16 = arrayList9;
                    int m19535l = AbstractC12295c.m19535l((Comparable) entry.getValue(), (Comparable) entry2.getValue());
                    if (m19535l == 0) {
                        m19535l = AbstractC12295c.m19535l(Long.valueOf(C12167R1.m19377a((C12165Q1) AbstractC1125G.m2222a0(entry2.getKey(), hashMap5), z14)), Long.valueOf(C12167R1.m19377a((C12165Q1) AbstractC1125G.m2222a0(entry.getKey(), hashMap5), z14)));
                    }
                    if (m19535l == 0) {
                        m19535l = AbstractC12295c.m19535l((Comparable) entry.getKey(), (Comparable) entry2.getKey());
                    }
                    if (m19535l > 0) {
                        next = next2;
                    }
                    arrayList9 = arrayList16;
                }
            } else {
                next = null;
            }
            arrayList = arrayList9;
            Map.Entry entry3 = (Map.Entry) next;
            if (entry3 != null && (str = (String) entry3.getKey()) != null) {
                str8 = str;
            }
            arrayList15.add(str8);
            i40 = i42;
            arrayList9 = arrayList;
        }
        if (arrayList15.equals(arrayList13)) {
            return null;
        }
        return new C12170S1(AbstractC1147p.m2306R0(arrayList15, " ", null, null, 0, null, null, 62), C1157z.f3959m);
    }
}
