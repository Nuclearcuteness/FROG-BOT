package p236b2;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import p152R6.C3991c;
import p216Z1.AbstractC5788c;
import p216Z1.InterfaceC5786a;

/* renamed from: b2.i */
/* loaded from: classes.dex */
public final class C6323i {

    /* renamed from: c */
    public static final String[] f25542c = {"name", "length", "last_touch_timestamp"};

    /* renamed from: a */
    public final InterfaceC5786a f25543a;

    /* renamed from: b */
    public String f25544b;

    public C6323i(InterfaceC5786a interfaceC5786a) {
        this.f25543a = interfaceC5786a;
    }

    /* renamed from: a */
    public final HashMap m10888a() {
        try {
            this.f25544b.getClass();
            Cursor query = this.f25543a.getReadableDatabase().query(this.f25544b, f25542c, null, null, null, null, null);
            try {
                HashMap hashMap = new HashMap(query.getCount());
                while (query.moveToNext()) {
                    String string = query.getString(0);
                    string.getClass();
                    hashMap.put(string, new C6322h(query.getLong(1), query.getLong(2)));
                }
                query.close();
                return hashMap;
            } catch (Throwable th) {
                if (query == null) {
                    throw th;
                }
                try {
                    query.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (SQLException e3) {
            throw new C3991c(e3);
        }
    }

    /* renamed from: b */
    public final void m10889b(long j8) {
        InterfaceC5786a interfaceC5786a = this.f25543a;
        try {
            String hexString = Long.toHexString(j8);
            this.f25544b = "ExoPlayerCacheFileMetadata" + hexString;
            if (AbstractC5788c.m9610a(interfaceC5786a.getReadableDatabase(), 2, hexString) != 1) {
                SQLiteDatabase writableDatabase = interfaceC5786a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    AbstractC5788c.m9611b(writableDatabase, 2, hexString, 1);
                    writableDatabase.execSQL("DROP TABLE IF EXISTS " + this.f25544b);
                    writableDatabase.execSQL("CREATE TABLE " + this.f25544b + " (name TEXT PRIMARY KEY NOT NULL,length INTEGER NOT NULL,last_touch_timestamp INTEGER NOT NULL)");
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            }
        } catch (SQLException e3) {
            throw new C3991c(e3);
        }
    }

    /* renamed from: c */
    public final void m10890c(Set set) {
        this.f25544b.getClass();
        try {
            SQLiteDatabase writableDatabase = this.f25543a.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    writableDatabase.delete(this.f25544b, "name = ?", new String[]{(String) it.next()});
                }
                writableDatabase.setTransactionSuccessful();
                writableDatabase.endTransaction();
            } catch (Throwable th) {
                writableDatabase.endTransaction();
                throw th;
            }
        } catch (SQLException e3) {
            throw new C3991c(e3);
        }
    }

    /* renamed from: d */
    public final void m10891d(long j8, long j9, String str) {
        this.f25544b.getClass();
        try {
            SQLiteDatabase writableDatabase = this.f25543a.getWritableDatabase();
            ContentValues contentValues = new ContentValues();
            contentValues.put("name", str);
            contentValues.put("length", Long.valueOf(j8));
            contentValues.put("last_touch_timestamp", Long.valueOf(j9));
            writableDatabase.replaceOrThrow(this.f25544b, null, contentValues);
        } catch (SQLException e3) {
            throw new C3991c(e3);
        }
    }
}
