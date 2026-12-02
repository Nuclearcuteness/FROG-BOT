package p300i5;

import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.layout.AbstractC6079e;
import p008B.AbstractC0254s;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p069I.AbstractC1523g;
import p069I.C1522f;
import p141Q4.C3693q;
import p162T.AbstractC4239F0;
import p162T.AbstractC4380k0;
import p162T.C4370i0;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p188W.InterfaceC5142j0;
import p195W6.AbstractC5444k;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p359p0.C10548x;
import p408v0.C11420J;

/* renamed from: i5.R2 */
/* loaded from: classes3.dex */
public final class C7962R2 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ float f33267m;

    /* renamed from: n */
    public final /* synthetic */ C3693q f33268n;

    /* renamed from: o */
    public final /* synthetic */ boolean f33269o;

    /* renamed from: p */
    public final /* synthetic */ boolean f33270p;

    /* renamed from: q */
    public final /* synthetic */ float f33271q;

    /* renamed from: r */
    public final /* synthetic */ C11420J f33272r;

    public C7962R2(float f8, C3693q c3693q, boolean z8, boolean z9, float f9, C11420J c11420j) {
        this.f33267m = f8;
        this.f33268n = c3693q;
        this.f33269o = z8;
        this.f33270p = z9;
        this.f33271q = f9;
        this.f33272r = c11420j;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        InterfaceC7738q interfaceC7738q;
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            InterfaceC7738q m10221l = AbstractC6079e.m10221l(c7735n, this.f33267m);
            C1522f c1522f = AbstractC1523g.f5359a;
            InterfaceC7738q m16047N = AbstractC10102f.m16047N(m10221l, c1522f);
            long j8 = C10548x.f44714b;
            boolean z8 = this.f33269o;
            long m17061c = C10548x.m17061c(z8 ? 0.58f : 0.42f, j8);
            C3693q c3693q = this.f33268n;
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(m16047N, c3693q.m6859a(m17061c), c1522f);
            c5155q.m8506Y(1330060210);
            boolean z9 = this.f33270p;
            if (!z8 || c3693q.m6865g()) {
                interfaceC7738q = c7735n;
            } else {
                interfaceC7738q = AbstractC10102f.m16044K(c7735n, (float) 1.5d, c3693q.m6864f(C10548x.m17061c(z9 ? 0.82f : 0.24f, ((C4370i0) c5155q.m8530l(AbstractC4380k0.f16860a)).f16768a)), c1522f);
            }
            c5155q.m8536q(false);
            InterfaceC7738q mo483j = m10176b.mo483j(interfaceC7738q);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
            int i8 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, mo483j);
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
            AbstractC4239F0.m7397a(this.f33272r, null, AbstractC6079e.m10221l(c7735n, this.f33271q), c3693q.m6864f(C10548x.m17061c(z9 ? 1.0f : 0.35f, C10548x.f44717e)), c5155q, 48, 0);
            c5155q.m8536q(true);
        }
        return C0900B.f3255a;
    }
}
