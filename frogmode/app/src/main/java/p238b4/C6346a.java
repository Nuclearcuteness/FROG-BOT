package p238b4;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p008B.AbstractC0203L;
import p129P.AbstractC3487a;
import p166T3.C4511l;
import p166T3.C4521v;
import p174U3.C4749k;
import p174U3.C4757s;
import p174U3.InterfaceC4740b;
import p188W.C5144k0;
import p210Y3.AbstractC5746c;
import p210Y3.C5745b;
import p210Y3.InterfaceC5752i;
import p247c4.C6503l;
import p247c4.C6507p;
import p247c4.C6510s;
import p256d4.RunnableC6845l;
import p293h7.InterfaceC7692l0;
import p349o.AbstractC10303E;

/* renamed from: b4.a */
/* loaded from: classes3.dex */
public final class C6346a implements InterfaceC5752i, InterfaceC4740b {

    /* renamed from: v */
    public static final String f25641v = C4521v.m7576g("SystemFgDispatcher");

    /* renamed from: m */
    public final C4757s f25642m;

    /* renamed from: n */
    public final C6507p f25643n;

    /* renamed from: o */
    public final Object f25644o = new Object();

    /* renamed from: p */
    public C6503l f25645p;

    /* renamed from: q */
    public final LinkedHashMap f25646q;

    /* renamed from: r */
    public final HashMap f25647r;

    /* renamed from: s */
    public final HashMap f25648s;

    /* renamed from: t */
    public final C5144k0 f25649t;

    /* renamed from: u */
    public SystemForegroundService f25650u;

    public C6346a(Context context) {
        C4757s m7851g = C4757s.m7851g(context);
        this.f25642m = m7851g;
        this.f25643n = m7851g.f18821d;
        this.f25645p = null;
        this.f25646q = new LinkedHashMap();
        this.f25648s = new HashMap();
        this.f25647r = new HashMap();
        this.f25649t = new C5144k0(m7851g.f18827j);
        m7851g.f18823f.m7833a(this);
    }

    /* renamed from: b */
    public static Intent m10944b(Context context, C6503l c6503l, C4511l c4511l) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", c6503l.f26241a);
        intent.putExtra("KEY_GENERATION", c6503l.f26242b);
        intent.putExtra("KEY_NOTIFICATION_ID", c4511l.f17457a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", c4511l.f17458b);
        intent.putExtra("KEY_NOTIFICATION", c4511l.f17459c);
        return intent;
    }

    /* renamed from: d */
    public static Intent m10945d(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_STOP_FOREGROUND");
        return intent;
    }

    @Override // p210Y3.InterfaceC5752i
    /* renamed from: a */
    public final void mo8153a(C6510s c6510s, AbstractC5746c abstractC5746c) {
        if (abstractC5746c instanceof C5745b) {
            C4521v.m7575e().m7577a(f25641v, "Constraints unmet for WorkSpec " + c6510s.f26274a);
            C6503l m6309N = AbstractC3487a.m6309N(c6510s);
            int i8 = ((C5745b) abstractC5746c).f22755a;
            C4757s c4757s = this.f25642m;
            c4757s.getClass();
            c4757s.f18821d.m11375g(new RunnableC6845l(c4757s.f18823f, new C4749k(m6309N), true, i8));
        }
    }

