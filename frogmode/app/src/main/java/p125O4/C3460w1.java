package p125O4;

import android.net.Uri;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import p008B.AbstractC0203L;
import p041E6.C0913l;
import p050F6.AbstractC1145n;
import p050F6.C1119A;
import p100L4.C2792A;
import p109M4.C3057n0;
import p136P7.C3591m;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p225a2.C5889m;
import p225a2.InterfaceC5874I;
import p225a2.InterfaceC5884h;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;

/* renamed from: O4.w1 */
/* loaded from: classes3.dex */
public final class C3460w1 implements InterfaceC5884h {

    /* renamed from: u */
    public static final AtomicInteger f12487u = new AtomicInteger(0);

    /* renamed from: m */
    public final InterfaceC5884h f12488m;

    /* renamed from: n */
    public final InterfaceC5040a f12489n;

    /* renamed from: o */
    public byte[] f12490o;

    /* renamed from: p */
    public int f12491p;

    /* renamed from: q */
    public int f12492q;

    /* renamed from: r */
    public boolean f12493r;

    /* renamed from: s */
    public Uri f12494s;

    /* renamed from: t */
    public Map f12495t = C1119A.f3913m;

    public C3460w1(InterfaceC5884h interfaceC5884h, InterfaceC5040a interfaceC5040a) {
        this.f12488m = interfaceC5884h;
        this.f12489n = interfaceC5040a;
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: D */
    public final Uri mo342D() {
        Uri uri = this.f12494s;
        return uri == null ? this.f12488m.mo342D() : uri;
    }

    @Override // p172U1.InterfaceC4691i
    /* renamed from: N */
    public final int mo343N(byte[] bArr, int i8, int i9) {
        AbstractC5444k.m9028h(bArr, "buffer");
        byte[] bArr2 = this.f12490o;
        if (bArr2 == null) {
            return this.f12488m.mo343N(bArr, i8, i9);
        }
        int i10 = this.f12491p;
        int i11 = this.f12492q;
        if (i10 >= i11) {
            return -1;
        }
        int min = Math.min(i9, i11 - i10);
        int i12 = this.f12491p;
        AbstractC1145n.m2264X(i8, i12, i12 + min, bArr2, bArr);
        this.f12491p += min;
        return min;
    }

    /* renamed from: a */
    public final byte[] m6249a(int i8, long j8) {
        long j9 = i8;
        if (j8 > j9) {
            throw new IOException(AbstractC0203L.m513n("Flixcloud response exceeds the ", i8, " byte safety limit"));
        }
        InterfaceC5884h interfaceC5884h = this.f12488m;
        int i9 = 0;
        if (0 <= j8 && j8 <= j9) {
            int i10 = (int) j8;
            byte[] bArr = new byte[i10];
            while (i9 < i10) {
                int mo343N = interfaceC5884h.mo343N(bArr, i9, i10 - i9);
                if (mo343N == -1) {
                    break;
                }
                if (mo343N > 0) {
                    i9 += mo343N;
                }
            }
            if (i9 == i10) {
                return bArr;
            }
            byte[] copyOf = Arrays.copyOf(bArr, i9);
            AbstractC5444k.m9027g(copyOf, "copyOf(...)");
            return copyOf;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(65536);
        try {
            byte[] bArr2 = new byte[16384];
            while (true) {
                int mo343N2 = interfaceC5884h.mo343N(bArr2, 0, 16384);
                if (mo343N2 == -1) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    AbstractC5444k.m9027g(byteArray, "use(...)");
                    return byteArray;
                }
                if (mo343N2 > 0) {
                    if (byteArrayOutputStream.size() + mo343N2 > i8) {
                        throw new IOException("Flixcloud response exceeds the " + i8 + " byte safety limit");
                    }
                    byteArrayOutputStream.write(bArr2, 0, mo343N2);
                }
            }
        } finally {
        }
    }

    @Override // p225a2.InterfaceC5884h
    public final void close() {
        this.f12490o = null;
        this.f12491p = 0;
        this.f12492q = 0;
        this.f12494s = null;
        this.f12495t = C1119A.f3913m;
        if (this.f12493r) {
            this.f12493r = false;
            this.f12488m.close();
        }
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: r */
    public final Map mo344r() {
        if (!this.f12495t.isEmpty()) {
            return this.f12495t;
        }
        Map mo344r = this.f12488m.mo344r();
        AbstractC5444k.m9027g(mo344r, "getResponseHeaders(...)");
        return mo344r;
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: s */
    public final void mo345s(InterfaceC5874I interfaceC5874I) {
        AbstractC5444k.m9028h(interfaceC5874I, "transferListener");
        this.f12488m.mo345s(interfaceC5874I);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x012b, code lost:
    
        if (r6 == null) goto L76;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0169  */
    /* JADX WARN: Type inference failed for: r10v5, types: [E6.l] */
    @Override // p225a2.InterfaceC5884h
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long mo346w(C5889m c5889m) {
        Integer m5815j0;
        int intValue;
        int length;
        boolean z8;
        byte[] bArr;
        C3591m m5105j;
        InterfaceC5884h interfaceC5884h = this.f12488m;
        AbstractC5444k.m9028h(c5889m, "dataSpec");
        this.f12490o = null;
        this.f12491p = 0;
        this.f12492q = 0;
        this.f12494s = null;
        this.f12495t = C1119A.f3913m;
        this.f12493r = false;
        try {
            interfaceC5884h.close();
        } catch (Throwable th) {
            AbstractC4759u.m7903z(th);
        }
        long mo346w = interfaceC5884h.mo346w(c5889m);
        this.f12493r = true;
        Object mo15a = this.f12489n.mo15a();
        String str = (String) mo15a;
        if (str != null && AbstractC7049p.m12341P0(str, ':')) {
            mo15a = null;
        }
        String str2 = (String) mo15a;
        boolean m9023c = AbstractC5444k.m9023c(str2, "live-webp-ts");
        Uri uri = c5889m.f23179a;
        String path = uri.getPath();
        if (path == null) {
            path = "";
        }
        long j8 = c5889m.f23184f;
        boolean z9 = j8 == 0 && AbstractC7056w.m12383A0(path, ".m3u8", true);
        boolean z10 = j8 == 0 && (m9023c || AbstractC7056w.m12383A0(path, ".png", true) || AbstractC7056w.m12383A0(path, ".webp", true));
        if (str2 == null || AbstractC7049p.m12354c1(str2) || !(z9 || z10)) {
            return mo346w;
        }
        int i8 = z9 ? 2097152 : 25165824;
        try {
            byte[] m6249a = m6249a(i8, mo346w);
            this.f12494s = interfaceC5884h.mo342D();
            Map mo344r = interfaceC5884h.mo344r();
            AbstractC5444k.m9027g(mo344r, "getResponseHeaders(...)");
            this.f12495t = mo344r;
            interfaceC5884h.close();
            this.f12493r = false;
            if (z9) {
                if (!m9023c) {
                    String obj = AbstractC7049p.m12333E1(new String(m6249a, AbstractC7034a.f28352a)).toString();
                    if (!AbstractC7056w.m12391I0(obj, "#EXTM3U", false)) {
                        try {
                            C3591m c3591m = C3591m.f12992p;
                            m5105j = C2792A.m5105j(str2);
                        } catch (Throwable th2) {
                            bArr = AbstractC4759u.m7903z(th2);
                        }
                        if (m5105j == null) {
                            throw new IllegalArgumentException("Invalid Base64");
                        }
                        byte[] mo6604r = m5105j.mo6604r();
                        if (mo6604r.length == 0) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        C3591m m5105j2 = C2792A.m5105j(obj);
                        if (m5105j2 == null) {
                            throw new IllegalArgumentException("Invalid Base64");
                        }
                        byte[] mo6604r2 = m5105j2.mo6604r();
                        int length2 = mo6604r2.length;
                        byte[] bArr2 = new byte[length2];
                        for (int i9 = 0; i9 < length2; i9++) {
                            bArr2[i9] = (byte) (mo6604r2[i9] ^ mo6604r[i9 % mo6604r.length]);
                        }
                        bArr = AbstractC7056w.m12391I0(new String(bArr2, AbstractC7034a.f28352a), "#EXTM3U", false) ? bArr2 : null;
                        r6 = bArr instanceof C0913l ? null : bArr;
                    }
                }
                r6 = m6249a;
            } else {
                byte[] m5818l = AbstractC3265D2.m5818l(Integer.MAX_VALUE, m6249a);
                r6 = m5818l == null ? m6249a : m5818l;
                if (m5818l == null && (m5815j0 = AbstractC3265D2.m5815j0(m6249a)) != null) {
                    intValue = m5815j0.intValue();
                    if (r6 == m6249a || intValue > 0) {
                        length = r6.length - intValue;
                        z8 = length >= 8388608;
                        if (!z9 || z8 || f12487u.getAndIncrement() < 3) {
                            C3057n0 c3057n0 = C3057n0.f11008a;
                            String str3 = !z9 ? "playlist decoded" : "segment unwrapped";
                            String host = uri.getHost();
                            String str4 = host != null ? host : "unknown";
                            int length3 = m6249a.length;
                            StringBuilder m519t = AbstractC0203L.m519t("Flixcloud ", str3, " host=", str4, " bytes=");
                            AbstractC5147m.m8424C(m519t, length, " transportBytes=", length3, " large=");
                            m519t.append(z8);
                            c3057n0.m5415e(m519t.toString());
                        }
                    }
                    this.f12490o = r6;
                    this.f12491p = intValue;
                    this.f12492q = r6.length;
                    return r2 - intValue;
                }
            }
            intValue = 0;
            if (r6 == m6249a) {
            }
            length = r6.length - intValue;
            if (length >= 8388608) {
            }
            if (!z9) {
            }
            C3057n0 c3057n02 = C3057n0.f11008a;
            if (!z9) {
            }
            String host2 = uri.getHost();
            if (host2 != null) {
            }
            int length32 = m6249a.length;
            StringBuilder m519t2 = AbstractC0203L.m519t("Flixcloud ", str3, " host=", str4, " bytes=");
            AbstractC5147m.m8424C(m519t2, length, " transportBytes=", length32, " large=");
            m519t2.append(z8);
            c3057n02.m5415e(m519t2.toString());
            this.f12490o = r6;
            this.f12491p = intValue;
            this.f12492q = r6.length;
            return r2 - intValue;
        } catch (Exception e3) {
            if (this.f12493r) {
                this.f12493r = false;
                try {
                    interfaceC5884h.close();
                } catch (Throwable th3) {
                    AbstractC4759u.m7903z(th3);
                }
            }
            C3057n0 c3057n03 = C3057n0.f11008a;
            String host3 = uri.getHost();
            StringBuilder m519t3 = AbstractC0203L.m519t("Flixcloud response rejected host=", host3 != null ? host3 : "unknown", " kind=", z9 ? "playlist" : "segment", " limitBytes=");
            m519t3.append(i8);
            c3057n03.m5419t(m519t3.toString(), e3);
            throw e3;
        }
    }
}
