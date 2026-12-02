package p396t3;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import java.util.List;
import p129P.AbstractC3489c;
import p172U1.AbstractC4663N;
import p199X1.AbstractC5617G;

/* renamed from: t3.y1 */
/* loaded from: classes3.dex */
public final class C11130y1 {

    /* renamed from: b */
    public static final String f47381b;

    /* renamed from: c */
    public static final String f47382c;

    /* renamed from: a */
    public final InterfaceC11127x1 f47383a;

    static {
        AbstractC4663N.m7716a("media3.session");
        String str = AbstractC5617G.f22445a;
        f47381b = Integer.toString(0, 36);
        f47382c = Integer.toString(1, 36);
    }

    public C11130y1(Context context, ComponentName componentName) {
        int i8;
        int i9;
        AbstractC3489c.m6424D(context, "context must not be null");
        PackageManager packageManager = context.getPackageManager();
        try {
            i8 = packageManager.getApplicationInfo(componentName.getPackageName(), 0).uid;
        } catch (PackageManager.NameNotFoundException unused) {
            i8 = -1;
        }
        if (m18394a(packageManager, "androidx.media3.session.MediaLibraryService", componentName)) {
            i9 = 2;
        } else if (m18394a(packageManager, "androidx.media3.session.MediaSessionService", componentName)) {
            i9 = 1;
        } else {
            if (!m18394a(packageManager, "android.media.browse.MediaBrowserService", componentName)) {
                throw new IllegalArgumentException("Failed to resolve SessionToken for " + componentName + ". Manifest doesn't declare one of either MediaSessionService, MediaLibraryService, MediaBrowserService or MediaBrowserServiceCompat. Use service's full name.");
            }
            i9 = 101;
        }
        if (i9 != 101) {
            this.f47383a = new C11133z1(i8, i9, 1000000, 0, componentName.getPackageName(), componentName.getClassName(), componentName, null, Bundle.EMPTY, null);
        } else {
            this.f47383a = new C11006A1(componentName, i8);
        }
    }

    /* renamed from: a */
    public static boolean m18394a(PackageManager packageManager, String str, ComponentName componentName) {
        ServiceInfo serviceInfo;
        Intent intent = new Intent(str);
        intent.setPackage(componentName.getPackageName());
        List<ResolveInfo> queryIntentServices = packageManager.queryIntentServices(intent, 128);
        if (queryIntentServices != null) {
            for (int i8 = 0; i8 < queryIntentServices.size(); i8++) {
                ResolveInfo resolveInfo = queryIntentServices.get(i8);
                if (resolveInfo != null && (serviceInfo = resolveInfo.serviceInfo) != null && TextUtils.equals(serviceInfo.name, componentName.getClassName())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: b */
    public final Bundle m18395b() {
        Bundle bundle = new Bundle();
        InterfaceC11127x1 interfaceC11127x1 = this.f47383a;
        boolean z8 = interfaceC11127x1 instanceof C11133z1;
        String str = f47381b;
        if (z8) {
            bundle.putInt(str, 0);
        } else {
            bundle.putInt(str, 1);
        }
        bundle.putBundle(f47382c, interfaceC11127x1.mo17988g());
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C11130y1) {
            return this.f47383a.equals(((C11130y1) obj).f47383a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f47383a.hashCode();
    }

    public final String toString() {
        return this.f47383a.toString();
    }

    public C11130y1(int i8, int i9, int i10, String str, InterfaceC11095n interfaceC11095n, Bundle bundle, MediaSession.Token token) {
        str.getClass();
        IBinder asBinder = interfaceC11095n.asBinder();
        bundle.getClass();
        this.f47383a = new C11133z1(i8, 0, i9, i10, str, "", null, asBinder, bundle, token);
    }
}
