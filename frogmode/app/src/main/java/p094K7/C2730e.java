package p094K7;

import javax.net.ssl.SSLSocket;
import p266e7.AbstractC7056w;

/* renamed from: K7.e */
/* loaded from: classes.dex */
public final class C2730e implements InterfaceC2737l {
    @Override // p094K7.InterfaceC2737l
    /* renamed from: a */
    public final boolean mo4921a(SSLSocket sSLSocket) {
        return AbstractC7056w.m12391I0(sSLSocket.getClass().getName(), "com.google.android.gms.org.conscrypt.", false);
    }

    @Override // p094K7.InterfaceC2737l
    /* renamed from: b */
    public final InterfaceC2739n mo4922b(SSLSocket sSLSocket) {
        Class<?> cls = sSLSocket.getClass();
        Class<?> cls2 = cls;
        while (!cls2.getSimpleName().equals("OpenSSLSocketImpl")) {
            cls2 = cls2.getSuperclass();
            if (cls2 == null) {
                throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
            }
        }
        return new C2731f(cls2);
    }
}
