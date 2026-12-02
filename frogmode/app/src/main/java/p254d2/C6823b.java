package p254d2;

import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ExecutionException;
import p016B7.AbstractC0387c;
import p042E7.C0937j;
import p172U1.AbstractC4663N;
import p195W6.AbstractC5444k;
import p199X1.AbstractC5617G;
import p225a2.AbstractC5866A;
import p225a2.AbstractC5879c;
import p225a2.C5886j;
import p225a2.C5889m;
import p225a2.C5899w;
import p225a2.C5901y;
import p225a2.InterfaceC5902z;
import p247c4.C6494c;
import p312j6.AbstractC8942b;
import p339m6.C10173M;
import p449z7.AbstractC12477K;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12473G;
import p449z7.C12476J;
import p449z7.C12503x;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: d2.b */
/* loaded from: classes3.dex */
public final class C6823b extends AbstractC5879c implements InterfaceC5902z {

    /* renamed from: q */
    public final C12470D f27302q;

    /* renamed from: r */
    public final C6494c f27303r;

    /* renamed from: s */
    public final String f27304s;

    /* renamed from: t */
    public final C6494c f27305t;

    /* renamed from: u */
    public C5889m f27306u;

    /* renamed from: v */
    public C12476J f27307v;

    /* renamed from: w */
    public InputStream f27308w;

    /* renamed from: x */
    public boolean f27309x;

    /* renamed from: y */
    public long f27310y;

    /* renamed from: z */
    public long f27311z;

    static {
        AbstractC4663N.m7716a("media3.datasource.okhttp");
    }

    public C6823b(C12470D c12470d, String str, C6494c c6494c) {
        super(true);
        c12470d.getClass();
        this.f27302q = c12470d;
        this.f27304s = str;
        this.f27305t = c6494c;
        this.f27303r = new C6494c();
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: D */
    public final Uri mo342D() {
        C12476J c12476j = this.f27307v;
        if (c12476j != null) {
            return Uri.parse(((C12505z) c12476j.f52600m.f5254b).f52740i);
        }
        C5889m c5889m = this.f27306u;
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
            long j8 = this.f27310y;
            if (j8 != -1) {
                long j9 = j8 - this.f27311z;
                if (j9 == 0) {
                    return -1;
                }
                i9 = (int) Math.min(i9, j9);
            }
            InputStream inputStream = this.f27308w;
            String str = AbstractC5617G.f22445a;
            int read = inputStream.read(bArr, i8, i9);
            if (read != -1) {
                this.f27311z += read;
                m9742a(read);
                return read;
            }
            return -1;
        } catch (IOException e3) {
            C5889m c5889m = this.f27306u;
            String str2 = AbstractC5617G.f22445a;
            throw C5899w.m9768a(e3, c5889m, 2);
        }
    }

    @Override // p225a2.InterfaceC5884h
    public final void close() {
        if (this.f27309x) {
            this.f27309x = false;
            m9743b();
            m12142e();
        }
        this.f27307v = null;
        this.f27306u = null;
    }

    /* renamed from: e */
    public final void m12142e() {
        C12476J c12476j = this.f27307v;
        if (c12476j != null) {
            AbstractC12477K abstractC12477K = c12476j.f52606s;
            abstractC12477K.getClass();
            abstractC12477K.close();
        }
        this.f27308w = null;
    }

    /* renamed from: f */
    public final void m12143f(long j8, C5889m c5889m) {
        if (j8 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j8 > 0) {
            try {
                int min = (int) Math.min(j8, 4096);
                InputStream inputStream = this.f27308w;
                String str = AbstractC5617G.f22445a;
                int read = inputStream.read(bArr, 0, min);
                if (Thread.currentThread().isInterrupted()) {
                    throw new InterruptedIOException();
                }
                if (read == -1) {
                    throw new C5899w(c5889m, 2008);
                }
                j8 -= read;
                m9742a(read);
            } catch (IOException e3) {
                if (!(e3 instanceof C5899w)) {
                    throw new C5899w(c5889m, 2000);
                }
                throw ((C5899w) e3);
            }
        }
    }

