package p438y5;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import p014B5.AbstractC0362a;
import p101L5.C2967i;
import p304j$.util.Objects;
import p347n5.C10296b;
import p373q5.C10712i;
import p390s5.InterfaceC10889a;
import p396t3.C11035P;
import p405u5.EnumC11316c;
import p447z5.C12463a;
import p447z5.InterfaceC12464b;
import p447z5.InterfaceC12465c;

/* renamed from: y5.g */
/* loaded from: classes3.dex */
public final class C12270g implements InterfaceC12267d, InterfaceC12465c, InterfaceC12266c, AutoCloseable {

    /* renamed from: r */
    public static final C10296b f51840r = new C10296b("proto");

    /* renamed from: m */
    public final C12272i f51841m;

    /* renamed from: n */
    public final C2967i f51842n;

    /* renamed from: o */
    public final C2967i f51843o;

    /* renamed from: p */
    public final C12264a f51844p;

    /* renamed from: q */
    public final InterfaceC10889a f51845q;

    public C12270g(C2967i c2967i, C2967i c2967i2, C12264a c12264a, C12272i c12272i, InterfaceC10889a interfaceC10889a) {
        this.f51841m = c12272i;
        this.f51842n = c2967i;
        this.f51843o = c2967i2;
        this.f51844p = c12264a;
        this.f51845q = interfaceC10889a;
    }

    /* renamed from: c */
    public static Long m19485c(SQLiteDatabase sQLiteDatabase, C10712i c10712i) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(c10712i.f45627a, String.valueOf(AbstractC0362a.m865a(c10712i.f45629c))));
        byte[] bArr = c10712i.f45628b;
        if (bArr != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(bArr, 0));
        } else {
            sb.append(" and extras is null");
        }
        Cursor query = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null);
        try {
            return !query.moveToNext() ? null : Long.valueOf(query.getLong(0));
        } finally {
            query.close();
        }
    }

    /* renamed from: m */
    public static String m19486m(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((C12265b) it.next()).f51835a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    /* renamed from: q */
    public static Object m19487q(Cursor cursor, InterfaceC12268e interfaceC12268e) {
        try {
            return interfaceC12268e.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    /* renamed from: b */
    public final SQLiteDatabase m19488b() {
        C12272i c12272i = this.f51841m;
        Objects.requireNonNull(c12272i);
        C2967i c2967i = this.f51843o;
        long m5259D = c2967i.m5259D();
        while (true) {
            try {
                return c12272i.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e3) {
                if (c2967i.m5259D() >= this.f51844p.f51832c + m5259D) {
                    throw new C12463a("Timed out while trying to open db.", e3);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f51841m.close();
    }

    /* renamed from: e */
    public final Object m19489e(InterfaceC12268e interfaceC12268e) {
        SQLiteDatabase m19488b = m19488b();
        m19488b.beginTransaction();
        try {
            Object apply = interfaceC12268e.apply(m19488b);
            m19488b.setTransactionSuccessful();
            return apply;
        } finally {
            m19488b.endTransaction();
        }
    }

    /* renamed from: i */
    public final void m19490i(long j8, EnumC11316c enumC11316c, String str) {
        m19489e(new C11035P(j8, str, enumC11316c));
    }

    /* renamed from: l */
    public final Object m19491l(InterfaceC12464b interfaceC12464b) {
        SQLiteDatabase m19488b = m19488b();
        C2967i c2967i = this.f51843o;
        long m5259D = c2967i.m5259D();
        while (true) {
            try {
                m19488b.beginTransaction();
                try {
                    Object mo89b = interfaceC12464b.mo89b();
                    m19488b.setTransactionSuccessful();
                    return mo89b;
                } finally {
                    m19488b.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e3) {
                if (c2967i.m5259D() >= this.f51844p.f51832c + m5259D) {
                    throw new C12463a("Timed out while trying to acquire the lock.", e3);
                }
                SystemClock.sleep(50L);
            }
        }
    }
}
