package p192W3;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p090K3.C1992i;
import p129P.AbstractC3487a;
import p166T3.C4491G;
import p166T3.C4503d;
import p166T3.C4521v;
import p174U3.C4749k;
import p174U3.InterfaceC4740b;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p247c4.C6494c;
import p247c4.C6500i;
import p247c4.C6501j;
import p247c4.C6502k;
import p247c4.C6503l;
import p247c4.C6505n;
import p247c4.C6510s;
import p263e4.ExecutorC6943a;

/* renamed from: W3.b */
/* loaded from: classes3.dex */
public final class C5238b implements InterfaceC4740b {

    /* renamed from: r */
    public static final String f21087r = C4521v.m7576g("CommandHandler");

    /* renamed from: m */
    public final Context f21088m;

    /* renamed from: n */
    public final HashMap f21089n = new HashMap();

    /* renamed from: o */
    public final Object f21090o = new Object();

    /* renamed from: p */
    public final C4491G f21091p;

    /* renamed from: q */
    public final C6505n f21092q;

    public C5238b(Context context, C4491G c4491g, C6505n c6505n) {
        this.f21088m = context;
        this.f21091p = c4491g;
        this.f21092q = c6505n;
    }

    /* renamed from: a */
    public static Intent m8727a(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_RESCHEDULE");
        return intent;
    }

