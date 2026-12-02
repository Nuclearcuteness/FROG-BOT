package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.List;
import p050F6.C1157z;
import p108M3.C3000a;
import p108M3.InterfaceC3001b;
import p195W6.AbstractC5444k;

/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements InterfaceC3001b {
    @Override // p108M3.InterfaceC3001b
    /* renamed from: a */
    public final List mo5295a() {
        return C1157z.f3959m;
    }

    @Override // p108M3.InterfaceC3001b
    /* renamed from: b */
    public final Object mo5296b(Context context) {
        AbstractC5444k.m9028h(context, "context");
        C3000a m5292c = C3000a.m5292c(context);
        AbstractC5444k.m9027g(m5292c, "getInstance(context)");
        if (!m5292c.f10832b.contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        if (!AbstractC6227t.f24886a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            AbstractC5444k.m9026f(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new C6226s());
        }
        C6184G c6184g = C6184G.f24785u;
        c6184g.getClass();
        c6184g.f24790q = new Handler();
        c6184g.f24791r.m10603k(EnumC6222o.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        AbstractC5444k.m9026f(applicationContext2, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new C6183F(c6184g));
        return c6184g;
    }
}
