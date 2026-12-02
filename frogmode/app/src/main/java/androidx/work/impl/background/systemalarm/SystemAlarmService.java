package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import android.os.PowerManager;
import androidx.lifecycle.AbstractServiceC6233z;
import java.util.LinkedHashMap;
import java.util.Map;
import p166T3.C4521v;
import p192W3.C5245i;
import p256d4.AbstractC6846m;
import p256d4.C6847n;

/* loaded from: classes3.dex */
public class SystemAlarmService extends AbstractServiceC6233z {

    /* renamed from: p */
    public static final String f25420p = C4521v.m7576g("SystemAlarmService");

    /* renamed from: n */
    public C5245i f25421n;

    /* renamed from: o */
    public boolean f25422o;

    /* renamed from: c */
    public final void m10833c() {
        this.f25422o = true;
        C4521v.m7575e().m7577a(f25420p, "All commands completed in dispatcher");
        String str = AbstractC6846m.f27390a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        synchronized (C6847n.f27391a) {
            linkedHashMap.putAll(C6847n.f27392b);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) entry.getKey();
            String str2 = (String) entry.getValue();
            if (wakeLock != null && wakeLock.isHeld()) {
                C4521v.m7575e().m7582h(AbstractC6846m.f27390a, "WakeLock held for " + str2);
            }
        }
        stopSelf();
    }

    @Override // androidx.lifecycle.AbstractServiceC6233z, android.app.Service
    public final void onCreate() {
        super.onCreate();
        C5245i c5245i = new C5245i(this);
        this.f25421n = c5245i;
        if (c5245i.f21131u != null) {
            C4521v.m7575e().m7579c(C5245i.f21122w, "A completion listener for SystemAlarmDispatcher already exists.");
        } else {
            c5245i.f21131u = this;
        }
        this.f25422o = false;
    }

    @Override // androidx.lifecycle.AbstractServiceC6233z, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.f25422o = true;
        C5245i c5245i = this.f25421n;
        c5245i.getClass();
        C4521v.m7575e().m7577a(C5245i.f21122w, "Destroying SystemAlarmDispatcher");
        c5245i.f21126p.m7838g(c5245i);
        c5245i.f21131u = null;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i8, int i9) {
        super.onStartCommand(intent, i8, i9);
        if (this.f25422o) {
            C4521v.m7575e().m7581f(f25420p, "Re-initializing SystemAlarmDispatcher after a request to shut-down.");
            C5245i c5245i = this.f25421n;
            c5245i.getClass();
            C4521v m7575e = C4521v.m7575e();
            String str = C5245i.f21122w;
            m7575e.m7577a(str, "Destroying SystemAlarmDispatcher");
            c5245i.f21126p.m7838g(c5245i);
            c5245i.f21131u = null;
            C5245i c5245i2 = new C5245i(this);
            this.f25421n = c5245i2;
            if (c5245i2.f21131u != null) {
                C4521v.m7575e().m7579c(str, "A completion listener for SystemAlarmDispatcher already exists.");
            } else {
                c5245i2.f21131u = this;
            }
            this.f25422o = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f25421n.m8739a(intent, i9);
        return 3;
    }
}
