package androidx.media3.exoplayer.dash;

import java.util.List;
import p003A2.AbstractC0057a;
import p003A2.C0047P;
import p003A2.InterfaceC0038G;
import p003A2.InterfaceC0049S;
import p011B2.C0320d;
import p101L5.C2967i;
import p125O4.C3317Q2;
import p129P.AbstractC3489c;
import p172U1.C4662M;
import p194W5.C5429g;
import p225a2.InterfaceC5883g;
import p288h2.C7541b;
import p308j2.C8918g;
import p317k2.C8976e;
import p335m2.C10127h;
import p335m2.InterfaceC10136q;
import p395t2.AbstractC10980c;

/* loaded from: classes3.dex */
public final class DashMediaSource$Factory implements InterfaceC0049S {

    /* renamed from: a */
    public final C0047P f24916a;

    /* renamed from: b */
    public final InterfaceC5883g f24917b;

    /* renamed from: c */
    public InterfaceC10136q f24918c;

    /* renamed from: d */
    public final C2967i f24919d;

    /* renamed from: e */
    public C2967i f24920e;

    /* renamed from: f */
    public final long f24921f;

    /* renamed from: g */
    public final long f24922g;

    public DashMediaSource$Factory(InterfaceC5883g interfaceC5883g) {
        C0047P c0047p = new C0047P(interfaceC5883g);
        this.f24916a = c0047p;
        this.f24917b = interfaceC5883g;
        this.f24918c = new C10127h(0);
        this.f24920e = new C2967i(8);
        this.f24921f = 30000L;
        this.f24922g = 5000000L;
        this.f24919d = new C2967i(1);
        ((C0320d) c0047p.f107p).f1022n = true;
    }

    @Override // p003A2.InterfaceC0038G
    /* renamed from: b */
    public final InterfaceC0038G mo78b() {
        ((C0320d) this.f24916a.f107p).getClass();
        return this;
    }

    @Override // p003A2.InterfaceC0038G
    /* renamed from: e */
    public final InterfaceC0038G mo79e(C5429g c5429g) {
        C0320d c0320d = (C0320d) this.f24916a.f107p;
        c0320d.getClass();
        c0320d.f1023o = c5429g;
        return this;
    }

    @Override // p003A2.InterfaceC0038G
    /* renamed from: f */
    public final InterfaceC0038G mo80f(boolean z8) {
        ((C0320d) this.f24916a.f107p).f1022n = z8;
        return this;
    }

    @Override // p003A2.InterfaceC0038G
    /* renamed from: g */
    public final InterfaceC0038G mo81g(AbstractC10980c abstractC10980c) {
        AbstractC3489c.m6424D(abstractC10980c, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.f24918c = abstractC10980c;
        return this;
    }

    @Override // p003A2.InterfaceC0038G
    /* renamed from: h */
    public final AbstractC0057a mo82h(C4662M c4662m) {
        c4662m.f18121b.getClass();
        C8976e c8976e = new C8976e();
        List list = c4662m.f18121b.f18074e;
        return new C8918g(c4662m, this.f24917b, !list.isEmpty() ? new C7541b(c8976e, list) : c8976e, this.f24916a, this.f24919d, this.f24918c.mo16230f(c4662m), this.f24920e, this.f24921f, this.f24922g);
    }

    @Override // p003A2.InterfaceC0038G
    /* renamed from: i */
    public final InterfaceC0038G mo83i(C3317Q2 c3317q2) {
        AbstractC3489c.m6424D(c3317q2, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.f24920e = c3317q2;
        return this;
    }
}