    @Override // p174U3.InterfaceC4740b
    /* renamed from: c */
    public final void mo7831c(C6503l c6503l, boolean z8) {
        Map.Entry entry;
        synchronized (this.f25644o) {
            try {
                InterfaceC7692l0 interfaceC7692l0 = ((C6510s) this.f25647r.remove(c6503l)) != null ? (InterfaceC7692l0) this.f25648s.remove(c6503l) : null;
                if (interfaceC7692l0 != null) {
                    interfaceC7692l0.mo13203c(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C4511l c4511l = (C4511l) this.f25646q.remove(c6503l);
        if (c6503l.equals(this.f25645p)) {
            if (this.f25646q.size() > 0) {
                Iterator it = this.f25646q.entrySet().iterator();
                Object next = it.next();
                while (true) {
                    entry = (Map.Entry) next;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                }
                this.f25645p = (C6503l) entry.getKey();
                if (this.f25650u != null) {
                    C4511l c4511l2 = (C4511l) entry.getValue();
                    SystemForegroundService systemForegroundService = this.f25650u;
                    int i8 = c4511l2.f17457a;
                    int i9 = c4511l2.f17458b;
                    Notification notification = c4511l2.f17459c;
                    systemForegroundService.getClass();
                    int i10 = Build.VERSION.SDK_INT;
                    if (i10 >= 31) {
                        AbstractC6347b.m10957i(systemForegroundService, i8, notification, i9);
                    } else if (i10 >= 29) {
                        AbstractC6347b.m10955g(systemForegroundService, i8, notification, i9);
                    } else {
                        systemForegroundService.startForeground(i8, notification);
                    }
                    this.f25650u.f25432p.cancel(c4511l2.f17457a);
                }
            } else {
                this.f25645p = null;
            }
        }
        SystemForegroundService systemForegroundService2 = this.f25650u;
        if (c4511l == null || systemForegroundService2 == null) {
            return;
        }
        C4521v.m7575e().m7577a(f25641v, "Removing Notification (id: " + c4511l.f17457a + ", workSpecId: " + c6503l + ", notificationType: " + c4511l.f17458b);
        systemForegroundService2.f25432p.cancel(c4511l.f17457a);
    }

    /* renamed from: e */
    public final void m10946e(Intent intent) {
        if (this.f25650u == null) {
            throw new IllegalStateException("handleNotify was called on the destroyed dispatcher");
        }
        int i8 = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        C6503l c6503l = new C6503l(stringExtra, intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        C4521v m7575e = C4521v.m7575e();
        StringBuilder sb = new StringBuilder("Notifying with (id:");
        sb.append(intExtra);
        sb.append(", workSpecId: ");
        sb.append(stringExtra);
        sb.append(", notificationType :");
        m7575e.m7577a(f25641v, AbstractC0203L.m514o(sb, intExtra2, ")"));
        if (notification == null) {
            throw new IllegalArgumentException("Notification passed in the intent was null.");
        }
        C4511l c4511l = new C4511l(intExtra, notification, intExtra2);
        LinkedHashMap linkedHashMap = this.f25646q;
        linkedHashMap.put(c6503l, c4511l);
        C4511l c4511l2 = (C4511l) linkedHashMap.get(this.f25645p);
        if (c4511l2 == null) {
            this.f25645p = c6503l;
        } else {
            this.f25650u.f25432p.notify(intExtra, notification);
            if (Build.VERSION.SDK_INT >= 29) {
                Iterator it = linkedHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    i8 |= ((C4511l) ((Map.Entry) it.next()).getValue()).f17458b;
                }
                c4511l = new C4511l(c4511l2.f17457a, c4511l2.f17459c, i8);
            } else {
                c4511l = c4511l2;
            }
        }
        SystemForegroundService systemForegroundService = this.f25650u;
        systemForegroundService.getClass();
        int i9 = Build.VERSION.SDK_INT;
        int i10 = c4511l.f17457a;
        int i11 = c4511l.f17458b;
        Notification notification2 = c4511l.f17459c;
        if (i9 >= 31) {
            AbstractC6347b.m10957i(systemForegroundService, i10, notification2, i11);
        } else if (i9 >= 29) {
            AbstractC6347b.m10955g(systemForegroundService, i10, notification2, i11);
        } else {
            systemForegroundService.startForeground(i10, notification2);
        }
    }

    /* renamed from: f */
    public final void m10947f() {
        this.f25650u = null;
        synchronized (this.f25644o) {
            try {
                Iterator it = this.f25648s.values().iterator();
                while (it.hasNext()) {
                    ((InterfaceC7692l0) it.next()).mo13203c(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f25642m.f18823f.m7838g(this);
    }

    /* renamed from: g */
    public final void m10948g(int i8, int i9) {
        C4521v.m7575e().m7581f(f25641v, AbstractC10303E.m16467u(i9, "Foreground service timed out, FGS type: "));
        for (Map.Entry entry : this.f25646q.entrySet()) {
            if (((C4511l) entry.getValue()).f17458b == i9) {
                C6503l c6503l = (C6503l) entry.getKey();
                C4757s c4757s = this.f25642m;
                c4757s.getClass();
                c4757s.f18821d.m11375g(new RunnableC6845l(c4757s.f18823f, new C4749k(c6503l), true, -128));
            }
        }
        SystemForegroundService systemForegroundService = this.f25650u;
        if (systemForegroundService != null) {
            systemForegroundService.f25430n = true;
            C4521v.m7575e().m7577a(SystemForegroundService.f25429q, "Shutting down.");
            if (Build.VERSION.SDK_INT >= 26) {
                systemForegroundService.stopForeground(true);
            }
            systemForegroundService.stopSelf(i8);
        }
    }
}
