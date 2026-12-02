package p256d4;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p047F3.C1079r;
import p090K3.C1992i;
import p109M4.AbstractC3035c0;
import p129P.AbstractC3488b;
import p166T3.C4500a;
import p166T3.C4521v;
import p166T3.EnumC4493I;
import p174U3.AbstractC4748j;
import p174U3.C4757s;
import p201X3.AbstractC5649b;
import p201X3.C5651d;
import p244c1.AbstractC6453h;
import p247c4.C6495d;
import p247c4.C6501j;
import p247c4.C6502k;
import p247c4.C6503l;
import p247c4.C6507p;
import p247c4.C6510s;
import p247c4.C6516y;
import p442z0.AbstractC12295c;

/* renamed from: d4.d */
/* loaded from: classes.dex */
public final class RunnableC6837d implements Runnable {

    /* renamed from: q */
    public static final String f27371q = C4521v.m7576g("ForceStopRunnable");

    /* renamed from: r */
    public static final long f27372r = TimeUnit.DAYS.toMillis(3650);

    /* renamed from: m */
    public final Context f27373m;

    /* renamed from: n */
    public final C4757s f27374n;

    /* renamed from: o */
    public final C6840g f27375o;

    /* renamed from: p */
    public int f27376p = 0;

    public RunnableC6837d(Context context, C4757s c4757s) {
        this.f27373m = context.getApplicationContext();
        this.f27374n = c4757s;
        this.f27375o = c4757s.f18824g;
    }

