package p055G2;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.view.Surface;
import p199X1.AbstractC5619b;
import p199X1.AbstractC5622e;
import p199X1.C5632o;

/* renamed from: G2.q */
/* loaded from: classes3.dex */
public final class C1232q extends Surface {

    /* renamed from: p */
    public static int f4271p;

    /* renamed from: q */
    public static boolean f4272q;

    /* renamed from: m */
    public final boolean f4273m;

    /* renamed from: n */
    public final HandlerThreadC1231p f4274n;

    /* renamed from: o */
    public boolean f4275o;

    public C1232q(HandlerThreadC1231p handlerThreadC1231p, SurfaceTexture surfaceTexture, boolean z8) {
        super(surfaceTexture);
        this.f4274n = handlerThreadC1231p;
        this.f4273m = z8;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0047 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0039 A[Catch: o -> 0x0045, TRY_LEAVE, TryCatch #0 {o -> 0x0045, blocks: (B:3:0x0001, B:7:0x0039, B:16:0x000d, B:18:0x0017, B:22:0x0024, B:25:0x0031), top: B:2:0x0001 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m2623a(Context context) {
        boolean m9353z;
        try {
            int i8 = Build.VERSION.SDK_INT;
            if (i8 >= 24 && ((i8 >= 26 || (!"samsung".equals(Build.MANUFACTURER) && !"XT1650".equals(Build.MODEL))) && (i8 >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")))) {
                m9353z = AbstractC5619b.m9353z("EGL_EXT_protected_content");
                if (m9353z) {
                    return 0;
                }
                return AbstractC5619b.m9353z("EGL_KHR_surfaceless_context") ? 1 : 2;
            }
            m9353z = false;
            if (m9353z) {
            }
        } catch (C5632o e3) {
            AbstractC5622e.m9357d("PlaceholderSurface", "Failed to determine secure mode due to GL error: " + e3.getMessage());
            return 0;
        }
    }

    /* renamed from: b */
    public static synchronized boolean m2624b(Context context) {
        boolean z8;
        synchronized (C1232q.class) {
            try {
                if (!f4272q) {
                    f4271p = m2623a(context);
                    f4272q = true;
                }
                z8 = f4271p != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z8;
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.f4274n) {
            try {
                if (!this.f4275o) {
                    HandlerThreadC1231p handlerThreadC1231p = this.f4274n;
                    handlerThreadC1231p.f4267n.getClass();
                    handlerThreadC1231p.f4267n.sendEmptyMessage(2);
                    this.f4275o = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
