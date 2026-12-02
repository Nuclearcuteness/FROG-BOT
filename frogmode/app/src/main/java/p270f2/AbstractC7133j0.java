package p270f2;

import android.graphics.Bitmap;
import android.view.Surface;
import p172U1.C4715u;
import p172U1.C4719w;
import p199X1.C5626i;

/* renamed from: f2.j0 */
/* loaded from: classes3.dex */
public abstract class AbstractC7133j0 implements InterfaceC7098J {

    /* renamed from: m */
    public final C7147q0 f28707m;

    /* renamed from: n */
    public final Object f28708n = new Object();

    /* renamed from: o */
    public C7151u f28709o;

    public AbstractC7133j0(C7147q0 c7147q0) {
        this.f28707m = c7147q0;
    }

    @Override // p270f2.InterfaceC7098J
    /* renamed from: A */
    public /* synthetic */ void mo808A(C4719w c4719w) {
    }

    /* renamed from: b */
    public void mo12414b() {
        synchronized (this.f28708n) {
            try {
                C7151u c7151u = this.f28709o;
                if (c7151u != null) {
                    this.f28707m.m12481g(c7151u);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: c */
    public Surface mo12415c() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: d */
    public abstract int mo12416d();

    /* renamed from: e */
    public void mo12458e(Bitmap bitmap, C4715u c4715u, C5626i c5626i) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: f */
    public void mo12464f(int i8, long j8) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: g */
    public void mo12417g(C4715u c4715u) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: h */
    public abstract void mo12418h();

    /* renamed from: k */
    public final void m12467k(C7151u c7151u) {
        synchronized (this.f28708n) {
            this.f28709o = c7151u;
        }
    }

    /* renamed from: l */
    public void mo12465l(C7106S c7106s) {
        throw new UnsupportedOperationException();
    }

    /* renamed from: m */
    public abstract void mo12421m(C7136l c7136l);

    /* renamed from: n */
    public abstract void mo12422n();

    @Override // p270f2.InterfaceC7098J
    /* renamed from: u */
    public final void mo817u() {
        this.f28707m.m12480f(new C7151u(4, this), true);
    }

    /* renamed from: a */
    public void mo12413a() {
    }

    /* renamed from: i */
    public void mo12419i() {
    }

    /* renamed from: j */
    public void mo12420j(C4715u c4715u, boolean z8) {
    }
}
