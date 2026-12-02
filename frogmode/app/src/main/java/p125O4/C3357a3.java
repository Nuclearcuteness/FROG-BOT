package p125O4;

import android.content.Context;
import android.net.Uri;
import com.anilili.data.model.SubtitleItem;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p005A4.C0158f;
import p005A4.C0163k;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p117N4.C3173d;
import p152R6.AbstractC4000l;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7055v;
import p266e7.AbstractC7056w;
import p293h7.AbstractC7635F;
import p293h7.C7643J;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7641I;

/* renamed from: O4.a3 */
/* loaded from: classes3.dex */
public final class C3357a3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f12097q;

    /* renamed from: r */
    public /* synthetic */ Object f12098r;

    /* renamed from: s */
    public final /* synthetic */ Context f12099s;

    /* renamed from: t */
    public final /* synthetic */ C3281H2 f12100t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3357a3(Context context, C3281H2 c3281h2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f12099s = context;
        this.f12100t = c3281h2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3357a3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3357a3 c3357a3 = new C3357a3(this.f12099s, this.f12100t, interfaceC2717d);
        c3357a3.f12098r = obj;
        return c3357a3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:138:0x03e0, code lost:
    
        if (r6 == null) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x042e, code lost:
    
        if (r6 == null) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:283:0x0054, code lost:
    
        if (r11 == r6) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0353 A[LOOP:9: B:114:0x0351->B:115:0x0353, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x049e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:269:0x07be  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x016c A[LOOP:2: B:48:0x016a->B:49:0x016c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0181 A[LOOP:3: B:52:0x017f->B:53:0x0181, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x019b A[LOOP:4: B:56:0x0199->B:57:0x019b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x006b  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC7641I m13224e;
        Object m13329C;
        Object mo13253A;
        String str;
        String str2;
        Context context;
        C3281H2 c3281h2;
        C3339W1 c3339w1;
        C3358b c3358b;
        Iterator it;
        C3281H2 c3281h22;
        C0911j c0911j;
        String str3;
        String str4;
        Object obj2;
        Integer m12394L0;
        int intValue;
        Double m12381w0;
        C0911j c0911j2;
        List list;
        C0911j c0911j3;
        int size;
        int i8;
        int size2;
        int i9;
        int size3;
        int i10;
        Iterator it2;
        String str5;
        String str6;
        String m12326f;
        String m12326f2;
        char c6;
        int size4;
        int i11;
        int size5;
        int i12;
        int size6;
        char c8 = '\n';
        int i13 = 0;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i14 = this.f12097q;
        C3281H2 c3281h23 = this.f12100t;
        Throwable th = null;
        Context context2 = this.f12099s;
        if (i14 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f12098r;
            C7643J m13224e2 = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C3352Z2(context2, c3281h23, null), 3);
            m13224e = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C3348Y2(context2, c3281h23, null), 3);
            this.f12098r = m13224e;
            this.f12097q = 1;
            m13329C = m13224e2.m13329C(this);
        } else {
            if (i14 != 1) {
                if (i14 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) this.f12098r;
                AbstractC4759u.m7881Y(obj);
                mo13253A = obj;
                str2 = (String) mo13253A;
                if (str2 != null) {
                    throw new IOException("The dialogue track has no address.");
                }
                List list2 = AbstractC3362b3.f12114a;
                AbstractC5444k.m9028h(str, "base");
                InterfaceC3344X2 m6005i = AbstractC3362b3.m6005i(str);
                InterfaceC3344X2 m6005i2 = AbstractC3362b3.m6005i(str2);
                String str7 = "";
                if ((m6005i instanceof C3358b) || (m6005i2 instanceof C3358b)) {
                    context = context2;
                    List m2345h0 = AbstractC1148q.m2345h0(m6005i, m6005i2);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : m2345h0) {
                        if (obj3 instanceof C3358b) {
                            arrayList.add(obj3);
                        }
                    }
                    C3358b c3358b2 = (C3358b) AbstractC1147p.m2299K0(arrayList);
                    C0911j c0911j4 = c3358b2.f12102b;
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it3 = AbstractC1148q.m2345h0(new C0911j(m6005i, "A_"), new C0911j(m6005i2, "B_")).iterator();
                    while (true) {
                        boolean hasNext = it3.hasNext();
                        List list3 = AbstractC3362b3.f12116c;
                        String str8 = "ROOT";
                        if (hasNext) {
                            C0911j c0911j5 = (C0911j) it3.next();
                            InterfaceC3344X2 interfaceC3344X2 = (InterfaceC3344X2) c0911j5.f3268m;
                            String str9 = (String) c0911j5.f3269n;
                            if (interfaceC3344X2 instanceof C3358b) {
                                if (c0911j4 == null || interfaceC3344X2 == c3358b2) {
                                    it = it3;
                                    c3281h22 = c3281h23;
                                    c0911j2 = c0911j4;
                                    list = list3;
                                    c3358b = c3358b2;
                                } else {
                                    C0911j c0911j6 = ((C3358b) interfaceC3344X2).f12102b;
                                    if (c0911j6 == null) {
                                        it = it3;
                                        list = list3;
                                        c0911j6 = new C0911j(384, 288);
                                    } else {
                                        it = it3;
                                        list = list3;
                                    }
                                    c3358b = c3358b2;
                                    double intValue2 = ((Number) c0911j4.f3268m).intValue() / ((Number) c0911j6.f3268m).doubleValue();
                                    Double valueOf = Double.valueOf(intValue2);
                                    c3281h22 = c3281h23;
                                    c0911j2 = c0911j4;
                                    double intValue3 = ((Number) c0911j4.f3269n).intValue() / ((Number) c0911j6.f3269n).doubleValue();
                                    C0911j c0911j7 = new C0911j(valueOf, Double.valueOf(intValue3));
                                    if (intValue2 != 1.0d || intValue3 != 1.0d) {
                                        c0911j3 = c0911j7;
                                        C3358b c3358b3 = (C3358b) interfaceC3344X2;
                                        ArrayList arrayList4 = c3358b3.f12103c;
                                        ArrayList arrayList5 = new ArrayList();
                                        size = arrayList4.size();
                                        i8 = 0;
                                        while (i8 < size) {
                                            Object obj4 = arrayList4.get(i8);
                                            i8++;
                                            ArrayList arrayList6 = arrayList4;
                                            String str10 = (String) ((Map) obj4).get("name");
                                            if (str10 != null) {
                                                arrayList5.add(str10);
                                            }
                                            arrayList4 = arrayList6;
                                        }
                                        Set m2337w1 = AbstractC1147p.m2337w1(arrayList5);
                                        ArrayList arrayList7 = c3358b3.f12103c;
                                        size2 = arrayList7.size();
                                        i9 = 0;
                                        while (i9 < size2) {
                                            Object obj5 = arrayList7.get(i9);
                                            i9++;
                                            arrayList2.add(AbstractC3362b3.m5999c((Map) obj5, str9, c0911j3));
                                        }
                                        ArrayList arrayList8 = c3358b3.f12104d;
                                        size3 = arrayList8.size();
                                        i10 = 0;
                                        while (i10 < size3) {
                                            Object obj6 = arrayList8.get(i10);
                                            int i15 = i10 + 1;
                                            Map map = (Map) obj6;
                                            List list4 = list;
                                            ArrayList arrayList9 = arrayList8;
                                            int i16 = size3;
                                            ArrayList arrayList10 = new ArrayList(AbstractC1149r.m2354q0(list4, 10));
                                            Iterator it4 = list4.iterator();
                                            while (it4.hasNext()) {
                                                String str11 = (String) it4.next();
                                                Locale locale = Locale.ROOT;
                                                String m516q = AbstractC0203L.m516q(locale, str8, str11, locale, "toLowerCase(...)");
                                                String str12 = (String) map.get(m516q);
                                                if (str12 == null) {
                                                    str12 = str7;
                                                }
                                                switch (m516q.hashCode()) {
                                                    case 3556653:
                                                        it2 = it4;
                                                        str5 = str8;
                                                        str6 = str7;
                                                        if (m516q.equals("text")) {
                                                            m12326f = AbstractC3362b3.f12120g.m12326f(new C0163k(m2337w1, 12, str9), str12);
                                                            if (c0911j3 != null && (m12326f2 = AbstractC3362b3.f12121h.m12326f(new C0158f(18, c0911j3), m12326f)) != null) {
                                                                str12 = m12326f2;
                                                                break;
                                                            }
                                                            str12 = m12326f;
                                                            break;
                                                        } else {
                                                            break;
                                                        }
                                                        break;
                                                    case 102749521:
                                                        it2 = it4;
                                                        str5 = str8;
                                                        str6 = str7;
                                                        if (m516q.equals("layer")) {
                                                            if (str12.length() != 0) {
                                                                break;
                                                            }
                                                            str12 = "0";
                                                            break;
                                                        } else {
                                                            break;
                                                        }
                                                    case 109780401:
                                                        it2 = it4;
                                                        str5 = str8;
                                                        str6 = str7;
                                                        if (m516q.equals("style")) {
                                                            if (str12.length() == 0) {
                                                                str12 = "Default";
                                                            }
                                                            str12 = AbstractC5147m.m8442m(str9, AbstractC7049p.m12363l1(str12, "*"));
                                                            break;
                                                        } else {
                                                            break;
                                                        }
                                                    case 839135358:
                                                        it2 = it4;
                                                        str5 = str8;
                                                        str6 = str7;
                                                        if (!m516q.equals("marginl")) {
                                                            break;
                                                        }
                                                        if (c0911j3 != null) {
                                                            m12326f = AbstractC3362b3.m6007k(((Number) c0911j3.f3268m).doubleValue(), str12.length() == 0 ? "0" : str12);
                                                            break;
                                                        }
                                                        if (str12.length() != 0) {
                                                            break;
                                                        }
                                                        str12 = "0";
                                                        break;
                                                    case 839135364:
                                                        it2 = it4;
                                                        str5 = str8;
                                                        str6 = str7;
                                                        if (!m516q.equals("marginr")) {
                                                            break;
                                                        }
                                                        if (c0911j3 != null) {
                                                        }
                                                        if (str12.length() != 0) {
                                                        }
                                                        str12 = "0";
                                                        break;
                                                    case 839135368:
                                                        if (m516q.equals("marginv")) {
                                                            if (c0911j3 != null) {
                                                                it2 = it4;
                                                                str5 = str8;
                                                                str6 = str7;
                                                                m12326f = AbstractC3362b3.m6007k(((Number) c0911j3.f3269n).doubleValue(), str12.length() == 0 ? "0" : str12);
                                                                break;
                                                            } else {
                                                                it2 = it4;
                                                                str5 = str8;
                                                                str6 = str7;
                                                            }
                                                            if (str12.length() != 0) {
                                                                break;
                                                            }
                                                            str12 = "0";
                                                            break;
                                                        }
                                                    default:
                                                        it2 = it4;
                                                        str5 = str8;
                                                        str6 = str7;
                                                        break;
                                                }
                                                arrayList10.add(str12);
                                                it4 = it2;
                                                str7 = str6;
                                                str8 = str5;
                                            }
                                            arrayList3.add("Dialogue: " + AbstractC1147p.m2306R0(arrayList10, ",", null, null, 0, null, null, 62));
                                            i10 = i15;
                                            arrayList8 = arrayList9;
                                            size3 = i16;
                                            str7 = str7;
                                            str8 = str8;
                                        }
                                        str3 = str7;
                                        c0911j = c0911j2;
                                    }
                                }
                                c0911j3 = null;
                                C3358b c3358b32 = (C3358b) interfaceC3344X2;
                                ArrayList arrayList42 = c3358b32.f12103c;
                                ArrayList arrayList52 = new ArrayList();
                                size = arrayList42.size();
                                i8 = 0;
                                while (i8 < size) {
                                }
                                Set m2337w12 = AbstractC1147p.m2337w1(arrayList52);
                                ArrayList arrayList72 = c3358b32.f12103c;
                                size2 = arrayList72.size();
                                i9 = 0;
                                while (i9 < size2) {
                                }
                                ArrayList arrayList82 = c3358b32.f12104d;
                                size3 = arrayList82.size();
                                i10 = 0;
                                while (i10 < size3) {
                                }
                                str3 = str7;
                                c0911j = c0911j2;
                            } else {
                                c3358b = c3358b2;
                                it = it3;
                                c3281h22 = c3281h23;
                                C0911j c0911j8 = c0911j4;
                                String str13 = str7;
                                if (!(interfaceC3344X2 instanceof C3377e3)) {
                                    throw new C0907f();
                                }
                                c0911j = c0911j8;
                                double intValue4 = c0911j8 != null ? ((Number) c0911j.f3269n).intValue() : 288;
                                arrayList2.add(AbstractC3362b3.m5999c(AbstractC1125G.m2226e0(new C0911j("name", "Text"), new C0911j("fontsize", AbstractC3362b3.m6002f(0.055d * intValue4)), new C0911j("marginv", AbstractC3362b3.m6002f(intValue4 * 0.04d))), str9, null));
                                Iterator it5 = AbstractC1147p.m2324j1(((C3377e3) interfaceC3344X2).f12197a, new C3364c0(9)).iterator();
                                while (it5.hasNext()) {
                                    C3372d3 c3372d3 = (C3372d3) it5.next();
                                    String m6000d = AbstractC3362b3.m6000d(c3372d3.f12169a);
                                    String m6000d2 = AbstractC3362b3.m6000d(c3372d3.f12170b);
                                    String str14 = c3372d3.f12172d;
                                    boolean z8 = c3372d3.f12173e;
                                    if (!z8) {
                                        str14 = AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(str14, "{", "(", false), "}", ")", false);
                                    }
                                    String m12326f3 = AbstractC3362b3.f12122i.m12326f(new C3173d(25), str14);
                                    String str15 = str13;
                                    Iterator it6 = it5;
                                    boolean z9 = false;
                                    String m12388F0 = AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC7056w.m12388F0(AbstractC3362b3.f12123j.m12327g(m12326f3, str15), "&lt;", "<", false), "&gt;", ">", false), "&nbsp;", " ", false), "&lrm;", "\u200e", false), "&rlm;", "\u200f", false), "&amp;", "&", false);
                                    if (!z8) {
                                        Iterator it7 = AbstractC3362b3.f12119f.m12328h(c3372d3.f12171c, 0).iterator();
                                        while (true) {
                                            if (it7.hasNext()) {
                                                obj2 = it7.next();
                                                if (!AbstractC7056w.m12391I0((String) obj2, "line:", z9)) {
                                                    z9 = false;
                                                }
                                            } else {
                                                obj2 = null;
                                            }
                                        }
                                        String str16 = (String) obj2;
                                        if (str16 != null) {
                                            String m12363l1 = AbstractC7049p.m12363l1(str16, "line:");
                                            String m12376y1 = AbstractC7049p.m12376y1(',', m12363l1, m12363l1);
                                            if (!AbstractC7049p.m12346U0(m12376y1, '%') ? !((m12394L0 = AbstractC7056w.m12394L0(m12376y1)) == null || (intValue = m12394L0.intValue()) < 0 || intValue >= 4) : !((m12381w0 = AbstractC7055v.m12381w0(AbstractC7049p.m12364m1(m12376y1, "%"))) == null || m12381w0.doubleValue() >= 50.0d)) {
                                                str4 = "{\\an8}";
                                                String concat = str4.concat(AbstractC7056w.m12388F0(m12388F0, "\n", "\\N", false));
                                                StringBuilder m519t = AbstractC0203L.m519t("Dialogue: 0,", m6000d, ",", m6000d2, ",");
                                                m519t.append(str9);
                                                m519t.append("Text,,0,0,0,,");
                                                m519t.append(concat);
                                                arrayList3.add(m519t.toString());
                                                it5 = it6;
                                                str13 = str15;
                                            }
                                            str4 = str15;
                                            String concat2 = str4.concat(AbstractC7056w.m12388F0(m12388F0, "\n", "\\N", false));
                                            StringBuilder m519t2 = AbstractC0203L.m519t("Dialogue: 0,", m6000d, ",", m6000d2, ",");
                                            m519t2.append(str9);
                                            m519t2.append("Text,,0,0,0,,");
                                            m519t2.append(concat2);
                                            arrayList3.add(m519t2.toString());
                                            it5 = it6;
                                            str13 = str15;
                                        }
                                    }
                                    str4 = str15;
                                    String concat22 = str4.concat(AbstractC7056w.m12388F0(m12388F0, "\n", "\\N", false));
                                    StringBuilder m519t22 = AbstractC0203L.m519t("Dialogue: 0,", m6000d, ",", m6000d2, ",");
                                    m519t22.append(str9);
                                    m519t22.append("Text,,0,0,0,,");
                                    m519t22.append(concat22);
                                    arrayList3.add(m519t22.toString());
                                    it5 = it6;
                                    str13 = str15;
                                }
                                str3 = str13;
                            }
                            c0911j4 = c0911j;
                            str7 = str3;
                            c3358b2 = c3358b;
                            it3 = it;
                            c3281h23 = c3281h22;
                        } else {
                            c3281h2 = c3281h23;
                            C0911j c0911j9 = c0911j4;
                            String str17 = "ROOT";
                            StringBuilder sb = new StringBuilder("[Script Info]\nScriptType: v4.00+\n");
                            ArrayList arrayList11 = c3358b2.f12101a;
                            ArrayList arrayList12 = new ArrayList();
                            int size7 = arrayList11.size();
                            int i17 = 0;
                            while (i17 < size7) {
                                Object obj7 = arrayList11.get(i17);
                                i17++;
                                String str18 = (String) ((C0911j) obj7).f3268m;
                                Locale locale2 = Locale.ROOT;
                                String str19 = str17;
                                if (!AbstractC3362b3.f12117d.contains(AbstractC0203L.m516q(locale2, str19, str18, locale2, "toLowerCase(...)"))) {
                                    arrayList12.add(obj7);
                                }
                                str17 = str19;
                            }
                            int size8 = arrayList12.size();
                            int i18 = 0;
                            while (i18 < size8) {
                                Object obj8 = arrayList12.get(i18);
                                i18++;
                                C0911j c0911j10 = (C0911j) obj8;
                                String str20 = (String) c0911j10.f3268m;
                                String str21 = (String) c0911j10.f3269n;
                                sb.append(str20);
                                sb.append(": ");
                                sb.append(str21);
                                sb.append('\n');
                            }
                            if (c0911j9 != null) {
                                sb.append(AbstractC0203L.m510k(((Number) c0911j9.f3268m).intValue(), ((Number) c0911j9.f3269n).intValue(), "PlayResX: ", "\nPlayResY: ", "\n"));
                            }
                            sb.append("\n[V4+ Styles]\nFormat: ");
                            sb.append(AbstractC1147p.m2306R0(AbstractC3362b3.f12114a, ", ", null, null, 0, null, null, 62));
                            char c9 = '\n';
                            sb.append('\n');
                            int size9 = arrayList2.size();
                            int i19 = 0;
                            while (i19 < size9) {
                                Object obj9 = arrayList2.get(i19);
                                i19++;
                                sb.append((String) obj9);
                                sb.append(c9);
                                c9 = '\n';
                            }
                            sb.append("\n[Events]\nFormat: ");
                            sb.append(AbstractC1147p.m2306R0(list3, ", ", null, null, 0, null, null, 62));
                            sb.append('\n');
                            int size10 = arrayList3.size();
                            int i20 = 0;
                            while (i20 < size10) {
                                Object obj10 = arrayList3.get(i20);
                                i20++;
                                sb.append((String) obj10);
                                sb.append('\n');
                            }
                            c3339w1 = new C3339W1(sb.toString(), "text/x-ssa");
                        }
                    }
                } else {
                    String str22 = "\n\n";
                    if ((m6005i instanceof C3377e3) && (m6005i2 instanceof C3377e3)) {
                        C3377e3 c3377e3 = (C3377e3) m6005i;
                        if (c3377e3.f12199c) {
                            C3377e3 c3377e32 = (C3377e3) m6005i2;
                            c6 = 1;
                            if (c3377e32.f12199c) {
                                ArrayList m2317c1 = AbstractC1147p.m2317c1(c3377e3.f12197a, c3377e32.f12197a);
                                StringBuilder sb2 = new StringBuilder();
                                Iterator it8 = AbstractC1147p.m2324j1(m2317c1, new C3364c0(10)).iterator();
                                while (it8.hasNext()) {
                                    Object next = it8.next();
                                    int i21 = i13 + 1;
                                    if (i13 < 0) {
                                        Throwable th2 = th;
                                        AbstractC1148q.m2353p0();
                                        throw th2;
                                    }
                                    C3372d3 c3372d32 = (C3372d3) next;
                                    sb2.append(i21);
                                    sb2.append(c8);
                                    sb2.append(AbstractC7056w.m12389G0(AbstractC3362b3.m6009m(c3372d32.f12169a), '.', ','));
                                    sb2.append(" --> ");
                                    sb2.append(AbstractC7056w.m12389G0(AbstractC3362b3.m6009m(c3372d32.f12170b), '.', ','));
                                    sb2.append('\n');
                                    sb2.append(c3372d32.f12172d);
                                    sb2.append("\n\n");
                                    it8 = it8;
                                    i13 = i21;
                                    th = th;
                                    context2 = context2;
                                    c8 = '\n';
                                }
                                context = context2;
                                c3339w1 = new C3339W1(sb2.toString(), "application/x-subrip");
                                c3281h2 = c3281h23;
                            } else {
                                context = context2;
                                InterfaceC3344X2[] interfaceC3344X2Arr = new InterfaceC3344X2[2];
                                interfaceC3344X2Arr[0] = m6005i;
                                interfaceC3344X2Arr[c6] = m6005i2;
                                List m2345h02 = AbstractC1148q.m2345h0(interfaceC3344X2Arr);
                                ArrayList arrayList13 = new ArrayList();
                                for (Object obj11 : m2345h02) {
                                    if (obj11 instanceof C3377e3) {
                                        arrayList13.add(obj11);
                                    }
                                }
                                StringBuilder sb3 = new StringBuilder("WEBVTT\n\n");
                                ArrayList arrayList14 = new ArrayList();
                                size4 = arrayList13.size();
                                i11 = 0;
                                while (i11 < size4) {
                                    Object obj12 = arrayList13.get(i11);
                                    i11++;
                                    AbstractC1154w.m2361v0(arrayList14, ((C3377e3) obj12).f12198b);
                                }
                                size5 = arrayList14.size();
                                i12 = 0;
                                while (i12 < size5) {
                                    Object obj13 = arrayList14.get(i12);
                                    i12++;
                                    sb3.append((String) obj13);
                                    sb3.append("\n\n");
                                }
                                ArrayList arrayList15 = new ArrayList();
                                size6 = arrayList13.size();
                                while (i13 < size6) {
                                    Object obj14 = arrayList13.get(i13);
                                    i13++;
                                    AbstractC1154w.m2361v0(arrayList15, ((C3377e3) obj14).f12197a);
                                }
                                for (C3372d3 c3372d33 : AbstractC1147p.m2324j1(arrayList15, new C3364c0(11))) {
                                    String str23 = c3372d33.f12172d;
                                    boolean z10 = c3372d33.f12173e;
                                    String str24 = c3372d33.f12171c;
                                    if (z10) {
                                        if (AbstractC3362b3.f12125l.m12322a(str23)) {
                                            str24 = "line:0";
                                        }
                                        str23 = AbstractC3362b3.f12124k.m12327g(str23, "");
                                    }
                                    String str25 = str22;
                                    sb3.append(AbstractC3362b3.m6009m(c3372d33.f12169a));
                                    sb3.append(" --> ");
                                    sb3.append(AbstractC3362b3.m6009m(c3372d33.f12170b));
                                    if (str24.length() > 0) {
                                        sb3.append(' ');
                                        sb3.append(str24);
                                    }
                                    sb3.append('\n');
                                    sb3.append(str23);
                                    sb3.append(str25);
                                    str22 = str25;
                                }
                                c3339w1 = new C3339W1(sb3.toString(), "text/vtt");
                                c3281h2 = c3281h23;
                            }
                        }
                    }
                    context = context2;
                    c6 = 1;
                    InterfaceC3344X2[] interfaceC3344X2Arr2 = new InterfaceC3344X2[2];
                    interfaceC3344X2Arr2[0] = m6005i;
                    interfaceC3344X2Arr2[c6] = m6005i2;
                    List m2345h022 = AbstractC1148q.m2345h0(interfaceC3344X2Arr2);
                    ArrayList arrayList132 = new ArrayList();
                    while (r1.hasNext()) {
                    }
                    StringBuilder sb32 = new StringBuilder("WEBVTT\n\n");
                    ArrayList arrayList142 = new ArrayList();
                    size4 = arrayList132.size();
                    i11 = 0;
                    while (i11 < size4) {
                    }
                    size5 = arrayList142.size();
                    i12 = 0;
                    while (i12 < size5) {
                    }
                    ArrayList arrayList152 = new ArrayList();
                    size6 = arrayList132.size();
                    while (i13 < size6) {
                    }
                    while (r2.hasNext()) {
                    }
                    c3339w1 = new C3339W1(sb32.toString(), "text/vtt");
                    c3281h2 = c3281h23;
                }
                String str26 = c3339w1.f12014b;
                File m6246e = AbstractC3452u1.m6246e(context, "signs-merge", str26);
                AbstractC4000l.m7140B0(m6246e, c3339w1.f12013a, AbstractC7034a.f28352a);
                String uri = Uri.fromFile(m6246e).toString();
                AbstractC5444k.m9027g(uri, "toString(...)");
                return new SubtitleItem(uri, c3281h2.m5855b(), c3281h2.f11823b.getLanguage(), str26, (String) null, (Map) null, 48, (AbstractC5439f) null);
            }
            m13224e = (InterfaceC7641I) this.f12098r;
            AbstractC4759u.m7881Y(obj);
            m13329C = obj;
        }
        String str27 = (String) m13329C;
        if (str27 == null) {
            throw new IOException("The signs track has no address.");
        }
        this.f12098r = str27;
        this.f12097q = 2;
        mo13253A = m13224e.mo13253A(this);
        if (mo13253A != enumC2975a) {
            str = str27;
            str2 = (String) mo13253A;
            if (str2 != null) {
            }
        }
        return enumC2975a;
    }
}
