package p273f5;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.lifecycle.InterfaceC6230w;
import java.util.List;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.C0183B;
import p008B.C0265x0;
import p041E6.C0900B;
import p044F0.C1029i;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1147p;
import p059G6.C1326d;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p097L1.AbstractC2789f;
import p106M1.AbstractC2997b;
import p162T.AbstractC4288P1;
import p167T4.AbstractC4537L;
import p167T4.AbstractC4554b0;
import p167T4.AbstractC4582z;
import p167T4.EnumC4526A;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5130d0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p239b5.C6371W;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7730i;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p320k5.C9132P2;
import p320k5.C9180U6;
import p329l5.AbstractC9778V1;
import p329l5.C9815Z2;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p400u0.AbstractC11205b;
import p407v.AbstractC11365d;
import p407v.C11363c;

/* renamed from: f5.P */
/* loaded from: classes3.dex */
public final class C7221P implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f29334m = 0;

    /* renamed from: n */
    public final /* synthetic */ boolean f29335n;

    /* renamed from: o */
    public final /* synthetic */ boolean f29336o;

    /* renamed from: p */
    public final /* synthetic */ boolean f29337p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f29338q;

    /* renamed from: r */
    public final /* synthetic */ Object f29339r;

    /* renamed from: s */
    public final /* synthetic */ Object f29340s;

    /* renamed from: t */
    public final /* synthetic */ Object f29341t;

    /* renamed from: u */
    public final /* synthetic */ Object f29342u;

    /* renamed from: v */
    public final /* synthetic */ Object f29343v;

    public C7221P(C1326d c1326d, boolean z8, boolean z9, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5040a interfaceC5040a, boolean z10, InterfaceC5044e interfaceC5044e) {
        this.f29339r = c1326d;
        this.f29335n = z8;
        this.f29336o = z9;
        this.f29338q = interfaceC5122Z;
        this.f29340s = interfaceC5122Z2;
        this.f29341t = interfaceC5122Z3;
        this.f29342u = interfaceC5040a;
        this.f29337p = z10;
        this.f29343v = interfaceC5044e;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        boolean z8;
        boolean z9;
        boolean z10;
        C5155q c5155q;
        C0900B c0900b = C0900B.f3255a;
        Object obj4 = this.f29342u;
        Object obj5 = this.f29343v;
        Object obj6 = C5145l.f20694a;
        Object obj7 = this.f29341t;
        Object obj8 = this.f29340s;
        boolean z11 = this.f29335n;
        InterfaceC5122Z interfaceC5122Z = this.f29338q;
        Object obj9 = this.f29339r;
        switch (this.f29334m) {
            case 0:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightModal");
                if ((intValue & 17) != 16 || !c5155q2.m8487E()) {
                    AbstractC4582z.m7613l("Data", "Back up to a file", "Settings, saved anime, Continue Watching and recent searches. Downloaded episodes stay on this device — they are too large for a file like this.", null, c5155q2, 54);
                    c5155q2.m8506Y(-2098191501);
                    C1326d c1326d = (C1326d) obj9;
                    if (c1326d.isEmpty()) {
                        z8 = false;
                    } else {
                        String m8443n = AbstractC5147m.m8443n("Include ", AbstractC1147p.m2306R0(c1326d, " and ", null, null, 0, null, null, 62), " login");
                        boolean booleanValue = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                        c5155q2.m8506Y(5004770);
                        Object m8497O = c5155q2.m8497O();
                        if (m8497O == obj6) {
                            m8497O = new C6371W(11, interfaceC5122Z);
                            c5155q2.m8525i0(m8497O);
                        }
                        InterfaceC5042c interfaceC5042c = (InterfaceC5042c) m8497O;
                        z8 = false;
                        c5155q2.m8536q(false);
                        AbstractC4554b0.m7599e(m8443n, booleanValue, interfaceC5042c, null, "Signs a new device in without signing in again", false, c5155q2, 24960, 40);
                    }
                    c5155q2.m8536q(z8);
                    c5155q2.m8506Y(-2098180170);
                    InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) obj8;
                    if (z11) {
                        boolean m12570d = AbstractC7277l1.m12570d(interfaceC5122Z2);
                        c5155q2.m8506Y(5004770);
                        Object m8497O2 = c5155q2.m8497O();
                        if (m8497O2 == obj6) {
                            m8497O2 = new C6371W(12, interfaceC5122Z2);
                            c5155q2.m8525i0(m8497O2);
                        }
                        InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) m8497O2;
                        z9 = false;
                        c5155q2.m8536q(false);
                        AbstractC4554b0.m7599e("Include MyAnimeList sign-in", m12570d, interfaceC5042c2, null, "One-time and short-lived: confirm on MAL now, restore soon", false, c5155q2, 24966, 40);
                    } else {
                        z9 = false;
                    }
                    c5155q2.m8536q(z9);
                    c5155q2.m8506Y(-2098169207);
                    C7735n c7735n = C7735n.f31624m;
                    InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) obj7;
                    if (this.f29336o) {
                        String str = (String) interfaceC5122Z3.getValue();
                        InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC6079e.m10214e(c7735n, 1.0f), 0.0f, 12, 0.0f, 0.0f, 13);
                        c5155q2.m8506Y(5004770);
                        Object m8497O3 = c5155q2.m8497O();
                        if (m8497O3 == obj6) {
                            m8497O3 = new C6371W(13, interfaceC5122Z3);
                            c5155q2.m8525i0(m8497O3);
                        }
                        c5155q2.m8536q(false);
                        AbstractC4288P1.m7427a(str, (InterfaceC5042c) m8497O3, m10201l, false, null, AbstractC7293r.f29903p, null, null, null, null, false, null, null, null, true, 0, 0, null, null, c5155q2, 1573296, 12582912, 8257464);
                        z10 = false;
                        AbstractC4537L.m7584b(0, 2, c5155q2, null, "Write this down. The logins are encrypted with it, this app cannot recover it, and you will be asked for it on the other device. At least 8 characters.");
                        AbstractC4582z.m7610i("Anyone who has both the file and the passphrase can use your account.", null, EnumC4526A.f17481n, c5155q2, 390, 2);
                    } else {
                        z10 = false;
                    }
                    c5155q2.m8536q(z10);
                    c5155q2.m8506Y(-2098142096);
                    if (AbstractC7277l1.m12570d(interfaceC5122Z2) && z11) {
                        AbstractC4582z.m7610i("MyAnimeList replaces its refresh token every time it is used, so the file cannot carry your login itself. Instead it carries one sign-in made on the other device's behalf: MAL will ask you to confirm in a moment, and the device you restore on gets a session of its own. It works once, and not for long.", null, EnumC4526A.f17481n, c5155q2, 384, 2);
                    }
                    c5155q2.m8536q(false);
                    InterfaceC7738q m10201l2 = AbstractC6075a.m10201l(AbstractC6079e.m10214e(c7735n, 1.0f), 0.0f, 18, 0.0f, 0.0f, 13);
                    C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f807b, C7723b.f31609w, c5155q2, 54);
                    int i8 = c5155q2.f20740P;
                    InterfaceC5142j0 m8533n = c5155q2.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10201l2);
                    InterfaceC1392l.f4899d.getClass();
                    InterfaceC5040a interfaceC5040a = C1390k.f4891b;
                    c5155q2.m8513c0();
                    if (c5155q2.f20739O) {
                        c5155q2.m8532m(interfaceC5040a);
                    } else {
                        c5155q2.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i8))) {
                        AbstractC10303E.m16437A(i8, c5155q2, i8, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
                    AbstractC4582z.m7615n(6, 28, (InterfaceC5040a) obj4, c5155q2, null, "Cancel", false, false);
                    boolean booleanValue2 = ((Boolean) interfaceC5122Z2.getValue()).booleanValue();
                    boolean z12 = this.f29335n;
                    String str2 = (booleanValue2 && z12) ? "Confirm on MAL" : "Save backup";
                    boolean z13 = this.f29336o;
                    boolean z14 = !z13 || this.f29337p;
                    InterfaceC7738q m10201l3 = AbstractC6075a.m10201l(c7735n, 4, 0.0f, 0.0f, 0.0f, 14);
                    c5155q2.m8506Y(-1224400529);
                    InterfaceC5044e interfaceC5044e = (InterfaceC5044e) obj5;
                    boolean m8520g = c5155q2.m8520g(interfaceC5044e) | c5155q2.m8522h(z13) | c5155q2.m8522h(z12);
                    Object m8497O4 = c5155q2.m8497O();
                    if (m8520g || m8497O4 == obj6) {
                        m8497O4 = new C7219O(interfaceC5044e, z12, interfaceC5122Z3, z13, interfaceC5122Z2);
                        c5155q2.m8525i0(m8497O4);
                    }
                    c5155q2.m8536q(false);
                    AbstractC4582z.m7609h(24960, 0, (InterfaceC5040a) m8497O4, c5155q2, m10201l3, str2, z14, false);
                    c5155q2.m8536q(true);
                    break;
                } else {
                    c5155q2.m8500S();
                    break;
                }
                break;
            default:
                InterfaceC7738q interfaceC7738q = (InterfaceC7738q) obj;
                C5155q c5155q3 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h(interfaceC7738q, "modifier");
                if ((intValue2 & 6) == 0) {
                    intValue2 |= c5155q3.m8520g(interfaceC7738q) ? 4 : 2;
                }
                if ((intValue2 & 19) != 18 || !c5155q3.m8487E()) {
                    InterfaceC7738q m10176b = AbstractC6065a.m10176b(AbstractC10102f.m16048O(interfaceC7738q), ((C9180U6) obj9).f38627h, AbstractC10513V.f44630a);
                    InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
                    int i9 = c5155q3.f20740P;
                    InterfaceC5142j0 m8533n2 = c5155q3.m8533n();
                    InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q3, m10176b);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q3.m8513c0();
                    if (c5155q3.f20739O) {
                        c5155q3.m8532m(c1388j);
                    } else {
                        c5155q3.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q3, m587e);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q3, m8533n2);
                    C1386i c1386i2 = C1390k.f4896g;
                    if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i9))) {
                        AbstractC10303E.m16437A(i9, c5155q3, i9, c1386i2);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q3, m13360c2);
                    AbstractC11205b abstractC11205b = (AbstractC11205b) interfaceC5122Z.getValue();
                    C9132P2 c9132p2 = (C9132P2) obj8;
                    String str3 = (String) obj7;
                    if (z11) {
                        c5155q3.m8506Y(1202062474);
                        AbstractC9778V1.m15939a(c9132p2, AbstractC6079e.f24408c, 0, 0, false, 0, 0, str3, null, c5155q3, 28080, 352);
                        c5155q = c5155q3;
                        c5155q.m8536q(false);
                    } else {
                        c5155q = c5155q3;
                        if (abstractC11205b != null) {
                            c5155q.m8506Y(1202236942);
                            int i10 = c9132p2.f38350a;
                            c5155q.m8506Y(-1633490746);
                            boolean m8516e = c5155q.m8516e(i10) | c5155q.m8520g(str3);
                            Object m8497O5 = c5155q.m8497O();
                            if (m8516e || m8497O5 == obj6) {
                                m8497O5 = AbstractC11365d.m18570a(-1.0f);
                                c5155q.m8525i0(m8497O5);
                            }
                            C11363c c11363c = (C11363c) m8497O5;
                            c5155q.m8536q(false);
                            AbstractC2997b mo3697h = ((InterfaceC6230w) c5155q.m8530l(AbstractC2789f.f9844a)).mo3697h();
                            boolean z15 = this.f29336o;
                            Boolean valueOf = Boolean.valueOf(z15);
                            boolean z16 = this.f29337p;
                            Object[] objArr = {valueOf, Boolean.valueOf(z16), mo3697h, abstractC11205b};
                            c5155q.m8506Y(-1224400529);
                            boolean m8522h = c5155q.m8522h(z15) | c5155q.m8522h(z16) | c5155q.m8524i(mo3697h) | c5155q.m8524i(c11363c);
                            Object m8497O6 = c5155q.m8497O();
                            if (m8522h || m8497O6 == obj6) {
                                Object c9815z2 = new C9815Z2(z15, z16, mo3697h, c11363c, null);
                                c5155q.m8525i0(c9815z2);
                                m8497O6 = c9815z2;
                            }
                            c5155q.m8536q(false);
                            AbstractC5157r.m8590j(objArr, (InterfaceC5044e) m8497O6, c5155q);
                            AbstractC10108l.m16106I(abstractC11205b, c9132p2.f38352c, AbstractC6079e.f24408c, z15 ? new C7730i(((Number) c11363c.m18567d()).floatValue(), 0.0f) : C7723b.f31603q, z15 ? C1029i.f3681c : C1029i.f3680b, 0.0f, null, c5155q, 384, 96);
                            c5155q.m8536q(false);
                        } else if (((C5130d0) obj5).m8389f() >= ((List) obj4).size()) {
                            c5155q.m8506Y(-792461956);
                            AbstractC9778V1.m15939a(C9132P2.m15267a(c9132p2, null, null, null, 0, 0, "", "", null, null, null, null, null, 0, null, null, 16771071), AbstractC6079e.f24408c, 0, 0, false, 0, 0, null, null, c5155q, 28080, 480);
                            c5155q.m8536q(false);
                        } else {
                            c5155q.m8506Y(1203631694);
                            c5155q.m8536q(false);
                        }
                    }
                    c5155q.m8536q(true);
                    break;
                } else {
                    c5155q3.m8500S();
                    break;
                }
                break;
        }
        return c0900b;
    }

    public C7221P(C9180U6 c9180u6, boolean z8, C9132P2 c9132p2, String str, boolean z9, boolean z10, List list, InterfaceC5122Z interfaceC5122Z, C5130d0 c5130d0) {
        this.f29339r = c9180u6;
        this.f29335n = z8;
        this.f29340s = c9132p2;
        this.f29341t = str;
        this.f29336o = z9;
        this.f29337p = z10;
        this.f29342u = list;
        this.f29338q = interfaceC5122Z;
        this.f29343v = c5130d0;
    }
}
