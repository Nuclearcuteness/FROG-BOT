package p158S3;

import android.webkit.WebView;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;

/* renamed from: S3.e */
/* loaded from: classes3.dex */
public final class C4046e implements InterfaceC4054m {

    /* renamed from: m */
    public static final String[] f14824m = new String[0];

    @Override // p158S3.InterfaceC4054m
    public final WebViewProviderBoundaryInterface createWebView(WebView webView) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // p158S3.InterfaceC4054m
    /* renamed from: e */
    public final String[] mo1070e() {
        return f14824m;
    }

    @Override // p158S3.InterfaceC4054m
    public final StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }
}
