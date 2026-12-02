package p402u2;

import android.net.Uri;
import java.net.DatagramSocket;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import p008B.AbstractC0203L;
import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;
import p225a2.C5875J;
import p225a2.C5876K;
import p225a2.C5889m;
import p225a2.InterfaceC5874I;
import p241b7.AbstractC6437i;

/* renamed from: u2.G */
/* loaded from: classes3.dex */
public final class C11228G implements InterfaceC11232d {

    /* renamed from: m */
    public final C5876K f47709m = new C5876K(AbstractC6437i.m11050z(8000));

    /* renamed from: n */
    public C11228G f47710n;

    @Override // p402u2.InterfaceC11232d
    /* renamed from: A */
    public final boolean mo18439A() {
        return true;
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: D */
    public final Uri mo342D() {
        return this.f47709m.f23133t;
    }

    @Override // p402u2.InterfaceC11232d
    /* renamed from: I */
    public final C11227F mo18440I() {
        return null;
    }

    @Override // p172U1.InterfaceC4691i
    /* renamed from: N */
    public final int mo343N(byte[] bArr, int i8, int i9) {
        try {
            return this.f47709m.mo343N(bArr, i8, i9);
        } catch (C5875J e3) {
            if (e3.f23164m == 2002) {
                return -1;
            }
            throw e3;
        }
    }

    @Override // p225a2.InterfaceC5884h
    public final void close() {
        this.f47709m.close();
        C11228G c11228g = this.f47710n;
        if (c11228g != null) {
            c11228g.close();
        }
    }

    @Override // p402u2.InterfaceC11232d
    /* renamed from: h */
    public final String mo18441h() {
        int mo18442n = mo18442n();
        AbstractC3489c.m6426F(mo18442n != -1);
        String str = AbstractC5617G.f22445a;
        Locale locale = Locale.US;
        return AbstractC0203L.m509j(mo18442n, 1 + mo18442n, "RTP/AVP;unicast;client_port=", "-");
    }

    @Override // p402u2.InterfaceC11232d
    /* renamed from: n */
    public final int mo18442n() {
        DatagramSocket datagramSocket = this.f47709m.f23134u;
        int localPort = datagramSocket == null ? -1 : datagramSocket.getLocalPort();
        if (localPort == -1) {
            return -1;
        }
        return localPort;
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: r */
    public final Map mo344r() {
        return Collections.EMPTY_MAP;
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: s */
    public final void mo345s(InterfaceC5874I interfaceC5874I) {
        this.f47709m.mo345s(interfaceC5874I);
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: w */
    public final long mo346w(C5889m c5889m) {
        this.f47709m.mo346w(c5889m);
        return -1L;
    }
}
