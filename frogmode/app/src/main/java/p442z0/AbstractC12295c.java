package p442z0;

import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Build;
import android.view.KeyEvent;
import androidx.lifecycle.AbstractC6201Y;
import androidx.work.impl.WorkDatabase;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.Serializable;
import java.net.ProtocolException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import p004A3.C0135i;
import p004A3.C0136j;
import p004A3.C0149w;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.C0253r0;
import p008B.C0259u0;
import p008B.C0264x;
import p008B.InterfaceC0226e;
import p008B.InterfaceC0232h;
import p008B.InterfaceC0251q0;
import p008B.InterfaceC0257t0;
import p013B4.C0359u;
import p017C.AbstractC0400M;
import p017C.C0396I;
import p017C.C0402b;
import p017C.C0403c;
import p019C1.C0436f;
import p035E.C0698o0;
import p041E6.C0901C;
import p041E6.C0907f;
import p041E6.C0915n;
import p041E6.C0916o;
import p041E6.C0925x;
import p041E6.EnumC0909h;
import p041E6.InterfaceC0908g;
import p043F.C0962a;
import p043F.C0966e;
import p043F.C0974m;
import p043F.C0979r;
import p043F.C0980s;
import p044F0.AbstractC1007U;
import p044F0.AbstractC1022e0;
import p044F0.InterfaceC0996I;
import p044F0.InterfaceC0997J;
import p044F0.InterfaceC0998K;
import p044F0.InterfaceC0999L;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p059G6.C1329g;
import p059G6.C1332j;
import p068H7.C1497g;
import p076I6.C1791b;
import p081J3.InterfaceC1906e;
import p090K3.C1985b;
import p090K3.C1986c;
import p117N4.C3173d;
import p119N6.C3208b;
import p125O4.C3326T0;
import p125O4.C3356a2;
import p125O4.C3361b2;
import p125O4.C3364c0;
import p125O4.C3366c2;
import p125O4.C3374e0;
import p125O4.C3395i1;
import p125O4.C3467y0;
import p129P.AbstractC3487a;
import p136P7.C3586h;
import p136P7.C3588j;
import p137Q0.AbstractC3626g;
import p137Q0.AbstractC3632m;
import p137Q0.C3623d;
import p137Q0.C3625f;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.C5144k0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p261e0.C6928a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7055v;
import p266e7.AbstractC7056w;
import p295i0.C7723b;
import p295i0.C7728g;
import p295i0.C7729h;
import p295i0.C7735n;
import p295i0.InterfaceC7725d;
import p295i0.InterfaceC7738q;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10108l;
import p359p0.C10525d0;
import p359p0.C10548x;
import p399u.AbstractC11181e0;
import p407v.C11405x;
import p408v0.AbstractC11418H;
import p408v0.C11427f;
import p408v0.C11428g;
import p408v0.C11432k;
import p408v0.C11435n;
import p408v0.C11436o;
import p408v0.C11443v;
import p432y.C12025m;
import p432y.EnumC11999d0;
import p432y.InterfaceC11990a0;
import p441z.C12286i;
import p441z.C12292o;
import p442z0.AbstractC12295c;
import p445z3.C12361B;
import p445z3.C12378T;
import p445z3.C12383e;
import p445z3.C12400v;
import p449z7.C12476J;
import p449z7.EnumC12471E;

/* renamed from: z0.c */
/* loaded from: classes.dex */
public abstract class AbstractC12295c {

    /* renamed from: a */
    public static final int f51956a = 9;

    /* renamed from: b */
    public static final int f51957b = 6;

    /* renamed from: c */
    public static final int f51958c = 10;

    /* renamed from: d */
    public static final int f51959d = 5;

    /* renamed from: e */
    public static final int f51960e = 15;

    /* renamed from: f */
    public static final int f51961f = 48;

    /* renamed from: g */
    public static C11428g f51962g;

    /* renamed from: h */
    public static C11428g f51963h;

    /* renamed from: A */
    public static InterfaceC0908g m19506A(EnumC0909h enumC0909h, InterfaceC5040a interfaceC5040a) {
        int ordinal = enumC0909h.ordinal();
        if (ordinal == 0) {
            return new C0916o(interfaceC5040a);
        }
        C0925x c0925x = C0925x.f3290a;
        if (ordinal == 1) {
            C0915n c0915n = new C0915n();
            c0915n.f3273m = interfaceC5040a;
            c0915n.f3274n = c0925x;
            return c0915n;
        }
        if (ordinal != 2) {
            throw new C0907f();
        }
        C0901C c0901c = new C0901C();
        c0901c.f3256m = interfaceC5040a;
        c0901c.f3257n = c0925x;
        return c0901c;
    }

    /* renamed from: B */
    public static C0916o m19507B(InterfaceC5040a interfaceC5040a) {
        AbstractC5444k.m9028h(interfaceC5040a, "initializer");
        return new C0916o(interfaceC5040a);
    }

    /* renamed from: C */
    public static final InterfaceC0998K m19508C(InterfaceC0257t0 interfaceC0257t0, int i8, int i9, int i10, int i11, int i12, InterfaceC0999L interfaceC0999L, List list, AbstractC1007U[] abstractC1007UArr, int i13, int i14, int[] iArr, int i15) {
        int i16;
        String str;
        float f8;
        long j8;
        String str2;
        String str3;
        long j9;
        int i17;
        int i18;
        int m6301E;
        String str4;
        int i19;
        String str5;
        float f9;
        boolean z8;
        int i20;
        int[] iArr2;
        int i21;
        int i22;
        List list2 = list;
        int i23 = i14;
        long j10 = i12;
        int i24 = i23 - i13;
        int[] iArr3 = new int[i24];
        int i25 = i13;
        float f10 = 0.0f;
        int i26 = 0;
        int i27 = 0;
        int i28 = 0;
        int i29 = 0;
        while (i25 < i23) {
            InterfaceC0996I interfaceC0996I = (InterfaceC0996I) list2.get(i25);
            float m9561B = AbstractC5779a.m9561B(AbstractC5779a.m9560A(interfaceC0996I));
            if (m9561B > 0.0f) {
                f10 += m9561B;
                i26++;
                iArr2 = iArr3;
                i21 = i25;
            } else {
                int i30 = i10 - i27;
                AbstractC1007U abstractC1007U = abstractC1007UArr[i25];
                if (abstractC1007U == null) {
                    i21 = i25;
                    iArr2 = iArr3;
                    i22 = i26;
                    abstractC1007U = interfaceC0996I.mo2100d(interfaceC0257t0.mo467g(0, i10 == Integer.MAX_VALUE ? Integer.MAX_VALUE : i30 < 0 ? 0 : i30, i11, false));
                } else {
                    iArr2 = iArr3;
                    i21 = i25;
                    i22 = i26;
                }
                AbstractC1007U abstractC1007U2 = abstractC1007U;
                int mo463c = interfaceC0257t0.mo463c(abstractC1007U2);
                int mo470j = interfaceC0257t0.mo470j(abstractC1007U2);
                iArr2[i21 - i13] = mo463c;
                int i31 = i30 - mo463c;
                if (i31 < 0) {
                    i31 = 0;
                }
                i28 = Math.min(i12, i31);
                i27 += mo463c + i28;
                i29 = Math.max(i29, mo470j);
                abstractC1007UArr[i21] = abstractC1007U2;
                i26 = i22;
            }
            i25 = i21 + 1;
            iArr3 = iArr2;
        }
        int[] iArr4 = iArr3;
        int i32 = i26;
        int i33 = i29;
        if (i32 == 0) {
            i27 -= i28;
            i16 = i24;
            i17 = i33;
            i18 = 0;
            m6301E = 0;
        } else {
            int i34 = i10 != Integer.MAX_VALUE ? i10 : i8;
            long j11 = (i32 - 1) * j10;
            float f11 = f10;
            long j12 = (i34 - i27) - j11;
            if (j12 < 0) {
                j12 = 0;
            }
            float f12 = j12 / f11;
            i16 = i24;
            long j13 = j12;
            int i35 = i13;
            while (true) {
                str = "weightedSize ";
                f8 = f12;
                j8 = j12;
                str2 = "fixedSpace ";
                str3 = "weightChildrenCount ";
                j9 = j11;
                if (i35 >= i23) {
                    break;
                }
                int i36 = i35;
                float m9561B2 = AbstractC5779a.m9561B(AbstractC5779a.m9560A((InterfaceC0996I) list2.get(i35)));
                float f13 = f8 * m9561B2;
                try {
                    j13 -= Math.round(f13);
                    i35 = i36 + 1;
                    list2 = list;
                    f12 = f8;
                    j12 = j8;
                    j11 = j9;
                } catch (IllegalArgumentException e3) {
                    StringBuilder m517r = AbstractC0203L.m517r(i10, i8, "This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/297974033 mainAxisMax ", "mainAxisMin ", "targetSpace ");
                    m517r.append(i34);
                    m517r.append("arrangementSpacingPx ");
                    m517r.append(j10);
                    m517r.append("weightChildrenCount ");
                    m517r.append(i32);
                    m517r.append("fixedSpace ");
                    m517r.append(i27);
                    m517r.append("arrangementSpacingTotal ");
                    m517r.append(j9);
                    m517r.append("remainingToTarget ");
                    m517r.append(j8);
                    m517r.append("totalWeight ");
                    m517r.append(f11);
                    m517r.append("weightUnitSpace ");
                    m517r.append(f8);
                    m517r.append("itemWeight ");
                    m517r.append(m9561B2);
                    m517r.append(str);
                    m517r.append(f13);
                    throw new IllegalArgumentException(m517r.toString()).initCause(e3);
                }
            }
            i17 = i33;
            int i37 = 0;
            int i38 = i13;
            while (i38 < i23) {
                if (abstractC1007UArr[i38] == null) {
                    InterfaceC0996I interfaceC0996I2 = (InterfaceC0996I) list.get(i38);
                    i19 = i38;
                    C0259u0 m9560A = AbstractC5779a.m9560A(interfaceC0996I2);
                    int i39 = i27;
                    float m9561B3 = AbstractC5779a.m9561B(m9560A);
                    if (m9561B3 <= 0.0f) {
                        throw new IllegalStateException("All weights <= 0 should have placeables");
                    }
                    int signum = Long.signum(j13);
                    String str6 = str2;
                    String str7 = str3;
                    j13 -= signum;
                    float f14 = f8 * m9561B3;
                    int max = Math.max(0, Math.round(f14) + signum);
                    if (m9560A != null) {
                        try {
                            z8 = m9560A.f865b;
                        } catch (IllegalArgumentException e8) {
                            e = e8;
                            f9 = f14;
                            StringBuilder m517r2 = AbstractC0203L.m517r(i10, i8, "This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/300280216 mainAxisMax ", "mainAxisMin ", "targetSpace ");
                            m517r2.append(i34);
                            m517r2.append("arrangementSpacingPx ");
                            m517r2.append(j10);
                            m517r2.append(str7);
                            m517r2.append(i32);
                            m517r2.append(str6);
                            m517r2.append(i39);
                            m517r2.append("arrangementSpacingTotal ");
                            m517r2.append(j9);
                            m517r2.append("remainingToTarget ");
                            m517r2.append(j8);
                            m517r2.append("totalWeight ");
                            m517r2.append(f11);
                            m517r2.append("weightUnitSpace ");
                            m517r2.append(f8);
                            m517r2.append("weight ");
                            m517r2.append(m9561B3);
                            m517r2.append(str);
                            m517r2.append(f9);
                            m517r2.append("crossAxisDesiredSize nullremainderUnit ");
                            m517r2.append(signum);
                            m517r2.append("childMainAxisSize ");
                            m517r2.append(max);
                            throw new IllegalArgumentException(m517r2.toString()).initCause(e);
                        }
                    } else {
                        z8 = true;
                    }
                    try {
                        if (z8 && max != Integer.MAX_VALUE) {
                            i20 = max;
                            f9 = f14;
                            AbstractC1007U mo2100d = interfaceC0996I2.mo2100d(interfaceC0257t0.mo467g(i20, max, i11, true));
                            int mo463c2 = interfaceC0257t0.mo463c(mo2100d);
                            int mo470j2 = interfaceC0257t0.mo470j(mo2100d);
                            iArr4[i19 - i13] = mo463c2;
                            i37 += mo463c2;
                            i17 = Math.max(i17, mo470j2);
                            abstractC1007UArr[i19] = mo2100d;
                            i27 = i39;
                            str4 = str7;
                            str5 = str6;
                        }
                        AbstractC1007U mo2100d2 = interfaceC0996I2.mo2100d(interfaceC0257t0.mo467g(i20, max, i11, true));
                        int mo463c22 = interfaceC0257t0.mo463c(mo2100d2);
                        int mo470j22 = interfaceC0257t0.mo470j(mo2100d2);
                        iArr4[i19 - i13] = mo463c22;
                        i37 += mo463c22;
                        i17 = Math.max(i17, mo470j22);
                        abstractC1007UArr[i19] = mo2100d2;
                        i27 = i39;
                        str4 = str7;
                        str5 = str6;
                    } catch (IllegalArgumentException e9) {
                        e = e9;
                        StringBuilder m517r22 = AbstractC0203L.m517r(i10, i8, "This log indicates a hard-to-reproduce Compose issue, modified with additional debugging details. Please help us by adding your experiences to the bug link provided. Thank you for helping us improve Compose. https://issuetracker.google.com/issues/300280216 mainAxisMax ", "mainAxisMin ", "targetSpace ");
                        m517r22.append(i34);
                        m517r22.append("arrangementSpacingPx ");
                        m517r22.append(j10);
                        m517r22.append(str7);
                        m517r22.append(i32);
                        m517r22.append(str6);
                        m517r22.append(i39);
                        m517r22.append("arrangementSpacingTotal ");
                        m517r22.append(j9);
                        m517r22.append("remainingToTarget ");
                        m517r22.append(j8);
                        m517r22.append("totalWeight ");
                        m517r22.append(f11);
                        m517r22.append("weightUnitSpace ");
                        m517r22.append(f8);
                        m517r22.append("weight ");
                        m517r22.append(m9561B3);
                        m517r22.append(str);
                        m517r22.append(f9);
                        m517r22.append("crossAxisDesiredSize nullremainderUnit ");
                        m517r22.append(signum);
                        m517r22.append("childMainAxisSize ");
                        m517r22.append(max);
                        throw new IllegalArgumentException(m517r22.toString()).initCause(e);
                    }
                    i20 = 0;
                    f9 = f14;
                } else {
                    str4 = str3;
                    i19 = i38;
                    str5 = str2;
                }
                str = str;
                str2 = str5;
                i38 = i19 + 1;
                str3 = str4;
                i23 = i14;
            }
            i18 = 0;
            m6301E = AbstractC3487a.m6301E((int) (i37 + j9), 0, i10 - i27);
        }
        int i40 = i27 + m6301E;
        if (i40 < 0) {
            i40 = 0;
        }
        int max2 = Math.max(i40, i8);
        int max3 = Math.max(i17, Math.max(i9, i18));
        int i41 = i16;
        int[] iArr5 = new int[i41];
        for (int i42 = 0; i42 < i41; i42++) {
            iArr5[i42] = i18;
        }
        interfaceC0257t0.mo462b(max2, iArr4, iArr5, interfaceC0999L);
        return interfaceC0257t0.mo465e(abstractC1007UArr, interfaceC0999L, iArr5, max2, max3, iArr, i15, i13, i14);
    }

