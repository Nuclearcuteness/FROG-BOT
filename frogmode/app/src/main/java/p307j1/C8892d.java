package p307j1;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.Log;
import p339m6.RunnableC10201z;

/* renamed from: j1.d */
/* loaded from: classes3.dex */
public final class C8892d implements Application.ActivityLifecycleCallbacks {

    /* renamed from: m */
    public Object f37184m;

    /* renamed from: n */
    public Activity f37185n;

    /* renamed from: o */
    public final int f37186o;

    /* renamed from: p */
    public boolean f37187p = false;

    /* renamed from: q */
    public boolean f37188q = false;

    /* renamed from: r */
    public boolean f37189r = false;

    public C8892d(Activity activity) {
        this.f37185n = activity;
        this.f37186o = activity.hashCode();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (this.f37185n == activity) {
            this.f37185n = null;
            this.f37188q = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        if (!this.f37188q || this.f37189r || this.f37187p) {
            return;
        }
        Object obj = this.f37184m;
        try {
            Object obj2 = AbstractC8893e.f37192c.get(activity);
            if (obj2 == obj && activity.hashCode() == this.f37186o) {
                AbstractC8893e.f37196g.postAtFrontOfQueue(new RunnableC10201z(AbstractC8893e.f37191b.get(activity), 17, obj2));
                this.f37189r = true;
                this.f37184m = null;
            }
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        if (this.f37185n == activity) {
            this.f37187p = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
