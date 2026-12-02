package p436y3;

import android.media.MediaRouter;

/* renamed from: y3.T */
/* loaded from: classes3.dex */
public final class C12084T extends AbstractC12102n {

    /* renamed from: a */
    public final MediaRouter.RouteInfo f50984a;

    public C12084T(MediaRouter.RouteInfo routeInfo) {
        this.f50984a = routeInfo;
    }

    @Override // p436y3.AbstractC12102n
    /* renamed from: f */
    public final void mo19267f(int i8) {
        this.f50984a.requestSetVolume(i8);
    }

    @Override // p436y3.AbstractC12102n
    /* renamed from: i */
    public final void mo19270i(int i8) {
        this.f50984a.requestUpdateVolume(i8);
    }
}
