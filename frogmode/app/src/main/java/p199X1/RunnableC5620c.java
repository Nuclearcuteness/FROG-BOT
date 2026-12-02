package p199X1;

import p029D2.C0585z;

/* renamed from: X1.c */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC5620c implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f22466m;

    /* renamed from: n */
    public final /* synthetic */ C0585z f22467n;

    /* renamed from: o */
    public final /* synthetic */ Object f22468o;

    public /* synthetic */ RunnableC5620c(C0585z c0585z, Object obj, int i8) {
        this.f22466m = i8;
        this.f22467n = c0585z;
        this.f22468o = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22466m) {
            case 0:
                C0585z c0585z = this.f22467n;
                if (c0585z.f2095a == 0) {
                    c0585z.m1448o(this.f22468o);
                    break;
                }
                break;
            default:
                C0585z c0585z2 = this.f22467n;
                int i8 = c0585z2.f2095a - 1;
                c0585z2.f2095a = i8;
                if (i8 == 0) {
                    c0585z2.m1448o(this.f22468o);
                    break;
                }
                break;
        }
    }
}
