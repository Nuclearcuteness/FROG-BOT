package p236b2;

import android.net.Uri;
import java.io.InterruptedIOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p095L.C2770w;
import p129P.AbstractC3489c;
import p159S4.AbstractC4069E1;
import p199X1.AbstractC5617G;
import p225a2.C5867B;
import p225a2.C5873H;
import p225a2.C5886j;
import p225a2.C5888l;
import p225a2.C5889m;
import p225a2.C5896t;
import p225a2.InterfaceC5874I;
import p225a2.InterfaceC5884h;

/* renamed from: b2.f */
/* loaded from: classes3.dex */
public final class C6320f implements InterfaceC5884h {

    /* renamed from: A */
    public long f25521A;

    /* renamed from: B */
    public C6337w f25522B;

    /* renamed from: C */
    public boolean f25523C;

    /* renamed from: D */
    public boolean f25524D;

    /* renamed from: E */
    public long f25525E;

    /* renamed from: m */
    public final InterfaceC6316b f25526m;

    /* renamed from: n */
    public final C5896t f25527n;

    /* renamed from: o */
    public final C5873H f25528o;

    /* renamed from: p */
    public final InterfaceC5884h f25529p;

    /* renamed from: q */
    public final C6324j f25530q;

    /* renamed from: r */
    public final boolean f25531r;

    /* renamed from: s */
    public final boolean f25532s;

    /* renamed from: t */
    public final boolean f25533t;

    /* renamed from: u */
    public Uri f25534u;

    /* renamed from: v */
    public C5889m f25535v;

    /* renamed from: w */
    public C5889m f25536w;

    /* renamed from: x */
    public InterfaceC5884h f25537x;

    /* renamed from: y */
    public long f25538y;

    /* renamed from: z */
    public long f25539z;

