package p396t3;

import org.chromium.net.C10375b;
import p125O4.C3436q2;

/* renamed from: t3.w0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class RunnableC11123w0 implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f47359m;

    /* renamed from: n */
    public final /* synthetic */ C11008B0 f47360n;

    public /* synthetic */ RunnableC11123w0(C11008B0 c11008b0, int i8) {
        this.f47359m = i8;
        this.f47360n = c11008b0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f47359m) {
            case 0:
                C11008B0 c11008b0 = this.f47360n;
                C3436q2 c3436q2 = c11008b0.f46809v;
                if (c3436q2 != null) {
                    c11008b0.f46807t.mo5738u(c3436q2);
                    break;
                }
                break;
            case 1:
                C11008B0 c11008b02 = this.f47360n;
                C10375b c10375b = c11008b02.f46810w;
                if (c10375b != null) {
                    ((AbstractServiceC11034O0) c10375b.f44270n).m18037f(c11008b02.f46798k, false);
                    break;
                }
                break;
            case 2:
                C11008B0.m17992a(this.f47360n);
                break;
            default:
                this.f47360n.m18013v();
                break;
        }
    }
}
