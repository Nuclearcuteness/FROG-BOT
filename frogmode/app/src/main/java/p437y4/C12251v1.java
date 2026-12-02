package p437y4;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.RouteInfo;
import android.os.Build;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import com.anilili.MiruroApp;
import java.net.InetAddress;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p041E6.C0913l;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.C1157z;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p420w4.C11826u;

/* renamed from: y4.v1 */
/* loaded from: classes3.dex */
public final class C12251v1 {

    /* renamed from: a */
    public static final C12251v1 f51762a = new C12251v1();

    /* renamed from: b */
    public static volatile Context f51763b = null;

    /* renamed from: c */
    public static volatile String f51764c = "unknown";

    /* renamed from: d */
    public static volatile long f51765d;

    /* JADX WARN: Code restructure failed: missing block: B:76:0x00f2, code lost:
    
        if (r1 == null) goto L72;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m19467a() {
        Network activeNetwork;
        String str;
        String networkOperator;
        Context context = f51763b;
        if (context != null) {
            Object systemService = context.getSystemService("connectivity");
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            if (connectivityManager != null && Build.VERSION.SDK_INT >= 23) {
                activeNetwork = connectivityManager.getActiveNetwork();
                if (activeNetwork == null) {
                    return "offline";
                }
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
                if (networkCapabilities != null) {
                    LinkProperties linkProperties = connectivityManager.getLinkProperties(activeNetwork);
                    List<InetAddress> dnsServers = linkProperties != null ? linkProperties.getDnsServers() : null;
                    List<RouteInfo> list = C1157z.f3959m;
                    if (dnsServers == null) {
                        dnsServers = list;
                    }
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = dnsServers.iterator();
                    while (it.hasNext()) {
                        String hostAddress = ((InetAddress) it.next()).getHostAddress();
                        if (hostAddress != null) {
                            arrayList.add(hostAddress);
                        }
                    }
                    List m2323i1 = AbstractC1147p.m2323i1(arrayList);
                    List<RouteInfo> routes = linkProperties != null ? linkProperties.getRoutes() : null;
                    if (routes != null) {
                        list = routes;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : list) {
                        if (((RouteInfo) obj).isDefaultRoute()) {
                            arrayList2.add(obj);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList();
                    int size = arrayList2.size();
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj2 = arrayList2.get(i8);
                        i8++;
                        InetAddress gateway = ((RouteInfo) obj2).getGateway();
                        String hostAddress2 = gateway != null ? gateway.getHostAddress() : null;
                        if (hostAddress2 != null) {
                            arrayList3.add(hostAddress2);
                        }
                    }
                    List m2323i12 = AbstractC1147p.m2323i1(arrayList3);
                    if (networkCapabilities.hasTransport(4)) {
                        return AbstractC5147m.m8427F("vpn:", m19469c(m2323i1));
                    }
                    if (!networkCapabilities.hasTransport(0)) {
                        return networkCapabilities.hasTransport(1) ? AbstractC5147m.m8427F("wifi:", m19469c(AbstractC1147p.m2317c1(m2323i12, m2323i1))) : networkCapabilities.hasTransport(3) ? AbstractC5147m.m8427F("eth:", m19469c(AbstractC1147p.m2317c1(m2323i12, m2323i1))) : AbstractC5147m.m8427F("other:", m19469c(AbstractC1147p.m2317c1(m2323i12, m2323i1)));
                    }
                    Object systemService2 = context.getSystemService("phone");
                    TelephonyManager telephonyManager = systemService2 instanceof TelephonyManager ? (TelephonyManager) systemService2 : null;
                    if (telephonyManager != null && (networkOperator = telephonyManager.getNetworkOperator()) != null) {
                        str = AbstractC7049p.m12354c1(networkOperator) ? null : networkOperator;
                    }
                    str = "unknown";
                    return "cell:".concat(str);
                }
            }
        }
        return null;
    }

    /* renamed from: b */
    public static String m19468b() {
        Object m7903z;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - f51765d < 3000 && f51765d != 0) {
            return f51764c;
        }
        try {
            m7903z = m19467a();
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        String str = (String) m7903z;
        if (str == null) {
            str = "unknown";
        }
        f51764c = str;
        f51765d = elapsedRealtime;
        return str;
    }

    /* renamed from: c */
    public static String m19469c(List list) {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = AbstractC1147p.m2306R0(list, "|", null, null, 0, null, null, 62).getBytes(AbstractC7034a.f28352a);
        AbstractC5444k.m9027g(bytes, "getBytes(...)");
        byte[] digest = messageDigest.digest(bytes);
        AbstractC5444k.m9025e(digest);
        return AbstractC1147p.m2306R0(AbstractC1145n.m2285s0(4, digest), "", null, null, 0, null, new C11826u(18), 30);
    }

    /* renamed from: d */
    public static void m19470d(MiruroApp miruroApp) {
        f51763b = miruroApp.getApplicationContext();
    }
}
