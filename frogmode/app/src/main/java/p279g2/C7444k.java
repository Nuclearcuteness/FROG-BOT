package p279g2;

import java.util.HashMap;
import java.util.Iterator;
import p003A2.C0031B0;
import p003A2.C0039H;
import p029D2.InterfaceC0583x;
import p037E2.C0723e;
import p129P.AbstractC3489c;
import p172U1.AbstractC4706p0;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p288h2.C7557r;

/* renamed from: g2.k */
/* loaded from: classes3.dex */
public final class C7444k implements InterfaceC7413O {

    /* renamed from: a */
    public final C0723e f30652a;

    /* renamed from: b */
    public final long f30653b;

    /* renamed from: c */
    public final long f30654c;

    /* renamed from: d */
    public final long f30655d;

    /* renamed from: e */
    public final long f30656e;

    /* renamed from: f */
    public final int f30657f;

    /* renamed from: g */
    public final long f30658g;

    /* renamed from: h */
    public final HashMap f30659h;

    /* renamed from: i */
    public long f30660i;

    public C7444k(C0723e c0723e, int i8, int i9, int i10, int i11, int i12) {
        m12940k(i10, 0, "bufferForPlaybackMs", "0");
        m12940k(i11, 0, "bufferForPlaybackAfterRebufferMs", "0");
        m12940k(i8, i10, "minBufferMs", "bufferForPlaybackMs");
        m12940k(i8, i11, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        m12940k(i9, i8, "maxBufferMs", "minBufferMs");
        m12940k(0, 0, "backBufferDurationMs", "0");
        this.f30652a = c0723e;
        this.f30653b = AbstractC5617G.m9277V(i8);
        this.f30654c = AbstractC5617G.m9277V(i9);
        this.f30655d = AbstractC5617G.m9277V(i10);
        this.f30656e = AbstractC5617G.m9277V(i11);
        this.f30657f = i12;
        this.f30658g = AbstractC5617G.m9277V(0);
        this.f30659h = new HashMap();
        this.f30660i = -1L;
    }

    /* renamed from: k */
    public static void m12940k(int i8, int i9, String str, String str2) {
        AbstractC3489c.m6488y(str + " cannot be less than " + str2, i8 >= i9);
    }

    @Override // p279g2.InterfaceC7413O
    /* renamed from: a */
    public final void mo5956a(C7557r c7557r) {
        HashMap hashMap = this.f30659h;
        if (hashMap.remove(c7557r) != null) {
            m12942m();
        }
        if (hashMap.isEmpty()) {
            this.f30660i = -1L;
        }
    }

    @Override // p279g2.InterfaceC7413O
    /* renamed from: b */
    public final long mo5957b(C7557r c7557r) {
        return this.f30658g;
    }

    @Override // p279g2.InterfaceC7413O
    /* renamed from: c */
    public final boolean mo5958c(C7412N c7412n) {
        int i8;
        C7442j c7442j = (C7442j) this.f30659h.get(c7412n.f30477a);
        c7442j.getClass();
        C0723e c0723e = this.f30652a;
        synchronized (c0723e) {
            i8 = c0723e.f2522d * c0723e.f2520b;
        }
        boolean z8 = i8 >= m12941l();
        long j8 = this.f30654c;
        long j9 = this.f30653b;
        float f8 = c7412n.f30479c;
        if (f8 > 1.0f) {
            j9 = Math.min(AbstractC5617G.m9260E(f8, j9), j8);
        }
        long max = Math.max(j9, 500000L);
        long j10 = c7412n.f30478b;
        if (j10 < max) {
            c7442j.f30644a = !z8;
            if (z8 && j10 < 500000) {
                AbstractC5622e.m9364k("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j10 >= j8 || z8) {
            c7442j.f30644a = false;
        }
        return c7442j.f30644a;
    }

    @Override // p279g2.InterfaceC7413O
    /* renamed from: d */
    public final boolean mo5959d(C7412N c7412n) {
        int i8;
        long m9263H = AbstractC5617G.m9263H(c7412n.f30479c, c7412n.f30478b);
        long j8 = c7412n.f30480d ? this.f30656e : this.f30655d;
        long j9 = c7412n.f30481e;
        if (j9 != -9223372036854775807L) {
            j8 = Math.min(j9 / 2, j8);
        }
        if (j8 <= 0 || m9263H >= j8) {
            return true;
        }
        C0723e c0723e = this.f30652a;
        synchronized (c0723e) {
            i8 = c0723e.f2522d * c0723e.f2520b;
        }
        return i8 >= m12941l();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p279g2.InterfaceC7413O
    /* renamed from: e */
    public final void mo5960e(C7412N c7412n, C0031B0 c0031b0, InterfaceC0583x[] interfaceC0583xArr) {
        C7442j c7442j = (C7442j) this.f30659h.get(c7412n.f30477a);
        c7442j.getClass();
        int i8 = this.f30657f;
        if (i8 == -1) {
            int length = interfaceC0583xArr.length;
            int i9 = 0;
            int i10 = 0;
            while (true) {
                int i11 = 13107200;
                if (i9 < length) {
                    InterfaceC0583x interfaceC0583x = interfaceC0583xArr[i9];
                    if (interfaceC0583x != null) {
                        switch (interfaceC0583x.mo145l().f18451c) {
                            case -2:
                                i11 = 0;
                                i10 += i11;
                                break;
                            case -1:
                            case 1:
                                i10 += i11;
                                break;
                            case 0:
                                i11 = 144310272;
                                i10 += i11;
                                break;
                            case 2:
                                i11 = 131072000;
                                i10 += i11;
                                break;
                            case 3:
                            case 5:
                            case 6:
                                i11 = 131072;
                                i10 += i11;
                                break;
                            case 4:
                                i11 = 26214400;
                                i10 += i11;
                                break;
                            default:
                                throw new IllegalArgumentException();
                        }
                    }
                    i9++;
                } else {
                    i8 = Math.max(13107200, i10);
                }
            }
        }
        c7442j.f30645b = i8;
        m12942m();
    }

    @Override // p279g2.InterfaceC7413O
    /* renamed from: f */
    public final boolean mo5961f(AbstractC4706p0 abstractC4706p0, C0039H c0039h, long j8) {
        Iterator it = this.f30659h.values().iterator();
        while (it.hasNext()) {
            if (((C7442j) it.next()).f30644a) {
                return false;
            }
        }
        return true;
    }

    @Override // p279g2.InterfaceC7413O
    /* renamed from: g */
    public final C0723e mo5962g() {
        return this.f30652a;
    }

    @Override // p279g2.InterfaceC7413O
    /* renamed from: h */
    public final void mo5963h(C7557r c7557r) {
        long id = Thread.currentThread().getId();
        long j8 = this.f30660i;
        AbstractC3489c.m6425E("Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).", j8 == -1 || j8 == id);
        this.f30660i = id;
        HashMap hashMap = this.f30659h;
        if (!hashMap.containsKey(c7557r)) {
            hashMap.put(c7557r, new C7442j());
        }
        C7442j c7442j = (C7442j) hashMap.get(c7557r);
        c7442j.getClass();
        int i8 = this.f30657f;
        if (i8 == -1) {
            i8 = 13107200;
        }
        c7442j.f30645b = i8;
        c7442j.f30644a = false;
    }

    @Override // p279g2.InterfaceC7413O
    /* renamed from: i */
    public final boolean mo5964i(C7557r c7557r) {
        return false;
    }

    @Override // p279g2.InterfaceC7413O
    /* renamed from: j */
    public final void mo5965j(C7557r c7557r) {
        if (this.f30659h.remove(c7557r) != null) {
            m12942m();
        }
    }

    /* renamed from: l */
    public final int m12941l() {
        Iterator it = this.f30659h.values().iterator();
        int i8 = 0;
        while (it.hasNext()) {
            i8 += ((C7442j) it.next()).f30645b;
        }
        return i8;
    }

    /* renamed from: m */
    public final void m12942m() {
        if (!this.f30659h.isEmpty()) {
            this.f30652a.m1585a(m12941l());
            return;
        }
        C0723e c0723e = this.f30652a;
        synchronized (c0723e) {
            if (c0723e.f2519a) {
                c0723e.m1585a(0);
            }
        }
    }
}
