package p247c4;

import android.database.Cursor;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import p047F3.C1079r;
import p090K3.C1992i;
import p129P.AbstractC3488b;
import p153R7.AbstractC4002a;
import p166T3.C4503d;
import p166T3.C4508i;
import p166T3.EnumC4493I;
import p169T7.AbstractC4587d;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p256d4.C6841h;
import p442z0.AbstractC12295c;

/* renamed from: c4.y */
/* loaded from: classes.dex */
public final class C6516y {

    /* renamed from: a */
    public final WorkDatabase_Impl f26307a;

    /* renamed from: b */
    public final C6493b f26308b;

    /* renamed from: c */
    public final C6501j f26309c;

    /* renamed from: d */
    public final C6501j f26310d;

    /* renamed from: e */
    public final C6501j f26311e;

    /* renamed from: f */
    public final C6501j f26312f;

    /* renamed from: g */
    public final C6501j f26313g;

    /* renamed from: h */
    public final C6501j f26314h;

    /* renamed from: i */
    public final C6501j f26315i;

    /* renamed from: j */
    public final C6501j f26316j;

    /* renamed from: k */
    public final C6501j f26317k;

    /* renamed from: l */
    public final C6501j f26318l;

    /* renamed from: m */
    public final C6501j f26319m;

    /* renamed from: n */
    public final C6501j f26320n;

    /* renamed from: o */
    public final C6501j f26321o;

    /* renamed from: p */
    public final C6501j f26322p;

    public C6516y(WorkDatabase_Impl workDatabase_Impl) {
        this.f26307a = workDatabase_Impl;
        this.f26308b = new C6493b(workDatabase_Impl, 5);
        this.f26309c = new C6501j(workDatabase_Impl, 12);
        this.f26310d = new C6501j(workDatabase_Impl, 13);
        this.f26311e = new C6501j(workDatabase_Impl, 14);
        this.f26312f = new C6501j(workDatabase_Impl, 15);
        this.f26313g = new C6501j(workDatabase_Impl, 16);
        this.f26314h = new C6501j(workDatabase_Impl, 17);
        this.f26315i = new C6501j(workDatabase_Impl, 18);
        this.f26316j = new C6501j(workDatabase_Impl, 19);
        this.f26317k = new C6501j(workDatabase_Impl, 4);
        new C6501j(workDatabase_Impl, 5);
        this.f26318l = new C6501j(workDatabase_Impl, 6);
        this.f26319m = new C6501j(workDatabase_Impl, 7);
        this.f26320n = new C6501j(workDatabase_Impl, 8);
        this.f26321o = new C6501j(workDatabase_Impl, 9);
        new C6501j(workDatabase_Impl, 10);
        this.f26322p = new C6501j(workDatabase_Impl, 11);
    }

