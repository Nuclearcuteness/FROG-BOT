package p128O7;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.zip.Inflater;
import p008B.AbstractC0203L;
import p016B7.AbstractC0387c;
import p031D4.C0629r;
import p034D7.C0641b;
import p034D7.C0643d;
import p042E7.C0932e;
import p042E7.C0937j;
import p042E7.C0939l;
import p068H7.C1497g;
import p100L4.C2792A;
import p136P7.C3588j;
import p136P7.C3591m;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p449z7.C12476J;
import p449z7.EnumC12471E;

/* renamed from: O7.h */
/* loaded from: classes.dex */
public final class C3483h {

    /* renamed from: w */
    public static final List f12606w = AbstractC4759u.m7871M(EnumC12471E.HTTP_1_1);

    /* renamed from: a */
    public final C0629r f12607a;

    /* renamed from: b */
    public final Random f12608b;

    /* renamed from: c */
    public final long f12609c;

    /* renamed from: d */
    public C3484i f12610d;

    /* renamed from: e */
    public final long f12611e;

    /* renamed from: f */
    public final String f12612f;

    /* renamed from: g */
    public C0937j f12613g;

    /* renamed from: h */
    public C3481f f12614h;

    /* renamed from: i */
    public C3485j f12615i;

    /* renamed from: j */
    public C3486k f12616j;

    /* renamed from: k */
    public final C0641b f12617k;

    /* renamed from: l */
    public String f12618l;

    /* renamed from: m */
    public C0939l f12619m;

    /* renamed from: n */
    public final ArrayDeque f12620n;

    /* renamed from: o */
    public final ArrayDeque f12621o;

    /* renamed from: p */
    public long f12622p;

    /* renamed from: q */
    public boolean f12623q;

    /* renamed from: r */
    public int f12624r;

    /* renamed from: s */
    public String f12625s;

    /* renamed from: t */
    public boolean f12626t;

    /* renamed from: u */
    public int f12627u;

    /* renamed from: v */
    public boolean f12628v;

    public C3483h(C0643d c0643d, C1497g c1497g, C0629r c0629r, Random random, long j8, long j9) {
        AbstractC5444k.m9028h(c0643d, "taskRunner");
        this.f12607a = c0629r;
        this.f12608b = random;
        this.f12609c = j8;
        this.f12610d = null;
        this.f12611e = j9;
        this.f12617k = c0643d.m1509e();
        this.f12620n = new ArrayDeque();
        this.f12621o = new ArrayDeque();
        this.f12624r = -1;
        String str = (String) c1497g.f5256d;
        if (!"GET".equals(str)) {
            throw new IllegalArgumentException(AbstractC5147m.m8427F("Request must be GET: ", str).toString());
        }
        C3591m c3591m = C3591m.f12992p;
        byte[] bArr = new byte[16];
        random.nextBytes(bArr);
        this.f12612f = C2792A.m5116v(bArr).mo6591a();
    }

    /* renamed from: a */
    public final void m6283a(C12476J c12476j, C0932e c0932e) {
        int i8 = c12476j.f52603p;
        if (i8 != 101) {
            StringBuilder sb = new StringBuilder("Expected HTTP 101 response but was '");
            sb.append(i8);
            sb.append(' ');
            throw new ProtocolException(AbstractC5147m.m8447r(sb, c12476j.f52602o, '\''));
        }
        String m19737c = C12476J.m19737c("Connection", c12476j);
        if (!"Upgrade".equalsIgnoreCase(m19737c)) {
            throw new ProtocolException(AbstractC0203L.m508i('\'', "Expected 'Connection' header value 'Upgrade' but was '", m19737c));
        }
        String m19737c2 = C12476J.m19737c("Upgrade", c12476j);
        if (!"websocket".equalsIgnoreCase(m19737c2)) {
            throw new ProtocolException(AbstractC0203L.m508i('\'', "Expected 'Upgrade' header value 'websocket' but was '", m19737c2));
        }
        String m19737c3 = C12476J.m19737c("Sec-WebSocket-Accept", c12476j);
        C3591m c3591m = C3591m.f12992p;
        String mo6591a = C2792A.m5107l(this.f12612f + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").mo6593d("SHA-1").mo6591a();
        if (AbstractC5444k.m9023c(mo6591a, m19737c3)) {
            if (c0932e == null) {
                throw new ProtocolException("Web Socket exchange missing: bad interceptor?");
            }
            return;
        }
        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + mo6591a + "' but was '" + m19737c3 + '\'');
    }

