package p094K7;

import java.util.List;
import javax.net.ssl.SSLSocket;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;
import p002A1.C0027a;
import p085J7.AbstractC1957d;
import p085J7.C1958e;
import p085J7.C1967n;
import p195W6.AbstractC5444k;

/* renamed from: K7.h */
/* loaded from: classes.dex */
public final class C2733h implements InterfaceC2739n {

    /* renamed from: a */
    public static final C2732g f9720a = new C2732g();

    @Override // p094K7.InterfaceC2739n
    /* renamed from: a */
    public final boolean mo4916a(SSLSocket sSLSocket) {
        return false;
    }

    @Override // p094K7.InterfaceC2739n
    /* renamed from: b */
    public final String mo4917b(SSLSocket sSLSocket) {
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol == null ? true : applicationProtocol.equals("")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // p094K7.InterfaceC2739n
    /* renamed from: c */
    public final boolean mo4918c() {
        boolean z8 = C1958e.f7077d;
        return AbstractC1957d.m4044E();
    }

    @Override // p094K7.InterfaceC2739n
    /* renamed from: d */
    public final void mo4919d(SSLSocket sSLSocket, String str, List list) {
        AbstractC5444k.m9028h(list, "protocols");
        if (mo4916a(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            C1967n c1967n = C1967n.f7104a;
            parameters.setApplicationProtocols((String[]) C0027a.m26f(list).toArray(new String[0]));
            bCSSLSocket.setParameters(parameters);
        }
    }
}
