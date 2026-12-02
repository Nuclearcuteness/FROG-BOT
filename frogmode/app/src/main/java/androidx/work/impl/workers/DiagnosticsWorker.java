package androidx.work.impl.workers;

import android.content.Context;
import android.database.Cursor;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import p047F3.C1079r;
import p129P.AbstractC3488b;
import p166T3.C4503d;
import p166T3.C4508i;
import p166T3.C4518s;
import p166T3.C4521v;
import p166T3.EnumC4493I;
import p174U3.C4757s;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p247c4.C6491A;
import p247c4.C6502k;
import p247c4.C6505n;
import p247c4.C6510s;
import p247c4.C6516y;
import p256d4.C6841h;
import p272f4.AbstractC7183l;
import p442z0.AbstractC12295c;

/* loaded from: classes3.dex */
public final class DiagnosticsWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        AbstractC5444k.m9028h(context, "context");
        AbstractC5444k.m9028h(workerParameters, "parameters");
    }

    @Override // androidx.work.Worker
    /* renamed from: d */
    public final C4518s mo10809d() {
        C1079r c1079r;
        C6502k c6502k;
        C6505n c6505n;
        C6491A c6491a;
        C4757s m7851g = C4757s.m7851g(this.f17472a);
        WorkDatabase workDatabase = m7851g.f18820c;
        AbstractC5444k.m9027g(workDatabase, "workManager.workDatabase");
        C6516y mo10831v = workDatabase.mo10831v();
        C6505n mo10829t = workDatabase.mo10829t();
        C6491A mo10832w = workDatabase.mo10832w();
        C6502k mo10828r = workDatabase.mo10828r();
        m7851g.f18819b.f17421d.getClass();
        long currentTimeMillis = System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L);
        mo10831v.getClass();
        C1079r m2161c = C1079r.m2161c(1, "SELECT * FROM workspec WHERE last_enqueue_time >= ? AND state IN (2, 3, 5) ORDER BY last_enqueue_time DESC");
        m2161c.mo2162C(1, currentTimeMillis);
        WorkDatabase_Impl workDatabase_Impl = mo10831v.f26307a;
        workDatabase_Impl.m10812b();
        Cursor m19516K = AbstractC12295c.m19516K(workDatabase_Impl, m2161c, false);
        try {
            int m9604x = AbstractC5779a.m9604x(m19516K, "id");
            int m9604x2 = AbstractC5779a.m9604x(m19516K, "state");
            int m9604x3 = AbstractC5779a.m9604x(m19516K, "worker_class_name");
            int m9604x4 = AbstractC5779a.m9604x(m19516K, "input_merger_class_name");
            int m9604x5 = AbstractC5779a.m9604x(m19516K, "input");
            int m9604x6 = AbstractC5779a.m9604x(m19516K, "output");
            int m9604x7 = AbstractC5779a.m9604x(m19516K, "initial_delay");
            int m9604x8 = AbstractC5779a.m9604x(m19516K, "interval_duration");
            int m9604x9 = AbstractC5779a.m9604x(m19516K, "flex_duration");
            int m9604x10 = AbstractC5779a.m9604x(m19516K, "run_attempt_count");
            int m9604x11 = AbstractC5779a.m9604x(m19516K, "backoff_policy");
            c1079r = m2161c;
            try {
                int m9604x12 = AbstractC5779a.m9604x(m19516K, "backoff_delay_duration");
                int m9604x13 = AbstractC5779a.m9604x(m19516K, "last_enqueue_time");
                int m9604x14 = AbstractC5779a.m9604x(m19516K, "minimum_retention_duration");
                int m9604x15 = AbstractC5779a.m9604x(m19516K, "schedule_requested_at");
                int m9604x16 = AbstractC5779a.m9604x(m19516K, "run_in_foreground");
                int m9604x17 = AbstractC5779a.m9604x(m19516K, "out_of_quota_policy");
                int m9604x18 = AbstractC5779a.m9604x(m19516K, "period_count");
                int m9604x19 = AbstractC5779a.m9604x(m19516K, "generation");
                int m9604x20 = AbstractC5779a.m9604x(m19516K, "next_schedule_time_override");
                int m9604x21 = AbstractC5779a.m9604x(m19516K, "next_schedule_time_override_generation");
                int m9604x22 = AbstractC5779a.m9604x(m19516K, "stop_reason");
                int m9604x23 = AbstractC5779a.m9604x(m19516K, "trace_tag");
                int m9604x24 = AbstractC5779a.m9604x(m19516K, "required_network_type");
                int m9604x25 = AbstractC5779a.m9604x(m19516K, "required_network_request");
                int m9604x26 = AbstractC5779a.m9604x(m19516K, "requires_charging");
                int m9604x27 = AbstractC5779a.m9604x(m19516K, "requires_device_idle");
                int m9604x28 = AbstractC5779a.m9604x(m19516K, "requires_battery_not_low");
                int m9604x29 = AbstractC5779a.m9604x(m19516K, "requires_storage_not_low");
                int m9604x30 = AbstractC5779a.m9604x(m19516K, "trigger_content_update_delay");
                int m9604x31 = AbstractC5779a.m9604x(m19516K, "trigger_max_content_delay");
                int m9604x32 = AbstractC5779a.m9604x(m19516K, "content_uri_triggers");
                int i8 = m9604x14;
                ArrayList arrayList = new ArrayList(m19516K.getCount());
                while (m19516K.moveToNext()) {
                    String string = m19516K.getString(m9604x);
                    EnumC4493I m6373N = AbstractC3488b.m6373N(m19516K.getInt(m9604x2));
                    String string2 = m19516K.getString(m9604x3);
                    String string3 = m19516K.getString(m9604x4);
                    C4508i m7559a = C4508i.m7559a(m19516K.getBlob(m9604x5));
                    C4508i m7559a2 = C4508i.m7559a(m19516K.getBlob(m9604x6));
                    long j8 = m19516K.getLong(m9604x7);
                    long j9 = m19516K.getLong(m9604x8);
                    long j10 = m19516K.getLong(m9604x9);
                    int i9 = m19516K.getInt(m9604x10);
                    int m6370K = AbstractC3488b.m6370K(m19516K.getInt(m9604x11));
                    long j11 = m19516K.getLong(m9604x12);
                    long j12 = m19516K.getLong(m9604x13);
                    int i10 = i8;
                    long j13 = m19516K.getLong(i10);
                    int i11 = m9604x;
                    int i12 = m9604x15;
                    long j14 = m19516K.getLong(i12);
                    m9604x15 = i12;
                    int i13 = m9604x16;
                    boolean z8 = m19516K.getInt(i13) != 0;
                    m9604x16 = i13;
                    int i14 = m9604x17;
                    int m6372M = AbstractC3488b.m6372M(m19516K.getInt(i14));
                    m9604x17 = i14;
                    int i15 = m9604x18;
                    int i16 = m19516K.getInt(i15);
                    m9604x18 = i15;
                    int i17 = m9604x19;
                    int i18 = m19516K.getInt(i17);
                    m9604x19 = i17;
                    int i19 = m9604x20;
                    long j15 = m19516K.getLong(i19);
                    m9604x20 = i19;
                    int i20 = m9604x21;
                    int i21 = m19516K.getInt(i20);
                    m9604x21 = i20;
                    int i22 = m9604x22;
                    int i23 = m19516K.getInt(i22);
                    m9604x22 = i22;
                    int i24 = m9604x23;
                    String string4 = m19516K.isNull(i24) ? null : m19516K.getString(i24);
                    m9604x23 = i24;
                    int i25 = m9604x24;
                    int m6371L = AbstractC3488b.m6371L(m19516K.getInt(i25));
                    m9604x24 = i25;
                    int i26 = m9604x25;
                    C6841h m6401i0 = AbstractC3488b.m6401i0(m19516K.getBlob(i26));
                    m9604x25 = i26;
                    int i27 = m9604x26;
                    boolean z9 = m19516K.getInt(i27) != 0;
                    m9604x26 = i27;
                    int i28 = m9604x27;
                    boolean z10 = m19516K.getInt(i28) != 0;
                    m9604x27 = i28;
                    int i29 = m9604x28;
                    boolean z11 = m19516K.getInt(i29) != 0;
                    m9604x28 = i29;
                    int i30 = m9604x29;
                    boolean z12 = m19516K.getInt(i30) != 0;
                    m9604x29 = i30;
                    int i31 = m9604x30;
                    long j16 = m19516K.getLong(i31);
                    m9604x30 = i31;
                    int i32 = m9604x31;
                    long j17 = m19516K.getLong(i32);
                    m9604x31 = i32;
                    int i33 = m9604x32;
                    m9604x32 = i33;
                    arrayList.add(new C6510s(string, m6373N, string2, string3, m7559a, m7559a2, j8, j9, j10, new C4503d(m6401i0, m6371L, z9, z10, z11, z12, j16, j17, AbstractC3488b.m6405m(m19516K.getBlob(i33))), i9, m6370K, j11, j12, j13, j14, z8, m6372M, i16, i18, j15, i21, i23, string4));
                    m9604x = i11;
                    i8 = i10;
                }
                m19516K.close();
                c1079r.m2167i();
                ArrayList m11445g = mo10831v.m11445g();
                ArrayList m11442d = mo10831v.m11442d();
                if (arrayList.isEmpty()) {
                    c6502k = mo10828r;
                    c6505n = mo10829t;
                    c6491a = mo10832w;
                } else {
                    C4521v m7575e = C4521v.m7575e();
                    String str = AbstractC7183l.f28895a;
                    m7575e.m7581f(str, "Recently completed work:\n\n");
                    c6502k = mo10828r;
                    c6505n = mo10829t;
                    c6491a = mo10832w;
                    C4521v.m7575e().m7581f(str, AbstractC7183l.m12536a(c6505n, c6491a, c6502k, arrayList));
                }
                if (!m11445g.isEmpty()) {
                    C4521v m7575e2 = C4521v.m7575e();
                    String str2 = AbstractC7183l.f28895a;
                    m7575e2.m7581f(str2, "Running work:\n\n");
                    C4521v.m7575e().m7581f(str2, AbstractC7183l.m12536a(c6505n, c6491a, c6502k, m11445g));
                }
                if (!m11442d.isEmpty()) {
                    C4521v m7575e3 = C4521v.m7575e();
                    String str3 = AbstractC7183l.f28895a;
                    m7575e3.m7581f(str3, "Enqueued work:\n\n");
                    C4521v.m7575e().m7581f(str3, AbstractC7183l.m12536a(c6505n, c6491a, c6502k, m11442d));
                }
                return new C4518s();
            } catch (Throwable th) {
                th = th;
                m19516K.close();
                c1079r.m2167i();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            c1079r = m2161c;
        }
    }
}
