package p256d4;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import p166T3.AbstractC4495K;
import p166T3.C4500a;
import p166T3.C4521v;
import p195W6.AbstractC5444k;
import p201X3.AbstractC5653f;

/* renamed from: d4.k */
/* loaded from: classes.dex */
public abstract class AbstractC6844k {

    /* renamed from: a */
    public static final String f27385a;

    static {
        String m7576g = C4521v.m7576g("ProcessUtils");
        AbstractC5444k.m9027g(m7576g, "tagWithPrefix(\"ProcessUtils\")");
        f27385a = m7576g;
    }

    /* renamed from: a */
    public static final boolean m12165a(Context context, C4500a c4500a) {
        String str;
        Object obj;
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(c4500a, "configuration");
        if (Build.VERSION.SDK_INT >= 28) {
            str = AbstractC5653f.m9449d();
        } else {
            str = null;
            try {
                Method declaredMethod = Class.forName("android.app.ActivityThread", false, AbstractC4495K.class.getClassLoader()).getDeclaredMethod("currentProcessName", null);
                declaredMethod.setAccessible(true);
                Object invoke = declaredMethod.invoke(null, null);
                AbstractC5444k.m9025e(invoke);
                if (invoke instanceof String) {
                    str = (String) invoke;
                }
            } catch (Throwable th) {
                C4521v.m7575e().m7578b(f27385a, "Unable to check ActivityThread for processName", th);
            }
            int myPid = Process.myPid();
            Object systemService = context.getSystemService("activity");
            AbstractC5444k.m9026f(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
            if (runningAppProcesses != null) {
                Iterator<T> it = runningAppProcesses.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (((ActivityManager.RunningAppProcessInfo) obj).pid == myPid) {
                        break;
                    }
                }
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) obj;
                if (runningAppProcessInfo != null) {
                    str = runningAppProcessInfo.processName;
                }
            }
        }
        return AbstractC5444k.m9023c(str, context.getApplicationInfo().processName);
    }
}
