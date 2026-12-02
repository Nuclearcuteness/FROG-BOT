package p070I0;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import p105M0.C2992a;
import p105M0.C2994c;

/* renamed from: I0.Y */
/* loaded from: classes.dex */
public final class ComponentCallbacks2C1581Y implements ComponentCallbacks2 {

    /* renamed from: m */
    public final /* synthetic */ Configuration f5583m;

    /* renamed from: n */
    public final /* synthetic */ C2994c f5584n;

    public ComponentCallbacks2C1581Y(Configuration configuration, C2994c c2994c) {
        this.f5583m = configuration;
        this.f5584n = c2994c;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        Configuration configuration2 = this.f5583m;
        int updateFrom = configuration2.updateFrom(configuration);
        Iterator it = this.f5584n.f10823a.entrySet().iterator();
        while (it.hasNext()) {
            C2992a c2992a = (C2992a) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
            if (c2992a == null || Configuration.needNewResources(updateFrom, c2992a.m5280a())) {
                it.remove();
            }
        }
        configuration2.setTo(configuration);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.f5584n.f10823a.clear();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i8) {
        this.f5584n.f10823a.clear();
    }
}
