package p245c2;

import android.net.Uri;
import android.os.SystemClock;
import com.google.android.gms.internal.cast.AbstractC6581D;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.chromium.net.CronetEngine;
import org.chromium.net.UrlRequest;
import org.chromium.net.UrlResponseInfo;
import p129P.AbstractC3489c;
import p172U1.AbstractC4663N;
import p199X1.AbstractC5617G;
import p199X1.C5612B;
import p199X1.C5625h;
import p225a2.AbstractC5866A;
import p225a2.AbstractC5879c;
import p225a2.C5886j;
import p225a2.C5889m;
import p225a2.C5897u;
import p225a2.C5899w;
import p225a2.C5901y;
import p225a2.InterfaceC5902z;
import p247c4.C6494c;
import p367q.ExecutorC10653a;

/* renamed from: c2.f */
/* loaded from: classes3.dex */
public final class C6469f extends AbstractC5879c implements InterfaceC5902z {

    /* renamed from: A */
    public boolean f26021A;

    /* renamed from: B */
    public long f26022B;

    /* renamed from: C */
    public UrlRequest f26023C;

    /* renamed from: D */
    public C6468e f26024D;

    /* renamed from: E */
    public C5889m f26025E;

    /* renamed from: F */
    public ByteBuffer f26026F;

    /* renamed from: G */
    public UrlResponseInfo f26027G;

    /* renamed from: H */
    public IOException f26028H;

    /* renamed from: I */
    public boolean f26029I;

    /* renamed from: J */
    public volatile long f26030J;

    /* renamed from: q */
    public final CronetEngine f26031q;

    /* renamed from: r */
    public final ExecutorC10653a f26032r;

    /* renamed from: s */
    public final int f26033s;

    /* renamed from: t */
    public final int f26034t;

    /* renamed from: u */
    public final int f26035u;

    /* renamed from: v */
    public final C6494c f26036v;

    /* renamed from: w */
    public final C6494c f26037w;

    /* renamed from: x */
    public final C5625h f26038x;

    /* renamed from: y */
    public final C5612B f26039y;

    /* renamed from: z */
    public final int f26040z;

    static {
        AbstractC4663N.m7716a("media3.datasource.cronet");
    }

    public C6469f(CronetEngine cronetEngine, ExecutorC10653a executorC10653a, int i8, int i9, int i10, C6494c c6494c, int i11) {
        super(true);
        this.f26031q = cronetEngine;
        this.f26032r = executorC10653a;
        this.f26033s = i8;
        this.f26034t = i9;
        this.f26035u = i10;
        this.f26036v = c6494c;
        this.f26039y = C5612B.f22435a;
        this.f26040z = i11;
        this.f26037w = new C6494c();
        this.f26038x = new C5625h();
    }

