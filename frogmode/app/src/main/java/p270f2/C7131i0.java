package p270f2;

import java.util.ArrayDeque;
import java.util.LinkedHashMap;
import p091K4.C2385c7;
import p172U1.C4711s;
import p172U1.C4715u;
import p172U1.C4719w;
import p172U1.InterfaceC4717v;
import p304j$.util.Objects;

/* renamed from: f2.i0 */
/* loaded from: classes3.dex */
public final class C7131i0 extends AbstractC7133j0 {

    /* renamed from: p */
    public C2385c7 f28692p;

    /* renamed from: q */
    public C7106S f28693q;

    /* renamed from: r */
    public C4715u f28694r;

    /* renamed from: s */
    public final InterfaceC4717v f28695s;

    public C7131i0(InterfaceC4717v interfaceC4717v, C7147q0 c7147q0) {
        super(c7147q0);
        this.f28695s = interfaceC4717v;
    }

    @Override // p270f2.AbstractC7133j0, p270f2.InterfaceC7098J
    /* renamed from: A */
    public final void mo808A(C4719w c4719w) {
        this.f28707m.m12480f(new C7124f(this, 5, c4719w), true);
    }

    @Override // p270f2.InterfaceC7098J
    /* renamed from: R */
    public final void mo810R() {
        this.f28692p.getClass();
        C2385c7 c2385c7 = this.f28692p;
        Objects.requireNonNull(c2385c7);
        this.f28707m.m12480f(new C7151u(3, c2385c7), true);
    }

    @Override // p270f2.AbstractC7133j0
    /* renamed from: b */
    public final synchronized void mo12414b() {
        C2385c7 c2385c7 = this.f28692p;
        c2385c7.getClass();
        c2385c7.mo817u();
        super.mo12414b();
    }

    @Override // p270f2.AbstractC7133j0
    /* renamed from: d */
    public final int mo12416d() {
        int size;
        C2385c7 c2385c7 = this.f28692p;
        c2385c7.getClass();
        synchronized (c2385c7) {
            size = ((ArrayDeque) c2385c7.f8651q).size();
        }
        return size;
    }

    @Override // p270f2.AbstractC7133j0
    /* renamed from: f */
    public final void mo12464f(final int i8, final long j8) {
        final C4715u c4715u = this.f28694r;
        c4715u.getClass();
        this.f28693q.getClass();
        this.f28707m.m12480f(new InterfaceC7145p0() { // from class: f2.h0
            @Override // p270f2.InterfaceC7145p0
            public final void run() {
                C7131i0 c7131i0 = C7131i0.this;
                int i9 = i8;
                C4715u c4715u2 = c4715u;
                long j9 = j8;
                c7131i0.getClass();
                C4711s c4711s = c4715u2.f18589a;
                C4719w c4719w = new C4719w(i9, -1, c4711s.f18571u, c4711s.f18572v);
                C2385c7 c2385c7 = c7131i0.f28692p;
                c2385c7.getClass();
                c2385c7.m4587g(c4719w, j9);
                int i10 = c4715u2.f18589a.f18571u;
                LinkedHashMap linkedHashMap = AbstractC7128h.f28685a;
                synchronized (AbstractC7128h.class) {
                }
            }
        }, true);
    }

    @Override // p270f2.AbstractC7133j0
    /* renamed from: j */
    public final void mo12420j(C4715u c4715u, boolean z8) {
        this.f28694r = c4715u;
    }

    @Override // p270f2.AbstractC7133j0
    /* renamed from: l */
    public final void mo12465l(C7106S c7106s) {
        this.f28693q = c7106s;
    }

    @Override // p270f2.AbstractC7133j0
    /* renamed from: m */
    public final void mo12421m(C7136l c7136l) {
        this.f28692p = new C2385c7(this.f28695s, c7136l, this.f28707m);
    }

    @Override // p270f2.AbstractC7133j0
    /* renamed from: n */
    public final void mo12422n() {
        this.f28707m.m12480f(new C7151u(2, this), true);
    }

    @Override // p270f2.AbstractC7133j0
    /* renamed from: h */
    public final void mo12418h() {
    }
}
