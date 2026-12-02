package p247c4;

import android.database.Cursor;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.Callable;
import p047F3.C1079r;
import p081J3.InterfaceC1906e;
import p129P.AbstractC3488b;
import p166T3.C4503d;
import p166T3.C4508i;
import p166T3.EnumC4493I;
import p213Y6.AbstractC5779a;
import p256d4.C6841h;
import p442z0.AbstractC12295c;

/* renamed from: c4.g */
/* loaded from: classes3.dex */
public final class CallableC6498g implements Callable {

    /* renamed from: a */
    public final /* synthetic */ int f26229a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC1906e f26230b;

    /* renamed from: c */
    public final /* synthetic */ Object f26231c;

    public /* synthetic */ CallableC6498g(Object obj, InterfaceC1906e interfaceC1906e, int i8) {
        this.f26229a = i8;
        this.f26231c = obj;
        this.f26230b = interfaceC1906e;
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        long j8;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        C6841h c6841h;
        int i24;
        int i25;
        boolean z8;
        int i26;
        int i27;
        boolean z9;
        int i28;
        int i29;
        boolean z10;
        int i30;
        int i31;
        boolean z11;
        int i32;
        int i33;
        long j9;
        int i34;
        switch (this.f26229a) {
            case 0:
                C6499h c6499h = (C6499h) this.f26231c;
                Cursor m19516K = AbstractC12295c.m19516K(c6499h.f26232a, (C6496e) this.f26230b, true);
                try {
                    int m9603w = AbstractC5779a.m9603w(m19516K, "id");
                    int m9603w2 = AbstractC5779a.m9603w(m19516K, "state");
                    int m9603w3 = AbstractC5779a.m9603w(m19516K, "output");
                    int m9603w4 = AbstractC5779a.m9603w(m19516K, "initial_delay");
                    int m9603w5 = AbstractC5779a.m9603w(m19516K, "interval_duration");
                    int m9603w6 = AbstractC5779a.m9603w(m19516K, "flex_duration");
                    int m9603w7 = AbstractC5779a.m9603w(m19516K, "run_attempt_count");
                    int m9603w8 = AbstractC5779a.m9603w(m19516K, "backoff_policy");
                    int m9603w9 = AbstractC5779a.m9603w(m19516K, "backoff_delay_duration");
                    int m9603w10 = AbstractC5779a.m9603w(m19516K, "last_enqueue_time");
                    int m9603w11 = AbstractC5779a.m9603w(m19516K, "period_count");
                    int m9603w12 = AbstractC5779a.m9603w(m19516K, "generation");
                    int m9603w13 = AbstractC5779a.m9603w(m19516K, "next_schedule_time_override");
                    int m9603w14 = AbstractC5779a.m9603w(m19516K, "stop_reason");
                    int m9603w15 = AbstractC5779a.m9603w(m19516K, "required_network_type");
                    int m9603w16 = AbstractC5779a.m9603w(m19516K, "required_network_request");
                    int m9603w17 = AbstractC5779a.m9603w(m19516K, "requires_charging");
                    int m9603w18 = AbstractC5779a.m9603w(m19516K, "requires_device_idle");
                    int m9603w19 = AbstractC5779a.m9603w(m19516K, "requires_battery_not_low");
                    int m9603w20 = AbstractC5779a.m9603w(m19516K, "requires_storage_not_low");
                    int m9603w21 = AbstractC5779a.m9603w(m19516K, "trigger_content_update_delay");
                    int m9603w22 = AbstractC5779a.m9603w(m19516K, "trigger_max_content_delay");
                    int m9603w23 = AbstractC5779a.m9603w(m19516K, "content_uri_triggers");
                    HashMap hashMap = new HashMap();
                    int i35 = m9603w13;
                    HashMap hashMap2 = new HashMap();
                    while (m19516K.moveToNext()) {
                        int i36 = m9603w12;
                        String string = m19516K.getString(m9603w);
                        if (hashMap.containsKey(string)) {
                            i34 = m9603w11;
                        } else {
                            i34 = m9603w11;
                            hashMap.put(string, new ArrayList());
                        }
                        String string2 = m19516K.getString(m9603w);
                        if (!hashMap2.containsKey(string2)) {
                            hashMap2.put(string2, new ArrayList());
                        }
                        m9603w12 = i36;
                        m9603w11 = i34;
                    }
                    int i37 = m9603w11;
                    int i38 = m9603w12;
                    int i39 = -1;
                    m19516K.moveToPosition(-1);
                    c6499h.m11349b(hashMap);
                    c6499h.m11348a(hashMap2);
                    ArrayList arrayList = new ArrayList(m19516K.getCount());
                    while (m19516K.moveToNext()) {
                        String string3 = m9603w == i39 ? null : m19516K.getString(m9603w);
                        EnumC4493I m6373N = m9603w2 == i39 ? null : AbstractC3488b.m6373N(m19516K.getInt(m9603w2));
                        C4508i m7559a = m9603w3 == i39 ? null : C4508i.m7559a(m19516K.getBlob(m9603w3));
                        long j10 = m9603w4 == i39 ? 0L : m19516K.getLong(m9603w4);
                        long j11 = m9603w5 == i39 ? 0L : m19516K.getLong(m9603w5);
                        long j12 = m9603w6 == i39 ? 0L : m19516K.getLong(m9603w6);
                        int i40 = m9603w7 == i39 ? 0 : m19516K.getInt(m9603w7);
                        int m6370K = m9603w8 == i39 ? 0 : AbstractC3488b.m6370K(m19516K.getInt(m9603w8));
                        long j13 = m9603w9 == i39 ? 0L : m19516K.getLong(m9603w9);
                        long j14 = m9603w10 == i39 ? 0L : m19516K.getLong(m9603w10);
                        int i41 = i37;
                        if (i41 == i39) {
                            int i42 = i38;
                            i9 = m9603w2;
                            i10 = i42;
                            i8 = 0;
                        } else {
                            i8 = m19516K.getInt(i41);
                            int i43 = i38;
                            i9 = m9603w2;
                            i10 = i43;
                        }
                        if (i10 == i39) {
                            int i44 = i35;
                            i12 = i10;
                            i13 = i44;
                            i11 = 0;
                        } else {
                            i11 = m19516K.getInt(i10);
                            int i45 = i35;
                            i12 = i10;
                            i13 = i45;
                        }
                        if (i13 == i39) {
                            int i46 = m9603w14;
                            i14 = i13;
                            i15 = i46;
                            j8 = 0;
                        } else {
                            j8 = m19516K.getLong(i13);
                            int i47 = m9603w14;
                            i14 = i13;
                            i15 = i47;
                        }
                        if (i15 == i39) {
                            int i48 = m9603w15;
                            i17 = i15;
                            i18 = i48;
                            i16 = 0;
                        } else {
                            i16 = m19516K.getInt(i15);
                            int i49 = m9603w15;
                            i17 = i15;
                            i18 = i49;
                        }
                        if (i18 == i39) {
                            int i50 = m9603w16;
                            i19 = i18;
                            i20 = i50;
                            i21 = 0;
                        } else {
                            int m6371L = AbstractC3488b.m6371L(m19516K.getInt(i18));
                            int i51 = m9603w16;
                            i19 = i18;
                            i20 = i51;
                            i21 = m6371L;
                        }
                        if (i20 == i39) {
                            int i52 = m9603w17;
                            i22 = i20;
                            i23 = i52;
                            c6841h = null;
                        } else {
                            C6841h m6401i0 = AbstractC3488b.m6401i0(m19516K.getBlob(i20));
                            int i53 = m9603w17;
                            i22 = i20;
                            i23 = i53;
                            c6841h = m6401i0;
                        }
                        if (i23 == i39) {
                            int i54 = m9603w18;
                            i24 = i23;
                            i25 = i54;
                            z8 = false;
                        } else {
                            boolean z12 = m19516K.getInt(i23) != 0;
                            int i55 = m9603w18;
                            i24 = i23;
                            i25 = i55;
                            z8 = z12;
                        }
                        if (i25 == i39) {
                            int i56 = m9603w19;
                            i26 = i25;
                            i27 = i56;
                            z9 = false;
                        } else {
                            boolean z13 = m19516K.getInt(i25) != 0;
                            int i57 = m9603w19;
                            i26 = i25;
                            i27 = i57;
                            z9 = z13;
                        }
                        if (i27 == i39) {
                            int i58 = m9603w20;
                            i28 = i27;
                            i29 = i58;
                            z10 = false;
                        } else {
                            boolean z14 = m19516K.getInt(i27) != 0;
                            int i59 = m9603w20;
                            i28 = i27;
                            i29 = i59;
                            z10 = z14;
                        }
                        if (i29 == i39) {
                            int i60 = m9603w21;
                            i30 = i29;
                            i31 = i60;
                            z11 = false;
                        } else {
                            boolean z15 = m19516K.getInt(i29) != 0;
                            int i61 = m9603w21;
                            i30 = i29;
                            i31 = i61;
                            z11 = z15;
                        }
                        if (i31 == i39) {
                            int i62 = m9603w22;
                            i32 = i31;
                            i33 = i62;
                            j9 = 0;
                        } else {
                            long j15 = m19516K.getLong(i31);
                            int i63 = m9603w22;
                            i32 = i31;
                            i33 = i63;
                            j9 = j15;
                        }
                        int i64 = m9603w23;
                        int i65 = i33;
                        arrayList.add(new C6509r(string3, m6373N, m7559a, j10, j11, j12, new C4503d(c6841h, i21, z8, z9, z10, z11, j9, i33 != i39 ? m19516K.getLong(i33) : 0L, i64 == i39 ? null : AbstractC3488b.m6405m(m19516K.getBlob(i64))), i40, m6370K, j13, j14, i8, i11, j8, i16, (ArrayList) hashMap.get(m19516K.getString(m9603w)), (ArrayList) hashMap2.get(m19516K.getString(m9603w))));
                        m9603w23 = i64;
                        m9603w2 = i9;
                        i38 = i12;
                        i35 = i14;
                        m9603w14 = i17;
                        m9603w15 = i19;
                        m9603w16 = i22;
                        m9603w17 = i24;
                        m9603w18 = i26;
                        m9603w19 = i28;
                        m9603w20 = i30;
                        m9603w21 = i32;
                        m9603w22 = i65;
                        i37 = i41;
                        i39 = -1;
                    }
                    m19516K.close();
                    return arrayList;
                } catch (Throwable th) {
                    m19516K.close();
                    throw th;
                }
            default:
                C6516y c6516y = (C6516y) this.f26231c;
                WorkDatabase_Impl workDatabase_Impl = c6516y.f26307a;
                workDatabase_Impl.m10813c();
                try {
                    Cursor m19516K2 = AbstractC12295c.m19516K(workDatabase_Impl, (C1079r) this.f26230b, true);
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
                        c6516y.m11440b(hashMap3);
                        c6516y.m11439a(hashMap4);
                        ArrayList arrayList2 = new ArrayList(m19516K2.getCount());
                        while (m19516K2.moveToNext()) {
                            arrayList2.add(new C6509r(m19516K2.getString(0), AbstractC3488b.m6373N(m19516K2.getInt(1)), C4508i.m7559a(m19516K2.getBlob(2)), m19516K2.getLong(14), m19516K2.getLong(15), m19516K2.getLong(16), new C4503d(AbstractC3488b.m6401i0(m19516K2.getBlob(6)), AbstractC3488b.m6371L(m19516K2.getInt(5)), m19516K2.getInt(7) != 0, m19516K2.getInt(8) != 0, m19516K2.getInt(9) != 0, m19516K2.getInt(10) != 0, m19516K2.getLong(11), m19516K2.getLong(12), AbstractC3488b.m6405m(m19516K2.getBlob(13))), m19516K2.getInt(3), AbstractC3488b.m6370K(m19516K2.getInt(17)), m19516K2.getLong(18), m19516K2.getLong(19), m19516K2.getInt(20), m19516K2.getInt(4), m19516K2.getLong(21), m19516K2.getInt(22), (ArrayList) hashMap3.get(m19516K2.getString(0)), (ArrayList) hashMap4.get(m19516K2.getString(0))));
                        }
                        workDatabase_Impl.m10827q();
                        m19516K2.close();
                        return arrayList2;
                    } catch (Throwable th2) {
                        m19516K2.close();
                        throw th2;
                    }
                } finally {
                    workDatabase_Impl.m10821k();
                }
        }
    }

    public void finalize() {
        switch (this.f26229a) {
            case 1:
                ((C1079r) this.f26230b).m2167i();
                break;
            default:
                super.finalize();
                break;
        }
    }
}