    @Override // p225a2.AbstractC5879c, p225a2.InterfaceC5884h
    /* renamed from: r */
    public final Map mo344r() {
        C12476J c12476j = this.f27307v;
        return c12476j == null ? Collections.EMPTY_MAP : c12476j.f52605r.m19771k();
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: w */
    public final long mo346w(C5889m c5889m) {
        C12505z c12505z;
        long j8;
        int i8;
        C12473G c12473g;
        byte[] bArr;
        C5889m c5889m2 = c5889m;
        this.f27306u = c5889m2;
        this.f27311z = 0L;
        this.f27310y = 0L;
        m9744c();
        long j9 = c5889m2.f23184f;
        String uri = c5889m2.f23179a.toString();
        AbstractC5444k.m9028h(uri, "<this>");
        try {
            C12504y c12504y = new C12504y();
            c12504y.m19782i(null, uri);
            c12505z = c12504y.m19777d();
        } catch (IllegalArgumentException unused) {
            c12505z = null;
        }
        if (c12505z == null) {
            throw new C5899w("Malformed URL", c5889m2, 1004);
        }
        C12472F c12472f = new C12472F();
        c12472f.f52579a = c12505z;
        HashMap hashMap = new HashMap();
        C6494c c6494c = this.f27305t;
        if (c6494c != null) {
            hashMap.putAll(c6494c.m11328r());
        }
        hashMap.putAll(this.f27303r.m11328r());
        hashMap.putAll(c5889m2.f23183e);
        for (Map.Entry entry : hashMap.entrySet()) {
            c12472f.m19715e((String) entry.getKey(), (String) entry.getValue());
        }
        long j10 = c5889m2.f23185g;
        String m9738a = AbstractC5866A.m9738a(j9, j10);
        if (m9738a != null) {
            c12472f.m19711a("Range", m9738a);
        }
        String str = this.f27304s;
        if (str != null) {
            c12472f.m19711a("User-Agent", str);
        }
        if ((c5889m2.f23187i & 1) != 1) {
            c12472f.m19711a("Accept-Encoding", "identity");
        }
        int i9 = c5889m2.f23181c;
        byte[] bArr2 = c5889m2.f23182d;
        if (bArr2 != null) {
            int length = bArr2.length;
            j8 = 0;
            AbstractC0387c.m933c(bArr2.length, 0, length);
            c12473g = new C12473G(null, length, bArr2);
            i8 = i9;
        } else {
            j8 = 0;
            i8 = i9;
            if (i8 == 2) {
                byte[] bArr3 = AbstractC5617G.f22446b;
                AbstractC5444k.m9028h(bArr3, "<this>");
                int length2 = bArr3.length;
                AbstractC0387c.m933c(bArr3.length, 0, length2);
                c12473g = new C12473G(null, length2, bArr3);
            } else {
                c12473g = null;
            }
        }
        c12472f.m19717g(C5889m.m9749b(i8), c12473g);
        C0937j m19710b = this.f27302q.m19710b(c12472f.m19712b());
        try {
            try {
                C10173M c10173m = new C10173M();
                m19710b.m2009e(new C6822a(c10173m));
                try {
                    C12476J c12476j = (C12476J) c10173m.get();
                    this.f27307v = c12476j;
                    AbstractC12477K abstractC12477K = c12476j.f52606s;
                    abstractC12477K.getClass();
                    this.f27308w = abstractC12477K.m19742b();
                    boolean m19739e = c12476j.m19739e();
                    long j11 = c5889m.f23184f;
                    int i10 = c12476j.f52603p;
                    if (m19739e) {
                        abstractC12477K.mo2383i();
                        long j12 = (i10 != 200 || j11 == j8) ? j8 : j11;
                        if (j10 != -1) {
                            this.f27310y = j10;
                        } else {
                            long mo2382e = abstractC12477K.mo2382e();
                            this.f27310y = mo2382e != -1 ? mo2382e - j12 : -1L;
                        }
                        this.f27309x = true;
                        m9745d(c5889m);
                        try {
                            m12143f(j12, c5889m);
                            return this.f27310y;
                        } catch (C5899w e3) {
                            m12142e();
                            throw e3;
                        }
                    }
                    C12503x c12503x = c12476j.f52605r;
                    if (i10 == 416 && j11 == AbstractC5866A.m9741d(c12503x.m19768a("Content-Range"))) {
                        this.f27309x = true;
                        m9745d(c5889m);
                        return j10 != -1 ? j10 : j8;
                    }
                    try {
                        InputStream inputStream = this.f27308w;
                        inputStream.getClass();
                        bArr = AbstractC8942b.m14911b(inputStream);
                    } catch (IOException unused2) {
                        bArr = AbstractC5617G.f22446b;
                    }
                    byte[] bArr4 = bArr;
                    TreeMap m19771k = c12503x.m19771k();
                    m12142e();
                    throw new C5901y(i10, i10 == 416 ? new C5886j(2008) : null, m19771k, c5889m, bArr4);
                } catch (InterruptedException unused3) {
                    m19710b.m2008d();
                    throw new InterruptedIOException();
                } catch (ExecutionException e8) {
                    throw new IOException(e8);
                }
            } catch (IOException e9) {
                e = e9;
                throw C5899w.m9768a(e, c5889m2, 1);
            }
        } catch (IOException e10) {
            e = e10;
            c5889m2 = c5889m;
            throw C5899w.m9768a(e, c5889m2, 1);
        }
    }
}
