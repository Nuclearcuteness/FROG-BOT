package p112N;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import java.util.ArrayDeque;
import org.chromium.net.C10375b;
import p026D.C0478A;
import p129P.AbstractC3489c;
import p194W5.C5429g;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p225a2.InterfaceC5883g;
import p246c3.C6483m;
import p270f2.RunnableC7125f0;
import p279g2.C7472y;
import p279g2.RunnableC7474z;
import p283g6.C7518f;
import p307j1.C8899k;
import p320k5.C9091K6;
import p339m6.InterfaceC10200y;
import p396t3.C11008B0;
import p396t3.C11028L0;
import p396t3.C11096n0;
import p396t3.C11114t0;
import p396t3.C11117u0;
import p396t3.C11120v0;
import p396t3.RunnableC11087k0;

/* renamed from: N.J */
/* loaded from: classes3.dex */
public final class C3113J implements InterfaceC10200y {

    /* renamed from: m */
    public final /* synthetic */ int f11143m;

    /* renamed from: n */
    public boolean f11144n;

    /* renamed from: o */
    public Object f11145o;

    /* renamed from: p */
    public Object f11146p;

    public C3113J(int i8) {
        this.f11143m = i8;
        switch (i8) {
            case 2:
                break;
            default:
                this.f11145o = new Object();
                break;
        }
    }

    /* renamed from: a */
    public C6483m m5486a() {
        AbstractC3489c.m6426F(!this.f11144n);
        C6483m c6483m = new C6483m(this);
        this.f11144n = true;
        return c6483m;
    }

    /* renamed from: b */
    public int m5487b() {
        C3139m c3139m = (C3139m) this.f11146p;
        int i8 = c3139m.f11241b;
        int i9 = c3139m.f11242c;
        if (i8 < i9) {
            return 2;
        }
        return i8 > i9 ? 1 : 3;
    }

    @Override // p339m6.InterfaceC10200y
    /* renamed from: d */
    public void mo107d(Object obj) {
        switch (this.f11143m) {
            case 4:
                Bitmap bitmap = (Bitmap) obj;
                if (!this.f11144n) {
                    C8899k c8899k = (C8899k) this.f11145o;
                    c8899k.m14800l(bitmap);
                    C10375b c10375b = new C10375b(c8899k.m14791b());
                    C7472y c7472y = (C7472y) this.f11146p;
                    C11096n0 c11096n0 = (C11096n0) c7472y.f30779o;
                    c11096n0.f47236q.execute(new RunnableC11087k0(c11096n0, c7472y.f30778n, (C11120v0) c7472y.f30780p, c10375b, 0));
                    break;
                }
                break;
            default:
                C11008B0 c11008b0 = ((C11028L0) this.f11146p).f46873h;
                Handler handler = c11008b0.f46799l;
                C11114t0 c11114t0 = (C11114t0) this.f11145o;
                AbstractC5617G.m9285b0(handler, new RunnableC7125f0(c11008b0, c11114t0, new RunnableC7474z(this, (C11117u0) obj, this.f11144n, c11114t0)));
                break;
        }
    }

    /* renamed from: e */
    public void m5488e(C7518f c7518f) {
        synchronized (this.f11145o) {
            try {
                if (((ArrayDeque) this.f11146p) == null) {
                    this.f11146p = new ArrayDeque();
                }
                ((ArrayDeque) this.f11146p).add(c7518f);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: f */
    public void m5489f(C0478A c0478a) {
        C7518f c7518f;
        synchronized (this.f11145o) {
            if (((ArrayDeque) this.f11146p) != null && !this.f11144n) {
                this.f11144n = true;
                while (true) {
                    synchronized (this.f11145o) {
                        try {
                            c7518f = (C7518f) ((ArrayDeque) this.f11146p).poll();
                            if (c7518f == null) {
                                this.f11144n = false;
                                return;
                            }
                        } finally {
                        }
                    }
                    c7518f.m13040a(c0478a);
                }
            }
        }
    }

    @Override // p339m6.InterfaceC10200y
    /* renamed from: o */
    public void mo117o(Throwable th) {
        switch (this.f11143m) {
            case 4:
                if (!this.f11144n) {
                    AbstractC5622e.m9364k("NotificationProvider", "Failed to load bitmap: " + th.getMessage());
                    break;
                }
                break;
        }
    }

    public String toString() {
        switch (this.f11143m) {
            case 0:
                StringBuilder sb = new StringBuilder("SingleSelectionLayout(isStartHandle=");
                sb.append(this.f11144n);
                sb.append(", crossed=");
                int m5487b = m5487b();
                sb.append(m5487b != 1 ? m5487b != 2 ? m5487b != 3 ? "null" : "COLLAPSED" : "NOT_CROSSED" : "CROSSED");
                sb.append(", info=\n\t");
                sb.append((C3139m) this.f11146p);
                sb.append(')');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public C3113J(InterfaceC5883g interfaceC5883g) {
        this.f11143m = 6;
        this.f11145o = interfaceC5883g;
        this.f11146p = new C5429g(15);
    }

    public C3113J(Context context) {
        this.f11143m = 3;
        this.f11145o = context;
        this.f11146p = new C9091K6(10);
    }

    public C3113J(boolean z8, C3141o c3141o, C3139m c3139m) {
        this.f11143m = 0;
        this.f11144n = z8;
        this.f11145o = c3141o;
        this.f11146p = c3139m;
    }

    public C3113J(C8899k c8899k, C7472y c7472y) {
        this.f11143m = 4;
        this.f11145o = c8899k;
        this.f11146p = c7472y;
    }

    public C3113J(C11028L0 c11028l0, C11114t0 c11114t0, boolean z8) {
        this.f11143m = 5;
        this.f11146p = c11028l0;
        this.f11145o = c11114t0;
        this.f11144n = z8;
    }

    /* renamed from: c */
    private final void m5485c(Throwable th) {
    }
}
