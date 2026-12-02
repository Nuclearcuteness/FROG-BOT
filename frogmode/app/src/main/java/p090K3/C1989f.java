package p090K3;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.util.Pair;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import p035E.C0698o0;
import p099L3.C2791a;
import p195W6.AbstractC5444k;
import p407v.AbstractC11375i;
import p442z0.AbstractC12295c;

/* renamed from: K3.f */
/* loaded from: classes.dex */
public final class C1989f extends SQLiteOpenHelper implements AutoCloseable {

    /* renamed from: t */
    public static final /* synthetic */ int f7179t = 0;

    /* renamed from: m */
    public final Context f7180m;

    /* renamed from: n */
    public final C1986c f7181n;

    /* renamed from: o */
    public final C0698o0 f7182o;

    /* renamed from: p */
    public final boolean f7183p;

    /* renamed from: q */
    public boolean f7184q;

    /* renamed from: r */
    public final C2791a f7185r;

    /* renamed from: s */
    public boolean f7186s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1989f(Context context, String str, final C1986c c1986c, final C0698o0 c0698o0, boolean z8) {
        super(context, str, null, c0698o0.f2457n, new DatabaseErrorHandler() { // from class: K3.d
            @Override // android.database.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                AbstractC5444k.m9028h(C0698o0.this, "$callback");
                C1986c c1986c2 = c1986c;
                int i8 = C1989f.f7179t;
                AbstractC5444k.m9027g(sQLiteDatabase, "dbObj");
                C1985b m19547x = AbstractC12295c.m19547x(c1986c2, sQLiteDatabase);
                Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + m19547x + ".path");
                SQLiteDatabase sQLiteDatabase2 = m19547x.f7173m;
                if (!sQLiteDatabase2.isOpen()) {
                    String path = sQLiteDatabase2.getPath();
                    if (path != null) {
                        C0698o0.m1558d(path);
                        return;
                    }
                    return;
                }
                List<Pair<String, String>> list = null;
                try {
                    try {
                        list = sQLiteDatabase2.getAttachedDbs();
                    } catch (SQLiteException unused) {
                    }
                    try {
                        m19547x.close();
                    } catch (IOException unused2) {
                    }
                    if (list != null) {
                        return;
                    }
                } finally {
                    if (list != null) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            Object obj = ((Pair) it.next()).second;
                            AbstractC5444k.m9027g(obj, "p.second");
                            C0698o0.m1558d((String) obj);
                        }
                    } else {
                        String path2 = sQLiteDatabase2.getPath();
                        if (path2 != null) {
                            C0698o0.m1558d(path2);
                        }
                    }
                }
            }
        });
        String str2;
        AbstractC5444k.m9028h(c0698o0, "callback");
        this.f7180m = context;
        this.f7181n = c1986c;
        this.f7182o = c0698o0;
        this.f7183p = z8;
        if (str == null) {
            str2 = UUID.randomUUID().toString();
            AbstractC5444k.m9027g(str2, "randomUUID().toString()");
        } else {
            str2 = str;
        }
        this.f7185r = new C2791a(str2, context.getCacheDir(), false);
    }

    /* renamed from: b */
    public final C1985b m4149b(boolean z8) {
        C2791a c2791a = this.f7185r;
        try {
            c2791a.m5097a((this.f7186s || getDatabaseName() == null) ? false : true);
            this.f7184q = false;
            SQLiteDatabase m4151e = m4151e(z8);
            if (!this.f7184q) {
                C1985b m19547x = AbstractC12295c.m19547x(this.f7181n, m4151e);
                c2791a.m5098b();
                return m19547x;
            }
            close();
            C1985b m4149b = m4149b(z8);
            c2791a.m5098b();
            return m4149b;
        } catch (Throwable th) {
            c2791a.m5098b();
            throw th;
        }
    }

    /* renamed from: c */
    public final SQLiteDatabase m4150c(boolean z8) {
        if (z8) {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            AbstractC5444k.m9027g(writableDatabase, "{\n                super.…eDatabase()\n            }");
            return writableDatabase;
        }
        SQLiteDatabase readableDatabase = getReadableDatabase();
        AbstractC5444k.m9027g(readableDatabase, "{\n                super.…eDatabase()\n            }");
        return readableDatabase;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final void close() {
        C2791a c2791a = this.f7185r;
        try {
            c2791a.m5097a(c2791a.f9849a);
            super.close();
            this.f7181n.f7174a = null;
            this.f7186s = false;
        } finally {
            c2791a.m5098b();
        }
    }

    /* renamed from: e */
    public final SQLiteDatabase m4151e(boolean z8) {
        File parentFile;
        String databaseName = getDatabaseName();
        boolean z9 = this.f7186s;
        Context context = this.f7180m;
        if (databaseName != null && !z9 && (parentFile = context.getDatabasePath(databaseName).getParentFile()) != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                Log.w("SupportSQLite", "Invalid database parent file, not a directory: " + parentFile);
            }
        }
        try {
            return m4150c(z8);
        } catch (Throwable unused) {
            super.close();
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused2) {
            }
            try {
                return m4150c(z8);
            } catch (Throwable th) {
                super.close();
                if (th instanceof C1988e) {
                    C1988e c1988e = th;
                    int m18602c = AbstractC11375i.m18602c(c1988e.f7177m);
                    Throwable th2 = c1988e.f7178n;
                    if (m18602c == 0 || m18602c == 1 || m18602c == 2 || m18602c == 3) {
                        throw th2;
                    }
                    if (!(th2 instanceof SQLiteException)) {
                        throw th2;
                    }
                } else {
                    if (!(th instanceof SQLiteException)) {
                        throw th;
                    }
                    if (databaseName == null || !this.f7183p) {
                        throw th;
                    }
                }
                context.deleteDatabase(databaseName);
                try {
                    return m4150c(z8);
                } catch (C1988e e3) {
                    throw e3.f7178n;
                }
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        AbstractC5444k.m9028h(sQLiteDatabase, "db");
        boolean z8 = this.f7184q;
        C0698o0 c0698o0 = this.f7182o;
        if (!z8 && c0698o0.f2457n != sQLiteDatabase.getVersion()) {
            sQLiteDatabase.setMaxSqlCacheSize(1);
        }
        try {
            AbstractC12295c.m19547x(this.f7181n, sQLiteDatabase);
            c0698o0.getClass();
        } catch (Throwable th) {
            throw new C1988e(1, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        AbstractC5444k.m9028h(sQLiteDatabase, "sqLiteDatabase");
        try {
            this.f7182o.m1565i(AbstractC12295c.m19547x(this.f7181n, sQLiteDatabase));
        } catch (Throwable th) {
            throw new C1988e(2, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i8, int i9) {
        AbstractC5444k.m9028h(sQLiteDatabase, "db");
        this.f7184q = true;
        try {
            this.f7182o.m1567k(AbstractC12295c.m19547x(this.f7181n, sQLiteDatabase), i8, i9);
        } catch (Throwable th) {
            throw new C1988e(4, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        AbstractC5444k.m9028h(sQLiteDatabase, "db");
        if (!this.f7184q) {
            try {
                this.f7182o.m1566j(AbstractC12295c.m19547x(this.f7181n, sQLiteDatabase));
            } catch (Throwable th) {
                throw new C1988e(5, th);
            }
        }
        this.f7186s = true;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i8, int i9) {
        AbstractC5444k.m9028h(sQLiteDatabase, "sqLiteDatabase");
        this.f7184q = true;
        try {
            this.f7182o.m1567k(AbstractC12295c.m19547x(this.f7181n, sQLiteDatabase), i8, i9);
        } catch (Throwable th) {
            throw new C1988e(3, th);
        }
    }
}
