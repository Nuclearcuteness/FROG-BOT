package p132P3;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10102f;
import p338m5.AbstractC10160c;
import p338m5.C10158a;
import p350o0.C10336f;

/* renamed from: P3.b */
/* loaded from: classes3.dex */
public final class C3494b implements Drawable.Callback {

    /* renamed from: m */
    public final /* synthetic */ int f12688m;

    /* renamed from: n */
    public Object f12689n;

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        switch (this.f12688m) {
            case 0:
                ((C3497e) this.f12689n).invalidateSelf();
                break;
            case 1:
                break;
            default:
                AbstractC5444k.m9028h(drawable, "d");
                C10158a c10158a = (C10158a) this.f12689n;
                c10158a.f43495r.setValue(Integer.valueOf(((Number) c10158a.f43495r.getValue()).intValue() + 1));
                Object obj = AbstractC10160c.f43499a;
                Drawable drawable2 = c10158a.f43494q;
                c10158a.f43496s.setValue(new C10336f((drawable2.getIntrinsicWidth() < 0 || drawable2.getIntrinsicHeight() < 0) ? 9205357640488583168L : AbstractC10102f.m16043J(drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight())));
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [E6.g, java.lang.Object] */
    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j8) {
        switch (this.f12688m) {
            case 0:
                ((C3497e) this.f12689n).scheduleSelf(runnable, j8);
                break;
            case 1:
                Drawable.Callback callback = (Drawable.Callback) this.f12689n;
                if (callback != null) {
                    callback.scheduleDrawable(drawable, runnable, j8);
                    break;
                }
                break;
            default:
                AbstractC5444k.m9028h(drawable, "d");
                AbstractC5444k.m9028h(runnable, "what");
                ((Handler) AbstractC10160c.f43499a.getValue()).postAtTime(runnable, j8);
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [E6.g, java.lang.Object] */
    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        switch (this.f12688m) {
            case 0:
                ((C3497e) this.f12689n).unscheduleSelf(runnable);
                break;
            case 1:
                Drawable.Callback callback = (Drawable.Callback) this.f12689n;
                if (callback != null) {
                    callback.unscheduleDrawable(drawable, runnable);
                    break;
                }
                break;
            default:
                AbstractC5444k.m9028h(drawable, "d");
                AbstractC5444k.m9028h(runnable, "what");
                ((Handler) AbstractC10160c.f43499a.getValue()).removeCallbacks(runnable);
                break;
        }
    }

    public /* synthetic */ C3494b(int i8, Object obj) {
        this.f12688m = i8;
        this.f12689n = obj;
    }

    /* renamed from: a */
    private final void m6496a(Drawable drawable) {
    }
}
