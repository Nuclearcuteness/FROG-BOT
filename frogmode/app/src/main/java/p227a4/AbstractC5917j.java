package p227a4;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import p166T3.C4521v;
import p195W6.AbstractC5444k;
import p210Y3.C5751h;

/* renamed from: a4.j */
/* loaded from: classes.dex */
public abstract class AbstractC5917j {

    /* renamed from: a */
    public static final String f23370a;

    static {
        String m7576g = C4521v.m7576g("NetworkStateTracker");
        AbstractC5444k.m9027g(m7576g, "tagWithPrefix(\"NetworkStateTracker\")");
        f23370a = m7576g;
    }

    /* renamed from: a */
    public static final C5751h m9792a(ConnectivityManager connectivityManager) {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        boolean hasCapability;
        AbstractC5444k.m9028h(connectivityManager, "<this>");
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        boolean z8 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                activeNetwork = connectivityManager.getActiveNetwork();
                networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
            } catch (SecurityException e3) {
                C4521v.m7575e().m7580d(f23370a, "Unable to validate active network", e3);
            }
            if (networkCapabilities != null) {
                hasCapability = networkCapabilities.hasCapability(16);
                return new C5751h(z8, hasCapability, connectivityManager.isActiveNetworkMetered(), activeNetworkInfo == null && !activeNetworkInfo.isRoaming());
            }
        }
        hasCapability = false;
        return new C5751h(z8, hasCapability, connectivityManager.isActiveNetworkMetered(), activeNetworkInfo == null && !activeNetworkInfo.isRoaming());
    }
}
