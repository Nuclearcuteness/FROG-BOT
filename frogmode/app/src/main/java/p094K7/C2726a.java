package p094K7;

import android.net.ssl.SSLSockets;
import android.os.Build;
import java.io.IOException;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import p002A1.C0027a;
import p085J7.C1967n;
import p195W6.AbstractC5444k;

/* renamed from: K7.a */
/* loaded from: classes.dex */
public final class C2726a implements InterfaceC2739n {
    @Override // p094K7.InterfaceC2739n
    /* renamed from: a */
    public final boolean mo4916a(SSLSocket sSLSocket) {
        boolean isSupportedSocket;
        isSupportedSocket = SSLSockets.isSupportedSocket(sSLSocket);
        return isSupportedSocket;
    }

    @Override // p094K7.InterfaceC2739n
    /* renamed from: b */
    public final String mo4917b(SSLSocket sSLSocket) {
        String applicationProtocol;
        applicationProtocol = sSLSocket.getApplicationProtocol();
        if (applicationProtocol == null ? true : applicationProtocol.equals("")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // p094K7.InterfaceC2739n
    /* renamed from: c */
    public final boolean mo4918c() {
        C1967n c1967n = C1967n.f7104a;
        return C0027a.m29k() && Build.VERSION.SDK_INT >= 29;
    }

    @Override // p094K7.InterfaceC2739n
    /* renamed from: d */
    public final void mo4919d(SSLSocket sSLSocket, String str, List list) {
        AbstractC5444k.m9028h(list, "protocols");
        try {
            SSLSockets.setUseSessionTickets(sSLSocket, true);
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            C1967n c1967n = C1967n.f7104a;
            sSLParameters.setApplicationProtocols((String[]) C0027a.m26f(list).toArray(new String[0]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalArgumentException e3) {
            throw new IOException("Android internal error", e3);
        }
    }
}
