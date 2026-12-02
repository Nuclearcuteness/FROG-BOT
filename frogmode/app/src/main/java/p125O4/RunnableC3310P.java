package p125O4;

import p041E6.C0913l;
import p041E6.C0914m;
import p174U3.AbstractC4759u;
import p293h7.C7691l;
import p339m6.AbstractC10183h;

/* renamed from: O4.P */
/* loaded from: classes3.dex */
public final class RunnableC3310P implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f11911m;

    /* renamed from: n */
    public final /* synthetic */ AbstractC10183h f11912n;

    /* renamed from: o */
    public final /* synthetic */ C7691l f11913o;

    public /* synthetic */ RunnableC3310P(AbstractC10183h abstractC10183h, C7691l c7691l, int i8) {
        this.f11911m = i8;
        this.f11912n = abstractC10183h;
        this.f11913o = c7691l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object m7903z;
        Object m7903z2;
        switch (this.f11911m) {
            case 0:
                try {
                    m7903z = this.f11912n.get();
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                boolean z8 = m7903z instanceof C0913l;
                C7691l c7691l = this.f11913o;
                if (!z8) {
                    c7691l.mo623k(m7903z);
                }
                Throwable m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                    c7691l.mo623k(AbstractC4759u.m7903z(m1988a));
                    break;
                }
                break;
            default:
                try {
                    m7903z2 = this.f11912n.get();
                } catch (Throwable th2) {
                    m7903z2 = AbstractC4759u.m7903z(th2);
                }
                boolean z9 = m7903z2 instanceof C0913l;
                C7691l c7691l2 = this.f11913o;
                if (!z9) {
                    c7691l2.mo623k(m7903z2);
                }
                Throwable m1988a2 = C0914m.m1988a(m7903z2);
                if (m1988a2 != null) {
                    c7691l2.mo623k(AbstractC4759u.m7903z(m1988a2));
                    break;
                }
                break;
        }
    }
}
