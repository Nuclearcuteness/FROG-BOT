package p228a5;

import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import p175U4.C4785j;
import p195W6.AbstractC5444k;

/* renamed from: a5.Q0 */
/* loaded from: classes3.dex */
public final class C5953Q0 {

    /* renamed from: a */
    public final WebView f23566a;

    /* renamed from: b */
    public final C4785j f23567b;

    public C5953Q0(WebView webView, C4785j c4785j) {
        this.f23566a = webView;
        this.f23567b = c4785j;
    }

    @JavascriptInterface
    public final void onEditableFocused(String str, String str2, String str3, String str4, boolean z8) {
        AbstractC5444k.m9028h(str, "id");
        AbstractC5444k.m9028h(str2, "label");
        AbstractC5444k.m9028h(str3, "type");
        AbstractC5444k.m9028h(str4, "value");
        this.f23566a.post(new RunnableC5951P0(this, str3, z8, str, str2, str4));
    }
}
