package p162T;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.material3.MinimumInteractiveModifier;
import p000A.C0013n;
import p008B.AbstractC0254s;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p070I0.AbstractC1652w0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5115V0;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p244c1.InterfaceC6447b;
import p261e0.C6928a;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;
import p359p0.InterfaceC10521b0;
import p415w.C11700w;

/* renamed from: T.d3 */
/* loaded from: classes.dex */
public final class C4348d3 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ InterfaceC7738q f16579n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC10521b0 f16580o;

    /* renamed from: p */
    public final /* synthetic */ long f16581p;

    /* renamed from: q */
    public final /* synthetic */ float f16582q;

    /* renamed from: r */
    public final /* synthetic */ C11700w f16583r;

    /* renamed from: s */
    public final /* synthetic */ C0013n f16584s;

    /* renamed from: t */
    public final /* synthetic */ boolean f16585t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5040a f16586u;

    /* renamed from: v */
    public final /* synthetic */ float f16587v;

    /* renamed from: w */
    public final /* synthetic */ C6928a f16588w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4348d3(InterfaceC7738q interfaceC7738q, InterfaceC10521b0 interfaceC10521b0, long j8, float f8, C11700w c11700w, C0013n c0013n, boolean z8, InterfaceC5040a interfaceC5040a, float f9, C6928a c6928a) {
        super(2);
        this.f16579n = interfaceC7738q;
        this.f16580o = interfaceC10521b0;
        this.f16581p = j8;
        this.f16582q = f8;
        this.f16583r = c11700w;
        this.f16584s = c0013n;
        this.f16585t = z8;
        this.f16586u = interfaceC5040a;
        this.f16587v = f9;
        this.f16588w = c6928a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C5115V0 c5115v0 = AbstractC4244G0.f15954a;
            InterfaceC7738q m10178d = AbstractC6065a.m10178d(AbstractC4358f3.m7464c(this.f16579n.mo483j(MinimumInteractiveModifier.f24482m), this.f16580o, AbstractC4358f3.m7465d(this.f16581p, this.f16582q, c5155q), this.f16583r, ((InterfaceC6447b) c5155q.m8530l(AbstractC1652w0.f5726f)).mo627y(this.f16587v)), this.f16584s, AbstractC4367h2.m7481a(false, 0.0f, 0L, c5155q, 0, 7), this.f16585t, null, null, this.f16586u, 24);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, true);
            int i8 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10178d);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(c1388j);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m587e);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i8))) {
                AbstractC10303E.m16437A(i8, c5155q, i8, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            this.f16588w.mo3i(c5155q, 0);
            c5155q.m8536q(true);
        }
        return C0900B.f3255a;
    }
}
