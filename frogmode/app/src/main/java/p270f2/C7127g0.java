package p270f2;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;
import p038E3.C0767b;
import p129P.AbstractC3489c;
import p172U1.C4689h;
import p172U1.C4693j;
import p172U1.C4694j0;
import p172U1.C4711s;
import p172U1.C4724y0;
import p172U1.InterfaceC4645B0;
import p172U1.InterfaceC4649D0;
import p172U1.InterfaceC4653F0;
import p172U1.InterfaceC4655G0;
import p199X1.AbstractC5617G;
import p199X1.C5626i;
import p301i6.AbstractC8318Q;
import p301i6.C8315N;
import p301i6.C8316O;
import p301i6.C8354n0;

/* renamed from: f2.g0 */
/* loaded from: classes3.dex */
public final class C7127g0 implements InterfaceC4655G0 {

    /* renamed from: a */
    public final Context f28672a;

    /* renamed from: b */
    public final InterfaceC4645B0 f28673b;

    /* renamed from: c */
    public final C4689h f28674c;

    /* renamed from: d */
    public final InterfaceC4653F0 f28675d;

    /* renamed from: e */
    public final C4693j f28676e;

    /* renamed from: f */
    public final Executor f28677f;

    /* renamed from: g */
    public final boolean f28678g;

    /* renamed from: h */
    public InterfaceC4649D0 f28679h;

    /* renamed from: i */
    public C4694j0 f28680i;

    /* renamed from: j */
    public AbstractC8318Q f28681j;

    /* renamed from: k */
    public boolean f28682k;

    /* renamed from: l */
    public volatile boolean f28683l;

    /* renamed from: m */
    public int f28684m;

    public C7127g0(Context context, InterfaceC4645B0 interfaceC4645B0, C4689h c4689h, InterfaceC4653F0 interfaceC4653F0, C4693j c4693j, Executor executor, boolean z8) {
        this.f28672a = context;
        this.f28673b = interfaceC4645B0;
        this.f28674c = c4689h;
        this.f28675d = interfaceC4653F0;
        this.f28676e = c4693j;
        this.f28677f = executor;
        C8316O c8316o = AbstractC8318Q.f35904n;
        this.f28681j = C8354n0.f35980q;
        this.f28678g = z8;
        this.f28684m = -1;
    }

    @Override // p172U1.InterfaceC4655G0
    /* renamed from: a */
    public final void mo7697a() {
        if (this.f28682k) {
            return;
        }
        InterfaceC4649D0 interfaceC4649D0 = this.f28679h;
        if (interfaceC4649D0 != null) {
            ((C7156z) interfaceC4649D0).m12496g();
        }
        this.f28682k = true;
    }

    @Override // p172U1.InterfaceC4655G0
    /* renamed from: c */
    public final boolean mo7699c(int i8) {
        AbstractC3489c.m6427G(this.f28679h);
        return ((C7156z) this.f28679h).m12494e();
    }

    @Override // p172U1.InterfaceC4655G0
    /* renamed from: d */
    public final void mo7700d(int i8, int i9, C4711s c4711s, List list, long j8) {
        AbstractC3489c.m6427G(this.f28679h);
        InterfaceC4649D0 interfaceC4649D0 = this.f28679h;
        C8315N c8315n = new C8315N(4);
        c8315n.m13908e(list);
        c8315n.m13908e(this.f28681j);
        ((C7156z) interfaceC4649D0).m12495f(i9, j8, c4711s, c8315n.m13918i());
    }

    @Override // p172U1.InterfaceC4655G0
    /* renamed from: e */
    public final int mo7701e(int i8) {
        AbstractC3489c.m6427G(this.f28679h);
        AbstractC7133j0 abstractC7133j0 = (AbstractC7133j0) ((C7156z) this.f28679h).f28801f.f28575j;
        if (abstractC7133j0 != null) {
            return abstractC7133j0.mo12416d();
        }
        return 0;
    }

    @Override // p172U1.InterfaceC4655G0
    /* renamed from: f */
    public final boolean mo7702f(int i8, Bitmap bitmap, C5626i c5626i) {
        AbstractC3489c.m6427G(this.f28679h);
        return ((C7156z) this.f28679h).m12493d(bitmap, c5626i);
    }