    /* renamed from: b */
    public final boolean m6284b(int i8, String str) {
        String str2;
        synchronized (this) {
            C3591m c3591m = null;
            try {
                if (i8 < 1000 || i8 >= 5000) {
                    str2 = "Code must be in range [1000,5000): " + i8;
                } else if ((1004 > i8 || i8 >= 1007) && (1015 > i8 || i8 >= 3000)) {
                    str2 = null;
                } else {
                    str2 = "Code " + i8 + " is reserved and may not be used.";
                }
                if (str2 != null) {
                    throw new IllegalArgumentException(str2.toString());
                }
                if (str != null) {
                    C3591m c3591m2 = C3591m.f12992p;
                    c3591m = C2792A.m5107l(str);
                    if (c3591m.f12993m.length > 123) {
                        throw new IllegalArgumentException("reason.size() > 123: ".concat(str).toString());
                    }
                }
                if (!this.f12626t && !this.f12623q) {
                    this.f12623q = true;
                    this.f12621o.add(new C3479d(i8, c3591m));
                    m6290h();
                    return true;
                }
                return false;
            } finally {
            }
        }
    }

    /* renamed from: c */
    public final void m6285c(Exception exc, C12476J c12476j) {
        synchronized (this) {
            if (this.f12626t) {
                return;
            }
            this.f12626t = true;
            C0939l c0939l = this.f12619m;
            this.f12619m = null;
            C3485j c3485j = this.f12615i;
            this.f12615i = null;
            C3486k c3486k = this.f12616j;
            this.f12616j = null;
            this.f12617k.m1501f();
            try {
                this.f12607a.m1484q(this, exc, c12476j);
            } finally {
                if (c0939l != null) {
                    AbstractC0387c.m934d(c0939l);
                }
                if (c3485j != null) {
                    AbstractC0387c.m934d(c3485j);
                }
                if (c3486k != null) {
                    AbstractC0387c.m934d(c3486k);
                }
            }
        }
    }

