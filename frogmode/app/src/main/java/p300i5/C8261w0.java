package p300i5;

import android.content.Context;
import android.webkit.WebView;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.C0265x0;
import p041E6.C0900B;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p121O0.AbstractC3225m;
import p137Q0.C3617M;
import p150R4.C3947s;
import p162T.AbstractC4237E3;
import p162T.AbstractC4362g2;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5130d0;
import p188W.C5132e0;
import p188W.C5136g0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p235b1.C6307i;
import p261e0.AbstractC6929b;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p320k5.C9180U6;
import p320k5.C9384q0;
import p329l5.AbstractC9820Z7;
import p329l5.C9906j;
import p329l5.C9943n0;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;

/* renamed from: i5.w0 */
/* loaded from: classes3.dex */
public final class C8261w0 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f35557m = 1;

    /* renamed from: n */
    public final /* synthetic */ boolean f35558n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f35559o;

    /* renamed from: p */
    public final /* synthetic */ Object f35560p;

    /* renamed from: q */
    public final /* synthetic */ Object f35561q;

    /* renamed from: r */
    public final /* synthetic */ Object f35562r;

    public C8261w0(Context context, C9384q0 c9384q0, boolean z8, C9180U6 c9180u6, InterfaceC5122Z interfaceC5122Z) {
        this.f35560p = context;
        this.f35561q = c9384q0;
        this.f35558n = z8;
        this.f35562r = c9180u6;
        this.f35559o = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C7735n c7735n;
        C9180U6 c9180u6;
        C9180U6 c9180u62;
        long j8;
        switch (this.f35557m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    InterfaceC5122Z interfaceC5122Z = this.f35559o;
                    Boolean bool = (Boolean) interfaceC5122Z.getValue();
                    bool.booleanValue();
                    WebView webView = (WebView) ((InterfaceC5122Z) this.f35560p).getValue();
                    boolean z8 = this.f35558n;
                    Boolean valueOf = Boolean.valueOf(z8);
                    c5155q.m8506Y(-1224400529);
                    boolean m8522h = c5155q.m8522h(z8) | c5155q.m8520g(interfaceC5122Z) | c5155q.m8520g((C5136g0) this.f35561q) | c5155q.m8520g((C5132e0) this.f35562r);
                    Object m8497O = c5155q.m8497O();
                    if (m8522h || m8497O == C5145l.f20694a) {
                        C8251v0 c8251v0 = new C8251v0(this.f35558n, (InterfaceC5122Z) this.f35560p, interfaceC5122Z, (C5136g0) this.f35561q, (C5132e0) this.f35562r, null);
                        c5155q.m8525i0(c8251v0);
                        m8497O = c8251v0;
                    }
                    c5155q.m8536q(false);
                    AbstractC5157r.m8588i(bool, webView, valueOf, (InterfaceC5044e) m8497O, c5155q);
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    c5155q2.m8506Y(-1633490746);
                    Context context = (Context) this.f35560p;
                    boolean m8524i = c5155q2.m8524i(context);
                    C9384q0 c9384q0 = (C9384q0) this.f35561q;
                    boolean m8520g = m8524i | c5155q2.m8520g(c9384q0);
                    Object m8497O2 = c5155q2.m8497O();
                    if (m8520g || m8497O2 == C5145l.f20694a) {
                        m8497O2 = new C9943n0(context, c9384q0, 1);
                        c5155q2.m8525i0(m8497O2);
                    }
                    InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O2;
                    c5155q2.m8536q(false);
                    C9180U6 c9180u63 = (C9180U6) this.f35562r;
                    InterfaceC5122Z interfaceC5122Z2 = this.f35559o;
                    boolean z9 = this.f35558n;
                    AbstractC4362g2.m7470e(interfaceC5040a, null, z9, null, null, null, AbstractC6929b.m12224b(1204468192, new C3947s(c9384q0, z9, c9180u63, interfaceC5122Z2), c5155q2), c5155q2, 805306368, 506);
                }
                break;
            default:
                C5155q c5155q3 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    InterfaceC5122Z interfaceC5122Z3 = this.f35559o;
                    String str = ((Boolean) interfaceC5122Z3.getValue()).booleanValue() ? "Thank you!" : "Please donate if you like the app";
                    C3617M c3617m = AbstractC9820Z7.f41707f;
                    boolean booleanValue = ((Boolean) interfaceC5122Z3.getValue()).booleanValue();
                    C9180U6 c9180u64 = (C9180U6) this.f35561q;
                    long j9 = booleanValue ? c9180u64.f38620a : c9180u64.f38630k;
                    int i8 = this.f35558n ? 5 : 3;
                    C7735n c7735n2 = C7735n.f31624m;
                    c5155q3.m8506Y(1849434622);
                    Object m8497O3 = c5155q3.m8497O();
                    if (m8497O3 == C5145l.f20694a) {
                        m8497O3 = new C9906j(17);
                        c5155q3.m8525i0(m8497O3);
                    }
                    c5155q3.m8536q(false);
                    C9180U6 c9180u65 = c9180u64;
                    AbstractC4237E3.m7395b(str, AbstractC3225m.m5612a(c7735n2, false, (InterfaceC5042c) m8497O3), j9, 0L, null, null, 0L, new C6307i(i8), 0L, 0, false, 0, 0, null, c3617m, c5155q3, 0, 1572864, 65016);
                    C5155q c5155q4 = c5155q3;
                    AbstractC4759u.m7893n(c5155q4, AbstractC6079e.m10216g(c7735n2, 6));
                    float f8 = 5;
                    C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.m577h(f8), C7723b.f31608v, c5155q4, 6);
                    int i9 = c5155q4.f20740P;
                    InterfaceC5142j0 m8533n = c5155q4.m8533n();
                    InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q4, c7735n2);
                    InterfaceC1392l.f4899d.getClass();
                    C1388j c1388j = C1390k.f4891b;
                    c5155q4.m8513c0();
                    if (c5155q4.f20739O) {
                        c5155q4.m8532m(c1388j);
                    } else {
                        c5155q4.m8531l0();
                    }
                    AbstractC5157r.m8579d0(C1390k.f4895f, c5155q4, m589b);
                    AbstractC5157r.m8579d0(C1390k.f4894e, c5155q4, m8533n);
                    C1386i c1386i = C1390k.f4896g;
                    if (c5155q4.f20739O || !AbstractC5444k.m9023c(c5155q4.m8497O(), Integer.valueOf(i9))) {
                        AbstractC10303E.m16437A(i9, c5155q4, i9, c1386i);
                    }
                    AbstractC5157r.m8579d0(C1390k.f4893d, c5155q4, m13360c);
                    c5155q4.m8506Y(1559019328);
                    int i10 = 0;
                    while (i10 < 3) {
                        InterfaceC7738q m10221l = AbstractC6079e.m10221l(c7735n2, f8);
                        if (i10 < ((C5130d0) this.f35562r).m8389f()) {
                            c9180u62 = c9180u65;
                            j8 = c9180u62.f38620a;
                        } else {
                            c9180u62 = c9180u65;
                            j8 = c9180u62.f38629j;
                        }
                        AbstractC0254s.m583a(AbstractC6065a.m10176b(m10221l, j8, AbstractC10513V.f44630a), c5155q4, 0);
                        i10++;
                        c9180u65 = c9180u62;
                    }
                    C9180U6 c9180u66 = c9180u65;
                    c5155q4.m8536q(false);
                    c5155q4.m8536q(true);
                    AbstractC4759u.m7893n(c5155q4, AbstractC6079e.m10216g(c7735n2, f8));
                    c5155q4.m8506Y(-1694311990);
                    if (((Boolean) interfaceC5122Z3.getValue()).booleanValue()) {
                        c7735n = c7735n2;
                        c9180u6 = c9180u66;
                    } else {
                        c7735n = c7735n2;
                        c9180u6 = c9180u66;
                        AbstractC4237E3.m7395b("Tap the frog 3 times", null, c9180u66.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41708g, c5155q4, 6, 1572864, 65530);
                        c5155q4 = c5155q4;
                    }
                    c5155q4.m8536q(false);
                    String str2 = (String) ((InterfaceC5122Z) this.f35560p).getValue();
                    if (str2 != null) {
                        AbstractC4237E3.m7395b(str2, AbstractC6075a.m10201l(c7735n, 0.0f, 10, 0.0f, 0.0f, 13), c9180u6.f38622c, 0L, null, null, 0L, new C6307i(3), 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41708g, c5155q4, 48, 1572864, 65016);
                    }
                }
                break;
        }
        return C0900B.f3255a;
    }

    public C8261w0(C9180U6 c9180u6, boolean z8, InterfaceC5122Z interfaceC5122Z, C5130d0 c5130d0, InterfaceC5122Z interfaceC5122Z2) {
        this.f35561q = c9180u6;
        this.f35558n = z8;
        this.f35559o = interfaceC5122Z;
        this.f35562r = c5130d0;
        this.f35560p = interfaceC5122Z2;
    }

    public C8261w0(boolean z8, InterfaceC5122Z interfaceC5122Z, C5136g0 c5136g0, C5132e0 c5132e0, InterfaceC5122Z interfaceC5122Z2) {
        this.f35558n = z8;
        this.f35559o = interfaceC5122Z;
        this.f35561q = c5136g0;
        this.f35562r = c5132e0;
        this.f35560p = interfaceC5122Z2;
    }
}
