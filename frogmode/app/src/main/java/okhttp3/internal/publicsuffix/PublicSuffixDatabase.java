package okhttp3.internal.publicsuffix;

import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import p008B.AbstractC0203L;
import p050F6.AbstractC1147p;
import p050F6.C1157z;
import p085J7.C1967n;
import p101L5.C2967i;
import p136P7.AbstractC3580b;
import p136P7.C3569E;
import p136P7.C3598t;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p259d7.AbstractC6904o;
import p259d7.C6894e;
import p259d7.InterfaceC6895f;
import p259d7.InterfaceC6902m;
import p266e7.AbstractC7049p;

/* loaded from: classes3.dex */
public final class PublicSuffixDatabase {

    /* renamed from: e */
    public static final byte[] f44262e = {42};

    /* renamed from: f */
    public static final List f44263f = AbstractC4759u.m7871M("*");

    /* renamed from: g */
    public static final PublicSuffixDatabase f44264g = new PublicSuffixDatabase();

    /* renamed from: a */
    public final AtomicBoolean f44265a = new AtomicBoolean(false);

    /* renamed from: b */
    public final CountDownLatch f44266b = new CountDownLatch(1);

    /* renamed from: c */
    public byte[] f44267c;

    /* renamed from: d */
    public byte[] f44268d;

    /* renamed from: c */
    public static List m16604c(String str) {
        List m12369r1 = AbstractC7049p.m12369r1(str, new char[]{'.'}, 0, 6);
        if (!AbstractC5444k.m9023c(AbstractC1147p.m2307S0(m12369r1), "")) {
            return m12369r1;
        }
        List list = m12369r1;
        int size = m12369r1.size() - 1;
        return AbstractC1147p.m2326l1(list, size >= 0 ? size : 0);
    }

    /* renamed from: a */
    public final String m16605a(String str) {
        String str2;
        String str3;
        String str4;
        List list;
        AbstractC5444k.m9028h(str, "domain");
        String unicode = IDN.toUnicode(str);
        AbstractC5444k.m9027g(unicode, "unicodeDomain");
        List m16604c = m16604c(unicode);
        if (this.f44265a.get() || !this.f44265a.compareAndSet(false, true)) {
            try {
                this.f44266b.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            boolean z8 = false;
            while (true) {
                try {
                    try {
                        m16606b();
                        break;
                    } finally {
                        if (z8) {
                            Thread.currentThread().interrupt();
                        }
                    }
                } catch (InterruptedIOException unused2) {
                    Thread.interrupted();
                    z8 = true;
                } catch (IOException e3) {
                    C1967n c1967n = C1967n.f7104a;
                    C1967n.f7104a.getClass();
                    C1967n.m4131i(5, "Failed to read public suffix list", e3);
                    if (z8) {
                    }
                }
            }
        }
        if (this.f44267c == null) {
            throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
        }
        int size = m16604c.size();
        byte[][] bArr = new byte[size][];
        for (int i8 = 0; i8 < size; i8++) {
            String str5 = (String) m16604c.get(i8);
            Charset charset = StandardCharsets.UTF_8;
            AbstractC5444k.m9027g(charset, "UTF_8");
            byte[] bytes = str5.getBytes(charset);
            AbstractC5444k.m9027g(bytes, "this as java.lang.String).getBytes(charset)");
            bArr[i8] = bytes;
        }
        int i9 = 0;
        while (true) {
            if (i9 >= size) {
                str2 = null;
                break;
            }
            byte[] bArr2 = this.f44267c;
            if (bArr2 == null) {
                AbstractC5444k.m9032l("publicSuffixListBytes");
                throw null;
            }
            str2 = C2967i.m5249n(bArr2, bArr, i9);
            if (str2 != null) {
                break;
            }
            i9++;
        }
        if (size > 1) {
            byte[][] bArr3 = (byte[][]) bArr.clone();
            int length = bArr3.length - 1;
            for (int i10 = 0; i10 < length; i10++) {
                bArr3[i10] = f44262e;
                byte[] bArr4 = this.f44267c;
                if (bArr4 == null) {
                    AbstractC5444k.m9032l("publicSuffixListBytes");
                    throw null;
                }
                str3 = C2967i.m5249n(bArr4, bArr3, i10);
                if (str3 != null) {
                    break;
                }
            }
        }
        str3 = null;
        if (str3 != null) {
            int i11 = size - 1;
            for (int i12 = 0; i12 < i11; i12++) {
                byte[] bArr5 = this.f44268d;
                if (bArr5 == null) {
                    AbstractC5444k.m9032l("publicSuffixExceptionListBytes");
                    throw null;
                }
                str4 = C2967i.m5249n(bArr5, bArr, i12);
                if (str4 != null) {
                    break;
                }
            }
        }
        str4 = null;
        if (str4 != null) {
            list = AbstractC7049p.m12369r1("!".concat(str4), new char[]{'.'}, 0, 6);
        } else if (str2 == null && str3 == null) {
            list = f44263f;
        } else {
            List list2 = C1157z.f3959m;
            List m12369r1 = str2 != null ? AbstractC7049p.m12369r1(str2, new char[]{'.'}, 0, 6) : list2;
            if (str3 != null) {
                list2 = AbstractC7049p.m12369r1(str3, new char[]{'.'}, 0, 6);
            }
            list = m12369r1.size() > list2.size() ? m12369r1 : list2;
        }
        if (m16604c.size() == list.size() && ((String) list.get(0)).charAt(0) != '!') {
            return null;
        }
        int size2 = ((String) list.get(0)).charAt(0) == '!' ? m16604c.size() - list.size() : m16604c.size() - (list.size() + 1);
        InterfaceC6902m m2292D0 = AbstractC1147p.m2292D0(m16604c(str));
        if (size2 < 0) {
            throw new IllegalArgumentException(AbstractC0203L.m513n("Requested element count ", size2, " is less than zero.").toString());
        }
        if (size2 != 0) {
            m2292D0 = m2292D0 instanceof InterfaceC6895f ? ((InterfaceC6895f) m2292D0).mo12190b(size2) : new C6894e(m2292D0, size2, 0);
        }
        return AbstractC6904o.m12208u0(m2292D0, ".", null, 62);
    }

    /* renamed from: b */
    public final void m16606b() {
        try {
            InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
            if (resourceAsStream != null) {
                C3569E m6625c = AbstractC3580b.m6625c(new C3598t(AbstractC3580b.m6633k(resourceAsStream)));
                try {
                    long m6576m = m6625c.m6576m();
                    m6625c.m6564E(m6576m);
                    byte[] m6640A = m6625c.f12942n.m6640A(m6576m);
                    long m6576m2 = m6625c.m6576m();
                    m6625c.m6564E(m6576m2);
                    byte[] m6640A2 = m6625c.f12942n.m6640A(m6576m2);
                    m6625c.close();
                    synchronized (this) {
                        this.f44267c = m6640A;
                        this.f44268d = m6640A2;
                    }
                } finally {
                }
            }
        } finally {
            this.f44266b.countDown();
        }
    }
}