    /* renamed from: f */
    public static String m11207f(String str, Map map) {
        List list = (List) map.get(str);
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (String) list.get(0);
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: D */
    public final Uri mo342D() {
        UrlResponseInfo urlResponseInfo = this.f26027G;
        if (urlResponseInfo != null) {
            return Uri.parse(urlResponseInfo.getUrl());
        }
        C5889m c5889m = this.f26025E;
        if (c5889m != null) {
            return c5889m.f23179a;
        }
        return null;
    }

    @Override // p172U1.InterfaceC4691i
    /* renamed from: N */
    public final int mo343N(byte[] bArr, int i8, int i9) {
        AbstractC3489c.m6426F(this.f26021A);
        if (i9 == 0) {
            return 0;
        }
        if (this.f26022B == 0) {
            return -1;
        }
        ByteBuffer m11209g = m11209g();
        if (!m11209g.hasRemaining()) {
            this.f26038x.m9375e();
            m11209g.clear();
            C5889m c5889m = this.f26025E;
            String str = AbstractC5617G.f22445a;
            m11210i(m11209g, c5889m);
            if (this.f26029I) {
                this.f26022B = 0L;
                return -1;
            }
            m11209g.flip();
            AbstractC3489c.m6426F(m11209g.hasRemaining());
        }
        long j8 = this.f26022B;
        if (j8 == -1) {
            j8 = Long.MAX_VALUE;
        }
        long[] jArr = {j8, m11209g.remaining(), i9};
        long j9 = jArr[0];
        for (int i10 = 1; i10 < 3; i10++) {
            long j10 = jArr[i10];
            if (j10 < j9) {
                j9 = j10;
            }
        }
        int i11 = (int) j9;
        m11209g.get(bArr, i8, i11);
        long j11 = this.f26022B;
        if (j11 != -1) {
            this.f26022B = j11 - i11;
        }
        m9742a(i11);
        return i11;
    }

    @Override // p225a2.InterfaceC5884h
    public final synchronized void close() {
        try {
            UrlRequest urlRequest = this.f26023C;
            if (urlRequest != null) {
                urlRequest.cancel();
                this.f26023C = null;
            }
            C6468e c6468e = this.f26024D;
            if (c6468e != null) {
                c6468e.f26019a = true;
                this.f26024D = null;
            }
            ByteBuffer byteBuffer = this.f26026F;
            if (byteBuffer != null) {
                byteBuffer.limit(0);
            }
            this.f26025E = null;
            this.f26027G = null;
            this.f26028H = null;
            this.f26029I = false;
            if (this.f26021A) {
                this.f26021A = false;
                m9743b();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* renamed from: e */
    public final void m11208e(C5889m c5889m) {
        this.f26024D = new C6468e(this);
        String uri = c5889m.f23179a.toString();
        C6468e c6468e = this.f26024D;
        CronetEngine cronetEngine = this.f26031q;
        ExecutorC10653a executorC10653a = this.f26032r;
        UrlRequest.Builder allowDirectExecutor = cronetEngine.newUrlRequestBuilder(uri, c6468e, executorC10653a).setPriority(this.f26033s).allowDirectExecutor();
        HashMap hashMap = new HashMap();
        C6494c c6494c = this.f26036v;
        if (c6494c != null) {
            hashMap.putAll(c6494c.m11328r());
        }
        hashMap.putAll(this.f26037w.m11328r());
        hashMap.putAll(c5889m.f23183e);
        for (Map.Entry entry : hashMap.entrySet()) {
            allowDirectExecutor.addHeader((String) entry.getKey(), (String) entry.getValue());
        }
        byte[] bArr = c5889m.f23182d;
        if (bArr != null && !hashMap.containsKey("Content-Type")) {
            throw new C6467d("HTTP request with non-empty body must set Content-Type", c5889m, 1004);
        }
        String m9738a = AbstractC5866A.m9738a(c5889m.f23184f, c5889m.f23185g);
        if (m9738a != null) {
            allowDirectExecutor.addHeader("Range", m9738a);
        }
        allowDirectExecutor.setHttpMethod(C5889m.m9749b(c5889m.f23181c));
        if (bArr != null) {
            allowDirectExecutor.setUploadDataProvider(new C6464a(bArr), executorC10653a);
        }
        this.f26023C = allowDirectExecutor.build();
    }

    /* renamed from: g */
    public final ByteBuffer m11209g() {
        if (this.f26026F == null) {
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(this.f26040z);
            this.f26026F = allocateDirect;
            allocateDirect.limit(0);
        }
        return this.f26026F;
    }

    /* renamed from: i */
    public final void m11210i(ByteBuffer byteBuffer, C5889m c5889m) {
        UrlRequest urlRequest = this.f26023C;
        String str = AbstractC5617G.f22445a;
        urlRequest.read(byteBuffer);
        try {
        } catch (InterruptedException unused) {
            if (byteBuffer == this.f26026F) {
                this.f26026F = null;
            }
            Thread.currentThread().interrupt();
            this.f26028H = new InterruptedIOException();
        } catch (SocketTimeoutException e3) {
            if (byteBuffer == this.f26026F) {
                this.f26026F = null;
            }
            this.f26028H = new C5899w(e3, c5889m, 2002, 2);
        }
        if (!this.f26038x.m9372b(this.f26035u)) {
            throw new SocketTimeoutException();
        }
        IOException iOException = this.f26028H;
        if (iOException != null) {
            if (!(iOException instanceof C5899w)) {
                throw C5899w.m9768a(iOException, c5889m, 2);
            }
            throw ((C5899w) iOException);
        }
    }

    /* renamed from: j */
    public final byte[] m11211j() {
        byte[] bArr = AbstractC5617G.f22446b;
        ByteBuffer m11209g = m11209g();
        while (!this.f26029I) {
            this.f26038x.m9375e();
            m11209g.clear();
            m11210i(m11209g, this.f26025E);
            m11209g.flip();
            if (m11209g.remaining() > 0) {
                int length = bArr.length;
                bArr = Arrays.copyOf(bArr, m11209g.remaining() + bArr.length);
                m11209g.get(bArr, length, m11209g.remaining());
            }
        }
        return bArr;
    }

    @Override // p225a2.AbstractC5879c, p225a2.InterfaceC5884h
    /* renamed from: r */
    public final Map mo344r() {
        UrlResponseInfo urlResponseInfo = this.f26027G;
        return urlResponseInfo == null ? Collections.EMPTY_MAP : urlResponseInfo.getAllHeaders();
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ba, code lost:
    
        if (r3 != 0) goto L32;
     */
    @Override // p225a2.InterfaceC5884h
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long mo346w(C5889m c5889m) {
        byte[] bArr;
        long j8;
        long j9;
        boolean z8;
        c5889m.getClass();
        AbstractC3489c.m6426F(!this.f26021A);
        this.f26038x.m9375e();
        this.f26039y.getClass();
        this.f26030J = SystemClock.elapsedRealtime() + this.f26034t;
        this.f26025E = c5889m;
        try {
            m11208e(c5889m);
            UrlRequest urlRequest = this.f26023C;
            urlRequest.start();
            m9744c();
            try {
                this.f26039y.getClass();
                boolean z9 = false;
                for (long elapsedRealtime = SystemClock.elapsedRealtime(); !z9 && elapsedRealtime < this.f26030J; elapsedRealtime = SystemClock.elapsedRealtime()) {
                    z9 = this.f26038x.m9372b((this.f26030J - elapsedRealtime) + 5);
                    this.f26039y.getClass();
                }
                IOException iOException = this.f26028H;
                if (iOException != null) {
                    String message = iOException.getMessage();
                    if (message != null && AbstractC6581D.m11801z(message).contains("err_cleartext_not_permitted")) {
                        throw new C5897u(iOException, c5889m);
                    }
                    C5625h c5625h = new C5625h();
                    urlRequest.getStatus(new C6465b(new int[1], c5625h));
                    c5625h.m9371a();
                    throw new C6467d(iOException, c5889m, 2001, 1);
                }
                if (!z9) {
                    SocketTimeoutException socketTimeoutException = new SocketTimeoutException();
                    C5625h c5625h2 = new C5625h();
                    urlRequest.getStatus(new C6465b(new int[1], c5625h2));
                    c5625h2.m9371a();
                    throw new C6467d(socketTimeoutException, c5889m, 2002, 1);
                }
                UrlResponseInfo urlResponseInfo = this.f26027G;
                urlResponseInfo.getClass();
                int httpStatusCode = urlResponseInfo.getHttpStatusCode();
                Map<String, List<String>> allHeaders = urlResponseInfo.getAllHeaders();
                if (httpStatusCode < 200 || httpStatusCode > 299) {
                    if (httpStatusCode == 416) {
                        if (c5889m.f23184f == AbstractC5866A.m9741d(m11207f("Content-Range", allHeaders))) {
                            this.f26021A = true;
                            m9745d(c5889m);
                            long j10 = c5889m.f23185g;
                            if (j10 != -1) {
                                return j10;
                            }
                            return 0L;
                        }
                    }
                    try {
                        bArr = m11211j();
                    } catch (IOException unused) {
                        bArr = AbstractC5617G.f22446b;
                    }
                    byte[] bArr2 = bArr;
                    C5886j c5886j = httpStatusCode == 416 ? new C5886j(2008) : null;
                    urlResponseInfo.getHttpStatusText();
                    throw new C5901y(httpStatusCode, c5886j, allHeaders, c5889m, bArr2);
                }
                if (httpStatusCode == 200) {
                    j8 = c5889m.f23184f;
                }
                j8 = 0;
                Iterator<Map.Entry<String, String>> it = urlResponseInfo.getAllHeadersAsList().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        j9 = -1;
                        z8 = false;
                        break;
                    }
                    Map.Entry<String, String> next = it.next();
                    j9 = -1;
                    if (next.getKey().equalsIgnoreCase("Content-Encoding")) {
                        z8 = !next.getValue().equalsIgnoreCase("identity");
                        break;
                    }
                }
                if (z8) {
                    this.f26022B = c5889m.f23185g;
                } else {
                    long j11 = c5889m.f23185g;
                    if (j11 != j9) {
                        this.f26022B = j11;
                    } else {
                        long m9739b = AbstractC5866A.m9739b(m11207f("Content-Length", allHeaders), m11207f("Content-Range", allHeaders));
                        this.f26022B = m9739b != j9 ? m9739b - j8 : j9;
                    }
                }
                this.f26021A = true;
                m9745d(c5889m);
                if (j8 != 0) {
                    ByteBuffer m11209g = m11209g();
                    while (j8 > 0) {
                        try {
                            this.f26038x.m9375e();
                            m11209g.clear();
                            m11210i(m11209g, c5889m);
                            if (Thread.currentThread().isInterrupted()) {
                                throw new InterruptedIOException();
                            }
                            if (this.f26029I) {
                                throw new C6467d(c5889m, 2008);
                            }
                            m11209g.flip();
                            AbstractC3489c.m6426F(m11209g.hasRemaining());
                            int min = (int) Math.min(m11209g.remaining(), j8);
                            m11209g.position(m11209g.position() + min);
                            j8 -= min;
                        } catch (IOException e3) {
                            if (e3 instanceof C5899w) {
                                throw ((C5899w) e3);
                            }
                            throw new C6467d(e3, c5889m, e3 instanceof SocketTimeoutException ? 2002 : 2001, 1);
                        }
                    }
                }
                return this.f26022B;
            } catch (InterruptedException unused2) {
                Thread.currentThread().interrupt();
                throw new C6467d(new InterruptedIOException(), c5889m, 1004, 1);
            }
        } catch (IOException e8) {
            if (e8 instanceof C5899w) {
                throw ((C5899w) e8);
            }
            throw new C6467d(e8, c5889m, 2000, 1);
        }
    }
}
