package p085J7;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import p002A1.C0027a;
import p050F6.AbstractC1145n;
import p094K7.C2726a;
import p094K7.C2727b;
import p094K7.C2731f;
import p094K7.C2733h;
import p094K7.C2736k;
import p094K7.C2738m;
import p094K7.InterfaceC2739n;
import p120N7.C3209a;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;

/* renamed from: J7.a */
/* loaded from: classes.dex */
public final class C1954a extends C1967n {

    /* renamed from: d */
    public static final boolean f7059d;

    /* renamed from: c */
    public final ArrayList f7060c;

    static {
        f7059d = C0027a.m29k() && Build.VERSION.SDK_INT >= 29;
    }

    public C1954a() {
        int i8 = 0;
        ArrayList m2276j0 = AbstractC1145n.m2276j0(new InterfaceC2739n[]{(!C0027a.m29k() || Build.VERSION.SDK_INT < 29) ? null : new C2726a(), new C2738m(C2731f.f9714f), new C2738m(C2736k.f9724a), new C2738m(C2733h.f9720a)});
        ArrayList arrayList = new ArrayList();
        int size = m2276j0.size();
        while (i8 < size) {
            Object obj = m2276j0.get(i8);
            i8++;
            if (((InterfaceC2739n) obj).mo4918c()) {
                arrayList.add(obj);
            }
        }
        this.f7060c = arrayList;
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
    /* renamed from: d */
    public final void mo4032d(SSLSocket sSLSocket, String str, List list) {
        Object obj;
        AbstractC5444k.m9028h(list, "protocols");
        ArrayList arrayList = this.f7060c;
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
    /* renamed from: f */
    public final String mo4033f(SSLSocket sSLSocket) {
        Object obj;
        ArrayList arrayList = this.f7060c;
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
    /* renamed from: h */
    public final boolean mo4034h(String str) {
        NetworkSecurityPolicy networkSecurityPolicy;
        boolean isCleartextTrafficPermitted;
        AbstractC5444k.m9028h(str, "hostname");
        networkSecurityPolicy = NetworkSecurityPolicy.getInstance();
        isCleartextTrafficPermitted = networkSecurityPolicy.isCleartextTrafficPermitted(str);
        return isCleartextTrafficPermitted;
    }
}
