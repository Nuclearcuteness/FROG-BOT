package p035E;

import android.view.Choreographer;
import android.view.Display;
import android.view.View;
import p188W.InterfaceC5170x0;
import p206Y.C5707d;

/* renamed from: E.b */
/* loaded from: classes.dex */
public final class RunnableC0671b implements InterfaceC0706s0, InterfaceC5170x0, Runnable, Choreographer.FrameCallback {

    /* renamed from: s */
    public static long f2371s;

    /* renamed from: m */
    public final View f2372m;

    /* renamed from: o */
    public boolean f2374o;

    /* renamed from: q */
    public boolean f2376q;

    /* renamed from: r */
    public long f2377r;

    /* renamed from: n */
    public final C5707d f2373n = new C5707d(new C0702q0[16]);

    /* renamed from: p */
    public final Choreographer f2375p = Choreographer.getInstance();

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0032, code lost:
    
        if (r6 >= 30.0f) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public RunnableC0671b(View view) {
        float f8;
        this.f2372m = view;
        if (f2371s == 0) {
            Display display = view.getDisplay();
            if (!view.isInEditMode() && display != null) {
                f8 = display.getRefreshRate();
            }
            f8 = 60.0f;
            f2371s = (long) (1000000000 / f8);
        }
    }

    @Override // p035E.InterfaceC0706s0
    /* renamed from: a */
    public final void mo1531a(C0702q0 c0702q0) {
        this.f2373n.m9502b(c0702q0);
        if (this.f2374o) {
            return;
        }
        this.f2374o = true;
        this.f2372m.post(this);
    }

    @Override // p188W.InterfaceC5170x0
    /* renamed from: b */
    public final void mo1540b() {
        this.f2376q = true;
    }

    @Override // p188W.InterfaceC5170x0
    /* renamed from: d */
    public final void mo1542d() {
        this.f2376q = false;
        this.f2372m.removeCallbacks(this);
        this.f2375p.removeFrameCallback(this);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j8) {
        if (this.f2376q) {
            this.f2377r = j8;
            this.f2372m.post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        C5707d c5707d = this.f2373n;
        if (c5707d.m9511k() || !this.f2374o || !this.f2376q || this.f2372m.getWindowVisibility() != 0) {
            this.f2374o = false;
            return;
        }
        C0669a c0669a = new C0669a(this.f2377r + f2371s);
        boolean z8 = false;
        while (c5707d.m9512l() && !z8) {
            if (c0669a.m1539a() <= 0 || ((C0702q0) c5707d.f22630m[0]).m1571b(c0669a)) {
                z8 = true;
            } else {
                c5707d.m9514n(0);
            }
        }
        if (z8) {
            this.f2375p.postFrameCallback(this);
        } else {
            this.f2374o = false;
        }
    }

    @Override // p188W.InterfaceC5170x0
    /* renamed from: c */
    public final void mo1541c() {
    }
}
