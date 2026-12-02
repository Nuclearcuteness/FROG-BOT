package p201X3;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import p008B.AbstractC0203L;
import p021C3.AbstractC0449a;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p090K3.C1992i;
import p129P.AbstractC3487a;
import p166T3.C4500a;
import p166T3.C4502c;
import p166T3.C4503d;
import p166T3.C4521v;
import p166T3.EnumC4493I;
import p174U3.InterfaceC4745g;
import p176U5.AbstractC4802a;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p247c4.C6495d;
import p247c4.C6500i;
import p247c4.C6501j;
import p247c4.C6502k;
import p247c4.C6503l;
import p247c4.C6510s;
import p256d4.C6840g;
import p407v.AbstractC11375i;

/* renamed from: X3.d */
/* loaded from: classes.dex */
public final class C5651d implements InterfaceC4745g {

    /* renamed from: r */
    public static final String f22561r = C4521v.m7576g("SystemJobScheduler");

    /* renamed from: m */
    public final Context f22562m;

    /* renamed from: n */
    public final JobScheduler f22563n;

    /* renamed from: o */
    public final C5650c f22564o;

    /* renamed from: p */
    public final WorkDatabase f22565p;

    /* renamed from: q */
    public final C4500a f22566q;

    public C5651d(Context context, WorkDatabase workDatabase, C4500a c4500a) {
        JobScheduler m9438b = AbstractC5649b.m9438b(context);
        C5650c c5650c = new C5650c(context, c4500a.f17421d, c4500a.f17429l);
        this.f22562m = context;
        this.f22563n = m9438b;
        this.f22564o = c5650c;
        this.f22565p = workDatabase;
        this.f22566q = c4500a;
    }

