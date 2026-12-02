package p395t2;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import p129P.AbstractC3489c;
import p152R6.C3991c;
import p172U1.C4692i0;
import p199X1.AbstractC5617G;
import p216Z1.AbstractC5788c;
import p216Z1.InterfaceC5786a;
import p358p.C10450g1;

/* renamed from: t2.a */
/* loaded from: classes.dex */
public final class C10978a {

    /* renamed from: d */
    public static final String f46632d = m17907g(3, 4);

    /* renamed from: e */
    public static final String[] f46633e = {"id", "mime_type", "uri", "stream_keys", "custom_cache_key", "data", "state", "start_time_ms", "update_time_ms", "content_length", "stop_reason", "failure_reason", "percent_downloaded", "bytes_downloaded", "key_set_id"};

    /* renamed from: a */
    public final InterfaceC5786a f46634a;

    /* renamed from: b */
    public final Object f46635b = new Object();

    /* renamed from: c */
    public boolean f46636c;

    public C10978a(InterfaceC5786a interfaceC5786a) {
        this.f46634a = interfaceC5786a;
    }

    /* renamed from: a */
    public static ArrayList m17904a(String str) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            String str2 = AbstractC5617G.f22445a;
            for (String str3 : str.split(",", -1)) {
                String[] split = str3.split("\\.", -1);
                AbstractC3489c.m6426F(split.length == 3);
                arrayList.add(new C4692i0(Integer.parseInt(split[0]), Integer.parseInt(split[1]), Integer.parseInt(split[2])));
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public static C10979b m17905e(Cursor cursor) {
        byte[] blob = cursor.getBlob(14);
        String string = cursor.getString(0);
        string.getClass();
        String string2 = cursor.getString(2);
        string2.getClass();
        C10450g1 c10450g1 = new C10450g1(Uri.parse(string2), string);
        c10450g1.m16752e(cursor.getString(1));
        c10450g1.m16753f(m17904a(cursor.getString(3)));
        if (blob.length <= 0) {
            blob = null;
        }
        c10450g1.m16751d(blob);
        c10450g1.m16749b(cursor.getString(4));
        c10450g1.m16750c(cursor.getBlob(5));
        C10994q m16748a = c10450g1.m16748a();
        C10991n c10991n = new C10991n();
        c10991n.f46714a = cursor.getLong(13);
        c10991n.f46715b = cursor.getFloat(12);
        int i8 = cursor.getInt(6);
        return new C10979b(m16748a, i8, cursor.getLong(7), cursor.getLong(8), cursor.getLong(9), cursor.getInt(10), i8 == 4 ? cursor.getInt(11) : 0, c10991n);
    }

    /* renamed from: f */
    public static C10979b m17906f(Cursor cursor) {
        String string = cursor.getString(0);
        string.getClass();
        String string2 = cursor.getString(2);
        string2.getClass();
        C10450g1 c10450g1 = new C10450g1(Uri.parse(string2), string);
        String string3 = cursor.getString(1);
        c10450g1.m16752e("dash".equals(string3) ? "application/dash+xml" : "hls".equals(string3) ? "application/x-mpegURL" : "ss".equals(string3) ? "application/vnd.ms-sstr+xml" : "video/x-unknown");
        c10450g1.m16753f(m17904a(cursor.getString(3)));
        c10450g1.m16749b(cursor.getString(4));
        c10450g1.m16750c(cursor.getBlob(5));
        C10994q m16748a = c10450g1.m16748a();
        C10991n c10991n = new C10991n();
        c10991n.f46714a = cursor.getLong(13);
        c10991n.f46715b = cursor.getFloat(12);
        int i8 = cursor.getInt(6);
        return new C10979b(m16748a, i8, cursor.getLong(7), cursor.getLong(8), cursor.getLong(9), cursor.getInt(10), i8 == 4 ? cursor.getInt(11) : 0, c10991n);
    }

    /* renamed from: g */
    public static String m17907g(int... iArr) {
        if (iArr.length == 0) {
            return "1";
        }
        StringBuilder sb = new StringBuilder("state IN (");
        for (int i8 = 0; i8 < iArr.length; i8++) {
            if (i8 > 0) {
                sb.append(',');
            }
            sb.append(iArr[i8]);
        }
        sb.append(')');
        return sb.toString();
    }

    /* renamed from: h */
    public static ArrayList m17908h(SQLiteDatabase sQLiteDatabase) {
        ArrayList arrayList = new ArrayList();
        if (!AbstractC5617G.m9301j0(sQLiteDatabase, "ExoPlayerDownloads")) {
            return arrayList;
        }
        Cursor query = sQLiteDatabase.query("ExoPlayerDownloads", new String[]{"id", "title", "uri", "stream_keys", "custom_cache_key", "data", "state", "start_time_ms", "update_time_ms", "content_length", "stop_reason", "failure_reason", "percent_downloaded", "bytes_downloaded"}, null, null, null, null, null);
        while (query.moveToNext()) {
            try {
                arrayList.add(m17906f(query));
            } finally {
            }
        }
        query.close();
        return arrayList;
    }

    /* renamed from: b */
    public final void m17909b() {
        synchronized (this.f46635b) {
            if (this.f46636c) {
                return;
            }
            try {
                int i8 = 0;
                int m9610a = AbstractC5788c.m9610a(this.f46634a.getReadableDatabase(), 0, "");
                if (m9610a != 3) {
                    SQLiteDatabase writableDatabase = this.f46634a.getWritableDatabase();
                    writableDatabase.beginTransactionNonExclusive();
                    try {
                        AbstractC5788c.m9611b(writableDatabase, 0, "", 3);
                        ArrayList m17908h = m9610a == 2 ? m17908h(writableDatabase) : new ArrayList();
                        writableDatabase.execSQL("DROP TABLE IF EXISTS ExoPlayerDownloads");
                        writableDatabase.execSQL("CREATE TABLE ExoPlayerDownloads (id TEXT PRIMARY KEY NOT NULL,mime_type TEXT,uri TEXT NOT NULL,stream_keys TEXT NOT NULL,custom_cache_key TEXT,data BLOB NOT NULL,state INTEGER NOT NULL,start_time_ms INTEGER NOT NULL,update_time_ms INTEGER NOT NULL,content_length INTEGER NOT NULL,stop_reason INTEGER NOT NULL,failure_reason INTEGER NOT NULL,percent_downloaded REAL NOT NULL,bytes_downloaded INTEGER NOT NULL,key_set_id BLOB NOT NULL)");
                        int size = m17908h.size();
                        while (i8 < size) {
                            Object obj = m17908h.get(i8);
                            i8++;
                            m17913j((C10979b) obj, writableDatabase);
                        }
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                this.f46636c = true;
            } catch (SQLException e3) {
                throw new C3991c(e3);
            }
        }
    }

    /* renamed from: c */
    public final Cursor m17910c(String str, String[] strArr) {
        try {
            return this.f46634a.getReadableDatabase().query("ExoPlayerDownloads", f46633e, str, strArr, null, null, "start_time_ms ASC");
        } catch (SQLiteException e3) {
            throw new C3991c(e3);
        }
    }

    /* renamed from: d */
    public final C10979b m17911d(String str) {
        m17909b();
        try {
            Cursor m17910c = m17910c("id = ?", new String[]{str});
            try {
                if (m17910c.getCount() == 0) {
                    m17910c.close();
                    return null;
                }
                m17910c.moveToNext();
                C10979b m17905e = m17905e(m17910c);
                m17910c.close();
                return m17905e;
            } finally {
            }
        } catch (SQLiteException e3) {
            throw new C3991c(e3);
        }
    }

    /* renamed from: i */
    public final void m17912i(C10979b c10979b) {
        m17909b();
        try {
            m17913j(c10979b, this.f46634a.getWritableDatabase());
        } catch (SQLiteException e3) {
            throw new C3991c(e3);
        }
    }

    /* renamed from: j */
    public final void m17913j(C10979b c10979b, SQLiteDatabase sQLiteDatabase) {
        byte[] bArr = c10979b.f46637a.f46724q;
        if (bArr == null) {
            bArr = AbstractC5617G.f22446b;
        }
        ContentValues contentValues = new ContentValues();
        C10994q c10994q = c10979b.f46637a;
        contentValues.put("id", c10994q.f46720m);
        contentValues.put("mime_type", c10994q.f46722o);
        contentValues.put("uri", c10994q.f46721n.toString());
        StringBuilder sb = new StringBuilder();
        int i8 = 0;
        while (true) {
            List list = c10994q.f46723p;
            if (i8 >= list.size()) {
                break;
            }
            C4692i0 c4692i0 = (C4692i0) list.get(i8);
            sb.append(c4692i0.f18361m);
            sb.append('.');
            sb.append(c4692i0.f18362n);
            sb.append('.');
            sb.append(c4692i0.f18363o);
            sb.append(',');
            i8++;
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        contentValues.put("stream_keys", sb.toString());
        contentValues.put("custom_cache_key", c10994q.f46725r);
        contentValues.put("data", c10994q.f46726s);
        contentValues.put("state", Integer.valueOf(c10979b.f46638b));
        contentValues.put("start_time_ms", Long.valueOf(c10979b.f46639c));
        contentValues.put("update_time_ms", Long.valueOf(c10979b.f46640d));
        contentValues.put("content_length", Long.valueOf(c10979b.f46641e));
        contentValues.put("stop_reason", Integer.valueOf(c10979b.f46642f));
        contentValues.put("failure_reason", Integer.valueOf(c10979b.f46643g));
        contentValues.put("percent_downloaded", Float.valueOf(c10979b.m17918b()));
        contentValues.put("bytes_downloaded", Long.valueOf(c10979b.m17917a()));
        contentValues.put("key_set_id", bArr);
        sQLiteDatabase.replaceOrThrow("ExoPlayerDownloads", null, contentValues);
    }

    /* renamed from: k */
    public final void m17914k() {
        m17909b();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("state", (Integer) 0);
            this.f46634a.getWritableDatabase().update("ExoPlayerDownloads", contentValues, "state = 2", null);
        } catch (SQLException e3) {
            throw new C3991c(e3);
        }
    }

    /* renamed from: l */
    public final void m17915l() {
        m17909b();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("state", (Integer) 5);
            contentValues.put("failure_reason", (Integer) 0);
            this.f46634a.getWritableDatabase().update("ExoPlayerDownloads", contentValues, null, null);
        } catch (SQLException e3) {
            throw new C3991c(e3);
        }
    }

    /* renamed from: m */
    public final void m17916m(int i8, String str) {
        m17909b();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("stop_reason", Integer.valueOf(i8));
            this.f46634a.getWritableDatabase().update("ExoPlayerDownloads", contentValues, f46632d + " AND id = ?", new String[]{str});
        } catch (SQLException e3) {
            throw new C3991c(e3);
        }
    }
}
