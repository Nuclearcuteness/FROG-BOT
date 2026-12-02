package androidx.lifecycle;

import android.app.Activity;
import android.app.FragmentManager;
import android.os.Build;
import androidx.lifecycle.FragmentC6192O;
import p106M1.AbstractC2997b;
import p195W6.AbstractC5444k;

/* renamed from: androidx.lifecycle.M */
/* loaded from: classes.dex */
public abstract class AbstractC6190M {
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static void m10566a(Activity activity, EnumC6222o enumC6222o) {
        AbstractC5444k.m9028h(enumC6222o, "event");
        if (activity instanceof InterfaceC6230w) {
            AbstractC2997b mo3697h = ((InterfaceC6230w) activity).mo3697h();
            if (mo3697h instanceof C6232y) {
                ((C6232y) mo3697h).m10603k(enumC6222o);
            }
        }
    }

    /* renamed from: b */
    public static void m10567b(Activity activity) {
        if (Build.VERSION.SDK_INT >= 29) {
            FragmentC6192O.a.Companion.getClass();
            activity.registerActivityLifecycleCallbacks(new FragmentC6192O.a());
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new FragmentC6192O(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }
}
