package p216Z1;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import p152R6.C3991c;
import p172U1.AbstractC4663N;
import p199X1.AbstractC5617G;

/* renamed from: Z1.c */
/* loaded from: classes.dex */
public abstract class AbstractC5788c {

    /* renamed from: a */
    public static final /* synthetic */ int f22901a = 0;

    static {
        AbstractC4663N.m7716a("media3.database");
    }

    /* renamed from: a */
    public static int m9610a(SQLiteDatabase sQLiteDatabase, int i8, String str) {
        try {
            if (!AbstractC5617G.m9301j0(sQLiteDatabase, "ExoPlayerVersions")) {
                return -1;
            }
            Cursor query = sQLiteDatabase.query("ExoPlayerVersions", new String[]{"version"}, "feature = ? AND instance_uid = ?", new String[]{Integer.toString(i8), str}, null, null, null);
            try {
                if (query.getCount() == 0) {
                    query.close();
                    return -1;
                }
                query.moveToNext();
                int i9 = query.getInt(0);
                query.close();
                return i9;
            } finally {
            }
        } catch (SQLException e3) {
            throw new C3991c(e3);
        }
    }

    /* renamed from: b */
    public static void m9611b(SQLiteDatabase sQLiteDatabase, int i8, String str, int i9) {
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS ExoPlayerVersions (feature INTEGER NOT NULL,instance_uid TEXT NOT NULL,version INTEGER NOT NULL,PRIMARY KEY (feature, instance_uid))");
            ContentValues contentValues = new ContentValues();
            contentValues.put("feature", Integer.valueOf(i8));
            contentValues.put("instance_uid", str);
            contentValues.put("version", Integer.valueOf(i9));
            sQLiteDatabase.replaceOrThrow("ExoPlayerVersions", null, contentValues);
        } catch (SQLException e3) {
            throw new C3991c(e3);
        }
    }
}
