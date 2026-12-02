package androidx.media3.exoplayer.rtsp;

import com.google.android.gms.internal.cast.AbstractC6581D;
import javax.net.SocketFactory;
import p003A2.AbstractC0057a;
import p003A2.InterfaceC0038G;
import p003A2.InterfaceC0049S;
import p125O4.C3317Q2;
import p172U1.C4656H;
import p172U1.C4662M;
import p194W5.C5429g;
import p358p.C10463l;
import p395t2.AbstractC10980c;
import p402u2.C11247s;

/* loaded from: classes3.dex */
public final class RtspMediaSource$Factory implements InterfaceC0049S {

    /* renamed from: a */
    public final SocketFactory f24936a = SocketFactory.getDefault();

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
    /* renamed from: h */
    public final AbstractC0057a mo82h(C4662M c4662m) {
        c4662m.f18121b.getClass();
        C4656H c4656h = c4662m.f18121b;
        c4656h.getClass();
        String scheme = c4656h.f18070a.getScheme();
        return new C11247s(c4662m, (scheme == null || !AbstractC6581D.m11792q("rtspt", scheme)) ? new C10463l(11) : new C10463l(10), this.f24936a);
    }

    @Override // p003A2.InterfaceC0038G
    /* renamed from: g */
    public final InterfaceC0038G mo81g(AbstractC10980c abstractC10980c) {
        return this;
    }

    @Override // p003A2.InterfaceC0038G
    /* renamed from: i */
    public final InterfaceC0038G mo83i(C3317Q2 c3317q2) {
        return this;
    }
}
