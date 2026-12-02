package p003A2;

import android.net.Uri;
import android.support.v4.media.session.C6062z;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.Map;
import p037E2.InterfaceC0730l;
import p072I2.C1740l;
import p072I2.C1747s;
import p072I2.InterfaceC1724I;
import p072I2.InterfaceC1743o;
import p129P.AbstractC3489c;
import p181V1.AbstractC4881d;
import p182V2.C4893b;
import p199X1.C5625h;
import p225a2.C5872G;
import p225a2.C5889m;
import p225a2.InterfaceC5884h;
import p237b3.C6341d;

/* renamed from: A2.a0 */
/* loaded from: classes3.dex */
public final class C0058a0 implements InterfaceC0730l {

    /* renamed from: m */
    public final Uri f141m;

    /* renamed from: n */
    public final C5872G f142n;

    /* renamed from: o */
    public final C6062z f143o;

    /* renamed from: p */
    public final C0066e0 f144p;

    /* renamed from: q */
    public final C5625h f145q;

    /* renamed from: s */
    public volatile boolean f147s;

    /* renamed from: u */
    public long f149u;

    /* renamed from: v */
    public C5889m f150v;

    /* renamed from: w */
    public InterfaceC1724I f151w;

    /* renamed from: x */
    public boolean f152x;

    /* renamed from: y */
    public final /* synthetic */ C0066e0 f153y;

    /* renamed from: r */
    public final C1747s f146r = new C1747s();

    /* renamed from: t */
    public boolean f148t = true;

    public C0058a0(C0066e0 c0066e0, Uri uri, InterfaceC5884h interfaceC5884h, C6062z c6062z, C0066e0 c0066e02, C5625h c5625h) {
        this.f153y = c0066e0;
        this.f141m = uri;
        this.f142n = new C5872G(interfaceC5884h);
        this.f143o = c6062z;
        this.f144p = c0066e02;
        this.f145q = c5625h;
        C0105y.f406d.getAndIncrement();
        this.f150v = m174a(0L);
    }

    /* renamed from: a */
    public final C5889m m174a(long j8) {
        Map map = Collections.EMPTY_MAP;
        String str = this.f153y.f212u;
        Map map2 = C0066e0.f174c0;
        Uri uri = this.f141m;
        AbstractC3489c.m6428H(uri, "The uri must be set.");
        return new C5889m(uri, 0L, 1, null, map2, j8, -1L, str, 6);
    }

    @Override // p037E2.InterfaceC0730l
    /* renamed from: d */
    public final void mo175d() {
        InterfaceC5884h interfaceC5884h;
        InterfaceC1743o interfaceC1743o;
        int i8;
        int i9 = 0;
        while (i9 == 0 && !this.f147s) {
            try {
                long j8 = this.f146r.f6238a;
                C5889m m174a = m174a(j8);
                this.f150v = m174a;
                long mo346w = this.f142n.mo346w(m174a);
                if (this.f147s) {
                    if (i9 != 1 && this.f143o.m10073G() != -1) {
                        this.f146r.f6238a = this.f143o.m10073G();
                    }
                    AbstractC4881d.m8105i(this.f142n);
                    return;
                }
                if (mo346w != -1) {
                    mo346w += j8;
                    C0066e0 c0066e0 = this.f153y;
                    c0066e0.f179D.post(new RunnableC0055Y(c0066e0, 0));
                }
                long j9 = mo346w;
                this.f153y.f181F = C4893b.m8152d(this.f142n.f23123m.mo344r());
                C5872G c5872g = this.f142n;
                C4893b c4893b = this.f153y.f181F;
                if (c4893b == null || (i8 = c4893b.f19577f) == -1) {
                    interfaceC5884h = c5872g;
                } else {
                    interfaceC5884h = new C0103x(c5872g, i8, this);
                    C0066e0 c0066e02 = this.f153y;
                    c0066e02.getClass();
                    InterfaceC1724I m235D = c0066e02.m235D(new C0062c0(0, true));
                    this.f151w = m235D;
                    m235D.mo298f(C0066e0.f175d0);
                }
                this.f143o.m10080N(interfaceC5884h, this.f141m, this.f142n.f23123m.mo344r(), j8, j9, this.f144p);
                if (this.f153y.f181F != null && (interfaceC1743o = (InterfaceC1743o) this.f143o.f24122o) != null) {
                    InterfaceC1743o mo329d = interfaceC1743o.mo329d();
                    if (mo329d instanceof C6341d) {
                        ((C6341d) mo329d).f25626r = true;
                    }
                }
                if (this.f148t) {
                    C6062z c6062z = this.f143o;
                    long j10 = this.f149u;
                    InterfaceC1743o interfaceC1743o2 = (InterfaceC1743o) c6062z.f24122o;
                    interfaceC1743o2.getClass();
                    interfaceC1743o2.mo328b(j8, j10);
                    this.f148t = false;
                }
                while (i9 == 0 && !this.f147s) {
                    try {
                        this.f145q.m9371a();
                        C6062z c6062z2 = this.f143o;
                        C1747s c1747s = this.f146r;
                        InterfaceC1743o interfaceC1743o3 = (InterfaceC1743o) c6062z2.f24122o;
                        interfaceC1743o3.getClass();
                        C1740l c1740l = (C1740l) c6062z2.f24123p;
                        c1740l.getClass();
                        i9 = interfaceC1743o3.mo333m(c1740l, c1747s);
                        long m10073G = this.f143o.m10073G();
                        if (m10073G > this.f153y.f213v + j8) {
                            this.f145q.m9375e();
                            C0066e0 c0066e03 = this.f153y;
                            c0066e03.f179D.post(c0066e03.f178C);
                            j8 = m10073G;
                        }
                    } catch (InterruptedException unused) {
                        throw new InterruptedIOException();
                    }
                }
                if (i9 == 1) {
                    i9 = 0;
                } else if (this.f143o.m10073G() != -1) {
                    this.f146r.f6238a = this.f143o.m10073G();
                }
                AbstractC4881d.m8105i(this.f142n);
            } catch (Throwable th) {
                if (i9 != 1 && this.f143o.m10073G() != -1) {
                    this.f146r.f6238a = this.f143o.m10073G();
                }
                AbstractC4881d.m8105i(this.f142n);
                throw th;
            }
        }
    }

    @Override // p037E2.InterfaceC0730l
    /* renamed from: k */
    public final void mo176k() {
        this.f147s = true;
    }
}
