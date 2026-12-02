package p162T;

import androidx.compose.p231ui.semantics.ClearAndSetSemanticsElement;
import p008B.AbstractC0203L;
import p008B.AbstractC0254s;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p188W.InterfaceC5113U0;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p261e0.C6928a;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;
import p359p0.C10548x;
import p399u.AbstractC11168W;
import p407v.AbstractC11365d;

/* renamed from: T.y1 */
/* loaded from: classes3.dex */
public final class C4451y1 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ C4431u1 f17192n;

    /* renamed from: o */
    public final /* synthetic */ boolean f17193o;

    /* renamed from: p */
    public final /* synthetic */ boolean f17194p;

    /* renamed from: q */
    public final /* synthetic */ C6928a f17195q;

    /* renamed from: r */
    public final /* synthetic */ boolean f17196r;

    /* renamed from: s */
    public final /* synthetic */ C6928a f17197s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4451y1(C4431u1 c4431u1, boolean z8, boolean z9, C6928a c6928a, boolean z10, C6928a c6928a2) {
        super(2);
        this.f17192n = c4431u1;
        this.f17193o = z8;
        this.f17194p = z9;
        this.f17195q = c6928a;
        this.f17196r = z10;
        this.f17197s = c6928a2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C4431u1 c4431u1 = this.f17192n;
            boolean z8 = this.f17194p;
            boolean z9 = this.f17193o;
            InterfaceC5113U0 m18408a = AbstractC11168W.m18408a(!z8 ? c4431u1.f17103f : z9 ? c4431u1.f17098a : c4431u1.f17101d, AbstractC11365d.m18587r(150, 0, null, 6), null, c5155q, 48, 12);
            InterfaceC7738q clearAndSetSemanticsElement = (this.f17195q == null || !(this.f17196r || z9)) ? C7735n.f31624m : new ClearAndSetSemanticsElement(C4317X.f16405t);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i8 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, clearAndSetSemanticsElement);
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
            AbstractC5157r.m8572a(AbstractC0203L.m505f(((C10548x) m18408a.getValue()).f44723a, AbstractC4425t0.f17068a), this.f17197s, c5155q, 8);
            c5155q.m8536q(true);
        }
        return C0900B.f3255a;
    }
}
