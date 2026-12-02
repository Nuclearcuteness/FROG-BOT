package p003A2;

import p072I2.InterfaceC1746r;
import p101L5.C2967i;
import p125O4.C3317Q2;
import p129P.AbstractC3489c;
import p172U1.C4662M;
import p194W5.C5429g;
import p225a2.InterfaceC5883g;
import p335m2.C10127h;
import p335m2.InterfaceC10135p;
import p335m2.InterfaceC10136q;
import p395t2.AbstractC10980c;

/* renamed from: A2.h0 */
/* loaded from: classes3.dex */
public final class C0072h0 implements InterfaceC0049S {

    /* renamed from: a */
    public final InterfaceC5883g f233a;

    /* renamed from: b */
    public final C0070g0 f234b;

    /* renamed from: c */
    public InterfaceC10136q f235c;

    /* renamed from: d */
    public C2967i f236d;

    /* renamed from: e */
    public final int f237e;

    public C0072h0(InterfaceC5883g interfaceC5883g, InterfaceC1746r interfaceC1746r) {
        C0070g0 c0070g0 = new C0070g0(0, interfaceC1746r);
        C10127h c10127h = new C10127h(0);
        C2967i c2967i = new C2967i(8);
        this.f233a = interfaceC5883g;
        this.f234b = c0070g0;
        this.f235c = c10127h;
        this.f236d = c2967i;
        this.f237e = 1048576;
    }

    @Override // p003A2.InterfaceC0038G
    /* renamed from: b */
    public final InterfaceC0038G mo78b() {
        return this;
    }

    @Override // p003A2.InterfaceC0038G
    /* renamed from: e */
    public final InterfaceC0038G mo79e(C5429g c5429g) {
        return this;
    }

    @Override // p003A2.InterfaceC0038G
    /* renamed from: f */
    public final InterfaceC0038G mo80f(boolean z8) {
        return this;
    }

    @Override // p003A2.InterfaceC0038G
    /* renamed from: g */
    public final InterfaceC0038G mo81g(AbstractC10980c abstractC10980c) {
        AbstractC3489c.m6424D(abstractC10980c, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.f235c = abstractC10980c;
        return this;
    }

    @Override // p003A2.InterfaceC0038G
    /* renamed from: h */
    public final AbstractC0057a mo82h(C4662M c4662m) {
        c4662m.f18121b.getClass();
        InterfaceC10135p mo16230f = this.f235c.mo16230f(c4662m);
        C2967i c2967i = this.f236d;
        return new C0074i0(c4662m, this.f233a, this.f234b, mo16230f, c2967i, this.f237e, null);
    }

    @Override // p003A2.InterfaceC0038G
    /* renamed from: i */
    public final InterfaceC0038G mo83i(C3317Q2 c3317q2) {
        AbstractC3489c.m6424D(c3317q2, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.f236d = c3317q2;
        return this;
    }
}
