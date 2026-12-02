package p429x5;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.PersistableBundle;
import android.util.Base64;
import android.util.Log;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Set;
import java.util.zip.Adler32;
import p014B5.AbstractC0362a;
import p248c5.AbstractC6537b;
import p347n5.EnumC10297c;
import p373q5.C10712i;
import p438y5.C12270g;
import p438y5.InterfaceC12267d;

/* renamed from: x5.c */
/* loaded from: classes3.dex */
public final class C11893c {

    /* renamed from: a */
    public final Context f50274a;

    /* renamed from: b */
    public final InterfaceC12267d f50275b;

    /* renamed from: c */
    public final C11891a f50276c;

    public C11893c(Context context, InterfaceC12267d interfaceC12267d, C11891a c11891a) {
        this.f50274a = context;
        this.f50275b = interfaceC12267d;
        this.f50276c = c11891a;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00b6 A[Catch: all -> 0x0171, TryCatch #0 {all -> 0x0171, blocks: (B:19:0x00b0, B:21:0x00b6, B:38:0x00bf), top: B:18:0x00b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bf A[Catch: all -> 0x0171, TRY_LEAVE, TryCatch #0 {all -> 0x0171, blocks: (B:19:0x00b0, B:21:0x00b6, B:38:0x00bf), top: B:18:0x00b0 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m19069a(C10712i c10712i, int i8, boolean z8) {
        char c6;
        Cursor rawQuery;
        Set set;
        boolean z9;
        Context context = this.f50274a;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(c10712i.f45627a.getBytes(Charset.forName("UTF-8")));
        ByteBuffer allocate = ByteBuffer.allocate(4);
        EnumC10297c enumC10297c = c10712i.f45629c;
        adler32.update(allocate.putInt(AbstractC0362a.m865a(enumC10297c)).array());
        byte[] bArr = c10712i.f45628b;
        if (bArr != null) {
            adler32.update(bArr);
        }
        int value = (int) adler32.getValue();
        try {
            if (!z8) {
                for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
                    c6 = 4;
                    int i9 = jobInfo.getExtras().getInt("attemptNumber");
                    if (jobInfo.getId() == value) {
                        if (i9 >= i8) {
                            AbstractC6537b.m11520y("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", c10712i);
                            return;
                        }
                        SQLiteDatabase m19488b = ((C12270g) this.f50275b).m19488b();
                        String valueOf = String.valueOf(AbstractC0362a.m865a(enumC10297c));
                        String str = c10712i.f45627a;
                        rawQuery = m19488b.rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, valueOf});
                        long valueOf2 = !rawQuery.moveToNext() ? Long.valueOf(rawQuery.getLong(0)) : 0L;
                        rawQuery.close();
                        Long l8 = valueOf2;
                        long longValue = l8.longValue();
                        JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
                        C11891a c11891a = this.f50276c;
                        builder.setMinimumLatency(c11891a.m19068a(enumC10297c, longValue, i8));
                        set = ((C11892b) c11891a.f50270b.get(enumC10297c)).f50273c;
                        if (set.contains(EnumC11894d.f50277m)) {
                            z9 = true;
                            builder.setRequiredNetworkType(1);
                        } else {
                            builder.setRequiredNetworkType(2);
                            z9 = true;
                        }
                        if (set.contains(EnumC11894d.f50279o)) {
                            builder.setRequiresCharging(z9);
                        }
                        if (set.contains(EnumC11894d.f50278n)) {
                            builder.setRequiresDeviceIdle(z9);
                        }
                        PersistableBundle persistableBundle = new PersistableBundle();
                        persistableBundle.putInt("attemptNumber", i8);
                        persistableBundle.putString("backendName", str);
                        persistableBundle.putInt("priority", AbstractC0362a.m865a(enumC10297c));
                        if (bArr != null) {
                            persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
                        }
                        builder.setExtras(persistableBundle);
                        Integer valueOf3 = Integer.valueOf(value);
                        Long valueOf4 = Long.valueOf(c11891a.m19068a(enumC10297c, longValue, i8));
                        Integer valueOf5 = Integer.valueOf(i8);
                        Object[] objArr = new Object[5];
                        objArr[0] = c10712i;
                        objArr[1] = valueOf3;
                        objArr[2] = valueOf4;
                        objArr[3] = l8;
                        objArr[c6] = valueOf5;
                        Log.d("TransportRuntime.".concat("JobInfoScheduler"), String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
                        jobScheduler.schedule(builder.build());
                        return;
                    }
                }
            }
            if (!rawQuery.moveToNext()) {
            }
            rawQuery.close();
            Long l82 = valueOf2;
            long longValue2 = l82.longValue();
            JobInfo.Builder builder2 = new JobInfo.Builder(value, componentName);
            C11891a c11891a2 = this.f50276c;
            builder2.setMinimumLatency(c11891a2.m19068a(enumC10297c, longValue2, i8));
            set = ((C11892b) c11891a2.f50270b.get(enumC10297c)).f50273c;
            if (set.contains(EnumC11894d.f50277m)) {
            }
            if (set.contains(EnumC11894d.f50279o)) {
            }
            if (set.contains(EnumC11894d.f50278n)) {
            }
            PersistableBundle persistableBundle2 = new PersistableBundle();
            persistableBundle2.putInt("attemptNumber", i8);
            persistableBundle2.putString("backendName", str);
            persistableBundle2.putInt("priority", AbstractC0362a.m865a(enumC10297c));
            if (bArr != null) {
            }
            builder2.setExtras(persistableBundle2);
            Integer valueOf32 = Integer.valueOf(value);
            Long valueOf42 = Long.valueOf(c11891a2.m19068a(enumC10297c, longValue2, i8));
            Integer valueOf52 = Integer.valueOf(i8);
            Object[] objArr2 = new Object[5];
            objArr2[0] = c10712i;
            objArr2[1] = valueOf32;
            objArr2[2] = valueOf42;
            objArr2[3] = l82;
            objArr2[c6] = valueOf52;
            Log.d("TransportRuntime.".concat("JobInfoScheduler"), String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr2));
            jobScheduler.schedule(builder2.build());
            return;
        } catch (Throwable th) {
            rawQuery.close();
            throw th;
        }
        c6 = 4;
        SQLiteDatabase m19488b2 = ((C12270g) this.f50275b).m19488b();
        String valueOf6 = String.valueOf(AbstractC0362a.m865a(enumC10297c));
        String str2 = c10712i.f45627a;
        rawQuery = m19488b2.rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str2, valueOf6});
    }
}
