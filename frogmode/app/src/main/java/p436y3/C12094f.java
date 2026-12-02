package p436y3;

import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$TransferCallback;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import p394t1.AbstractC10935c0;

/* renamed from: y3.f */
/* loaded from: classes3.dex */
public final class C12094f extends MediaRouter2$TransferCallback {

    /* renamed from: a */
    public final /* synthetic */ C12095g f51018a;

    public C12094f(C12095g c12095g) {
        this.f51018a = c12095g;
    }

    public final void onStop(MediaRouter2.RoutingController routingController) {
        C12095g c12095g = this.f51018a;
        AbstractC12102n abstractC12102n = (AbstractC12102n) c12095g.f51025w.remove(routingController);
        if (abstractC12102n == null) {
            Log.w("MR2Provider", "onStop: No matching routeController found. routingController=" + routingController);
            return;
        }
        C12112x c12112x = c12095g.f51024v.f51067a;
        if (abstractC12102n != c12112x.f51100u) {
            C12112x c12112x2 = C12068C.f50929c;
            return;
        }
        C12066A m19338c = c12112x.m19338c();
        if (c12112x.m19340e() != m19338c) {
            c12112x.m19346k(m19338c, 2);
        }
    }

    public final void onTransfer(MediaRouter2.RoutingController routingController, MediaRouter2.RoutingController routingController2) {
        MediaRouter2.RoutingController systemController;
        List selectedRoutes;
        String id;
        C12066A c12066a;
        this.f51018a.f51025w.remove(routingController);
        systemController = this.f51018a.f51023u.getSystemController();
        if (routingController2 == systemController) {
            C12112x c12112x = this.f51018a.f51024v.f51067a;
            C12066A m19338c = c12112x.m19338c();
            if (c12112x.m19340e() != m19338c) {
                c12112x.m19346k(m19338c, 3);
                return;
            }
            return;
        }
        selectedRoutes = routingController2.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            Log.w("MR2Provider", "Selected routes are empty. This shouldn't happen.");
            return;
        }
        int i8 = 0;
        id = AbstractC10935c0.m17808b(selectedRoutes.get(0)).getId();
        this.f51018a.f51025w.put(routingController2, new C12090b(this.f51018a, routingController2, id));
        C12112x c12112x2 = this.f51018a.f51024v.f51067a;
        ArrayList arrayList = c12112x2.f51087h;
        int size = arrayList.size();
        while (true) {
            if (i8 >= size) {
                c12066a = null;
                break;
            }
            Object obj = arrayList.get(i8);
            i8++;
            c12066a = (C12066A) obj;
            if (c12066a.m19226c() == c12112x2.f51085f && TextUtils.equals(id, c12066a.f50908b)) {
                break;
            }
        }
        if (c12066a == null) {
            Log.w("MediaRouter", "onSelectRoute: The target RouteInfo is not found for descriptorId=" + id);
        } else {
            c12112x2.m19346k(c12066a, 3);
        }
        this.f51018a.m19316k(routingController2);
    }

    public final void onTransferFailure(MediaRoute2Info mediaRoute2Info) {
        Log.w("MR2Provider", "Transfer failed. requestedRoute=" + mediaRoute2Info);
    }
}
