package p403u3;

import android.media.session.MediaSessionManager;
import android.os.Build;
import android.text.TextUtils;

/* renamed from: u3.U */
/* loaded from: classes3.dex */
public final class C11274U {

    /* renamed from: a */
    public final C11276W f47931a;

    public C11274U(int i8, int i9, String str) {
        if (str == null) {
            throw new NullPointerException("package shouldn't be null");
        }
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("packageName should be nonempty");
        }
        if (Build.VERSION.SDK_INT >= 28) {
            this.f47931a = new C11275V(i8, i9, str);
        } else {
            this.f47931a = new C11276W(i8, i9, str);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11274U)) {
            return false;
        }
        return this.f47931a.equals(((C11274U) obj).f47931a);
    }

    public final int hashCode() {
        return this.f47931a.hashCode();
    }

    public C11274U(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
        String packageName;
        String packageName2;
        int pid;
        int uid;
        packageName = remoteUserInfo.getPackageName();
        if (packageName != null) {
            if (!TextUtils.isEmpty(packageName)) {
                packageName2 = remoteUserInfo.getPackageName();
                pid = remoteUserInfo.getPid();
                uid = remoteUserInfo.getUid();
                this.f47931a = new C11275V(pid, uid, packageName2);
                return;
            }
            throw new IllegalArgumentException("packageName should be nonempty");
        }
        throw new NullPointerException("package shouldn't be null");
    }
}
