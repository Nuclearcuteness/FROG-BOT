package p411v3;

import android.media.metrics.LogSessionId;
import android.util.Pair;
import android.view.Surface;
import p064H2.C1426f;
import p129P.AbstractC3489c;
import p134P5.C3540c;
import p172U1.AbstractC4668T;
import p172U1.C4689h;
import p172U1.C4694j0;
import p172U1.C4709r;
import p172U1.C4711s;
import p199X1.AbstractC5622e;
import p270f2.AbstractC7128h;
import p301i6.AbstractC8318Q;
import p301i6.C8354n0;
import p304j$.util.Objects;

/* renamed from: v3.o0 */
/* loaded from: classes3.dex */
public final class C11519o0 {

    /* renamed from: a */
    public final InterfaceC11510k f49034a;

    /* renamed from: b */
    public final C4711s f49035b;

    /* renamed from: c */
    public final C8354n0 f49036c;

    /* renamed from: d */
    public final AbstractC8318Q f49037d;

    /* renamed from: e */
    public final C11501f0 f49038e;

    /* renamed from: f */
    public final C3540c f49039f;

    /* renamed from: g */
    public final String f49040g;

    /* renamed from: h */
    public final int f49041h;

    /* renamed from: i */
    public final LogSessionId f49042i;

    /* renamed from: j */
    public C4694j0 f49043j;

    /* renamed from: k */
    public volatile C11520p f49044k;

    /* renamed from: l */
    public volatile int f49045l;

    /* renamed from: m */
    public volatile boolean f49046m;

    public C11519o0(InterfaceC11510k interfaceC11510k, C4711s c4711s, C8354n0 c8354n0, AbstractC8318Q abstractC8318Q, C11501f0 c11501f0, C3540c c3540c, LogSessionId logSessionId) {
        C4689h c4689h = c4711s.f18538D;
        AbstractC3489c.m6489z(c4689h != null);
        this.f49034a = interfaceC11510k;
        this.f49035b = c4711s;
        this.f49036c = c8354n0;
        this.f49037d = abstractC8318Q;
        this.f49038e = c11501f0;
        this.f49039f = c3540c;
        this.f49042i = logSessionId;
        String str = c4711s.f18564n;
        str.getClass();
        String str2 = c11501f0.f48874c;
        String str3 = "video/hevc";
        if (str2 != null) {
            str = str2;
        } else if (AbstractC4668T.m7739n(str)) {
            str = "video/hevc";
        }
        int i8 = c11501f0.f48875d;
        if (i8 == 0 && C4689h.m7773g(c4689h) && AbstractC11473I.m18717f(str, c4689h).isEmpty()) {
            if (AbstractC11473I.m18717f("video/hevc", c4689h).isEmpty()) {
                i8 = 2;
            }
            Pair create = Pair.create(str3, Integer.valueOf(i8));
            this.f49040g = (String) create.first;
            this.f49041h = ((Integer) create.second).intValue();
        }
        str3 = str;
        Pair create2 = Pair.create(str3, Integer.valueOf(i8));
        this.f49040g = (String) create2.first;
        this.f49041h = ((Integer) create2.second).intValue();
    }

    /* renamed from: a */
    public final C4694j0 m18790a(int i8, int i9) {
        C4689h c4689h;
        if (this.f49046m) {
            return null;
        }
        C4694j0 c4694j0 = this.f49043j;
        if (c4694j0 != null) {
            return c4694j0;
        }
        if (i8 < i9) {
            this.f49045l = 90;
            i9 = i8;
            i8 = i9;
        }
        if (this.f49035b.f18576z % 180 == this.f49045l % 180) {
            this.f49045l = this.f49035b.f18576z;
        }
        if (!this.f49036c.contains(Integer.valueOf(this.f49045l))) {
            int i10 = (this.f49045l + 180) % 360;
            if (this.f49036c.contains(Integer.valueOf(i10))) {
                this.f49045l = i10;
            } else {
                this.f49045l = ((Integer) this.f49036c.get(0)).intValue();
                int i11 = i9;
                i9 = i8;
                i8 = i11;
            }
        }
        C4709r c4709r = new C4709r();
        c4709r.f18487t = i8;
        c4709r.f18488u = i9;
        c4709r.f18492y = 0;
        c4709r.f18491x = this.f49035b.f18575y;
        c4709r.f18480m = AbstractC4668T.m7742q(this.f49040g);
        C4711s c4711s = this.f49035b;
        if (C4689h.m7773g(c4711s.f18538D) && this.f49041h != 0) {
            c4689h = C4689h.f18339h;
        } else if (C4689h.f18340i.equals(c4711s.f18538D)) {
            c4689h = C4689h.f18339h;
        } else {
            c4689h = c4711s.f18538D;
            c4689h.getClass();
        }
        c4709r.f18456C = c4689h;
        c4709r.f18477j = this.f49035b.f18561k;
        C4711s c4711s2 = new C4711s(c4709r);
        InterfaceC11510k interfaceC11510k = this.f49034a;
        C4709r m7810a = c4711s2.m7810a();
        m7810a.f18480m = AbstractC4668T.m7742q(AbstractC11491a0.m18744i(c4711s2, this.f49037d));
        this.f49044k = interfaceC11510k.mo16233i(new C4711s(m7810a), this.f49042i);
        C4711s c4711s3 = this.f49044k.f49049c;
        C3540c c3540c = this.f49039f;
        C11501f0 c11501f0 = this.f49038e;
        boolean z8 = this.f49045l != 0;
        int i12 = this.f49041h;
        C1426f m18753a = c11501f0.m18753a();
        if (c11501f0.f48875d != i12) {
            m18753a.f4956c = i12;
        }
        if (!Objects.equals(c4711s2.f18564n, c4711s3.f18564n)) {
            m18753a.m3129v(c4711s3.f18564n);
        }
        if (z8) {
            int i13 = c4711s2.f18571u;
            int i14 = c4711s3.f18571u;
            if (i13 != i14) {
                m18753a.f4955b = i14;
            }
        } else {
            int i15 = c4711s2.f18572v;
            int i16 = c4711s3.f18572v;
            if (i15 != i16) {
                m18753a.f4955b = i16;
            }
        }
        c3540c.m6526j(m18753a.m3110b());
        Surface surface = this.f49044k.f49051e;
        AbstractC3489c.m6427G(surface);
        this.f49043j = new C4694j0(surface, c4711s3.f18571u, c4711s3.f18572v, this.f49045l, true);
        if (this.f49046m) {
            this.f49044k.m18800i();
        }
        return this.f49043j;
    }

    /* renamed from: b */
    public final void m18791b() {
        if (this.f49044k != null) {
            C11520p c11520p = this.f49044k;
            if (!c11520p.f49055i.get()) {
                try {
                    Thread.sleep(30L);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
            AbstractC7128h.m12461a(c11520p.f49053g, c11520p.f49054h);
            try {
                c11520p.f49050d.signalEndOfInputStream();
            } catch (RuntimeException e3) {
                AbstractC5622e.m9356c("DefaultCodec", "MediaCodec error", e3);
                throw c11520p.m18793b(e3);
            }
        }
    }
}
