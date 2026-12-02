package p094K7;

import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;
import p085J7.AbstractC1959f;
import p085J7.C1961h;

/* renamed from: K7.j */
/* loaded from: classes.dex */
public final class C2735j implements InterfaceC2737l {
    @Override // p094K7.InterfaceC2737l
    /* renamed from: a */
    public final boolean mo4921a(SSLSocket sSLSocket) {
        boolean z8 = C1961h.f7080d;
        return AbstractC1959f.m4096c() && Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // p094K7.InterfaceC2737l
    /* renamed from: b */
    public final InterfaceC2739n mo4922b(SSLSocket sSLSocket) {
        return new C2736k();
    }
}