    @Override // p172U1.InterfaceC4655G0
    public final void flush() {
        AbstractC3489c.m6427G(this.f28679h);
        ((C7156z) this.f28679h).m12492c();
    }

    @Override // p172U1.InterfaceC4655G0
    /* renamed from: g */
    public final void mo7703g(int i8) {
        if (this.f28679h == null) {
            boolean z8 = this.f28682k;
        }
        AbstractC3489c.m6425E("This VideoGraph supports only one input.", this.f28684m == -1);
        this.f28684m = i8;
        InterfaceC4649D0 mo2627a = this.f28673b.mo2627a(this.f28672a, this.f28676e, this.f28674c, this.f28678g, new C0767b(this));
        this.f28679h = mo2627a;
        C4694j0 c4694j0 = this.f28680i;
        if (c4694j0 != null) {
            ((C7156z) mo2627a).m12497h(c4694j0);
        }
    }

    @Override // p172U1.InterfaceC4655G0
    /* renamed from: h */
    public final Surface mo7704h(int i8) {
        AbstractC3489c.m6427G(this.f28679h);
        SparseArray sparseArray = (SparseArray) ((C7156z) this.f28679h).f28801f.f28573h;
        AbstractC3489c.m6426F(AbstractC5617G.m9302k(sparseArray, 1));
        return ((C7102N) sparseArray.get(1)).f28562a.mo12415c();
    }

    @Override // p172U1.InterfaceC4655G0
    /* renamed from: i */
    public final void mo7705i() {
        InterfaceC4649D0 interfaceC4649D0 = this.f28679h;
        AbstractC3489c.m6427G(interfaceC4649D0);
        C7156z c7156z = (C7156z) interfaceC4649D0;
        C7121d0 c7121d0 = c7156z.f28816u;
        if (c7121d0 == null) {
            throw new UnsupportedOperationException("Replaying when enableReplayableCache is set to false");
        }
        if (c7121d0.f28652j == 0) {
            return;
        }
        c7156z.f28802g.m12480f(new C7152v(c7156z, 2), true);
    }

    @Override // p172U1.InterfaceC4655G0
    /* renamed from: j */
    public final void mo7706j(long j8) {
        AbstractC3489c.m6427G(this.f28679h);
        C7156z c7156z = (C7156z) this.f28679h;
        AbstractC3489c.m6425E("Calling this method is not allowed when renderFramesAutomatically is enabled", !c7156z.f28805j);
        c7156z.f28802g.m12481g(new C7138m(c7156z, j8, 1));
    }

    @Override // p172U1.InterfaceC4655G0
    /* renamed from: k */
    public final void mo7707k(C4694j0 c4694j0) {
        this.f28680i = c4694j0;
        InterfaceC4649D0 interfaceC4649D0 = this.f28679h;
        if (interfaceC4649D0 != null) {
            ((C7156z) interfaceC4649D0).m12497h(c4694j0);
        }
    }

    @Override // p172U1.InterfaceC4655G0
    /* renamed from: l */
    public final boolean mo7708l() {
        return this.f28683l;
    }

    @Override // p172U1.InterfaceC4655G0
    /* renamed from: m */
    public final void mo7709m(int i8) {
        AbstractC3489c.m6427G(this.f28679h);
        ((C7156z) this.f28679h).m12498i();
    }

    @Override // p172U1.InterfaceC4655G0
    /* renamed from: n */
    public final void mo7710n(List list) {
        this.f28681j = AbstractC8318Q.m13922p(list);
    }

    @Override // p172U1.InterfaceC4655G0
    /* renamed from: o */
    public final void mo7711o(C4724y0 c4724y0) {
        AbstractC3489c.m6488y("SingleInputVideoGraph does not use VideoCompositor, and therefore cannot apply VideoCompositorSettings", c4724y0.equals(C4724y0.f18710d));
    }

    @Override // p172U1.InterfaceC4655G0
    /* renamed from: b */
    public final void mo7698b() {
    }
}
