package p055G2;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build;
import android.view.Display;
import android.view.Surface;
import p199X1.AbstractC5622e;

/* renamed from: G2.L */
/* loaded from: classes3.dex */
public final class C1205L {

    /* renamed from: a */
    public final C1222g f4134a;

    /* renamed from: b */
    public final C1203J f4135b;

    /* renamed from: c */
    public final ChoreographerFrameCallbackC1204K f4136c;

    /* renamed from: d */
    public boolean f4137d;

    /* renamed from: e */
    public Surface f4138e;

    /* renamed from: f */
    public float f4139f;

    /* renamed from: g */
    public float f4140g;

    /* renamed from: h */
    public float f4141h;

    /* renamed from: i */
    public float f4142i;

    /* renamed from: j */
    public int f4143j;

    /* renamed from: k */
    public long f4144k;

    /* renamed from: l */
    public long f4145l;

    /* renamed from: m */
    public long f4146m;

    /* renamed from: n */
    public long f4147n;

    /* renamed from: o */
    public long f4148o;

    /* renamed from: p */
    public long f4149p;

    /* renamed from: q */
    public long f4150q;

    public C1205L(Context context) {
        DisplayManager displayManager;
        C1222g c1222g = new C1222g();
        c1222g.f4200a = new C1221f();
        c1222g.f4201b = new C1221f();
        c1222g.f4203d = -9223372036854775807L;
        this.f4134a = c1222g;
        C1203J c1203j = (context == null || (displayManager = (DisplayManager) context.getSystemService("display")) == null) ? null : new C1203J(this, displayManager);
        this.f4135b = c1203j;
        this.f4136c = c1203j != null ? ChoreographerFrameCallbackC1204K.f4129q : null;
        this.f4144k = -9223372036854775807L;
        this.f4145l = -9223372036854775807L;
        this.f4139f = -1.0f;
        this.f4142i = 1.0f;
        this.f4143j = 0;
    }

    /* renamed from: a */
    public static void m2481a(C1205L c1205l, Display display) {
        c1205l.getClass();
        if (display != null) {
            long refreshRate = (long) (1.0E9d / display.getRefreshRate());
            c1205l.f4144k = refreshRate;
            c1205l.f4145l = (refreshRate * 80) / 100;
        } else {
            AbstractC5622e.m9364k("VideoFrameReleaseHelper", "Unable to query display refresh rate");
            c1205l.f4144k = -9223372036854775807L;
            c1205l.f4145l = -9223372036854775807L;
        }
    }

    /* renamed from: b */
    public final void m2482b() {
        Surface surface;
        if (Build.VERSION.SDK_INT < 30 || (surface = this.f4138e) == null || this.f4143j == Integer.MIN_VALUE || this.f4141h == 0.0f) {
            return;
        }
        this.f4141h = 0.0f;
        try {
            surface.setFrameRate(0.0f, 0);
        } catch (IllegalStateException e3) {
            AbstractC5622e.m9358e("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2483c() {
        float f8;
        float f9;
        if (Build.VERSION.SDK_INT < 30 || this.f4138e == null) {
            return;
        }
        C1222g c1222g = this.f4134a;
        if (!c1222g.f4200a.m2523a()) {
            f8 = this.f4139f;
        } else if (c1222g.f4200a.m2523a()) {
            f8 = (float) (1.0E9d / (c1222g.f4200a.f4196e != 0 ? r2.f4197f / r4 : 0L));
        } else {
            f8 = -1.0f;
        }
        float f10 = this.f4140g;
        if (f8 == f10) {
            return;
        }
        if (f8 != -1.0f && f10 != -1.0f) {
            if (c1222g.f4200a.m2523a()) {
                if ((c1222g.f4200a.m2523a() ? c1222g.f4200a.f4197f : -9223372036854775807L) >= 5000000000L) {
                    f9 = 0.02f;
                    if (Math.abs(f8 - this.f4140g) < f9) {
                        return;
                    }
                }
            }
            f9 = 1.0f;
            if (Math.abs(f8 - this.f4140g) < f9) {
            }
        } else if (f8 == -1.0f && c1222g.f4204e < 30) {
            return;
        }
        this.f4140g = f8;
        m2484d(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0035  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m2484d(boolean z8) {
        Surface surface;
        float f8;
        if (Build.VERSION.SDK_INT < 30 || (surface = this.f4138e) == null || this.f4143j == Integer.MIN_VALUE) {
            return;
        }
        try {
            if (this.f4137d) {
                float f9 = this.f4140g;
                if (f9 != -1.0f) {
                    f8 = f9 * this.f4142i;
                    if (z8 && this.f4141h == f8) {
                        return;
                    }
                    this.f4141h = f8;
                    surface.setFrameRate(f8, f8 != 0.0f ? 0 : 1);
                    return;
                }
            }
            surface.setFrameRate(f8, f8 != 0.0f ? 0 : 1);
            return;
        } catch (IllegalStateException e3) {
            AbstractC5622e.m9358e("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e3);
            return;
        }
        f8 = 0.0f;
        if (z8) {
        }
        this.f4141h = f8;
    }
}
