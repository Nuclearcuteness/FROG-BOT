package p270f2;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.Surface;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import p026D.C0482E;
import p055G2.RunnableC1218c;
import p095L.C2770w;
import p129P.AbstractC3489c;
import p172U1.C4689h;
import p172U1.C4693j;
import p172U1.C4694j0;
import p172U1.C4709r;
import p172U1.C4711s;
import p172U1.C4719w;
import p172U1.C4724y0;
import p172U1.InterfaceC4649D0;
import p172U1.InterfaceC4653F0;
import p172U1.InterfaceC4655G0;
import p188W.AbstractC5147m;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p199X1.C5611A;
import p199X1.C5626i;
import p199X1.ThreadFactoryC5616F;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8354n0;
import p339m6.EnumC10198w;

/* renamed from: f2.Z */
/* loaded from: classes3.dex */
public final class C7113Z implements InterfaceC4655G0 {

    /* renamed from: a */
    public final Context f28596a;

    /* renamed from: b */
    public final C4689h f28597b;

    /* renamed from: c */
    public final C2770w f28598c;

    /* renamed from: d */
    public final C4693j f28599d;

    /* renamed from: e */
    public final InterfaceC4653F0 f28600e;

    /* renamed from: f */
    public final Executor f28601f;

    /* renamed from: g */
    public final SparseArray f28602g;

    /* renamed from: h */
    public final ScheduledExecutorService f28603h;

    /* renamed from: i */
    public final C7154x f28604i;

    /* renamed from: j */
    public final ArrayDeque f28605j;

    /* renamed from: k */
    public final SparseArray f28606k;

    /* renamed from: l */
    public final boolean f28607l;

    /* renamed from: m */
    public List f28608m;

    /* renamed from: n */
    public C4724y0 f28609n;

    /* renamed from: o */
    public C7156z f28610o;

    /* renamed from: p */
    public C7148r f28611p;

    /* renamed from: q */
    public C5611A f28612q;

    /* renamed from: r */
    public boolean f28613r;

    /* renamed from: s */
    public boolean f28614s;

    /* renamed from: t */
    public long f28615t;

    /* renamed from: u */
    public volatile boolean f28616u;

