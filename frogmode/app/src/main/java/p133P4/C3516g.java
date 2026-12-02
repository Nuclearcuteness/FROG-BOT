package p133P4;

import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import java.util.Locale;
import p005A4.C0163k;
import p041E6.C0913l;
import p050F6.AbstractC1130L;
import p055G2.RunnableC1237v;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11847d;
import p423w7.AbstractC11858o;
import p423w7.C11869z;

/* renamed from: P4.g */
/* loaded from: classes3.dex */
public final class C3516g {

    /* renamed from: a */
    public final WebView f12781a;

    /* renamed from: b */
    public final C0163k f12782b;

    public C3516g(WebView webView, C0163k c0163k) {
        this.f12781a = webView;
        this.f12782b = c0163k;
    }

    @JavascriptInterface
    public final void onResult(String str) {
        Object m7903z;
        String m19048e;
        String m19048e2;
        AbstractC5444k.m9028h(str, "raw");
        int length = str.length();
        if (1 > length || length >= 8193) {
            return;
        }
        try {
            Object m19040d = AbstractC11847d.f50142d.m19040d(str);
            m7903z = m19040d instanceof C11869z ? (C11869z) m19040d : null;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        C11869z c11869z = (C11869z) m7903z;
        if (c11869z == null) {
            return;
        }
        Object obj = c11869z.get("token");
        AbstractC11841E abstractC11841E = obj instanceof AbstractC11841E ? (AbstractC11841E) obj : null;
        if (abstractC11841E == null || (m19048e = AbstractC11858o.m19048e(abstractC11841E)) == null) {
            return;
        }
        if (AbstractC7049p.m12354c1(m19048e)) {
            m19048e = null;
        }
        if (m19048e == null) {
            return;
        }
        Object obj2 = c11869z.get("provider");
        AbstractC11841E abstractC11841E2 = obj2 instanceof AbstractC11841E ? (AbstractC11841E) obj2 : null;
        if (abstractC11841E2 == null || (m19048e2 = AbstractC11858o.m19048e(abstractC11841E2)) == null) {
            return;
        }
        String lowerCase = m19048e2.toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        if (AbstractC1130L.m2244W("turnstile", "turnstile1", "google").contains(lowerCase)) {
            this.f12781a.post(new RunnableC1237v(this, m19048e, lowerCase, 5));
        }
    }
}
