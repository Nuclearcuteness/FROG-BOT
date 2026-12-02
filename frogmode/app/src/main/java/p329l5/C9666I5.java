package p329l5;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.LayoutWeightElement;
import java.util.List;
import java.util.Set;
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
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p162T.AbstractC4237E3;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5046g;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5130d0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p247c4.AbstractC6513v;
import p266e7.AbstractC7049p;
import p277g0.C7368u;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p304j$.time.LocalDate;
import p320k5.AbstractC9053G4;
import p320k5.C9132P2;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p320k5.C9243b5;
import p320k5.C9295g7;
import p320k5.C9443w5;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p359p0.C10548x;

/* renamed from: l5.I5 */
/* loaded from: classes3.dex */
public final class C9666I5 extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ List f40793n;

    /* renamed from: o */
    public final /* synthetic */ C9132P2 f40794o;

    /* renamed from: p */
    public final /* synthetic */ C9181U7 f40795p;

    /* renamed from: q */
    public final /* synthetic */ int f40796q;

    /* renamed from: r */
    public final /* synthetic */ C9180U6 f40797r;

    /* renamed from: s */
    public final /* synthetic */ C5130d0 f40798s;

    /* renamed from: t */
    public final /* synthetic */ Set f40799t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9666I5(List list, C9132P2 c9132p2, C9181U7 c9181u7, int i8, C9180U6 c9180u6, C5130d0 c5130d0, Set set) {
        super(4);
        this.f40793n = list;
        this.f40794o = c9132p2;
        this.f40795p = c9181u7;
        this.f40796q = i8;
        this.f40797r = c9180u6;
        this.f40798s = c5130d0;
        this.f40799t = set;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x01db, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r14.m8497O(), java.lang.Integer.valueOf(r8)) == false) goto L65;
     */
    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        int i8;
        C9132P2 c9132p2;
        C9243b5 c9243b5;
        long m17061c;
        Object obj5;
        LocalDate m15191v;
        Object obj6 = (C0404d) obj;
        int intValue = ((Number) obj2).intValue();
        C5155q c5155q = (C5155q) obj3;
        int intValue2 = ((Number) obj4).intValue();
        if ((intValue2 & 6) == 0) {
            i8 = (c5155q.m8520g(obj6) ? 4 : 2) | intValue2;
        } else {
            i8 = intValue2;
        }
        if ((intValue2 & 48) == 0) {
            i8 |= c5155q.m8516e(intValue) ? 32 : 16;
        }
        if ((i8 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C9243b5 c9243b52 = (C9243b5) this.f40793n.get(intValue);
            c5155q.m8506Y(429247005);
            C9443w5 c9443w5 = C9443w5.f39873a;
            C5130d0 c5130d0 = this.f40798s;
            int m15666i = C9443w5.m15666i(c5130d0.m8389f(), c9243b52.f38964a);
            C9132P2 c9132p22 = this.f40794o;
            String str = c9243b52.f38967d;
            boolean z8 = c9132p22.f38368s || ((m15191v = AbstractC9053G4.m15191v(str)) != null && m15191v.isAfter(LocalDate.now()));
            C9181U7 c9181u7 = this.f40795p;
            C7368u c7368u = c9181u7.f38641c.f37998f;
            int i9 = this.f40796q;
            C9295g7 c9295g7 = (C9295g7) c7368u.get(Integer.valueOf(i9));
            boolean z9 = c9295g7 != null && c9295g7.f39192a == m15666i;
            int m15186q = AbstractC9053G4.m15186q(i9, m15666i);
            String m16467u = AbstractC10303E.m16467u(c5130d0.m8389f(), "Season ");
            int m15186q2 = AbstractC9053G4.m15186q(c9132p22.f38360k, m15666i);
            String str2 = c9243b52.f38968e;
            if (AbstractC7049p.m12354c1(str2)) {
                str2 = c9132p22.f38361l;
            }
            String str3 = str2;
            String str4 = c9243b52.f38965b;
            C9132P2 c9132p23 = new C9132P2(m15186q, c9243b52.f38964a, str4, m16467u, "EPISODE", c9132p22.f38355f, 0, 1, c9243b52.f38969f, false, m15186q2, str3, null, c9243b52.f38966c, null, null, null, null, z8, false, null, 16502784);
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10199j = AbstractC6075a.m10199j(AbstractC6079e.m10214e(c7735n, 1.0f), 20, 0.0f, 2);
            float f8 = 10;
            C9180U6 c9180u6 = this.f40797r;
            if (z9) {
                c9243b5 = c9243b52;
                c9132p2 = c9132p23;
                m17061c = C10548x.m17061c(0.15f, c9180u6.f38620a);
            } else {
                c9132p2 = c9132p23;
                c9243b5 = c9243b52;
                m17061c = C10548x.m17061c(0.72f, c9180u6.f38627h);
            }
            long j8 = m17061c;
            C9180U6 c9180u62 = this.f40797r;
            boolean z10 = z9;
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC9778V1.m15964z(m10199j, c9180u6, f8, j8, z9 ? c9180u62.f38620a : c9180u62.f38629j, z10, false, 224), AbstractC9778V1.m15937A(f8));
            boolean z11 = !z8;
            c5155q.m8506Y(-1746271574);
            boolean m8520g = c5155q.m8520g(c9181u7) | c5155q.m8520g(c9132p22) | c5155q.m8516e(m15666i);
            Object m8497O = c5155q.m8497O();
            Object obj7 = C5145l.f20694a;
            if (m8520g || m8497O == obj7) {
                m8497O = new C9646G3(c9181u7, m15666i, c9132p22, 2);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            InterfaceC7738q m10197h = AbstractC6075a.m10197h(AbstractC6065a.m10179e(m16047N, z11, null, null, (InterfaceC5040a) m8497O, 6), 9);
            C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q, 48);
            int i10 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10197h);
            InterfaceC1392l.f4899d.getClass();
            InterfaceC5040a interfaceC5040a = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(interfaceC5040a);
            } else {
                c5155q.m8531l0();
            }
            C1386i c1386i = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i, c5155q, m589b);
            C1386i c1386i2 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n);
            C1386i c1386i3 = C1390k.f4896g;
            if (c5155q.f20739O) {
                obj5 = obj7;
            } else {
                obj5 = obj7;
            }
            AbstractC10303E.m16437A(i10, c5155q, i10, c1386i3);
            C1386i c1386i4 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c);
            Object obj8 = obj5;
            C9132P2 c9132p24 = c9132p2;
            AbstractC9778V1.m15939a(c9132p24, AbstractC6079e.m10222m(c7735n, 104, 62), 0, 0, false, 0, 0, null, null, c5155q, 28080, 480);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
            }
            InterfaceC7738q m10201l = AbstractC6075a.m10201l(new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), 12, 0.0f, 0.0f, 0.0f, 14);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
            int i11 = c5155q.f20740P;
            InterfaceC5142j0 m8533n2 = c5155q.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10201l);
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(interfaceC5040a);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i, c5155q, m591a);
            AbstractC5157r.m8579d0(c1386i2, c5155q, m8533n2);
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q, i11, c1386i3);
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q, m13360c2);
            StringBuilder sb = new StringBuilder("E");
            C9243b5 c9243b53 = c9243b5;
            int i12 = c9243b53.f38964a;
            sb.append(i12);
            sb.append("  ");
            sb.append(str4);
            AbstractC4237E3.m7395b(sb.toString(), null, z10 ? c9180u62.f38620a : c9180u62.f38630k, 0L, null, null, 0L, null, 0L, 2, false, 2, 0, null, AbstractC9820Z7.f41705d, c5155q, 0, 1575984, 55290);
            String str5 = !AbstractC7049p.m12354c1(str) ? str : null;
            int i13 = c9243b53.f38969f;
            Integer valueOf = Integer.valueOf(i13);
            if (i13 <= 0) {
                valueOf = null;
            }
            AbstractC4237E3.m7395b(AbstractC1147p.m2306R0(AbstractC1145n.m2276j0(new String[]{str5, valueOf != null ? AbstractC0203L.m511l(valueOf.intValue(), " min") : null}), " · ", null, null, 0, null, null, 62), null, c9180u62.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41708g, c5155q, 0, 1572864, 65530);
            c5155q.m8506Y(-1759495710);
            if (z8) {
                AbstractC9778V1.m15953o(c9132p24, AbstractC6075a.m10201l(c7735n, 0.0f, 4, 0.0f, 0.0f, 13), c5155q, 48, 0);
            }
            c5155q.m8536q(false);
            c5155q.m8536q(true);
            c5155q.m8506Y(1749346124);
            if (!z8) {
                boolean contains = this.f40799t.contains(Integer.valueOf(m15666i));
                String valueOf2 = String.valueOf(i12);
                c5155q.m8506Y(-1224400529);
                boolean m8520g2 = c5155q.m8520g(c9181u7) | c5155q.m8516e(i9) | c5155q.m8516e(m15666i) | c5155q.m8522h(contains);
                Object m8497O2 = c5155q.m8497O();
                if (m8520g2 || m8497O2 == obj8) {
                    m8497O2 = new C9657H5(i9, m15666i, c9181u7, contains);
                    c5155q.m8525i0(m8497O2);
                }
                c5155q.m8536q(false);
                AbstractC6513v.m11414i(0, (InterfaceC5040a) m8497O2, c5155q, valueOf2, contains);
            }
            AbstractC5147m.m8422A(c5155q, false, true, false);
        }
        return C0900B.f3255a;
    }
}
