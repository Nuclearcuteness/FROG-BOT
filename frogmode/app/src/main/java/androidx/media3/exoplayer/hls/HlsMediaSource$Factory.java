package androidx.media3.exoplayer.hls;

import java.util.List;
import p003A2.AbstractC0057a;
import p003A2.InterfaceC0038G;
import p003A2.InterfaceC0049S;
import p101L5.C2967i;
import p125O4.C3317Q2;
import p129P.AbstractC3489c;
import p172U1.C4662M;
import p189W0.C5179E;
import p194W5.C5429g;
import p225a2.InterfaceC5883g;
import p288h2.C7541b;
import p320k5.C9091K6;
import p335m2.C10127h;
import p335m2.InterfaceC10135p;
import p335m2.InterfaceC10136q;
import p344n2.C10273c;
import p344n2.C10282l;
import p358p.C10463l;
import p361p2.C10562c;
import p361p2.InterfaceC10578s;
import p395t2.AbstractC10980c;

/* loaded from: classes3.dex */
public final class HlsMediaSource$Factory implements InterfaceC0049S {

    /* renamed from: a */
    public final C5179E f24923a;

    /* renamed from: b */
    public C10273c f24924b;

    /* renamed from: c */
    public C5429g f24925c;

    /* renamed from: h */
    public InterfaceC10136q f24930h = new C10127h(0);

    /* renamed from: e */
    public final C10463l f24927e = new C10463l(1);

    /* renamed from: f */
    public final C9091K6 f24928f = C10562c.f44749A;

    /* renamed from: i */
    public C2967i f24931i = new C2967i(8);

    /* renamed from: g */
    public final C2967i f24929g = new C2967i(1);

    /* renamed from: k */
    public final int f24933k = 1;

    /* renamed from: l */
    public final long f24934l = -9223372036854775807L;

    /* renamed from: j */
    public boolean f24932j = true;

    /* renamed from: d */
    public boolean f24926d = true;

    public HlsMediaSource$Factory(InterfaceC5883g interfaceC5883g) {
        this.f24923a = new C5179E(23, interfaceC5883g);
    }

    @Override // p003A2.InterfaceC0038G
    /* renamed from: e */
    public final InterfaceC0038G mo79e(C5429g c5429g) {
        this.f24925c = c5429g;
        return this;
    }

    @Override // p003A2.InterfaceC0038G
    /* renamed from: f */
    public final InterfaceC0038G mo80f(boolean z8) {
        this.f24926d = z8;
        return this;
    }

    @Override // p003A2.InterfaceC0038G
    /* renamed from: g */
    public final InterfaceC0038G mo81g(AbstractC10980c abstractC10980c) {
        AbstractC3489c.m6424D(abstractC10980c, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.f24930h = abstractC10980c;
        return this;
    }

    @Override // p003A2.InterfaceC0038G
    /* renamed from: h */
    public final AbstractC0057a mo82h(C4662M c4662m) {
        c4662m.f18121b.getClass();
        if (this.f24924b == null) {
            C10273c c10273c = new C10273c();
            c10273c.f43763a = new C5429g(15);
            this.f24924b = c10273c;
        }
        C5429g c5429g = this.f24925c;
        if (c5429g != null) {
            this.f24924b.f43763a = c5429g;
        }
        C10273c c10273c2 = this.f24924b;
        c10273c2.f43764b = this.f24926d;
        InterfaceC10578s interfaceC10578s = this.f24927e;
        List list = c4662m.f18121b.f18074e;
        if (!list.isEmpty()) {
            interfaceC10578s = new C7541b(interfaceC10578s, list);
        }
        InterfaceC10135p mo16230f = this.f24930h.mo16230f(c4662m);
        C2967i c2967i = this.f24931i;
        this.f24928f.getClass();
        C5179E c5179e = this.f24923a;
        return new C10282l(c4662m, c5179e, c10273c2, this.f24929g, mo16230f, c2967i, new C10562c(c5179e, c2967i, interfaceC10578s), this.f24934l, this.f24932j, this.f24933k);
    }

    @Override // p003A2.InterfaceC0038G
    /* renamed from: i */
    public final InterfaceC0038G mo83i(C3317Q2 c3317q2) {
        AbstractC3489c.m6424D(c3317q2, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.f24931i = c3317q2;
        return this;
    }

    @Override // p003A2.InterfaceC0038G
    /* renamed from: b */
    public final InterfaceC0038G mo78b() {
        return this;
    }
}
