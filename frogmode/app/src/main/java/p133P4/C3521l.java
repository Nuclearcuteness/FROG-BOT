package p133P4;

import android.webkit.WebChromeClient;
import android.webkit.WebView;
import java.util.concurrent.atomic.AtomicBoolean;
import p188W.InterfaceC5122Z;

/* renamed from: P4.l */
/* loaded from: classes3.dex */
public final class C3521l extends WebChromeClient {

    /* renamed from: a */
    public final /* synthetic */ AtomicBoolean f12796a;

    /* renamed from: b */
    public final /* synthetic */ String f12797b;

    /* renamed from: c */
    public final /* synthetic */ String f12798c;

    /* renamed from: d */
    public final /* synthetic */ InterfaceC5122Z f12799d;

    public C3521l(AtomicBoolean atomicBoolean, String str, String str2, InterfaceC5122Z interfaceC5122Z) {
        this.f12796a = atomicBoolean;
        this.f12797b = str;
        this.f12798c = str2;
        this.f12799d = interfaceC5122Z;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(WebView webView, int i8) {
        super.onProgressChanged(webView, i8);
        if (i8 >= 90) {
            AbstractC3524o.m6508d(this.f12796a, this.f12797b, this.f12798c, this.f12799d, "progress");
        }
    }
}