    /* renamed from: e */
    public static C6503l m8728e(Intent intent) {
        return new C6503l(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_WORKSPEC_GENERATION", 0));
    }

    /* renamed from: f */
    public static void m8729f(Intent intent, C6503l c6503l) {
        intent.putExtra("KEY_WORKSPEC_ID", c6503l.f26241a);
        intent.putExtra("KEY_WORKSPEC_GENERATION", c6503l.f26242b);
    }

    /* renamed from: b */
    public final boolean m8730b() {
        boolean z8;
        synchronized (this.f21090o) {
            z8 = !this.f21089n.isEmpty();
        }
        return z8;
    }

    @Override // p174U3.InterfaceC4740b
    /* renamed from: c */
    public final void mo7831c(C6503l c6503l, boolean z8) {
        synchronized (this.f21090o) {
            try {
                C5242f c5242f = (C5242f) this.f21089n.remove(c6503l);
                this.f21092q.m11361m(c6503l);
                if (c5242f != null) {
                    c5242f.m8736f(z8);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: d */
    public final void m8731d(Intent intent, int i8, C5245i c5245i) {
        List<C4749k> list;
        String action = intent.getAction();
        int i9 = 0;
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            C4521v.m7575e().m7577a(f21087r, "Handling constraints changed " + intent);
            C5240d c5240d = new C5240d(this.f21088m, this.f21091p, i8, c5245i);
            ArrayList m11446h = c5245i.f21127q.f18820c.mo10831v().m11446h();
            String str = AbstractC5239c.f21093a;
            int size = m11446h.size();
            boolean z8 = false;
            boolean z9 = false;
            boolean z10 = false;
            boolean z11 = false;
            int i10 = 0;
            while (i10 < size) {
                Object obj = m11446h.get(i10);
                i10++;
                C4503d c4503d = ((C6510s) obj).f26283j;
                z8 |= c4503d.f17440e;
                z9 |= c4503d.f17438c;
                z10 |= c4503d.f17441f;
                z11 |= c4503d.f17436a != 1;
                if (z8 && z9 && z10 && z11) {
                    break;
                }
            }
            String str2 = ConstraintProxyUpdateReceiver.f25418a;
            Intent intent2 = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
            Context context = c5240d.f21095a;
            intent2.setComponent(new ComponentName(context, (Class<?>) ConstraintProxyUpdateReceiver.class));
            intent2.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", z8).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z9).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z10).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", z11);
            context.sendBroadcast(intent2);
            ArrayList arrayList = new ArrayList(m11446h.size());
            c5240d.f21096b.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            int size2 = m11446h.size();
            int i11 = 0;
            while (i11 < size2) {
                Object obj2 = m11446h.get(i11);
                i11++;
                C6510s c6510s = (C6510s) obj2;
                if (currentTimeMillis >= c6510s.m11393a() && (!c6510s.m11394c() || c5240d.f21098d.m8403g(c6510s))) {
                    arrayList.add(c6510s);
                }
            }
            int size3 = arrayList.size();
            int i12 = 0;
            while (i12 < size3) {
                Object obj3 = arrayList.get(i12);
                i12++;
                C6510s c6510s2 = (C6510s) obj3;
                String str3 = c6510s2.f26274a;
                C6503l m6309N = AbstractC3487a.m6309N(c6510s2);
                Intent intent3 = new Intent(context, (Class<?>) SystemAlarmService.class);
                intent3.setAction("ACTION_DELAY_MET");
                m8729f(intent3, m6309N);
                C4521v.m7575e().m7577a(C5240d.f21094e, AbstractC5147m.m8443n("Creating a delay_met command for workSpec with id (", str3, ")"));
                ((ExecutorC6943a) c5245i.f21124n.f26252d).execute(new RunnableC5244h(c5245i, intent3, c5240d.f21097c, i9));
            }
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            C4521v.m7575e().m7577a(f21087r, "Handling reschedule " + intent + ", " + i8);
            c5245i.f21127q.m7858j();
            return;
        }
        Bundle extras = intent.getExtras();
        String[] strArr = {"KEY_WORKSPEC_ID"};
        if (extras == null || extras.isEmpty() || extras.get(strArr[0]) == null) {
            C4521v.m7575e().m7579c(f21087r, "Invalid request for " + action + " , requires KEY_WORKSPEC_ID .");
            return;
        }
        if ("ACTION_SCHEDULE_WORK".equals(action)) {
            C6503l m8728e = m8728e(intent);
            String str4 = f21087r;
            C4521v.m7575e().m7577a(str4, "Handling schedule work for " + m8728e);
            WorkDatabase workDatabase = c5245i.f21127q.f18820c;
            workDatabase.m10813c();
            try {
                C6510s m11448j = workDatabase.mo10831v().m11448j(m8728e.f26241a);
                if (m11448j == null) {
                    C4521v.m7575e().m7582h(str4, "Skipping scheduling " + m8728e + " because it's no longer in the DB");
                    return;
                }
                if (m11448j.f26275b.m7548a()) {
                    C4521v.m7575e().m7582h(str4, "Skipping scheduling " + m8728e + "because it is finished.");
                    return;
                }
                long m11393a = m11448j.m11393a();
                boolean m11394c = m11448j.m11394c();
                Context context2 = this.f21088m;
                if (m11394c) {
                    C4521v.m7575e().m7577a(str4, "Opportunistically setting an alarm for " + m8728e + "at " + m11393a);
                    AbstractC5237a.m8725b(context2, workDatabase, m8728e, m11393a);
                    Intent intent4 = new Intent(context2, (Class<?>) SystemAlarmService.class);
                    intent4.setAction("ACTION_CONSTRAINTS_CHANGED");
                    ((ExecutorC6943a) c5245i.f21124n.f26252d).execute(new RunnableC5244h(c5245i, intent4, i8, i9));
                } else {
                    C4521v.m7575e().m7577a(str4, "Setting up Alarms for " + m8728e + "at " + m11393a);
                    AbstractC5237a.m8725b(context2, workDatabase, m8728e, m11393a);
                }
                workDatabase.m10827q();
                return;
            } finally {
                workDatabase.m10821k();
            }
        }
        if ("ACTION_DELAY_MET".equals(action)) {
            synchronized (this.f21090o) {
                try {
                    C6503l m8728e2 = m8728e(intent);
                    C4521v m7575e = C4521v.m7575e();
                    String str5 = f21087r;
                    m7575e.m7577a(str5, "Handing delay met for " + m8728e2);
                    if (this.f21089n.containsKey(m8728e2)) {
                        C4521v.m7575e().m7577a(str5, "WorkSpec " + m8728e2 + " is is already being handled for ACTION_DELAY_MET");
                    } else {
                        C5242f c5242f = new C5242f(this.f21088m, i8, c5245i, this.f21092q.m11364q(m8728e2));
                        this.f21089n.put(m8728e2, c5242f);
                        c5242f.m8735e();
                    }
                } finally {
                }
            }
            return;
        }
        if (!"ACTION_STOP_WORK".equals(action)) {
            if (!"ACTION_EXECUTION_COMPLETED".equals(action)) {
                C4521v.m7575e().m7582h(f21087r, "Ignoring intent " + intent);
                return;
            }
            C6503l m8728e3 = m8728e(intent);
            boolean z12 = intent.getExtras().getBoolean("KEY_NEEDS_RESCHEDULE");
            C4521v.m7575e().m7577a(f21087r, "Handling onExecutionCompleted " + intent + ", " + i8);
            mo7831c(m8728e3, z12);
            return;
        }
        Bundle extras2 = intent.getExtras();
        String string = extras2.getString("KEY_WORKSPEC_ID");
        boolean containsKey = extras2.containsKey("KEY_WORKSPEC_GENERATION");
        C6505n c6505n = this.f21092q;
        if (containsKey) {
            int i13 = extras2.getInt("KEY_WORKSPEC_GENERATION");
            ArrayList arrayList2 = new ArrayList(1);
            C4749k m11361m = c6505n.m11361m(new C6503l(string, i13));
            list = arrayList2;
            if (m11361m != null) {
                arrayList2.add(m11361m);
                list = arrayList2;
            }
        } else {
            list = c6505n.m11362n(string);
        }
        for (C4749k c4749k : list) {
            C4521v.m7575e().m7577a(f21087r, AbstractC5147m.m8427F("Handing stopWork work for ", string));
            C6494c c6494c = c5245i.f21132v;
            c6494c.getClass();
            AbstractC5444k.m9028h(c4749k, "workSpecId");
            c6494c.m11329s(c4749k, -512);
            WorkDatabase workDatabase2 = c5245i.f21127q.f18820c;
            String str6 = AbstractC5237a.f21086a;
            C6502k mo10828r = workDatabase2.mo10828r();
            C6503l c6503l = c4749k.f18792a;
            C6500i m11351a = mo10828r.m11351a(c6503l);
            if (m11351a != null) {
                AbstractC5237a.m8724a(this.f21088m, c6503l, m11351a.f26235c);
                C4521v.m7575e().m7577a(AbstractC5237a.f21086a, "Removing SystemIdInfo for workSpecId (" + c6503l + ")");
                WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) mo10828r.f26237m;
                workDatabase_Impl.m10812b();
                C6501j c6501j = (C6501j) mo10828r.f26239o;
                C1992i m2170a = c6501j.m2170a();
                m2170a.mo2166h(1, c6503l.f26241a);
                m2170a.mo2162C(2, c6503l.f26242b);
                try {
                    workDatabase_Impl.m10813c();
                    try {
                        m2170a.m4152b();
                        workDatabase_Impl.m10827q();
                        workDatabase_Impl.m10821k();
                    } catch (Throwable th) {
                        workDatabase_Impl.m10821k();
                        throw th;
                    }
                } finally {
                    c6501j.m2173d(m2170a);
                }
            }
            c5245i.mo7831c(c6503l, false);
        }
    }
}
