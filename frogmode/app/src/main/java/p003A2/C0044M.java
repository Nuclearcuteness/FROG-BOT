package p003A2;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.os.Handler;
import android.util.Base64;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import p014B5.AbstractC0362a;
import p029D2.C0572m;
import p029D2.C0576q;
import p029D2.InterfaceC0577r;
import p055G2.RunnableC1237v;
import p133P4.RunnableC3522m;
import p134P5.C3540c;
import p166T3.EnumC4510k;
import p166T3.RunnableC4514o;
import p172U1.C4708q0;
import p172U1.InterfaceC4680c0;
import p186V6.InterfaceC5040a;
import p199X1.AbstractC5617G;
import p199X1.InterfaceC5627j;
import p199X1.InterfaceC5634q;
import p248c5.AbstractC6537b;
import p270f2.RunnableC7125f0;
import p287h1.C7534h;
import p287h1.C7539m;
import p287h1.InterfaceC7535i;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8316O;
import p301i6.C8354n0;
import p339m6.C10173M;
import p339m6.InterfaceC10195t;
import p339m6.InterfaceFutureC10167G;
import p347n5.C10296b;
import p373q5.C10711h;
import p373q5.C10712i;
import p373q5.C10714k;
import p396t3.C11008B0;
import p396t3.C11028L0;
import p396t3.C11049W0;
import p396t3.C11094m1;
import p396t3.C11112s1;
import p396t3.C11114t0;
import p396t3.C11117u0;
import p396t3.C11124w1;
import p396t3.InterfaceC11026K0;
import p396t3.InterfaceC11076g1;
import p405u5.C11314a;
import p405u5.C11315b;
import p405u5.C11317d;
import p405u5.C11318e;
import p405u5.C11319f;
import p405u5.C11320g;
import p405u5.EnumC11316c;
import p411v3.C11478N;
import p411v3.C11480P;
import p411v3.C11507i0;
import p411v3.C11512l;
import p411v3.InterfaceC11505h0;
import p419w3.InterfaceC11726A;
import p421w5.C11832a;
import p438y5.C12264a;
import p438y5.C12265b;
import p438y5.C12270g;
import p438y5.InterfaceC12268e;
import p447z5.InterfaceC12464b;

