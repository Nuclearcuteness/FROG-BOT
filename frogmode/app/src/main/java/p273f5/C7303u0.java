package p273f5;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import p017C.C0404d;
import p041E6.C0900B;
import p050F6.AbstractC1148q;
import p100L4.EnumC2892f2;
import p100L4.EnumC2893g;
import p100L4.EnumC2908j2;
import p167T4.AbstractC4554b0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5045f;
import p188W.C5112U;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;
import p437y4.C12263z1;

/* renamed from: f5.u0 */
/* loaded from: classes3.dex */
public final class C7303u0 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f29992m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f29993n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f29994o;

    /* renamed from: p */
    public final /* synthetic */ C5136g0 f29995p;

    public /* synthetic */ C7303u0(InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, C5136g0 c5136g0, int i8) {
        this.f29992m = i8;
        this.f29993n = interfaceC5122Z;
        this.f29994o = interfaceC5122Z2;
        this.f29995p = c5136g0;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        String str;
        int i8;
        String str2;
        String str3;
        String str4;
        C0900B c0900b = C0900B.f3255a;
        C5136g0 c5136g0 = this.f29995p;
        C5112U c5112u = C5145l.f20694a;
        InterfaceC5122Z interfaceC5122Z = this.f29994o;
        InterfaceC5122Z interfaceC5122Z2 = this.f29993n;
        int i9 = 16;
        switch (this.f29992m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    List list = AbstractC7277l1.f29576a;
                    EnumC2892f2 enumC2892f2 = (EnumC2892f2) interfaceC5122Z2.getValue();
                    EnumC2892f2 enumC2892f22 = EnumC2892f2.f10396r;
                    String str5 = enumC2892f2 == enumC2892f22 ? "Pick an accent colour to choose a style" : "How strongly the accent colours the rest of the app";
                    String str6 = ((EnumC2908j2) interfaceC5122Z.getValue()).f10484n;
                    boolean z8 = ((EnumC2892f2) interfaceC5122Z2.getValue()) != enumC2892f22;
                    c5155q.m8506Y(5004770);
                    Object m8497O = c5155q.m8497O();
                    if (m8497O == c5112u) {
                        m8497O = new C7317z(c5136g0, 10);
                        c5155q.m8525i0(m8497O);
                    }
                    c5155q.m8536q(false);
                    AbstractC4554b0.m7596b("Colour style", null, str5, str6, (InterfaceC5040a) m8497O, z8, false, false, false, null, null, null, c5155q, 24582, 0, 8130);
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
                    if (AbstractC7315y0.f30062a[((EnumC2893g) interfaceC5122Z2.getValue()).ordinal()] == 1) {
                        str = (String) interfaceC5122Z.getValue();
                        if (str == null) {
                            str = ((EnumC2893g) interfaceC5122Z2.getValue()).f10415n;
                        }
                    } else {
                        str = ((EnumC2893g) interfaceC5122Z2.getValue()).f10415n;
                    }
                    String str7 = str;
                    c5155q2.m8506Y(5004770);
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8497O2 == c5112u) {
                        m8497O2 = new C7317z(c5136g0, 19);
                        c5155q2.m8525i0(m8497O2);
                    }
                    c5155q2.m8536q(false);
                    AbstractC4554b0.m7596b("Background image", null, "A picture behind every page: from an anime, or your own", str7, (InterfaceC5040a) m8497O2, false, false, false, false, null, null, null, c5155q2, 24966, 0, 8162);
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
                    Set set = (Set) interfaceC5122Z2.getValue();
                    boolean booleanValue = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                    C12263z1 c12263z1 = C12263z1.f51811a;
                    ArrayList m19480h = C12263z1.m19480h(booleanValue);
                    if ((m19480h != null) && m19480h.isEmpty()) {
                        i8 = 0;
                    } else {
                        int size = m19480h.size();
                        i8 = 0;
                        int i10 = 0;
                        while (i10 < size) {
                            Object obj4 = m19480h.get(i10);
                            i10++;
                            if (!set.contains((String) obj4) && (i8 = i8 + 1) < 0) {
                                AbstractC1148q.m2352o0();
                                throw null;
                            }
                        }
                    }
                    if (i8 == m19480h.size()) {
                        str2 = AbstractC10303E.m16467u(m19480h.size(), "All ");
                    } else {
                        str2 = i8 + " of " + m19480h.size();
                    }
                    String str8 = str2;
                    c5155q3.m8506Y(5004770);
                    Object m8497O3 = c5155q3.m8497O();
                    if (m8497O3 == c5112u) {
                        m8497O3 = new C7197E0(c5136g0, 11);
                        c5155q3.m8525i0(m8497O3);
                    }
                    c5155q3.m8536q(false);
                    AbstractC4554b0.m7596b("Enabled servers", null, "Servers switched off are never tried", str8, (InterfaceC5040a) m8497O3, false, false, false, false, null, null, null, c5155q3, 24966, 0, 8162);
                }
                return c0900b;
            case 3:
                C5155q c5155q4 = (C5155q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue4 & 17) == 16 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    List list4 = AbstractC7277l1.f29576a;
                    if (((String) interfaceC5122Z2.getValue()) != null) {
                        str3 = "The active list service";
                    } else {
                        str3 = ((Boolean) interfaceC5122Z.getValue()).booleanValue() ? "Signing in switches list sync to AniList" : "Your lists and episode progress, on every device";
                    }
                    boolean z9 = ((String) interfaceC5122Z2.getValue()) != null;
                    String str9 = ((String) interfaceC5122Z2.getValue()) != null ? "Connected" : "Sign in";
                    c5155q4.m8506Y(5004770);
                    Object m8497O4 = c5155q4.m8497O();
                    if (m8497O4 == c5112u) {
                        m8497O4 = new C7197E0(c5136g0, 15);
                        c5155q4.m8525i0(m8497O4);
                    }
                    c5155q4.m8536q(false);
                    AbstractC4554b0.m7596b("AniList", null, str3, null, (InterfaceC5040a) m8497O4, false, false, false, false, Boolean.valueOf(z9), str9, null, c5155q4, 24582, 0, 6634);
                }
                return c0900b;
            default:
                C5155q c5155q5 = (C5155q) obj2;
                int intValue5 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue5 & 17) == 16 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    List list5 = AbstractC7277l1.f29576a;
                    if (((Boolean) interfaceC5122Z2.getValue()).booleanValue() && ((String) interfaceC5122Z.getValue()) == null) {
                        str4 = "The active list service";
                    } else {
                        str4 = ((String) interfaceC5122Z.getValue()) != null ? "Signing in switches list sync to MyAnimeList" : "Your lists and episode progress, on every device";
                    }
                    Boolean bool = (Boolean) interfaceC5122Z2.getValue();
                    bool.booleanValue();
                    String str10 = ((Boolean) interfaceC5122Z2.getValue()).booleanValue() ? "Connected" : "Sign in";
                    c5155q5.m8506Y(5004770);
                    Object m8497O5 = c5155q5.m8497O();
                    if (m8497O5 == c5112u) {
                        m8497O5 = new C7197E0(c5136g0, i9);
                        c5155q5.m8525i0(m8497O5);
                    }
                    c5155q5.m8536q(false);
                    AbstractC4554b0.m7596b("MyAnimeList", null, str4, null, (InterfaceC5040a) m8497O5, false, false, false, false, bool, str10, null, c5155q5, 24582, 0, 6634);
                }
                return c0900b;
        }
    }
}
