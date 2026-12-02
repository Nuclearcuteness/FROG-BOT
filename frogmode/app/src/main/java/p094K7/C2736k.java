package p094K7;

import java.util.List;
import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;
import p002A1.C0027a;
import p085J7.AbstractC1959f;
import p085J7.C1961h;
import p085J7.C1967n;
import p195W6.AbstractC5444k;

/* renamed from: K7.k */
/* loaded from: classes.dex */
public final class C2736k implements InterfaceC2739n {

    /* renamed from: a */
    public static final C2735j f9724a = new C2735j();

    @Override // p094K7.InterfaceC2739n
    /* renamed from: a */
    public final boolean mo4916a(SSLSocket sSLSocket) {
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // p094K7.InterfaceC2739n
    /* renamed from: b */
    public final String mo4917b(SSLSocket sSLSocket) {
        if (mo4916a(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // p094K7.InterfaceC2739n
    /* renamed from: c */
    public final boolean mo4918c() {
        boolean z8 = C1961h.f7080d;
        return AbstractC1959f.m4096c();
    }

    @Override // p094K7.InterfaceC2739n
    /* renamed from: d */
    public final void mo4919d(SSLSocket sSLSocket, String str, List list) {
        AbstractC5444k.m9028h(list, "protocols");
        if (mo4916a(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            C1967n c1967n = C1967n.f7104a;
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) C0027a.m26f(list).toArray(new String[0]));
        }
    }
}
