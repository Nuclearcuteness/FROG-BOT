package p109M4;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.webkit.WebView;
import android.webkit.WebViewRenderProcess;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Map;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1147p;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p266e7.AbstractC7049p;

/* renamed from: M4.C0 */
/* loaded from: classes.dex */
public abstract class AbstractC3007C0 {

    /* renamed from: a */
    public static final IdentityHashMap f10842a = new IdentityHashMap();

    /* renamed from: b */
    public static long f10843b;

    /* renamed from: a */
    public static void m5299a(WebView webView, String str) {
        int size;
        IdentityHashMap identityHashMap = f10842a;
        synchronized (identityHashMap) {
            identityHashMap.put(webView, str);
            size = identityHashMap.size();
        }
        C3057n0.m5402f(C3057n0.f11008a, "webview", "webview.registered", AbstractC1125G.m2226e0(new C0911j("owner", str), new C0911j("activeViews", Integer.valueOf(size))), 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0060 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0081  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m5300b(WebView webView, String str) {
        int size;
        boolean z8;
        Object m7903z;
        boolean booleanValue;
        WebViewRenderProcess webViewRenderProcess;
        boolean z9;
        boolean terminate;
        AbstractC5444k.m9028h(webView, "view");
        Context applicationContext = webView.getContext().getApplicationContext();
        IdentityHashMap identityHashMap = f10842a;
        synchronized (identityHashMap) {
            identityHashMap.remove(webView);
            size = identityHashMap.size();
        }
        if (Build.VERSION.SDK_INT >= 29 && size == 0) {
            AbstractC5444k.m9025e(applicationContext);
            Object systemService = applicationContext.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            boolean m9564E = AbstractC5779a.m9564E(applicationContext);
            boolean z10 = activityManager != null && activityManager.isLowRamDevice();
            Integer valueOf = activityManager != null ? Integer.valueOf(activityManager.getMemoryClass()) : null;
            if (m9564E && (z10 || (valueOf != null && valueOf.intValue() <= 256))) {
                z8 = true;
                if (z8) {
                    booleanValue = false;
                } else {
                    try {
                        webViewRenderProcess = webView.getWebViewRenderProcess();
                    } catch (Throwable th) {
                        m7903z = AbstractC4759u.m7903z(th);
                    }
                    if (webViewRenderProcess != null) {
                        terminate = webViewRenderProcess.terminate();
                        if (terminate) {
                            z9 = true;
                            m7903z = Boolean.valueOf(z9);
                            Object obj = Boolean.FALSE;
                            if (m7903z instanceof C0913l) {
                                m7903z = obj;
                            }
                            booleanValue = ((Boolean) m7903z).booleanValue();
                        }
                    }
                    z9 = false;
                    m7903z = Boolean.valueOf(z9);
                    Object obj2 = Boolean.FALSE;
                    if (m7903z instanceof C0913l) {
                    }
                    booleanValue = ((Boolean) m7903z).booleanValue();
                }
                if (z8) {
                    synchronized (f10842a) {
                        f10843b++;
                    }
                }
                C3057n0.m5402f(C3057n0.f11008a, "webview", "webview.released", AbstractC1125G.m2226e0(new C0911j("owner", str), new C0911j("activeViews", Integer.valueOf(size)), new C0911j("terminationRequested", Boolean.valueOf(z8)), new C0911j("rendererAcceptedTermination", Boolean.valueOf(booleanValue))), 8);
            }
        }
        z8 = false;
        if (z8) {
        }
        if (z8) {
        }
        C3057n0.m5402f(C3057n0.f11008a, "webview", "webview.released", AbstractC1125G.m2226e0(new C0911j("owner", str), new C0911j("activeViews", Integer.valueOf(size)), new C0911j("terminationRequested", Boolean.valueOf(z8)), new C0911j("rendererAcceptedTermination", Boolean.valueOf(booleanValue))), 8);
    }

    /* renamed from: c */
    public static Map m5301c() {
        Map m2226e0;
        IdentityHashMap identityHashMap = f10842a;
        synchronized (identityHashMap) {
            try {
                C0911j c0911j = new C0911j("trackedWebViewCount", String.valueOf(identityHashMap.size()));
                Collection values = identityHashMap.values();
                AbstractC5444k.m9027g(values, "<get-values>(...)");
                String m2306R0 = AbstractC1147p.m2306R0(AbstractC1147p.m2323i1(values), "/", null, null, 0, null, null, 62);
                if (AbstractC7049p.m12354c1(m2306R0)) {
                    m2306R0 = "none";
                }
                m2226e0 = AbstractC1125G.m2226e0(c0911j, new C0911j("trackedWebViewOwners", m2306R0), new C0911j("webViewRendererTerminationRequests", String.valueOf(f10843b)));
            } catch (Throwable th) {
                throw th;
            }
        }
        return m2226e0;
    }
}
