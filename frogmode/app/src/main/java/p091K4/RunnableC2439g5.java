package p091K4;

import android.os.SystemClock;
import android.webkit.WebView;
import java.util.HashMap;
import p109M4.C3057n0;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;

/* renamed from: K4.g5 */
/* loaded from: classes3.dex */
public final class RunnableC2439g5 implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ String f8838m;

    /* renamed from: n */
    public final /* synthetic */ String f8839n;

    /* renamed from: o */
    public final /* synthetic */ String f8840o;

    /* renamed from: p */
    public final /* synthetic */ long f8841p;

    public RunnableC2439g5(long j8, String str, String str2, String str3) {
        this.f8838m = str;
        this.f8839n = str2;
        this.f8840o = str3;
        this.f8841p = j8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (AbstractC5444k.m9023c(C2481j5.f8978i, this.f8838m) && C2481j5.f8976g.containsKey(this.f8838m)) {
            WebView webView = C2481j5.f8977h;
            if (webView == null) {
                if (SystemClock.elapsedRealtime() >= this.f8841p) {
                    C2481j5.m4706c(this.f8838m, null, "not_attached_timeout", null);
                    return;
                } else {
                    C2481j5.f8973d.postDelayed(this, 50L);
                    return;
                }
            }
            C3057n0 c3057n0 = C3057n0.f11008a;
            C2481j5 c2481j5 = C2481j5.f8970a;
            c3057n0.m5415e("FlixcloudBridge load host=".concat(C2481j5.m4707d(this.f8839n)));
            webView.stopLoading();
            String str = this.f8839n;
            String str2 = this.f8840o;
            HashMap hashMap = new HashMap(2);
            if (str2 != null) {
                String str3 = AbstractC7049p.m12354c1(str2) ? null : str2;
                if (str3 != null) {
                    hashMap.put("Referer", str3);
                }
            }
            webView.loadUrl(str, hashMap);
        }
    }
}
