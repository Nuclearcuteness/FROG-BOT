package p236b2;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.SparseArray;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.util.HashMap;
import java.util.Iterator;
import p068H7.C1497g;
import p129P.AbstractC3489c;
import p152R6.C3991c;
import p188W.AbstractC5147m;
import p199X1.AbstractC5617G;
import p216Z1.AbstractC5788c;
import p216Z1.InterfaceC5786a;

/* renamed from: b2.p */
/* loaded from: classes.dex */
public final class C6330p implements InterfaceC6331q {

    /* renamed from: e */
    public static final String[] f25569e = {"id", "key", "metadata"};

    /* renamed from: a */
    public final InterfaceC5786a f25570a;

    /* renamed from: b */
    public final SparseArray f25571b = new SparseArray();

    /* renamed from: c */
    public String f25572c;

    /* renamed from: d */
    public String f25573d;

    public C6330p(InterfaceC5786a interfaceC5786a) {
        this.f25570a = interfaceC5786a;
    }

    @Override // p236b2.InterfaceC6331q
    /* renamed from: a */
    public final void mo761a(C6329o c6329o) {
        this.f25571b.put(c6329o.f25564a, c6329o);
    }

    @Override // p236b2.InterfaceC6331q
    /* renamed from: b */
    public final boolean mo762b() {
        try {
            SQLiteDatabase readableDatabase = this.f25570a.getReadableDatabase();
            String str = this.f25572c;
            str.getClass();
            return AbstractC5788c.m9610a(readableDatabase, 1, str) != -1;
        } catch (SQLException e3) {
            throw new C3991c(e3);
        }
    }

    @Override // p236b2.InterfaceC6331q
    /* renamed from: c */
    public final void mo763c(HashMap hashMap) {
        SparseArray sparseArray = this.f25571b;
        if (sparseArray.size() == 0) {
            return;
        }
        try {
            SQLiteDatabase writableDatabase = this.f25570a.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            for (int i8 = 0; i8 < sparseArray.size(); i8++) {
                try {
                    C6329o c6329o = (C6329o) sparseArray.valueAt(i8);
                    if (c6329o == null) {
                        int keyAt = sparseArray.keyAt(i8);
                        String str = this.f25573d;
                        str.getClass();
                        writableDatabase.delete(str, "id = ?", new String[]{Integer.toString(keyAt)});
                    } else {
                        m10908i(writableDatabase, c6329o);
                    }
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            }
            writableDatabase.setTransactionSuccessful();
            sparseArray.clear();
            writableDatabase.endTransaction();
        } catch (SQLException e3) {
            throw new C3991c(e3);
        }
    }

    @Override // p236b2.InterfaceC6331q
    /* renamed from: d */
    public final void mo764d(HashMap hashMap) {
        try {
            SQLiteDatabase writableDatabase = this.f25570a.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                m10909j(writableDatabase);
                Iterator it = hashMap.values().iterator();
                while (it.hasNext()) {
                    m10908i(writableDatabase, (C6329o) it.next());
                }
                writableDatabase.setTransactionSuccessful();
                this.f25571b.clear();
                writableDatabase.endTransaction();
            } catch (Throwable th) {
                writableDatabase.endTransaction();
                throw th;
            }
        } catch (SQLException e3) {
            throw new C3991c(e3);
        }
    }

    @Override // p236b2.InterfaceC6331q
    /* renamed from: e */
    public final void mo765e(long j8) {
        String hexString = Long.toHexString(j8);
        this.f25572c = hexString;
        this.f25573d = AbstractC5147m.m8427F("ExoPlayerCacheIndex", hexString);
    }

    @Override // p236b2.InterfaceC6331q
    /* renamed from: f */
    public final void mo766f(C6329o c6329o, boolean z8) {
        SparseArray sparseArray = this.f25571b;
        int i8 = c6329o.f25564a;
        if (z8) {
            sparseArray.delete(i8);
        } else {
            sparseArray.put(i8, null);
        }
    }

    @Override // p236b2.InterfaceC6331q
    /* renamed from: g */
    public final void mo767g(HashMap hashMap, SparseArray sparseArray) {
        InterfaceC5786a interfaceC5786a = this.f25570a;
        AbstractC3489c.m6426F(this.f25571b.size() == 0);
        try {
            SQLiteDatabase readableDatabase = interfaceC5786a.getReadableDatabase();
            String str = this.f25572c;
            str.getClass();
            if (AbstractC5788c.m9610a(readableDatabase, 1, str) != 1) {
                SQLiteDatabase writableDatabase = interfaceC5786a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    m10909j(writableDatabase);
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            }
            SQLiteDatabase readableDatabase2 = interfaceC5786a.getReadableDatabase();
            String str2 = this.f25573d;
            str2.getClass();
            Cursor query = readableDatabase2.query(str2, f25569e, null, null, null, null, null);
            while (query.moveToNext()) {
                try {
                    int i8 = query.getInt(0);
                    String string = query.getString(1);
                    string.getClass();
                    hashMap.put(string, new C6329o(i8, string, C1497g.m3215a(new DataInputStream(new ByteArrayInputStream(query.getBlob(2))))));
                    sparseArray.put(i8, string);
                } finally {
                }
            }
            query.close();
        } catch (SQLiteException e3) {
            hashMap.clear();
            sparseArray.clear();
            throw new C3991c(e3);
        }
    }

    @Override // p236b2.InterfaceC6331q
    /* renamed from: h */
    public final void mo768h() {
        InterfaceC5786a interfaceC5786a = this.f25570a;
        String str = this.f25572c;
        str.getClass();
        try {
            String concat = "ExoPlayerCacheIndex".concat(str);
            SQLiteDatabase writableDatabase = interfaceC5786a.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                int i8 = AbstractC5788c.f22901a;
                try {
                    if (AbstractC5617G.m9301j0(writableDatabase, "ExoPlayerVersions")) {
                        writableDatabase.delete("ExoPlayerVersions", "feature = ? AND instance_uid = ?", new String[]{Integer.toString(1), str});
                    }
                    writableDatabase.execSQL("DROP TABLE IF EXISTS " + concat);
                    writableDatabase.setTransactionSuccessful();
                } catch (SQLException e3) {
                    throw new C3991c(e3);
                }
            } finally {
                writableDatabase.endTransaction();
            }
        } catch (SQLException e8) {
            throw new C3991c(e8);
        }
    }

    /* renamed from: i */
    public final void m10908i(SQLiteDatabase sQLiteDatabase, C6329o c6329o) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        C1497g.m3216b(c6329o.m10898d(), new DataOutputStream(byteArrayOutputStream));
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(c6329o.f25564a));
        contentValues.put("key", c6329o.f25565b);
        contentValues.put("metadata", byteArray);
        String str = this.f25573d;
        str.getClass();
        sQLiteDatabase.replaceOrThrow(str, null, contentValues);
    }

    /* renamed from: j */
    public final void m10909j(SQLiteDatabase sQLiteDatabase) {
        String str = this.f25572c;
        str.getClass();
        AbstractC5788c.m9611b(sQLiteDatabase, 1, str, 1);
        String str2 = this.f25573d;
        str2.getClass();
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS ".concat(str2));
        sQLiteDatabase.execSQL("CREATE TABLE " + this.f25573d + " (id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)");
    }
}
