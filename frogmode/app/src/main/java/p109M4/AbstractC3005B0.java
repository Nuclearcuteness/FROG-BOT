package p109M4;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.provider.Settings;
import java.util.Iterator;
import java.util.List;
import p041E6.C0913l;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p059G6.C1326d;
import p174U3.AbstractC4759u;

/* renamed from: M4.B0 */
/* loaded from: classes.dex */
public abstract class AbstractC3005B0 {

    /* renamed from: a */
    public static final List f10840a = AbstractC1148q.m2345h0("com.amazon.webview", "com.google.android.webview", "com.android.webview", "com.google.android.webview.beta", "com.google.android.webview.dev", "com.google.android.webview.canary");

    /* JADX WARN: Code restructure failed: missing block: B:58:0x0020, code lost:
    
        if (p266e7.AbstractC7049p.m12354c1(r1) == false) goto L17;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C3003A0 m5298a(Context context) {
        Object m7903z;
        String str;
        PackageInfo packageInfo;
        String str2;
        Object m7903z2;
        ApplicationInfo applicationInfo;
        if (context != null) {
            try {
                m7903z = Settings.Global.getString(context.getContentResolver(), "webview_provider");
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            if (m7903z instanceof C0913l) {
                m7903z = null;
            }
            str = (String) m7903z;
            if (str != null) {
            }
        }
        str = null;
        if (context != null) {
            C1326d m7859A = AbstractC4759u.m7859A();
            if (str != null) {
                m7859A.add(str);
            }
            m7859A.addAll(f10840a);
            Iterator it = AbstractC1147p.m2295G0(AbstractC4759u.m7898t(m7859A)).iterator();
            while (it.hasNext()) {
                try {
                    m7903z2 = context.getPackageManager().getPackageInfo((String) it.next(), 0);
                } catch (Throwable th2) {
                    m7903z2 = AbstractC4759u.m7903z(th2);
                }
                if (m7903z2 instanceof C0913l) {
                    m7903z2 = null;
                }
                packageInfo = (PackageInfo) m7903z2;
                if (packageInfo == null || ((applicationInfo = packageInfo.applicationInfo) != null && !applicationInfo.enabled)) {
                    packageInfo = null;
                }
                if (packageInfo != null) {
                    break;
                }
            }
        }
        packageInfo = null;
        if (packageInfo != null && (str2 = packageInfo.packageName) != null) {
            str = str2;
        }
        return new C3003A0(packageInfo != null ? Build.VERSION.SDK_INT >= 28 ? packageInfo.getLongVersionCode() : packageInfo.versionCode : 0L, str, packageInfo != null ? packageInfo.versionName : null);
    }
}
