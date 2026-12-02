package p256d4;

import android.content.Context;
import android.os.PowerManager;
import p166T3.C4521v;
import p195W6.AbstractC5444k;

/* renamed from: d4.m */
/* loaded from: classes3.dex */
public abstract class AbstractC6846m {

    /* renamed from: a */
    public static final String f27390a;

    static {
        String m7576g = C4521v.m7576g("WakeLocks");
        AbstractC5444k.m9027g(m7576g, "tagWithPrefix(\"WakeLocks\")");
        f27390a = m7576g;
    }

    /* renamed from: a */
    public static final PowerManager.WakeLock m12166a(Context context, String str) {
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(str, "tag");
        Object systemService = context.getApplicationContext().getSystemService("power");
        AbstractC5444k.m9026f(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        String concat = "WorkManager: ".concat(str);
        PowerManager.WakeLock newWakeLock = ((PowerManager) systemService).newWakeLock(1, concat);
        synchronized (C6847n.f27391a) {
        }
        AbstractC5444k.m9027g(newWakeLock, "wakeLock");
        return newWakeLock;
    }
}