    /* renamed from: d */
    public final void m6286d(String str, C0939l c0939l) {
        AbstractC5444k.m9028h(str, "name");
        C3484i c3484i = this.f12610d;
        AbstractC5444k.m9025e(c3484i);
        synchronized (this) {
            try {
                this.f12618l = str;
                this.f12619m = c0939l;
                this.f12616j = new C3486k(c0939l.f3350n, this.f12608b, c3484i.f12629a, c3484i.f12631c, this.f12611e);
                this.f12614h = new C3481f(this);
                long j8 = this.f12609c;
                if (j8 != 0) {
                    long nanos = TimeUnit.MILLISECONDS.toNanos(j8);
                    this.f12617k.m1499c(new C3482g(str.concat(" ping"), this, nanos), nanos);
                }
                if (!this.f12621o.isEmpty()) {
                    m6290h();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f12615i = new C3485j(c0939l.f3349m, this, c3484i.f12629a, c3484i.f12633e);
    }

    /* renamed from: e */
    public final void m6287e() {
        while (this.f12624r == -1) {
            C3485j c3485j = this.f12615i;
            AbstractC5444k.m9025e(c3485j);
            c3485j.m6294c();
            if (!c3485j.f12643u) {
                int i8 = c3485j.f12640r;
                if (i8 != 1 && i8 != 2) {
                    byte[] bArr = AbstractC0387c.f1313a;
                    String hexString = Integer.toHexString(i8);
                    AbstractC5444k.m9027g(hexString, "toHexString(this)");
                    throw new ProtocolException("Unknown opcode: ".concat(hexString));
                }
                while (!c3485j.f12639q) {
                    long j8 = c3485j.f12641s;
                    C3588j c3588j = c3485j.f12646x;
                    if (j8 > 0) {
                        c3485j.f12635m.m6575l(c3588j, j8);
                    }
                    if (c3485j.f12642t) {
                        if (c3485j.f12644v) {
                            C3478c c3478c = c3485j.f12647y;
                            if (c3478c == null) {
                                c3478c = new C3478c(c3485j.f12638p);
                                c3485j.f12647y = c3478c;
                            }
                            C3588j c3588j2 = c3478c.f12596n;
                            if (c3588j2.f12991n != 0) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            Inflater inflater = c3478c.f12597o;
                            if (c3478c.f12595m) {
                                inflater.reset();
                            }
                            c3588j2.m6656Y(c3588j);
                            c3588j2.m6662c0(65535);
                            long bytesRead = inflater.getBytesRead() + c3588j2.f12991n;
                            do {
                                c3478c.f12598p.m6685b(c3588j, Long.MAX_VALUE);
                            } while (inflater.getBytesRead() < bytesRead);
                        }
                        C3483h c3483h = c3485j.f12636n;
                        if (i8 == 1) {
                            c3483h.f12607a.m1485r(c3483h, c3588j.mo6583v());
                        } else {
                            AbstractC5444k.m9028h(c3588j.m6641B(c3588j.f12991n), "bytes");
                        }
                    } else {
                        while (!c3485j.f12639q) {
                            c3485j.m6294c();
                            if (!c3485j.f12643u) {
                                break;
                            } else {
                                c3485j.m6293b();
                            }
                        }
                        if (c3485j.f12640r != 0) {
                            int i9 = c3485j.f12640r;
                            byte[] bArr2 = AbstractC0387c.f1313a;
                            String hexString2 = Integer.toHexString(i9);
                            AbstractC5444k.m9027g(hexString2, "toHexString(this)");
                            throw new ProtocolException("Expected continuation opcode. Got: ".concat(hexString2));
                        }
                    }
                }
                throw new IOException("closed");
            }
            c3485j.m6293b();
        }
    }

    /* renamed from: f */
    public final void m6288f(int i8, String str) {
        C0939l c0939l;
        C3485j c3485j;
        C3486k c3486k;
        if (i8 == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        synchronized (this) {
            if (this.f12624r != -1) {
                throw new IllegalStateException("already closed");
            }
            this.f12624r = i8;
            this.f12625s = str;
            c0939l = null;
            if (this.f12623q && this.f12621o.isEmpty()) {
                C0939l c0939l2 = this.f12619m;
                this.f12619m = null;
                c3485j = this.f12615i;
                this.f12615i = null;
                c3486k = this.f12616j;
                this.f12616j = null;
                this.f12617k.m1501f();
                c0939l = c0939l2;
            } else {
                c3485j = null;
                c3486k = null;
            }
        }
        try {
            this.f12607a.m1483p(this, i8, str);
            if (c0939l != null) {
                this.f12607a.m1482o(this, i8, str);
            }
        } finally {
            if (c0939l != null) {
                AbstractC0387c.m934d(c0939l);
            }
            if (c3485j != null) {
                AbstractC0387c.m934d(c3485j);
            }
            if (c3486k != null) {
                AbstractC0387c.m934d(c3486k);
            }
        }
    }

    /* renamed from: g */
    public final synchronized void m6289g(C3591m c3591m) {
        try {
            AbstractC5444k.m9028h(c3591m, "payload");
            if (!this.f12626t && (!this.f12623q || !this.f12621o.isEmpty())) {
                this.f12620n.add(c3591m);
                m6290h();
            }
        } finally {
        }
    }

    /* renamed from: h */
    public final void m6290h() {
        byte[] bArr = AbstractC0387c.f1313a;
        C3481f c3481f = this.f12614h;
        if (c3481f != null) {
            this.f12617k.m1499c(c3481f, 0L);
        }
    }

    /* renamed from: i */
    public final boolean m6291i(String str) {
        C3591m c3591m = C3591m.f12992p;
        C3591m m5107l = C2792A.m5107l(str);
        synchronized (this) {
            if (!this.f12626t && !this.f12623q) {
                long j8 = this.f12622p;
                byte[] bArr = m5107l.f12993m;
                if (bArr.length + j8 > 16777216) {
                    m6284b(1001, null);
                    return false;
                }
                this.f12622p = j8 + bArr.length;
                this.f12621o.add(new C3480e(m5107l));
                m6290h();
                return true;
            }
            return false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x00d4, code lost:
    
        if (r2 < 3000) goto L57;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007b A[Catch: all -> 0x0087, TRY_ENTER, TryCatch #1 {all -> 0x0087, blocks: (B:20:0x007b, B:28:0x008a, B:30:0x008e, B:31:0x009b, B:34:0x00a7, B:38:0x00ab, B:39:0x00ac, B:40:0x00ad, B:42:0x00b1, B:52:0x00d6, B:54:0x00fa, B:56:0x0104, B:57:0x0107, B:61:0x0112, B:63:0x0116, B:66:0x012f, B:67:0x0131, B:68:0x0132, B:69:0x013b, B:74:0x00ea, B:75:0x013c, B:76:0x0141, B:33:0x009c, B:60:0x010f), top: B:18:0x0079, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0120 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0125 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x012a A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008a A[Catch: all -> 0x0087, TryCatch #1 {all -> 0x0087, blocks: (B:20:0x007b, B:28:0x008a, B:30:0x008e, B:31:0x009b, B:34:0x00a7, B:38:0x00ab, B:39:0x00ac, B:40:0x00ad, B:42:0x00b1, B:52:0x00d6, B:54:0x00fa, B:56:0x0104, B:57:0x0107, B:61:0x0112, B:63:0x0116, B:66:0x012f, B:67:0x0131, B:68:0x0132, B:69:0x013b, B:74:0x00ea, B:75:0x013c, B:76:0x0141, B:33:0x009c, B:60:0x010f), top: B:18:0x0079, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00fa A[Catch: all -> 0x0087, TryCatch #1 {all -> 0x0087, blocks: (B:20:0x007b, B:28:0x008a, B:30:0x008e, B:31:0x009b, B:34:0x00a7, B:38:0x00ab, B:39:0x00ac, B:40:0x00ad, B:42:0x00b1, B:52:0x00d6, B:54:0x00fa, B:56:0x0104, B:57:0x0107, B:61:0x0112, B:63:0x0116, B:66:0x012f, B:67:0x0131, B:68:0x0132, B:69:0x013b, B:74:0x00ea, B:75:0x013c, B:76:0x0141, B:33:0x009c, B:60:0x010f), top: B:18:0x0079, inners: #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0132 A[Catch: all -> 0x0087, TryCatch #1 {all -> 0x0087, blocks: (B:20:0x007b, B:28:0x008a, B:30:0x008e, B:31:0x009b, B:34:0x00a7, B:38:0x00ab, B:39:0x00ac, B:40:0x00ad, B:42:0x00b1, B:52:0x00d6, B:54:0x00fa, B:56:0x0104, B:57:0x0107, B:61:0x0112, B:63:0x0116, B:66:0x012f, B:67:0x0131, B:68:0x0132, B:69:0x013b, B:74:0x00ea, B:75:0x013c, B:76:0x0141, B:33:0x009c, B:60:0x010f), top: B:18:0x0079, inners: #2, #3 }] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [O7.k] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m6292j() {
        C0939l c0939l;
        Object obj;
        String str;
        ?? r8;
        int i8;
        ?? r72;
        synchronized (this) {
            try {
                if (this.f12626t) {
                    return false;
                }
                C3486k c3486k = this.f12616j;
                Object poll = this.f12620n.poll();
                String str2 = null;
                try {
                    if (poll == null) {
                        obj = this.f12621o.poll();
                        if (obj instanceof C3479d) {
                            i8 = this.f12624r;
                            str = this.f12625s;
                            if (i8 != -1) {
                                c0939l = this.f12619m;
                                this.f12619m = null;
                                C3485j c3485j = this.f12615i;
                                this.f12615i = null;
                                r8 = this.f12616j;
                                this.f12616j = null;
                                this.f12617k.m1501f();
                                r72 = c3485j;
                            } else {
                                ((C3479d) obj).getClass();
                                this.f12617k.m1499c(new C3481f(this, this.f12618l + " cancel"), TimeUnit.MILLISECONDS.toNanos(60000L));
                                c0939l = null;
                                r72 = 0;
                                r8 = null;
                            }
                            if (poll == null) {
                                AbstractC5444k.m9025e(c3486k);
                                c3486k.m6295b(10, (C3591m) poll);
                            } else if (obj instanceof C3480e) {
                                C3480e c3480e = (C3480e) obj;
                                AbstractC5444k.m9025e(c3486k);
                                c3480e.getClass();
                                c3486k.m6296c(c3480e.f12601a);
                                synchronized (this) {
                                    this.f12622p -= c3480e.f12601a.f12993m.length;
                                }
                            } else {
                                if (!(obj instanceof C3479d)) {
                                    throw new AssertionError();
                                }
                                C3479d c3479d = (C3479d) obj;
                                AbstractC5444k.m9025e(c3486k);
                                int i9 = c3479d.f12599a;
                                C3591m c3591m = c3479d.f12600b;
                                C3591m c3591m2 = C3591m.f12992p;
                                if (i9 >= 1000 && i9 < 5000) {
                                    if (1004 <= i9) {
                                        if (i9 < 1007) {
                                            str2 = "Code " + i9 + " is reserved and may not be used.";
                                            if (str2 != null) {
                                                throw new IllegalArgumentException(str2.toString());
                                            }
                                            C3588j c3588j = new C3588j();
                                            c3588j.m6663d0(i9);
                                            if (c3591m != null) {
                                                c3588j.m6654W(c3591m);
                                            }
                                            try {
                                                c3486k.m6295b(8, c3588j.m6641B(c3588j.f12991n));
                                                if (c0939l != null) {
                                                    C0629r c0629r = this.f12607a;
                                                    AbstractC5444k.m9025e(str);
                                                    c0629r.m1482o(this, i8, str);
                                                }
                                            } finally {
                                                c3486k.f12656t = true;
                                            }
                                        }
                                    }
                                    if (1015 <= i9) {
                                    }
                                    if (str2 != null) {
                                    }
                                }
                                str2 = "Code must be in range [1000,5000): " + i9;
                                if (str2 != null) {
                                }
                            }
                            return true;
                        }
                        if (obj == null) {
                            return false;
                        }
                        c0939l = null;
                        str = null;
                    } else {
                        c0939l = null;
                        obj = null;
                        str = null;
                    }
                    if (poll == null) {
                    }
                    return true;
                } finally {
                    if (c0939l != null) {
                        AbstractC0387c.m934d(c0939l);
                    }
                    if (r72 != 0) {
                        AbstractC0387c.m934d(r72);
                    }
                    if (r8 != null) {
                        AbstractC0387c.m934d(r8);
                    }
                }
                String str3 = str;
                r8 = str3;
                i8 = -1;
                r72 = str3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
