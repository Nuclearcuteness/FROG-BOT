package p162T;

import androidx.compose.foundation.layout.AbstractC6079e;
import p008B.AbstractC0220b;
import p008B.AbstractC0254s;
import p041E6.C0900B;
import p044F0.InterfaceC0997J;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p121O0.AbstractC3225m;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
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
import p340m7.C10207e;
import p349o.AbstractC10303E;
import p359p0.InterfaceC10521b0;
import p407v.C11363c;

/* renamed from: T.d1 */
/* loaded from: classes3.dex */
public final class C4346d1 extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5044e f16558A;

    /* renamed from: B */
    public final /* synthetic */ C6928a f16559B;

    /* renamed from: n */
    public final /* synthetic */ long f16560n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5040a f16561o;

    /* renamed from: p */
    public final /* synthetic */ C4221B2 f16562p;

    /* renamed from: q */
    public final /* synthetic */ C11363c f16563q;

    /* renamed from: r */
    public final /* synthetic */ C10207e f16564r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5042c f16565s;

    /* renamed from: t */
    public final /* synthetic */ C7735n f16566t;

    /* renamed from: u */
    public final /* synthetic */ float f16567u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC10521b0 f16568v;

    /* renamed from: w */
    public final /* synthetic */ long f16569w;

    /* renamed from: x */
    public final /* synthetic */ long f16570x;

    /* renamed from: y */
    public final /* synthetic */ float f16571y;

    /* renamed from: z */
    public final /* synthetic */ C6928a f16572z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4346d1(long j8, InterfaceC5040a interfaceC5040a, C4221B2 c4221b2, C11363c c11363c, C10207e c10207e, InterfaceC5042c interfaceC5042c, C7735n c7735n, float f8, InterfaceC10521b0 interfaceC10521b0, long j9, long j10, float f9, C6928a c6928a, InterfaceC5044e interfaceC5044e, C6928a c6928a2) {
        super(2);
        this.f16560n = j8;
        this.f16561o = interfaceC5040a;
        this.f16562p = c4221b2;
        this.f16563q = c11363c;
        this.f16564r = c10207e;
        this.f16565s = interfaceC5042c;
        this.f16566t = c7735n;
        this.f16567u = f8;
        this.f16568v = interfaceC10521b0;
        this.f16569w = j9;
        this.f16570x = j10;
        this.f16571y = f9;
        this.f16572z = c6928a;
        this.f16558A = interfaceC5044e;
        this.f16559B = c6928a2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C5155q c5155q = (C5155q) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            InterfaceC7738q m5612a = AbstractC3225m.m5612a(AbstractC0220b.m549k(AbstractC6079e.f24408c), false, C4317X.f16402q);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i8 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m5612a);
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
            C4221B2 c4221b2 = this.f16562p;
            boolean z8 = ((EnumC4226C2) c4221b2.f15815b.f17956h.getValue()) != EnumC4226C2.f15830m;
            long j8 = this.f16560n;
            InterfaceC5040a interfaceC5040a = this.f16561o;
            AbstractC4416r1.m7504c(j8, interfaceC5040a, z8, c5155q, 0);
            AbstractC4416r1.m7503b(this.f16563q, this.f16564r, interfaceC5040a, this.f16565s, this.f16566t, c4221b2, this.f16567u, this.f16568v, this.f16569w, this.f16570x, this.f16571y, this.f16572z, this.f16558A, this.f16559B, c5155q, 70);
            c5155q.m8536q(true);
        }
        return C0900B.f3255a;
    }
}
