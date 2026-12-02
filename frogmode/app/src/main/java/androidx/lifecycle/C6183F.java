package androidx.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import p195W6.AbstractC5444k;

/* renamed from: androidx.lifecycle.F */
/* loaded from: classes.dex */
public final class C6183F extends AbstractC6215h {
    final /* synthetic */ C6184G this$0;

    /* renamed from: androidx.lifecycle.F$a */
    public static final class a extends AbstractC6215h {
        final /* synthetic */ C6184G this$0;

        public a(C6184G c6184g) {
            this.this$0 = c6184g;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            AbstractC5444k.m9028h(activity, "activity");
            this.this$0.m10565c();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            AbstractC5444k.m9028h(activity, "activity");
            C6184G c6184g = this.this$0;
            int i8 = c6184g.f24786m + 1;
            c6184g.f24786m = i8;
            if (i8 == 1 && c6184g.f24789p) {
                c6184g.f24791r.m10603k(EnumC6222o.ON_START);
                c6184g.f24789p = false;
            }
        }
    }

    public C6183F(C6184G c6184g) {
        this.this$0 = c6184g;
    }

    @Override // androidx.lifecycle.AbstractC6215h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        AbstractC5444k.m9028h(activity, "activity");
        if (Build.VERSION.SDK_INT < 29) {
            int i8 = FragmentC6192O.f24821n;
            Fragment findFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            AbstractC5444k.m9026f(findFragmentByTag, "null cannot be cast to non-null type androidx.lifecycle.ReportFragment");
            ((FragmentC6192O) findFragmentByTag).f24822m = this.this$0.f24793t;
        }
    }

    @Override // androidx.lifecycle.AbstractC6215h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        AbstractC5444k.m9028h(activity, "activity");
        C6184G c6184g = this.this$0;
        int i8 = c6184g.f24787n - 1;
        c6184g.f24787n = i8;
        if (i8 == 0) {
            Handler handler = c6184g.f24790q;
            AbstractC5444k.m9025e(handler);
            handler.postDelayed(c6184g.f24792s, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        AbstractC5444k.m9028h(activity, "activity");
        AbstractC6182E.m10564a(activity, new a(this.this$0));
    }

    @Override // androidx.lifecycle.AbstractC6215h, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        AbstractC5444k.m9028h(activity, "activity");
        C6184G c6184g = this.this$0;
        int i8 = c6184g.f24786m - 1;
        c6184g.f24786m = i8;
        if (i8 == 0 && c6184g.f24788o) {
            c6184g.f24791r.m10603k(EnumC6222o.ON_STOP);
            c6184g.f24789p = true;
        }
    }
}
