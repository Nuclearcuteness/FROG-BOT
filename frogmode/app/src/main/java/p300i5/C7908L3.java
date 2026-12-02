package p300i5;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.AbstractC6070f;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6076b;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.p231ui.focus.AbstractC6093a;
import java.util.WeakHashMap;
import p008B.AbstractC0200J0;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0194G0;
import p008B.C0222c;
import p009B0.AbstractC0276G;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p091K4.C1995A1;
import p100L4.C2792A;
import p121O0.AbstractC3225m;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p244c1.AbstractC6463r;
import p261e0.C6928a;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p333m0.AbstractC10102f;
import p342n0.C10257p;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10548x;

/* renamed from: i5.L3 */
/* loaded from: classes3.dex */
public final class C7908L3 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ InterfaceC5040a f32767m;

    /* renamed from: n */
    public final /* synthetic */ float f32768n;

    /* renamed from: o */
    public final /* synthetic */ String f32769o;

    /* renamed from: p */
    public final /* synthetic */ boolean f32770p;

    /* renamed from: q */
    public final /* synthetic */ String f32771q;

    /* renamed from: r */
    public final /* synthetic */ String f32772r;

    /* renamed from: s */
    public final /* synthetic */ C10257p f32773s;

    /* renamed from: t */
    public final /* synthetic */ C6928a f32774t;

    public C7908L3(InterfaceC5040a interfaceC5040a, float f8, String str, boolean z8, String str2, String str3, C10257p c10257p, C6928a c6928a) {
        this.f32767m = interfaceC5040a;
        this.f32768n = f8;
        this.f32769o = str;
        this.f32770p = z8;
        this.f32771q = str2;
        this.f32772r = str3;
        this.f32773s = c10257p;
        this.f32774t = c6928a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        InterfaceC7738q m493a;
        C5155q c5155q = (C5155q) obj;
        int intValue = ((Number) obj2).intValue() & 3;
        C0900B c0900b = C0900B.f3255a;
        if (intValue == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
            return c0900b;
        }
        C7735n c7735n = C7735n.f31624m;
        InterfaceC7738q m13361d = AbstractC7739r.m13361d(AbstractC6079e.f24408c, 10.0f);
        long m17061c = C10548x.m17061c(0.55f, C10548x.f44714b);
        C2792A c2792a = AbstractC10513V.f44630a;
        InterfaceC7738q m10176b = AbstractC6065a.m10176b(m13361d, m17061c, c2792a);
        c5155q.m8506Y(5004770);
        InterfaceC5040a interfaceC5040a = this.f32767m;
        boolean m8520g = c5155q.m8520g(interfaceC5040a);
        Object m8497O = c5155q.m8497O();
        C5112U c5112u = C5145l.f20694a;
        if (m8520g || m8497O == c5112u) {
            m8497O = new C7888J3(interfaceC5040a, null);
            c5155q.m8525i0(m8497O);
        }
        c5155q.m8536q(false);
        InterfaceC7738q m595a = AbstractC0276G.m595a(m10176b, c0900b, (InterfaceC5044e) m8497O);
        InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
        int i8 = c5155q.f20740P;
        InterfaceC5142j0 m8533n = c5155q.m8533n();
        InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m595a);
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
        InterfaceC7738q m16047N = AbstractC10102f.m16047N(AbstractC6079e.m10225p(AbstractC6079e.m10212c(C6076b.f24403a.mo590a(c7735n, C7723b.f31604r), 1.0f), this.f32768n), AbstractC8164m3.f34808b);
        long j8 = AbstractC8164m3.f34807a;
        InterfaceC7738q m10176b2 = AbstractC6065a.m10176b(m16047N, j8, c2792a);
        c5155q.m8506Y(1849434622);
        Object m8497O2 = c5155q.m8497O();
        if (m8497O2 == c5112u) {
            m8497O2 = new C7898K3(2, null);
            c5155q.m8525i0(m8497O2);
        }
        c5155q.m8536q(false);
        InterfaceC7738q m595a2 = AbstractC0276G.m595a(m10176b2, c0900b, (InterfaceC5044e) m8497O2);
        c5155q.m8506Y(1849434622);
        Object m8497O3 = c5155q.m8497O();
        if (m8497O3 == c5112u) {
            m8497O3 = new C8103g2(16);
            c5155q.m8525i0(m8497O3);
        }
        c5155q.m8536q(false);
        InterfaceC7738q m10182a = AbstractC6070f.m10182a(AbstractC6093a.m10256a(m595a2, (InterfaceC5042c) m8497O3));
        c5155q.m8506Y(5004770);
        String str = this.f32769o;
        boolean m8520g2 = c5155q.m8520g(str);
        Object m8497O4 = c5155q.m8497O();
        if (m8520g2 || m8497O4 == c5112u) {
            m8497O4 = new C1995A1(str, 23);
            c5155q.m8525i0(m8497O4);
        }
        c5155q.m8536q(false);
        InterfaceC7738q m5612a = AbstractC3225m.m5612a(m10182a, false, (InterfaceC5042c) m8497O4);
        c5155q.m8506Y(-973018091);
        if (this.f32770p) {
            m493a = c7735n;
        } else {
            WeakHashMap weakHashMap = C0194G0.f664w;
            m493a = AbstractC0200J0.m493a(c7735n, C0222c.m557f(c5155q).f675k);
        }
        c5155q.m8536q(false);
        InterfaceC7738q mo483j = m5612a.mo483j(m493a);
        float f8 = 20;
        InterfaceC7738q m10200k = AbstractC6075a.m10200k(mo483j, f8, 16, f8, 24);
        C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q, 0);
        int i9 = c5155q.f20740P;
        InterfaceC5142j0 m8533n2 = c5155q.m8533n();
        InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q, m10200k);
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
        AbstractC7937O3.m13552b(this.f32771q, this.f32772r, this.f32767m, AbstractC6093a.m10257b(c7735n, this.f32773s), c5155q, 0, 0);
        if (1.0f <= 0.0d) {
            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero");
        }
        AbstractC6463r.m11195o(j8, new LayoutWeightElement(1.0f, false), null, this.f32774t, c5155q, 0, 4);
        c5155q.m8536q(true);
        c5155q.m8536q(true);
        return c0900b;
    }
}
