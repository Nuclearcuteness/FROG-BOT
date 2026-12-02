package p166T3;

import android.content.Context;
import androidx.work.WorkerParameters;
import java.util.Collections;
import java.util.List;
import p195W6.AbstractC5444k;

/* renamed from: T3.G */
/* loaded from: classes.dex */
public final class C4491G {

    /* renamed from: a */
    public static final C4491G f17385a = new C4491G();

    /* renamed from: b */
    public static final C4491G f17386b = new C4491G();

    public C4491G() {
        List list = Collections.EMPTY_LIST;
    }

    /* renamed from: a */
    public AbstractC4520u m7547a(Context context, String str, WorkerParameters workerParameters) {
        String str2;
        String str3;
        AbstractC5444k.m9028h(context, "appContext");
        AbstractC5444k.m9028h(str, "workerClassName");
        AbstractC5444k.m9028h(workerParameters, "workerParameters");
        try {
            Class<? extends U> asSubclass = Class.forName(str).asSubclass(AbstractC4520u.class);
            AbstractC5444k.m9027g(asSubclass, "{\n                Class.…class.java)\n            }");
            try {
                Object newInstance = asSubclass.getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
                AbstractC5444k.m9027g(newInstance, "{\n                val co…Parameters)\n            }");
                AbstractC4520u abstractC4520u = (AbstractC4520u) newInstance;
                if (!abstractC4520u.f17475d) {
                    return abstractC4520u;
                }
                throw new IllegalStateException("WorkerFactory (" + getClass().getName() + ") returned an instance of a ListenableWorker (" + str + ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker.");
            } catch (Throwable th) {
                C4521v m7575e = C4521v.m7575e();
                str3 = AbstractC4499O.f17417a;
                m7575e.m7580d(str3, "Could not instantiate ".concat(str), th);
                throw th;
            }
        } catch (Throwable th2) {
            C4521v m7575e2 = C4521v.m7575e();
            str2 = AbstractC4499O.f17417a;
            m7575e2.m7580d(str2, "Invalid class: ".concat(str), th2);
            throw th2;
        }
    }
}
