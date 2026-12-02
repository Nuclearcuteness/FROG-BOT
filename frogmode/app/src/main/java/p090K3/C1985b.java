package p090K3;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteStatement;
import java.io.Closeable;
import p017C.C0411k;
import p081J3.InterfaceC1906e;
import p195W6.AbstractC5444k;
import p247c4.C6496e;

/* renamed from: K3.b */
/* loaded from: classes.dex */
public final class C1985b implements AutoCloseable, Closeable {

    /* renamed from: n */
    public static final String[] f7171n = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};

    /* renamed from: o */
    public static final String[] f7172o = new String[0];

    /* renamed from: m */
    public final SQLiteDatabase f7173m;

    public C1985b(SQLiteDatabase sQLiteDatabase) {
        this.f7173m = sQLiteDatabase;
    }

    /* renamed from: A */
    public final void m4138A() {
        this.f7173m.setTransactionSuccessful();
    }

    /* renamed from: b */
    public final void m4139b() {
        this.f7173m.beginTransaction();
    }

    /* renamed from: c */
    public final void m4140c() {
        this.f7173m.beginTransactionNonExclusive();
    }

    @Override // java.lang.AutoCloseable, java.io.Closeable
    public final void close() {
        this.f7173m.close();
    }

    /* renamed from: e */
    public final C1992i m4141e(String str) {
        SQLiteStatement compileStatement = this.f7173m.compileStatement(str);
        AbstractC5444k.m9027g(compileStatement, "delegate.compileStatement(sql)");
        return new C1992i(compileStatement);
    }

    /* renamed from: i */
    public final void m4142i() {
        this.f7173m.endTransaction();
    }

    /* renamed from: l */
    public final void m4143l(String str) {
        AbstractC5444k.m9028h(str, "sql");
        this.f7173m.execSQL(str);
    }

    /* renamed from: m */
    public final void m4144m(Object[] objArr) {
        AbstractC5444k.m9028h(objArr, "bindArgs");
        this.f7173m.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", objArr);
    }

    /* renamed from: q */
    public final boolean m4145q() {
        return this.f7173m.inTransaction();
    }

    /* renamed from: t */
    public final boolean m4146t() {
        SQLiteDatabase sQLiteDatabase = this.f7173m;
        AbstractC5444k.m9028h(sQLiteDatabase, "sQLiteDatabase");
        return sQLiteDatabase.isWriteAheadLoggingEnabled();
    }

    /* renamed from: u */
    public final Cursor m4147u(InterfaceC1906e interfaceC1906e) {
        final C0411k c0411k = new C0411k(1, interfaceC1906e);
        Cursor rawQueryWithFactory = this.f7173m.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: K3.a
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                return (Cursor) C0411k.this.mo358l(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, interfaceC1906e.mo2164b(), f7172o, null);
        AbstractC5444k.m9027g(rawQueryWithFactory, "delegate.rawQueryWithFac…EMPTY_STRING_ARRAY, null)");
        return rawQueryWithFactory;
    }

    /* renamed from: z */
    public final Cursor m4148z(String str) {
        AbstractC5444k.m9028h(str, "query");
        return m4147u(new C6496e(str));
    }
}