/* renamed from: A2.M */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0044M implements InterfaceC5627j, InterfaceC0577r, InterfaceC7535i, InterfaceC11726A, InterfaceC5634q, InterfaceC11026K0, InterfaceC10195t, InterfaceC12464b, InterfaceC12268e {

    /* renamed from: m */
    public final /* synthetic */ int f95m;

    /* renamed from: n */
    public final /* synthetic */ Object f96n;

    /* renamed from: o */
    public final /* synthetic */ Object f97o;

    /* renamed from: p */
    public final /* synthetic */ Object f98p;

    public /* synthetic */ C0044M(Object obj, Object obj2, Object obj3, int i8) {
        this.f95m = i8;
        this.f96n = obj;
        this.f97o = obj2;
        this.f98p = obj3;
    }

    @Override // p396t3.InterfaceC11026K0
    /* renamed from: a */
    public void mo88a(C11114t0 c11114t0) {
        C11028L0 c11028l0 = (C11028L0) this.f96n;
        Bundle bundle = (Bundle) this.f98p;
        if (bundle == null) {
            c11028l0.getClass();
            bundle = Bundle.EMPTY;
        }
        c11028l0.f46873h.m18006o(c11114t0, (C11112s1) this.f97o, bundle);
    }

    @Override // p199X1.InterfaceC5627j
    public void accept(Object obj) {
        ((InterfaceC0048Q) obj).mo128E(((C0047P) this.f96n).f105n, (C0039H) this.f97o, (C0034D) this.f98p);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007c A[SYNTHETIC] */
    @Override // p438y5.InterfaceC12268e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object apply(Object obj) {
        long insert;
        Cursor cursor;
        EnumC11316c enumC11316c;
        EnumC11316c enumC11316c2;
        int i8 = 5;
        int i9 = 4;
        int i10 = 3;
        EnumC11316c enumC11316c3 = EnumC11316c.f48042p;
        int i11 = 2;
        Object obj2 = this.f98p;
        int i12 = 0;
        Object obj3 = this.f97o;
        Object obj4 = this.f96n;
        int i13 = 1;
        switch (this.f95m) {
            case 10:
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                C12270g c12270g = (C12270g) obj4;
                long simpleQueryForLong = c12270g.m19488b().compileStatement("PRAGMA page_size").simpleQueryForLong() * c12270g.m19488b().compileStatement("PRAGMA page_count").simpleQueryForLong();
                C12264a c12264a = c12270g.f51844p;
                long j8 = c12264a.f51830a;
                C10711h c10711h = (C10711h) obj3;
                String str = c10711h.f45621a;
                if (simpleQueryForLong >= j8) {
                    c12270g.m19490i(1L, enumC11316c3, str);
                    return -1L;
                }
                C10712i c10712i = (C10712i) obj2;
                Long m19485c = C12270g.m19485c(sQLiteDatabase, c10712i);
                if (m19485c != null) {
                    insert = m19485c.longValue();
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("backend_name", c10712i.f45627a);
                    contentValues.put("priority", Integer.valueOf(AbstractC0362a.m865a(c10712i.f45629c)));
                    contentValues.put("next_request_ms", (Integer) 0);
                    byte[] bArr = c10712i.f45628b;
                    if (bArr != null) {
                        contentValues.put("extras", Base64.encodeToString(bArr, 0));
                    }
                    insert = sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                C10714k c10714k = c10711h.f45623c;
                byte[] bArr2 = c10714k.f45636b;
                int length = bArr2.length;
                int i14 = c12264a.f51834e;
                boolean z8 = length <= i14;
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("context_id", Long.valueOf(insert));
                contentValues2.put("transport_name", str);
                contentValues2.put("timestamp_ms", Long.valueOf(c10711h.f45624d));
                contentValues2.put("uptime_ms", Long.valueOf(c10711h.f45625e));
                contentValues2.put("payload_encoding", c10714k.f45635a.f43956a);
                contentValues2.put("code", c10711h.f45622b);
                contentValues2.put("num_attempts", (Integer) 0);
                contentValues2.put("inline", Boolean.valueOf(z8));
                contentValues2.put("payload", z8 ? bArr2 : new byte[0]);
                long insert2 = sQLiteDatabase.insert("events", null, contentValues2);
                if (!z8) {
                    int ceil = (int) Math.ceil(bArr2.length / i14);
                    for (int i15 = 1; i15 <= ceil; i15++) {
                        byte[] copyOfRange = Arrays.copyOfRange(bArr2, (i15 - 1) * i14, Math.min(i15 * i14, bArr2.length));
                        ContentValues contentValues3 = new ContentValues();
                        contentValues3.put("event_id", Long.valueOf(insert2));
                        contentValues3.put("sequence_num", Integer.valueOf(i15));
                        contentValues3.put("bytes", copyOfRange);
                        sQLiteDatabase.insert("event_payloads", null, contentValues3);
                    }
                }
                for (Map.Entry entry : Collections.unmodifiableMap(c10711h.f45626f).entrySet()) {
                    ContentValues contentValues4 = new ContentValues();
                    contentValues4.put("event_id", Long.valueOf(insert2));
                    contentValues4.put("name", (String) entry.getKey());
                    contentValues4.put("value", (String) entry.getValue());
                    sQLiteDatabase.insert("event_metadata", null, contentValues4);
                }
                return Long.valueOf(insert2);
            case 11:
                Cursor cursor2 = (Cursor) obj;
                C12270g c12270g2 = (C12270g) obj4;
                c12270g2.getClass();
                while (cursor2.moveToNext()) {
                    long j9 = cursor2.getLong(0);
                    boolean z9 = cursor2.getInt(7) != 0;
                    C3540c c3540c = new C3540c();
                    c3540c.f12847q = new HashMap();
                    String string = cursor2.getString(i13);
                    if (string == null) {
                        throw new NullPointerException("Null transportName");
                    }
                    c3540c.f12845o = string;
                    c3540c.f12844n = Long.valueOf(cursor2.getLong(i11));
                    c3540c.f12846p = Long.valueOf(cursor2.getLong(3));
                    if (z9) {
                        String string2 = cursor2.getString(4);
                        c3540c.f12843m = new C10714k(string2 == null ? C12270g.f51840r : new C10296b(string2), cursor2.getBlob(5));
                    } else {
                        String string3 = cursor2.getString(4);
                        C10296b c10296b = string3 == null ? C12270g.f51840r : new C10296b(string3);
                        Cursor query = c12270g2.m19488b().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j9)}, null, null, "sequence_num");
                        try {
                            ArrayList arrayList = new ArrayList();
                            int i16 = 0;
                            while (query.moveToNext()) {
                                byte[] blob = query.getBlob(0);
                                arrayList.add(blob);
                                i16 += blob.length;
                            }
                            byte[] bArr3 = new byte[i16];
                            int i17 = 0;
                            int i18 = 0;
                            while (i17 < arrayList.size()) {
                                byte[] bArr4 = (byte[]) arrayList.get(i17);
                                cursor = query;
                                try {
                                    ArrayList arrayList2 = arrayList;
                                    System.arraycopy(bArr4, 0, bArr3, i18, bArr4.length);
                                    i18 += bArr4.length;
                                    i17++;
                                    query = cursor;
                                    arrayList = arrayList2;
                                } catch (Throwable th) {
                                    th = th;
                                    cursor.close();
                                    throw th;
                                }
                            }
                            query.close();
                            c3540c.f12843m = new C10714k(c10296b, bArr3);
                        } catch (Throwable th2) {
                            th = th2;
                            cursor = query;
                        }
                    }
                    if (!cursor2.isNull(6)) {
                        c3540c.f12848r = Integer.valueOf(cursor2.getInt(6));
                    }
                    ((ArrayList) obj3).add(new C12265b(j9, (C10712i) obj2, c3540c.m6524d()));
                    i11 = 2;
                    i13 = 1;
                }
                return null;
            default:
                Cursor cursor3 = (Cursor) obj;
                C12270g c12270g3 = (C12270g) obj4;
                c12270g3.getClass();
                while (true) {
                    HashMap hashMap = (HashMap) obj3;
                    if (cursor3.moveToNext()) {
                        String string4 = cursor3.getString(i12);
                        int i19 = cursor3.getInt(1);
                        EnumC11316c enumC11316c4 = EnumC11316c.f48040n;
                        if (i19 != 0) {
                            if (i19 == 1) {
                                enumC11316c4 = EnumC11316c.f48041o;
                            } else if (i19 == 2) {
                                enumC11316c = enumC11316c3;
                                enumC11316c2 = enumC11316c;
                                long j10 = cursor3.getLong(2);
                                if (hashMap.containsKey(string4)) {
                                    hashMap.put(string4, new ArrayList());
                                }
                                ((List) hashMap.get(string4)).add(new C11317d(j10, enumC11316c));
                                enumC11316c3 = enumC11316c2;
                                i8 = 5;
                                i9 = 4;
                                i10 = 3;
                                i12 = 0;
                            } else if (i19 == i10) {
                                enumC11316c4 = EnumC11316c.f48043q;
                            } else if (i19 == i9) {
                                enumC11316c4 = EnumC11316c.f48044r;
                            } else if (i19 == i8) {
                                enumC11316c4 = EnumC11316c.f48045s;
                            } else if (i19 == 6) {
                                enumC11316c4 = EnumC11316c.f48046t;
                            } else {
                                AbstractC6537b.m11520y("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i19));
                            }
                        }
                        enumC11316c2 = enumC11316c3;
                        enumC11316c = enumC11316c4;
                        long j102 = cursor3.getLong(2);
                        if (hashMap.containsKey(string4)) {
                        }
                        ((List) hashMap.get(string4)).add(new C11317d(j102, enumC11316c));
                        enumC11316c3 = enumC11316c2;
                        i8 = 5;
                        i9 = 4;
                        i10 = 3;
                        i12 = 0;
                    } else {
                        Iterator it = hashMap.entrySet().iterator();
                        while (true) {
                            C0064d0 c0064d0 = (C0064d0) obj2;
                            if (!it.hasNext()) {
                                long m5259D = c12270g3.f51842n.m5259D();
                                SQLiteDatabase m19488b = c12270g3.m19488b();
                                m19488b.beginTransaction();
                                try {
                                    Cursor rawQuery = m19488b.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]);
                                    try {
                                        rawQuery.moveToNext();
                                        C11320g c11320g = new C11320g(rawQuery.getLong(0), m5259D);
                                        rawQuery.close();
                                        m19488b.setTransactionSuccessful();
                                        m19488b.endTransaction();
                                        c0064d0.f163n = c11320g;
                                        c0064d0.f165p = new C11315b(new C11319f(c12270g3.m19488b().compileStatement("PRAGMA page_size").simpleQueryForLong() * c12270g3.m19488b().compileStatement("PRAGMA page_count").simpleQueryForLong(), C12264a.f51829f.f51830a));
                                        c0064d0.f166q = (String) c12270g3.f51845q.get();
                                        return new C11314a((C11320g) c0064d0.f163n, Collections.unmodifiableList((ArrayList) c0064d0.f164o), (C11315b) c0064d0.f165p, (String) c0064d0.f166q);
                                    } catch (Throwable th3) {
                                        rawQuery.close();
                                        throw th3;
                                    }
                                } catch (Throwable th4) {
                                    m19488b.endTransaction();
                                    throw th4;
                                }
                            }
                            Map.Entry entry2 = (Map.Entry) it.next();
                            int i20 = C11318e.f48051c;
                            new ArrayList();
                            ((ArrayList) c0064d0.f164o).add(new C11318e((String) entry2.getKey(), Collections.unmodifiableList((List) entry2.getValue())));
                        }
                    }
                }
        }
    }

    @Override // p447z5.InterfaceC12464b
    /* renamed from: b */
    public Object mo89b() {
        C11832a c11832a = (C11832a) this.f96n;
        C12270g c12270g = (C12270g) c11832a.f50108d;
        c12270g.getClass();
        C10712i c10712i = (C10712i) this.f97o;
        C10711h c10711h = (C10711h) this.f98p;
        Log.d("TransportRuntime.".concat("SQLiteEventStore"), "Storing event with priority=" + c10712i.f45629c + ", name=" + c10711h.f45621a + " for destination " + c10712i.f45627a);
        ((Long) c12270g.m19489e(new C0044M(c12270g, c10711h, c10712i, 10))).getClass();
        c11832a.f50105a.m19069a(c10712i, 1, false);
        return null;
    }

    @Override // p199X1.InterfaceC5634q
    /* renamed from: c */
    public void mo87c(Object obj) {
        switch (this.f95m) {
            case 4:
                ((InterfaceC4680c0) obj).mo6191C(((Integer) this.f98p).intValue(), ((C11094m1) ((C3540c) this.f96n).f12843m).f47207c.f47341a, ((C11094m1) ((C3540c) this.f97o).f12843m).f47207c.f47341a);
                break;
            default:
                C11512l c11512l = ((C11507i0) this.f96n).f48942v;
                c11512l.getClass();
                ((InterfaceC11505h0) obj).mo5931c(c11512l, (C11480P) this.f97o, (C11478N) this.f98p);
                break;
        }
    }

    @Override // p029D2.InterfaceC0577r
    /* renamed from: d */
    public C8354n0 mo90d(int i8, C4708q0 c4708q0, int[] iArr) {
        C8316O c8316o = AbstractC8318Q.f35904n;
        AbstractC8367u.m13979g(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i9 = 0;
        int i10 = 0;
        while (i9 < c4708q0.f18449a) {
            int i11 = iArr[i9];
            String str = (String) this.f97o;
            String str2 = (String) this.f98p;
            int i12 = i8;
            C4708q0 c4708q02 = c4708q0;
            C0576q c0576q = new C0576q(i12, c4708q02, i9, (C0572m) this.f96n, i11, str, str2);
            int i13 = i10 + 1;
            int m13903g = AbstractC8312K.m13903g(objArr.length, i13);
            if (m13903g > objArr.length) {
                objArr = Arrays.copyOf(objArr, m13903g);
            }
            objArr[i10] = c0576q;
            i9++;
            i10 = i13;
            i8 = i12;
            c4708q0 = c4708q02;
        }
        return AbstractC8318Q.m13920n(i10, objArr);
    }

    @Override // p287h1.InterfaceC7535i
    /* renamed from: h */
    public Object mo91h(C7534h c7534h) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        RunnableC4514o runnableC4514o = new RunnableC4514o(atomicBoolean, 0);
        EnumC4510k enumC4510k = EnumC4510k.f17455m;
        C7539m c7539m = c7534h.f31022c;
        if (c7539m != null) {
            c7539m.mo11832c(runnableC4514o, enumC4510k);
        }
        ((Executor) this.f96n).execute(new RunnableC1237v(atomicBoolean, c7534h, (InterfaceC5040a) this.f98p, 6));
        return (String) this.f97o;
    }

    @Override // p339m6.InterfaceC10195t, p438y5.InterfaceC12268e
    public InterfaceFutureC10167G apply(Object obj) {
        int i8 = 9;
        Object obj2 = this.f97o;
        Object obj3 = this.f98p;
        Object obj4 = this.f96n;
        switch (this.f95m) {
            case 6:
                C11008B0 c11008b0 = (C11008B0) obj4;
                Handler handler = c11008b0.f46799l;
                C11114t0 c11114t0 = (C11114t0) obj2;
                RunnableC7125f0 runnableC7125f0 = new RunnableC7125f0(c11008b0, c11114t0, new RunnableC1237v(c11008b0, (C11049W0) obj3, (C11117u0) obj, 16));
                C11124w1 c11124w1 = new C11124w1(0);
                String str = AbstractC5617G.f22445a;
                C10173M m16274r = C10173M.m16274r();
                AbstractC5617G.m9285b0(handler, new RunnableC1237v(m16274r, runnableC7125f0, c11124w1, i8));
                return m16274r;
            default:
                List list = (List) obj;
                C11008B0 c11008b02 = (C11008B0) obj4;
                Handler handler2 = c11008b02.f46799l;
                C11114t0 c11114t02 = (C11114t0) obj2;
                RunnableC7125f0 runnableC7125f02 = new RunnableC7125f0(c11008b02, c11114t02, new RunnableC3522m(c11008b02, (InterfaceC11076g1) obj3, c11114t02, list, 10));
                C11124w1 c11124w12 = new C11124w1(0);
                String str2 = AbstractC5617G.f22445a;
                C10173M m16274r2 = C10173M.m16274r();
                AbstractC5617G.m9285b0(handler2, new RunnableC1237v(m16274r2, runnableC7125f02, c11124w12, i8));
                return m16274r2;
        }
    }
}
