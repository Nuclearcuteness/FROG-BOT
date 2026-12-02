package p449z7;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import p016B7.AbstractC0387c;
import p136P7.InterfaceC3590l;
import p266e7.AbstractC7034a;
import p349o.AbstractC10303E;

/* renamed from: z7.K */
/* loaded from: classes.dex */
public abstract class AbstractC12477K implements Closeable, AutoCloseable {
    /* renamed from: b */
    public final InputStream m19742b() {
        return mo2384l().mo6568P();
    }

    /* renamed from: c */
    public final byte[] m19743c() {
        long mo2382e = mo2382e();
        if (mo2382e > 2147483647L) {
            throw new IOException(AbstractC10303E.m16468v(mo2382e, "Cannot buffer entire body for content length: "));
        }
        InterfaceC3590l mo2384l = mo2384l();
        try {
            byte[] mo6577o = mo2384l.mo6577o();
            mo2384l.close();
            int length = mo6577o.length;
            if (mo2382e == -1 || mo2382e == length) {
                return mo6577o;
            }
            throw new IOException("Content-Length (" + mo2382e + ") and stream length (" + length + ") disagree");
        } finally {
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        AbstractC0387c.m934d(mo2384l());
    }

    /* renamed from: e */
    public abstract long mo2382e();

    /* renamed from: i */
    public abstract C12468B mo2383i();

    /* renamed from: l */
    public abstract InterfaceC3590l mo2384l();

    /* renamed from: m */
    public final String m19744m() {
        Charset charset;
        InterfaceC3590l mo2384l = mo2384l();
        try {
            C12468B mo2383i = mo2383i();
            if (mo2383i == null || (charset = mo2383i.m19704a(AbstractC7034a.f28352a)) == null) {
                charset = AbstractC7034a.f28352a;
            }
            String mo6567N = mo2384l.mo6567N(AbstractC0387c.m950t(mo2384l, charset));
            mo2384l.close();
            return mo6567N;
        } finally {
        }
    }
}
