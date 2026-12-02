package android.support.v4.media.session;

import android.media.session.MediaSessionManager;
import android.text.TextUtils;
import p138Q1.C3646a;
import p138Q1.C3647b;

/* renamed from: android.support.v4.media.session.v */
/* loaded from: classes3.dex */
public class C6058v extends C6057u {
    @Override // android.support.v4.media.session.C6057u
    /* renamed from: c */
    public final C3646a mo10058c() {
        MediaSessionManager.RemoteUserInfo currentControllerInfo;
        String packageName;
        String packageName2;
        int pid;
        int uid;
        currentControllerInfo = this.f24108a.getCurrentControllerInfo();
        C3646a c3646a = new C3646a();
        packageName = currentControllerInfo.getPackageName();
        if (packageName == null) {
            throw new NullPointerException("package shouldn't be null");
        }
        if (TextUtils.isEmpty(packageName)) {
            throw new IllegalArgumentException("packageName should be nonempty");
        }
        packageName2 = currentControllerInfo.getPackageName();
        pid = currentControllerInfo.getPid();
        uid = currentControllerInfo.getUid();
        c3646a.f13234a = new C3647b(pid, uid, packageName2);
        return c3646a;
    }

    @Override // android.support.v4.media.session.C6057u
    /* renamed from: f */
    public final void mo10061f(C3646a c3646a) {
    }
}
