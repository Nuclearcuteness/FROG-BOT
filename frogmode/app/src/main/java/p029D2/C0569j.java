package p029D2;

import p172U1.C4708q0;
import p271f3.AbstractC7166j;

/* renamed from: D2.j */
/* loaded from: classes3.dex */
public final class C0569j extends AbstractC0578s implements Comparable {

    /* renamed from: q */
    public final int f2005q;

    /* renamed from: r */
    public final int f2006r;

    public C0569j(int i8, C4708q0 c4708q0, int i9, C0572m c0572m, int i10) {
        super(i8, c4708q0, i9);
        this.f2005q = AbstractC7166j.m12516j(i10, c0572m.f2043t0) ? 1 : 0;
        this.f2006r = this.f2064p.m7811b();
    }

    @Override // p029D2.AbstractC0578s
    /* renamed from: a */
    public final int mo1387a() {
        return this.f2005q;
    }

    @Override // p029D2.AbstractC0578s
    /* renamed from: b */
    public final /* bridge */ /* synthetic */ boolean mo1388b(AbstractC0578s abstractC0578s) {
        return false;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.f2006r, ((C0569j) obj).f2006r);
    }
}
