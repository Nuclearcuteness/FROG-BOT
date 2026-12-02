package p273f5;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Set;
import org.chromium.net.UrlRequest;
import p008B.AbstractC0203L;
import p017C.C0404d;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p091K4.EnumC2302W4;
import p100L4.EnumC2795B;
import p100L4.EnumC2798C;
import p100L4.EnumC2801D;
import p100L4.EnumC2869a;
import p100L4.EnumC2884d2;
import p100L4.EnumC2888e2;
import p100L4.EnumC2896g2;
import p100L4.EnumC2900h2;
import p100L4.EnumC2912k2;
import p100L4.EnumC2926p;
import p100L4.EnumC2929q;
import p100L4.EnumC2932r;
import p100L4.EnumC2935s;
import p100L4.EnumC2950x;
import p100L4.EnumC2953y;
import p100L4.EnumC2956z;
import p101L5.C2967i;
import p109M4.C3021Q;
import p119N6.C3208b;
import p167T4.AbstractC4554b0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5147m;
import p188W.C5112U;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p261e0.AbstractC6929b;
import p266e7.AbstractC7049p;
import p300i5.AbstractC8276x5;
import p349o.AbstractC10303E;
import p437y4.C12263z1;
import p442z0.AbstractC12295c;

/* renamed from: f5.v0 */
/* loaded from: classes3.dex */
public final class C7306v0 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f30003m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f30004n;

    /* renamed from: o */
    public final /* synthetic */ C5136g0 f30005o;

    public /* synthetic */ C7306v0(InterfaceC5122Z interfaceC5122Z, C5136g0 c5136g0, int i8) {
        this.f30003m = i8;
        this.f30004n = interfaceC5122Z;
        this.f30005o = c5136g0;
    }

    /* renamed from: f */
    private final Object m12658f(Object obj, Object obj2, Object obj3) {
        String m8442m;
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0404d) obj, "$this$item");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            List list = AbstractC7277l1.f29576a;
            Set set = (Set) this.f30004n.getValue();
            if (set.isEmpty()) {
                m8442m = "All languages";
            } else {
                C3208b c3208b = EnumC2884d2.f10364r;
                ArrayList arrayList = new ArrayList();
                Iterator it = c3208b.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (set.contains((EnumC2884d2) next)) {
                        arrayList.add(next);
                    }
                }
                m8442m = AbstractC5147m.m8442m(((EnumC2884d2) AbstractC1147p.m2299K0(arrayList)).f10366n, arrayList.size() > 1 ? AbstractC10303E.m16467u(arrayList.size() - 1, " +") : "");
            }
            String str = m8442m;
            c5155q.m8506Y(5004770);
            Object m8497O = c5155q.m8497O();
            if (m8497O == C5145l.f20694a) {
                m8497O = new C7197E0(this.f30005o, 13);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC4554b0.m7596b("Preferred server languages", null, "Limits the language tags and filters in the server picker", str, (InterfaceC5040a) m8497O, false, false, false, false, null, null, null, c5155q, 24966, 0, 8162);
        }
        return C0900B.f3255a;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        String str;
        String upperCase;
        String m8442m;
        int i8 = 12;
        int i9 = 1;
        C0900B c0900b = C0900B.f3255a;
        C5136g0 c5136g0 = this.f30005o;
        C5112U c5112u = C5145l.f20694a;
        InterfaceC5122Z interfaceC5122Z = this.f30004n;
        int i10 = 0;
        switch (this.f30003m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    List list = AbstractC7277l1.f29576a;
                    String str2 = ((EnumC2900h2) interfaceC5122Z.getValue()).f10441n;
                    c5155q.m8506Y(5004770);
                    Object m8497O = c5155q.m8497O();
                    if (m8497O == c5112u) {
                        m8497O = new C7317z(c5136g0, 11);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC4554b0.m7596b("Contrast", null, "How far apart text, outlines and surfaces sit", str2, (InterfaceC5040a) m8497O, false, false, false, false, null, null, null, c5155q, 24966, 0, 8162);
                }
                return c0900b;
            case 1:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    List list2 = AbstractC7277l1.f29576a;
                    String str3 = ((EnumC2912k2) interfaceC5122Z.getValue()).f10503n;
                    c5155q2.m8506Y(5004770);
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8497O2 == c5112u) {
                        m8497O2 = new C7317z(c5136g0, 12);
                        c5155q2.m8525i0(m8497O2);
                    }
                    c5155q2.m8536q(false);
                    AbstractC4554b0.m7596b("Interface size", null, "Sizes cards, text and buttons across the app", str3, (InterfaceC5040a) m8497O2, false, false, false, false, null, null, null, c5155q2, 24966, 0, 8162);
                }
                return c0900b;
            case 2:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue3 & 17) == 16 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    List list3 = AbstractC7277l1.f29576a;
                    int intValue4 = ((Number) interfaceC5122Z.getValue()).intValue();
                    String m511l = intValue4 == 0 ? "Off" : AbstractC0203L.m511l(intValue4, "% each side");
                    c5155q3.m8506Y(5004770);
                    Object m8497O3 = c5155q3.m8497O();
                    if (m8497O3 == c5112u) {
                        m8497O3 = new C7317z(c5136g0, 13);
                        c5155q3.m8525i0(m8497O3);
                    }
                    c5155q3.m8536q(false);
                    AbstractC4554b0.m7596b("Overscan", null, "Pull the app in from edges your TV cuts off", m511l, (InterfaceC5040a) m8497O3, false, false, false, false, null, null, null, c5155q3, 24966, 0, 8162);
                }
                return c0900b;
            case 3:
                C5155q c5155q4 = (C5155q) obj2;
                int intValue5 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue5 & 17) == 16 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    List list4 = AbstractC7277l1.f29576a;
                    String str4 = ((String) interfaceC5122Z.getValue()) == null ? "Default" : "Custom";
                    c5155q4.m8506Y(5004770);
                    Object m8497O4 = c5155q4.m8497O();
                    if (m8497O4 == c5112u) {
                        m8497O4 = new C7317z(c5136g0, 15);
                        c5155q4.m8525i0(m8497O4);
                    }
                    c5155q4.m8536q(false);
                    AbstractC4554b0.m7596b("Arrange Home", null, "Reorder Home's rows and choose which to show", str4, (InterfaceC5040a) m8497O4, false, false, false, false, null, null, null, c5155q4, 24966, 0, 8162);
                }
                return c0900b;
            case 4:
                C5155q c5155q5 = (C5155q) obj2;
                int intValue6 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue6 & 17) == 16 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    List list5 = AbstractC7277l1.f29576a;
                    Set set = (Set) interfaceC5122Z.getValue();
                    C3208b c3208b = EnumC2795B.f9868y;
                    int mo2237a = c3208b.mo2237a();
                    int size = set.size();
                    if (size == 0) {
                        str = AbstractC10303E.m16467u(mo2237a, "All ");
                    } else if (size == mo2237a) {
                        str = "Artwork only";
                    } else {
                        if (size == 1) {
                            Iterator it = c3208b.iterator();
                            while (it.hasNext()) {
                                EnumC2795B enumC2795B = (EnumC2795B) it.next();
                                if (set.contains(enumC2795B)) {
                                    str = enumC2795B.f9870n.concat(" off");
                                }
                            }
                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                        }
                        str = (mo2237a - set.size()) + " of " + mo2237a;
                    }
                    String str5 = str;
                    c5155q5.m8506Y(5004770);
                    Object m8497O5 = c5155q5.m8497O();
                    if (m8497O5 == c5112u) {
                        m8497O5 = new C7317z(c5136g0, 16);
                        c5155q5.m8525i0(m8497O5);
                    }
                    c5155q5.m8536q(false);
                    AbstractC4554b0.m7596b("Card details", null, "Which badges and captions posters draw around their artwork", str5, (InterfaceC5040a) m8497O5, false, false, false, false, null, null, null, c5155q5, 24966, 0, 8162);
                }
                return c0900b;
            case 5:
                C5155q c5155q6 = (C5155q) obj2;
                int intValue7 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue7 & 17) == 16 && c5155q6.m8487E()) {
                    c5155q6.m8500S();
                } else {
                    List list6 = AbstractC7277l1.f29576a;
                    String str6 = ((EnumC2896g2) interfaceC5122Z.getValue()).f10427n;
                    c5155q6.m8506Y(5004770);
                    Object m8497O6 = c5155q6.m8497O();
                    if (m8497O6 == c5112u) {
                        m8497O6 = new C7317z(c5136g0, 18);
                        c5155q6.m8525i0(m8497O6);
                    }
                    c5155q6.m8536q(false);
                    AbstractC4554b0.m7596b("Background", null, "AMOLED black or Material's dark grey", str6, (InterfaceC5040a) m8497O6, false, false, false, false, null, null, null, c5155q6, 24966, 0, 8162);
                }
                return c0900b;
            case 6:
                C5155q c5155q7 = (C5155q) obj2;
                int intValue8 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue8 & 17) == 16 && c5155q7.m8487E()) {
                    c5155q7.m8500S();
                } else {
                    List list7 = AbstractC7277l1.f29576a;
                    String str7 = ((EnumC2869a) interfaceC5122Z.getValue()).f10048n;
                    c5155q7.m8506Y(5004770);
                    Object m8497O7 = c5155q7.m8497O();
                    if (m8497O7 == c5112u) {
                        m8497O7 = new C7317z(c5136g0, 20);
                        c5155q7.m8525i0(m8497O7);
                    }
                    c5155q7.m8536q(false);
                    AbstractC4554b0.m7596b("Darken background", null, "How much the picture is dimmed under text and posters", str7, (InterfaceC5040a) m8497O7, false, false, false, false, null, null, null, c5155q7, 24966, 0, 8162);
                }
                return c0900b;
            case 7:
                C5155q c5155q8 = (C5155q) obj2;
                int intValue9 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue9 & 17) == 16 && c5155q8.m8487E()) {
                    c5155q8.m8500S();
                } else {
                    List list8 = AbstractC7277l1.f29576a;
                    String format = String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(((Number) interfaceC5122Z.getValue()).intValue() & 16777215)}, 1));
                    c5155q8.m8506Y(5004770);
                    Object m8497O8 = c5155q8.m8497O();
                    if (m8497O8 == c5112u) {
                        m8497O8 = new C7317z(c5136g0, 22);
                        c5155q8.m8525i0(m8497O8);
                    }
                    c5155q8.m8536q(false);
                    AbstractC4554b0.m7596b("Custom colour", null, "Mix your own accent by hue, vividness and brightness, or type a hex", format, (InterfaceC5040a) m8497O8, false, false, false, false, null, null, AbstractC6929b.m12224b(1011356508, new C3021Q(i8, interfaceC5122Z), c5155q8), c5155q8, 24966, 384, 4066);
                }
                return c0900b;
            case 8:
                C5155q c5155q9 = (C5155q) obj2;
                int intValue10 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue10 & 17) == 16 && c5155q9.m8487E()) {
                    c5155q9.m8500S();
                } else {
                    List list9 = AbstractC7277l1.f29576a;
                    String str8 = EnumC2950x.m5230b((EnumC2950x) interfaceC5122Z.getValue()) ? "Idioma del menú" : "Menu language";
                    String str9 = EnumC2950x.m5230b((EnumC2950x) interfaceC5122Z.getValue()) ? "Cambia las etiquetas de navegación" : "Changes the main navigation labels";
                    String m12589m0 = AbstractC7277l1.m12589m0((EnumC2950x) interfaceC5122Z.getValue(), EnumC2950x.m5230b((EnumC2950x) interfaceC5122Z.getValue()));
                    c5155q9.m8506Y(5004770);
                    Object m8497O9 = c5155q9.m8497O();
                    if (m8497O9 == c5112u) {
                        m8497O9 = new C7317z(c5136g0, 24);
                        c5155q9.m8525i0(m8497O9);
                    }
                    c5155q9.m8536q(false);
                    AbstractC4554b0.m7596b(str8, null, str9, m12589m0, (InterfaceC5040a) m8497O9, false, false, false, false, null, null, null, c5155q9, 24576, 0, 8162);
                }
                return c0900b;
            case 9:
                C5155q c5155q10 = (C5155q) obj2;
                int intValue11 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue11 & 17) == 16 && c5155q10.m8487E()) {
                    c5155q10.m8500S();
                } else {
                    List list10 = AbstractC7277l1.f29576a;
                    String str10 = ((EnumC2926p) interfaceC5122Z.getValue()).f10574n;
                    c5155q10.m8506Y(5004770);
                    Object m8497O10 = c5155q10.m8497O();
                    if (m8497O10 == c5112u) {
                        m8497O10 = new C7317z(c5136g0, 25);
                        c5155q10.m8525i0(m8497O10);
                    }
                    c5155q10.m8536q(false);
                    AbstractC4554b0.m7596b("Default quality", null, "Picked automatically when an episode starts", str10, (InterfaceC5040a) m8497O10, false, false, false, false, null, null, null, c5155q10, 24966, 0, 8162);
                }
                return c0900b;
            case 10:
                C5155q c5155q11 = (C5155q) obj2;
                int intValue12 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue12 & 17) == 16 && c5155q11.m8487E()) {
                    c5155q11.m8500S();
                } else {
                    List list11 = AbstractC7277l1.f29576a;
                    String str11 = ((EnumC2953y) interfaceC5122Z.getValue()).f10674n;
                    c5155q11.m8506Y(5004770);
                    Object m8497O11 = c5155q11.m8497O();
                    if (m8497O11 == c5112u) {
                        m8497O11 = new C7317z(c5136g0, 26);
                        c5155q11.m8525i0(m8497O11);
                    }
                    c5155q11.m8536q(false);
                    AbstractC4554b0.m7596b("Buffer size", null, "How far ahead the player downloads, held in memory", str11, (InterfaceC5040a) m8497O11, false, false, false, false, null, null, null, c5155q11, 24966, 0, 8162);
                }
                return c0900b;
            case 11:
                C5155q c5155q12 = (C5155q) obj2;
                int intValue13 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue13 & 17) == 16 && c5155q12.m8487E()) {
                    c5155q12.m8500S();
                } else {
                    List list12 = AbstractC7277l1.f29576a;
                    String m13820a0 = AbstractC8276x5.m13820a0(((Number) interfaceC5122Z.getValue()).floatValue());
                    c5155q12.m8506Y(5004770);
                    Object m8497O12 = c5155q12.m8497O();
                    if (m8497O12 == c5112u) {
                        m8497O12 = new C7317z(c5136g0, 27);
                        c5155q12.m8525i0(m8497O12);
                    }
                    c5155q12.m8536q(false);
                    AbstractC4554b0.m7596b("Playback speed", null, "Kept between episodes, and by the player's own slider", m13820a0, (InterfaceC5040a) m8497O12, false, false, false, false, null, null, null, c5155q12, 24966, 0, 8162);
                }
                return c0900b;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C5155q c5155q13 = (C5155q) obj2;
                int intValue14 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue14 & 17) == 16 && c5155q13.m8487E()) {
                    c5155q13.m8500S();
                } else {
                    List list13 = AbstractC7277l1.f29576a;
                    String str12 = ((EnumC2798C) interfaceC5122Z.getValue()).f9886n;
                    c5155q13.m8506Y(5004770);
                    Object m8497O13 = c5155q13.m8497O();
                    if (m8497O13 == c5112u) {
                        m8497O13 = new C7317z(c5136g0, 28);
                        c5155q13.m8525i0(m8497O13);
                    }
                    c5155q13.m8536q(false);
                    AbstractC4554b0.m7596b("Preferred audio language", null, "Chosen when a stream carries several dubs", str12, (InterfaceC5040a) m8497O13, false, false, false, false, null, null, null, c5155q13, 24966, 0, 8162);
                }
                return c0900b;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C5155q c5155q14 = (C5155q) obj2;
                int intValue15 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue15 & 17) == 16 && c5155q14.m8487E()) {
                    c5155q14.m8500S();
                } else {
                    List list14 = AbstractC7277l1.f29576a;
                    String str13 = ((EnumC2798C) interfaceC5122Z.getValue()).f9886n;
                    c5155q14.m8506Y(5004770);
                    Object m8497O14 = c5155q14.m8497O();
                    if (m8497O14 == c5112u) {
                        m8497O14 = new C7317z(c5136g0, 29);
                        c5155q14.m8525i0(m8497O14);
                    }
                    c5155q14.m8536q(false);
                    AbstractC4554b0.m7596b("Second choice audio", null, "Used when the first choice is not in the stream", str13, (InterfaceC5040a) m8497O14, false, false, false, false, null, null, null, c5155q14, 24966, 0, 8162);
                }
                return c0900b;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C5155q c5155q15 = (C5155q) obj2;
                int intValue16 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue16 & 17) == 16 && c5155q15.m8487E()) {
                    c5155q15.m8500S();
                } else {
                    List list15 = AbstractC7277l1.f29576a;
                    String str14 = ((EnumC2956z) interfaceC5122Z.getValue()).f10685n;
                    c5155q15.m8506Y(5004770);
                    Object m8497O15 = c5155q15.m8497O();
                    if (m8497O15 == c5112u) {
                        m8497O15 = new C7197E0(c5136g0, i10);
                        c5155q15.m8525i0(m8497O15);
                    }
                    c5155q15.m8536q(false);
                    AbstractC4554b0.m7596b("Default screen size", null, "How the picture fits the screen", str14, (InterfaceC5040a) m8497O15, false, false, false, false, null, null, null, c5155q15, 24966, 0, 8162);
                }
                return c0900b;
            case AbstractC12295c.f51960e /* 15 */:
                C5155q c5155q16 = (C5155q) obj2;
                int intValue17 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue17 & 17) == 16 && c5155q16.m8487E()) {
                    c5155q16.m8500S();
                } else {
                    List list16 = AbstractC7277l1.f29576a;
                    String m13820a02 = AbstractC8276x5.m13820a0(((Number) interfaceC5122Z.getValue()).floatValue());
                    c5155q16.m8506Y(5004770);
                    Object m8497O16 = c5155q16.m8497O();
                    if (m8497O16 == c5112u) {
                        m8497O16 = new C7197E0(c5136g0, i9);
                        c5155q16.m8525i0(m8497O16);
                    }
                    c5155q16.m8536q(false);
                    AbstractC4554b0.m7596b("Hold speed", null, "Temporary speed while the picture is held", m13820a02, (InterfaceC5040a) m8497O16, false, false, false, false, null, null, null, c5155q16, 24966, 0, 8162);
                }
                return c0900b;
            case 16:
                C5155q c5155q17 = (C5155q) obj2;
                int intValue18 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue18 & 17) == 16 && c5155q17.m8487E()) {
                    c5155q17.m8500S();
                } else {
                    String m511l2 = AbstractC0203L.m511l(AbstractC7277l1.m12549L(interfaceC5122Z), "%");
                    c5155q17.m8506Y(5004770);
                    Object m8497O17 = c5155q17.m8497O();
                    if (m8497O17 == c5112u) {
                        m8497O17 = new C7197E0(c5136g0, 3);
                        c5155q17.m8525i0(m8497O17);
                    }
                    c5155q17.m8536q(false);
                    AbstractC4554b0.m7596b("Watched at", null, "When an episode counts as watched", m511l2, (InterfaceC5040a) m8497O17, false, false, false, false, null, null, null, c5155q17, 24966, 0, 8162);
                }
                return c0900b;
            case 17:
                C5155q c5155q18 = (C5155q) obj2;
                int intValue19 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue19 & 17) == 16 && c5155q18.m8487E()) {
                    c5155q18.m8500S();
                } else {
                    List list17 = AbstractC7277l1.f29576a;
                    String str15 = ((EnumC2801D) interfaceC5122Z.getValue()).f9898n;
                    c5155q18.m8506Y(5004770);
                    Object m8497O18 = c5155q18.m8497O();
                    if (m8497O18 == c5112u) {
                        m8497O18 = new C7197E0(c5136g0, 4);
                        c5155q18.m8525i0(m8497O18);
                    }
                    c5155q18.m8536q(false);
                    AbstractC4554b0.m7596b("Preferred subtitle language", null, "Which track to take when a source carries several", str15, (InterfaceC5040a) m8497O18, false, false, false, false, null, null, null, c5155q18, 24966, 0, 8162);
                }
                return c0900b;
            case 18:
                C5155q c5155q19 = (C5155q) obj2;
                int intValue20 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue20 & 17) == 16 && c5155q19.m8487E()) {
                    c5155q19.m8500S();
                } else {
                    List list18 = AbstractC7277l1.f29576a;
                    String str16 = ((EnumC2801D) interfaceC5122Z.getValue()).f9898n;
                    c5155q19.m8506Y(5004770);
                    Object m8497O19 = c5155q19.m8497O();
                    if (m8497O19 == c5112u) {
                        m8497O19 = new C7197E0(c5136g0, 5);
                        c5155q19.m8525i0(m8497O19);
                    }
                    c5155q19.m8536q(false);
                    AbstractC4554b0.m7596b("Second choice subtitles", null, "Used when the first choice is not in the stream", str16, (InterfaceC5040a) m8497O19, false, false, false, false, null, null, null, c5155q19, 24966, 0, 8162);
                }
                return c0900b;
            case 19:
                C5155q c5155q20 = (C5155q) obj2;
                int intValue21 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue21 & 17) == 16 && c5155q20.m8487E()) {
                    c5155q20.m8500S();
                } else {
                    C2967i c2967i = EnumC2888e2.f10377o;
                    List list19 = AbstractC7277l1.f29576a;
                    String str17 = (String) interfaceC5122Z.getValue();
                    c2967i.getClass();
                    AbstractC5444k.m9028h(str17, "value");
                    EnumC2888e2 m5255v = C2967i.m5255v(str17);
                    if (m5255v != null) {
                        upperCase = m5255v.f10382n;
                    } else {
                        upperCase = str17.toUpperCase(Locale.ROOT);
                        AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
                    }
                    String str18 = upperCase;
                    boolean z8 = !AbstractC7049p.m12354c1("");
                    c5155q20.m8506Y(5004770);
                    Object m8497O20 = c5155q20.m8497O();
                    if (m8497O20 == c5112u) {
                        m8497O20 = new C7197E0(c5136g0, 7);
                        c5155q20.m8525i0(m8497O20);
                    }
                    c5155q20.m8536q(false);
                    AbstractC4554b0.m7596b("Subtitle search language", null, "Which language the player's subtitle search asks for", str18, (InterfaceC5040a) m8497O20, z8, false, false, false, null, null, null, c5155q20, 24966, 0, 8130);
                }
                return c0900b;
            case 20:
                C5155q c5155q21 = (C5155q) obj2;
                int intValue22 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue22 & 17) == 16 && c5155q21.m8487E()) {
                    c5155q21.m8500S();
                } else {
                    List list20 = AbstractC7277l1.f29576a;
                    String str19 = ((EnumC2935s) interfaceC5122Z.getValue()).f10606n;
                    c5155q21.m8506Y(5004770);
                    Object m8497O21 = c5155q21.m8497O();
                    if (m8497O21 == c5112u) {
                        m8497O21 = new C7197E0(c5136g0, 8);
                        c5155q21.m8525i0(m8497O21);
                    }
                    c5155q21.m8536q(false);
                    AbstractC4554b0.m7596b("Download resolution", null, "Limits the rendition saved for offline playback", str19, (InterfaceC5040a) m8497O21, false, false, false, false, null, null, null, c5155q21, 24966, 0, 8162);
                }
                return c0900b;
            case 21:
                C5155q c5155q22 = (C5155q) obj2;
                int intValue23 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue23 & 17) == 16 && c5155q22.m8487E()) {
                    c5155q22.m8500S();
                } else {
                    List list21 = AbstractC7277l1.f29576a;
                    String str20 = ((EnumC2932r) interfaceC5122Z.getValue()).f10596n;
                    c5155q22.m8506Y(5004770);
                    Object m8497O22 = c5155q22.m8497O();
                    if (m8497O22 == c5112u) {
                        m8497O22 = new C7197E0(c5136g0, 9);
                        c5155q22.m8525i0(m8497O22);
                    }
                    c5155q22.m8536q(false);
                    AbstractC4554b0.m7596b("Where downloads go", null, "App library, a file on this device, or both", str20, (InterfaceC5040a) m8497O22, false, false, false, false, null, null, null, c5155q22, 24966, 0, 8162);
                }
                return c0900b;
            case 22:
                C5155q c5155q23 = (C5155q) obj2;
                int intValue24 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue24 & 17) == 16 && c5155q23.m8487E()) {
                    c5155q23.m8500S();
                } else {
                    List list22 = AbstractC7277l1.f29576a;
                    if (((List) interfaceC5122Z.getValue()).isEmpty()) {
                        m8442m = "Automatic";
                    } else {
                        C12263z1 c12263z1 = C12263z1.f51811a;
                        m8442m = AbstractC5147m.m8442m(C12263z1.m19477e((String) AbstractC1147p.m2299K0((List) interfaceC5122Z.getValue())), ((List) interfaceC5122Z.getValue()).size() > 1 ? AbstractC10303E.m16467u(((List) interfaceC5122Z.getValue()).size() - 1, " +") : "");
                    }
                    String str21 = m8442m;
                    c5155q23.m8506Y(5004770);
                    Object m8497O23 = c5155q23.m8497O();
                    if (m8497O23 == c5112u) {
                        m8497O23 = new C7197E0(c5136g0, i8);
                        c5155q23.m8525i0(m8497O23);
                    }
                    c5155q23.m8536q(false);
                    AbstractC4554b0.m7596b("Server priority", null, "The order sources are tried in", str21, (InterfaceC5040a) m8497O23, false, false, false, false, null, null, null, c5155q23, 24966, 0, 8162);
                }
                return c0900b;
            case 23:
                return m12658f(obj, obj2, obj3);
            case 24:
                C5155q c5155q24 = (C5155q) obj2;
                int intValue25 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue25 & 17) == 16 && c5155q24.m8487E()) {
                    c5155q24.m8500S();
                } else {
                    List list23 = AbstractC7277l1.f29576a;
                    String str22 = ((EnumC2302W4) interfaceC5122Z.getValue()).f8344n;
                    c5155q24.m8506Y(5004770);
                    Object m8497O24 = c5155q24.m8497O();
                    if (m8497O24 == c5112u) {
                        m8497O24 = new C7197E0(c5136g0, 14);
                        c5155q24.m8525i0(m8497O24);
                    }
                    c5155q24.m8536q(false);
                    AbstractC4554b0.m7596b("DNS over HTTPS", null, "Useful when your provider blocks a source's address", str22, (InterfaceC5040a) m8497O24, false, false, false, false, null, null, null, c5155q24, 24966, 0, 8162);
                }
                return c0900b;
            default:
                C5155q c5155q25 = (C5155q) obj2;
                int intValue26 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue26 & 17) == 16 && c5155q25.m8487E()) {
                    c5155q25.m8500S();
                } else {
                    List list24 = AbstractC7277l1.f29576a;
                    String str23 = ((EnumC2929q) interfaceC5122Z.getValue()).f10585n;
                    c5155q25.m8506Y(5004770);
                    Object m8497O25 = c5155q25.m8497O();
                    if (m8497O25 == c5112u) {
                        m8497O25 = new C7197E0(c5136g0, 19);
                        c5155q25.m8525i0(m8497O25);
                    }
                    c5155q25.m8536q(false);
                    AbstractC4554b0.m7596b("Status while watching", null, "What your profile shows while an episode is on it", str23, (InterfaceC5040a) m8497O25, false, false, false, false, null, null, null, c5155q25, 24966, 0, 8162);
                }
                return c0900b;
        }
    }
}
