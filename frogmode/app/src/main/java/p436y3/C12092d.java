package p436y3;

import android.media.MediaRouter2$RouteCallback;
import java.util.List;

/* renamed from: y3.d */
/* loaded from: classes3.dex */
public final class C12092d extends MediaRouter2$RouteCallback {

    /* renamed from: a */
    public final /* synthetic */ int f51016a;

    /* renamed from: b */
    public final /* synthetic */ C12095g f51017b;

    public /* synthetic */ C12092d(C12095g c12095g, int i8) {
        this.f51016a = i8;
        this.f51017b = c12095g;
    }

    public void onRoutesAdded(List list) {
        switch (this.f51016a) {
            case 0:
                this.f51017b.m19315j();
                break;
            default:
                super.onRoutesAdded(list);
                break;
        }
    }

    public void onRoutesChanged(List list) {
        switch (this.f51016a) {
            case 0:
                this.f51017b.m19315j();
                break;
            default:
                super.onRoutesChanged(list);
                break;
        }
    }

    public void onRoutesRemoved(List list) {
        switch (this.f51016a) {
            case 0:
                this.f51017b.m19315j();
                break;
            default:
                super.onRoutesRemoved(list);
                break;
        }
    }

    public void onRoutesUpdated(List list) {
        switch (this.f51016a) {
            case 1:
                this.f51017b.m19315j();
                break;
            default:
                super.onRoutesUpdated(list);
                break;
        }
    }
}
