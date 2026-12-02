package p028D1;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import p002A1.C0027a;

/* renamed from: D1.d */
/* loaded from: classes.dex */
public final class C0532d extends C0027a {
    @Override // p002A1.C0027a
    /* renamed from: j */
    public final Signature[] mo36j(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }
}
