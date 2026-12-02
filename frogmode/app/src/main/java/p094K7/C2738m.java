package p094K7;

import java.util.List;
import javax.net.ssl.SSLSocket;
import p195W6.AbstractC5444k;

/* renamed from: K7.m */
/* loaded from: classes.dex */
public final class C2738m implements InterfaceC2739n {

    /* renamed from: a */
    public final InterfaceC2737l f9725a;

    /* renamed from: b */
    public InterfaceC2739n f9726b;

    public C2738m(InterfaceC2737l interfaceC2737l) {
        this.f9725a = interfaceC2737l;
    }

    @Override // p094K7.InterfaceC2739n
    /* renamed from: a */
    public final boolean mo4916a(SSLSocket sSLSocket) {
        return this.f9725a.mo4921a(sSLSocket);
    }

    @Override // p094K7.InterfaceC2739n
    /* renamed from: b */
    public final String mo4917b(SSLSocket sSLSocket) {
        InterfaceC2739n m4923e = m4923e(sSLSocket);
        if (m4923e != null) {
            return m4923e.mo4917b(sSLSocket);
        }
        return null;
    }

    @Override // p094K7.InterfaceC2739n
    /* renamed from: c */
    public final boolean mo4918c() {
        return true;
    }

    @Override // p094K7.InterfaceC2739n
    /* renamed from: d */
    public final void mo4919d(SSLSocket sSLSocket, String str, List list) {
        AbstractC5444k.m9028h(list, "protocols");
        InterfaceC2739n m4923e = m4923e(sSLSocket);
        if (m4923e != null) {
            m4923e.mo4919d(sSLSocket, str, list);
        }
    }

    /* renamed from: e */
    public final synchronized InterfaceC2739n m4923e(SSLSocket sSLSocket) {
        try {
            if (this.f9726b == null && this.f9725a.mo4921a(sSLSocket)) {
                this.f9726b = this.f9725a.mo4922b(sSLSocket);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f9726b;
    }
}
