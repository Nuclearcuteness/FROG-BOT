package p008B;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import p174U3.AbstractC4759u;
import p394t1.C10928Y;
import p394t1.C10951k0;
import p394t1.C10955m0;
import p394t1.InterfaceC10956n;

/* renamed from: B.b0 */
/* loaded from: classes.dex */
public final class RunnableC0221b0 implements Runnable, InterfaceC10956n, View.OnAttachStateChangeListener {

    /* renamed from: m */
    public WindowInsets f769m;

    /* renamed from: n */
    public final int f770n;

    /* renamed from: o */
    public final C0194G0 f771o;

    /* renamed from: p */
    public boolean f772p;

    /* renamed from: q */
    public boolean f773q;

    /* renamed from: r */
    public C10955m0 f774r;

    public RunnableC0221b0(C0194G0 c0194g0) {
        this.f770n = !c0194g0.f684t ? 1 : 0;
        this.f771o = c0194g0;
    }

    @Override // p394t1.InterfaceC10956n
    /* renamed from: a */
    public final C10955m0 mo553a(View view, C10955m0 c10955m0) {
        this.f774r = c10955m0;
        C0194G0 c0194g0 = this.f771o;
        c0194g0.getClass();
        C10951k0 c10951k0 = c10955m0.f46590a;
        c0194g0.f682r.m488f(AbstractC4759u.m7882Z(c10951k0.mo17840f(8)));
        if (this.f772p) {
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
            }
        } else if (!this.f773q) {
            c0194g0.f683s.m488f(AbstractC4759u.m7882Z(c10951k0.mo17840f(8)));
            C0194G0.m490a(c0194g0, c10955m0);
        }
        return c0194g0.f684t ? C10955m0.f46589b : c10955m0;
    }

    /* renamed from: b */
    public final void m554b(C10928Y c10928y) {
        this.f772p = false;
        this.f773q = false;
        C10955m0 c10955m0 = this.f774r;
        if (c10928y.f46533a.mo17792a() != 0 && c10955m0 != null) {
            C0194G0 c0194g0 = this.f771o;
            c0194g0.getClass();
            C10951k0 c10951k0 = c10955m0.f46590a;
            c0194g0.f683s.m488f(AbstractC4759u.m7882Z(c10951k0.mo17840f(8)));
            c0194g0.f682r.m488f(AbstractC4759u.m7882Z(c10951k0.mo17840f(8)));
            C0194G0.m490a(c0194g0, c10955m0);
        }
        this.f774r = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.requestApplyInsets();
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f772p) {
            this.f772p = false;
            this.f773q = false;
            C10955m0 c10955m0 = this.f774r;
            if (c10955m0 != null) {
                C0194G0 c0194g0 = this.f771o;
                c0194g0.getClass();
                c0194g0.f683s.m488f(AbstractC4759u.m7882Z(c10955m0.f46590a.mo17840f(8)));
                C0194G0.m490a(c0194g0, c10955m0);
                this.f774r = null;
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
