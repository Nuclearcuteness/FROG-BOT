package p402u2;

import android.net.Uri;
import com.google.android.gms.internal.cast.AbstractC6581D;
import java.util.ArrayList;
import javax.net.SocketFactory;
import org.chromium.net.C10375b;
import p003A2.AbstractC0057a;
import p003A2.C0039H;
import p003A2.C0068f0;
import p003A2.C0096t0;
import p003A2.InterfaceC0037F;
import p037E2.C0723e;
import p172U1.AbstractC4663N;
import p172U1.AbstractC4706p0;
import p172U1.C4656H;
import p172U1.C4662M;
import p199X1.AbstractC5617G;
import p225a2.InterfaceC5874I;
import p358p.C10463l;

/* renamed from: u2.s */
/* loaded from: classes3.dex */
public final class C11247s extends AbstractC0057a {

    /* renamed from: A */
    public boolean f47837A;

    /* renamed from: B */
    public C4662M f47838B;

    /* renamed from: t */
    public final C10463l f47839t;

    /* renamed from: u */
    public final String f47840u = "AndroidXMedia3/1.8.1";

    /* renamed from: v */
    public final Uri f47841v;

    /* renamed from: w */
    public final SocketFactory f47842w;

    /* renamed from: x */
    public long f47843x;

    /* renamed from: y */
    public boolean f47844y;

    /* renamed from: z */
    public boolean f47845z;

    static {
        AbstractC4663N.m7716a("media3.exoplayer.rtsp");
    }

    public C11247s(C4662M c4662m, C10463l c10463l, SocketFactory socketFactory) {
        this.f47838B = c4662m;
        this.f47839t = c10463l;
        C4656H c4656h = c4662m.f18121b;
        c4656h.getClass();
        this.f47841v = m18460x(c4656h.f18070a);
        this.f47842w = socketFactory;
        this.f47843x = -9223372036854775807L;
        this.f47837A = true;
    }

    /* renamed from: x */
    public static Uri m18460x(Uri uri) {
        String scheme = uri.getScheme();
        if (scheme == null || !AbstractC6581D.m11792q("rtspt", scheme)) {
            return uri;
        }
        return Uri.parse("rtsp" + uri.toString().substring(5));
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: a */
    public final boolean mo50a(C4662M c4662m) {
        C4656H c4656h = c4662m.f18121b;
        return c4656h != null && m18460x(c4656h.f18070a).equals(this.f47841v);
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: c */
    public final InterfaceC0037F mo51c(C0039H c0039h, C0723e c0723e, long j8) {
        C10375b c10375b = new C10375b(16, this);
        return new C11245q(c0723e, this.f47839t, this.f47841v, c10375b, this.f47840u, this.f47842w);
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: i */
    public final synchronized C4662M mo63i() {
        return this.f47838B;
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: o */
    public final void mo65o(InterfaceC5874I interfaceC5874I) {
        m18461z();
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: r */
    public final void mo52r(InterfaceC0037F interfaceC0037F) {
        C11245q c11245q = (C11245q) interfaceC0037F;
        int i8 = 0;
        while (true) {
            ArrayList arrayList = c11245q.f47827q;
            if (i8 >= arrayList.size()) {
                AbstractC5617G.m9294g(c11245q.f47826p);
                c11245q.f47818D = true;
                return;
            }
            C11244p c11244p = (C11244p) arrayList.get(i8);
            if (!c11244p.f47813e) {
                c11244p.f47810b.m1598e(null);
                c11244p.f47811c.m287D();
                c11244p.f47813e = true;
            }
            i8++;
        }
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: w */
    public final synchronized void mo54w(C4662M c4662m) {
        this.f47838B = c4662m;
    }

    /* renamed from: z */
    public final void m18461z() {
        AbstractC4706p0 c0096t0 = new C0096t0(this.f47843x, this.f47844y, this.f47845z, mo63i());
        if (this.f47837A) {
            c0096t0 = new C0068f0(c0096t0, 1);
        }
        m170p(c0096t0);
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: l */
    public final void mo162l() {
    }

    @Override // p003A2.AbstractC0057a
    /* renamed from: t */
    public final void mo53t() {
    }
}
