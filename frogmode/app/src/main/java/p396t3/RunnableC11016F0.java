package p396t3;

import p172U1.AbstractC4706p0;

/* renamed from: t3.F0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC11016F0 implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f46837m;

    /* renamed from: n */
    public final /* synthetic */ C11028L0 f46838n;

    /* renamed from: o */
    public final /* synthetic */ C11100o1 f46839o;

    public /* synthetic */ RunnableC11016F0(C11028L0 c11028l0, C11100o1 c11100o1, int i8) {
        this.f46837m = i8;
        this.f46838n = c11028l0;
        this.f46839o = c11100o1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f46837m) {
            case 0:
                C11028L0 c11028l0 = this.f46838n;
                c11028l0.f46877l.m18513T(c11028l0.m18022U(this.f46839o));
                break;
            default:
                C11028L0 c11028l02 = this.f46838n;
                C11100o1 c11100o1 = this.f46839o;
                c11028l02.f46877l.m18513T(c11028l02.m18022U(c11100o1));
                c11028l02.f46875j.m15106B(c11100o1.mo6092B().m7755a(17) ? c11100o1.mo5733r0() : AbstractC4706p0.f18442a);
                break;
        }
    }
}