    /* renamed from: c */
    public static void m12156c(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        int i8 = Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728;
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) ForceStopRunnable$BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, -1, intent, i8);
        long currentTimeMillis = System.currentTimeMillis() + f27372r;
        if (alarmManager != null) {
            alarmManager.setExact(0, currentTimeMillis, broadcast);
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0233  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m12157a() {
        boolean z8;
        WorkDatabase workDatabase;
        int i8;
        PendingIntent broadcast;
        List historicalProcessExitReasons;
        int reason;
        long timestamp;
        int i9 = 1;
        C6840g c6840g = this.f27375o;
        int i10 = Build.VERSION.SDK_INT;
        Context context = this.f27373m;
        C4757s c4757s = this.f27374n;
        if (i10 >= 23) {
            workDatabase = c4757s.f18820c;
            String str = C5651d.f22561r;
            JobScheduler m9438b = AbstractC5649b.m9438b(context);
            ArrayList m9441f = C5651d.m9441f(context, m9438b);
            C6502k mo10828r = workDatabase.mo10828r();
            mo10828r.getClass();
            C1079r m2161c = C1079r.m2161c(0, "SELECT DISTINCT work_spec_id FROM SystemIdInfo");
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) mo10828r.f26237m;
            workDatabase_Impl.m10812b();
            Cursor m19516K = AbstractC12295c.m19516K(workDatabase_Impl, m2161c, false);
            try {
                ArrayList arrayList = new ArrayList(m19516K.getCount());
                while (m19516K.moveToNext()) {
                    arrayList.add(m19516K.getString(0));
                }
                HashSet hashSet = new HashSet(m9441f != null ? m9441f.size() : 0);
                if (m9441f != null && !m9441f.isEmpty()) {
                    int size = m9441f.size();
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj = m9441f.get(i11);
                        i11 += i9;
                        JobInfo jobInfo = (JobInfo) obj;
                        C6503l m9442g = C5651d.m9442g(jobInfo);
                        if (m9442g != null) {
                            hashSet.add(m9442g.f26241a);
                        } else {
                            C5651d.m9439a(m9438b, jobInfo.getId());
                        }
                        i9 = 1;
                    }
                }
                int size2 = arrayList.size();
                int i12 = 0;
                while (true) {
                    if (i12 >= size2) {
                        z8 = false;
                        break;
                    }
                    Object obj2 = arrayList.get(i12);
                    i12++;
                    if (!hashSet.contains((String) obj2)) {
                        C4521v.m7575e().m7577a(C5651d.f22561r, "Reconciling jobs");
                        z8 = true;
                        break;
                    }
                }
                if (z8) {
                    workDatabase.m10813c();
                    try {
                        C6516y mo10831v = workDatabase.mo10831v();
                        int size3 = arrayList.size();
                        int i13 = 0;
                        while (i13 < size3) {
                            Object obj3 = arrayList.get(i13);
                            i13++;
                            mo10831v.m11450l(-1L, (String) obj3);
                        }
                        workDatabase.m10827q();
                        workDatabase.m10821k();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } finally {
                m19516K.close();
                m2161c.m2167i();
            }
        } else {
            z8 = false;
        }
        workDatabase = c4757s.f18820c;
        C6516y mo10831v2 = workDatabase.mo10831v();
        C6507p mo10830u = workDatabase.mo10830u();
        workDatabase.m10813c();
        try {
            ArrayList m11445g = mo10831v2.m11445g();
            boolean isEmpty = m11445g.isEmpty();
            if (!isEmpty) {
                int size4 = m11445g.size();
                int i14 = 0;
                while (i14 < size4) {
                    Object obj4 = m11445g.get(i14);
                    i14++;
                    EnumC4493I enumC4493I = EnumC4493I.f17389m;
                    String str2 = ((C6510s) obj4).f26274a;
                    mo10831v2.m11454p(enumC4493I, str2);
                    mo10831v2.m11455q(-512, str2);
                    mo10831v2.m11450l(-1L, str2);
                }
            }
            WorkDatabase_Impl workDatabase_Impl2 = (WorkDatabase_Impl) mo10830u.f26249a;
            workDatabase_Impl2.m10812b();
            C6501j c6501j = (C6501j) mo10830u.f26252d;
            C1992i m2170a = c6501j.m2170a();
            try {
                workDatabase_Impl2.m10813c();
                try {
                    m2170a.m4152b();
                    workDatabase_Impl2.m10827q();
                    c6501j.m2173d(m2170a);
                    workDatabase.m10827q();
                    workDatabase.m10821k();
                    boolean z9 = !isEmpty || z8;
                    Long m11341q = c4757s.f18824g.f27380a.mo10822l().m11341q("reschedule_needed");
                    String str3 = f27371q;
                    if (m11341q != null && m11341q.longValue() == 1) {
                        C4521v.m7575e().m7577a(str3, "Rescheduling Workers.");
                        c4757s.m7858j();
                        C6840g c6840g2 = c4757s.f18824g;
                        c6840g2.getClass();
                        c6840g2.f27380a.mo10822l().m11342r(new C6495d("reschedule_needed", 0L));
                        return;
                    }
                    try {
                        i8 = Build.VERSION.SDK_INT;
                        int i15 = i8 >= 31 ? 570425344 : 536870912;
                        Intent intent = new Intent();
                        intent.setComponent(new ComponentName(context, (Class<?>) ForceStopRunnable$BroadcastReceiver.class));
                        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
                        broadcast = PendingIntent.getBroadcast(context, -1, intent, i15);
                    } catch (IllegalArgumentException e3) {
                        e = e3;
                        if (C4521v.m7575e().f17478a <= 5) {
                            Log.w(str3, "Ignoring exception", e);
                        }
                        C4521v.m7575e().m7577a(str3, "Application was force-stopped, rescheduling.");
                        c4757s.m7858j();
                        c4757s.f18819b.f17421d.getClass();
                        long currentTimeMillis = System.currentTimeMillis();
                        c6840g.getClass();
                        c6840g.f27380a.mo10822l().m11342r(new C6495d("last_force_stop_ms", Long.valueOf(currentTimeMillis)));
                        return;
                    } catch (SecurityException e8) {
                        e = e8;
                        if (C4521v.m7575e().f17478a <= 5) {
                        }
                        C4521v.m7575e().m7577a(str3, "Application was force-stopped, rescheduling.");
                        c4757s.m7858j();
                        c4757s.f18819b.f17421d.getClass();
                        long currentTimeMillis2 = System.currentTimeMillis();
                        c6840g.getClass();
                        c6840g.f27380a.mo10822l().m11342r(new C6495d("last_force_stop_ms", Long.valueOf(currentTimeMillis2)));
                        return;
                    }
                    if (i8 >= 30) {
                        if (broadcast != null) {
                            broadcast.cancel();
                        }
                        historicalProcessExitReasons = ((ActivityManager) context.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                        if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                            Long m11341q2 = c6840g.f27380a.mo10822l().m11341q("last_force_stop_ms");
                            long longValue = m11341q2 != null ? m11341q2.longValue() : 0L;
                            for (int i16 = 0; i16 < historicalProcessExitReasons.size(); i16++) {
                                ApplicationExitInfo m5338d = AbstractC3035c0.m5338d(historicalProcessExitReasons.get(i16));
                                reason = m5338d.getReason();
                                if (reason == 10) {
                                    timestamp = m5338d.getTimestamp();
                                    if (timestamp >= longValue) {
                                        C4521v.m7575e().m7577a(str3, "Application was force-stopped, rescheduling.");
                                        c4757s.m7858j();
                                        c4757s.f18819b.f17421d.getClass();
                                        long currentTimeMillis22 = System.currentTimeMillis();
                                        c6840g.getClass();
                                        c6840g.f27380a.mo10822l().m11342r(new C6495d("last_force_stop_ms", Long.valueOf(currentTimeMillis22)));
                                        return;
                                    }
                                }
                            }
                        }
                        if (z9) {
                            return;
                        }
                        C4521v.m7575e().m7577a(str3, "Found unfinished work, scheduling it.");
                        AbstractC4748j.m7845b(c4757s.f18819b, c4757s.f18820c, c4757s.f18822e);
                        return;
                    }
                    if (broadcast == null) {
                        m12156c(context);
                        C4521v.m7575e().m7577a(str3, "Application was force-stopped, rescheduling.");
                        c4757s.m7858j();
                        c4757s.f18819b.f17421d.getClass();
                        long currentTimeMillis222 = System.currentTimeMillis();
                        c6840g.getClass();
                        c6840g.f27380a.mo10822l().m11342r(new C6495d("last_force_stop_ms", Long.valueOf(currentTimeMillis222)));
                        return;
                    }
                    if (z9) {
                    }
                } finally {
                    workDatabase_Impl2.m10821k();
                }
            } catch (Throwable th2) {
                c6501j.m2173d(m2170a);
                throw th2;
            }
        } finally {
            workDatabase.m10821k();
        }
    }

    /* renamed from: b */
    public final boolean m12158b() {
        C4500a c4500a = this.f27374n.f18819b;
        c4500a.getClass();
        boolean isEmpty = TextUtils.isEmpty(null);
        String str = f27371q;
        if (isEmpty) {
            C4521v.m7575e().m7577a(str, "The default process name was not specified.");
            return true;
        }
        boolean m12165a = AbstractC6844k.m12165a(this.f27373m, c4500a);
        C4521v.m7575e().m7577a(str, "Is default app process = " + m12165a);
        return m12165a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = this.f27373m;
        String str = f27371q;
        C4757s c4757s = this.f27374n;
        try {
            if (!m12158b()) {
                return;
            }
            while (true) {
                try {
                    AbstractC3488b.m6378S(context);
                    C4521v.m7575e().m7577a(str, "Performing cleanup operations.");
                    try {
                        m12157a();
                        return;
                    } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteFullException | SQLiteTableLockedException e3) {
                        int i8 = this.f27376p + 1;
                        this.f27376p = i8;
                        if (i8 >= 3) {
                            String str2 = AbstractC6453h.m11104x(context) ? "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store." : "WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot";
                            C4521v.m7575e().m7580d(str, str2, e3);
                            IllegalStateException illegalStateException = new IllegalStateException(str2, e3);
                            c4757s.f18819b.getClass();
                            throw illegalStateException;
                        }
                        C4521v.m7575e().m7578b(str, "Retrying after " + (i8 * 300), e3);
                        try {
                            Thread.sleep(this.f27376p * 300);
                        } catch (InterruptedException unused) {
                        }
                    }
                } catch (SQLiteException e8) {
                    C4521v.m7575e().m7579c(str, "Unexpected SQLite exception during migrations");
                    IllegalStateException illegalStateException2 = new IllegalStateException("Unexpected SQLite exception during migrations", e8);
                    c4757s.f18819b.getClass();
                    throw illegalStateException2;
                }
            }
        } finally {
            c4757s.m7856h();
        }
    }
}
