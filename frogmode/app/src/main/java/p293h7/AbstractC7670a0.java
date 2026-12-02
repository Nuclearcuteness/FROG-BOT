package p293h7;

import p050F6.C1144m;

/* renamed from: h7.a0 */
/* loaded from: classes.dex */
public abstract class AbstractC7670a0 extends AbstractC7719z {

    /* renamed from: r */
    public static final /* synthetic */ int f31494r = 0;

    /* renamed from: o */
    public long f31495o;

    /* renamed from: p */
    public boolean f31496p;

    /* renamed from: q */
    public C1144m f31497q;

    /* renamed from: U */
    public final void m13285U(boolean z8) {
        long j8 = this.f31495o - (z8 ? 4294967296L : 1L);
        this.f31495o = j8;
        if (j8 <= 0 && this.f31496p) {
            shutdown();
        }
    }

    /* renamed from: V */
    public final void m13286V(AbstractC7651N abstractC7651N) {
        C1144m c1144m = this.f31497q;
        if (c1144m == null) {
            c1144m = new C1144m();
            this.f31497q = c1144m;
        }
        c1144m.addLast(abstractC7651N);
    }

    /* renamed from: W */
    public abstract Thread mo13247W();

    /* renamed from: X */
    public final void m13287X(boolean z8) {
        this.f31495o = (z8 ? 4294967296L : 1L) + this.f31495o;
        if (z8) {
            return;
        }
        this.f31496p = true;
    }

    /* renamed from: Y */
    public abstract long mo13275Y();

    /* renamed from: Z */
    public final boolean m13288Z() {
        AbstractC7651N abstractC7651N;
        C1144m c1144m = this.f31497q;
        if (c1144m == null || (abstractC7651N = (AbstractC7651N) c1144m.m2258t()) == null) {
            return false;
        }
        abstractC7651N.run();
        return true;
    }

    /* renamed from: a0 */
    public void mo13248a0(long j8, AbstractRunnableC7666X abstractRunnableC7666X) {
        RunnableC7637G.f31458v.m13278e0(j8, abstractRunnableC7666X);
    }

    public abstract void shutdown();
}
