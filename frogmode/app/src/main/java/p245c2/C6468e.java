package p245c2;

import java.net.CookieHandler;
import java.net.URI;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.chromium.net.CronetException;
import org.chromium.net.NetworkException;
import org.chromium.net.UrlRequest;
import org.chromium.net.UrlResponseInfo;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p225a2.AbstractC5866A;
import p225a2.C5889m;
import p225a2.C5901y;

/* renamed from: c2.e */
/* loaded from: classes3.dex */
public final class C6468e extends UrlRequest.Callback {

    /* renamed from: a */
    public volatile boolean f26019a = false;

    /* renamed from: b */
    public final /* synthetic */ C6469f f26020b;

    public C6468e(C6469f c6469f) {
        this.f26020b = c6469f;
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final synchronized void onFailed(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, CronetException cronetException) {
        try {
            if (this.f26019a) {
                return;
            }
            if ((cronetException instanceof NetworkException) && ((NetworkException) cronetException).getErrorCode() == 1) {
                this.f26020b.f26028H = new UnknownHostException();
            } else {
                this.f26020b.f26028H = cronetException;
            }
            this.f26020b.f26038x.m9377g();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final synchronized void onReadCompleted(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, ByteBuffer byteBuffer) {
        if (this.f26019a) {
            return;
        }
        this.f26020b.f26038x.m9377g();
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final synchronized void onRedirectReceived(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo, String str) {
        if (this.f26019a) {
            return;
        }
        this.f26020b.f26023C.getClass();
        this.f26020b.f26024D.getClass();
        C5889m c5889m = this.f26020b.f26025E;
        c5889m.getClass();
        int httpStatusCode = urlResponseInfo.getHttpStatusCode();
        if (c5889m.f23181c == 2 && (httpStatusCode == 307 || httpStatusCode == 308)) {
            C6469f c6469f = this.f26020b;
            urlResponseInfo.getHttpStatusText();
            c6469f.f26028H = new C5901y(httpStatusCode, null, urlResponseInfo.getAllHeaders(), c5889m, AbstractC5617G.f22446b);
            this.f26020b.f26038x.m9377g();
            return;
        }
        this.f26020b.getClass();
        CookieHandler cookieHandler = CookieHandler.getDefault();
        if (cookieHandler == null) {
            this.f26020b.getClass();
        }
        String url = urlResponseInfo.getUrl();
        Map<String, List<String>> allHeaders = urlResponseInfo.getAllHeaders();
        Pattern pattern = AbstractC5866A.f23111a;
        if (cookieHandler != null) {
            try {
                cookieHandler.put(new URI(url), allHeaders);
            } catch (Exception e3) {
                AbstractC5622e.m9365l("HttpUtil", "Failed to store cookies in CookieHandler", e3);
            }
        }
        AbstractC5866A.m9740c(url, allHeaders, cookieHandler);
        this.f26020b.getClass();
        urlRequest.followRedirect();
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final synchronized void onResponseStarted(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
        if (this.f26019a) {
            return;
        }
        String url = urlResponseInfo.getUrl();
        Map<String, List<String>> allHeaders = urlResponseInfo.getAllHeaders();
        CookieHandler cookieHandler = CookieHandler.getDefault();
        Pattern pattern = AbstractC5866A.f23111a;
        if (cookieHandler != null) {
            try {
                cookieHandler.put(new URI(url), allHeaders);
            } catch (Exception e3) {
                AbstractC5622e.m9365l("HttpUtil", "Failed to store cookies in CookieHandler", e3);
            }
        }
        C6469f c6469f = this.f26020b;
        c6469f.f26027G = urlResponseInfo;
        c6469f.f26038x.m9377g();
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public final synchronized void onSucceeded(UrlRequest urlRequest, UrlResponseInfo urlResponseInfo) {
        if (this.f26019a) {
            return;
        }
        C6469f c6469f = this.f26020b;
        c6469f.f26029I = true;
        c6469f.f26038x.m9377g();
    }
}
