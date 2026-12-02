package p070I0;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import p105M0.C2995d;

/* renamed from: I0.Z */
/* loaded from: classes.dex */
public final class ComponentCallbacks2C1583Z implements ComponentCallbacks2 {

    /* renamed from: m */
    public final /* synthetic */ C2995d f5586m;

    public ComponentCallbacks2C1583Z(C2995d c2995d) {
        this.f5586m = c2995d;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        C2995d c2995d = this.f5586m;
        synchronized (c2995d) {
            c2995d.f10824a.m17419a();
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        C2995d c2995d = this.f5586m;
        synchronized (c2995d) {
            c2995d.f10824a.m17419a();
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i8) {
        C2995d c2995d = this.f5586m;
        synchronized (c2995d) {
            c2995d.f10824a.m17419a();
        }
    }
}
