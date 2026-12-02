package p436y3;

import android.media.MediaRouter;
import android.os.Bundle;
import android.util.Log;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;

/* renamed from: y3.G */
/* loaded from: classes3.dex */
public final class C12072G extends MediaRouter.Callback {

    /* renamed from: a */
    public final C12087W f50933a;

    public C12072G(C12087W c12087w) {
        this.f50933a = c12087w;
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        C12087W c12087w = this.f50933a;
        if (c12087w.m19289i(routeInfo)) {
            c12087w.m19299u();
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int m19290j;
        C12087W c12087w = this.f50933a;
        c12087w.getClass();
        if (C12087W.m19288o(routeInfo) != null || (m19290j = c12087w.m19290j(routeInfo)) < 0) {
            return;
        }
        C12085U c12085u = (C12085U) c12087w.f50994C.get(m19290j);
        String str = c12085u.f50986b;
        CharSequence name = c12085u.f50985a.getName(c12087w.f51051m);
        C12096h c12096h = new C12096h(str, name != null ? name.toString() : "");
        c12087w.mo19287q(c12085u, c12096h);
        c12085u.f50987c = c12096h.m19318b();
        c12087w.m19299u();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i8) {
        this.f50933a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        Display display;
        C12087W c12087w = this.f50933a;
        int m19290j = c12087w.m19290j(routeInfo);
        if (m19290j >= 0) {
            C12085U c12085u = (C12085U) c12087w.f50994C.get(m19290j);
            try {
                display = routeInfo.getPresentationDisplay();
            } catch (NoSuchMethodError e3) {
                Log.w("MediaRouterJellybeanMr1", "Cannot get presentation display for the route.", e3);
                display = null;
            }
            int displayId = display != null ? display.getDisplayId() : -1;
            if (displayId != c12085u.f50987c.f51033a.getInt("presentationDisplayId", -1)) {
                C12097i c12097i = c12085u.f50987c;
                new ArrayList();
                new ArrayList();
                new HashSet();
                if (c12097i == null) {
                    throw new IllegalArgumentException("descriptor must not be null");
                }
                Bundle bundle = new Bundle(c12097i.f51033a);
                ArrayList m19321c = c12097i.m19321c();
                ArrayList m19320b = c12097i.m19320b();
                HashSet m19319a = c12097i.m19319a();
                bundle.putInt("presentationDisplayId", displayId);
                bundle.putParcelableArrayList("controlFilters", new ArrayList<>(m19320b));
                bundle.putStringArrayList("groupMemberIds", new ArrayList<>(m19321c));
                bundle.putStringArrayList("allowedPackages", new ArrayList<>(m19319a));
                c12085u.f50987c = new C12097i(bundle);
                c12087w.m19299u();
            }
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int m19290j;
        C12087W c12087w = this.f50933a;
        c12087w.getClass();
        if (C12087W.m19288o(routeInfo) != null || (m19290j = c12087w.m19290j(routeInfo)) < 0) {
            return;
        }
        c12087w.f50994C.remove(m19290j);
        c12087w.m19299u();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteSelected(MediaRouter mediaRouter, int i8, MediaRouter.RouteInfo routeInfo) {
        C12066A m19354a;
        C12087W c12087w = this.f50933a;
        if (routeInfo != c12087w.f50997v.getSelectedRoute(8388611)) {
            return;
        }
        C12086V m19288o = C12087W.m19288o(routeInfo);
        if (m19288o != null) {
            m19288o.f50988a.m19235l();
            return;
        }
        int m19290j = c12087w.m19290j(routeInfo);
        if (m19290j >= 0) {
            String str = ((C12085U) c12087w.f50994C.get(m19290j)).f50986b;
            C12112x c12112x = c12087w.f50996u;
            c12112x.f51093n.removeMessages(262);
            C12114z m19339d = c12112x.m19339d(c12112x.f51082c);
            if (m19339d == null || (m19354a = m19339d.m19354a(str)) == null) {
                return;
            }
            m19354a.m19235l();
        }
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteUngrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup) {
        this.f50933a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteUnselected(MediaRouter mediaRouter, int i8, MediaRouter.RouteInfo routeInfo) {
        this.f50933a.getClass();
    }

    @Override // android.media.MediaRouter.Callback
    public final void onRouteVolumeChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int m19290j;
        C12087W c12087w = this.f50933a;
        c12087w.getClass();
        if (C12087W.m19288o(routeInfo) != null || (m19290j = c12087w.m19290j(routeInfo)) < 0) {
            return;
        }
        C12085U c12085u = (C12085U) c12087w.f50994C.get(m19290j);
        int volume = routeInfo.getVolume();
        if (volume != c12085u.f50987c.f51033a.getInt("volume")) {
            C12097i c12097i = c12085u.f50987c;
            new ArrayList();
            new ArrayList();
            new HashSet();
            if (c12097i == null) {
                throw new IllegalArgumentException("descriptor must not be null");
            }
            Bundle bundle = new Bundle(c12097i.f51033a);
            ArrayList m19321c = c12097i.m19321c();
            ArrayList m19320b = c12097i.m19320b();
            HashSet m19319a = c12097i.m19319a();
            bundle.putInt("volume", volume);
            bundle.putParcelableArrayList("controlFilters", new ArrayList<>(m19320b));
            bundle.putStringArrayList("groupMemberIds", new ArrayList<>(m19321c));
            bundle.putStringArrayList("allowedPackages", new ArrayList<>(m19319a));
            c12085u.f50987c = new C12097i(bundle);
            c12087w.m19299u();
        }
    }
}
