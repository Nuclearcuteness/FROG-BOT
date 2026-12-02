package p359p0;

import android.graphics.Bitmap;
import android.os.Build;

/* renamed from: p0.h */
/* loaded from: classes.dex */
public final class C10532h {

    /* renamed from: a */
    public final Bitmap f44691a;

    public C10532h(Bitmap bitmap) {
        this.f44691a = bitmap;
    }

    /* renamed from: a */
    public final int m17030a() {
        Bitmap.Config config;
        Bitmap.Config config2;
        Bitmap.Config config3 = this.f44691a.getConfig();
        if (config3 == Bitmap.Config.ALPHA_8) {
            return 1;
        }
        if (config3 == Bitmap.Config.RGB_565) {
            return 2;
        }
        if (config3 == Bitmap.Config.ARGB_4444) {
            return 0;
        }
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 26) {
            config2 = Bitmap.Config.RGBA_F16;
            if (config3 == config2) {
                return 3;
            }
        }
        if (i8 < 26) {
            return 0;
        }
        config = Bitmap.Config.HARDWARE;
        return config3 == config ? 4 : 0;
    }
}
