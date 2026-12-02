package p100L4;

import android.content.Context;
import com.anilili.data.model.WatchedFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import p002A1.C0027a;
import p005A4.AbstractC0165m;
import p019C1.C0433c;
import p019C1.C0436f;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.InterfaceC0906e;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.C1120B;
import p050F6.C1134c;
import p050F6.C1157z;
import p091K4.C2466i4;
import p091K4.EnumC2302W4;
import p093K6.InterfaceC2717d;
import p101L5.C2967i;
import p102L6.EnumC2975a;
import p119N6.C3208b;
import p129P.AbstractC3487a;
import p195W6.AbstractC5444k;
import p195W6.C5434a;
import p195W6.InterfaceC5440g;
import p213Y6.AbstractC5779a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p322k7.C9528m0;
import p322k7.InterfaceC9495S;
import p322k7.InterfaceC9519i;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p442z0.AbstractC12295c;

/* renamed from: L4.Q */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2840Q implements InterfaceC9519i, InterfaceC5440g {
    public C2840Q() {
        C2880c2 c2880c2 = C2880c2.f10210a;
    }

    @Override // p195W6.InterfaceC5440g
    /* renamed from: a */
    public final InterfaceC0906e mo5125a() {
        return new C5434a(2, 4, C2880c2.class, C2880c2.f10210a, "applyPreferences", "applyPreferences(Landroidx/datastore/preferences/core/Preferences;)V");
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof InterfaceC9519i) && (obj instanceof InterfaceC5440g)) {
            return mo5125a().equals(((InterfaceC5440g) obj).mo5125a());
        }
        return false;
    }

    public final int hashCode() {
        return mo5125a().hashCode();
    }

    /* JADX WARN: Code restructure failed: missing block: B:482:0x0c5d, code lost:
    
        if (r1 == null) goto L513;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:189:0x053c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x04e1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0ad2  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0ade  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0af1  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0b3e  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0b4f  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0b69  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x0bb7  */
    /* JADX WARN: Removed duplicated region for block: B:429:0x0bd1  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x0c74  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x0c8d  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x0ca6  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x0cbf  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x0cd7  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x0cab  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x0c92  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x0c79  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x0c3e  */
    /* JADX WARN: Removed duplicated region for block: B:486:0x0b3b  */
    /* JADX WARN: Removed duplicated region for block: B:487:0x0adb  */
    /* JADX WARN: Type inference failed for: r2v85, types: [k7.m0] */
    /* JADX WARN: Type inference failed for: r9v200 */
    /* JADX WARN: Type inference failed for: r9v201 */
    /* JADX WARN: Type inference failed for: r9v202, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v209, types: [F6.B] */
    /* JADX WARN: Type inference failed for: r9v212, types: [java.util.AbstractSet, java.util.TreeSet] */
    @Override // p322k7.InterfaceC9519i
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo2j(Object obj, InterfaceC2717d interfaceC2717d) {
        Object obj2;
        char c6;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        EnumC2926p enumC2926p;
        Object obj10;
        Object obj11;
        Object obj12;
        Object obj13;
        Object obj14;
        Object obj15;
        Object obj16;
        Object obj17;
        Object obj18;
        Object obj19;
        Object obj20;
        EnumC2938t enumC2938t;
        List m2347j0;
        List m12370s1;
        String str;
        ?? r9;
        String str2;
        String str3;
        String str4;
        String str5;
        EnumC2302W4 enumC2302W4;
        Object obj21;
        Object obj22;
        Object obj23;
        Object obj24;
        C0911j c0911j;
        Object obj25 = null;
        C0433c c0433c = (C0433c) obj;
        C2880c2 c2880c2 = C2880c2.f10210a;
        C9528m0 c9528m0 = C2880c2.f10234e;
        Boolean bool = (Boolean) c0433c.m1033c(C2880c2.f10307q2);
        AbstractC10303E.m16443G(bool != null ? bool.booleanValue() : true, c9528m0, null);
        C9528m0 c9528m02 = C2880c2.f10246g;
        Boolean bool2 = (Boolean) c0433c.m1033c(C2880c2.f10312r2);
        AbstractC10303E.m16443G(bool2 != null ? bool2.booleanValue() : true, c9528m02, null);
        C9528m0 c9528m03 = C2880c2.f10258i;
        Boolean bool3 = (Boolean) c0433c.m1033c(C2880c2.f10317s2);
        AbstractC10303E.m16443G(bool3 != null ? bool3.booleanValue() : false, c9528m03, null);
        C9528m0 c9528m04 = C2880c2.f10270k;
        String str6 = (String) c0433c.m1033c(C2880c2.f10322t2);
        if (str6 == null) {
            str6 = "";
        }
        c9528m04.getClass();
        c9528m04.m15773k(null, str6);
        C9528m0 c9528m05 = C2880c2.f10282m;
        Boolean bool4 = (Boolean) c0433c.m1033c(C2880c2.f10327u2);
        AbstractC10303E.m16443G(bool4 != null ? bool4.booleanValue() : true, c9528m05, null);
        C9528m0 c9528m06 = C2880c2.f10294o;
        Boolean bool5 = (Boolean) c0433c.m1033c(C2880c2.f10332v2);
        AbstractC10303E.m16443G(bool5 != null ? bool5.booleanValue() : true, c9528m06, null);
        C9528m0 c9528m07 = C2880c2.f10304q;
        Boolean bool6 = (Boolean) c0433c.m1033c(C2880c2.f10337w2);
        AbstractC10303E.m16443G(bool6 != null ? bool6.booleanValue() : true, c9528m07, null);
        C9528m0 c9528m08 = C2880c2.f10314s;
        Boolean bool7 = (Boolean) c0433c.m1033c(C2880c2.f10342x2);
        AbstractC10303E.m16443G(bool7 != null ? bool7.booleanValue() : false, c9528m08, null);
        C9528m0 c9528m09 = C2880c2.f10324u;
        Boolean bool8 = (Boolean) c0433c.m1033c(C2880c2.f10347y2);
        AbstractC10303E.m16443G(bool8 != null ? bool8.booleanValue() : true, c9528m09, null);
        C9528m0 c9528m010 = C2880c2.f10334w;
        Boolean bool9 = (Boolean) c0433c.m1033c(C2880c2.f10352z2);
        AbstractC10303E.m16443G(bool9 != null ? bool9.booleanValue() : true, c9528m010, null);
        C9528m0 c9528m011 = C2880c2.f10344y;
        Boolean bool10 = (Boolean) c0433c.m1033c(C2880c2.f10083A2);
        AbstractC10303E.m16443G(bool10 != null ? bool10.booleanValue() : false, c9528m011, null);
        C9528m0 c9528m012 = C2880c2.f10080A;
        Boolean bool11 = (Boolean) c0433c.m1033c(C2880c2.f10088B2);
        AbstractC10303E.m16443G(bool11 != null ? bool11.booleanValue() : false, c9528m012, null);
        C9528m0 c9528m013 = C2880c2.f10090C;
        Integer num = (Integer) c0433c.m1033c(C2880c2.f10093C2);
        Integer valueOf = Integer.valueOf(AbstractC3487a.m6301E(num != null ? num.intValue() : 80, 50, 95));
        c9528m013.getClass();
        c9528m013.m15773k(null, valueOf);
        C9528m0 c9528m014 = C2880c2.f10100E;
        Float f8 = (Float) c0433c.m1033c(C2880c2.f10098D2);
        Float valueOf2 = Float.valueOf(AbstractC12295c.m19533j(f8 != null ? f8.floatValue() : 1.0f));
        c9528m014.getClass();
        c9528m014.m15773k(null, valueOf2);
        C9528m0 c9528m015 = C2880c2.f10110G;
        Boolean bool12 = (Boolean) c0433c.m1033c(C2880c2.f10103E2);
        AbstractC10303E.m16443G(bool12 != null ? bool12.booleanValue() : true, c9528m015, null);
        C9528m0 c9528m016 = C2880c2.f10120I;
        Float f9 = (Float) c0433c.m1033c(C2880c2.f10108F2);
        Float valueOf3 = Float.valueOf(AbstractC12295c.m19533j(f9 != null ? f9.floatValue() : 2.0f));
        c9528m016.getClass();
        c9528m016.m15773k(null, valueOf3);
        C9528m0 c9528m017 = C2880c2.f10130K;
        Boolean bool13 = (Boolean) c0433c.m1033c(C2880c2.f10113G2);
        AbstractC10303E.m16443G(bool13 != null ? bool13.booleanValue() : true, c9528m017, null);
        C9528m0 c9528m018 = C2880c2.f10140M;
        Boolean bool14 = (Boolean) c0433c.m1033c(C2880c2.f10118H2);
        AbstractC10303E.m16443G(bool14 != null ? bool14.booleanValue() : false, c9528m018, null);
        C9528m0 c9528m019 = C2880c2.f10150O;
        Boolean bool15 = (Boolean) c0433c.m1033c(C2880c2.f10123I2);
        AbstractC10303E.m16443G(bool15 != null ? bool15.booleanValue() : false, c9528m019, null);
        C9528m0 c9528m020 = C2880c2.f10160Q;
        Boolean bool16 = (Boolean) c0433c.m1033c(C2880c2.f10128J2);
        AbstractC10303E.m16443G(bool16 != null ? bool16.booleanValue() : true, c9528m020, null);
        C9528m0 c9528m021 = C2880c2.f10211a0;
        C2792A c2792a = EnumC2798C.f9877p;
        String str7 = (String) c0433c.m1033c(C2880c2.f10133K2);
        c2792a.getClass();
        EnumC2798C m5108n = C2792A.m5108n(str7);
        c9528m021.getClass();
        c9528m021.m15773k(null, m5108n);
        C9528m0 c9528m022 = C2880c2.f10223c0;
        C2792A c2792a2 = EnumC2801D.f9892o;
        String str8 = (String) c0433c.m1033c(C2880c2.f10138L2);
        c2792a2.getClass();
        EnumC2801D m5109o = C2792A.m5109o(str8);
        c9528m022.getClass();
        c9528m022.m15773k(null, m5109o);
        C9528m0 c9528m023 = C2880c2.f10235e0;
        Boolean bool17 = (Boolean) c0433c.m1033c(C2880c2.f10143M2);
        AbstractC10303E.m16443G(bool17 != null ? bool17.booleanValue() : true, c9528m023, null);
        C9528m0 c9528m024 = C2880c2.f10247g0;
        Boolean bool18 = (Boolean) c0433c.m1033c(C2880c2.f10148N2);
        AbstractC10303E.m16443G(bool18 != null ? bool18.booleanValue() : false, c9528m024, null);
        C9528m0 c9528m025 = C2880c2.f10259i0;
        Boolean bool19 = (Boolean) c0433c.m1033c(C2880c2.f10153O2);
        AbstractC10303E.m16443G(bool19 != null ? bool19.booleanValue() : true, c9528m025, null);
        C9528m0 c9528m026 = C2880c2.f10271k0;
        Boolean bool20 = (Boolean) c0433c.m1033c(C2880c2.f10158P2);
        AbstractC10303E.m16443G(bool20 != null ? bool20.booleanValue() : true, c9528m026, null);
        C9528m0 c9528m027 = C2880c2.f10283m0;
        Boolean bool21 = (Boolean) c0433c.m1033c(C2880c2.f10163Q2);
        AbstractC10303E.m16443G(bool21 != null ? bool21.booleanValue() : false, c9528m027, null);
        Iterator it = EnumC2947w.f10651w.iterator();
        while (it.hasNext()) {
            EnumC2947w enumC2947w = (EnumC2947w) it.next();
            InterfaceC9495S interfaceC9495S = (InterfaceC9495S) AbstractC1125G.m2222a0(enumC2947w, C2880c2.f10295o0);
            Boolean bool22 = (Boolean) c0433c.m1033c((C0436f) AbstractC1125G.m2222a0(enumC2947w, C2880c2.f10168R2));
            Boolean valueOf4 = Boolean.valueOf(bool22 != null ? bool22.booleanValue() : enumC2947w.f10654o);
            C9528m0 c9528m028 = (C9528m0) interfaceC9495S;
            c9528m028.getClass();
            c9528m028.m15773k(null, valueOf4);
        }
        C9528m0 c9528m029 = C2880c2.f10305q0;
        Boolean bool23 = (Boolean) c0433c.m1033c(C2880c2.f10173S2);
        AbstractC10303E.m16443G(bool23 != null ? bool23.booleanValue() : true, c9528m029, null);
        C9528m0 c9528m030 = C2880c2.f10315s0;
        Boolean bool24 = (Boolean) c0433c.m1033c(C2880c2.f10178T2);
        AbstractC10303E.m16443G(bool24 != null ? bool24.booleanValue() : true, c9528m030, null);
        C9528m0 c9528m031 = C2880c2.f10325u0;
        Boolean bool25 = (Boolean) c0433c.m1033c(C2880c2.f10183U2);
        AbstractC10303E.m16443G(bool25 != null ? bool25.booleanValue() : false, c9528m031, null);
        C9528m0 c9528m032 = C2880c2.f10335w0;
        C2967i c2967i = EnumC2929q.f10580o;
        String str9 = (String) c0433c.m1033c(C2880c2.f10188V2);
        c2967i.getClass();
        C3208b c3208b = EnumC2929q.f10583r;
        C1134c m16464r = AbstractC10303E.m16464r(c3208b, c3208b);
        while (true) {
            if (!m16464r.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = m16464r.next();
            if (((EnumC2929q) obj2).f10584m.equals(str9)) {
                break;
            }
        }
        EnumC2929q enumC2929q = (EnumC2929q) obj2;
        if (enumC2929q == null) {
            enumC2929q = EnumC2929q.f10581p;
        }
        c9528m032.getClass();
        c9528m032.m15773k(null, enumC2929q);
        C9528m0 c9528m033 = C2880c2.f10345y0;
        Integer num2 = (Integer) c0433c.m1033c(C2880c2.f10193W2);
        int m6301E = num2 != null ? AbstractC3487a.m6301E(num2.intValue(), 0, 100) : 60;
        C0027a c0027a = EnumC2901i.f10444p;
        String str10 = (String) c0433c.m1033c(C2880c2.f10198X2);
        c0027a.getClass();
        Iterator it2 = EnumC2901i.f10447s.iterator();
        while (true) {
            if (!it2.hasNext()) {
                c6 = ',';
                obj3 = null;
                break;
            }
            obj3 = it2.next();
            c6 = ',';
            if (((EnumC2901i) obj3).f10448m.equals(str10)) {
                break;
            }
        }
        EnumC2901i enumC2901i = (EnumC2901i) obj3;
        if (enumC2901i == null) {
            enumC2901i = EnumC2901i.f10445q;
        }
        EnumC2901i enumC2901i2 = enumC2901i;
        Integer num3 = (Integer) c0433c.m1033c(C2880c2.f10203Y2);
        int m6301E2 = num3 != null ? AbstractC3487a.m6301E(num3.intValue(), 50, 200) : 100;
        Integer num4 = (Integer) c0433c.m1033c(C2880c2.f10208Z2);
        int m6301E3 = num4 != null ? AbstractC3487a.m6301E(num4.intValue(), 0, 100) : 100;
        Boolean bool26 = (Boolean) c0433c.m1033c(C2880c2.f10214a3);
        boolean booleanValue = bool26 != null ? bool26.booleanValue() : true;
        C2967i c2967i2 = EnumC2909k.f10486q;
        String str11 = (String) c0433c.m1033c(C2880c2.f10220b3);
        c2967i2.getClass();
        C3208b c3208b2 = EnumC2909k.f10489t;
        C1134c m16464r2 = AbstractC10303E.m16464r(c3208b2, c3208b2);
        while (true) {
            if (!m16464r2.hasNext()) {
                obj4 = null;
                break;
            }
            obj4 = m16464r2.next();
            if (((EnumC2909k) obj4).f10490m.equals(str11)) {
                break;
            }
        }
        EnumC2909k enumC2909k = (EnumC2909k) obj4;
        if (enumC2909k == null) {
            enumC2909k = EnumC2909k.f10487r;
        }
        Integer num5 = (Integer) c0433c.m1033c(C2880c2.f10226c3);
        int m6301E4 = num5 != null ? AbstractC3487a.m6301E(num5.intValue(), 0, 100) : 12;
        Integer num6 = (Integer) c0433c.m1033c(C2880c2.f10232d3);
        int m6301E5 = num6 != null ? AbstractC3487a.m6301E(num6.intValue(), 0, 100) : 50;
        C0027a c0027a2 = EnumC2913l.f10505o;
        String str12 = (String) c0433c.m1033c(C2880c2.f10238e3);
        c0027a2.getClass();
        Iterator it3 = EnumC2913l.f10509s.iterator();
        while (true) {
            if (!it3.hasNext()) {
                obj5 = null;
                break;
            }
            obj5 = it3.next();
            if (((EnumC2913l) obj5).f10510m.equals(str12)) {
                break;
            }
        }
        EnumC2913l enumC2913l = (EnumC2913l) obj5;
        if (enumC2913l == null) {
            enumC2913l = EnumC2913l.f10506p;
        }
        EnumC2913l enumC2913l2 = enumC2913l;
        C0027a c0027a3 = EnumC2920n.f10544p;
        String str13 = (String) c0433c.m1033c(C2880c2.f10244f3);
        c0027a3.getClass();
        Iterator it4 = EnumC2920n.f10547s.iterator();
        while (true) {
            if (!it4.hasNext()) {
                obj6 = null;
                break;
            }
            obj6 = it4.next();
            if (((EnumC2920n) obj6).f10548m.equals(str13)) {
                break;
            }
        }
        EnumC2920n enumC2920n = (EnumC2920n) obj6;
        if (enumC2920n == null) {
            enumC2920n = EnumC2920n.f10545q;
        }
        EnumC2920n enumC2920n2 = enumC2920n;
        C0027a c0027a4 = EnumC2905j.f10463o;
        String str14 = (String) c0433c.m1033c(C2880c2.f10250g3);
        c0027a4.getClass();
        Iterator it5 = EnumC2905j.f10468t.iterator();
        while (true) {
            if (!it5.hasNext()) {
                obj7 = null;
                break;
            }
            obj7 = it5.next();
            if (((EnumC2905j) obj7).f10469m.equals(str14)) {
                break;
            }
        }
        EnumC2905j enumC2905j = (EnumC2905j) obj7;
        if (enumC2905j == null) {
            enumC2905j = EnumC2905j.f10464p;
        }
        C2917m c2917m = new C2917m(m6301E, enumC2901i2, m6301E2, m6301E3, booleanValue, enumC2909k, m6301E4, m6301E5, enumC2913l2, enumC2920n2, enumC2905j);
        c9528m033.getClass();
        c9528m033.m15773k(null, c2917m);
        C9528m0 c9528m034 = C2880c2.f10081A0;
        String str15 = (String) c0433c.m1033c(C2880c2.f10256h3);
        if (str15 == null) {
            str15 = "";
        }
        List<String> m12369r1 = AbstractC7049p.m12369r1(str15, new char[]{c6}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (String str16 : m12369r1) {
            int m12351Z0 = AbstractC7049p.m12351Z0(str16, ':', 0, 6);
            if (m12351Z0 > 0 && m12351Z0 != AbstractC7049p.m12348W0(str16)) {
                String substring = str16.substring(0, m12351Z0);
                AbstractC5444k.m9027g(substring, "substring(...)");
                Integer m12394L0 = AbstractC7056w.m12394L0(substring);
                if (m12394L0 != null) {
                    if (m12394L0.intValue() <= 0) {
                        m12394L0 = null;
                    }
                    if (m12394L0 != null) {
                        String substring2 = str16.substring(m12351Z0 + 1);
                        AbstractC5444k.m9027g(substring2, "substring(...)");
                        Long m12395M0 = AbstractC7056w.m12395M0(substring2);
                        if (m12395M0 != null) {
                            c0911j = new C0911j(m12394L0, Long.valueOf(AbstractC3487a.m6303G(m12395M0.longValue(), -30000L, 30000L)));
                            if (c0911j == null) {
                                arrayList.add(c0911j);
                            }
                        }
                    }
                }
            }
            c0911j = null;
            if (c0911j == null) {
            }
        }
        Map m2232k0 = AbstractC1125G.m2232k0(arrayList);
        c9528m034.getClass();
        c9528m034.m15773k(null, m2232k0);
        C9528m0 c9528m035 = C2880c2.f10086B0;
        C0027a c0027a5 = EnumC2950x.f10659n;
        String str17 = (String) c0433c.m1033c(C2880c2.f10262i3);
        c0027a5.getClass();
        Iterator it6 = EnumC2950x.f10663r.iterator();
        while (true) {
            if (!it6.hasNext()) {
                obj8 = null;
                break;
            }
            obj8 = it6.next();
            if (((EnumC2950x) obj8).f10664m.equals(str17)) {
                break;
            }
        }
        EnumC2950x enumC2950x = (EnumC2950x) obj8;
        if (enumC2950x == null) {
            enumC2950x = EnumC2950x.f10660o;
        }
        c9528m035.getClass();
        c9528m035.m15773k(null, enumC2950x);
        C9528m0 c9528m036 = C2880c2.f10096D0;
        C0027a c0027a6 = EnumC2923o.f10555o;
        String str18 = (String) c0433c.m1033c(C2880c2.f10268j3);
        c0027a6.getClass();
        Iterator it7 = EnumC2923o.f10560t.iterator();
        while (true) {
            if (!it7.hasNext()) {
                obj9 = null;
                break;
            }
            obj9 = it7.next();
            if (((EnumC2923o) obj9).f10561m.equals(str18)) {
                break;
            }
        }
        EnumC2923o enumC2923o = (EnumC2923o) obj9;
        if (enumC2923o == null) {
            enumC2923o = EnumC2923o.f10556p;
        }
        c9528m036.getClass();
        c9528m036.m15773k(null, enumC2923o);
        C2880c2.f10106F0.m15772i(c0433c.m1033c(C2880c2.f10274k3));
        C9528m0 c9528m037 = C2880c2.f10111G0;
        Boolean bool27 = (Boolean) c0433c.m1033c(C2880c2.f10280l3);
        AbstractC10303E.m16443G(bool27 != null ? bool27.booleanValue() : false, c9528m037, null);
        C9528m0 c9528m038 = C2880c2.f10121I0;
        String str19 = (String) c0433c.m1033c(C2880c2.f10286m3);
        if (str19 != null) {
            EnumC2926p.f10567p.getClass();
            Iterator it8 = EnumC2926p.f10572u.iterator();
            while (true) {
                if (!it8.hasNext()) {
                    obj24 = null;
                    break;
                }
                obj24 = it8.next();
                if (((EnumC2926p) obj24).f10573m.equals(str19)) {
                    break;
                }
            }
            enumC2926p = (EnumC2926p) obj24;
            if (enumC2926p == null) {
                enumC2926p = EnumC2926p.f10569r;
            }
        } else {
            boolean z8 = AbstractC10102f.f43275g;
            boolean z9 = AbstractC10102f.f43276h;
            int i8 = AbstractC10102f.f43277i;
            enumC2926p = (z8 || z9 || (1 <= i8 && i8 < 193)) ? EnumC2926p.f10568q : EnumC2926p.f10569r;
        }
        c9528m038.getClass();
        c9528m038.m15773k(null, enumC2926p);
        C9528m0 c9528m039 = C2880c2.f10131K0;
        C2792A c2792a3 = EnumC2798C.f9877p;
        String str20 = (String) c0433c.m1033c(C2880c2.f10292n3);
        c2792a3.getClass();
        EnumC2798C m5108n2 = C2792A.m5108n(str20);
        c9528m039.getClass();
        c9528m039.m15773k(null, m5108n2);
        C9528m0 c9528m040 = C2880c2.f10141M0;
        C2792A c2792a4 = EnumC2801D.f9892o;
        String str21 = (String) c0433c.m1033c(C2880c2.f10298o3);
        c2792a4.getClass();
        EnumC2801D m5109o2 = C2792A.m5109o(str21);
        c9528m040.getClass();
        c9528m040.m15773k(null, m5109o2);
        C9528m0 c9528m041 = C2880c2.f10151O0;
        String str22 = (String) c0433c.m1033c(C2880c2.f10303p3);
        if (str22 == null) {
            str22 = "";
        }
        c9528m041.getClass();
        c9528m041.m15773k(null, str22);
        C9528m0 c9528m042 = C2880c2.f10161Q0;
        C0027a c0027a7 = EnumC2956z.f10680o;
        String str23 = (String) c0433c.m1033c(C2880c2.f10308q3);
        c0027a7.getClass();
        C3208b c3208b3 = EnumC2956z.f10683r;
        C1134c m16464r3 = AbstractC10303E.m16464r(c3208b3, c3208b3);
        while (true) {
            if (!m16464r3.hasNext()) {
                obj10 = null;
                break;
            }
            obj10 = m16464r3.next();
            if (((EnumC2956z) obj10).f10684m.equals(str23)) {
                break;
            }
        }
        EnumC2956z enumC2956z = (EnumC2956z) obj10;
        if (enumC2956z == null) {
            enumC2956z = EnumC2956z.f10681p;
        }
        c9528m042.getClass();
        c9528m042.m15773k(null, enumC2956z);
        C9528m0 c9528m043 = C2880c2.f10171S0;
        C0027a c0027a8 = EnumC2953y.f10669p;
        String str24 = (String) c0433c.m1033c(C2880c2.f10313r3);
        c0027a8.getClass();
        C3208b c3208b4 = EnumC2953y.f10672s;
        C1134c m16464r4 = AbstractC10303E.m16464r(c3208b4, c3208b4);
        while (true) {
            if (!m16464r4.hasNext()) {
                obj11 = null;
                break;
            }
            obj11 = m16464r4.next();
            if (((EnumC2953y) obj11).f10673m.equals(str24)) {
                break;
            }
        }
        EnumC2953y enumC2953y = (EnumC2953y) obj11;
        if (enumC2953y == null) {
            enumC2953y = EnumC2953y.f10670q;
        }
        c9528m043.getClass();
        c9528m043.m15773k(null, enumC2953y);
        C9528m0 c9528m044 = C2880c2.f10181U0;
        C2967i c2967i3 = EnumC2916l2.f10516p;
        String str25 = (String) c0433c.m1033c(C2880c2.f10318s3);
        c2967i3.getClass();
        C3208b c3208b5 = EnumC2916l2.f10520t;
        C1134c m16464r5 = AbstractC10303E.m16464r(c3208b5, c3208b5);
        while (true) {
            if (!m16464r5.hasNext()) {
                obj12 = null;
                break;
            }
            obj12 = m16464r5.next();
            if (((EnumC2916l2) obj12).f10521m.equals(str25)) {
                break;
            }
        }
        EnumC2916l2 enumC2916l2 = (EnumC2916l2) obj12;
        if (enumC2916l2 == null) {
            enumC2916l2 = EnumC2916l2.f10517q;
        }
        c9528m044.getClass();
        c9528m044.m15773k(null, enumC2916l2);
        C9528m0 c9528m045 = C2880c2.f10191W0;
        C2792A c2792a5 = EnumC2912k2.f10498p;
        String str26 = (String) c0433c.m1033c(C2880c2.f10323t3);
        c2792a5.getClass();
        C3208b c3208b6 = EnumC2912k2.f10501s;
        C1134c m16464r6 = AbstractC10303E.m16464r(c3208b6, c3208b6);
        while (true) {
            if (!m16464r6.hasNext()) {
                obj13 = null;
                break;
            }
            obj13 = m16464r6.next();
            if (((EnumC2912k2) obj13).f10502m.equals(str26)) {
                break;
            }
        }
        EnumC2912k2 enumC2912k2 = (EnumC2912k2) obj13;
        if (enumC2912k2 == null) {
            enumC2912k2 = EnumC2912k2.f10499q;
        }
        c9528m045.getClass();
        c9528m045.m15773k(null, enumC2912k2);
        C9528m0 c9528m046 = C2880c2.f10201Y0;
        Integer num7 = (Integer) c0433c.m1033c(C2880c2.f10328u3);
        Integer valueOf5 = Integer.valueOf(AbstractC3487a.m6301E(num7 != null ? num7.intValue() : 0, 0, 10));
        c9528m046.getClass();
        c9528m046.m15773k(null, valueOf5);
        C9528m0 c9528m047 = C2880c2.f10212a1;
        C2792A c2792a6 = EnumC2896g2.f10421p;
        String str27 = (String) c0433c.m1033c(C2880c2.f10333v3);
        c2792a6.getClass();
        C3208b c3208b7 = EnumC2896g2.f10425t;
        C1134c m16464r7 = AbstractC10303E.m16464r(c3208b7, c3208b7);
        while (true) {
            if (!m16464r7.hasNext()) {
                obj14 = null;
                break;
            }
            obj14 = m16464r7.next();
            if (((EnumC2896g2) obj14).f10426m.equals(str27)) {
                break;
            }
        }
        EnumC2896g2 enumC2896g2 = (EnumC2896g2) obj14;
        if (enumC2896g2 == null) {
            enumC2896g2 = EnumC2896g2.f10422q;
        }
        c9528m047.getClass();
        c9528m047.m15773k(null, enumC2896g2);
        C9528m0 c9528m048 = C2880c2.f10224c1;
        C2792A c2792a7 = EnumC2892f2.f10394p;
        String str28 = (String) c0433c.m1033c(C2880c2.f10338w3);
        c2792a7.getClass();
        c9528m048.m15772i(C2792A.m5110p(str28));
        C9528m0 c9528m049 = C2880c2.f10236e1;
        C2792A c2792a8 = EnumC2908j2.f10476p;
        String str29 = (String) c0433c.m1033c(C2880c2.f10343x3);
        c2792a8.getClass();
        C3208b c3208b8 = EnumC2908j2.f10482v;
        C1134c m16464r8 = AbstractC10303E.m16464r(c3208b8, c3208b8);
        while (true) {
            if (!m16464r8.hasNext()) {
                obj15 = null;
                break;
            }
            obj15 = m16464r8.next();
            if (((EnumC2908j2) obj15).f10483m.equals(str29)) {
                break;
            }
        }
        EnumC2908j2 enumC2908j2 = (EnumC2908j2) obj15;
        if (enumC2908j2 == null) {
            enumC2908j2 = EnumC2908j2.f10477q;
        }
        c9528m049.m15772i(enumC2908j2);
        C9528m0 c9528m050 = C2880c2.f10248g1;
        C2792A c2792a9 = EnumC2900h2.f10435q;
        String str30 = (String) c0433c.m1033c(C2880c2.f10348y3);
        c2792a9.getClass();
        C3208b c3208b9 = EnumC2900h2.f10439u;
        C1134c m16464r9 = AbstractC10303E.m16464r(c3208b9, c3208b9);
        while (true) {
            if (!m16464r9.hasNext()) {
                obj16 = null;
                break;
            }
            obj16 = m16464r9.next();
            if (((EnumC2900h2) obj16).f10440m.equals(str30)) {
                break;
            }
        }
        EnumC2900h2 enumC2900h2 = (EnumC2900h2) obj16;
        if (enumC2900h2 == null) {
            enumC2900h2 = EnumC2900h2.f10436r;
        }
        c9528m050.m15772i(enumC2900h2);
        C9528m0 c9528m051 = C2880c2.f10272k1;
        Boolean bool28 = (Boolean) c0433c.m1033c(C2880c2.f10353z3);
        c9528m051.m15772i(Boolean.valueOf(bool28 != null ? bool28.booleanValue() : false));
        C9528m0 c9528m052 = C2880c2.f10260i1;
        Integer num8 = (Integer) c0433c.m1033c(C2880c2.f10084A3);
        c9528m052.m15772i(Integer.valueOf(num8 != null ? num8.intValue() : -11743881));
        C9528m0 c9528m053 = C2880c2.f10284m1;
        Boolean bool29 = (Boolean) c0433c.m1033c(C2880c2.f10089B3);
        c9528m053.m15772i(Boolean.valueOf(bool29 != null ? bool29.booleanValue() : true));
        C9528m0 c9528m054 = C2880c2.f10296o1;
        C2967i c2967i4 = EnumC2893g.f10408p;
        String str31 = (String) c0433c.m1033c(C2880c2.f10094C3);
        c2967i4.getClass();
        c9528m054.m15772i(C2967i.m5253r(str31));
        C2880c2.f10306q1.m15772i(c0433c.m1033c(C2880c2.f10099D3));
        C2880c2.f10316s1.m15772i(c0433c.m1033c(C2880c2.f10104E3));
        C2880c2.f10326u1.m15772i(c0433c.m1033c(C2880c2.f10109F3));
        C9528m0 c9528m055 = C2880c2.f10336w1;
        C2967i c2967i5 = EnumC2869a.f10043q;
        String str32 = (String) c0433c.m1033c(C2880c2.f10114G3);
        c2967i5.getClass();
        c9528m055.m15772i(C2967i.m5252q(str32));
        C9528m0 c9528m056 = C2880c2.f10346y1;
        Boolean bool30 = (Boolean) c0433c.m1033c(C2880c2.f10119H3);
        c9528m056.m15772i(Boolean.valueOf(bool30 != null ? bool30.booleanValue() : true));
        C9528m0 c9528m057 = C2880c2.f10082A1;
        C0027a c0027a9 = EnumC2944v.f10632o;
        String str33 = (String) c0433c.m1033c(C2880c2.f10124I3);
        c0027a9.getClass();
        C3208b c3208b10 = EnumC2944v.f10637t;
        C1134c m16464r10 = AbstractC10303E.m16464r(c3208b10, c3208b10);
        while (true) {
            if (!m16464r10.hasNext()) {
                obj17 = null;
                break;
            }
            obj17 = m16464r10.next();
            if (((EnumC2944v) obj17).f10638m.equals(str33)) {
                break;
            }
        }
        EnumC2944v enumC2944v = (EnumC2944v) obj17;
        if (enumC2944v == null) {
            enumC2944v = EnumC2944v.f10633p;
        }
        c9528m057.m15772i(enumC2944v);
        C9528m0 c9528m058 = C2880c2.f10092C1;
        Boolean bool31 = (Boolean) c0433c.m1033c(C2880c2.f10129J3);
        c9528m058.m15772i(Boolean.valueOf(bool31 != null ? bool31.booleanValue() : false));
        Context context = C2880c2.f10228d;
        if (context != null) {
            AbstractC10102f.f43275g = AbstractC5779a.m9564E(context);
        }
        C9528m0 c9528m059 = C2880c2.f10102E1;
        C0027a c0027a10 = EnumC2935s.f10601p;
        String str34 = (String) c0433c.m1033c(C2880c2.f10134K3);
        c0027a10.getClass();
        c9528m059.m15772i(C0027a.m28h(str34));
        C9528m0 c9528m060 = C2880c2.f10112G1;
        C0027a c0027a11 = EnumC2932r.f10590o;
        String str35 = (String) c0433c.m1033c(C2880c2.f10139L3);
        c0027a11.getClass();
        C3208b c3208b11 = EnumC2932r.f10594s;
        C1134c m16464r11 = AbstractC10303E.m16464r(c3208b11, c3208b11);
        while (true) {
            if (!m16464r11.hasNext()) {
                obj18 = null;
                break;
            }
            obj18 = m16464r11.next();
            if (((EnumC2932r) obj18).f10595m.equals(str35)) {
                break;
            }
        }
        EnumC2932r enumC2932r = (EnumC2932r) obj18;
        if (enumC2932r == null) {
            enumC2932r = EnumC2932r.f10592q;
        }
        c9528m060.m15772i(enumC2932r);
        C9528m0 c9528m061 = C2880c2.f10122I1;
        Boolean bool32 = (Boolean) c0433c.m1033c(C2880c2.f10144M3);
        c9528m061.m15772i(Boolean.valueOf(bool32 != null ? bool32.booleanValue() : false));
        C9528m0 c9528m062 = C2880c2.f10132K1;
        C0027a c0027a12 = EnumC2938t.f10612n;
        String str36 = (String) c0433c.m1033c(C2880c2.f10149N3);
        c0027a12.getClass();
        C3208b c3208b12 = EnumC2938t.f10616r;
        C1134c m16464r12 = AbstractC10303E.m16464r(c3208b12, c3208b12);
        while (true) {
            if (!m16464r12.hasNext()) {
                obj19 = null;
                break;
            }
            obj19 = m16464r12.next();
            if (((EnumC2938t) obj19).f10617m.equals(str36)) {
                break;
            }
        }
        EnumC2938t enumC2938t2 = (EnumC2938t) obj19;
        if (enumC2938t2 == null) {
            enumC2938t2 = EnumC2938t.f10613o;
        }
        c9528m062.m15772i(enumC2938t2);
        C9528m0 c9528m063 = C2880c2.f10142M1;
        C2967i c2967i6 = EnumC2941u.f10622n;
        C0436f c0436f = C2880c2.f10154O3;
        String str37 = (String) c0433c.m1033c(c0436f);
        c2967i6.getClass();
        c9528m063.m15772i(C2967i.m5254t(str37));
        C9528m0 c9528m064 = C2880c2.f10152O1;
        String str38 = (String) c0433c.m1033c(C2880c2.f10159P3);
        if (str38 == null) {
            str38 = (String) c0433c.m1033c(c0436f);
        }
        c9528m064.m15772i(C2967i.m5254t(str38));
        C9528m0 c9528m065 = C2880c2.f10162Q1;
        C2967i c2967i7 = EnumC2807F.f9912n;
        String str39 = (String) c0433c.m1033c(C2880c2.f10164Q3);
        c2967i7.getClass();
        C3208b c3208b13 = EnumC2807F.f9916r;
        C1134c m16464r13 = AbstractC10303E.m16464r(c3208b13, c3208b13);
        while (true) {
            if (!m16464r13.hasNext()) {
                obj20 = null;
                break;
            }
            obj20 = m16464r13.next();
            if (((EnumC2807F) obj20).f9917m.equals(str39)) {
                break;
            }
        }
        EnumC2807F enumC2807F = (EnumC2807F) obj20;
        if (enumC2807F == null) {
            enumC2807F = EnumC2807F.f9913o;
        }
        c9528m065.m15772i(enumC2807F);
        C9528m0 c9528m066 = C2880c2.f10172S1;
        Boolean bool33 = (Boolean) c0433c.m1033c(C2880c2.f10169R3);
        c9528m066.m15772i(Boolean.valueOf(bool33 != null ? bool33.booleanValue() : false));
        C2880c2.f10182U1.m15772i(WatchedFilter.Companion.fromStored((String) c0433c.m1033c(C2880c2.f10174S3)));
        C9528m0 c9528m067 = C2880c2.f10192W1;
        String str40 = (String) c0433c.m1033c(C2880c2.f10179T3);
        if (str40 != null) {
            Iterator it9 = EnumC2938t.f10616r.iterator();
            while (true) {
                if (!it9.hasNext()) {
                    obj23 = null;
                    break;
                }
                obj23 = it9.next();
                if (AbstractC5444k.m9023c(((EnumC2938t) obj23).f10617m, str40)) {
                    break;
                }
            }
            enumC2938t = (EnumC2938t) obj23;
        } else {
            enumC2938t = null;
        }
        c9528m067.m15772i(enumC2938t);
        String str41 = (String) c0433c.m1033c(C2880c2.f10189V3);
        if (str41 != null) {
            if (AbstractC7049p.m12354c1(str41)) {
                str41 = null;
            }
            if (str41 != null) {
                m2347j0 = AbstractC7049p.m12370s1(str41, new String[]{","}, 0, 6);
                C2880c2.m5162f(m2347j0);
                String str42 = (String) c0433c.m1033c(C2880c2.f10194W3);
                m12370s1 = str42 == null ? AbstractC7049p.m12370s1(str42, new String[]{","}, 0, 6) : null;
                if (m12370s1 == null) {
                    m12370s1 = C1157z.f3959m;
                }
                C2880c2.m5160e(m12370s1);
                ?? r22 = C2880c2.f10231d2;
                str = (String) c0433c.m1033c(C2880c2.f10199X3);
                if (str == null) {
                    List m12370s12 = AbstractC7049p.m12370s1(str, new String[]{","}, 0, 6);
                    ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(m12370s12, 10));
                    Iterator it10 = m12370s12.iterator();
                    while (it10.hasNext()) {
                        AbstractC0165m.m382E((String) it10.next(), arrayList2);
                    }
                    r9 = new TreeSet();
                    AbstractC1145n.m2286t0(new String[0], r9);
                    int size = arrayList2.size();
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj26 = arrayList2.get(i9);
                        i9++;
                        if (((String) obj26).length() > 0) {
                            r9.add(obj26);
                        }
                    }
                } else {
                    r9 = 0;
                }
                if (r9 == 0) {
                    r9 = C1120B.f3914m;
                }
                r22.m15772i(r9);
                C9528m0 c9528m068 = C2880c2.f10243f2;
                str2 = (String) c0433c.m1033c(C2880c2.f10204Y3);
                if (str2 == null) {
                    str2 = "";
                }
                List<String> m12369r12 = AbstractC7049p.m12369r1(str2, new char[]{c6}, 0, 6);
                ArrayList arrayList3 = new ArrayList();
                for (String str43 : m12369r12) {
                    C2792A c2792a10 = EnumC2884d2.f10362p;
                    String obj27 = AbstractC7049p.m12333E1(str43).toString();
                    c2792a10.getClass();
                    AbstractC5444k.m9028h(obj27, "value");
                    Iterator it11 = EnumC2884d2.f10364r.iterator();
                    while (true) {
                        if (!it11.hasNext()) {
                            obj22 = null;
                            break;
                        }
                        obj22 = it11.next();
                        if (((EnumC2884d2) obj22).f10365m.equals(obj27)) {
                            break;
                        }
                    }
                    EnumC2884d2 enumC2884d2 = (EnumC2884d2) obj22;
                    if (enumC2884d2 != null) {
                        arrayList3.add(enumC2884d2);
                    }
                }
                c9528m068.m15772i(AbstractC1147p.m2337w1(arrayList3));
                C9528m0 c9528m069 = C2880c2.f10255h2;
                str3 = (String) c0433c.m1033c(C2880c2.f10209Z3);
                if (str3 == null) {
                    str3 = "";
                }
                List<String> m12369r13 = AbstractC7049p.m12369r1(str3, new char[]{c6}, 0, 6);
                ArrayList arrayList4 = new ArrayList();
                for (String str44 : m12369r13) {
                    C2792A c2792a11 = EnumC2795B.f9859p;
                    String obj28 = AbstractC7049p.m12333E1(str44).toString();
                    c2792a11.getClass();
                    AbstractC5444k.m9028h(obj28, "value");
                    Iterator it12 = EnumC2795B.f9868y.iterator();
                    while (true) {
                        if (!it12.hasNext()) {
                            obj21 = null;
                            break;
                        }
                        obj21 = it12.next();
                        if (((EnumC2795B) obj21).f9869m.equals(obj28)) {
                            break;
                        }
                    }
                    EnumC2795B enumC2795B = (EnumC2795B) obj21;
                    if (enumC2795B != null) {
                        arrayList4.add(enumC2795B);
                    }
                }
                c9528m069.m15772i(AbstractC1147p.m2337w1(arrayList4));
                C9528m0 c9528m070 = C2880c2.f10267j2;
                str4 = (String) c0433c.m1033c(C2880c2.f10215a4);
                if (str4 != null || AbstractC7049p.m12354c1(str4)) {
                    str4 = null;
                }
                c9528m070.m15772i(str4);
                C9528m0 c9528m071 = C2880c2.f10279l2;
                C0027a c0027a13 = EnumC2302W4.f8336r;
                str5 = (String) c0433c.m1033c(C2880c2.f10221b4);
                c0027a13.getClass();
                if (str5 != null) {
                    C3208b c3208b14 = EnumC2302W4.f8342x;
                    C1134c m16464r14 = AbstractC10303E.m16464r(c3208b14, c3208b14);
                    while (true) {
                        if (!m16464r14.hasNext()) {
                            break;
                        }
                        Object next = m16464r14.next();
                        if (((EnumC2302W4) next).f8343m.equals(str5)) {
                            obj25 = next;
                            break;
                        }
                    }
                    enumC2302W4 = (EnumC2302W4) obj25;
                }
                enumC2302W4 = EnumC2302W4.f8337s;
                C2466i4 c2466i4 = C2466i4.f8928b;
                C2466i4.m4683e(enumC2302W4);
                c9528m071.m15772i(enumC2302W4);
                C9528m0 c9528m072 = C2880c2.f10170S;
                Boolean bool34 = (Boolean) c0433c.m1033c(C2880c2.f10233d4);
                c9528m072.m15772i(Boolean.valueOf(bool34 == null ? bool34.booleanValue() : true));
                C9528m0 c9528m073 = C2880c2.f10180U;
                Boolean bool35 = (Boolean) c0433c.m1033c(C2880c2.f10239e4);
                c9528m073.m15772i(Boolean.valueOf(bool35 == null ? bool35.booleanValue() : true));
                C9528m0 c9528m074 = C2880c2.f10190W;
                Boolean bool36 = (Boolean) c0433c.m1033c(C2880c2.f10245f4);
                c9528m074.m15772i(Boolean.valueOf(bool36 == null ? bool36.booleanValue() : true));
                C9528m0 c9528m075 = C2880c2.f10200Y;
                Boolean bool37 = (Boolean) c0433c.m1033c(C2880c2.f10251g4);
                c9528m075.m15772i(Boolean.valueOf(bool37 != null ? bool37.booleanValue() : true));
                C9528m0 c9528m076 = C2880c2.f10202Y1;
                String str45 = (String) c0433c.m1033c(C2880c2.f10227c4);
                c9528m076.m15772i(str45 != null ? str45 : "");
                C2880c2.f10302p2.m15772i(Boolean.TRUE);
                C0900B c0900b = C0900B.f3255a;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                return c0900b;
            }
        }
        String str46 = (String) c0433c.m1033c(C2880c2.f10184U3);
        if (str46 == null || AbstractC7049p.m12354c1(str46)) {
            str46 = null;
        }
        m2347j0 = AbstractC1148q.m2347j0(str46);
        C2880c2.m5162f(m2347j0);
        String str422 = (String) c0433c.m1033c(C2880c2.f10194W3);
        if (str422 == null) {
        }
        if (m12370s1 == null) {
        }
        C2880c2.m5160e(m12370s1);
        ?? r222 = C2880c2.f10231d2;
        str = (String) c0433c.m1033c(C2880c2.f10199X3);
        if (str == null) {
        }
        if (r9 == 0) {
        }
        r222.m15772i(r9);
        C9528m0 c9528m0682 = C2880c2.f10243f2;
        str2 = (String) c0433c.m1033c(C2880c2.f10204Y3);
        if (str2 == null) {
        }
        List<String> m12369r122 = AbstractC7049p.m12369r1(str2, new char[]{c6}, 0, 6);
        ArrayList arrayList32 = new ArrayList();
        while (r8.hasNext()) {
        }
        c9528m0682.m15772i(AbstractC1147p.m2337w1(arrayList32));
        C9528m0 c9528m0692 = C2880c2.f10255h2;
        str3 = (String) c0433c.m1033c(C2880c2.f10209Z3);
        if (str3 == null) {
        }
        List<String> m12369r132 = AbstractC7049p.m12369r1(str3, new char[]{c6}, 0, 6);
        ArrayList arrayList42 = new ArrayList();
        while (r1.hasNext()) {
        }
        c9528m0692.m15772i(AbstractC1147p.m2337w1(arrayList42));
        C9528m0 c9528m0702 = C2880c2.f10267j2;
        str4 = (String) c0433c.m1033c(C2880c2.f10215a4);
        if (str4 != null) {
        }
        str4 = null;
        c9528m0702.m15772i(str4);
        C9528m0 c9528m0712 = C2880c2.f10279l2;
        C0027a c0027a132 = EnumC2302W4.f8336r;
        str5 = (String) c0433c.m1033c(C2880c2.f10221b4);
        c0027a132.getClass();
        if (str5 != null) {
        }
        enumC2302W4 = EnumC2302W4.f8337s;
        C2466i4 c2466i42 = C2466i4.f8928b;
        C2466i4.m4683e(enumC2302W4);
        c9528m0712.m15772i(enumC2302W4);
        C9528m0 c9528m0722 = C2880c2.f10170S;
        Boolean bool342 = (Boolean) c0433c.m1033c(C2880c2.f10233d4);
        c9528m0722.m15772i(Boolean.valueOf(bool342 == null ? bool342.booleanValue() : true));
        C9528m0 c9528m0732 = C2880c2.f10180U;
        Boolean bool352 = (Boolean) c0433c.m1033c(C2880c2.f10239e4);
        c9528m0732.m15772i(Boolean.valueOf(bool352 == null ? bool352.booleanValue() : true));
        C9528m0 c9528m0742 = C2880c2.f10190W;
        Boolean bool362 = (Boolean) c0433c.m1033c(C2880c2.f10245f4);
        c9528m0742.m15772i(Boolean.valueOf(bool362 == null ? bool362.booleanValue() : true));
        C9528m0 c9528m0752 = C2880c2.f10200Y;
        Boolean bool372 = (Boolean) c0433c.m1033c(C2880c2.f10251g4);
        c9528m0752.m15772i(Boolean.valueOf(bool372 != null ? bool372.booleanValue() : true));
        C9528m0 c9528m0762 = C2880c2.f10202Y1;
        String str452 = (String) c0433c.m1033c(C2880c2.f10227c4);
        c9528m0762.m15772i(str452 != null ? str452 : "");
        C2880c2.f10302p2.m15772i(Boolean.TRUE);
        C0900B c0900b2 = C0900B.f3255a;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        return c0900b2;
    }
}
