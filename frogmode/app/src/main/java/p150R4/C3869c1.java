package p150R4;

import android.content.Context;
import android.text.format.Formatter;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6076b;
import androidx.compose.foundation.layout.C6077c;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.HorizontalAlignElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import com.anilili.data.model.EpisodeItem;
import com.anilili.p250ui.adaptive.AbstractC6567a;
import com.google.android.gms.internal.cast.AbstractC6577C;
import com.google.android.gms.internal.cast.AbstractC6581D;
import com.google.android.gms.internal.cast.AbstractC6689e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.chromium.net.UrlRequest;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p008B.AbstractC0220b;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0183B;
import p008B.C0213V;
import p008B.C0222c;
import p008B.C0230g;
import p008B.C0253r0;
import p008B.C0265x0;
import p008B.InterfaceC0267y0;
import p015B6.C0367e;
import p017C.C0404d;
import p026D.C0511s;
import p039E4.C0827c;
import p041E6.C0900B;
import p041E6.C0911j;
import p044F0.InterfaceC0997J;
import p050F6.AbstractC1148q;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p066H4.C1471x;
import p069I.AbstractC1523g;
import p069I.C1522f;
import p070I0.AbstractC1652w0;
import p070I0.C1616k0;
import p076I6.AbstractC1790a;
import p091K4.C2294V9;
import p100L4.C2792A;
import p100L4.C2880c2;
import p100L4.EnumC2892f2;
import p100L4.EnumC2893g;
import p100L4.EnumC2896g2;
import p100L4.EnumC2900h2;
import p100L4.EnumC2904i2;
import p100L4.EnumC2908j2;
import p100L4.EnumC2916l2;
import p100L4.EnumC2932r;
import p109M4.C3016L;
import p109M4.C3018N;
import p109M4.C3019O;
import p125O4.C3306O;
import p125O4.InterfaceC3294L;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p129P.AbstractC3489c;
import p137Q0.C3608D;
import p137Q0.C3615K;
import p137Q0.C3617M;
import p137Q0.C3622c;
import p141Q4.AbstractC3692p;
import p141Q4.C3679c;
import p141Q4.C3693q;
import p141Q4.C3699w;
import p159S4.AbstractC4107R1;
import p159S4.C4066D1;
import p162T.AbstractC4233E;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4277M3;
import p162T.AbstractC4352e2;
import p162T.AbstractC4362g2;
import p162T.AbstractC4389m;
import p162T.C4224C0;
import p162T.C4228D;
import p162T.C4272L3;
import p162T.C4370i0;
import p167T4.AbstractC4537L;
import p167T4.AbstractC4554b0;
import p167T4.AbstractC4582z;
import p167T4.C4556c0;
import p174U3.AbstractC4759u;
import p184V4.AbstractC4925I1;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5130d0;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p195W6.InterfaceC5441h;
import p211Y4.AbstractC5760c;
import p211Y4.AbstractC5773p;
import p211Y4.C5775r;
import p213Y6.AbstractC5779a;
import p228a5.AbstractC5927D0;
import p228a5.C5963W;
import p235b1.C6307i;
import p244c1.AbstractC6453h;
import p244c1.AbstractC6463r;
import p244c1.C6450e;
import p244c1.C6460o;
import p244c1.EnumC6458m;
import p244c1.InterfaceC6447b;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p264e5.C6982b;
import p266e7.AbstractC7049p;
import p273f5.AbstractC7277l1;
import p273f5.C7197E0;
import p273f5.C7200F0;
import p273f5.C7234W;
import p273f5.C7270j0;
import p273f5.C7317z;
import p282g5.AbstractC7504j;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7728g;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC7808B3;
import p300i5.AbstractC7937O3;
import p300i5.AbstractC7985T7;
import p300i5.AbstractC8164m3;
import p300i5.C7851F6;
import p304j$.time.format.DateTimeFormatter;
import p316k1.AbstractC8970b;
import p320k5.C9014C1;
import p320k5.C9038E7;
import p320k5.C9132P2;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p320k5.C9193W1;
import p320k5.C9227a;
import p320k5.C9253c5;
import p320k5.C9402s0;
import p320k5.EnumC9062H4;
import p320k5.EnumC9348m0;
import p329l5.AbstractC9761T2;
import p329l5.AbstractC9778V1;
import p329l5.AbstractC9802X7;
import p329l5.AbstractC9814Z1;
import p329l5.AbstractC9820Z7;
import p329l5.C9794X;
import p329l5.C9839b7;
import p329l5.C9897i;
import p329l5.C9935m1;
import p329l5.C9980r1;
import p329l5.C9989s1;
import p333m0.AbstractC10102f;
import p340m7.C10207e;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10548x;
import p396t3.C11122w;
import p399u.InterfaceC11202y;
import p408v0.C11428g;
import p442z0.AbstractC12295c;
import p442z0.C12293a;
import p446z4.EnumC12436d;

