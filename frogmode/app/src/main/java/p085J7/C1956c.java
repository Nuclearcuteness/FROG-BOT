package p085J7;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import p002A1.C0027a;
import p050F6.AbstractC1145n;
import p094K7.C2727b;
import p094K7.C2731f;
import p094K7.C2733h;
import p094K7.C2734i;
import p094K7.C2736k;
import p094K7.C2738m;
import p094K7.C2740o;
import p094K7.InterfaceC2739n;
import p120N7.C3209a;
import p120N7.InterfaceC3212d;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;

/* renamed from: J7.c */
/* loaded from: classes3.dex */
public final class C1956c extends C1967n {

    /* renamed from: e */
    public static final boolean f7063e;

    /* renamed from: c */
    public final ArrayList f7064c;

    /* renamed from: d */
    public final C2734i f7065d;

    static {
        boolean z8 = false;
        if (C0027a.m29k() && Build.VERSION.SDK_INT < 30) {
            z8 = true;
        }
        f7063e = z8;
    }

    public C1956c() {
        C2740o c2740o;
        Method method;
        Method method2;
        Method method3 = null;
        try {
            Class<?> cls = Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketImpl"));
            Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketFactoryImpl"));
            Class.forName("com.android.org.conscrypt".concat(".SSLParametersImpl"));
            c2740o = new C2740o(cls);
        } catch (Exception e3) {
            C1967n.f7104a.getClass();
            C1967n.m4131i(5, "unable to load android socket classes", e3);
            c2740o = null;
        }
        ArrayList m2276j0 = AbstractC1145n.m2276j0(new InterfaceC2739n[]{c2740o, new C2738m(C2731f.f9714f), new C2738m(C2736k.f9724a), new C2738m(C2733h.f9720a)});
        ArrayList arrayList = new ArrayList();
        int size = m2276j0.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = m2276j0.get(i8);
            i8++;
            if (((InterfaceC2739n) obj).mo4918c()) {
                arrayList.add(obj);
            }
        }
        this.f7064c = arrayList;
        try {
            Class<?> cls2 = Class.forName("dalvik.system.CloseGuard");
            Method method4 = cls2.getMethod("get", null);
            method = cls2.getMethod("open", String.class);
            method2 = cls2.getMethod("warnIfOpen", null);
            method3 = method4;
        } catch (Exception unused) {
            method = null;
            method2 = null;
        }
        this.f7065d = new C2734i(method3, method, method2);
    }

    @Override // p085J7.C1967n
    /* renamed from: b */
    public final AbstractC4759u mo4031b(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        C2727b c2727b = x509TrustManagerExtensions != null ? new C2727b(x509TrustManager, x509TrustManagerExtensions) : null;
        return c2727b != null ? c2727b : new C3209a(mo4036c(x509TrustManager));
    }

    @Override // p085J7.C1967n
    /* renamed from: c */
    public final InterfaceC3212d mo4036c(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new C1955b(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.mo4036c(x509TrustManager);
        }
    }

    @Override // p085J7.C1967n
    /* renamed from: d */
    public final void mo4032d(SSLSocket sSLSocket, String str, List list) {
        Object obj;
        AbstractC5444k.m9028h(list, "protocols");
        ArrayList arrayList = this.f7064c;
        int size = arrayList.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i8);
            i8++;
            if (((InterfaceC2739n) obj).mo4916a(sSLSocket)) {
                break;
            }
        }
        InterfaceC2739n interfaceC2739n = (InterfaceC2739n) obj;
        if (interfaceC2739n != null) {
            interfaceC2739n.mo4919d(sSLSocket, str, list);
        }
    }

    @Override // p085J7.C1967n
    /* renamed from: e */
    public final void mo4037e(Socket socket, InetSocketAddress inetSocketAddress, int i8) {
        AbstractC5444k.m9028h(inetSocketAddress, "address");
        try {
            socket.connect(inetSocketAddress, i8);
        } catch (ClassCastException e3) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e3;
            }
            throw new IOException("Exception in connect", e3);
        }
    }

    @Override // p085J7.C1967n
    /* renamed from: f */
    public final String mo4033f(SSLSocket sSLSocket) {
        Object obj;
        ArrayList arrayList = this.f7064c;
        int size = arrayList.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i8);
            i8++;
            if (((InterfaceC2739n) obj).mo4916a(sSLSocket)) {
                break;
            }
        }
        InterfaceC2739n interfaceC2739n = (InterfaceC2739n) obj;
        if (interfaceC2739n != null) {
            return interfaceC2739n.mo4917b(sSLSocket);
        }
        return null;
    }

    @Override // p085J7.C1967n
    /* renamed from: g */
    public final Object mo4038g() {
        C2734i c2734i = this.f7065d;
        c2734i.getClass();
        Method method = c2734i.f9721a;
        if (method != null) {
            try {
                Object invoke = method.invoke(null, null);
                Method method2 = c2734i.f9722b;
                AbstractC5444k.m9025e(method2);
                method2.invoke(invoke, "response.body().close()");
                return invoke;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    @Override // p085J7.C1967n
    /* renamed from: h */
    public final boolean mo4034h(String str) {
        NetworkSecurityPolicy networkSecurityPolicy;
        boolean isCleartextTrafficPermitted;
        NetworkSecurityPolicy networkSecurityPolicy2;
        boolean isCleartextTrafficPermitted2;
        AbstractC5444k.m9028h(str, "hostname");
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 24) {
            networkSecurityPolicy2 = NetworkSecurityPolicy.getInstance();
            isCleartextTrafficPermitted2 = networkSecurityPolicy2.isCleartextTrafficPermitted(str);
            return isCleartextTrafficPermitted2;
        }
        if (i8 < 23) {
            return true;
        }
        networkSecurityPolicy = NetworkSecurityPolicy.getInstance();
        isCleartextTrafficPermitted = networkSecurityPolicy.isCleartextTrafficPermitted();
        return isCleartextTrafficPermitted;
    }

    @Override // p085J7.C1967n
    /* renamed from: k */
    public final void mo4039k(Object obj, String str) {
        AbstractC5444k.m9028h(str, "message");
        C2734i c2734i = this.f7065d;
        c2734i.getClass();
        if (obj != null) {
            try {
                Method method = c2734i.f9723c;
                AbstractC5444k.m9025e(method);
                method.invoke(obj, null);
                return;
            } catch (Exception unused) {
            }
        }
        C1967n.m4132j(this, str, 4);
    }
}