    public C6320f(InterfaceC6316b interfaceC6316b, InterfaceC5884h interfaceC5884h, C5896t c5896t, C6318d c6318d, int i8) {
        C6324j c6324j = C6324j.f25545a;
        this.f25526m = interfaceC6316b;
        this.f25527n = c5896t;
        this.f25530q = c6324j;
        this.f25531r = (i8 & 1) != 0;
        this.f25532s = (i8 & 2) != 0;
        this.f25533t = (i8 & 4) != 0;
        if (interfaceC5884h != null) {
            this.f25529p = interfaceC5884h;
            this.f25528o = c6318d != null ? new C5873H(interfaceC5884h, c6318d) : null;
        } else {
            this.f25529p = C5867B.f23113m;
            this.f25528o = null;
        }
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: D */
    public final Uri mo342D() {
        return this.f25534u;
    }

    @Override // p172U1.InterfaceC4691i
    /* renamed from: N */
    public final int mo343N(byte[] bArr, int i8, int i9) {
        int i10;
        long j8;
        C5896t c5896t = this.f25527n;
        if (i9 == 0) {
            return 0;
        }
        if (this.f25521A == 0) {
            return -1;
        }
        C5889m c5889m = this.f25535v;
        c5889m.getClass();
        C5889m c5889m2 = this.f25536w;
        c5889m2.getClass();
        try {
            if (this.f25539z >= this.f25525E) {
                m10887b(c5889m, true);
            }
            InterfaceC5884h interfaceC5884h = this.f25537x;
            interfaceC5884h.getClass();
            int mo343N = interfaceC5884h.mo343N(bArr, i8, i9);
            if (mo343N != -1) {
                long j9 = mo343N;
                this.f25539z += j9;
                this.f25538y += j9;
                long j10 = this.f25521A;
                if (j10 == -1) {
                    return mo343N;
                }
                this.f25521A = j10 - j9;
                return mo343N;
            }
            InterfaceC5884h interfaceC5884h2 = this.f25537x;
            if (!(interfaceC5884h2 == c5896t)) {
                j8 = -1;
                long j11 = c5889m2.f23185g;
                if (j11 != -1) {
                    i10 = mo343N;
                    if (this.f25538y < j11) {
                    }
                } else {
                    i10 = mo343N;
                }
                String str = c5889m.f23186h;
                String str2 = AbstractC5617G.f22445a;
                this.f25521A = 0L;
                if (!(interfaceC5884h2 == this.f25528o)) {
                    return i10;
                }
                C2770w c2770w = new C2770w(26);
                c2770w.m5051i(Long.valueOf(this.f25539z), "exo_len");
                ((C6336v) this.f25526m).m10918c(str, c2770w);
                return i10;
            }
            i10 = mo343N;
            j8 = -1;
            long j12 = this.f25521A;
            if (j12 <= 0 && j12 != j8) {
                return i10;
            }
            m10886a();
            m10887b(c5889m, false);
            return mo343N(bArr, i8, i9);
        } catch (Throwable th) {
            if (this.f25537x == c5896t || (th instanceof C6315a)) {
                this.f25523C = true;
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final void m10886a() {
        InterfaceC6316b interfaceC6316b = this.f25526m;
        InterfaceC5884h interfaceC5884h = this.f25537x;
        if (interfaceC5884h == null) {
            return;
        }
        try {
            interfaceC5884h.close();
        } finally {
            this.f25536w = null;
            this.f25537x = null;
            C6337w c6337w = this.f25522B;
            if (c6337w != null) {
                ((C6336v) interfaceC6316b).m10926m(c6337w);
                this.f25522B = null;
            }
        }
    }

    /* renamed from: b */
    public final void m10887b(C5889m c5889m, boolean z8) {
        C6337w m10931r;
        C5889m m9748a;
        InterfaceC5884h interfaceC5884h;
        String str = c5889m.f23186h;
        String str2 = AbstractC5617G.f22445a;
        if (this.f25524D) {
            m10931r = null;
        } else if (this.f25531r) {
            try {
                InterfaceC6316b interfaceC6316b = this.f25526m;
                long j8 = this.f25539z;
                long j9 = this.f25521A;
                C6336v c6336v = (C6336v) interfaceC6316b;
                synchronized (c6336v) {
                    c6336v.m10919d();
                    while (true) {
                        m10931r = c6336v.m10931r(j8, j9, str);
                        if (m10931r != null) {
                            break;
                        } else {
                            c6336v.wait();
                        }
                    }
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            m10931r = ((C6336v) this.f25526m).m10931r(this.f25539z, this.f25521A, str);
        }
        if (m10931r == null) {
            interfaceC5884h = this.f25529p;
            C5888l m9750a = c5889m.m9750a();
            m9750a.f23175f = this.f25539z;
            m9750a.f23176g = this.f25521A;
            m9748a = m9750a.m9748a();
        } else if (m10931r.f25549p) {
            Uri fromFile = Uri.fromFile(m10931r.f25550q);
            long j10 = m10931r.f25547n;
            long j11 = this.f25539z - j10;
            long j12 = m10931r.f25548o - j11;
            long j13 = this.f25521A;
            if (j13 != -1) {
                j12 = Math.min(j12, j13);
            }
            C5888l m9750a2 = c5889m.m9750a();
            m9750a2.f23170a = fromFile;
            m9750a2.f23171b = j10;
            m9750a2.f23175f = j11;
            m9750a2.f23176g = j12;
            m9748a = m9750a2.m9748a();
            interfaceC5884h = this.f25527n;
        } else {
            long j14 = m10931r.f25548o;
            if (j14 == -1) {
                j14 = this.f25521A;
            } else {
                long j15 = this.f25521A;
                if (j15 != -1) {
                    j14 = Math.min(j14, j15);
                }
            }
            C5888l m9750a3 = c5889m.m9750a();
            m9750a3.f23175f = this.f25539z;
            m9750a3.f23176g = j14;
            m9748a = m9750a3.m9748a();
            interfaceC5884h = this.f25528o;
            if (interfaceC5884h == null) {
                interfaceC5884h = this.f25529p;
                ((C6336v) this.f25526m).m10926m(m10931r);
                m10931r = null;
            }
        }
        this.f25525E = (this.f25524D || interfaceC5884h != this.f25529p) ? Long.MAX_VALUE : this.f25539z + 102400;
        if (z8) {
            AbstractC3489c.m6426F(this.f25537x == this.f25529p);
            if (interfaceC5884h == this.f25529p) {
                return;
            }
            try {
                m10886a();
            } catch (Throwable th) {
                if (!m10931r.f25549p) {
                    ((C6336v) this.f25526m).m10926m(m10931r);
                }
                throw th;
            }
        }
        if (m10931r != null && !m10931r.f25549p) {
            this.f25522B = m10931r;
        }
        this.f25537x = interfaceC5884h;
        this.f25536w = m9748a;
        this.f25538y = 0L;
        long mo346w = interfaceC5884h.mo346w(m9748a);
        C2770w c2770w = new C2770w(26);
        if (m9748a.f23185g == -1 && mo346w != -1) {
            this.f25521A = mo346w;
            c2770w.m5051i(Long.valueOf(this.f25539z + mo346w), "exo_len");
        }
        if (!(this.f25537x == this.f25527n)) {
            Uri mo342D = interfaceC5884h.mo342D();
            this.f25534u = mo342D;
            Uri uri = c5889m.f23179a.equals(mo342D) ? null : this.f25534u;
            if (uri == null) {
                ((ArrayList) c2770w.f9799o).add("exo_redir");
                ((HashMap) c2770w.f9798n).remove("exo_redir");
            } else {
                c2770w.m5051i(uri.toString(), "exo_redir");
            }
        }
        if (this.f25537x == this.f25528o) {
            ((C6336v) this.f25526m).m10918c(str, c2770w);
        }
    }

    @Override // p225a2.InterfaceC5884h
    public final void close() {
        this.f25535v = null;
        this.f25534u = null;
        this.f25539z = 0L;
        try {
            m10886a();
        } catch (Throwable th) {
            if (this.f25537x == this.f25527n || (th instanceof C6315a)) {
                this.f25523C = true;
            }
            throw th;
        }
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: r */
    public final Map mo344r() {
        return !(this.f25537x == this.f25527n) ? this.f25529p.mo344r() : Collections.EMPTY_MAP;
    }

    @Override // p225a2.InterfaceC5884h
    /* renamed from: s */
    public final void mo345s(InterfaceC5874I interfaceC5874I) {
        interfaceC5874I.getClass();
        this.f25527n.mo345s(interfaceC5874I);
        this.f25529p.mo345s(interfaceC5874I);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0067 A[Catch: all -> 0x006c, TryCatch #0 {all -> 0x006c, blocks: (B:3:0x0007, B:5:0x000f, B:7:0x0031, B:12:0x0044, B:15:0x0051, B:19:0x0061, B:21:0x0067, B:24:0x0094, B:27:0x00a0, B:28:0x009c, B:29:0x00a2, B:36:0x00b2, B:38:0x00ac, B:39:0x006e, B:41:0x0080, B:44:0x0088, B:45:0x008f, B:46:0x0056, B:51:0x003d), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0094 A[Catch: all -> 0x006c, TryCatch #0 {all -> 0x006c, blocks: (B:3:0x0007, B:5:0x000f, B:7:0x0031, B:12:0x0044, B:15:0x0051, B:19:0x0061, B:21:0x0067, B:24:0x0094, B:27:0x00a0, B:28:0x009c, B:29:0x00a2, B:36:0x00b2, B:38:0x00ac, B:39:0x006e, B:41:0x0080, B:44:0x0088, B:45:0x008f, B:46:0x0056, B:51:0x003d), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b2 A[Catch: all -> 0x006c, TRY_LEAVE, TryCatch #0 {all -> 0x006c, blocks: (B:3:0x0007, B:5:0x000f, B:7:0x0031, B:12:0x0044, B:15:0x0051, B:19:0x0061, B:21:0x0067, B:24:0x0094, B:27:0x00a0, B:28:0x009c, B:29:0x00a2, B:36:0x00b2, B:38:0x00ac, B:39:0x006e, B:41:0x0080, B:44:0x0088, B:45:0x008f, B:46:0x0056, B:51:0x003d), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006e A[Catch: all -> 0x006c, TryCatch #0 {all -> 0x006c, blocks: (B:3:0x0007, B:5:0x000f, B:7:0x0031, B:12:0x0044, B:15:0x0051, B:19:0x0061, B:21:0x0067, B:24:0x0094, B:27:0x00a0, B:28:0x009c, B:29:0x00a2, B:36:0x00b2, B:38:0x00ac, B:39:0x006e, B:41:0x0080, B:44:0x0088, B:45:0x008f, B:46:0x0056, B:51:0x003d), top: B:2:0x0007 }] */
    @Override // p225a2.InterfaceC5884h
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long mo346w(C5889m c5889m) {
        boolean z8;
        long j8;
        long j9;
        InterfaceC6316b interfaceC6316b = this.f25526m;
        try {
            String m10892a = this.f25530q.m10892a(c5889m);
            long j10 = c5889m.f23184f;
            C5888l m9750a = c5889m.m9750a();
            m9750a.f23177h = m10892a;
            C5889m m9748a = m9750a.m9748a();
            this.f25535v = m9748a;
            Uri uri = m9748a.f23179a;
            byte[] bArr = (byte[]) ((C6336v) interfaceC6316b).m10924k(m10892a).f25576b.get("exo_redir");
            Uri uri2 = null;
            String str = bArr != null ? new String(bArr, StandardCharsets.UTF_8) : null;
            if (str != null) {
                uri2 = Uri.parse(str);
            }
            if (uri2 != null) {
                uri = uri2;
            }
            this.f25534u = uri;
            this.f25539z = j10;
            boolean z9 = this.f25532s;
            long j11 = c5889m.f23185g;
            if ((!z9 || !this.f25523C) && (!this.f25533t || j11 != -1)) {
                z8 = false;
                this.f25524D = z8;
                if (z8) {
                    j8 = -1;
                    long m7225k = AbstractC4069E1.m7225k(((C6336v) interfaceC6316b).m10924k(m10892a));
                    this.f25521A = m7225k;
                    if (m7225k != -1) {
                        long j12 = m7225k - j10;
                        this.f25521A = j12;
                        if (j12 < 0) {
                            throw new C5886j(2008);
                        }
                    }
                } else {
                    this.f25521A = -1L;
                    j8 = -1;
                }
                if (j11 != j8) {
                    long j13 = this.f25521A;
                    this.f25521A = j13 == j8 ? j11 : Math.min(j13, j11);
                }
                j9 = this.f25521A;
                if (j9 <= 0 || j9 == j8) {
                    m10887b(m9748a, false);
                }
                return j11 == j8 ? j11 : this.f25521A;
            }
            z8 = true;
            this.f25524D = z8;
            if (z8) {
            }
            if (j11 != j8) {
            }
            j9 = this.f25521A;
            if (j9 <= 0) {
            }
            m10887b(m9748a, false);
            if (j11 == j8) {
            }
        } catch (Throwable th) {
            if (this.f25537x == this.f25527n || (th instanceof C6315a)) {
                this.f25523C = true;
            }
            throw th;
        }
    }
}
