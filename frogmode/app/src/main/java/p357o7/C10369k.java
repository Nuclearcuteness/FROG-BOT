package p357o7;

import p293h7.AbstractC7635F;

/* renamed from: o7.k */
/* loaded from: classes.dex */
public final class C10369k extends AbstractRunnableC10367i {

    /* renamed from: o */
    public final Runnable f44247o;

    public C10369k(Runnable runnable, long j8, C10368j c10368j) {
        super(j8, c10368j);
        this.f44247o = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f44247o.run();
        } finally {
            this.f44245n.getClass();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.f44247o;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(AbstractC7635F.m13237r(runnable));
        sb.append(", ");
        sb.append(this.f44244m);
        sb.append(", ");
        sb.append(this.f44245n);
        sb.append(']');
        return sb.toString();
    }
}
