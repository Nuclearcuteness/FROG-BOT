package p162T;

import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.selection.AbstractC6086c;
import p008B.AbstractC0240l;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0183B;
import p041E6.C0900B;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p121O0.C3220h;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p261e0.C6928a;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;
import p415w.InterfaceC11657a0;

/* renamed from: T.k3 */
/* loaded from: classes3.dex */
public final class C4383k3 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ C7735n f16876n;

    /* renamed from: o */
    public final /* synthetic */ boolean f16877o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC11657a0 f16878p;

    /* renamed from: q */
    public final /* synthetic */ boolean f16879q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5040a f16880r;

    /* renamed from: s */
    public final /* synthetic */ C6928a f16881s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4383k3(C7735n c7735n, boolean z8, InterfaceC11657a0 interfaceC11657a0, boolean z9, InterfaceC5040a interfaceC5040a, C6928a c6928a) {
        super(2);
        this.f16876n = c7735n;
        this.f16877o = z8;
        this.f16878p = interfaceC11657a0;
        this.f16879q = z9;
        this.f16880r = interfaceC5040a;
        this.f16881s = c6928a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(AbstractC6086c.m10241a(this.f16876n, this.f16877o, null, this.f16878p, this.f16879q, new C3220h(4), this.f16880r), 1.0f);
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f810e, C7723b.f31612z, c5155q, 54);
            int i8 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10214e);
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
            this.f16881s.mo360e(C0183B.f648a, c5155q, 6);
            c5155q.m8536q(true);
        }
        return C0900B.f3255a;
    }
}
