package p149R3;

import android.content.pm.PackageInfo;
import android.net.Uri;
import android.webkit.WebView;
import java.util.Set;
import java.util.WeakHashMap;
import org.chromium.support_lib_boundary.ScriptHandlerBoundaryInterface;
import p153R7.AbstractC4002a;
import p158S3.AbstractC4051j;
import p158S3.AbstractC4052k;
import p158S3.C4047f;
import p158S3.C4053l;

/* renamed from: R3.a */
/* loaded from: classes3.dex */
public abstract class AbstractC3753a {

    /* renamed from: a */
    public static final boolean f13566a;

    /* renamed from: b */
    public static final WeakHashMap f13567b;

    static {
        Uri.parse("*");
        Uri.parse("");
        f13566a = true;
        f13567b = new WeakHashMap();
    }

    /* renamed from: a */
    public static C4047f m6974a(WebView webView, String str, Set set) {
        if (!AbstractC4051j.f14830b.mo7213b()) {
            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
        }
        C4053l m6976c = m6976c(webView);
        return new C4047f((ScriptHandlerBoundaryInterface) AbstractC4002a.m7163e(ScriptHandlerBoundaryInterface.class, m6976c.f14834a.addDocumentStartJavaScript(str, (String[]) set.toArray(new String[0]))));
    }

    /* renamed from: b */
    public static PackageInfo m6975b() {
        return (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", null).invoke(null, null);
    }

    /* renamed from: c */
    public static C4053l m6976c(WebView webView) {
        if (!AbstractC4051j.f14832d.mo7213b() || !f13566a) {
            return new C4053l(AbstractC4052k.f14833a.createWebView(webView));
        }
        WeakHashMap weakHashMap = f13567b;
        C4053l c4053l = (C4053l) weakHashMap.get(webView);
        if (c4053l != null) {
            return c4053l;
        }
        C4053l c4053l2 = new C4053l(AbstractC4052k.f14833a.createWebView(webView));
        weakHashMap.put(webView, c4053l2);
        return c4053l2;
    }

    /* renamed from: d */
    public static void m6977d(WebView webView) {
        if (!AbstractC4051j.f14831c.mo7213b()) {
            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
        }
        m6976c(webView).f14834a.setAudioMuted(true);
    }
}
