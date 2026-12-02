package p395t2;

import java.io.IOException;

/* renamed from: t2.k */
/* loaded from: classes3.dex */
public final class C10988k extends Thread {

    /* renamed from: m */
    public final C10994q f46689m;

    /* renamed from: n */
    public final InterfaceC10997t f46690n;

    /* renamed from: o */
    public final C10991n f46691o;

    /* renamed from: p */
    public final boolean f46692p;

    /* renamed from: q */
    public final int f46693q;

    /* renamed from: r */
    public volatile HandlerC10986i f46694r;

    /* renamed from: s */
    public volatile boolean f46695s;

    /* renamed from: t */
    public Exception f46696t;

    /* renamed from: u */
    public long f46697u = -1;

    public C10988k(C10994q c10994q, InterfaceC10997t interfaceC10997t, C10991n c10991n, boolean z8, int i8, HandlerC10986i handlerC10986i) {
        this.f46689m = c10994q;
        this.f46690n = interfaceC10997t;
        this.f46691o = c10991n;
        this.f46692p = z8;
        this.f46693q = i8;
        this.f46694r = handlerC10986i;
    }

    /* renamed from: e */
    public final void m17961e(boolean z8) {
        if (z8) {
            this.f46694r = null;
        }
        if (this.f46695s) {
            return;
        }
        this.f46695s = true;
        this.f46690n.cancel();
        interrupt();
    }

    /* renamed from: f */
    public final void m17962f(long j8, long j9, float f8) {
        this.f46691o.f46714a = j9;
        this.f46691o.f46715b = f8;
        if (j8 != this.f46697u) {
            this.f46697u = j8;
            HandlerC10986i handlerC10986i = this.f46694r;
            if (handlerC10986i != null) {
                handlerC10986i.obtainMessage(11, (int) (j8 >> 32), (int) j8, this).sendToTarget();
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            if (this.f46692p) {
                this.f46690n.remove();
            } else {
                long j8 = -1;
                int i8 = 0;
                while (!this.f46695s) {
                    try {
                        this.f46690n.mo17899a(this);
                        break;
                    } catch (IOException e3) {
                        if (!this.f46695s) {
                            long j9 = this.f46691o.f46714a;
                            if (j9 != j8) {
                                j8 = j9;
                                i8 = 0;
                            }
                            int i9 = i8 + 1;
                            if (i9 > this.f46693q) {
                                throw e3;
                            }
                            Thread.sleep(Math.min(i8 * 1000, 5000));
                            i8 = i9;
                        }
                    }
                }
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        } catch (Exception e8) {
            this.f46696t = e8;
        }
        HandlerC10986i handlerC10986i = this.f46694r;
        if (handlerC10986i != null) {
            handlerC10986i.obtainMessage(10, this).sendToTarget();
        }
    }
}
