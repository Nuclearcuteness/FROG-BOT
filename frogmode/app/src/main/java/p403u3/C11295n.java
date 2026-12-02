package p403u3;

import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import p335m2.C10127h;

/* renamed from: u3.n */
/* loaded from: classes3.dex */
public final class C11295n {

    /* renamed from: b */
    public static final boolean f47980b = Log.isLoggable("MediaBrowserCompat", 3);

    /* renamed from: a */
    public final C11291j f47981a;

    public C11295n(Context context, ComponentName componentName, C10127h c10127h, Bundle bundle) {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 26) {
            this.f47981a = new C11293l(context, componentName, c10127h, bundle);
        } else if (i8 >= 23) {
            this.f47981a = new C11292k(context, componentName, c10127h, bundle);
        } else {
            this.f47981a = new C11291j(context, componentName, c10127h, bundle);
        }
    }
}
