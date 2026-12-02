package p403u3;

import android.media.session.MediaSessionManager;

/* renamed from: u3.v */
/* loaded from: classes3.dex */
public final class C11303v extends C11302u {

    /* renamed from: t */
    public final /* synthetic */ AbstractServiceC11307z f48001t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11303v(AbstractServiceC11307z abstractServiceC11307z) {
        super(abstractServiceC11307z);
        this.f48001t = abstractServiceC11307z;
    }

    @Override // p003A2.C0064d0
    /* renamed from: p */
    public final C11274U mo220p() {
        MediaSessionManager.RemoteUserInfo currentBrowserInfo;
        AbstractServiceC11307z abstractServiceC11307z = this.f48001t;
        C11297p c11297p = abstractServiceC11307z.f48024r;
        if (c11297p == null) {
            throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
        }
        if (c11297p != abstractServiceC11307z.f48021o) {
            return c11297p.f47992d;
        }
        C11298q c11298q = (C11298q) this.f164o;
        c11298q.getClass();
        currentBrowserInfo = c11298q.getCurrentBrowserInfo();
        return new C11274U(currentBrowserInfo);
    }
}
