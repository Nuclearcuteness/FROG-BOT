package p047F3;

import android.database.sqlite.SQLiteException;
import android.util.Log;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p008B.AbstractC0203L;
import p025C7.C0471c;
import p034D7.RunnableC0642c;
import p050F6.AbstractC1125G;
import p090K3.C1985b;
import p090K3.C1992i;
import p195W6.AbstractC5444k;
import p247c4.C6494c;
import p376r.C10738f;

/* renamed from: F3.l */
/* loaded from: classes.dex */
public final class C1073l {

    /* renamed from: n */
    public static final String[] f3786n = {"UPDATE", "DELETE", "INSERT"};

    /* renamed from: a */
    public final WorkDatabase_Impl f3787a;

    /* renamed from: b */
    public final HashMap f3788b;

    /* renamed from: c */
    public final HashMap f3789c;

    /* renamed from: d */
    public final LinkedHashMap f3790d;

    /* renamed from: e */
    public final String[] f3791e;

    /* renamed from: f */
    public final AtomicBoolean f3792f = new AtomicBoolean(false);

    /* renamed from: g */
    public volatile boolean f3793g;

    /* renamed from: h */
    public volatile C1992i f3794h;

    /* renamed from: i */
    public final C0471c f3795i;

    /* renamed from: j */
    public final C10738f f3796j;

    /* renamed from: k */
    public final Object f3797k;

    /* renamed from: l */
    public final Object f3798l;

    /* renamed from: m */
    public final RunnableC0642c f3799m;

    public C1073l(WorkDatabase_Impl workDatabase_Impl, HashMap hashMap, HashMap hashMap2, String... strArr) {
        String str;
        this.f3787a = workDatabase_Impl;
        this.f3788b = hashMap;
        this.f3789c = hashMap2;
        this.f3795i = new C0471c(strArr.length);
        AbstractC5444k.m9027g(Collections.newSetFromMap(new IdentityHashMap()), "newSetFromMap(IdentityHashMap())");
        this.f3796j = new C10738f();
        this.f3797k = new Object();
        this.f3798l = new Object();
        this.f3790d = new LinkedHashMap();
        int length = strArr.length;
        String[] strArr2 = new String[length];
        for (int i8 = 0; i8 < length; i8++) {
            String str2 = strArr[i8];
            Locale locale = Locale.US;
            String m516q = AbstractC0203L.m516q(locale, "US", str2, locale, "this as java.lang.String).toLowerCase(locale)");
            this.f3790d.put(m516q, Integer.valueOf(i8));
            String str3 = (String) this.f3788b.get(strArr[i8]);
            if (str3 != null) {
                str = str3.toLowerCase(locale);
                AbstractC5444k.m9027g(str, "this as java.lang.String).toLowerCase(locale)");
            } else {
                str = null;
            }
            if (str != null) {
                m516q = str;
            }
            strArr2[i8] = m516q;
        }
        this.f3791e = strArr2;
        for (Map.Entry entry : this.f3788b.entrySet()) {
            String str4 = (String) entry.getValue();
            Locale locale2 = Locale.US;
            String m516q2 = AbstractC0203L.m516q(locale2, "US", str4, locale2, "this as java.lang.String).toLowerCase(locale)");
            if (this.f3790d.containsKey(m516q2)) {
                String lowerCase = ((String) entry.getKey()).toLowerCase(locale2);
                AbstractC5444k.m9027g(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                LinkedHashMap linkedHashMap = this.f3790d;
                linkedHashMap.put(lowerCase, AbstractC1125G.m2222a0(m516q2, linkedHashMap));
            }
        }
        this.f3799m = new RunnableC0642c(1, this);
    }

    /* renamed from: a */
    public final boolean m2150a() {
        C1985b c1985b = this.f3787a.f25398a;
        if (!(c1985b != null && c1985b.f7173m.isOpen())) {
            return false;
        }
        if (!this.f3793g) {
            this.f3787a.m10818h().getWritableDatabase();
        }
        if (this.f3793g) {
            return true;
        }
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    /* renamed from: b */
    public final void m2151b(C6494c c6494c) {
        C1072k c1072k;
        WorkDatabase_Impl workDatabase_Impl;
        C1985b c1985b;
        synchronized (this.f3796j) {
            c1072k = (C1072k) this.f3796j.mo17207b(c6494c);
        }
        if (c1072k != null) {
            C0471c c0471c = this.f3795i;
            int[] iArr = c1072k.f3783b;
            if (c0471c.m1188j(Arrays.copyOf(iArr, iArr.length)) && (c1985b = (workDatabase_Impl = this.f3787a).f25398a) != null && c1985b.f7173m.isOpen()) {
                m2153d(workDatabase_Impl.m10818h().getWritableDatabase());
            }
        }
    }

    /* renamed from: c */
    public final void m2152c(C1985b c1985b, int i8) {
        c1985b.m4143l("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i8 + ", 0)");
        String str = this.f3791e[i8];
        String[] strArr = f3786n;
        for (int i9 = 0; i9 < 3; i9++) {
            String str2 = strArr[i9];
            String str3 = "CREATE TEMP TRIGGER IF NOT EXISTS " + AbstractC1071j.m2148a(str, str2) + " AFTER " + str2 + " ON `" + str + "` BEGIN UPDATE room_table_modification_log SET invalidated = 1 WHERE table_id = " + i8 + " AND invalidated = 0; END";
            AbstractC5444k.m9027g(str3, "StringBuilder().apply(builderAction).toString()");
            c1985b.m4143l(str3);
        }
    }

    /* renamed from: d */
    public final void m2153d(C1985b c1985b) {
        AbstractC5444k.m9028h(c1985b, "database");
        if (c1985b.m4145q()) {
            return;
        }
        try {
            ReentrantReadWriteLock.ReadLock readLock = this.f3787a.f25406i.readLock();
            AbstractC5444k.m9027g(readLock, "readWriteLock.readLock()");
            readLock.lock();
            try {
                synchronized (this.f3797k) {
                    int[] m1184f = this.f3795i.m1184f();
                    if (m1184f != null) {
                        if (c1985b.m4146t()) {
                            c1985b.m4140c();
                        } else {
                            c1985b.m4139b();
                        }
                        try {
                            int length = m1184f.length;
                            int i8 = 0;
                            int i9 = 0;
                            while (i8 < length) {
                                int i10 = m1184f[i8];
                                int i11 = i9 + 1;
                                if (i10 == 1) {
                                    m2152c(c1985b, i9);
                                } else if (i10 == 2) {
                                    String str = this.f3791e[i9];
                                    String[] strArr = f3786n;
                                    for (int i12 = 0; i12 < 3; i12++) {
                                        String str2 = "DROP TRIGGER IF EXISTS " + AbstractC1071j.m2148a(str, strArr[i12]);
                                        AbstractC5444k.m9027g(str2, "StringBuilder().apply(builderAction).toString()");
                                        c1985b.m4143l(str2);
                                    }
                                }
                                i8++;
                                i9 = i11;
                            }
                            c1985b.m4138A();
                            c1985b.m4142i();
                        } catch (Throwable th) {
                            c1985b.m4142i();
                            throw th;
                        }
                    }
                }
            } finally {
                readLock.unlock();
            }
        } catch (SQLiteException e3) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e3);
        } catch (IllegalStateException e8) {
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e8);
        }
    }
}
