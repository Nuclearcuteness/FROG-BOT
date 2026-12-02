package p021C3;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* renamed from: C3.i */
/* loaded from: classes.dex */
public abstract class AbstractC0457i {
    /* renamed from: a */
    public static PackageInfo m1157a(PackageManager packageManager, Context context) {
        return packageManager.getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L));
    }
}
