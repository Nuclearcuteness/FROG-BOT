package p225a2;

import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import p188W.AbstractC5147m;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p247c4.C6494c;
import p301i6.C8364s0;
import p312j6.AbstractC8942b;
import p349o.AbstractC10303E;

/* renamed from: a2.r */
/* loaded from: classes3.dex */
public final class C5894r extends AbstractC5879c implements InterfaceC5902z {

    /* renamed from: A */
    public long f23205A;

    /* renamed from: B */
    public long f23206B;

    /* renamed from: q */
    public final boolean f23207q;

    /* renamed from: r */
    public final int f23208r;

    /* renamed from: s */
    public final int f23209s;

    /* renamed from: t */
    public final C6494c f23210t;

    /* renamed from: u */
    public final C6494c f23211u;

    /* renamed from: v */
    public C5889m f23212v;

    /* renamed from: w */
    public HttpURLConnection f23213w;

    /* renamed from: x */
    public InputStream f23214x;

    /* renamed from: y */
    public boolean f23215y;

    /* renamed from: z */
    public int f23216z;

    public C5894r(int i8, int i9, boolean z8, C6494c c6494c) {
        super(true);
        this.f23208r = i8;
        this.f23209s = i9;
        this.f23207q = z8;
        this.f23210t = c6494c;
        this.f23211u = new C6494c();
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: D */
    public final Uri mo342D() {
        HttpURLConnection httpURLConnection = this.f23213w;
        if (httpURLConnection != null) {
            return Uri.parse(httpURLConnection.getURL().toString());
        }
        C5889m c5889m = this.f23212v;
        if (c5889m != null) {
            return c5889m.f23179a;
        }
        return null;
    }

    @Override // p172U1.InterfaceC4691i
    /* renamed from: N */
    public final int mo343N(byte[] bArr, int i8, int i9) {
        if (i9 == 0) {
            return 0;
        }
        try {
            long j8 = this.f23205A;
            if (j8 != -1) {
                long j9 = j8 - this.f23206B;
                if (j9 == 0) {
                    return -1;
                }
                i9 = (int) Math.min(i9, j9);
            }
            InputStream inputStream = this.f23214x;
            String str = AbstractC5617G.f22445a;
            int read = inputStream.read(bArr, i8, i9);
            if (read != -1) {
                this.f23206B += read;
                m9742a(read);
                return read;
            }
            return -1;
        } catch (IOException e3) {
            C5889m c5889m = this.f23212v;
            String str2 = AbstractC5617G.f22445a;
            throw C5899w.m9768a(e3, c5889m, 2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p225a2.InterfaceC5884h
    public final void close() {
        try {
            InputStream inputStream = this.f23214x;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e3) {
                    C5889m c5889m = this.f23212v;
                    String str = AbstractC5617G.f22445a;
                    throw new C5899w(e3, c5889m, 2000, 3);
                }
            }
        } finally {
            this.f23214x = null;
            m9763e();
            if (this.f23215y) {
                this.f23215y = false;
                m9743b();
            }
            this.f23213w = null;
            this.f23212v = null;
        }
    }

    /* renamed from: e */
    public final void m9763e() {
        HttpURLConnection httpURLConnection = this.f23213w;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e3) {
                AbstractC5622e.m9358e("DefaultHttpDataSource", "Unexpected error while disconnecting", e3);
            }
        }
    }