    /* renamed from: a */
    public final void m11439a(HashMap hashMap) {
        Set keySet = hashMap.keySet();
        if (keySet.isEmpty()) {
            return;
        }
        if (hashMap.size() > 999) {
            AbstractC4002a.m7151B(hashMap, new C6514w(this, 1));
            return;
        }
        StringBuilder m7628F = AbstractC4587d.m7628F();
        m7628F.append("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        int size = keySet.size();
        AbstractC4587d.m7641c(size, m7628F);
        m7628F.append(")");
        C1079r m2161c = C1079r.m2161c(size, m7628F.toString());
        Iterator it = keySet.iterator();
        int i8 = 1;
        while (it.hasNext()) {
            m2161c.mo2166h(i8, (String) it.next());
            i8++;
        }
        Cursor m19516K = AbstractC12295c.m19516K(this.f26307a, m2161c, false);
        try {
            int m9603w = AbstractC5779a.m9603w(m19516K, "work_spec_id");
            if (m9603w == -1) {
                return;
            }
            while (m19516K.moveToNext()) {
                ArrayList arrayList = (ArrayList) hashMap.get(m19516K.getString(m9603w));
                if (arrayList != null) {
                    arrayList.add(C4508i.m7559a(m19516K.getBlob(0)));
                }
            }
        } finally {
            m19516K.close();
        }
    }

    /* renamed from: b */
    public final void m11440b(HashMap hashMap) {
        Set keySet = hashMap.keySet();
        if (keySet.isEmpty()) {
            return;
        }
        if (hashMap.size() > 999) {
            AbstractC4002a.m7151B(hashMap, new C6514w(this, 0));
            return;
        }
        StringBuilder m7628F = AbstractC4587d.m7628F();
        m7628F.append("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        int size = keySet.size();
        AbstractC4587d.m7641c(size, m7628F);
        m7628F.append(")");
        C1079r m2161c = C1079r.m2161c(size, m7628F.toString());
        Iterator it = keySet.iterator();
        int i8 = 1;
        while (it.hasNext()) {
            m2161c.mo2166h(i8, (String) it.next());
            i8++;
        }
        Cursor m19516K = AbstractC12295c.m19516K(this.f26307a, m2161c, false);
        try {
            int m9603w = AbstractC5779a.m9603w(m19516K, "work_spec_id");
            if (m9603w == -1) {
                return;
            }
            while (m19516K.moveToNext()) {
                ArrayList arrayList = (ArrayList) hashMap.get(m19516K.getString(m9603w));
                if (arrayList != null) {
                    arrayList.add(m19516K.getString(0));
                }
            }
        } finally {
            m19516K.close();
        }
    }

    /* renamed from: c */
    public final void m11441c(String str) {
        WorkDatabase_Impl workDatabase_Impl = this.f26307a;
        workDatabase_Impl.m10812b();
        C6501j c6501j = this.f26310d;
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

    /* renamed from: d */
    public final ArrayList m11442d() {
        C1079r c1079r;
        int m9604x;
        int m9604x2;
        int m9604x3;
        int m9604x4;
        int m9604x5;
        int m9604x6;
        int m9604x7;
        int m9604x8;
        int m9604x9;
        int m9604x10;
        int m9604x11;
        int m9604x12;
        int m9604x13;
        C1079r m2161c = C1079r.m2161c(1, "SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?");
        m2161c.mo2162C(1, 200);
        WorkDatabase_Impl workDatabase_Impl = this.f26307a;
        workDatabase_Impl.m10812b();
        Cursor m19516K = AbstractC12295c.m19516K(workDatabase_Impl, m2161c, false);
        try {
            m9604x = AbstractC5779a.m9604x(m19516K, "id");
            m9604x2 = AbstractC5779a.m9604x(m19516K, "state");
            m9604x3 = AbstractC5779a.m9604x(m19516K, "worker_class_name");
            m9604x4 = AbstractC5779a.m9604x(m19516K, "input_merger_class_name");
            m9604x5 = AbstractC5779a.m9604x(m19516K, "input");
            m9604x6 = AbstractC5779a.m9604x(m19516K, "output");
            m9604x7 = AbstractC5779a.m9604x(m19516K, "initial_delay");
            m9604x8 = AbstractC5779a.m9604x(m19516K, "interval_duration");
            m9604x9 = AbstractC5779a.m9604x(m19516K, "flex_duration");
            m9604x10 = AbstractC5779a.m9604x(m19516K, "run_attempt_count");
            m9604x11 = AbstractC5779a.m9604x(m19516K, "backoff_policy");
            m9604x12 = AbstractC5779a.m9604x(m19516K, "backoff_delay_duration");
            m9604x13 = AbstractC5779a.m9604x(m19516K, "last_enqueue_time");
            c1079r = m2161c;
        } catch (Throwable th) {
            th = th;
            c1079r = m2161c;
        }
        try {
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
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            m19516K.close();
            c1079r.m2167i();
            throw th;
        }
    }

    /* renamed from: e */
    public final ArrayList m11443e(int i8) {
        C1079r c1079r;
        int m9604x;
        int m9604x2;
        int m9604x3;
        int m9604x4;
        int m9604x5;
        int m9604x6;
        int m9604x7;
        int m9604x8;
        int m9604x9;
        int m9604x10;
        int m9604x11;
        int m9604x12;
        int m9604x13;
        C1079r m2161c = C1079r.m2161c(1, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))");
        m2161c.mo2162C(1, i8);
        WorkDatabase_Impl workDatabase_Impl = this.f26307a;
        workDatabase_Impl.m10812b();
        Cursor m19516K = AbstractC12295c.m19516K(workDatabase_Impl, m2161c, false);
        try {
            m9604x = AbstractC5779a.m9604x(m19516K, "id");
            m9604x2 = AbstractC5779a.m9604x(m19516K, "state");
            m9604x3 = AbstractC5779a.m9604x(m19516K, "worker_class_name");
            m9604x4 = AbstractC5779a.m9604x(m19516K, "input_merger_class_name");
            m9604x5 = AbstractC5779a.m9604x(m19516K, "input");
            m9604x6 = AbstractC5779a.m9604x(m19516K, "output");
            m9604x7 = AbstractC5779a.m9604x(m19516K, "initial_delay");
            m9604x8 = AbstractC5779a.m9604x(m19516K, "interval_duration");
            m9604x9 = AbstractC5779a.m9604x(m19516K, "flex_duration");
            m9604x10 = AbstractC5779a.m9604x(m19516K, "run_attempt_count");
            m9604x11 = AbstractC5779a.m9604x(m19516K, "backoff_policy");
            m9604x12 = AbstractC5779a.m9604x(m19516K, "backoff_delay_duration");
            m9604x13 = AbstractC5779a.m9604x(m19516K, "last_enqueue_time");
            c1079r = m2161c;
        } catch (Throwable th) {
            th = th;
            c1079r = m2161c;
        }
        try {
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
            int i9 = m9604x14;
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
                int i10 = m19516K.getInt(m9604x10);
                int m6370K = AbstractC3488b.m6370K(m19516K.getInt(m9604x11));
                long j11 = m19516K.getLong(m9604x12);
                long j12 = m19516K.getLong(m9604x13);
                int i11 = i9;
                long j13 = m19516K.getLong(i11);
                int i12 = m9604x;
                int i13 = m9604x15;
                long j14 = m19516K.getLong(i13);
                m9604x15 = i13;
                int i14 = m9604x16;
                boolean z8 = m19516K.getInt(i14) != 0;
                m9604x16 = i14;
                int i15 = m9604x17;
                int m6372M = AbstractC3488b.m6372M(m19516K.getInt(i15));
                m9604x17 = i15;
                int i16 = m9604x18;
                int i17 = m19516K.getInt(i16);
                m9604x18 = i16;
                int i18 = m9604x19;
                int i19 = m19516K.getInt(i18);
                m9604x19 = i18;
                int i20 = m9604x20;
                long j15 = m19516K.getLong(i20);
                m9604x20 = i20;
                int i21 = m9604x21;
                int i22 = m19516K.getInt(i21);
                m9604x21 = i21;
                int i23 = m9604x22;
                int i24 = m19516K.getInt(i23);
                m9604x22 = i23;
                int i25 = m9604x23;
                String string4 = m19516K.isNull(i25) ? null : m19516K.getString(i25);
                m9604x23 = i25;
                int i26 = m9604x24;
                int m6371L = AbstractC3488b.m6371L(m19516K.getInt(i26));
                m9604x24 = i26;
                int i27 = m9604x25;
                C6841h m6401i0 = AbstractC3488b.m6401i0(m19516K.getBlob(i27));
                m9604x25 = i27;
                int i28 = m9604x26;
                boolean z9 = m19516K.getInt(i28) != 0;
                m9604x26 = i28;
                int i29 = m9604x27;
                boolean z10 = m19516K.getInt(i29) != 0;
                m9604x27 = i29;
                int i30 = m9604x28;
                boolean z11 = m19516K.getInt(i30) != 0;
                m9604x28 = i30;
                int i31 = m9604x29;
                boolean z12 = m19516K.getInt(i31) != 0;
                m9604x29 = i31;
                int i32 = m9604x30;
                long j16 = m19516K.getLong(i32);
                m9604x30 = i32;
                int i33 = m9604x31;
                long j17 = m19516K.getLong(i33);
                m9604x31 = i33;
                int i34 = m9604x32;
                m9604x32 = i34;
                arrayList.add(new C6510s(string, m6373N, string2, string3, m7559a, m7559a2, j8, j9, j10, new C4503d(m6401i0, m6371L, z9, z10, z11, z12, j16, j17, AbstractC3488b.m6405m(m19516K.getBlob(i34))), i10, m6370K, j11, j12, j13, j14, z8, m6372M, i17, i19, j15, i22, i24, string4));
                m9604x = i12;
                i9 = i11;
            }
            m19516K.close();
            c1079r.m2167i();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            m19516K.close();
            c1079r.m2167i();
            throw th;
        }
    }

    /* renamed from: f */
    public final ArrayList m11444f() {
        C1079r c1079r;
        C1079r m2161c = C1079r.m2161c(0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time");
        WorkDatabase_Impl workDatabase_Impl = this.f26307a;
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
            int m9604x12 = AbstractC5779a.m9604x(m19516K, "backoff_delay_duration");
            int m9604x13 = AbstractC5779a.m9604x(m19516K, "last_enqueue_time");
            c1079r = m2161c;
            try {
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
                return arrayList;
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

    /* renamed from: g */
    public final ArrayList m11445g() {
        C1079r c1079r;
        C1079r m2161c = C1079r.m2161c(0, "SELECT * FROM workspec WHERE state=1");
        WorkDatabase_Impl workDatabase_Impl = this.f26307a;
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
            int m9604x12 = AbstractC5779a.m9604x(m19516K, "backoff_delay_duration");
            int m9604x13 = AbstractC5779a.m9604x(m19516K, "last_enqueue_time");
            c1079r = m2161c;
            try {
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
                return arrayList;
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

    /* renamed from: h */
    public final ArrayList m11446h() {
        C1079r c1079r;
        C1079r m2161c = C1079r.m2161c(0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1");
        WorkDatabase_Impl workDatabase_Impl = this.f26307a;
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
            int m9604x12 = AbstractC5779a.m9604x(m19516K, "backoff_delay_duration");
            int m9604x13 = AbstractC5779a.m9604x(m19516K, "last_enqueue_time");
            c1079r = m2161c;
            try {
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
                return arrayList;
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

    /* renamed from: i */
    public final EnumC4493I m11447i(String str) {
        C1079r m2161c = C1079r.m2161c(1, "SELECT state FROM workspec WHERE id=?");
        m2161c.mo2166h(1, str);
        WorkDatabase_Impl workDatabase_Impl = this.f26307a;
        workDatabase_Impl.m10812b();
        Cursor m19516K = AbstractC12295c.m19516K(workDatabase_Impl, m2161c, false);
        try {
            EnumC4493I enumC4493I = null;
            if (m19516K.moveToFirst()) {
                Integer valueOf = m19516K.isNull(0) ? null : Integer.valueOf(m19516K.getInt(0));
                if (valueOf != null) {
                    enumC4493I = AbstractC3488b.m6373N(valueOf.intValue());
                }
            }
            return enumC4493I;
        } finally {
            m19516K.close();
            m2161c.m2167i();
        }
    }

    /* renamed from: j */
    public final C6510s m11448j(String str) {
        C1079r c1079r;
        int m9604x;
        int m9604x2;
        int m9604x3;
        int m9604x4;
        int m9604x5;
        int m9604x6;
        int m9604x7;
        int m9604x8;
        int m9604x9;
        int m9604x10;
        int m9604x11;
        int m9604x12;
        int m9604x13;
        C1079r m2161c = C1079r.m2161c(1, "SELECT * FROM workspec WHERE id=?");
        m2161c.mo2166h(1, str);
        WorkDatabase_Impl workDatabase_Impl = this.f26307a;
        workDatabase_Impl.m10812b();
        Cursor m19516K = AbstractC12295c.m19516K(workDatabase_Impl, m2161c, false);
        try {
            m9604x = AbstractC5779a.m9604x(m19516K, "id");
            m9604x2 = AbstractC5779a.m9604x(m19516K, "state");
            m9604x3 = AbstractC5779a.m9604x(m19516K, "worker_class_name");
            m9604x4 = AbstractC5779a.m9604x(m19516K, "input_merger_class_name");
            m9604x5 = AbstractC5779a.m9604x(m19516K, "input");
            m9604x6 = AbstractC5779a.m9604x(m19516K, "output");
            m9604x7 = AbstractC5779a.m9604x(m19516K, "initial_delay");
            m9604x8 = AbstractC5779a.m9604x(m19516K, "interval_duration");
            m9604x9 = AbstractC5779a.m9604x(m19516K, "flex_duration");
            m9604x10 = AbstractC5779a.m9604x(m19516K, "run_attempt_count");
            m9604x11 = AbstractC5779a.m9604x(m19516K, "backoff_policy");
            m9604x12 = AbstractC5779a.m9604x(m19516K, "backoff_delay_duration");
            m9604x13 = AbstractC5779a.m9604x(m19516K, "last_enqueue_time");
            c1079r = m2161c;
        } catch (Throwable th) {
            th = th;
            c1079r = m2161c;
        }
        try {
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
            C6510s c6510s = null;
            if (m19516K.moveToFirst()) {
                c6510s = new C6510s(m19516K.getString(m9604x), AbstractC3488b.m6373N(m19516K.getInt(m9604x2)), m19516K.getString(m9604x3), m19516K.getString(m9604x4), C4508i.m7559a(m19516K.getBlob(m9604x5)), C4508i.m7559a(m19516K.getBlob(m9604x6)), m19516K.getLong(m9604x7), m19516K.getLong(m9604x8), m19516K.getLong(m9604x9), new C4503d(AbstractC3488b.m6401i0(m19516K.getBlob(m9604x25)), AbstractC3488b.m6371L(m19516K.getInt(m9604x24)), m19516K.getInt(m9604x26) != 0, m19516K.getInt(m9604x27) != 0, m19516K.getInt(m9604x28) != 0, m19516K.getInt(m9604x29) != 0, m19516K.getLong(m9604x30), m19516K.getLong(m9604x31), AbstractC3488b.m6405m(m19516K.getBlob(m9604x32))), m19516K.getInt(m9604x10), AbstractC3488b.m6370K(m19516K.getInt(m9604x11)), m19516K.getLong(m9604x12), m19516K.getLong(m9604x13), m19516K.getLong(m9604x14), m19516K.getLong(m9604x15), m19516K.getInt(m9604x16) != 0, AbstractC3488b.m6372M(m19516K.getInt(m9604x17)), m19516K.getInt(m9604x18), m19516K.getInt(m9604x19), m19516K.getLong(m9604x20), m19516K.getInt(m9604x21), m19516K.getInt(m9604x22), m19516K.isNull(m9604x23) ? null : m19516K.getString(m9604x23));
            }
            m19516K.close();
            c1079r.m2167i();
            return c6510s;
        } catch (Throwable th2) {
            th = th2;
            m19516K.close();
            c1079r.m2167i();
            throw th;
        }
    }

    /* renamed from: k */
    public final ArrayList m11449k(String str) {
        C1079r m2161c = C1079r.m2161c(1, "SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        m2161c.mo2166h(1, str);
        WorkDatabase_Impl workDatabase_Impl = this.f26307a;
        workDatabase_Impl.m10812b();
        Cursor m19516K = AbstractC12295c.m19516K(workDatabase_Impl, m2161c, false);
        try {
            ArrayList arrayList = new ArrayList(m19516K.getCount());
            while (m19516K.moveToNext()) {
                String string = m19516K.getString(0);
                EnumC4493I m6373N = AbstractC3488b.m6373N(m19516K.getInt(1));
                AbstractC5444k.m9028h(string, "id");
                C6508q c6508q = new C6508q();
                c6508q.f26253a = string;
                c6508q.f26254b = m6373N;
                arrayList.add(c6508q);
            }
            return arrayList;
        } finally {
            m19516K.close();
            m2161c.m2167i();
        }
    }

    /* renamed from: l */
    public final void m11450l(long j8, String str) {
        WorkDatabase_Impl workDatabase_Impl = this.f26307a;
        workDatabase_Impl.m10812b();
        C6501j c6501j = this.f26319m;
        C1992i m2170a = c6501j.m2170a();
        m2170a.mo2162C(1, j8);
        m2170a.mo2166h(2, str);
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

    /* renamed from: m */
    public final void m11451m(int i8, String str) {
        WorkDatabase_Impl workDatabase_Impl = this.f26307a;
        workDatabase_Impl.m10812b();
        C6501j c6501j = this.f26318l;
        C1992i m2170a = c6501j.m2170a();
        m2170a.mo2166h(1, str);
        m2170a.mo2162C(2, i8);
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

    /* renamed from: n */
    public final void m11452n(long j8, String str) {
        WorkDatabase_Impl workDatabase_Impl = this.f26307a;
        workDatabase_Impl.m10812b();
        C6501j c6501j = this.f26315i;
        C1992i m2170a = c6501j.m2170a();
        m2170a.mo2162C(1, j8);
        m2170a.mo2166h(2, str);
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

    /* renamed from: o */
    public final void m11453o(String str, C4508i c4508i) {
        WorkDatabase_Impl workDatabase_Impl = this.f26307a;
        workDatabase_Impl.m10812b();
        C6501j c6501j = this.f26314h;
        C1992i m2170a = c6501j.m2170a();
        C4508i c4508i2 = C4508i.f17452b;
        m2170a.mo2163I(1, AbstractC3488b.m6395f0(c4508i));
        m2170a.mo2166h(2, str);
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

    /* renamed from: p */
    public final void m11454p(EnumC4493I enumC4493I, String str) {
        WorkDatabase_Impl workDatabase_Impl = this.f26307a;
        workDatabase_Impl.m10812b();
        C6501j c6501j = this.f26311e;
        C1992i m2170a = c6501j.m2170a();
        m2170a.mo2162C(1, AbstractC3488b.m6393e0(enumC4493I));
        m2170a.mo2166h(2, str);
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

    /* renamed from: q */
    public final void m11455q(int i8, String str) {
        WorkDatabase_Impl workDatabase_Impl = this.f26307a;
        workDatabase_Impl.m10812b();
        C6501j c6501j = this.f26322p;
        C1992i m2170a = c6501j.m2170a();
        m2170a.mo2162C(1, i8);
        m2170a.mo2166h(2, str);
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
}
