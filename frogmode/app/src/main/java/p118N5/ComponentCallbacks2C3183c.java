package p118N5;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import p220Z5.HandlerC5847e;

/* renamed from: N5.c */
/* loaded from: classes3.dex */
public final class ComponentCallbacks2C3183c implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* renamed from: q */
    public static final ComponentCallbacks2C3183c f11503q = new ComponentCallbacks2C3183c();

    /* renamed from: m */
    public final AtomicBoolean f11504m = new AtomicBoolean();

    /* renamed from: n */
    public final AtomicBoolean f11505n = new AtomicBoolean();

    /* renamed from: o */
    public final ArrayList f11506o = new ArrayList();

    /* renamed from: p */
    public boolean f11507p = false;

    /* renamed from: a */
    public final void m5566a(C3195o c3195o) {
        synchronized (f11503q) {
            this.f11506o.add(c3195o);
        }
    }

    /* renamed from: b */
    public final void m5567b(boolean z8) {
        synchronized (f11503q) {
            try {
                ArrayList arrayList = this.f11506o;
                int size = arrayList.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj = arrayList.get(i8);
                    i8++;
                    HandlerC5847e handlerC5847e = ((C3195o) obj).f11534a.f11524y;
                    handlerC5847e.sendMessage(handlerC5847e.obtainMessage(1, Boolean.valueOf(z8)));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        AtomicBoolean atomicBoolean = this.f11505n;
        boolean compareAndSet = this.f11504m.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (compareAndSet) {
            m5567b(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        AtomicBoolean atomicBoolean = this.f11505n;
        boolean compareAndSet = this.f11504m.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (compareAndSet) {
            m5567b(false);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i8) {
        if (i8 == 20 && this.f11504m.compareAndSet(false, true)) {
            this.f11505n.set(true);
            m5567b(true);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
