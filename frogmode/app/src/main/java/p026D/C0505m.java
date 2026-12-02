package p026D;

import android.database.Cursor;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;
import java.util.HashMap;
import p016B7.C0385a;
import p041E6.C0900B;
import p047F3.C1079r;
import p121O0.AbstractC3234v;
import p121O0.C3223k;
import p121O0.C3231s;
import p121O0.C3235w;
import p129P.AbstractC3488b;
import p166T3.C4503d;
import p166T3.C4508i;
import p166T3.EnumC4493I;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p247c4.C6509r;
import p247c4.C6510s;
import p247c4.C6516y;
import p249c7.InterfaceC6566e;
import p442z0.AbstractC12295c;

/* renamed from: D.m */
/* loaded from: classes3.dex */
public final class C0505m extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f1788n;

    /* renamed from: o */
    public final /* synthetic */ String f1789o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0505m(String str, int i8) {
        super(1);
        this.f1788n = i8;
        this.f1789o = str;
    }

    /* JADX WARN: Finally extract failed */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        WorkDatabase_Impl workDatabase_Impl;
        int i8 = 1;
        C0900B c0900b = C0900B.f3255a;
        String str = this.f1789o;
        switch (this.f1788n) {
            case 0:
                ((Number) obj).intValue();
                return str;
            case 1:
                AbstractC3234v.m5635f((C3223k) obj, str);
                return c0900b;
            case 2:
                AbstractC3234v.m5637h((C3223k) obj, str);
                return c0900b;
            case 3:
                AbstractC3234v.m5635f((C3223k) obj, str);
                return c0900b;
            case 4:
                C3223k c3223k = (C3223k) obj;
                AbstractC3234v.m5637h(c3223k, str);
                C3235w c3235w = C3231s.f11669n;
                InterfaceC6566e interfaceC6566e = AbstractC3234v.f11684a[9];
                c3235w.m5642a(c3223k, Float.valueOf(0.0f));
                return c0900b;
            case 5:
                InterfaceC6566e[] interfaceC6566eArr = AbstractC3234v.f11684a;
                ((C3223k) obj).m5610h(C3231s.f11652D, str);
                return c0900b;
            case 6:
                WorkDatabase workDatabase = (WorkDatabase) obj;
                AbstractC5444k.m9028h(workDatabase, "db");
                C0385a c0385a = C6510s.f26273z;
                C6516y mo10831v = workDatabase.mo10831v();
                mo10831v.getClass();
                C1079r m2161c = C1079r.m2161c(1, "SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN\n            (SELECT work_spec_id FROM worktag WHERE tag=?)");
                m2161c.mo2166h(1, str);
                workDatabase_Impl = mo10831v.f26307a;
                workDatabase_Impl.m10812b();
                workDatabase_Impl.m10813c();
                try {
                    Cursor m19516K = AbstractC12295c.m19516K(workDatabase_Impl, m2161c, true);
                    try {
                        HashMap hashMap = new HashMap();
                        HashMap hashMap2 = new HashMap();
                        while (m19516K.moveToNext()) {
                            String string = m19516K.getString(0);
                            if (!hashMap.containsKey(string)) {
                                hashMap.put(string, new ArrayList());
                            }
                            String string2 = m19516K.getString(0);
                            if (!hashMap2.containsKey(string2)) {
                                hashMap2.put(string2, new ArrayList());
                            }
                        }
                        m19516K.moveToPosition(-1);
                        mo10831v.m11440b(hashMap);
                        mo10831v.m11439a(hashMap2);
                        ArrayList arrayList = new ArrayList(m19516K.getCount());
                        while (m19516K.moveToNext()) {
                            String string3 = m19516K.getString(0);
                            EnumC4493I m6373N = AbstractC3488b.m6373N(m19516K.getInt(i8));
                            C4508i m7559a = C4508i.m7559a(m19516K.getBlob(2));
                            int i9 = m19516K.getInt(3);
                            int i10 = m19516K.getInt(4);
                            arrayList.add(new C6509r(string3, m6373N, m7559a, m19516K.getLong(14), m19516K.getLong(15), m19516K.getLong(16), new C4503d(AbstractC3488b.m6401i0(m19516K.getBlob(6)), AbstractC3488b.m6371L(m19516K.getInt(5)), m19516K.getInt(7) != 0, m19516K.getInt(8) != 0, m19516K.getInt(9) != 0, m19516K.getInt(10) != 0, m19516K.getLong(11), m19516K.getLong(12), AbstractC3488b.m6405m(m19516K.getBlob(13))), i9, AbstractC3488b.m6370K(m19516K.getInt(17)), m19516K.getLong(18), m19516K.getLong(19), m19516K.getInt(20), i10, m19516K.getLong(21), m19516K.getInt(22), (ArrayList) hashMap.get(m19516K.getString(0)), (ArrayList) hashMap2.get(m19516K.getString(0))));
                            i8 = 1;
                        }
                        workDatabase_Impl.m10827q();
                        m19516K.close();
                        m2161c.m2167i();
                        workDatabase_Impl.m10821k();
                        return c0385a.m929d(arrayList);
                    } catch (Throwable th) {
                        m19516K.close();
                        m2161c.m2167i();
                        throw th;
                    }
                } finally {
                }
            case 7:
                WorkDatabase workDatabase2 = (WorkDatabase) obj;
                AbstractC5444k.m9028h(workDatabase2, "db");
                C0385a c0385a2 = C6510s.f26273z;
                C6516y mo10831v2 = workDatabase2.mo10831v();
                mo10831v2.getClass();
                C1079r m2161c2 = C1079r.m2161c(1, "SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
                m2161c2.mo2166h(1, str);
                workDatabase_Impl = mo10831v2.f26307a;
                workDatabase_Impl.m10812b();
                workDatabase_Impl.m10813c();
                try {
                    Cursor m19516K2 = AbstractC12295c.m19516K(workDatabase_Impl, m2161c2, true);
                    try {
                        HashMap hashMap3 = new HashMap();
                        HashMap hashMap4 = new HashMap();
                        while (m19516K2.moveToNext()) {
                            String string4 = m19516K2.getString(0);
                            if (!hashMap3.containsKey(string4)) {
                                hashMap3.put(string4, new ArrayList());
                            }
                            String string5 = m19516K2.getString(0);
                            if (!hashMap4.containsKey(string5)) {
                                hashMap4.put(string5, new ArrayList());
                            }
                        }
                        m19516K2.moveToPosition(-1);
                        mo10831v2.m11440b(hashMap3);
                        mo10831v2.m11439a(hashMap4);
                        ArrayList arrayList2 = new ArrayList(m19516K2.getCount());
                        while (m19516K2.moveToNext()) {
                            String string6 = m19516K2.getString(0);
                            EnumC4493I m6373N2 = AbstractC3488b.m6373N(m19516K2.getInt(1));
                            C4508i m7559a2 = C4508i.m7559a(m19516K2.getBlob(2));
                            int i11 = m19516K2.getInt(3);
                            int i12 = m19516K2.getInt(4);
                            arrayList2.add(new C6509r(string6, m6373N2, m7559a2, m19516K2.getLong(14), m19516K2.getLong(15), m19516K2.getLong(16), new C4503d(AbstractC3488b.m6401i0(m19516K2.getBlob(6)), AbstractC3488b.m6371L(m19516K2.getInt(5)), m19516K2.getInt(7) != 0, m19516K2.getInt(8) != 0, m19516K2.getInt(9) != 0, m19516K2.getInt(10) != 0, m19516K2.getLong(11), m19516K2.getLong(12), AbstractC3488b.m6405m(m19516K2.getBlob(13))), i11, AbstractC3488b.m6370K(m19516K2.getInt(17)), m19516K2.getLong(18), m19516K2.getLong(19), m19516K2.getInt(20), i12, m19516K2.getLong(21), m19516K2.getInt(22), (ArrayList) hashMap3.get(m19516K2.getString(0)), (ArrayList) hashMap4.get(m19516K2.getString(0))));
                        }
                        workDatabase_Impl.m10827q();
                        m19516K2.close();
                        m2161c2.m2167i();
                        workDatabase_Impl.m10821k();
                        return c0385a2.m929d(arrayList2);
                    } catch (Throwable th2) {
                        m19516K2.close();
                        m2161c2.m2167i();
                        throw th2;
                    }
                } finally {
                }
            default:
                return Boolean.valueOf(AbstractC5444k.m9023c((String) obj, str));
        }
    }
}