    /* renamed from: D */
    public static ArrayList m19509D(ArrayList arrayList) {
        ArrayList m2293E0 = AbstractC1147p.m2293E0(arrayList, 100);
        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(m2293E0, 10));
        int size = m2293E0.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = m2293E0.get(i8);
            i8++;
            List list = (List) obj;
            String m6078f = ((C3356a2) AbstractC1147p.m2299K0(list)).m5990b().m6078f();
            String m6078f2 = ((C3356a2) AbstractC1147p.m2307S0(list)).m5990b().m6078f();
            if (!AbstractC5444k.m9023c(m6078f, m6078f2)) {
                m6078f = AbstractC5147m.m8428G(m6078f, " – ", m6078f2);
            }
            arrayList2.add(new C3361b2(m6078f, list));
        }
        return arrayList2;
    }

    /* renamed from: E */
    public static final List m19510E(List list, List list2) {
        AbstractC5444k.m9028h(list, "downloads");
        AbstractC5444k.m9028h(list2, "exported");
        List list3 = list2;
        int m2224c0 = AbstractC1125G.m2224c0(AbstractC1149r.m2354q0(list3, 10));
        if (m2224c0 < 16) {
            m2224c0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m2224c0);
        for (Object obj : list3) {
            linkedHashMap.put(((C3395i1) obj).m6088a(), obj);
        }
        List<C3374e0> list4 = list;
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list4, 10));
        for (C3374e0 c3374e0 : list4) {
            arrayList.add(new C3356a2(c3374e0.m6058c(), c3374e0, (C3395i1) linkedHashMap.get(c3374e0.m6058c())));
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = list4.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((C3374e0) it.next()).m6058c());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list3) {
            if (!linkedHashSet.contains(((C3395i1) obj2).m6088a())) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList(AbstractC1149r.m2354q0(arrayList2, 10));
        int size = arrayList2.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj3 = arrayList2.get(i8);
            i8++;
            C3395i1 c3395i1 = (C3395i1) obj3;
            arrayList3.add(new C3356a2(c3395i1.m6088a(), null, c3395i1));
        }
        return AbstractC1147p.m2324j1(AbstractC1147p.m2317c1(arrayList, arrayList3), new C3326T0(1));
    }

    /* renamed from: F */
    public static final List m19511F(C3356a2 c3356a2, List list) {
        AbstractC5444k.m9028h(list, "episodes");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            C3356a2 c3356a22 = (C3356a2) obj;
            if (c3356a22.m5994f() && c3356a22.m5990b().m6074b() == c3356a2.m5990b().m6074b() && AbstractC5444k.m9023c(c3356a22.m5990b().m6077e(), c3356a2.m5990b().m6077e())) {
                arrayList.add(obj);
            }
        }
        return AbstractC1147p.m2324j1(arrayList, new C3364c0(4));
    }

    /* renamed from: G */
    public static final List m19512G(List list) {
        String str;
        AbstractC5444k.m9028h(list, "episodes");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            Integer valueOf = Integer.valueOf(((C3356a2) obj).m5990b().m6074b());
            Object obj2 = linkedHashMap.get(valueOf);
            if (obj2 == null) {
                obj2 = new ArrayList();
                linkedHashMap.put(valueOf, obj2);
            }
            ((List) obj2).add(obj);
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            int intValue = ((Number) entry.getKey()).intValue();
            List list2 = (List) entry.getValue();
            List m2324j1 = AbstractC1147p.m2324j1(list2, m19534k(new C3173d(20), new C3173d(21)));
            Iterator it = list2.iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            Object next = it.next();
            if (it.hasNext()) {
                long m5992d = ((C3356a2) next).m5992d();
                do {
                    Object next2 = it.next();
                    long m5992d2 = ((C3356a2) next2).m5992d();
                    if (m5992d < m5992d2) {
                        next = next2;
                        m5992d = m5992d2;
                    }
                } while (it.hasNext());
            }
            String m6086n = ((C3356a2) next).m5990b().m6086n();
            Iterator it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    str = null;
                    break;
                }
                str = ((C3356a2) it2.next()).m5990b().m6075c();
                if (str != null) {
                    break;
                }
            }
            arrayList.add(new C3366c2(intValue, m6086n, str, m2324j1));
        }
        return AbstractC1147p.m2324j1(arrayList, new C3364c0(5));
    }

    /* renamed from: H */
    public static final C3356a2 m19513H(C3356a2 c3356a2, List list, boolean z8) {
        AbstractC5444k.m9028h(list, "episodes");
        List m19511F = m19511F(c3356a2, list);
        Iterator it = m19511F.iterator();
        int i8 = 0;
        while (true) {
            if (!it.hasNext()) {
                i8 = -1;
                break;
            }
            if (AbstractC5444k.m9023c(((C3356a2) it.next()).m5989a(), c3356a2.m5989a())) {
                break;
            }
            i8++;
        }
        if (i8 < 0) {
            return null;
        }
        return (C3356a2) AbstractC1147p.m2302N0(z8 ? i8 + 1 : i8 - 1, m19511F);
    }

    /* renamed from: I */
    public static C0698o0 m19514I(String str) {
        int i8;
        String str2;
        AbstractC5444k.m9028h(str, "statusLine");
        boolean m12391I0 = AbstractC7056w.m12391I0(str, "HTTP/1.", false);
        EnumC12471E enumC12471E = EnumC12471E.HTTP_1_0;
        if (m12391I0) {
            i8 = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            int charAt = str.charAt(7) - '0';
            if (charAt != 0) {
                if (charAt != 1) {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                enumC12471E = EnumC12471E.HTTP_1_1;
            }
        } else {
            if (!AbstractC7056w.m12391I0(str, "ICY ", false)) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            i8 = 4;
        }
        int i9 = i8 + 3;
        if (str.length() < i9) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        try {
            String substring = str.substring(i8, i9);
            AbstractC5444k.m9027g(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            int parseInt = Integer.parseInt(substring);
            if (str.length() <= i9) {
                str2 = "";
            } else {
                if (str.charAt(i9) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                str2 = str.substring(i8 + 4);
                AbstractC5444k.m9027g(str2, "this as java.lang.String).substring(startIndex)");
            }
            return new C0698o0(enumC12471E, parseInt, str2);
        } catch (NumberFormatException unused) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
    }

    /* renamed from: J */
    public static final String m19515J(int i8, String str, String str2, List list, List list2) {
        AbstractC5444k.m9028h(str, "category");
        AbstractC5444k.m9028h(str2, "episodeNumber");
        AbstractC5444k.m9028h(list, "downloads");
        AbstractC5444k.m9028h(list2, "exported");
        C3467y0 c3467y0 = C3467y0.f12539a;
        String m6264o = C3467y0.m6264o(str, i8, str2);
        List<C3374e0> list3 = list;
        if (!(list3 instanceof Collection) || !list3.isEmpty()) {
            for (C3374e0 c3374e0 : list3) {
                if (AbstractC5444k.m9023c(c3374e0.m6058c(), m6264o) && c3374e0.m6065j()) {
                    break;
                }
            }
        }
        List list4 = list2;
        if ((list4 instanceof Collection) && list4.isEmpty()) {
            return null;
        }
        Iterator it = list4.iterator();
        while (it.hasNext()) {
            if (AbstractC5444k.m9023c(((C3395i1) it.next()).m6088a(), m6264o)) {
                return m6264o;
            }
        }
        return null;
    }

    /* renamed from: K */
    public static final Cursor m19516K(WorkDatabase workDatabase, InterfaceC1906e interfaceC1906e, boolean z8) {
        AbstractC5444k.m9028h(workDatabase, "db");
        Cursor m10823m = workDatabase.m10823m(interfaceC1906e);
        if (z8 && (m10823m instanceof AbstractWindowedCursor)) {
            AbstractWindowedCursor abstractWindowedCursor = (AbstractWindowedCursor) m10823m;
            int count = abstractWindowedCursor.getCount();
            int numRows = abstractWindowedCursor.hasWindow() ? abstractWindowedCursor.getWindow().getNumRows() : count;
            if (Build.VERSION.SDK_INT < 23 || numRows < count) {
                AbstractC5444k.m9028h(m10823m, "c");
                try {
                    MatrixCursor matrixCursor = new MatrixCursor(m10823m.getColumnNames(), m10823m.getCount());
                    while (m10823m.moveToNext()) {
                        Object[] objArr = new Object[m10823m.getColumnCount()];
                        int columnCount = m10823m.getColumnCount();
                        for (int i8 = 0; i8 < columnCount; i8++) {
                            int type = m10823m.getType(i8);
                            if (type == 0) {
                                objArr[i8] = null;
                            } else if (type == 1) {
                                objArr[i8] = Long.valueOf(m10823m.getLong(i8));
                            } else if (type == 2) {
                                objArr[i8] = Double.valueOf(m10823m.getDouble(i8));
                            } else if (type == 3) {
                                objArr[i8] = m10823m.getString(i8);
                            } else {
                                if (type != 4) {
                                    throw new IllegalStateException();
                                }
                                objArr[i8] = m10823m.getBlob(i8);
                            }
                        }
                        matrixCursor.addRow(objArr);
                    }
                    m10823m.close();
                    return matrixCursor;
                } finally {
                }
            }
        }
        return m10823m;
    }

    /* renamed from: L */
    public static C0359u m19517L(DataInputStream dataInputStream, String str, long j8) {
        AbstractC5444k.m9028h(str, "expectedKey");
        if (dataInputStream.readInt() != 1095648072) {
            throw new IllegalArgumentException("Unknown cache file");
        }
        if (dataInputStream.readInt() != 1) {
            throw new IllegalArgumentException("Unsupported cache file version");
        }
        long readLong = dataInputStream.readLong();
        long readLong2 = dataInputStream.readLong();
        long readLong3 = dataInputStream.readLong();
        int readInt = dataInputStream.readInt();
        int readInt2 = dataInputStream.readInt();
        if (1 > readInt || readInt >= 16385) {
            throw new IllegalArgumentException("Invalid cache key size");
        }
        if (readInt2 < 0 || readInt2 >= 67108865) {
            throw new IllegalArgumentException("Invalid cache payload size");
        }
        byte[] bArr = new byte[readInt];
        dataInputStream.readFully(bArr);
        Charset charset = StandardCharsets.UTF_8;
        AbstractC5444k.m9027g(charset, "UTF_8");
        if (!new String(bArr, charset).equals(str)) {
            throw new IllegalArgumentException("Cache key hash collision");
        }
        byte[] bArr2 = new byte[readInt2];
        dataInputStream.readFully(bArr2);
        return new C0359u(readLong, readLong2, Math.max(readLong3, j8), str, new String(bArr2, charset));
    }

    /* renamed from: M */
    public static Set m19518M(Object obj) {
        Set singleton = Collections.singleton(obj);
        AbstractC5444k.m9027g(singleton, "singleton(...)");
        return singleton;
    }

    /* renamed from: N */
    public static void m19519N(C3586h c3586h, byte[] bArr) {
        long j8;
        AbstractC5444k.m9028h(c3586h, "cursor");
        AbstractC5444k.m9028h(bArr, "key");
        int length = bArr.length;
        int i8 = 0;
        do {
            byte[] bArr2 = c3586h.f12986q;
            int i9 = c3586h.f12987r;
            int i10 = c3586h.f12988s;
            if (bArr2 != null) {
                while (i9 < i10) {
                    int i11 = i8 % length;
                    bArr2[i9] = (byte) (bArr2[i9] ^ bArr[i11]);
                    i9++;
                    i8 = i11 + 1;
                }
            }
            long j9 = c3586h.f12985p;
            C3588j c3588j = c3586h.f12982m;
            AbstractC5444k.m9025e(c3588j);
            if (j9 == c3588j.f12991n) {
                throw new IllegalStateException("no more bytes");
            }
            j8 = c3586h.f12985p;
        } while (c3586h.m6639c(j8 == -1 ? 0L : j8 + (c3586h.f12988s - c3586h.f12987r)) != -1);
    }

    /* renamed from: O */
    public static final double m19520O(long j8) {
        return ((j8 >>> 11) * 2048) + (j8 & 2047);
    }

    /* renamed from: P */
    public static final String m19521P(int i8, long j8) {
        if (j8 >= 0) {
            AbstractC3487a.m6356w(i8);
            String l8 = Long.toString(j8, i8);
            AbstractC5444k.m9027g(l8, "toString(...)");
            return l8;
        }
        long j9 = i8;
        long j10 = ((j8 >>> 1) / j9) << 1;
        long j11 = j8 - (j10 * j9);
        if (j11 >= j9) {
            j11 -= j9;
            j10++;
        }
        AbstractC3487a.m6356w(i8);
        String l9 = Long.toString(j10, i8);
        AbstractC5444k.m9027g(l9, "toString(...)");
        AbstractC3487a.m6356w(i8);
        String l10 = Long.toString(j11, i8);
        AbstractC5444k.m9027g(l10, "toString(...)");
        return l9.concat(l10);
    }

    /* renamed from: Q */
    public static final void m19522Q(StringBuilder sb, String str) {
        if (sb.length() > 0) {
            sb.append('+');
        }
        sb.append(str);
    }

    /* renamed from: R */
    public static void m19523R(DataOutputStream dataOutputStream, C0359u c0359u) {
        Charset charset = StandardCharsets.UTF_8;
        AbstractC5444k.m9027g(charset, "UTF_8");
        byte[] bytes = c0359u.f1235a.getBytes(charset);
        AbstractC5444k.m9027g(bytes, "getBytes(...)");
        byte[] bytes2 = c0359u.f1236b.getBytes(charset);
        AbstractC5444k.m9027g(bytes2, "getBytes(...)");
        int length = bytes.length;
        if (1 > length || length >= 16385) {
            throw new IllegalArgumentException("Cache key is too large");
        }
        if (bytes2.length > 67108864) {
            throw new IllegalArgumentException("Cache payload is too large");
        }
        dataOutputStream.writeInt(1095648072);
        dataOutputStream.writeInt(1);
        dataOutputStream.writeLong(c0359u.f1237c);
        dataOutputStream.writeLong(c0359u.f1238d);
        dataOutputStream.writeLong(c0359u.f1239e);
        dataOutputStream.writeInt(bytes.length);
        dataOutputStream.writeInt(bytes2.length);
        dataOutputStream.write(bytes);
        dataOutputStream.write(bytes2);
    }

    /* renamed from: a */
    public static final void m19524a(InterfaceC7738q interfaceC7738q, InterfaceC7725d interfaceC7725d, boolean z8, C6928a c6928a, C5155q c5155q, int i8, int i9) {
        int i10;
        c5155q.m8509a0(1781813501);
        if ((i8 & 6) == 0) {
            i10 = (c5155q.m8520g(interfaceC7738q) ? 4 : 2) | i8;
        } else {
            i10 = i8;
        }
        int i11 = i9 & 2;
        if (i11 != 0) {
            i10 |= 48;
        } else if ((i8 & 48) == 0) {
            i10 |= c5155q.m8520g(interfaceC7725d) ? 32 : 16;
        }
        int i12 = i9 & 4;
        if (i12 != 0) {
            i10 |= 384;
        } else if ((i8 & 384) == 0) {
            i10 |= c5155q.m8522h(z8) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i10 |= c5155q.m8524i(c6928a) ? 2048 : 1024;
        }
        if ((i10 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            if (i11 != 0) {
                interfaceC7725d = C7723b.f31599m;
            }
            if (i12 != 0) {
                z8 = false;
            }
            InterfaceC0997J m587e = AbstractC0254s.m587e(interfaceC7725d, z8);
            boolean m8520g = ((i10 & 7168) == 2048) | c5155q.m8520g(m587e);
            Object m8497O = c5155q.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                m8497O = new C0149w(m587e, 3, c6928a);
                c5155q.m8525i0(m8497O);
            }
            AbstractC1022e0.m2125c(interfaceC7738q, (InterfaceC5044e) m8497O, c5155q, i10 & 14, 0);
        }
        InterfaceC7725d interfaceC7725d2 = interfaceC7725d;
        boolean z9 = z8;
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0264x(interfaceC7738q, interfaceC7725d2, z9, c6928a, i8, i9);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0053  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m19525b(C0966e c0966e, InterfaceC7738q interfaceC7738q, C0253r0 c0253r0, C0974m c0974m, int i8, float f8, C7729h c7729h, C12286i c12286i, boolean z8, boolean z9, InterfaceC5042c interfaceC5042c, C0962a c0962a, C12292o c12292o, C6928a c6928a, C5155q c5155q, int i9, int i10, int i11) {
        C0253r0 c0253r02;
        int i12;
        int i13;
        float f9;
        int i14;
        C7729h c7729h2;
        int i15;
        boolean z10;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        boolean z11;
        C0962a m9566I;
        int i22;
        C0253r0 c0253r03;
        C0974m c0974m2;
        float f10;
        C12292o c12292o2;
        C7729h c7729h3;
        C12286i c12286i2;
        int i23;
        InterfaceC5042c interfaceC5042c2;
        boolean z12;
        C0974m c0974m3;
        C0962a c0962a2;
        boolean z13;
        float f11;
        C0253r0 c0253r04;
        C12286i c12286i3;
        int i24;
        C7729h c7729h4;
        C12292o c12292o3;
        C5154p0 m8541v;
        c5155q.m8509a0(1870896258);
        int i25 = (c5155q.m8520g(c0966e) ? 4 : 2) | i9;
        if ((i9 & 48) == 0) {
            i25 |= c5155q.m8520g(interfaceC7738q) ? 32 : 16;
        }
        int i26 = i11 & 4;
        if (i26 != 0) {
            i25 |= 384;
        } else if ((i9 & 384) == 0) {
            c0253r02 = c0253r0;
            i25 |= c5155q.m8520g(c0253r02) ? 256 : 128;
            int i27 = i25 | 3072;
            i12 = i11 & 16;
            if (i12 == 0) {
                i27 = i25 | 27648;
            } else if ((i9 & 24576) == 0) {
                i27 |= c5155q.m8516e(i8) ? 16384 : 8192;
                i13 = i11 & 32;
                if (i13 != 0) {
                    i27 |= 196608;
                } else if ((i9 & 196608) == 0) {
                    f9 = f8;
                    i27 |= c5155q.m8514d(f9) ? 131072 : 65536;
                    i14 = i11 & 64;
                    if (i14 == 0) {
                        i27 |= 1572864;
                        c7729h2 = c7729h;
                    } else {
                        c7729h2 = c7729h;
                        if ((i9 & 1572864) == 0) {
                            i27 |= c5155q.m8520g(c7729h2) ? 1048576 : 524288;
                        }
                    }
                    int i28 = i27 | 104857600;
                    i15 = i11 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
                    if (i15 == 0) {
                        i16 = i27 | 910163968;
                        z10 = z9;
                    } else {
                        z10 = z9;
                        i16 = i28 | (c5155q.m8522h(z10) ? 536870912 : 268435456);
                    }
                    i17 = i11 & 1024;
                    if (i17 == 0) {
                        i18 = 3078;
                    } else if ((i10 & 6) == 0) {
                        i18 = i10 | (c5155q.m8524i(interfaceC5042c) ? 4 : 2);
                    } else {
                        i18 = i10;
                    }
                    i19 = i18 | 400;
                    if ((i16 & 306783379) != 306783378 && (i19 & 1171) == 1170 && c5155q.m8487E()) {
                        c5155q.m8500S();
                        c0974m3 = c0974m;
                        c12286i3 = c12286i;
                        interfaceC5042c2 = interfaceC5042c;
                        c0962a2 = c0962a;
                        c12292o3 = c12292o;
                        c7729h4 = c7729h2;
                        c0253r04 = c0253r02;
                        f11 = f9;
                        i24 = i8;
                        z13 = z8;
                    } else {
                        c5155q.m8502U();
                        i20 = i9 & 1;
                        EnumC11999d0 enumC11999d0 = EnumC11999d0.f50657n;
                        if (i20 != 0 || c5155q.m8485C()) {
                            if (i26 != 0) {
                                float f12 = 0;
                                c0253r02 = new C0253r0(f12, f12, f12, f12);
                            }
                            C0974m c0974m4 = C0974m.f3541a;
                            int i29 = i12 == 0 ? 0 : i8;
                            if (i13 != 0) {
                                f9 = 0;
                            }
                            if (i14 != 0) {
                                c7729h2 = C7723b.f31609w;
                            }
                            C12286i m9598q = AbstractC5779a.m9598q(c0966e, c5155q, (i16 & 14) | 196608);
                            i21 = i16 & (-29360129);
                            z11 = i15 == 0 ? z10 : false;
                            InterfaceC5042c interfaceC5042c3 = i17 == 0 ? null : interfaceC5042c;
                            m9566I = AbstractC5779a.m9566I(c0966e, enumC11999d0, c5155q, (i16 & 14) | 432);
                            i22 = i19 & (-113);
                            c0253r03 = c0253r02;
                            c0974m2 = c0974m4;
                            f10 = f9;
                            c12292o2 = C12292o.f51918a;
                            c7729h3 = c7729h2;
                            c12286i2 = m9598q;
                            i23 = i29;
                            interfaceC5042c2 = interfaceC5042c3;
                            z12 = true;
                        } else {
                            c5155q.m8500S();
                            i23 = i8;
                            z12 = z8;
                            interfaceC5042c2 = interfaceC5042c;
                            i22 = i19 & (-113);
                            i21 = i16 & (-29360129);
                            c7729h3 = c7729h2;
                            c0253r03 = c0253r02;
                            z11 = z10;
                            f10 = f9;
                            c0974m2 = c0974m;
                            c12286i2 = c12286i;
                            m9566I = c0962a;
                            c12292o2 = c12292o;
                        }
                        c5155q.m8537r();
                        int i30 = i21 << 9;
                        AbstractC4759u.m7891l(interfaceC7738q, c0966e, c0253r03, z11, enumC11999d0, c12286i2, z12, i23, f10, c0974m2, m9566I, interfaceC5042c2, C7723b.f31612z, c7729h3, c12292o2, c6928a, c5155q, ((i21 >> 3) & 14) | 24576 | ((i21 << 3) & 112) | (i21 & 896) | ((i21 >> 18) & 7168) | 1572864 | (i30 & 29360128) | (i30 & 234881024) | 805306368, 384 | ((i22 << 3) & 112) | ((i21 >> 9) & 7168) | 221184);
                        c0974m3 = c0974m2;
                        c0962a2 = m9566I;
                        z10 = z11;
                        z13 = z12;
                        f11 = f10;
                        c0253r04 = c0253r03;
                        c12286i3 = c12286i2;
                        i24 = i23;
                        c7729h4 = c7729h3;
                        c12292o3 = c12292o2;
                    }
                    m8541v = c5155q.m8541v();
                    if (m8541v == null) {
                        m8541v.f20721d = new C0979r(c0966e, interfaceC7738q, c0253r04, c0974m3, i24, f11, c7729h4, c12286i3, z13, z10, interfaceC5042c2, c0962a2, c12292o3, c6928a, i9, i10, i11);
                        return;
                    }
                    return;
                }
                f9 = f8;
                i14 = i11 & 64;
                if (i14 == 0) {
                }
                int i282 = i27 | 104857600;
                i15 = i11 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
                if (i15 == 0) {
                }
                i17 = i11 & 1024;
                if (i17 == 0) {
                }
                i19 = i18 | 400;
                if ((i16 & 306783379) != 306783378) {
                }
                c5155q.m8502U();
                i20 = i9 & 1;
                EnumC11999d0 enumC11999d02 = EnumC11999d0.f50657n;
                if (i20 != 0) {
                }
                if (i26 != 0) {
                }
                C0974m c0974m42 = C0974m.f3541a;
                if (i12 == 0) {
                }
                if (i13 != 0) {
                }
                if (i14 != 0) {
                }
                C12286i m9598q2 = AbstractC5779a.m9598q(c0966e, c5155q, (i16 & 14) | 196608);
                i21 = i16 & (-29360129);
                if (i15 == 0) {
                }
                if (i17 == 0) {
                }
                m9566I = AbstractC5779a.m9566I(c0966e, enumC11999d02, c5155q, (i16 & 14) | 432);
                i22 = i19 & (-113);
                c0253r03 = c0253r02;
                c0974m2 = c0974m42;
                f10 = f9;
                c12292o2 = C12292o.f51918a;
                c7729h3 = c7729h2;
                c12286i2 = m9598q2;
                i23 = i29;
                interfaceC5042c2 = interfaceC5042c3;
                z12 = true;
                c5155q.m8537r();
                int i302 = i21 << 9;
                AbstractC4759u.m7891l(interfaceC7738q, c0966e, c0253r03, z11, enumC11999d02, c12286i2, z12, i23, f10, c0974m2, m9566I, interfaceC5042c2, C7723b.f31612z, c7729h3, c12292o2, c6928a, c5155q, ((i21 >> 3) & 14) | 24576 | ((i21 << 3) & 112) | (i21 & 896) | ((i21 >> 18) & 7168) | 1572864 | (i302 & 29360128) | (i302 & 234881024) | 805306368, 384 | ((i22 << 3) & 112) | ((i21 >> 9) & 7168) | 221184);
                c0974m3 = c0974m2;
                c0962a2 = m9566I;
                z10 = z11;
                z13 = z12;
                f11 = f10;
                c0253r04 = c0253r03;
                c12286i3 = c12286i2;
                i24 = i23;
                c7729h4 = c7729h3;
                c12292o3 = c12292o2;
                m8541v = c5155q.m8541v();
                if (m8541v == null) {
                }
            }
            i13 = i11 & 32;
            if (i13 != 0) {
            }
            f9 = f8;
            i14 = i11 & 64;
            if (i14 == 0) {
            }
            int i2822 = i27 | 104857600;
            i15 = i11 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
            if (i15 == 0) {
            }
            i17 = i11 & 1024;
            if (i17 == 0) {
            }
            i19 = i18 | 400;
            if ((i16 & 306783379) != 306783378) {
            }
            c5155q.m8502U();
            i20 = i9 & 1;
            EnumC11999d0 enumC11999d022 = EnumC11999d0.f50657n;
            if (i20 != 0) {
            }
            if (i26 != 0) {
            }
            C0974m c0974m422 = C0974m.f3541a;
            if (i12 == 0) {
            }
            if (i13 != 0) {
            }
            if (i14 != 0) {
            }
            C12286i m9598q22 = AbstractC5779a.m9598q(c0966e, c5155q, (i16 & 14) | 196608);
            i21 = i16 & (-29360129);
            if (i15 == 0) {
            }
            if (i17 == 0) {
            }
            m9566I = AbstractC5779a.m9566I(c0966e, enumC11999d022, c5155q, (i16 & 14) | 432);
            i22 = i19 & (-113);
            c0253r03 = c0253r02;
            c0974m2 = c0974m422;
            f10 = f9;
            c12292o2 = C12292o.f51918a;
            c7729h3 = c7729h2;
            c12286i2 = m9598q22;
            i23 = i29;
            interfaceC5042c2 = interfaceC5042c3;
            z12 = true;
            c5155q.m8537r();
            int i3022 = i21 << 9;
            AbstractC4759u.m7891l(interfaceC7738q, c0966e, c0253r03, z11, enumC11999d022, c12286i2, z12, i23, f10, c0974m2, m9566I, interfaceC5042c2, C7723b.f31612z, c7729h3, c12292o2, c6928a, c5155q, ((i21 >> 3) & 14) | 24576 | ((i21 << 3) & 112) | (i21 & 896) | ((i21 >> 18) & 7168) | 1572864 | (i3022 & 29360128) | (i3022 & 234881024) | 805306368, 384 | ((i22 << 3) & 112) | ((i21 >> 9) & 7168) | 221184);
            c0974m3 = c0974m2;
            c0962a2 = m9566I;
            z10 = z11;
            z13 = z12;
            f11 = f10;
            c0253r04 = c0253r03;
            c12286i3 = c12286i2;
            i24 = i23;
            c7729h4 = c7729h3;
            c12292o3 = c12292o2;
            m8541v = c5155q.m8541v();
            if (m8541v == null) {
            }
        }
        c0253r02 = c0253r0;
        int i272 = i25 | 3072;
        i12 = i11 & 16;
        if (i12 == 0) {
        }
        i13 = i11 & 32;
        if (i13 != 0) {
        }
        f9 = f8;
        i14 = i11 & 64;
        if (i14 == 0) {
        }
        int i28222 = i272 | 104857600;
        i15 = i11 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
        if (i15 == 0) {
        }
        i17 = i11 & 1024;
        if (i17 == 0) {
        }
        i19 = i18 | 400;
        if ((i16 & 306783379) != 306783378) {
        }
        c5155q.m8502U();
        i20 = i9 & 1;
        EnumC11999d0 enumC11999d0222 = EnumC11999d0.f50657n;
        if (i20 != 0) {
        }
        if (i26 != 0) {
        }
        C0974m c0974m4222 = C0974m.f3541a;
        if (i12 == 0) {
        }
        if (i13 != 0) {
        }
        if (i14 != 0) {
        }
        C12286i m9598q222 = AbstractC5779a.m9598q(c0966e, c5155q, (i16 & 14) | 196608);
        i21 = i16 & (-29360129);
        if (i15 == 0) {
        }
        if (i17 == 0) {
        }
        m9566I = AbstractC5779a.m9566I(c0966e, enumC11999d0222, c5155q, (i16 & 14) | 432);
        i22 = i19 & (-113);
        c0253r03 = c0253r02;
        c0974m2 = c0974m4222;
        f10 = f9;
        c12292o2 = C12292o.f51918a;
        c7729h3 = c7729h2;
        c12286i2 = m9598q222;
        i23 = i29;
        interfaceC5042c2 = interfaceC5042c3;
        z12 = true;
        c5155q.m8537r();
        int i30222 = i21 << 9;
        AbstractC4759u.m7891l(interfaceC7738q, c0966e, c0253r03, z11, enumC11999d0222, c12286i2, z12, i23, f10, c0974m2, m9566I, interfaceC5042c2, C7723b.f31612z, c7729h3, c12292o2, c6928a, c5155q, ((i21 >> 3) & 14) | 24576 | ((i21 << 3) & 112) | (i21 & 896) | ((i21 >> 18) & 7168) | 1572864 | (i30222 & 29360128) | (i30222 & 234881024) | 805306368, 384 | ((i22 << 3) & 112) | ((i21 >> 9) & 7168) | 221184);
        c0974m3 = c0974m2;
        c0962a2 = m9566I;
        z10 = z11;
        z13 = z12;
        f11 = f10;
        c0253r04 = c0253r03;
        c12286i3 = c12286i2;
        i24 = i23;
        c7729h4 = c7729h3;
        c12292o3 = c12292o2;
        m8541v = c5155q.m8541v();
        if (m8541v == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0079  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m19526c(InterfaceC7738q interfaceC7738q, C0396I c0396i, C0253r0 c0253r0, InterfaceC0232h interfaceC0232h, C7728g c7728g, C12025m c12025m, boolean z8, InterfaceC5042c interfaceC5042c, C5155q c5155q, int i8, int i9) {
        InterfaceC7738q interfaceC7738q2;
        int i10;
        C0396I c0396i2;
        C0253r0 c0253r02;
        InterfaceC0232h interfaceC0232h2;
        int i11;
        InterfaceC7738q interfaceC7738q3;
        C0396I c0396i3;
        C0253r0 c0253r03;
        boolean m8520g;
        Object m8497O;
        C12025m c12025m2;
        int i12;
        boolean z9;
        InterfaceC0232h interfaceC0232h3;
        C7728g c7728g2;
        C12025m c12025m3;
        C7728g c7728g3;
        boolean z10;
        C0253r0 c0253r04;
        InterfaceC0232h interfaceC0232h4;
        C0396I c0396i4;
        InterfaceC7738q interfaceC7738q4;
        C5154p0 m8541v;
        int i13;
        int i14;
        c5155q.m8509a0(-740714857);
        int i15 = i9 & 1;
        if (i15 != 0) {
            i10 = i8 | 6;
            interfaceC7738q2 = interfaceC7738q;
        } else if ((i8 & 6) == 0) {
            interfaceC7738q2 = interfaceC7738q;
            i10 = (c5155q.m8520g(interfaceC7738q2) ? 4 : 2) | i8;
        } else {
            interfaceC7738q2 = interfaceC7738q;
            i10 = i8;
        }
        if ((i8 & 48) == 0) {
            if ((i9 & 2) == 0) {
                c0396i2 = c0396i;
                if (c5155q.m8520g(c0396i2)) {
                    i14 = 32;
                    i10 |= i14;
                }
            } else {
                c0396i2 = c0396i;
            }
            i14 = 16;
            i10 |= i14;
        } else {
            c0396i2 = c0396i;
        }
        int i16 = i9 & 4;
        if (i16 != 0) {
            i10 |= 384;
        } else if ((i8 & 384) == 0) {
            c0253r02 = c0253r0;
            i10 |= c5155q.m8520g(c0253r02) ? 256 : 128;
            int i17 = i10 | 3072;
            if ((i8 & 24576) != 0) {
                if ((i9 & 16) == 0) {
                    interfaceC0232h2 = interfaceC0232h;
                    if (c5155q.m8520g(interfaceC0232h2)) {
                        i13 = 16384;
                        i17 |= i13;
                    }
                } else {
                    interfaceC0232h2 = interfaceC0232h;
                }
                i13 = 8192;
                i17 |= i13;
            } else {
                interfaceC0232h2 = interfaceC0232h;
            }
            int i18 = 196608 | i17;
            if ((1572864 & i8) == 0) {
                i18 = 720896 | i17;
            }
            i11 = 12582912 | i18;
            if ((100663296 & i8) == 0) {
                i11 |= c5155q.m8524i(interfaceC5042c) ? 67108864 : 33554432;
            }
            if ((38347923 & i11) == 38347922 || !c5155q.m8487E()) {
                c5155q.m8502U();
                if ((i8 & 1) != 0 || c5155q.m8485C()) {
                    interfaceC7738q3 = i15 == 0 ? C7735n.f31624m : interfaceC7738q2;
                    if ((i9 & 2) == 0) {
                        c0396i3 = AbstractC0400M.m974a(0, 3, c5155q);
                        i11 &= -113;
                    } else {
                        c0396i3 = c0396i2;
                    }
                    if (i16 == 0) {
                        float f8 = 0;
                        c0253r03 = new C0253r0(f8, f8, f8, f8);
                    } else {
                        c0253r03 = c0253r02;
                    }
                    if ((i9 & 16) != 0) {
                        i11 &= -57345;
                        interfaceC0232h2 = AbstractC0240l.f808c;
                    }
                    C7728g c7728g4 = C7723b.f31611y;
                    C11405x m18411a = AbstractC11181e0.m18411a(c5155q);
                    m8520g = c5155q.m8520g(m18411a);
                    m8497O = c5155q.m8497O();
                    if (!m8520g || m8497O == C5145l.f20694a) {
                        m8497O = new C12025m(m18411a);
                        c5155q.m8525i0(m8497O);
                    }
                    c12025m2 = (C12025m) m8497O;
                    i12 = i11 & (-3670017);
                    z9 = true;
                    interfaceC0232h3 = interfaceC0232h2;
                    c7728g2 = c7728g4;
                } else {
                    c5155q.m8500S();
                    if ((i9 & 2) != 0) {
                        i11 &= -113;
                    }
                    if ((i9 & 16) != 0) {
                        i11 &= -57345;
                    }
                    z9 = z8;
                    i12 = i11 & (-3670017);
                    interfaceC7738q3 = interfaceC7738q2;
                    c0396i3 = c0396i2;
                    c0253r03 = c0253r02;
                    interfaceC0232h3 = interfaceC0232h2;
                    c7728g2 = c7728g;
                    c12025m2 = c12025m;
                }
                c5155q.m8537r();
                InterfaceC7738q interfaceC7738q5 = interfaceC7738q3;
                C0396I c0396i5 = c0396i3;
                C0253r0 c0253r05 = c0253r03;
                C12025m c12025m4 = c12025m2;
                boolean z11 = z9;
                AbstractC4759u.m7890k(interfaceC7738q5, c0396i5, c0253r05, false, true, c12025m4, z11, c7728g2, interfaceC0232h3, null, null, interfaceC5042c, c5155q, (i12 & 14) | 24576 | (i12 & 112) | (i12 & 896) | (i12 & 7168) | ((i12 >> 3) & 3670016) | ((i12 << 9) & 234881024) | ((i12 << 15) & 1879048192), (i12 >> 18) & 896, 3200);
                c12025m3 = c12025m4;
                c7728g3 = c7728g2;
                z10 = z11;
                c0253r04 = c0253r05;
                interfaceC0232h4 = interfaceC0232h3;
                c0396i4 = c0396i5;
                interfaceC7738q4 = interfaceC7738q5;
            } else {
                c5155q.m8500S();
                c7728g3 = c7728g;
                interfaceC7738q4 = interfaceC7738q2;
                c0396i4 = c0396i2;
                c0253r04 = c0253r02;
                interfaceC0232h4 = interfaceC0232h2;
                c12025m3 = c12025m;
                z10 = z8;
            }
            m8541v = c5155q.m8541v();
            if (m8541v == null) {
                m8541v.f20721d = new C0402b(interfaceC7738q4, c0396i4, c0253r04, interfaceC0232h4, c7728g3, c12025m3, z10, interfaceC5042c, i8, i9);
                return;
            }
            return;
        }
        c0253r02 = c0253r0;
        int i172 = i10 | 3072;
        if ((i8 & 24576) != 0) {
        }
        int i182 = 196608 | i172;
        if ((1572864 & i8) == 0) {
        }
        i11 = 12582912 | i182;
        if ((100663296 & i8) == 0) {
        }
        if ((38347923 & i11) == 38347922) {
        }
        c5155q.m8502U();
        if ((i8 & 1) != 0) {
        }
        if (i15 == 0) {
        }
        if ((i9 & 2) == 0) {
        }
        if (i16 == 0) {
        }
        if ((i9 & 16) != 0) {
        }
        C7728g c7728g42 = C7723b.f31611y;
        C11405x m18411a2 = AbstractC11181e0.m18411a(c5155q);
        m8520g = c5155q.m8520g(m18411a2);
        m8497O = c5155q.m8497O();
        if (!m8520g) {
        }
        m8497O = new C12025m(m18411a2);
        c5155q.m8525i0(m8497O);
        c12025m2 = (C12025m) m8497O;
        i12 = i11 & (-3670017);
        z9 = true;
        interfaceC0232h3 = interfaceC0232h2;
        c7728g2 = c7728g42;
        c5155q.m8537r();
        InterfaceC7738q interfaceC7738q52 = interfaceC7738q3;
        C0396I c0396i52 = c0396i3;
        C0253r0 c0253r052 = c0253r03;
        C12025m c12025m42 = c12025m2;
        boolean z112 = z9;
        AbstractC4759u.m7890k(interfaceC7738q52, c0396i52, c0253r052, false, true, c12025m42, z112, c7728g2, interfaceC0232h3, null, null, interfaceC5042c, c5155q, (i12 & 14) | 24576 | (i12 & 112) | (i12 & 896) | (i12 & 7168) | ((i12 >> 3) & 3670016) | ((i12 << 9) & 234881024) | ((i12 << 15) & 1879048192), (i12 >> 18) & 896, 3200);
        c12025m3 = c12025m42;
        c7728g3 = c7728g2;
        z10 = z112;
        c0253r04 = c0253r052;
        interfaceC0232h4 = interfaceC0232h3;
        c0396i4 = c0396i52;
        interfaceC7738q4 = interfaceC7738q52;
        m8541v = c5155q.m8541v();
        if (m8541v == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0093  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m19527d(InterfaceC7738q interfaceC7738q, C0396I c0396i, InterfaceC0251q0 interfaceC0251q0, boolean z8, InterfaceC0226e interfaceC0226e, C7729h c7729h, InterfaceC11990a0 interfaceC11990a0, boolean z9, InterfaceC5042c interfaceC5042c, C5155q c5155q, int i8, int i9) {
        InterfaceC7738q interfaceC7738q2;
        int i10;
        C0396I c0396i2;
        int i11;
        int i12;
        InterfaceC0251q0 interfaceC0251q02;
        int i13;
        boolean z10;
        int i14;
        InterfaceC0226e interfaceC0226e2;
        int i15;
        C7729h c7729h2;
        InterfaceC11990a0 interfaceC11990a02;
        int i16;
        int i17;
        InterfaceC7738q interfaceC7738q3;
        InterfaceC0251q0 interfaceC0251q03;
        C0396I c0396i3;
        InterfaceC0251q0 interfaceC0251q04;
        InterfaceC0226e interfaceC0226e3;
        C7729h c7729h3;
        InterfaceC11990a0 interfaceC11990a03;
        boolean z11;
        boolean z12;
        InterfaceC11990a0 interfaceC11990a04;
        boolean z13;
        C7729h c7729h4;
        InterfaceC0226e interfaceC0226e4;
        InterfaceC0251q0 interfaceC0251q05;
        C0396I c0396i4;
        InterfaceC7738q interfaceC7738q4;
        C5154p0 m8541v;
        int i18;
        c5155q.m8509a0(-1724297413);
        int i19 = i9 & 1;
        if (i19 != 0) {
            i10 = i8 | 6;
            interfaceC7738q2 = interfaceC7738q;
        } else if ((i8 & 6) == 0) {
            interfaceC7738q2 = interfaceC7738q;
            i10 = (c5155q.m8520g(interfaceC7738q2) ? 4 : 2) | i8;
        } else {
            interfaceC7738q2 = interfaceC7738q;
            i10 = i8;
        }
        if ((i9 & 2) == 0) {
            c0396i2 = c0396i;
            if (c5155q.m8520g(c0396i2)) {
                i11 = 32;
                int i20 = i10 | i11;
                i12 = i9 & 4;
                if (i12 == 0) {
                    i20 |= 384;
                } else if ((i8 & 384) == 0) {
                    interfaceC0251q02 = interfaceC0251q0;
                    i20 |= c5155q.m8520g(interfaceC0251q02) ? 256 : 128;
                    i13 = i9 & 8;
                    if (i13 != 0) {
                        i14 = i20 | 3072;
                        z10 = z8;
                    } else {
                        z10 = z8;
                        i14 = i20 | (c5155q.m8522h(z10) ? 2048 : 1024);
                    }
                    if ((i8 & 24576) == 0) {
                        if ((i9 & 16) == 0) {
                            interfaceC0226e2 = interfaceC0226e;
                            if (c5155q.m8520g(interfaceC0226e2)) {
                                i18 = 16384;
                                i14 |= i18;
                            }
                        } else {
                            interfaceC0226e2 = interfaceC0226e;
                        }
                        i18 = 8192;
                        i14 |= i18;
                    } else {
                        interfaceC0226e2 = interfaceC0226e;
                    }
                    i15 = i9 & 32;
                    if (i15 != 0) {
                        i14 |= 196608;
                    } else if ((196608 & i8) == 0) {
                        c7729h2 = c7729h;
                        i14 |= c5155q.m8520g(c7729h2) ? 131072 : 65536;
                        if ((i9 & 64) != 0) {
                            interfaceC11990a02 = interfaceC11990a0;
                            if (c5155q.m8520g(interfaceC11990a02)) {
                                i16 = 1048576;
                                i17 = i14 | i16 | 12582912 | (c5155q.m8524i(interfaceC5042c) ? 67108864 : 33554432);
                                if ((38347923 & i17) == 38347922 || !c5155q.m8487E()) {
                                    c5155q.m8502U();
                                    if ((i8 & 1) != 0 || c5155q.m8485C()) {
                                        interfaceC7738q3 = i19 != 0 ? C7735n.f31624m : interfaceC7738q2;
                                        if ((i9 & 2) != 0) {
                                            i17 &= -113;
                                            c0396i2 = AbstractC0400M.m974a(0, 3, c5155q);
                                        }
                                        if (i12 != 0) {
                                            float f8 = 0;
                                            interfaceC0251q03 = new C0253r0(f8, f8, f8, f8);
                                        } else {
                                            interfaceC0251q03 = interfaceC0251q02;
                                        }
                                        if (i13 != 0) {
                                            z10 = false;
                                        }
                                        if ((i9 & 16) != 0) {
                                            i17 &= -57345;
                                            interfaceC0226e2 = !z10 ? AbstractC0240l.f806a : AbstractC0240l.f807b;
                                        }
                                        if (i15 != 0) {
                                            c7729h2 = C7723b.f31608v;
                                        }
                                        if ((i9 & 64) != 0) {
                                            C11405x m18411a = AbstractC11181e0.m18411a(c5155q);
                                            boolean m8520g = c5155q.m8520g(m18411a);
                                            Object m8497O = c5155q.m8497O();
                                            if (m8520g || m8497O == C5145l.f20694a) {
                                                m8497O = new C12025m(m18411a);
                                                c5155q.m8525i0(m8497O);
                                            }
                                            interfaceC11990a02 = (C12025m) m8497O;
                                            i17 &= -3670017;
                                        }
                                        c0396i3 = c0396i2;
                                        interfaceC0251q04 = interfaceC0251q03;
                                        interfaceC0226e3 = interfaceC0226e2;
                                        c7729h3 = c7729h2;
                                        interfaceC11990a03 = interfaceC11990a02;
                                        z11 = true;
                                    } else {
                                        c5155q.m8500S();
                                        if ((i9 & 2) != 0) {
                                            i17 &= -113;
                                        }
                                        if ((i9 & 16) != 0) {
                                            i17 &= -57345;
                                        }
                                        if ((i9 & 64) != 0) {
                                            i17 &= -3670017;
                                        }
                                        interfaceC7738q3 = interfaceC7738q2;
                                        c0396i3 = c0396i2;
                                        interfaceC0251q04 = interfaceC0251q02;
                                        interfaceC0226e3 = interfaceC0226e2;
                                        c7729h3 = c7729h2;
                                        interfaceC11990a03 = interfaceC11990a02;
                                        z11 = z9;
                                    }
                                    int i21 = i17;
                                    boolean z14 = z10;
                                    c5155q.m8537r();
                                    AbstractC4759u.m7890k(interfaceC7738q3, c0396i3, interfaceC0251q04, z14, false, interfaceC11990a03, z11, null, null, c7729h3, interfaceC0226e3, interfaceC5042c, c5155q, (i21 & 14) | 24576 | (i21 & 112) | (i21 & 896) | (i21 & 7168) | ((i21 >> 3) & 458752) | 1572864, ((i21 >> 18) & 896) | ((i21 >> 15) & 14) | ((i21 >> 9) & 112), 896);
                                    z12 = z14;
                                    interfaceC11990a04 = interfaceC11990a03;
                                    z13 = z11;
                                    c7729h4 = c7729h3;
                                    interfaceC0226e4 = interfaceC0226e3;
                                    interfaceC0251q05 = interfaceC0251q04;
                                    c0396i4 = c0396i3;
                                    interfaceC7738q4 = interfaceC7738q3;
                                } else {
                                    c5155q.m8500S();
                                    interfaceC7738q4 = interfaceC7738q2;
                                    c0396i4 = c0396i2;
                                    interfaceC0251q05 = interfaceC0251q02;
                                    z12 = z10;
                                    interfaceC0226e4 = interfaceC0226e2;
                                    c7729h4 = c7729h2;
                                    interfaceC11990a04 = interfaceC11990a02;
                                    z13 = z9;
                                }
                                m8541v = c5155q.m8541v();
                                if (m8541v != null) {
                                    m8541v.f20721d = new C0403c(interfaceC7738q4, c0396i4, interfaceC0251q05, z12, interfaceC0226e4, c7729h4, interfaceC11990a04, z13, interfaceC5042c, i8, i9);
                                    return;
                                }
                                return;
                            }
                        } else {
                            interfaceC11990a02 = interfaceC11990a0;
                        }
                        i16 = 524288;
                        i17 = i14 | i16 | 12582912 | (c5155q.m8524i(interfaceC5042c) ? 67108864 : 33554432);
                        if ((38347923 & i17) == 38347922) {
                        }
                        c5155q.m8502U();
                        if ((i8 & 1) != 0) {
                        }
                        if (i19 != 0) {
                        }
                        if ((i9 & 2) != 0) {
                        }
                        if (i12 != 0) {
                        }
                        if (i13 != 0) {
                        }
                        if ((i9 & 16) != 0) {
                        }
                        if (i15 != 0) {
                        }
                        if ((i9 & 64) != 0) {
                        }
                        c0396i3 = c0396i2;
                        interfaceC0251q04 = interfaceC0251q03;
                        interfaceC0226e3 = interfaceC0226e2;
                        c7729h3 = c7729h2;
                        interfaceC11990a03 = interfaceC11990a02;
                        z11 = true;
                        int i212 = i17;
                        boolean z142 = z10;
                        c5155q.m8537r();
                        AbstractC4759u.m7890k(interfaceC7738q3, c0396i3, interfaceC0251q04, z142, false, interfaceC11990a03, z11, null, null, c7729h3, interfaceC0226e3, interfaceC5042c, c5155q, (i212 & 14) | 24576 | (i212 & 112) | (i212 & 896) | (i212 & 7168) | ((i212 >> 3) & 458752) | 1572864, ((i212 >> 18) & 896) | ((i212 >> 15) & 14) | ((i212 >> 9) & 112), 896);
                        z12 = z142;
                        interfaceC11990a04 = interfaceC11990a03;
                        z13 = z11;
                        c7729h4 = c7729h3;
                        interfaceC0226e4 = interfaceC0226e3;
                        interfaceC0251q05 = interfaceC0251q04;
                        c0396i4 = c0396i3;
                        interfaceC7738q4 = interfaceC7738q3;
                        m8541v = c5155q.m8541v();
                        if (m8541v != null) {
                        }
                    }
                    c7729h2 = c7729h;
                    if ((i9 & 64) != 0) {
                    }
                    i16 = 524288;
                    i17 = i14 | i16 | 12582912 | (c5155q.m8524i(interfaceC5042c) ? 67108864 : 33554432);
                    if ((38347923 & i17) == 38347922) {
                    }
                    c5155q.m8502U();
                    if ((i8 & 1) != 0) {
                    }
                    if (i19 != 0) {
                    }
                    if ((i9 & 2) != 0) {
                    }
                    if (i12 != 0) {
                    }
                    if (i13 != 0) {
                    }
                    if ((i9 & 16) != 0) {
                    }
                    if (i15 != 0) {
                    }
                    if ((i9 & 64) != 0) {
                    }
                    c0396i3 = c0396i2;
                    interfaceC0251q04 = interfaceC0251q03;
                    interfaceC0226e3 = interfaceC0226e2;
                    c7729h3 = c7729h2;
                    interfaceC11990a03 = interfaceC11990a02;
                    z11 = true;
                    int i2122 = i17;
                    boolean z1422 = z10;
                    c5155q.m8537r();
                    AbstractC4759u.m7890k(interfaceC7738q3, c0396i3, interfaceC0251q04, z1422, false, interfaceC11990a03, z11, null, null, c7729h3, interfaceC0226e3, interfaceC5042c, c5155q, (i2122 & 14) | 24576 | (i2122 & 112) | (i2122 & 896) | (i2122 & 7168) | ((i2122 >> 3) & 458752) | 1572864, ((i2122 >> 18) & 896) | ((i2122 >> 15) & 14) | ((i2122 >> 9) & 112), 896);
                    z12 = z1422;
                    interfaceC11990a04 = interfaceC11990a03;
                    z13 = z11;
                    c7729h4 = c7729h3;
                    interfaceC0226e4 = interfaceC0226e3;
                    interfaceC0251q05 = interfaceC0251q04;
                    c0396i4 = c0396i3;
                    interfaceC7738q4 = interfaceC7738q3;
                    m8541v = c5155q.m8541v();
                    if (m8541v != null) {
                    }
                }
                interfaceC0251q02 = interfaceC0251q0;
                i13 = i9 & 8;
                if (i13 != 0) {
                }
                if ((i8 & 24576) == 0) {
                }
                i15 = i9 & 32;
                if (i15 != 0) {
                }
                c7729h2 = c7729h;
                if ((i9 & 64) != 0) {
                }
                i16 = 524288;
                i17 = i14 | i16 | 12582912 | (c5155q.m8524i(interfaceC5042c) ? 67108864 : 33554432);
                if ((38347923 & i17) == 38347922) {
                }
                c5155q.m8502U();
                if ((i8 & 1) != 0) {
                }
                if (i19 != 0) {
                }
                if ((i9 & 2) != 0) {
                }
                if (i12 != 0) {
                }
                if (i13 != 0) {
                }
                if ((i9 & 16) != 0) {
                }
                if (i15 != 0) {
                }
                if ((i9 & 64) != 0) {
                }
                c0396i3 = c0396i2;
                interfaceC0251q04 = interfaceC0251q03;
                interfaceC0226e3 = interfaceC0226e2;
                c7729h3 = c7729h2;
                interfaceC11990a03 = interfaceC11990a02;
                z11 = true;
                int i21222 = i17;
                boolean z14222 = z10;
                c5155q.m8537r();
                AbstractC4759u.m7890k(interfaceC7738q3, c0396i3, interfaceC0251q04, z14222, false, interfaceC11990a03, z11, null, null, c7729h3, interfaceC0226e3, interfaceC5042c, c5155q, (i21222 & 14) | 24576 | (i21222 & 112) | (i21222 & 896) | (i21222 & 7168) | ((i21222 >> 3) & 458752) | 1572864, ((i21222 >> 18) & 896) | ((i21222 >> 15) & 14) | ((i21222 >> 9) & 112), 896);
                z12 = z14222;
                interfaceC11990a04 = interfaceC11990a03;
                z13 = z11;
                c7729h4 = c7729h3;
                interfaceC0226e4 = interfaceC0226e3;
                interfaceC0251q05 = interfaceC0251q04;
                c0396i4 = c0396i3;
                interfaceC7738q4 = interfaceC7738q3;
                m8541v = c5155q.m8541v();
                if (m8541v != null) {
                }
            }
        } else {
            c0396i2 = c0396i;
        }
        i11 = 16;
        int i202 = i10 | i11;
        i12 = i9 & 4;
        if (i12 == 0) {
        }
        interfaceC0251q02 = interfaceC0251q0;
        i13 = i9 & 8;
        if (i13 != 0) {
        }
        if ((i8 & 24576) == 0) {
        }
        i15 = i9 & 32;
        if (i15 != 0) {
        }
        c7729h2 = c7729h;
        if ((i9 & 64) != 0) {
        }
        i16 = 524288;
        i17 = i14 | i16 | 12582912 | (c5155q.m8524i(interfaceC5042c) ? 67108864 : 33554432);
        if ((38347923 & i17) == 38347922) {
        }
        c5155q.m8502U();
        if ((i8 & 1) != 0) {
        }
        if (i19 != 0) {
        }
        if ((i9 & 2) != 0) {
        }
        if (i12 != 0) {
        }
        if (i13 != 0) {
        }
        if ((i9 & 16) != 0) {
        }
        if (i15 != 0) {
        }
        if ((i9 & 64) != 0) {
        }
        c0396i3 = c0396i2;
        interfaceC0251q04 = interfaceC0251q03;
        interfaceC0226e3 = interfaceC0226e2;
        c7729h3 = c7729h2;
        interfaceC11990a03 = interfaceC11990a02;
        z11 = true;
        int i212222 = i17;
        boolean z142222 = z10;
        c5155q.m8537r();
        AbstractC4759u.m7890k(interfaceC7738q3, c0396i3, interfaceC0251q04, z142222, false, interfaceC11990a03, z11, null, null, c7729h3, interfaceC0226e3, interfaceC5042c, c5155q, (i212222 & 14) | 24576 | (i212222 & 112) | (i212222 & 896) | (i212222 & 7168) | ((i212222 >> 3) & 458752) | 1572864, ((i212222 >> 18) & 896) | ((i212222 >> 15) & 14) | ((i212222 >> 9) & 112), 896);
        z12 = z142222;
        interfaceC11990a04 = interfaceC11990a03;
        z13 = z11;
        c7729h4 = c7729h3;
        interfaceC0226e4 = interfaceC0226e3;
        interfaceC0251q05 = interfaceC0251q04;
        c0396i4 = c0396i3;
        interfaceC7738q4 = interfaceC7738q3;
        m8541v = c5155q.m8541v();
        if (m8541v != null) {
        }
    }

    /* renamed from: e */
    public static final void m19528e(C0966e c0966e, InterfaceC7738q interfaceC7738q, C0253r0 c0253r0, C0974m c0974m, int i8, float f8, C7728g c7728g, C12286i c12286i, boolean z8, InterfaceC5042c interfaceC5042c, C0962a c0962a, C12292o c12292o, C6928a c6928a, C5155q c5155q, int i9) {
        float f9;
        int i10;
        C0962a m9566I;
        int i11;
        C12286i c12286i2;
        C12292o c12292o2;
        C7728g c7728g2;
        C0974m c0974m2;
        boolean z9;
        C0974m c0974m3;
        C0962a c0962a2;
        C7728g c7728g3;
        C12292o c12292o3;
        boolean z10;
        float f10;
        C12286i c12286i3;
        c5155q.m8509a0(909160706);
        int i12 = i9 | (c5155q.m8520g(c0966e) ? 4 : 2) | (c5155q.m8520g(c0253r0) ? 256 : 128) | 911936512;
        int i13 = (c5155q.m8524i(interfaceC5042c) ? 4 : 2) | 3472;
        if ((306783379 & i12) == 306783378 && (i13 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
            c0974m3 = c0974m;
            f10 = f8;
            c7728g3 = c7728g;
            c12286i3 = c12286i;
            z10 = z8;
            c0962a2 = c0962a;
            c12292o3 = c12292o;
        } else {
            c5155q.m8502U();
            int i14 = i9 & 1;
            EnumC11999d0 enumC11999d0 = EnumC11999d0.f50656m;
            if (i14 == 0 || c5155q.m8485C()) {
                C0974m c0974m4 = C0974m.f3541a;
                f9 = 0;
                C7728g c7728g4 = C7723b.f31612z;
                C12286i m9598q = AbstractC5779a.m9598q(c0966e, c5155q, (i12 & 14) | 196608);
                i10 = i13 & (-113);
                m9566I = AbstractC5779a.m9566I(c0966e, enumC11999d0, c5155q, (i12 & 14) | 432);
                i11 = (-29360129) & i12;
                c12286i2 = m9598q;
                c12292o2 = C12292o.f51918a;
                c7728g2 = c7728g4;
                c0974m2 = c0974m4;
                z9 = true;
            } else {
                c5155q.m8500S();
                i11 = i12 & (-29360129);
                i10 = i13 & (-113);
                c0974m2 = c0974m;
                f9 = f8;
                c7728g2 = c7728g;
                c12286i2 = c12286i;
                z9 = z8;
                m9566I = c0962a;
                c12292o2 = c12292o;
            }
            c5155q.m8537r();
            AbstractC4759u.m7891l(interfaceC7738q, c0966e, c0253r0, false, enumC11999d0, c12286i2, z9, i8, f9, c0974m2, m9566I, interfaceC5042c, c7728g2, C7723b.f31609w, c12292o2, c6928a, c5155q, (i11 & 896) | ((i11 << 3) & 112) | 24582 | 920128512, ((i10 << 3) & 112) | 224640);
            c0974m3 = c0974m2;
            c0962a2 = m9566I;
            c7728g3 = c7728g2;
            c12292o3 = c12292o2;
            z10 = z9;
            f10 = f9;
            c12286i3 = c12286i2;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C0980s(c0966e, interfaceC7738q, c0253r0, c0974m3, i8, f10, c7728g3, c12286i3, z10, interfaceC5042c, c0962a2, c12292o3, c6928a, i9);
        }
    }

    /* renamed from: f */
    public static final C0436f m19529f(String str) {
        AbstractC5444k.m9028h(str, "name");
        return new C0436f(str);
    }

    /* renamed from: g */
    public static final Integer m19530g(int i8) {
        return new Integer(i8);
    }

    /* renamed from: h */
    public static C1332j m19531h(C1332j c1332j) {
        C1329g c1329g = c1332j.f4598m;
        c1329g.m2804c();
        return c1329g.f4590u > 0 ? c1332j : C1332j.f4597n;
    }

    /* renamed from: i */
    public static final int m19532i(float f8) {
        return Math.round((float) Math.ceil(f8));
    }

    /* renamed from: j */
    public static final float m19533j(float f8) {
        if (Float.isNaN(f8)) {
            return 1.0f;
        }
        return AbstractC3487a.m6300D(f8, 0.25f, 4.0f);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [I6.b] */
    /* renamed from: k */
    public static C1791b m19534k(final InterfaceC5042c... interfaceC5042cArr) {
        if (interfaceC5042cArr.length > 0) {
            return new Comparator() { // from class: I6.b
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    for (InterfaceC5042c interfaceC5042c : interfaceC5042cArr) {
                        int m19535l = AbstractC12295c.m19535l((Comparable) interfaceC5042c.mo350c(obj), (Comparable) interfaceC5042c.mo350c(obj2));
                        if (m19535l != 0) {
                            return m19535l;
                        }
                    }
                    return 0;
                }
            };
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    /* renamed from: l */
    public static int m19535l(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    /* renamed from: m */
    public static void m19536m(C12361B c12361b, String str, List list, C6928a c6928a, int i8) {
        int i9 = i8 & 2;
        C1157z<C12400v> c1157z = C1157z.f3959m;
        if (i9 != 0) {
            list = c1157z;
        }
        C12378T c12378t = c12361b.f52190f;
        c12378t.getClass();
        C0136j c0136j = new C0136j((C0135i) c12378t.m19620b(AbstractC8970b.m15040y(C0135i.class)), str, c6928a);
        for (C12383e c12383e : list) {
            ((LinkedHashMap) c0136j.f23364c).put(c12383e.f52272a, c12383e.f52273b);
        }
        for (C12400v c12400v : c1157z) {
            AbstractC5444k.m9028h(c12400v, "navDeepLink");
            ((ArrayList) c0136j.f23365d).add(c12400v);
        }
        c12361b.f52192h.add(c0136j.mo366a());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: n */
    public static long[] m19537n(Serializable serializable) {
        if (!(serializable instanceof int[])) {
            if (serializable instanceof long[]) {
                return (long[]) serializable;
            }
            return null;
        }
        int[] iArr = (int[]) serializable;
        long[] jArr = new long[iArr.length];
        for (int i8 = 0; i8 < iArr.length; i8++) {
            jArr[i8] = iArr[i8];
        }
        return jArr;
    }

    /* renamed from: o */
    public static final void m19538o(int i8, int i9) {
        if (i8 > i9) {
            throw new IndexOutOfBoundsException(AbstractC0203L.m510k(i8, i9, "toIndex (", ") is greater than size (", ")."));
        }
    }

    /* renamed from: p */
    public static AbstractC6201Y m19539p(Class cls) {
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            AbstractC5444k.m9027g(newInstance, "{\n            modelClass…).newInstance()\n        }");
            return (AbstractC6201Y) newInstance;
        } catch (IllegalAccessException e3) {
            throw new RuntimeException("Cannot create an instance of " + cls, e3);
        } catch (InstantiationException e8) {
            throw new RuntimeException("Cannot create an instance of " + cls, e8);
        } catch (NoSuchMethodException e9) {
            throw new RuntimeException("Cannot create an instance of " + cls, e9);
        }
    }

    /* renamed from: q */
    public static final C3208b m19540q(Enum[] enumArr) {
        AbstractC5444k.m9028h(enumArr, "entries");
        return new C3208b(enumArr);
    }

    /* renamed from: r */
    public static final double m19541r(String str) {
        AbstractC5444k.m9028h(str, "raw");
        Double m12381w0 = AbstractC7055v.m12381w0(AbstractC7049p.m12333E1(str).toString());
        if (m12381w0 != null) {
            return m12381w0.doubleValue();
        }
        return Double.MAX_VALUE;
    }

    /* renamed from: s */
    public static final C11428g m19542s() {
        C11428g c11428g = f51963h;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("Filled.DateRange", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        C5144k0 c5144k0 = new C5144k0(3);
        c5144k0.m8413q(9.0f, 11.0f);
        c5144k0.m8411o(7.0f, 11.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8421y(-2.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(13.0f, 11.0f);
        c5144k0.m8410n(-2.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8421y(-2.0f);
        c5144k0.m8405i();
        AbstractC0203L.m522w(c5144k0, 17.0f, 11.0f, -2.0f, 2.0f);
        c5144k0.m8410n(2.0f);
        c5144k0.m8421y(-2.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(19.0f, 4.0f);
        c5144k0.m8410n(-1.0f);
        c5144k0.m8411o(18.0f, 2.0f);
        c5144k0.m8410n(-2.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8411o(8.0f, 4.0f);
        c5144k0.m8411o(8.0f, 2.0f);
        c5144k0.m8411o(6.0f, 2.0f);
        c5144k0.m8421y(2.0f);
        c5144k0.m8411o(5.0f, 4.0f);
        c5144k0.m8407k(-1.11f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        c5144k0.m8411o(3.0f, 20.0f);
        c5144k0.m8407k(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
        c5144k0.m8410n(14.0f);
        c5144k0.m8407k(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        c5144k0.m8411o(21.0f, 6.0f);
        c5144k0.m8407k(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        c5144k0.m8405i();
        c5144k0.m8413q(19.0f, 20.0f);
        c5144k0.m8411o(5.0f, 20.0f);
        c5144k0.m8411o(5.0f, 9.0f);
        c5144k0.m8410n(14.0f);
        c5144k0.m8421y(11.0f);
        c5144k0.m8405i();
        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f51963h = m18651b;
        return m18651b;
    }

    /* renamed from: t */
    public static Set m19543t() {
        try {
            Object invoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (invoke == null) {
                return Collections.EMPTY_SET;
            }
            Set set = (Set) invoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.EMPTY_SET;
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.EMPTY_SET;
        }
    }

    /* renamed from: u */
    public static final long m19544u(KeyEvent keyEvent) {
        return AbstractC10108l.m16107J(keyEvent.getKeyCode());
    }

    /* renamed from: v */
    public static final C11428g m19545v() {
        C11428g c11428g = f51962g;
        if (c11428g != null) {
            return c11428g;
        }
        C11427f c11427f = new C11427f("AutoMirrored.Filled.KeyboardArrowRight", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        int i8 = AbstractC11418H.f48460a;
        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new C11436o(8.59f, 16.59f));
        arrayList.add(new C11435n(13.17f, 12.0f));
        arrayList.add(new C11435n(8.59f, 7.41f));
        arrayList.add(new C11435n(10.0f, 6.0f));
        arrayList.add(new C11443v(6.0f, 6.0f));
        arrayList.add(new C11443v(-6.0f, 6.0f));
        arrayList.add(new C11443v(-1.41f, -1.41f));
        arrayList.add(C11432k.f48571c);
        C11427f.m18650a(c11427f, arrayList, 0, c10525d0);
        C11428g m18651b = c11427f.m18651b();
        f51962g = m18651b;
        return m18651b;
    }

    /* renamed from: w */
    public static final int m19546w(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        if (action != 0) {
            return action != 1 ? 0 : 1;
        }
        return 2;
    }

    /* renamed from: x */
    public static C1985b m19547x(C1986c c1986c, SQLiteDatabase sQLiteDatabase) {
        AbstractC5444k.m9028h(c1986c, "refHolder");
        C1985b c1985b = c1986c.f7174a;
        if (c1985b != null && c1985b.f7173m.equals(sQLiteDatabase)) {
            return c1985b;
        }
        C1985b c1985b2 = new C1985b(sQLiteDatabase);
        c1986c.f7174a = c1985b2;
        return c1985b2;
    }

    /* renamed from: y */
    public static final boolean m19548y(C3625f c3625f) {
        int length = c3625f.f13147m.length();
        List list = c3625f.f13150p;
        if (list != null) {
            int size = list.size();
            for (int i8 = 0; i8 < size; i8++) {
                C3623d c3623d = (C3623d) list.get(i8);
                if ((c3623d.f13143a instanceof AbstractC3632m) && AbstractC3626g.m6749c(0, length, c3623d.f13144b, c3623d.f13145c)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: z */
    public static boolean m19549z(C1497g c1497g, C12476J c12476j) {
        AbstractC5444k.m9028h(c1497g, "request");
        int i8 = c12476j.f52603p;
        if (i8 != 200 && i8 != 410 && i8 != 414 && i8 != 501 && i8 != 203 && i8 != 204) {
            if (i8 != 307) {
                if (i8 != 308 && i8 != 404 && i8 != 405) {
                    switch (i8) {
                        case 300:
                        case 301:
                            break;
                        case 302:
                            break;
                        default:
                            return false;
                    }
                }
            }
            if (C12476J.m19737c("Expires", c12476j) == null && c12476j.m19738b().f52659c == -1 && !c12476j.m19738b().f52662f && !c12476j.m19738b().f52661e) {
                return false;
            }
        }
        return (c12476j.m19738b().f52658b || c1497g.m3220f().f52658b) ? false : true;
    }
}