    /* renamed from: a */
    public static void m9439a(JobScheduler jobScheduler, int i8) {
        try {
            jobScheduler.cancel(i8);
        } catch (Throwable th) {
            C4521v.m7575e().m7580d(f22561r, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i8)), th);
        }
    }

    /* renamed from: c */
    public static ArrayList m9440c(Context context, JobScheduler jobScheduler, String str) {
        ArrayList m9441f = m9441f(context, jobScheduler);
        if (m9441f == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(2);
        int size = m9441f.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = m9441f.get(i8);
            i8++;
            JobInfo jobInfo = (JobInfo) obj;
            C6503l m9442g = m9442g(jobInfo);
            if (m9442g != null && str.equals(m9442g.f26241a)) {
                arrayList.add(Integer.valueOf(jobInfo.getId()));
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    public static ArrayList m9441f(Context context, JobScheduler jobScheduler) {
        List<JobInfo> m9437a = AbstractC5649b.m9437a(jobScheduler);
        if (m9437a == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(m9437a.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : m9437a) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    /* renamed from: g */
    public static C6503l m9442g(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new C6503l(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // p174U3.InterfaceC4745g
    /* renamed from: b */
    public final void mo7841b(String str) {
        Context context = this.f22562m;
        JobScheduler jobScheduler = this.f22563n;
        ArrayList m9440c = m9440c(context, jobScheduler, str);
        if (m9440c == null || m9440c.isEmpty()) {
            return;
        }
        int size = m9440c.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = m9440c.get(i8);
            i8++;
            m9439a(jobScheduler, ((Integer) obj).intValue());
        }
        C6502k mo10828r = this.f22565p.mo10828r();
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) mo10828r.f26237m;
        workDatabase_Impl.m10812b();
        C6501j c6501j = (C6501j) mo10828r.f26240p;
        C1992i m2170a = c6501j.m2170a();
        m2170a.mo2166h(1, str);
        try {
            workDatabase_Impl.m10813c();
            try {
                m2170a.m4152b();
                workDatabase_Impl.m10827q();
            } finally {
                workDatabase_Impl.m10821k();
            }
        } finally {
            c6501j.m2173d(m2170a);
        }
    }

    @Override // p174U3.InterfaceC4745g
    /* renamed from: d */
    public final void mo7842d(C6510s... c6510sArr) {
        int intValue;
        ArrayList m9440c;
        int intValue2;
        WorkDatabase workDatabase = this.f22565p;
        final C6840g c6840g = new C6840g(workDatabase, 0);
        for (C6510s c6510s : c6510sArr) {
            workDatabase.m10813c();
            try {
                C6510s m11448j = workDatabase.mo10831v().m11448j(c6510s.f26274a);
                String str = f22561r;
                String str2 = c6510s.f26274a;
                if (m11448j == null) {
                    C4521v.m7575e().m7582h(str, "Skipping scheduling " + str2 + " because it's no longer in the DB");
                    workDatabase.m10827q();
                } else if (m11448j.f26275b != EnumC4493I.f17389m) {
                    C4521v.m7575e().m7582h(str, "Skipping scheduling " + str2 + " because it is no longer enqueued");
                    workDatabase.m10827q();
                } else {
                    C6503l m6309N = AbstractC3487a.m6309N(c6510s);
                    C6500i m11351a = workDatabase.mo10828r().m11351a(m6309N);
                    WorkDatabase workDatabase2 = c6840g.f27380a;
                    C4500a c4500a = this.f22566q;
                    if (m11351a != null) {
                        intValue = m11351a.f26235c;
                    } else {
                        c4500a.getClass();
                        final int i8 = c4500a.f17426i;
                        Object m10825o = workDatabase2.m10825o(new Callable() { // from class: d4.e
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                C6840g c6840g2 = C6840g.this;
                                WorkDatabase workDatabase3 = c6840g2.f27380a;
                                Long m11341q = workDatabase3.mo10822l().m11341q("next_job_scheduler_id");
                                int i9 = 0;
                                int longValue = m11341q != null ? (int) m11341q.longValue() : 0;
                                workDatabase3.mo10822l().m11342r(new C6495d("next_job_scheduler_id", Long.valueOf(longValue == Integer.MAX_VALUE ? 0 : longValue + 1)));
                                if (longValue < 0 || longValue > i8) {
                                    c6840g2.f27380a.mo10822l().m11342r(new C6495d("next_job_scheduler_id", Long.valueOf(1)));
                                } else {
                                    i9 = longValue;
                                }
                                return Integer.valueOf(i9);
                            }
                        });
                        AbstractC5444k.m9027g(m10825o, "workDatabase.runInTransa…d\n            }\n        )");
                        intValue = ((Number) m10825o).intValue();
                    }
                    if (m11351a == null) {
                        workDatabase.mo10828r().m11352c(new C6500i(m6309N.f26242b, intValue, m6309N.f26241a));
                    }
                    m9443h(c6510s, intValue);
                    if (Build.VERSION.SDK_INT == 23 && (m9440c = m9440c(this.f22562m, this.f22563n, str2)) != null) {
                        int indexOf = m9440c.indexOf(Integer.valueOf(intValue));
                        if (indexOf >= 0) {
                            m9440c.remove(indexOf);
                        }
                        if (m9440c.isEmpty()) {
                            c4500a.getClass();
                            final int i9 = c4500a.f17426i;
                            Object m10825o2 = workDatabase2.m10825o(new Callable() { // from class: d4.e
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    C6840g c6840g2 = C6840g.this;
                                    WorkDatabase workDatabase3 = c6840g2.f27380a;
                                    Long m11341q = workDatabase3.mo10822l().m11341q("next_job_scheduler_id");
                                    int i92 = 0;
                                    int longValue = m11341q != null ? (int) m11341q.longValue() : 0;
                                    workDatabase3.mo10822l().m11342r(new C6495d("next_job_scheduler_id", Long.valueOf(longValue == Integer.MAX_VALUE ? 0 : longValue + 1)));
                                    if (longValue < 0 || longValue > i9) {
                                        c6840g2.f27380a.mo10822l().m11342r(new C6495d("next_job_scheduler_id", Long.valueOf(1)));
                                    } else {
                                        i92 = longValue;
                                    }
                                    return Integer.valueOf(i92);
                                }
                            });
                            AbstractC5444k.m9027g(m10825o2, "workDatabase.runInTransa…d\n            }\n        )");
                            intValue2 = ((Number) m10825o2).intValue();
                        } else {
                            intValue2 = ((Integer) m9440c.get(0)).intValue();
                        }
                        m9443h(c6510s, intValue2);
                    }
                    workDatabase.m10827q();
                }
            } finally {
                workDatabase.m10821k();
            }
        }
    }

    @Override // p174U3.InterfaceC4745g
    /* renamed from: e */
    public final boolean mo7843e() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:121:0x0083, code lost:
    
        if (r9 < 26) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0086, code lost:
    
        if (r9 >= 24) goto L28;
     */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m9443h(C6510s c6510s, int i8) {
        int i9;
        String str;
        C5650c c5650c = this.f22564o;
        c5650c.getClass();
        C4503d c4503d = c6510s.f26283j;
        PersistableBundle persistableBundle = new PersistableBundle();
        String str2 = c6510s.f26274a;
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", str2);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", c6510s.f26293t);
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", c6510s.m11395d());
        JobInfo.Builder requiresCharging = new JobInfo.Builder(i8, c5650c.f22558a).setRequiresCharging(c4503d.f17438c);
        boolean z8 = c4503d.f17439d;
        JobInfo.Builder extras = requiresCharging.setRequiresDeviceIdle(z8).setExtras(persistableBundle);
        NetworkRequest networkRequest = c4503d.f17437b.f27382a;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 28 || networkRequest == null) {
            int i11 = c4503d.f17436a;
            if (i10 < 30 || i11 != 6) {
                int m18602c = AbstractC11375i.m18602c(i11);
                if (m18602c != 0) {
                    if (m18602c != 1) {
                        if (m18602c != 2) {
                            i9 = 3;
                            if (m18602c != 3) {
                                i9 = 4;
                                if (m18602c == 4) {
                                }
                                C4521v.m7575e().m7577a(C5650c.f22557d, "API version too low. Cannot convert network type value ".concat(AbstractC0203L.m498C(i11)));
                            }
                        } else {
                            i9 = 2;
                        }
                    }
                    i9 = 1;
                } else {
                    i9 = 0;
                }
                extras.setRequiredNetworkType(i9);
            } else {
                extras.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
            }
        } else {
            AbstractC4802a.m7925G(extras, networkRequest);
        }
        if (!z8) {
            extras.setBackoffCriteria(c6510s.f26286m, c6510s.f26285l == 2 ? 0 : 1);
        }
        long m11393a = c6510s.m11393a();
        c5650c.f22559b.getClass();
        long max = Math.max(m11393a - System.currentTimeMillis(), 0L);
        if (i10 <= 28) {
            extras.setMinimumLatency(max);
        } else if (max > 0) {
            extras.setMinimumLatency(max);
        } else if (!c6510s.f26290q && c5650c.f22560c) {
            extras.setImportantWhileForeground(true);
        }
        if (i10 >= 24 && c4503d.m7557a()) {
            for (C4502c c4502c : c4503d.f17444i) {
                boolean m7556b = c4502c.m7556b();
                AbstractC0449a.m1119r();
                extras.addTriggerContentUri(AbstractC0449a.m1103b(c4502c.m7555a(), m7556b ? 1 : 0));
            }
            extras.setTriggerContentUpdateDelay(c4503d.f17442g);
            extras.setTriggerContentMaxDelay(c4503d.f17443h);
        }
        extras.setPersisted(false);
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 26) {
            extras.setRequiresBatteryNotLow(c4503d.f17440e);
            extras.setRequiresStorageNotLow(c4503d.f17441f);
        }
        boolean z9 = c6510s.f26284k > 0;
        boolean z10 = max > 0;
        if (i12 >= 31 && c6510s.f26290q && !z9 && !z10) {
            extras.setExpedited(true);
        }
        if (i12 >= 35 && (str = c6510s.f26297x) != null) {
            extras.setTraceTag(str);
        }
        JobInfo build = extras.build();
        String str3 = f22561r;
        C4521v.m7575e().m7577a(str3, "Scheduling work ID " + str2 + "Job ID " + i8);
        try {
            try {
                if (this.f22563n.schedule(build) == 0) {
                    C4521v.m7575e().m7582h(str3, "Unable to schedule work ID " + str2);
                    if (c6510s.f26290q) {
                        if (c6510s.f26291r == 1) {
                            try {
                                c6510s.f26290q = false;
                                C4521v.m7575e().m7577a(str3, "Scheduling a non-expedited job (work ID " + str2 + ")");
                                m9443h(c6510s, i8);
                            } catch (IllegalStateException e3) {
                                e = e3;
                                String str4 = AbstractC5649b.f22556a;
                                Context context = this.f22562m;
                                AbstractC5444k.m9028h(context, "context");
                                WorkDatabase workDatabase = this.f22565p;
                                AbstractC5444k.m9028h(workDatabase, "workDatabase");
                                C4500a c4500a = this.f22566q;
                                AbstractC5444k.m9028h(c4500a, "configuration");
                                int i13 = Build.VERSION.SDK_INT;
                                int i14 = i13 >= 31 ? 150 : 100;
                                int size = workDatabase.mo10831v().m11446h().size();
                                String str5 = "<faulty JobScheduler failed to getPendingJobs>";
                                if (i13 >= 34) {
                                    JobScheduler m9438b = AbstractC5649b.m9438b(context);
                                    List m9437a = AbstractC5649b.m9437a(m9438b);
                                    if (m9437a != null) {
                                        ArrayList m9441f = m9441f(context, m9438b);
                                        int size2 = m9441f != null ? m9437a.size() - m9441f.size() : 0;
                                        String m511l = size2 == 0 ? null : AbstractC0203L.m511l(size2, " of which are not owned by WorkManager");
                                        Object systemService = context.getSystemService("jobscheduler");
                                        AbstractC5444k.m9026f(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
                                        ArrayList m9441f2 = m9441f(context, (JobScheduler) systemService);
                                        int size3 = m9441f2 != null ? m9441f2.size() : 0;
                                        str5 = AbstractC1147p.m2306R0(AbstractC1145n.m2276j0(new String[]{m9437a.size() + " jobs in \"androidx.work.systemjobscheduler\" namespace", m511l, size3 != 0 ? AbstractC0203L.m511l(size3, " from WorkManager in the default namespace") : null}), ",\n", null, null, 0, null, null, 62);
                                    }
                                } else {
                                    ArrayList m9441f3 = m9441f(context, AbstractC5649b.m9438b(context));
                                    if (m9441f3 != null) {
                                        str5 = m9441f3.size() + " jobs from WorkManager";
                                    }
                                }
                                StringBuilder sb = new StringBuilder("JobScheduler ");
                                sb.append(i14);
                                sb.append(" job limit exceeded.\nIn JobScheduler there are ");
                                sb.append(str5);
                                sb.append(".\nThere are ");
                                sb.append(size);
                                sb.append(" jobs tracked by WorkManager's database;\nthe Configuration limit is ");
                                String m8446q = AbstractC5147m.m8446q(sb, c4500a.f17428k, '.');
                                C4521v.m7575e().m7579c(str3, m8446q);
                                throw new IllegalStateException(m8446q, e);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                C4521v.m7575e().m7580d(str3, "Unable to schedule " + c6510s, th);
            }
        } catch (IllegalStateException e8) {
            e = e8;
        }
    }
}
