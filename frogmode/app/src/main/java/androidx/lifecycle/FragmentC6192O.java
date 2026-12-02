package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import p009B0.C0307x;
import p195W6.AbstractC5444k;

/* renamed from: androidx.lifecycle.O */
/* loaded from: classes.dex */
public class FragmentC6192O extends Fragment {

    /* renamed from: n */
    public static final /* synthetic */ int f24821n = 0;

    /* renamed from: m */
    public C0307x f24822m;

    /* renamed from: androidx.lifecycle.O$a */
    public static final class a implements Application.ActivityLifecycleCallbacks {
        public static final C6191N Companion = new C6191N();

        public static final void registerIn(Activity activity) {
            Companion.getClass();
            AbstractC5444k.m9028h(activity, "activity");
            activity.registerActivityLifecycleCallbacks(new a());
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            AbstractC5444k.m9028h(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            AbstractC5444k.m9028h(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            AbstractC5444k.m9028h(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostCreated(Activity activity, Bundle bundle) {
            AbstractC5444k.m9028h(activity, "activity");
            int i8 = FragmentC6192O.f24821n;
            AbstractC6190M.m10566a(activity, EnumC6222o.ON_CREATE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            AbstractC5444k.m9028h(activity, "activity");
            int i8 = FragmentC6192O.f24821n;
            AbstractC6190M.m10566a(activity, EnumC6222o.ON_RESUME);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            AbstractC5444k.m9028h(activity, "activity");
            int i8 = FragmentC6192O.f24821n;
            AbstractC6190M.m10566a(activity, EnumC6222o.ON_START);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreDestroyed(Activity activity) {
            AbstractC5444k.m9028h(activity, "activity");
            int i8 = FragmentC6192O.f24821n;
            AbstractC6190M.m10566a(activity, EnumC6222o.ON_DESTROY);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPrePaused(Activity activity) {
            AbstractC5444k.m9028h(activity, "activity");
            int i8 = FragmentC6192O.f24821n;
            AbstractC6190M.m10566a(activity, EnumC6222o.ON_PAUSE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStopped(Activity activity) {
            AbstractC5444k.m9028h(activity, "activity");
            int i8 = FragmentC6192O.f24821n;
            AbstractC6190M.m10566a(activity, EnumC6222o.ON_STOP);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            AbstractC5444k.m9028h(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            AbstractC5444k.m9028h(activity, "activity");
            AbstractC5444k.m9028h(bundle, "bundle");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            AbstractC5444k.m9028h(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            AbstractC5444k.m9028h(activity, "activity");
        }
    }

    /* renamed from: a */
    public final void m10568a(EnumC6222o enumC6222o) {
        if (Build.VERSION.SDK_INT < 29) {
            Activity activity = getActivity();
            AbstractC5444k.m9027g(activity, "activity");
            AbstractC6190M.m10566a(activity, enumC6222o);
        }
    }

    @Override // android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        m10568a(EnumC6222o.ON_CREATE);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        m10568a(EnumC6222o.ON_DESTROY);
        this.f24822m = null;
    }

    @Override // android.app.Fragment
    public final void onPause() {
        super.onPause();
        m10568a(EnumC6222o.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        C0307x c0307x = this.f24822m;
        if (c0307x != null) {
            ((C6184G) c0307x.f990n).m10565c();
        }
        m10568a(EnumC6222o.ON_RESUME);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        C0307x c0307x = this.f24822m;
        if (c0307x != null) {
            C6184G c6184g = (C6184G) c0307x.f990n;
            int i8 = c6184g.f24786m + 1;
            c6184g.f24786m = i8;
            if (i8 == 1 && c6184g.f24789p) {
                c6184g.f24791r.m10603k(EnumC6222o.ON_START);
                c6184g.f24789p = false;
            }
        }
        m10568a(EnumC6222o.ON_START);
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        m10568a(EnumC6222o.ON_STOP);
    }
}