/* renamed from: R4.c1 */
/* loaded from: classes3.dex */
public final class C3869c1 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f14088m;

    /* renamed from: n */
    public final /* synthetic */ Object f14089n;

    /* renamed from: o */
    public final /* synthetic */ Object f14090o;

    /* renamed from: p */
    public final /* synthetic */ Object f14091p;

    /* renamed from: q */
    public final /* synthetic */ Object f14092q;

    public /* synthetic */ C3869c1(int i8, Object obj, Object obj2, Object obj3, Object obj4, boolean z8) {
        this.f14088m = i8;
        this.f14089n = obj;
        this.f14090o = obj2;
        this.f14092q = obj3;
        this.f14091p = obj4;
    }

    /* renamed from: f */
    private final Object m7077f(Object obj, Object obj2, Object obj3) {
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0404d) obj, "$this$item");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C3306O c3306o = C3306O.f11891a;
            List list = AbstractC7277l1.f29576a;
            String m5870g = C3306O.m5870g((Context) this.f14089n, (InterfaceC3294L) ((InterfaceC5122Z) this.f14091p).getValue());
            boolean m5223c = ((EnumC2932r) ((InterfaceC5122Z) this.f14090o).getValue()).m5223c();
            c5155q.m8506Y(5004770);
            Object m8497O = c5155q.m8497O();
            if (m8497O == C5145l.f20694a) {
                m8497O = new C7197E0((C5136g0) this.f14092q, 10);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC4554b0.m7596b("Save location", null, "Internal storage, a memory card, or a folder you pick", m5870g, (InterfaceC5040a) m8497O, m5223c, false, false, false, null, null, null, c5155q, 24966, 0, 8130);
        }
        return C0900B.f3255a;
    }

    /* renamed from: g */
    private final Object m7078g(Object obj, Object obj2, Object obj3) {
        C5155q c5155q = (C5155q) obj2;
        ((Number) obj3).intValue();
        AbstractC5444k.m9028h((InterfaceC11202y) obj, "$this$AnimatedVisibility");
        C7735n c7735n = C7735n.f31624m;
        FillElement fillElement = AbstractC6079e.f24408c;
        Float valueOf = Float.valueOf(0.0f);
        long j8 = C10548x.f44714b;
        InterfaceC7738q m10175a = AbstractC6065a.m10175a(fillElement, C2792A.m5114t(new C0911j[]{new C0911j(valueOf, new C10548x(C10548x.m17061c(0.82f, j8))), new C0911j(Float.valueOf(0.55f), new C10548x(C10548x.m17061c(0.4f, j8))), new C0911j(Float.valueOf(1.0f), new C10548x(C10548x.f44720h))}, 0.0f, 0.0f, 14));
        InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
        int i8 = c5155q.f20740P;
        InterfaceC5142j0 m8533n = c5155q.m8533n();
        InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10175a);
        InterfaceC1392l.f4899d.getClass();
        C1388j c1388j = C1390k.f4891b;
        c5155q.m8513c0();
        if (c5155q.f20739O) {
            c5155q.m8532m(c1388j);
        } else {
            c5155q.m8531l0();
        }
        C1386i c1386i = C1390k.f4895f;
        AbstractC5157r.m8579d0(c1386i, c5155q, m587e);
        C1386i c1386i2 = C1390k.f4894e;
        AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n);
        C1386i c1386i3 = C1390k.f4896g;
        if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
            AbstractC10303E.m16437A(i8, c5155q, i8, c1386i3);
        }
        C1386i c1386i4 = C1390k.f4893d;
        AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c);
        InterfaceC7738q m10214e = AbstractC6079e.m10214e(AbstractC6079e.m10227r(AbstractC6075a.m10201l(AbstractC0220b.m551m(C6076b.f24403a.mo590a(c7735n, C7723b.f31602p)), 28, 0.0f, 24, 0.0f, 10), 0.0f, 460, 1), 1.0f);
        C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.m577h(8), C7723b.f31611y, c5155q, 6);
        int i9 = c5155q.f20740P;
        InterfaceC5142j0 m8533n2 = c5155q.m8533n();
        InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10214e);
        c5155q.m8513c0();
        if (c5155q.f20739O) {
            c5155q.m8532m(c1388j);
        } else {
            c5155q.m8531l0();
        }
        AbstractC5157r.m8579d0(c1386i, c5155q, m591a);
        AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n2);
        if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
            AbstractC10303E.m16437A(i9, c5155q, i9, c1386i3);
        }
        AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
        c5155q.m8506Y(-2060044871);
        String str = (String) this.f14089n;
        if (!AbstractC7049p.m12354c1(str)) {
            AbstractC7808B3.m13453a(str, 96, 360, AbstractC6075a.m10201l(c7735n, 0.0f, 0.0f, 0.0f, 4, 7), AbstractC6929b.m12224b(-2025415968, new C3018N(str, 13), c5155q), c5155q, 28080);
        }
        c5155q.m8536q(false);
        c5155q.m8506Y(-2060016860);
        String str2 = (String) this.f14090o;
        if (!AbstractC7049p.m12354c1(str2)) {
            AbstractC4237E3.m7395b(str2, null, C10548x.m17061c(0.92f, C10548x.f44717e), 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16150k, c5155q, 384, 3120, 55290);
            c5155q = c5155q;
        }
        c5155q.m8536q(false);
        c5155q.m8506Y(-2060004379);
        String str3 = (String) this.f14091p;
        if (!AbstractC7049p.m12354c1(str3)) {
            C5155q c5155q2 = c5155q;
            AbstractC4237E3.m7395b(str3, null, C10548x.m17061c(0.62f, C10548x.f44717e), 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16153n, c5155q2, 384, 3120, 55290);
            c5155q = c5155q2;
        }
        c5155q.m8536q(false);
        c5155q.m8506Y(-2059991698);
        String str4 = (String) this.f14092q;
        if (!AbstractC7049p.m12354c1(str4)) {
            C5155q c5155q3 = c5155q;
            AbstractC4237E3.m7395b(str4, null, C10548x.m17061c(0.78f, C10548x.f44717e), 0L, null, null, 0L, null, 0L, 2, false, 4, 0, null, ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16151l, c5155q3, 384, 3120, 55290);
            c5155q = c5155q3;
        }
        AbstractC5147m.m8422A(c5155q, false, true, true);
        return C0900B.f3255a;
    }

    /* renamed from: h */
    private final Object m7079h(Object obj, Object obj2, Object obj3) {
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0183B) obj, "$this$ModalBottomSheet");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            float f8 = 18;
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC7739r.m13358a(AbstractC6079e.m10214e(c7735n, 1.0f), new C0213V(3, 5)), f8, 0.0f, f8, f8, 2);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
            int i8 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10201l);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m591a);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
                AbstractC10303E.m16437A(i8, c5155q, i8, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            AbstractC0254s.m583a(AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6079e.m10222m(AbstractC6075a.m10201l(c7735n, 0.0f, 9, 0.0f, 12, 5).mo483j(new HorizontalAlignElement(C7723b.f31612z)), 30, 3), AbstractC1523g.m3266b(99)), AbstractC8164m3.f34812f, AbstractC10513V.f44630a), c5155q, 0);
            AbstractC7937O3.m13552b((String) this.f14089n, (String) this.f14090o, (InterfaceC5040a) this.f14092q, null, c5155q, 0, 8);
            long m13027e = AbstractC7504j.m13027e(c5155q);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero");
            }
            AbstractC6463r.m11195o(m13027e, new LayoutWeightElement(1.0f, false), null, (C6928a) this.f14091p, c5155q, 0, 4);
            c5155q.m8536q(true);
        }
        return C0900B.f3255a;
    }

    /* renamed from: j */
    private final Object m7080j(Object obj, Object obj2, Object obj3) {
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0183B) obj, "$this$ScrollHintColumn");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC7985T7.m13656j((C7851F6) this.f14089n, (List) this.f14090o, (Set) this.f14091p, (InterfaceC5042c) this.f14092q, c5155q, 0);
        }
        return C0900B.f3255a;
    }

    /* renamed from: k */
    private final Object m7081k(Object obj, Object obj2, Object obj3) {
        String concat;
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0404d) obj, "$this$item");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            AbstractC4759u.m7893n(c5155q, AbstractC6079e.m10216g(C7735n.f31624m, 18));
            C9227a c9227a = (C9227a) this.f14089n;
            if (c9227a == null || (concat = AbstractC5147m.m8427F("More from ", c9227a.m15384a())) == null) {
                concat = "More ".concat(AbstractC6689e.m11940I(((C9132P2) this.f14090o).f38354e));
            }
            AbstractC9778V1.m15956r(concat, null, null, c5155q, 0, 14);
            float f8 = 16;
            float f9 = 10;
            C0253r0 c0253r0 = new C0253r0(f8, f9, f8, f9);
            C0230g m577h = AbstractC0240l.m577h(12);
            c5155q.m8506Y(-1633490746);
            List list = (List) this.f14091p;
            boolean m8524i = c5155q.m8524i(list);
            C9181U7 c9181u7 = (C9181U7) this.f14092q;
            boolean m8520g = m8524i | c5155q.m8520g(c9181u7);
            Object m8497O = c5155q.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                m8497O = new C9794X(list, c9181u7, 0);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC12295c.m19527d(null, null, c0253r0, false, m577h, null, null, false, (InterfaceC5042c) m8497O, c5155q, 24960, 235);
        }
        return C0900B.f3255a;
    }

    /* renamed from: m */
    private final Object m7082m(Object obj, Object obj2, Object obj3) {
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0511s) obj, "$this$item");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8506Y(-1224400529);
            List list = (List) this.f14089n;
            boolean m8524i = c5155q.m8524i(list);
            C5130d0 c5130d0 = (C5130d0) this.f14090o;
            boolean m8520g = m8524i | c5155q.m8520g(c5130d0);
            C10207e c10207e = (C10207e) this.f14091p;
            boolean m8524i2 = m8520g | c5155q.m8524i(c10207e);
            C9193W1 c9193w1 = (C9193W1) this.f14092q;
            boolean m8520g2 = m8524i2 | c5155q.m8520g(c9193w1);
            Object m8497O = c5155q.m8497O();
            if (m8520g2 || m8497O == C5145l.f20694a) {
                C4066D1 c4066d1 = new C4066D1(list, (Object) c10207e, c5130d0, (Object) c9193w1, 16);
                c5155q.m8525i0(c4066d1);
                m8497O = c4066d1;
            }
            c5155q.m8536q(false);
            AbstractC9778V1.m15952n("Retry search", null, (InterfaceC5040a) m8497O, null, false, false, c5155q, 24630, 40);
        }
        return C0900B.f3255a;
    }

    /* renamed from: n */
    private final Object m7083n(Object obj, Object obj2, Object obj3) {
        C5112U c5112u;
        InterfaceC5122Z interfaceC5122Z;
        char c6;
        int i8 = 0;
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0183B) obj, "$this$DropdownMenu");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8506Y(-1837828847);
            EnumC9062H4 enumC9062H4 = ((C9181U7) this.f14089n).f38639a;
            EnumC9062H4 enumC9062H42 = EnumC9062H4.f37944y;
            C5112U c5112u2 = C5145l.f20694a;
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) this.f14091p;
            if (enumC9062H4 == enumC9062H42) {
                C6928a c6928a = AbstractC9814Z1.f41661a;
                c5155q.m8506Y(5004770);
                Object m8497O = c5155q.m8497O();
                if (m8497O == c5112u2) {
                    m8497O = new C9935m1(3, interfaceC5122Z2);
                    c5155q.m8525i0(m8497O);
                }
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O;
                c5155q.m8536q(false);
                C11122w c11122w = (C11122w) ((InterfaceC5122Z) this.f14090o).getValue();
                c5112u = c5112u2;
                interfaceC5122Z = interfaceC5122Z2;
                c6 = 1;
                AbstractC4389m.m7495b(c6928a, interfaceC5040a, null, null, null, c11122w != null && AbstractC6577C.m11717e((String) this.f14092q, c11122w), null, null, c5155q, 54, 476);
            } else {
                c5112u = c5112u2;
                interfaceC5122Z = interfaceC5122Z2;
                c6 = 1;
            }
            c5155q.m8536q(false);
            Integer[] numArr = new Integer[5];
            numArr[0] = 0;
            numArr[c6] = 15;
            numArr[2] = 30;
            numArr[3] = 45;
            numArr[4] = 60;
            Iterator it = AbstractC1148q.m2345h0(numArr).iterator();
            while (it.hasNext()) {
                int intValue2 = ((Number) it.next()).intValue();
                C6928a m12224b = AbstractC6929b.m12224b(748888402, new C9989s1(intValue2, i8), c5155q);
                c5155q.m8506Y(-1633490746);
                boolean m8516e = c5155q.m8516e(intValue2);
                Object m8497O2 = c5155q.m8497O();
                if (m8516e || m8497O2 == c5112u) {
                    m8497O2 = new C9980r1(intValue2, interfaceC5122Z, 0);
                    c5155q.m8525i0(m8497O2);
                }
                c5155q.m8536q(false);
                AbstractC4389m.m7495b(m12224b, (InterfaceC5040a) m8497O2, null, null, null, false, null, null, c5155q, 6, 508);
            }
        }
        return C0900B.f3255a;
    }

    /* renamed from: o */
    private final Object m7084o(Object obj, Object obj2, Object obj3) {
        boolean z8;
        C6077c c6077c = (C6077c) obj;
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h(c6077c, "$this$BoxWithConstraints");
        if ((intValue & 6) == 0) {
            intValue |= c5155q.m8520g(c6077c) ? 4 : 2;
        }
        if ((intValue & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            boolean z9 = Float.compare(c6077c.m10204c(), (float) 600) >= 0;
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC8970b.m15015T(AbstractC6079e.m10227r(c7735n, 0.0f, 720, 1).mo483j(AbstractC6079e.f24408c), AbstractC8970b.m15009J(c5155q)), 0.0f, 0.0f, 0.0f, 32, 7);
            C0222c c0222c = AbstractC0240l.f808c;
            C7728g c7728g = C7723b.f31611y;
            C0181A m591a = AbstractC0266y.m591a(c0222c, c7728g, c5155q, 0);
            int i8 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10201l);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q, m591a);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
                AbstractC10303E.m16437A(i8, c5155q, i8, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c);
            C9181U7 c9181u7 = (C9181U7) this.f14089n;
            String str = (String) this.f14090o;
            AbstractC9761T2.m15922k(c9181u7, str, null, c5155q, 0, 4);
            InterfaceC7738q m10199j = AbstractC6075a.m10199j(c7735n, 16, 0.0f, 2);
            C0181A m591a2 = AbstractC0266y.m591a(c0222c, c7728g, c5155q, 0);
            int i9 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10199j);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q, m591a2);
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n2);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                AbstractC10303E.m16437A(i9, c5155q, i9, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
            switch (str.hashCode()) {
                case -1901885695:
                    z8 = false;
                    if (str.equals("Player")) {
                        c5155q.m8506Y(386625954);
                        AbstractC9761T2.m15923l(0, c5155q);
                        c5155q.m8536q(false);
                        break;
                    }
                    c5155q.m8506Y(-899013805);
                    c5155q.m8536q(z8);
                    break;
                case -1851112221:
                    z8 = false;
                    if (str.equals("Reader")) {
                        c5155q.m8506Y(-899437079);
                        AbstractC6577C.m11724l((C9402s0) this.f14091p, c5155q, 0);
                        AbstractC9761T2.m15915d("Chapter order", true, c5155q, 54, 0);
                        c5155q.m8536q(false);
                        break;
                    }
                    c5155q.m8506Y(-899013805);
                    c5155q.m8536q(z8);
                    break;
                case -357223528:
                    z8 = false;
                    if (str.equals("Sources")) {
                        c5155q.m8506Y(386634418);
                        AbstractC9761T2.m15932u(c9181u7.f38639a, c5155q, 0);
                        c5155q.m8536q(false);
                        break;
                    }
                    c5155q.m8506Y(-899013805);
                    c5155q.m8536q(z8);
                    break;
                case 66049:
                    z8 = false;
                    if (str.equals("App")) {
                        c5155q.m8506Y(386636610);
                        AbstractC9761T2.m15930s(0, c5155q);
                        c5155q.m8536q(false);
                        break;
                    }
                    c5155q.m8506Y(-899013805);
                    c5155q.m8536q(z8);
                    break;
                case 2052667023:
                    if (str.equals("Donate")) {
                        c5155q.m8506Y(386638460);
                        EnumC9062H4 enumC9062H4 = EnumC9062H4.f37937r;
                        c5155q.m8506Y(5004770);
                        C1616k0 c1616k0 = (C1616k0) this.f14092q;
                        boolean m8524i = c5155q.m8524i(c1616k0);
                        Object m8497O = c5155q.m8497O();
                        if (m8524i || m8497O == C5145l.f20694a) {
                            C7200F0 c7200f0 = new C7200F0(1, c1616k0, C1616k0.class, "openUri", "openUri(Ljava/lang/String;)V", 0, 29);
                            c5155q.m8525i0(c7200f0);
                            m8497O = c7200f0;
                        }
                        c5155q.m8536q(false);
                        AbstractC6453h.m11084d(enumC9062H4, null, z9, (InterfaceC5042c) ((AbstractC5442i) m8497O), c5155q, 6);
                        c5155q = c5155q;
                        c5155q.m8536q(false);
                        break;
                    }
                    break;
                default:
                    z8 = false;
                    c5155q.m8506Y(-899013805);
                    c5155q.m8536q(z8);
                    break;
            }
            c5155q.m8536q(true);
            c5155q.m8536q(true);
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00dd, code lost:
    
        if (r2 == null) goto L28;
     */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object m7085p(Object obj, Object obj2, Object obj3) {
        String str;
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0404d) obj, "$this$item");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6079e.m10214e(c7735n, 1.0f), 16, 10);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q, 48);
            int i8 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10198i);
            InterfaceC1392l.f4899d.getClass();
            InterfaceC5040a interfaceC5040a = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(interfaceC5040a);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m589b);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
                AbstractC10303E.m16437A(i8, c5155q, i8, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            C11428g m9601u = AbstractC5779a.m9601u();
            c5155q.m8506Y(5004770);
            C9181U7 c9181u7 = (C9181U7) this.f14089n;
            boolean m8520g = c5155q.m8520g(c9181u7);
            Object m8497O = c5155q.m8497O();
            if (m8520g || m8497O == C5145l.f20694a) {
                m8497O = new C9897i(16, c9181u7);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC9778V1.m15954p(m9601u, "Back", (InterfaceC5040a) m8497O, null, 0L, c5155q, 48, 24);
            C9253c5 c9253c5 = (C9253c5) ((InterfaceC5122Z) this.f14091p).getValue();
            C9038E7 c9038e7 = (C9038E7) this.f14090o;
            if (c9253c5 != null) {
                str = c9253c5.f39004a;
                if (AbstractC7049p.m12354c1(str)) {
                    str = c9038e7.f37818b;
                }
            }
            str = c9038e7.f37818b;
            C3617M c3617m = AbstractC9820Z7.f41703b;
            long j8 = ((C9180U6) this.f14092q).f38630k;
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(c7735n, 12, 0.0f, 0.0f, 0.0f, 14);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            AbstractC4237E3.m7395b(str, m10201l.mo483j(new LayoutWeightElement(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true)), j8, 0L, null, null, 0L, null, 0L, 2, false, 2, 0, null, c3617m, c5155q, 0, 1575984, 55288);
            c5155q.m8536q(true);
        }
        return C0900B.f3255a;
    }

    /* renamed from: q */
    private final Object m7086q(Object obj, Object obj2, Object obj3) {
        C6077c c6077c = (C6077c) obj;
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h(c6077c, "$this$BoxWithConstraints");
        if ((intValue & 6) == 0) {
            intValue |= c5155q.m8520g(c6077c) ? 4 : 2;
        }
        if ((intValue & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            float f8 = 4;
            int m10204c = (int) ((c6077c.m10204c() + f8) / (48.0f + f8));
            ArrayList arrayList = (ArrayList) this.f14089n;
            int m6301E = AbstractC3487a.m6301E(m10204c, 1, arrayList.size());
            AbstractC5157r.m8572a(AbstractC1652w0.f5732l.mo8381a(EnumC6458m.f25999m), AbstractC6929b.m12224b(904888623, new C9839b7(arrayList, m6301E, f8, ((C6450e) AbstractC1790a.m3865S(new C6450e(54), new C6450e((c6077c.m10204c() - ((m6301E - 1) * f8)) / m6301E))).f25985m, (C9181U7) this.f14090o, (C9402s0) this.f14092q, (InterfaceC5122Z) this.f14091p), c5155q), c5155q, 56);
        }
        return C0900B.f3255a;
    }

    /* renamed from: r */
    private final Object m7087r(Object obj, Object obj2, Object obj3) {
        C6077c c6077c = (C6077c) obj;
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h(c6077c, "$this$BoxWithConstraints");
        if ((intValue & 6) == 0) {
            intValue |= c5155q.m8520g(c6077c) ? 4 : 2;
        }
        if ((intValue & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            boolean z8 = Float.compare(c6077c.m10204c(), (float) 105) < 0;
            long m6368I = AbstractC3488b.m6368I(z8 ? 18 : 22);
            C3617M m6723a = C3617M.m6723a(AbstractC9820Z7.f41704c, 0L, m6368I, null, null, AbstractC3488b.m6367H(0.6d), null, null, 0, 0L, null, 16777085);
            EnumC9062H4 enumC9062H4 = (EnumC9062H4) this.f14090o;
            String m15198a = enumC9062H4.m15198a();
            if (!z8) {
                m15198a = "FROG ".concat(m15198a);
            }
            int i8 = (int) (C3615K.m6714a((C3615K) this.f14089n, m15198a, m6723a).f13107c >> 32);
            float mo627y = ((InterfaceC6447b) this.f14091p).mo627y(c6077c.m10204c()) - 2.0f;
            if (mo627y < 1.0f) {
                mo627y = 1.0f;
            }
            if (i8 < 1) {
                i8 = 1;
            }
            float f8 = mo627y / i8;
            float f9 = f8 <= 1.0f ? f8 : 1.0f;
            AbstractC3488b.m6407r(m6368I);
            long m6380U = AbstractC3488b.m6380U(C6460o.m11153c(m6368I) * f9, m6368I & 1095216660480L);
            long m6367H = AbstractC3488b.m6367H(0.6d);
            AbstractC3488b.m6407r(m6367H);
            C3617M m6723a2 = C3617M.m6723a(m6723a, 0L, m6380U, null, null, AbstractC3488b.m6380U(C6460o.m11153c(m6367H) * f9, m6367H & 1095216660480L), null, null, 0, 0L, null, 16777085);
            C9180U6 c9180u6 = (C9180U6) this.f14092q;
            if (z8) {
                c5155q.m8506Y(744053399);
                C7735n c7735n = C7735n.f31624m;
                C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
                int i9 = c5155q.f20740P;
                InterfaceC5142j0 m8533n = c5155q.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, c7735n);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j = C1390k.f4891b;
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8532m(c1388j);
                } else {
                    c5155q.m8531l0();
                }
                AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m591a);
                AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
                C1386i c1386i = C1390k.f4896g;
                if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i9))) {
                    AbstractC10303E.m16437A(i9, c5155q, i9, c1386i);
                }
                AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
                AbstractC4237E3.m7395b("FROG", null, c9180u6.f38630k, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, null, C3617M.m6723a(AbstractC9820Z7.f41707f, 0L, AbstractC3488b.m6368I(10), null, null, 0L, null, null, 0, 0L, null, 16777213), c5155q, 6, 3072, 57338);
                AbstractC4237E3.m7395b(enumC9062H4.m15198a(), null, c9180u6.f38620a, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, m6723a2, c5155q, 0, 3504, 51194);
                c5155q.m8536q(true);
                c5155q.m8536q(false);
            } else {
                c5155q.m8506Y(1591089149);
                C3622c c3622c = new C3622c();
                int m6742e = c3622c.m6742e(new C3608D(c9180u6.f38630k, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534));
                try {
                    c3622c.m6740c("FROG ");
                    c3622c.m6741d(m6742e);
                    m6742e = c3622c.m6742e(new C3608D(c9180u6.f38620a, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, 65534));
                    try {
                        c3622c.m6740c(enumC9062H4.m15198a());
                        c3622c.m6741d(m6742e);
                        AbstractC4237E3.m7396c(c3622c.m6743f(), null, 0L, 0L, null, 0L, null, 0L, 2, false, 1, 0, null, null, m6723a2, c5155q, 0, 3504, 116734);
                        c5155q.m8536q(false);
                    } finally {
                    }
                } finally {
                }
            }
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:304:0x09d8, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r5.m8497O(), java.lang.Integer.valueOf(r7)) == false) goto L306;
     */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0310  */
    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        Object obj4;
        boolean z8;
        Object obj5;
        int i8;
        Object obj6;
        long m13024b;
        Object obj7;
        String str;
        Object m8497O;
        Long l8;
        String str2;
        String str3;
        C5155q c5155q;
        String m378A;
        C7735n c7735n = C7735n.f31624m;
        Object obj8 = C5145l.f20694a;
        C0900B c0900b = C0900B.f3255a;
        Object obj9 = this.f14091p;
        Object obj10 = this.f14092q;
        Object obj11 = this.f14090o;
        Object obj12 = this.f14089n;
        switch (this.f14088m) {
            case 0:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightModal");
                if ((intValue & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    C0827c c0827c = (C0827c) obj12;
                    AbstractC4582z.m7613l("My lists", c0827c.f2971a, c0827c.f2972b.size() + " anime. " + AbstractC3780G1.m7012a0((EnumC12436d) obj11), null, c5155q2, 6);
                    C7735n c7735n2 = C7735n.f31624m;
                    InterfaceC7738q m10201l = AbstractC6075a.m10201l(AbstractC6079e.m10214e(c7735n2, 1.0f), 0.0f, (float) 18, 0.0f, 0.0f, 13);
                    C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f807b, C7723b.f31609w, c5155q2, 54);
                    int i9 = c5155q2.f20740P;
                    InterfaceC5142j0 m8533n = c5155q2.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10201l);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q2.m8513c0();
                    if (c5155q2.f20739O) {
                        c5155q2.m8532m(c1388j);
                    } else {
                        c5155q2.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m589b);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i9))) {
                        AbstractC10303E.m16437A(i9, c5155q2, i9, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
                    float f8 = 6;
                    InterfaceC7738q m10201l2 = AbstractC6075a.m10201l(c7735n2, 0.0f, 0.0f, f8, 0.0f, 11);
                    c5155q2.m8506Y(5004770);
                    InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) obj9;
                    boolean m8520g = c5155q2.m8520g(interfaceC5122Z);
                    Object m8497O2 = c5155q2.m8497O();
                    Object obj13 = m8497O2;
                    if (m8520g || m8497O2 == obj8) {
                        Object c3019o = new C3019O(23, interfaceC5122Z);
                        c5155q2.m8525i0(c3019o);
                        obj13 = c3019o;
                    }
                    c5155q2.m8536q(false);
                    AbstractC4582z.m7615n(24966, 8, (InterfaceC5040a) obj13, c5155q2, m10201l2, "Delete", false, true);
                    AbstractC4582z.m7615n(390, 24, (InterfaceC5040a) obj10, c5155q2, AbstractC6075a.m10201l(c7735n2, 0.0f, 0.0f, f8, 0.0f, 11), "Close", false, false);
                    c5155q2.m8506Y(5004770);
                    boolean m8520g2 = c5155q2.m8520g(interfaceC5122Z);
                    Object m8497O3 = c5155q2.m8497O();
                    Object obj14 = m8497O3;
                    if (m8520g2 || m8497O3 == obj8) {
                        Object c3019o2 = new C3019O(24, interfaceC5122Z);
                        c5155q2.m8525i0(c3019o2);
                        obj14 = c3019o2;
                    }
                    c5155q2.m8536q(false);
                    AbstractC4582z.m7609h(6, 24, (InterfaceC5040a) obj14, c5155q2, AbstractC4537L.m7594l(c7735n2, true), "Rename", false, false);
                    c5155q2.m8536q(true);
                }
                return c0900b;
            case 1:
                InterfaceC5044e interfaceC5044e = (InterfaceC5044e) obj;
                C5155q c5155q3 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h(interfaceC5044e, "innerTextField");
                if ((intValue2 & 6) == 0) {
                    intValue2 |= c5155q3.m8524i(interfaceC5044e) ? 4 : 2;
                }
                if ((intValue2 & 19) == 18 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    C4370i0 c4370i0 = (C4370i0) obj12;
                    float f9 = 10;
                    InterfaceC7738q m10200k = AbstractC6075a.m10200k(AbstractC10102f.m16044K(c7735n, 1, c4370i0.f16745A, AbstractC1523g.m3266b(f9)), f9, f9, 4, f9);
                    C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q3, 48);
                    int i10 = c5155q3.f20740P;
                    InterfaceC5142j0 m8533n2 = c5155q3.m8533n();
                    InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q3, m10200k);
                    InterfaceC1392l.f4899d.getClass();
                    InterfaceC5040a interfaceC5040a = C1390k.f4891b;
                    c5155q3.m8513c0();
                    if (c5155q3.f20739O) {
                        c5155q3.m8532m(interfaceC5040a);
                    } else {
                        c5155q3.m8531l0();
                    }
                    C1386i c1386i2 = C1390k.f4895f;
                    AbstractC5157r.m8579d0(c1386i2, c5155q3, m589b2);
                    C1386i c1386i3 = C1390k.f4894e;
                    AbstractC5157r.m8579d0(c1386i3, c5155q3, m8533n2);
                    C1386i c1386i4 = C1390k.f4896g;
                    if (!c5155q3.f20739O) {
                        obj4 = obj11;
                        break;
                    } else {
                        obj4 = obj11;
                    }
                    AbstractC10303E.m16437A(i10, c5155q3, i10, c1386i4);
                    C1386i c1386i5 = C1390k.f4893d;
                    AbstractC5157r.m8579d0(c1386i5, c5155q3, m13360c2);
                    AbstractC4239F0.m7398b(AbstractC3489c.m6448a0(), null, AbstractC6079e.m10221l(c7735n, 20), c4370i0.f16786s, c5155q3, 432, 0);
                    if (1.0f <= 0.0d) {
                        throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
                    }
                    InterfaceC7738q m10199j = AbstractC6075a.m10199j(new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), 8, 0.0f, 2);
                    InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
                    int i11 = c5155q3.f20740P;
                    InterfaceC5142j0 m8533n3 = c5155q3.m8533n();
                    InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q3, m10199j);
                    c5155q3.m8513c0();
                    int i12 = intValue2;
                    if (c5155q3.f20739O) {
                        c5155q3.m8532m(interfaceC5040a);
                    } else {
                        c5155q3.m8531l0();
                    }
                    AbstractC5157r.m8579d0(c1386i2, c5155q3, m587e);
                    AbstractC5157r.m8579d0(c1386i3, c5155q3, m8533n3);
                    if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i11))) {
                        AbstractC10303E.m16437A(i11, c5155q3, i11, c1386i4);
                    }
                    AbstractC5157r.m8579d0(c1386i5, c5155q3, m13360c3);
                    c5155q3.m8506Y(1175770994);
                    String str4 = (String) obj4;
                    if (str4.length() == 0) {
                        AbstractC4237E3.m7395b("Filter episodes…", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, null, C3617M.m6723a((C3617M) obj10, c4370i0.f16786s, 0L, null, null, 0L, null, null, 0, 0L, null, 16777214), c5155q3, 6, 3072, 57342);
                    }
                    c5155q3.m8536q(false);
                    interfaceC5044e.mo3i(c5155q3, Integer.valueOf(i12 & 14));
                    c5155q3.m8536q(true);
                    c5155q3.m8506Y(-1844214733);
                    if (str4.length() > 0) {
                        C3693q m6858c = AbstractC3692p.m6858c(c5155q3);
                        C4224C0 m6866h = m6858c.m6866h(AbstractC4362g2.m7474i(c5155q3));
                        InterfaceC7738q m6856a = AbstractC3692p.m6856a(AbstractC6079e.m10221l(c7735n, 36), m6858c, AbstractC1523g.f5359a, 0.0f, c5155q3, 6, 4);
                        c5155q3.m8506Y(5004770);
                        InterfaceC5042c interfaceC5042c = (InterfaceC5042c) obj9;
                        boolean m8520g3 = c5155q3.m8520g(interfaceC5042c);
                        Object m8497O4 = c5155q3.m8497O();
                        if (m8520g3 || m8497O4 == obj8) {
                            z8 = false;
                            Object c3974x1 = new C3974x1(interfaceC5042c, 0);
                            c5155q3.m8525i0(c3974x1);
                            obj5 = c3974x1;
                        } else {
                            z8 = false;
                            obj5 = m8497O4;
                        }
                        c5155q3.m8536q(z8);
                        AbstractC4362g2.m7468c((InterfaceC5040a) obj5, m6856a, false, m6866h, AbstractC6929b.m12224b(-905446763, new C3979y1(m6858c, z8 ? 1 : 0, c4370i0), c5155q3), c5155q3, 196608, 20);
                    } else {
                        z8 = false;
                    }
                    c5155q3.m8536q(z8);
                    c5155q3.m8536q(true);
                }
                return c0900b;
            case 2:
                C5155q c5155q4 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue3 & 17) == 16 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    boolean booleanValue = ((Boolean) ((InterfaceC5122Z) obj9).getValue()).booleanValue();
                    EpisodeItem episodeItem = (EpisodeItem) obj12;
                    Long airingAt = episodeItem.getAiringAt();
                    c5155q4.m8506Y(1849434622);
                    Object m8497O5 = c5155q4.m8497O();
                    if (m8497O5 == obj8) {
                        i8 = 24;
                        Object c2294v9 = new C2294V9(24);
                        c5155q4.m8525i0(c2294v9);
                        obj6 = c2294v9;
                    } else {
                        i8 = 24;
                        obj6 = m8497O5;
                    }
                    InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) obj6;
                    Object m507h = AbstractC0203L.m507h(1849434622, c5155q4, false);
                    Object obj15 = m507h;
                    if (m507h == obj8) {
                        Object c2294v92 = new C2294V9(i8);
                        c5155q4.m8525i0(c2294v92);
                        obj15 = c2294v92;
                    }
                    InterfaceC5040a interfaceC5040a3 = (InterfaceC5040a) obj15;
                    c5155q4.m8536q(false);
                    c5155q4.m8506Y(-1633490746);
                    InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) obj10;
                    boolean m8520g4 = c5155q4.m8520g(interfaceC5042c2) | c5155q4.m8520g(episodeItem);
                    Object m8497O6 = c5155q4.m8497O();
                    Object obj16 = m8497O6;
                    if (m8520g4 || m8497O6 == obj8) {
                        Object c1471x = new C1471x(interfaceC5042c2, 12, episodeItem);
                        c5155q4.m8525i0(c1471x);
                        obj16 = c1471x;
                    }
                    c5155q4.m8536q(false);
                    AbstractC4107R1.m7279h((EpisodeItem) obj12, (String) obj11, booleanValue, 0.0f, false, true, airingAt, interfaceC5040a2, interfaceC5040a3, (InterfaceC5040a) obj16, null, c5155q4, 113470464, 1024);
                }
                return c0900b;
            case 3:
                C6077c c6077c = (C6077c) obj;
                C5155q c5155q5 = (C5155q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h(c6077c, "$this$BoxWithConstraints");
                if ((intValue4 & 6) == 0) {
                    intValue4 |= c5155q5.m8520g(c6077c) ? 4 : 2;
                }
                if ((intValue4 & 19) == 18 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    float m10204c = ((C3679c) obj12).m6847i() ? ((C6450e) AbstractC3487a.m6305I(new C6450e(c6077c.m10204c() * 0.46f), new C6450e(320), new C6450e(560))).f25985m : c6077c.m10204c();
                    C1522f m3266b = AbstractC1523g.m3266b(12);
                    InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC6079e.m10225p(C6076b.f24403a.mo590a((InterfaceC7738q) obj11, C7723b.f31603q), m10204c), m3266b);
                    C4556c0 c4556c0 = (C4556c0) obj9;
                    InterfaceC7738q m8897J = AbstractC5427e.m8897J(m16047N, c4556c0);
                    if (c4556c0 != null) {
                        c5155q5.m8506Y(-149554324);
                        m13024b = C10548x.m17061c(0.72f, AbstractC7504j.m13024b(c5155q5));
                    } else {
                        c5155q5.m8506Y(-149552871);
                        m13024b = AbstractC7504j.m13024b(c5155q5);
                    }
                    c5155q5.m8536q(false);
                    InterfaceC7738q m10197h = AbstractC6075a.m10197h(AbstractC10102f.m16044K(AbstractC6065a.m10176b(m8897J, m13024b, AbstractC10513V.f44630a), 1, AbstractC7504j.m13023a(c5155q5).f30951d, m3266b), 18);
                    C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q5, 0);
                    int i13 = c5155q5.f20740P;
                    InterfaceC5142j0 m8533n4 = c5155q5.m8533n();
                    InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q5, m10197h);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j2 = C1390k.f4891b;
                    c5155q5.m8513c0();
                    if (c5155q5.f20739O) {
                        c5155q5.m8532m(c1388j2);
                    } else {
                        c5155q5.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q5, m591a);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q5, m8533n4);
                    C1386i c1386i6 = C1390k.f4896g;
                    if (c5155q5.f20739O || !AbstractC5444k.m9023c(c5155q5.m8497O(), Integer.valueOf(i13))) {
                        AbstractC10303E.m16437A(i13, c5155q5, i13, c1386i6);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q5, m13360c4);
                    ((C6928a) obj10).mo360e(C0183B.f648a, c5155q5, 6);
                    c5155q5.m8536q(true);
                }
                return c0900b;
            case 4:
                C5155q c5155q6 = (C5155q) obj2;
                int intValue5 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TopAppBar");
                if ((intValue5 & 17) == 16 && c5155q6.m8487E()) {
                    c5155q6.m8500S();
                } else {
                    C3693q m6858c2 = AbstractC3692p.m6858c(c5155q6);
                    C4224C0 m6866h2 = m6858c2.m6866h(AbstractC4362g2.m7474i(c5155q6));
                    c5155q6.m8506Y(5004770);
                    C5775r c5775r = (C5775r) obj12;
                    boolean m8524i = c5155q6.m8524i(c5775r);
                    Object m8497O7 = c5155q6.m8497O();
                    if (m8524i || m8497O7 == obj8) {
                        m8497O7 = new C0367e(0, c5775r, C5775r.class, "refresh", "refresh()V", 0, 5);
                        c5155q6.m8525i0(m8497O7);
                    }
                    InterfaceC5441h interfaceC5441h = (AbstractC5442i) m8497O7;
                    c5155q6.m8536q(false);
                    long j8 = C12293a.f51931d;
                    C3679c c3679c = (C3679c) obj10;
                    C3699w c3699w = (C3699w) obj11;
                    AbstractC4362g2.m7468c((InterfaceC5040a) interfaceC5441h, AbstractC3692p.m6856a(AbstractC6567a.m11595b(j8, c3679c.m6847i() ? c3699w : null, c7735n), m6858c2, AbstractC1523g.m3266b(24), 0.0f, c5155q6, 0, 4), false, m6866h2, AbstractC5760c.f22794c, c5155q6, 196608, 20);
                    C3693q m6858c3 = AbstractC3692p.m6858c(c5155q6);
                    C4228D m6860b = m6858c3.m6860b(AbstractC4233E.m7393h(c5155q6));
                    c5155q6.m8506Y(5004770);
                    boolean m8524i2 = c5155q6.m8524i(c5775r);
                    Object m8497O8 = c5155q6.m8497O();
                    if (m8524i2 || m8497O8 == obj8) {
                        m8497O8 = new C0367e(0, c5775r, C5775r.class, "markAllRead", "markAllRead()V", 0, 6);
                        c5155q6.m8525i0(m8497O8);
                    }
                    InterfaceC5441h interfaceC5441h2 = (AbstractC5442i) m8497O8;
                    c5155q6.m8536q(false);
                    DateTimeFormatter dateTimeFormatter = AbstractC5773p.f22871a;
                    AbstractC4362g2.m7470e((InterfaceC5040a) interfaceC5441h2, AbstractC3692p.m6856a(AbstractC6567a.m11595b(j8, c3679c.m6847i() ? c3699w : null, c7735n), m6858c3, AbstractC1523g.m3266b(20), 0.0f, c5155q6, 0, 4), ((Number) ((InterfaceC5122Z) obj9).getValue()).intValue() > 0, null, m6860b, null, AbstractC5760c.f22795d, c5155q6, 805306368, 488);
                }
                return c0900b;
            case 5:
                C5155q c5155q7 = (C5155q) obj2;
                int intValue6 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue6 & 17) == 16 && c5155q7.m8487E()) {
                    c5155q7.m8500S();
                } else {
                    InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) obj9;
                    if (((C3679c) obj12).m6847i()) {
                        c5155q7.m8506Y(1673576634);
                        List list = AbstractC5927D0.f23408a;
                        AbstractC4925I1.m8185e((List) interfaceC5122Z2.getValue(), (InterfaceC5042c) obj11, (InterfaceC5042c) obj10, false, null, null, c5155q7, 199680, 16);
                        c5155q7.m8536q(false);
                    } else {
                        c5155q7.m8506Y(1674172826);
                        List list2 = AbstractC5927D0.f23408a;
                        List list3 = (List) interfaceC5122Z2.getValue();
                        c5155q7.m8506Y(1849434622);
                        Object m8497O9 = c5155q7.m8497O();
                        if (m8497O9 == obj8) {
                            m8497O9 = new C5963W(4);
                            c5155q7.m8525i0(m8497O9);
                        }
                        c5155q7.m8536q(false);
                        AbstractC5927D0.m9814d(list3, (InterfaceC5042c) m8497O9, null, AbstractC6929b.m12224b(2050722306, new C3016L((InterfaceC5042c) obj11, 9, (InterfaceC5042c) obj10), c5155q7), c5155q7, 3120);
                        c5155q7.m8536q(false);
                    }
                }
                return c0900b;
            case 6:
                C5155q c5155q8 = (C5155q) obj2;
                int intValue7 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$DropdownMenu");
                if ((intValue7 & 17) == 16 && c5155q8.m8487E()) {
                    c5155q8.m8500S();
                } else {
                    for (C6982b c6982b : (List) obj12) {
                        String str5 = c6982b.f28046b;
                        String str6 = (String) obj11;
                        boolean equals = c6982b.f28045a.equals(str6);
                        c5155q8.m8506Y(-1224400529);
                        InterfaceC5042c interfaceC5042c3 = (InterfaceC5042c) obj10;
                        boolean m8520g5 = c5155q8.m8520g(c6982b) | c5155q8.m8520g(str6) | c5155q8.m8520g(interfaceC5042c3);
                        Object m8497O10 = c5155q8.m8497O();
                        if (m8520g5 || m8497O10 == obj8) {
                            m8497O10 = new C4066D1(c6982b, str6, interfaceC5042c3, (InterfaceC5122Z) obj9, 9);
                            c5155q8.m8525i0(m8497O10);
                        }
                        c5155q8.m8536q(false);
                        AbstractC3780G1.m6992H(0, (InterfaceC5040a) m8497O10, c5155q8, str5, equals);
                    }
                }
                return c0900b;
            case 7:
                C5155q c5155q9 = (C5155q) obj2;
                int intValue8 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue8 & 17) == 16 && c5155q9.m8487E()) {
                    c5155q9.m8500S();
                } else {
                    Iterator it = EnumC2904i2.f10457s.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj7 = it.next();
                            EnumC2904i2 enumC2904i2 = (EnumC2904i2) obj7;
                            List list4 = AbstractC7277l1.f29576a;
                            EnumC2896g2 enumC2896g2 = (EnumC2896g2) ((InterfaceC5122Z) obj9).getValue();
                            EnumC2892f2 enumC2892f2 = (EnumC2892f2) ((InterfaceC5122Z) obj12).getValue();
                            EnumC2908j2 enumC2908j2 = (EnumC2908j2) ((InterfaceC5122Z) obj11).getValue();
                            EnumC2900h2 enumC2900h2 = (EnumC2900h2) ((InterfaceC5122Z) obj10).getValue();
                            enumC2904i2.getClass();
                            AbstractC5444k.m9028h(enumC2896g2, "background");
                            AbstractC5444k.m9028h(enumC2892f2, "accent");
                            AbstractC5444k.m9028h(enumC2908j2, "style");
                            AbstractC5444k.m9028h(enumC2900h2, "contrast");
                            if (enumC2904i2.f10459n != enumC2896g2 || enumC2904i2.f10460o != enumC2892f2 || enumC2904i2.f10462q != enumC2900h2 || (enumC2892f2 != EnumC2892f2.f10396r && enumC2904i2.f10461p != enumC2908j2)) {
                            }
                        } else {
                            obj7 = null;
                        }
                    }
                    EnumC2904i2 enumC2904i22 = (EnumC2904i2) obj7;
                    C2880c2 c2880c2 = C2880c2.f10210a;
                    c5155q9.m8506Y(5004770);
                    boolean m8524i3 = c5155q9.m8524i(c2880c2);
                    Object m8497O11 = c5155q9.m8497O();
                    if (m8524i3 || m8497O11 == obj8) {
                        m8497O11 = new C7270j0(1, c2880c2, C2880c2.class, "applyThemePreset", "applyThemePreset(Lcom/anilili/data/settings/ThemePreset;)V", 0, 14);
                        c5155q9.m8525i0(m8497O11);
                    }
                    c5155q9.m8536q(false);
                    AbstractC6581D.m11785j(enumC2904i22, (InterfaceC5042c) ((AbstractC5442i) m8497O11), null, c5155q9, 6);
                }
                return c0900b;
            case 8:
                C5155q c5155q10 = (C5155q) obj2;
                int intValue9 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue9 & 17) == 16 && c5155q10.m8487E()) {
                    c5155q10.m8500S();
                } else {
                    List list5 = AbstractC7277l1.f29576a;
                    InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) obj9;
                    String str7 = ((EnumC2893g) interfaceC5122Z3.getValue()) == EnumC2893g.f10410r ? "Another backdrop, or another title's" : "Pick a different photo";
                    c5155q10.m8506Y(-1224400529);
                    C3679c c3679c2 = (C3679c) obj12;
                    InterfaceC5040a interfaceC5040a4 = (InterfaceC5040a) obj10;
                    boolean m8520g6 = c5155q10.m8520g(interfaceC5122Z3) | c5155q10.m8520g(c3679c2) | c5155q10.m8520g(interfaceC5040a4);
                    Object m8497O12 = c5155q10.m8497O();
                    if (m8520g6 || m8497O12 == obj8) {
                        m8497O12 = new C4066D1(c3679c2, interfaceC5040a4, interfaceC5122Z3, (C5136g0) obj11, 10);
                        c5155q10.m8525i0(m8497O12);
                    }
                    c5155q10.m8536q(false);
                    AbstractC4554b0.m7596b("Change picture", null, str7, null, (InterfaceC5040a) m8497O12, false, false, false, false, null, null, null, c5155q10, 6, 0, 8170);
                }
                return c0900b;
            case 9:
                C5155q c5155q11 = (C5155q) obj2;
                int intValue10 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue10 & 17) == 16 && c5155q11.m8487E()) {
                    c5155q11.m8500S();
                } else {
                    List list6 = AbstractC7277l1.f29576a;
                    InterfaceC5122Z interfaceC5122Z4 = (InterfaceC5122Z) obj9;
                    String str8 = ((EnumC2892f2) interfaceC5122Z4.getValue()).f10406n;
                    c5155q11.m8506Y(5004770);
                    Object m8497O13 = c5155q11.m8497O();
                    if (m8497O13 == obj8) {
                        m8497O13 = new C7317z((C5136g0) obj12, 21);
                        c5155q11.m8525i0(m8497O13);
                    }
                    c5155q11.m8536q(false);
                    AbstractC4554b0.m7596b("Accent colour", null, "Buttons, selections and focus, and the seed for the theme", str8, (InterfaceC5040a) m8497O13, false, false, false, false, null, null, AbstractC6929b.m12224b(-540298021, new C3920m2((Integer) obj11, interfaceC5122Z4, (InterfaceC5122Z) obj10, 13), c5155q11), c5155q11, 24966, 384, 4066);
                }
                return c0900b;
            case 10:
                C5155q c5155q12 = (C5155q) obj2;
                int intValue11 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue11 & 17) == 16 && c5155q12.m8487E()) {
                    c5155q12.m8500S();
                } else {
                    List list7 = AbstractC7277l1.f29576a;
                    EnumC2916l2 enumC2916l2 = (EnumC2916l2) ((InterfaceC5122Z) obj9).getValue();
                    Long l9 = (Long) ((C5136g0) obj11).getValue();
                    if (l9 != null) {
                        long longValue = l9.longValue();
                        if (enumC2916l2 == EnumC2916l2.f10518r || ((l8 = enumC2916l2.f10523o) != null && longValue >= l8.longValue())) {
                            l9 = null;
                        }
                        if (l9 != null) {
                            str = AbstractC5147m.m8428G(enumC2916l2.f10522n, " · ", Formatter.formatShortFileSize((Context) obj12, l9.longValue()));
                            String str9 = str;
                            c5155q12.m8506Y(5004770);
                            m8497O = c5155q12.m8497O();
                            if (m8497O == obj8) {
                                m8497O = new C7317z((C5136g0) obj10, 23);
                                c5155q12.m8525i0(m8497O);
                            }
                            c5155q12.m8536q(false);
                            AbstractC4554b0.m7596b("Video cache", null, "Watched video kept on storage for seeking back", str9, (InterfaceC5040a) m8497O, false, false, false, false, null, null, null, c5155q12, 24966, 0, 8162);
                        }
                    }
                    str = enumC2916l2.f10522n;
                    String str92 = str;
                    c5155q12.m8506Y(5004770);
                    m8497O = c5155q12.m8497O();
                    if (m8497O == obj8) {
                    }
                    c5155q12.m8536q(false);
                    AbstractC4554b0.m7596b("Video cache", null, "Watched video kept on storage for seeking back", str92, (InterfaceC5040a) m8497O, false, false, false, false, null, null, null, c5155q12, 24966, 0, 8162);
                }
                return c0900b;
            case 11:
                C5155q c5155q13 = (C5155q) obj2;
                int intValue12 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue12 & 17) == 16 && c5155q13.m8487E()) {
                    c5155q13.m8500S();
                } else {
                    InterfaceC5122Z interfaceC5122Z5 = (InterfaceC5122Z) obj9;
                    if (AbstractC7049p.m12354c1("")) {
                        str2 = "Not configured in this build";
                    } else {
                        List list8 = AbstractC7277l1.f29576a;
                        str2 = ((Boolean) interfaceC5122Z5.getValue()).booleanValue() ? "Automatic episode subtitle search is on" : "Sign in once for automatic subtitle search";
                    }
                    String str10 = str2;
                    boolean z9 = !AbstractC7049p.m12354c1("");
                    List list9 = AbstractC7277l1.f29576a;
                    Boolean bool = (Boolean) interfaceC5122Z5.getValue();
                    bool.booleanValue();
                    if (((Boolean) interfaceC5122Z5.getValue()).booleanValue()) {
                        str3 = (String) ((InterfaceC5122Z) obj12).getValue();
                        if (str3 == null) {
                            str3 = "Connected";
                        }
                    } else {
                        str3 = "Sign in";
                    }
                    String str11 = str3;
                    c5155q13.m8506Y(-1633490746);
                    Object m8497O14 = c5155q13.m8497O();
                    if (m8497O14 == obj8) {
                        m8497O14 = new C7234W((C5136g0) obj11, (C5136g0) obj10, 3);
                        c5155q13.m8525i0(m8497O14);
                    }
                    c5155q13.m8536q(false);
                    AbstractC4554b0.m7596b("OpenSubtitles", null, str10, null, (InterfaceC5040a) m8497O14, z9, false, false, false, bool, str11, null, c5155q13, 24582, 0, 6602);
                }
                return c0900b;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                return m7077f(obj, obj2, obj3);
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                return m7078g(obj, obj2, obj3);
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                return m7079h(obj, obj2, obj3);
            case AbstractC12295c.f51960e /* 15 */:
                return m7080j(obj, obj2, obj3);
            case 16:
                return m7081k(obj, obj2, obj3);
            case 17:
                return m7082m(obj, obj2, obj3);
            case 18:
                return m7083n(obj, obj2, obj3);
            case 19:
                return m7084o(obj, obj2, obj3);
            case 20:
                return m7085p(obj, obj2, obj3);
            case 21:
                return m7086q(obj, obj2, obj3);
            case 22:
                return m7087r(obj, obj2, obj3);
            default:
                C5155q c5155q14 = (C5155q) obj2;
                int intValue13 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue13 & 17) == 16 && c5155q14.m8487E()) {
                    c5155q14.m8500S();
                } else {
                    InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6079e.m10214e(c7735n, 1.0f), 20, 56);
                    C0181A m591a2 = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31612z, c5155q14, 48);
                    int i14 = c5155q14.f20740P;
                    InterfaceC5142j0 m8533n5 = c5155q14.m8533n();
                    InterfaceC7738q m13360c5 = AbstractC7739r.m13360c(c5155q14, m10198i);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j3 = C1390k.f4891b;
                    c5155q14.m8513c0();
                    if (c5155q14.f20739O) {
                        c5155q14.m8532m(c1388j3);
                    } else {
                        c5155q14.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q14, m591a2);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q14, m8533n5);
                    C1386i c1386i7 = C1390k.f4896g;
                    if (c5155q14.f20739O || !AbstractC5444k.m9023c(c5155q14.m8497O(), Integer.valueOf(i14))) {
                        AbstractC10303E.m16437A(i14, c5155q14, i14, c1386i7);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q14, m13360c5);
                    c5155q14.m8506Y(1513542617);
                    C9193W1 c9193w1 = (C9193W1) obj12;
                    List list10 = (List) obj11;
                    if (c9193w1.m15349q() && list10.isEmpty()) {
                        AbstractC4352e2.m7457b(3, 0, 384, 25, AbstractC9802X7.m15986E((EnumC9348m0) obj9), 0L, c5155q14, null);
                        c5155q = c5155q14;
                        AbstractC4759u.m7893n(c5155q, AbstractC6079e.m10216g(c7735n, 16));
                    } else {
                        c5155q = c5155q14;
                    }
                    c5155q.m8536q(false);
                    if (list10.isEmpty()) {
                        String str12 = (String) obj10;
                        if (c9193w1.m15349q()) {
                            String lowerCase = str12.toLowerCase(Locale.ROOT);
                            m378A = AbstractC0165m.m378A(lowerCase, "toLowerCase(...)", "Loading ", lowerCase, "…");
                        } else if (c9193w1.m15348p() != null) {
                            String lowerCase2 = str12.toLowerCase(Locale.ROOT);
                            m378A = AbstractC0165m.m378A(lowerCase2, "toLowerCase(...)", "Couldn’t load ", lowerCase2, ".");
                        } else {
                            String lowerCase3 = str12.toLowerCase(Locale.ROOT);
                            m378A = AbstractC0165m.m378A(lowerCase3, "toLowerCase(...)", "No ", lowerCase3, " content available.");
                        }
                    } else {
                        m378A = "Nothing matches this filter.";
                    }
                    AbstractC4237E3.m7395b(m378A, null, ((C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a)).f38631l, 0L, null, null, 0L, new C6307i(3), 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41706e, c5155q, 0, 1572864, 65018);
                    c5155q.m8506Y(1513570731);
                    if (list10.isEmpty() && !c9193w1.m15349q()) {
                        AbstractC4759u.m7893n(c5155q, AbstractC6079e.m10216g(c7735n, 12));
                        c5155q.m8506Y(5004770);
                        boolean m8520g7 = c5155q.m8520g(c9193w1);
                        Object m8497O15 = c5155q.m8497O();
                        if (m8520g7 || m8497O15 == obj8) {
                            m8497O15 = new C9014C1(c9193w1, 6);
                            c5155q.m8525i0(m8497O15);
                        }
                        c5155q.m8536q(false);
                        AbstractC9778V1.m15941c("Retry", false, (InterfaceC5040a) m8497O15, null, 0, c5155q, 54, 24);
                    }
                    c5155q.m8536q(false);
                    c5155q.m8536q(true);
                }
                return c0900b;
        }
    }

    public C3869c1(InterfaceC5122Z interfaceC5122Z, C3679c c3679c, InterfaceC5040a interfaceC5040a, C5136g0 c5136g0) {
        this.f14088m = 8;
        this.f14091p = interfaceC5122Z;
        this.f14089n = c3679c;
        this.f14092q = interfaceC5040a;
        this.f14090o = c5136g0;
    }

    public /* synthetic */ C3869c1(InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, Object obj, InterfaceC5122Z interfaceC5122Z3, int i8) {
        this.f14088m = i8;
        this.f14091p = interfaceC5122Z;
        this.f14089n = interfaceC5122Z2;
        this.f14090o = obj;
        this.f14092q = interfaceC5122Z3;
    }

    public /* synthetic */ C3869c1(Object obj, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, Object obj2, int i8) {
        this.f14088m = i8;
        this.f14089n = obj;
        this.f14091p = interfaceC5122Z;
        this.f14090o = interfaceC5122Z2;
        this.f14092q = obj2;
    }

    public /* synthetic */ C3869c1(Object obj, Object obj2, Object obj3, Object obj4, int i8) {
        this.f14088m = i8;
        this.f14089n = obj;
        this.f14090o = obj2;
        this.f14091p = obj3;
        this.f14092q = obj4;
    }
}