    public C7113Z(Context context, C7154x c7154x, C4689h c4689h, C4693j c4693j, InterfaceC4653F0 interfaceC4653F0, Executor executor, boolean z8) {
        AbstractC3489c.m6489z(AbstractC5147m.m8426E(c7154x));
        this.f28596a = context;
        this.f28597b = c4689h;
        this.f28599d = c4693j;
        this.f28600e = interfaceC4653F0;
        this.f28601f = executor;
        this.f28607l = z8;
        this.f28615t = -9223372036854775807L;
        this.f28602g = new SparseArray();
        String str = AbstractC5617G.f22445a;
        ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC5616F("Effect:MultipleInputVideoGraph:Thread", 0));
        this.f28603h = newSingleThreadScheduledExecutor;
        C2770w c2770w = new C2770w(29);
        this.f28598c = c2770w;
        DefaultVideoFrameProcessor$Factory$Builder m12488b = c7154x.m12488b();
        m12488b.f24908b = c2770w;
        m12488b.f24907a = newSingleThreadScheduledExecutor;
        this.f28604i = m12488b.build();
        this.f28605j = new ArrayDeque();
        this.f28606k = new SparseArray();
        this.f28612q = C5611A.f22432c;
        C8316O c8316o = AbstractC8318Q.f35904n;
        this.f28608m = C8354n0.f35980q;
        this.f28609n = C4724y0.f18710d;
    }

    @Override // p172U1.InterfaceC4655G0
    /* renamed from: a */
    public final void mo7697a() {
        if (this.f28614s) {
            return;
        }
        for (int i8 = 0; i8 < this.f28602g.size(); i8++) {
            SparseArray sparseArray = this.f28602g;
            ((C7156z) ((InterfaceC4649D0) sparseArray.get(sparseArray.keyAt(i8)))).m12496g();
        }
        C7148r c7148r = this.f28611p;
        if (c7148r != null) {
            synchronized (c7148r) {
                try {
                    ((C7147q0) c7148r.f28756g).m12479e(new C7140n(c7148r, 0));
                } catch (InterruptedException e3) {
                    Thread.currentThread().interrupt();
                    throw new IllegalStateException(e3);
                }
            }
            this.f28611p = null;
        }
        C7156z c7156z = this.f28610o;
        if (c7156z != null) {
            c7156z.m12496g();
            this.f28610o = null;
        }
        this.f28603h.submit(new RunnableC1218c(18, this));
        this.f28603h.shutdown();
        try {
            this.f28603h.awaitTermination(1000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            AbstractC5622e.m9357d("MultiInputVG", "Thread interrupted while waiting for executor service termination");
        }
        this.f28614s = true;
    }

    @Override // p172U1.InterfaceC4655G0
    /* renamed from: b */
    public final void mo7698b() {
        AbstractC3489c.m6426F(this.f28602g.size() == 0 && this.f28611p == null && this.f28610o == null && !this.f28614s);
        C7156z m12489c = this.f28604i.m12489c(this.f28596a, this.f28599d, this.f28597b, this.f28607l, EnumC10198w.f43564m, new C7111X(this, 0));
        this.f28610o = m12489c;
        C7106S c7106s = new C7106S(this);
        SparseArray sparseArray = (SparseArray) m12489c.f28801f.f28573h;
        AbstractC3489c.m6426F(AbstractC5617G.m9302k(sparseArray, 3));
        ((C7102N) sparseArray.get(3)).f28562a.mo12465l(c7106s);
        C7148r c7148r = new C7148r(this.f28596a, this.f28598c, this.f28603h, new C7111X(this, 1), new C7106S(this));
        this.f28611p = c7148r;
        c7148r.f28761l = this.f28609n;
    }

    @Override // p172U1.InterfaceC4655G0
    /* renamed from: c */
    public final boolean mo7699c(int i8) {
        return ((C7156z) m12451p(i8)).m12494e();
    }

    @Override // p172U1.InterfaceC4655G0
    /* renamed from: d */
    public final void mo7700d(int i8, int i9, C4711s c4711s, List list, long j8) {
        ((C7156z) m12451p(i8)).m12495f(i9, j8, c4711s, list);
    }

    @Override // p172U1.InterfaceC4655G0
    /* renamed from: e */
    public final int mo7701e(int i8) {
        AbstractC7133j0 abstractC7133j0 = (AbstractC7133j0) ((C7156z) m12451p(i8)).f28801f.f28575j;
        if (abstractC7133j0 != null) {
            return abstractC7133j0.mo12416d();
        }
        return 0;
    }

    @Override // p172U1.InterfaceC4655G0
    /* renamed from: f */
    public final boolean mo7702f(int i8, Bitmap bitmap, C5626i c5626i) {
        return ((C7156z) m12451p(i8)).m12493d(bitmap, c5626i);
    }

    @Override // p172U1.InterfaceC4655G0
    public final void flush() {
        int i8 = 0;
        while (true) {
            SparseArray sparseArray = this.f28602g;
            if (i8 >= sparseArray.size()) {
                return;
            }
            ((C7156z) ((InterfaceC4649D0) sparseArray.get(sparseArray.keyAt(i8)))).m12492c();
            i8++;
        }
    }

    @Override // p172U1.InterfaceC4655G0
    /* renamed from: g */
    public final void mo7703g(int i8) {
        AbstractC3489c.m6426F(!AbstractC5617G.m9302k(this.f28602g, i8));
        C7148r c7148r = this.f28611p;
        c7148r.getClass();
        synchronized (c7148r) {
            AbstractC3489c.m6426F(!AbstractC5617G.m9302k((SparseArray) c7148r.f28757h, i8));
            ((SparseArray) c7148r.f28757h).put(i8, new C7146q());
            if (c7148r.f28751b == -1) {
                c7148r.f28751b = i8;
            }
        }
        DefaultVideoFrameProcessor$Factory$Builder m12488b = this.f28604i.m12488b();
        m12488b.f24909c = new C7107T(this, i8, 0);
        m12488b.f24910d = 2;
        this.f28602g.put(i8, m12488b.build().m12489c(this.f28596a, C4693j.f18364n, this.f28597b, true, this.f28601f, new C0482E(this, i8, 6)));
    }

    @Override // p172U1.InterfaceC4655G0
    /* renamed from: h */
    public final Surface mo7704h(int i8) {
        SparseArray sparseArray = (SparseArray) ((C7156z) m12451p(i8)).f28801f.f28573h;
        AbstractC3489c.m6426F(AbstractC5617G.m9302k(sparseArray, 1));
        return ((C7102N) sparseArray.get(1)).f28562a.mo12415c();
    }

    @Override // p172U1.InterfaceC4655G0
    /* renamed from: i */
    public final void mo7705i() {
        throw new UnsupportedOperationException();
    }

    @Override // p172U1.InterfaceC4655G0
    /* renamed from: j */
    public final void mo7706j(long j8) {
        C7156z c7156z = this.f28610o;
        c7156z.getClass();
        AbstractC3489c.m6425E("Calling this method is not allowed when renderFramesAutomatically is enabled", !c7156z.f28805j);
        c7156z.f28802g.m12481g(new C7138m(c7156z, j8, 1));
    }

    @Override // p172U1.InterfaceC4655G0
    /* renamed from: k */
    public final void mo7707k(C4694j0 c4694j0) {
        C7156z c7156z = this.f28610o;
        c7156z.getClass();
        c7156z.m12497h(c4694j0);
    }

    @Override // p172U1.InterfaceC4655G0
    /* renamed from: l */
    public final boolean mo7708l() {
        return this.f28616u;
    }

    @Override // p172U1.InterfaceC4655G0
    /* renamed from: m */
    public final void mo7709m(int i8) {
        ((C7156z) m12451p(i8)).m12498i();
    }

    @Override // p172U1.InterfaceC4655G0
    /* renamed from: n */
    public final void mo7710n(List list) {
        this.f28608m = list;
    }

    @Override // p172U1.InterfaceC4655G0
    /* renamed from: o */
    public final void mo7711o(C4724y0 c4724y0) {
        this.f28609n = c4724y0;
        C7148r c7148r = this.f28611p;
        if (c7148r != null) {
            c7148r.f28761l = c4724y0;
        }
    }

    /* renamed from: p */
    public final InterfaceC4649D0 m12451p(int i8) {
        SparseArray sparseArray = this.f28602g;
        AbstractC3489c.m6426F(AbstractC5617G.m9302k(sparseArray, i8));
        return (InterfaceC4649D0) sparseArray.get(i8);
    }

    /* renamed from: q */
    public final void m12452q() {
        C7135k0 c7135k0 = (C7135k0) this.f28605j.peek();
        if (c7135k0 == null) {
            return;
        }
        C7156z c7156z = this.f28610o;
        AbstractC3489c.m6427G(c7156z);
        C4719w c4719w = c7135k0.f28710a;
        int i8 = c4719w.f18691c;
        int i9 = c4719w.f18692d;
        C5611A c5611a = this.f28612q;
        if (i8 != c5611a.f22433a || i9 != c5611a.f22434b) {
            C4709r c4709r = new C4709r();
            c4709r.f18456C = this.f28597b;
            c4709r.f18487t = i8;
            c4709r.f18488u = i9;
            c7156z.m12495f(3, 0L, new C4711s(c4709r), this.f28608m);
            this.f28612q = new C5611A(i8, i9);
        }
        int i10 = c7135k0.f28710a.f18689a;
        long j8 = c7135k0.f28711b;
        AbstractC3489c.m6426F(!c7156z.f28818w);
        if (!c7156z.f28808m.m9376f() || c7156z.f28819x) {
            return;
        }
        AbstractC7133j0 abstractC7133j0 = (AbstractC7133j0) c7156z.f28801f.f28575j;
        AbstractC3489c.m6427G(abstractC7133j0);
        abstractC7133j0.mo12464f(i10, j8);
        this.f28605j.remove();
        if (this.f28613r && this.f28605j.isEmpty()) {
            c7156z.m12498i();
        }
    }
}
