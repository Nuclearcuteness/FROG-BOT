package androidx.work.impl.foreground;

import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.lifecycle.AbstractServiceC6233z;
import java.util.UUID;
import p166T3.C4521v;
import p238b4.C6346a;
import p339m6.RunnableC10201z;

/* loaded from: classes3.dex */
public class SystemForegroundService extends AbstractServiceC6233z {

    /* renamed from: q */
    public static final String f25429q = C4521v.m7576g("SystemFgService");

    /* renamed from: n */
    public boolean f25430n;

    /* renamed from: o */
    public C6346a f25431o;

    /* renamed from: p */
    public NotificationManager f25432p;

    /* renamed from: c */
    public final void m10836c() {
        this.f25432p = (NotificationManager) getApplicationContext().getSystemService("notification");
        C6346a c6346a = new C6346a(getApplicationContext());
        this.f25431o = c6346a;
        if (c6346a.f25650u != null) {
            C4521v.m7575e().m7579c(C6346a.f25641v, "A callback already exists.");
        } else {
            c6346a.f25650u = this;
        }
    }

    @Override // androidx.lifecycle.AbstractServiceC6233z, android.app.Service
    public final void onCreate() {
        super.onCreate();
        m10836c();
    }

    @Override // androidx.lifecycle.AbstractServiceC6233z, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        this.f25431o.m10947f();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i8, int i9) {
        super.onStartCommand(intent, i8, i9);
        boolean z8 = this.f25430n;
        String str = f25429q;
        if (z8) {
            C4521v.m7575e().m7581f(str, "Re-initializing SystemForegroundService after a request to shut-down.");
            this.f25431o.m10947f();
            m10836c();
            this.f25430n = false;
        }
        if (intent == null) {
            return 3;
        }
        C6346a c6346a = this.f25431o;
        c6346a.getClass();
        String action = intent.getAction();
        boolean equals = "ACTION_START_FOREGROUND".equals(action);
        String str2 = C6346a.f25641v;
        if (equals) {
            C4521v.m7575e().m7581f(str2, "Started foreground service " + intent);
            c6346a.f25643n.m11375g(new RunnableC10201z((Object) c6346a, false, (Object) intent.getStringExtra("KEY_WORKSPEC_ID"), 7));
            c6346a.m10946e(intent);
            return 3;
        }
        if ("ACTION_NOTIFY".equals(action)) {
            c6346a.m10946e(intent);
            return 3;
        }
        if ("ACTION_CANCEL_WORK".equals(action)) {
            C4521v.m7575e().m7581f(str2, "Stopping foreground work for " + intent);
            String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
            if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
                return 3;
            }
            c6346a.f25642m.m7854d(UUID.fromString(stringExtra));
            return 3;
        }
        if (!"ACTION_STOP_FOREGROUND".equals(action)) {
            return 3;
        }
        C4521v.m7575e().m7581f(str2, "Stopping foreground service");
        SystemForegroundService systemForegroundService = c6346a.f25650u;
        if (systemForegroundService == null) {
            return 3;
        }
        systemForegroundService.f25430n = true;
        C4521v.m7575e().m7577a(str, "Shutting down.");
        if (Build.VERSION.SDK_INT >= 26) {
            systemForegroundService.stopForeground(true);
        }
        systemForegroundService.stopSelf(i9);
        return 3;
    }

    @Override // android.app.Service
    public final void onTimeout(int i8) {
        if (Build.VERSION.SDK_INT >= 35) {
            return;
        }
        this.f25431o.m10948g(i8, 2048);
    }

    public final void onTimeout(int i8, int i9) {
        this.f25431o.m10948g(i8, i9);
    }
}
