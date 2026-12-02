package p367q;

import android.os.Looper;
import p333m0.AbstractC10108l;

/* renamed from: q.b */
/* loaded from: classes.dex */
public final class C10654b extends AbstractC10108l {

    /* renamed from: b */
    public static volatile C10654b f45400b;

    /* renamed from: c */
    public static final ExecutorC10653a f45401c = new ExecutorC10653a(0);

    /* renamed from: a */
    public final C10656d f45402a = new C10656d();

    /* renamed from: y0 */
    public static C10654b m17147y0() {
        if (f45400b != null) {
            return f45400b;
        }
        synchronized (C10654b.class) {
            try {
                if (f45400b == null) {
                    f45400b = new C10654b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f45400b;
    }

    /* renamed from: z0 */
    public final void m17148z0(Runnable runnable) {
        C10656d c10656d = this.f45402a;
        if (c10656d.f45406c == null) {
            synchronized (c10656d.f45404a) {
                try {
                    if (c10656d.f45406c == null) {
                        c10656d.f45406c = C10656d.m17149y0(Looper.getMainLooper());
                    }
                } finally {
                }
            }
        }
        c10656d.f45406c.post(runnable);
    }
}
