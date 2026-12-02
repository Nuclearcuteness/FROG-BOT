package p109M4;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import android.os.SystemClock;
import java.util.concurrent.atomic.AtomicInteger;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.C1119A;
import p195W6.AbstractC5444k;

/* renamed from: M4.k0 */
/* loaded from: classes.dex */
public final class C3051k0 implements Application.ActivityLifecycleCallbacks {

    /* renamed from: m */
    public final /* synthetic */ int f10984m;

    public /* synthetic */ C3051k0(int i8) {
        this.f10984m = i8;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        switch (this.f10984m) {
            case 0:
                AbstractC5444k.m9028h(activity, "activity");
                C3057n0.f11008a.m5416j(activity, "created", AbstractC1125G.m2225d0(new C0911j("savedState", Boolean.valueOf(bundle != null))));
                break;
            default:
                AbstractC5444k.m9028h(activity, "activity");
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        switch (this.f10984m) {
            case 0:
                AbstractC5444k.m9028h(activity, "activity");
                C3057n0.f11008a.m5416j(activity, "destroyed", AbstractC1125G.m2225d0(new C0911j("finishing", Boolean.valueOf(activity.isFinishing()))));
                break;
            default:
                AbstractC5444k.m9028h(activity, "activity");
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        switch (this.f10984m) {
            case 0:
                AbstractC5444k.m9028h(activity, "activity");
                C3057n0.f11008a.m5416j(activity, "paused", C1119A.f3913m);
                break;
            default:
                AbstractC5444k.m9028h(activity, "activity");
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        switch (this.f10984m) {
            case 0:
                AbstractC5444k.m9028h(activity, "activity");
                C3057n0.f11008a.m5416j(activity, "resumed", C1119A.f3913m);
                break;
            default:
                AbstractC5444k.m9028h(activity, "activity");
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        switch (this.f10984m) {
            case 0:
                AbstractC5444k.m9028h(activity, "activity");
                AbstractC5444k.m9028h(bundle, "outState");
                C3057n0.f11008a.m5416j(activity, "save_instance_state", C1119A.f3913m);
                break;
            default:
                AbstractC5444k.m9028h(activity, "activity");
                AbstractC5444k.m9028h(bundle, "outState");
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        switch (this.f10984m) {
            case 0:
                AbstractC5444k.m9028h(activity, "activity");
                C3057n0.f11008a.m5416j(activity, "started", C1119A.f3913m);
                break;
            default:
                AbstractC5444k.m9028h(activity, "activity");
                if (C3059o0.f11024b.incrementAndGet() == 1) {
                    C3059o0.f11026d = SystemClock.elapsedRealtime();
                    C3059o0.f11027e = Process.getElapsedCpuTime();
                    Handler handler = C3059o0.f11025c;
                    if (handler != null) {
                        handler.removeCallbacks(C3059o0.f11028f);
                    }
                    Handler handler2 = C3059o0.f11025c;
                    if (handler2 != null) {
                        handler2.postDelayed(C3059o0.f11028f, 30000L);
                        break;
                    }
                }
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        Handler handler;
        switch (this.f10984m) {
            case 0:
                AbstractC5444k.m9028h(activity, "activity");
                C3057n0.f11008a.m5416j(activity, "stopped", C1119A.f3913m);
                break;
            default:
                AbstractC5444k.m9028h(activity, "activity");
                AtomicInteger atomicInteger = C3059o0.f11024b;
                int decrementAndGet = atomicInteger.decrementAndGet();
                if (decrementAndGet < 0) {
                    decrementAndGet = 0;
                }
                atomicInteger.set(decrementAndGet);
                if (decrementAndGet == 0 && (handler = C3059o0.f11025c) != null) {
                    handler.removeCallbacks(C3059o0.f11028f);
                    break;
                }
                break;
        }
    }
}
