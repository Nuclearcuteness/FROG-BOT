package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import p195W6.AbstractC5444k;

/* renamed from: androidx.lifecycle.E */
/* loaded from: classes.dex */
public abstract class AbstractC6182E {
    /* renamed from: a */
    public static final void m10564a(Activity activity, Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        AbstractC5444k.m9028h(activity, "activity");
        AbstractC5444k.m9028h(activityLifecycleCallbacks, "callback");
        activity.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
    }
}
