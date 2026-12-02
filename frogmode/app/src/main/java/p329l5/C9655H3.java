package p329l5;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.LayoutWeightElement;
import com.anilili.data.model.EpisodeItem;
import java.util.Iterator;
import java.util.List;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0265x0;
import p017C.C0404d;
import p041E6.C0900B;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p085J7.AbstractC1965l;
import p129P.AbstractC3487a;
import p137Q0.C3617M;
import p150R4.C3818Q;
import p162T.AbstractC4237E3;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p193W4.C5399s2;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p320k5.C9071I4;
import p320k5.C9132P2;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p320k5.C9295g7;
import p349o.AbstractC10303E;
import p408v0.C11428g;

/* renamed from: l5.H3 */
/* loaded from: classes3.dex */
public final class C9655H3 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ C9132P2 f40740m;

    /* renamed from: n */
    public final /* synthetic */ C9180U6 f40741n;

    /* renamed from: o */
    public final /* synthetic */ boolean f40742o;

    /* renamed from: p */
    public final /* synthetic */ C9181U7 f40743p;

    /* renamed from: q */
    public final /* synthetic */ int f40744q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f40745r;

    /* renamed from: s */
    public final /* synthetic */ Integer f40746s;

    /* renamed from: t */
    public final /* synthetic */ List f40747t;

    /* renamed from: u */
    public final /* synthetic */ boolean f40748u;

    /* renamed from: v */
    public final /* synthetic */ C9295g7 f40749v;

    /* renamed from: w */
    public final /* synthetic */ Integer f40750w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f40751x;

    /* renamed from: y */
    public final /* synthetic */ C5399s2 f40752y;

    /* renamed from: z */
    public final /* synthetic */ int f40753z;

    public C9655H3(C9132P2 c9132p2, C9180U6 c9180u6, boolean z8, C9181U7 c9181u7, int i8, InterfaceC5122Z interfaceC5122Z, Integer num, List list, boolean z9, C9295g7 c9295g7, Integer num2, InterfaceC5122Z interfaceC5122Z2, C5399s2 c5399s2, int i9) {
        this.f40740m = c9132p2;
        this.f40741n = c9180u6;
        this.f40742o = z8;
        this.f40743p = c9181u7;
        this.f40744q = i8;
        this.f40745r = interfaceC5122Z;
        this.f40746s = num;
        this.f40747t = list;
        this.f40748u = z9;
        this.f40749v = c9295g7;
        this.f40750w = num2;
        this.f40751x = interfaceC5122Z2;
        this.f40752y = c5399s2;
        this.f40753z = i9;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C9132P2 c9132p2;
        int i8;
        Double valueOf;
        Object c3818q;
        C9181U7 c9181u7;
        int i9;
        boolean z8;
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0404d) obj, "$this$item");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10199j = AbstractC6075a.m10199j(c7735n, 20, 0.0f, 2);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
            int i10 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10199j);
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
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q, i10, c1386i3);
            }
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c);
            C9132P2 c9132p22 = this.f40740m;
            int i11 = c9132p22.f38355f;
            Integer valueOf2 = Integer.valueOf(i11);
            Integer num = null;
            if (i11 <= 1900) {
                valueOf2 = null;
            }
            String num2 = valueOf2 != null ? valueOf2.toString() : null;
            int i12 = c9132p22.f38356g;
            Integer valueOf3 = Integer.valueOf(i12);
            if (i12 <= 0) {
                valueOf3 = null;
            }
            String m2306R0 = AbstractC1147p.m2306R0(AbstractC1145n.m2276j0(new String[]{c9132p22.f38354e, num2, valueOf3 != null ? AbstractC0203L.m511l(valueOf3.intValue(), "%") : null}), "  ·  ", null, null, 0, null, null, 62);
            C3617M c3617m = AbstractC9820Z7.f41707f;
            C9180U6 c9180u6 = this.f40741n;
            AbstractC4237E3.m7395b(m2306R0, null, c9180u6.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 0, 1572864, 65530);
            C5155q c5155q2 = c5155q;
            c5155q2.m8506Y(-133327776);
            List list = c9132p22.f38364o;
            if (list.isEmpty()) {
                c9132p2 = c9132p22;
                i8 = 6;
            } else {
                AbstractC4759u.m7893n(c5155q2, AbstractC6079e.m10216g(c7735n, 6));
                c9132p2 = c9132p22;
                i8 = 6;
                AbstractC4237E3.m7395b(AbstractC1147p.m2306R0(AbstractC1147p.m2326l1(list, 5), "  ·  ", null, null, 0, null, null, 62), null, c9180u6.f38620a, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41708g, c5155q2, 0, 1572864, 65530);
                c5155q2 = c5155q2;
            }
            c5155q2.m8536q(false);
            AbstractC4759u.m7893n(c5155q2, AbstractC6079e.m10216g(c7735n, 14));
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(10), C7723b.f31608v, c5155q2, i8);
            int i13 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, c7735n);
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q2, m589b);
            AbstractC5157r.m8579d0(c1386i2, c5155q2, m8533n2);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i13))) {
                AbstractC10303E.m16437A(i13, c5155q2, i13, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c2);
            boolean z9 = this.f40742o;
            if (z9) {
                Integer num3 = this.f40746s;
                if (num3 != null) {
                    num = Integer.valueOf(num3.intValue() + 1);
                }
            } else {
                Iterator it = this.f40747t.iterator();
                if (it.hasNext()) {
                    double number = ((EpisodeItem) it.next()).getNumber();
                    while (it.hasNext()) {
                        number = Math.min(number, ((EpisodeItem) it.next()).getNumber());
                    }
                    valueOf = Double.valueOf(number);
                } else {
                    valueOf = null;
                }
                if (valueOf != null) {
                    num = Integer.valueOf((int) valueOf.doubleValue());
                }
            }
            Integer num4 = num;
            boolean z10 = this.f40748u;
            C9295g7 c9295g7 = this.f40749v;
            String str = z10 ? "Premieres soon" : c9295g7 != null ? "Continue" : (z9 && num4 == null) ? "Finding first chapter…" : z9 ? "Read" : "Watch";
            C11428g m6312Q = AbstractC3487a.m6312Q();
            c5155q2.m8506Y(-1224400529);
            Integer num5 = this.f40750w;
            boolean m8520g = c5155q2.m8520g(num5) | c5155q2.m8522h(z9) | c5155q2.m8520g(c9295g7) | c5155q2.m8520g(num4);
            InterfaceC5122Z interfaceC5122Z = this.f40751x;
            boolean m8520g2 = m8520g | c5155q2.m8520g(interfaceC5122Z);
            C5399s2 c5399s2 = this.f40752y;
            boolean m8524i = m8520g2 | c5155q2.m8524i(c5399s2);
            C9181U7 c9181u72 = this.f40743p;
            boolean m8520g3 = m8524i | c5155q2.m8520g(c9181u72);
            int i14 = this.f40744q;
            boolean m8516e = m8520g3 | c5155q2.m8516e(i14);
            int i15 = this.f40753z;
            boolean m8516e2 = m8516e | c5155q2.m8516e(i15);
            Object m8497O = c5155q2.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8516e2 || m8497O == c5112u) {
                c3818q = new C3818Q(num5, z9, c9295g7, num4, c5399s2, c9181u72, i14, i15, interfaceC5122Z);
                c9181u7 = c9181u72;
                i9 = i14;
                c5155q2.m8525i0(c3818q);
            } else {
                i9 = i14;
                c3818q = m8497O;
                c9181u7 = c9181u72;
            }
            InterfaceC5040a interfaceC5040a = (InterfaceC5040a) c3818q;
            c5155q2.m8536q(false);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            AbstractC9778V1.m15952n(str, m6312Q, interfaceC5040a, new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), false, !z10, c5155q2, 0, 16);
            C9071I4 c9071i4 = c9181u7.f38641c;
            boolean m15208g = c9071i4.m15208g(i9);
            String str2 = m15208g ? "Saved" : "Save";
            C11428g m4121q = m15208g ? AbstractC1965l.m4121q() : AbstractC5427e.m8933q();
            c5155q2.m8506Y(-1633490746);
            boolean m8520g4 = c5155q2.m8520g(c9181u7) | c5155q2.m8516e(i9);
            Object m8497O2 = c5155q2.m8497O();
            if (m8520g4 || m8497O2 == c5112u) {
                m8497O2 = new C9758T(c9181u7, i9, 4);
                c5155q2.m8525i0(m8497O2);
            }
            c5155q2.m8536q(false);
            AbstractC9778V1.m15952n(str2, m4121q, (InterfaceC5040a) m8497O2, null, false, false, c5155q2, 24576, 40);
            c5155q2.m8536q(true);
            c5155q2.m8506Y(-133254500);
            if (z9) {
                AbstractC4759u.m7893n(c5155q2, AbstractC6079e.m10216g(c7735n, 8));
                String str3 = c9071i4.f38000h.contains(Integer.valueOf(i9)) ? "Mark unfinished" : "Mark finished";
                c5155q2.m8506Y(-1633490746);
                boolean m8520g5 = c5155q2.m8520g(c9181u7) | c5155q2.m8516e(i9);
                Object m8497O3 = c5155q2.m8497O();
                if (m8520g5 || m8497O3 == c5112u) {
                    m8497O3 = new C9758T(c9181u7, i9, 5);
                    c5155q2.m8525i0(m8497O3);
                }
                c5155q2.m8536q(false);
                AbstractC9778V1.m15952n(str3, null, (InterfaceC5040a) m8497O3, AbstractC6079e.m10214e(c7735n, 1.0f), false, false, c5155q2, 27696, 32);
            }
            c5155q2.m8536q(false);
            c5155q2.m8506Y(-133244416);
            C9132P2 c9132p23 = c9132p2;
            if (AbstractC7049p.m12354c1(c9132p23.f38363n)) {
                z8 = false;
            } else {
                AbstractC4759u.m7893n(c5155q2, AbstractC6079e.m10216g(c7735n, 17));
                InterfaceC5122Z interfaceC5122Z2 = this.f40745r;
                boolean booleanValue = ((Boolean) interfaceC5122Z2.getValue()).booleanValue();
                c5155q2.m8506Y(5004770);
                boolean m8520g6 = c5155q2.m8520g(interfaceC5122Z2);
                Object m8497O4 = c5155q2.m8497O();
                if (m8520g6 || m8497O4 == c5112u) {
                    m8497O4 = new C9935m1(24, interfaceC5122Z2);
                    c5155q2.m8525i0(m8497O4);
                }
                z8 = false;
                c5155q2.m8536q(false);
                C5155q c5155q3 = c5155q2;
                AbstractC9778V1.m15942d(0, 8, (InterfaceC5040a) m8497O4, c5155q3, null, c9132p23.f38363n, booleanValue);
                c5155q2 = c5155q3;
            }
            c5155q2.m8536q(z8);
            c5155q2.m8536q(true);
        }
        return C0900B.f3255a;
    }
}
