package p436y3;

import android.media.MediaRouter;

/* renamed from: y3.E */
/* loaded from: classes3.dex */
public final class C12070E extends MediaRouter.VolumeCallback {

    /* renamed from: a */
    public final InterfaceC12069D f50932a;

    public C12070E(InterfaceC12069D interfaceC12069D) {
        this.f50932a = interfaceC12069D;
    }

    @Override // android.media.MediaRouter.VolumeCallback
    public final void onVolumeSetRequest(MediaRouter.RouteInfo routeInfo, int i8) {
        this.f50932a.mo19254a(routeInfo, i8);
    }

    @Override // android.media.MediaRouter.VolumeCallback
    public final void onVolumeUpdateRequest(MediaRouter.RouteInfo routeInfo, int i8) {
        this.f50932a.mo19255b(routeInfo, i8);
    }
}