    /* renamed from: f */
    public final URL m9764f(URL url, String str, C5889m c5889m) {
        if (str == null) {
            throw new C5899w("Null location redirect", c5889m, 2001);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!"https".equals(protocol) && !"http".equals(protocol)) {
                throw new C5899w(AbstractC5147m.m8427F("Unsupported protocol redirect: ", protocol), c5889m, 2001);
            }
            if (this.f23207q || protocol.equals(url.getProtocol())) {
                return url2;
            }
            throw new C5899w("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", c5889m, 2001);
        } catch (MalformedURLException e3) {
            throw new C5899w(e3, c5889m, 2001, 1);
        }
    }

    /* renamed from: g */
    public final HttpURLConnection m9765g(C5889m c5889m) {
        HttpURLConnection m9766i;
        int i8;
        byte[] bArr;
        URL url = new URL(c5889m.f23179a.toString());
        int i9 = 1;
        boolean z8 = (c5889m.f23187i & 1) == 1;
        boolean z9 = this.f23207q;
        int i10 = c5889m.f23181c;
        byte[] bArr2 = c5889m.f23182d;
        long j8 = c5889m.f23184f;
        long j9 = c5889m.f23185g;
        if (!z9) {
            return m9766i(url, i10, bArr2, j8, j9, z8, true, c5889m.f23183e);
        }
        byte[] bArr3 = bArr2;
        int i11 = 0;
        while (true) {
            int i12 = i11 + 1;
            if (i11 > 20) {
                throw new C5899w(new NoRouteToHostException(AbstractC10303E.m16467u(i12, "Too many redirects: ")), c5889m, 2001, 1);
            }
            byte[] bArr4 = bArr3;
            m9766i = m9766i(url, i10, bArr4, j8, j9, z8, false, c5889m.f23183e);
            int responseCode = m9766i.getResponseCode();
            String headerField = m9766i.getHeaderField("Location");
            if ((i10 == i9 || i10 == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                m9766i.disconnect();
                url = m9764f(url, headerField, c5889m);
                i8 = i10;
                bArr = bArr4;
            } else {
                if (i10 != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    break;
                }
                m9766i.disconnect();
                url = m9764f(url, headerField, c5889m);
                bArr = null;
                i8 = 1;
            }
            bArr3 = bArr;
            i10 = i8;
            i11 = i12;
            i9 = 1;
        }
        return m9766i;
    }

    /* renamed from: i */
    public final HttpURLConnection m9766i(URL url, int i8, byte[] bArr, long j8, long j9, boolean z8, boolean z9, Map map) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.f23208r);
        httpURLConnection.setReadTimeout(this.f23209s);
        HashMap hashMap = new HashMap();
        C6494c c6494c = this.f23210t;
        if (c6494c != null) {
            hashMap.putAll(c6494c.m11328r());
        }
        hashMap.putAll(this.f23211u.m11328r());
        hashMap.putAll(map);
        for (Map.Entry entry : hashMap.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String m9738a = AbstractC5866A.m9738a(j8, j9);
        if (m9738a != null) {
            httpURLConnection.setRequestProperty("Range", m9738a);
        }
        httpURLConnection.setRequestProperty("Accept-Encoding", z8 ? "gzip" : "identity");
        httpURLConnection.setInstanceFollowRedirects(z9);
        httpURLConnection.setDoOutput(bArr != null);
        httpURLConnection.setRequestMethod(C5889m.m9749b(i8));
        if (bArr == null) {
            httpURLConnection.connect();
            return httpURLConnection;
        }
        httpURLConnection.setFixedLengthStreamingMode(bArr.length);
        httpURLConnection.connect();
        OutputStream outputStream = httpURLConnection.getOutputStream();
        outputStream.write(bArr);
        outputStream.close();
        return httpURLConnection;
    }

    /* renamed from: j */
    public final void m9767j(long j8, C5889m c5889m) {
        if (j8 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j8 > 0) {
            int min = (int) Math.min(j8, 4096);
            InputStream inputStream = this.f23214x;
            String str = AbstractC5617G.f22445a;
            int read = inputStream.read(bArr, 0, min);
            if (Thread.currentThread().isInterrupted()) {
                throw new C5899w(new InterruptedIOException(), c5889m, 2000, 1);
            }
            if (read == -1) {
                throw new C5899w(c5889m, 2008);
            }
            j8 -= read;
            m9742a(read);
        }
    }

    @Override // p225a2.AbstractC5879c, p225a2.InterfaceC5884h
    /* renamed from: r */
    public final Map mo344r() {
        HttpURLConnection httpURLConnection = this.f23213w;
        return httpURLConnection == null ? C8364s0.f35999s : new C5893q(httpURLConnection.getHeaderFields());
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: w */
    public final long mo346w(C5889m c5889m) {
        byte[] bArr;
        this.f23212v = c5889m;
        long j8 = 0;
        this.f23206B = 0L;
        this.f23205A = 0L;
        m9744c();
        try {
            HttpURLConnection m9765g = m9765g(c5889m);
            this.f23213w = m9765g;
            this.f23216z = m9765g.getResponseCode();
            m9765g.getResponseMessage();
            int i8 = this.f23216z;
            long j9 = c5889m.f23184f;
            long j10 = c5889m.f23185g;
            if (i8 < 200 || i8 > 299) {
                Map<String, List<String>> headerFields = m9765g.getHeaderFields();
                if (this.f23216z == 416 && j9 == AbstractC5866A.m9741d(m9765g.getHeaderField("Content-Range"))) {
                    this.f23215y = true;
                    m9745d(c5889m);
                    if (j10 != -1) {
                        return j10;
                    }
                    return 0L;
                }
                InputStream errorStream = m9765g.getErrorStream();
                try {
                    bArr = errorStream != null ? AbstractC8942b.m14911b(errorStream) : AbstractC5617G.f22446b;
                } catch (IOException unused) {
                    bArr = AbstractC5617G.f22446b;
                }
                byte[] bArr2 = bArr;
                m9763e();
                throw new C5901y(this.f23216z, this.f23216z == 416 ? new C5886j(2008) : null, headerFields, c5889m, bArr2);
            }
            m9765g.getContentType();
            if (this.f23216z == 200 && j9 != 0) {
                j8 = j9;
            }
            boolean equalsIgnoreCase = "gzip".equalsIgnoreCase(m9765g.getHeaderField("Content-Encoding"));
            if (equalsIgnoreCase) {
                this.f23205A = j10;
            } else if (j10 != -1) {
                this.f23205A = j10;
            } else {
                long m9739b = AbstractC5866A.m9739b(m9765g.getHeaderField("Content-Length"), m9765g.getHeaderField("Content-Range"));
                this.f23205A = m9739b != -1 ? m9739b - j8 : -1L;
            }
            try {
                this.f23214x = m9765g.getInputStream();
                if (equalsIgnoreCase) {
                    this.f23214x = new GZIPInputStream(this.f23214x);
                }
                this.f23215y = true;
                m9745d(c5889m);
                try {
                    m9767j(j8, c5889m);
                    return this.f23205A;
                } catch (IOException e3) {
                    m9763e();
                    if (e3 instanceof C5899w) {
                        throw ((C5899w) e3);
                    }
                    throw new C5899w(e3, c5889m, 2000, 1);
                }
            } catch (IOException e8) {
                m9763e();
                throw new C5899w(e8, c5889m, 2000, 1);
            }
        } catch (IOException e9) {
            m9763e();
            throw C5899w.m9768a(e9, c5889m, 1);
        }
    }
}
