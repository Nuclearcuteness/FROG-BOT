package p320k5;

import android.content.Context;
import android.content.res.AssetManager;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Set;
import p041E6.C0900B;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p111M6.AbstractC3103i;
import p129P.AbstractC3488b;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7034a;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;

/* renamed from: k5.f7 */
/* loaded from: classes3.dex */
public final class C9285f7 extends SQLiteOpenHelper {

    /* renamed from: n */
    public static final C9005B1 f39141n = new C9005B1();

    /* renamed from: o */
    public static final Set f39142o = AbstractC1130L.m2244W("arabic-toons", "lelmanga-fr", "mangaworld-it");

    /* renamed from: p */
    public static C9285f7 f39143p;

    /* renamed from: m */
    public final AssetManager f39144m;

    public C9285f7(Context context) {
        super(context, "frog_playback_sources.db", (SQLiteDatabase.CursorFactory) null, 3);
        this.f39144m = context.getApplicationContext().getAssets();
    }

    /* renamed from: b */
    public final Object m15445b(C9245b7 c9245b7, String str, AbstractC3103i abstractC3103i) {
        Object m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C9265d7(null, str, c9245b7, this), abstractC3103i);
        return m13216H == EnumC2975a.f10724m ? m13216H : C0900B.f3255a;
    }

    /* renamed from: c */
    public final Object m15446c(C9245b7 c9245b7, AbstractC3097c abstractC3097c) {
        return AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C9275e7(this, c9245b7, null), abstractC3097c);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        AbstractC5444k.m9028h(sQLiteDatabase, "db");
        sQLiteDatabase.execSQL("CREATE TABLE playback_sources (\n    mode INTEGER NOT NULL,\n    item_id TEXT NOT NULL,\n    entry_id TEXT NOT NULL,\n    source_id TEXT NOT NULL,\n    PRIMARY KEY (mode, item_id, entry_id)\n) WITHOUT ROWID");
        sQLiteDatabase.execSQL("CREATE TABLE master_routes (\n                mode INTEGER NOT NULL, item_id TEXT NOT NULL, entry_id TEXT NOT NULL, source_id TEXT NOT NULL,\n                retired INTEGER NOT NULL DEFAULT 0, present INTEGER NOT NULL DEFAULT 1,\n                PRIMARY KEY (mode, item_id, entry_id)\n            ) WITHOUT ROWID");
        sQLiteDatabase.execSQL("CREATE TABLE master_version (id INTEGER PRIMARY KEY CHECK (id = 1), digest TEXT NOT NULL)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        AbstractC5444k.m9028h(sQLiteDatabase, "db");
        super.onOpen(sQLiteDatabase);
        if (sQLiteDatabase.isReadOnly()) {
            return;
        }
        try {
            InputStream open = this.f39144m.open("master-playback-routes.tsv");
            AbstractC5444k.m9027g(open, "open(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(open, AbstractC7034a.f28352a), 8192);
            try {
                C9005B1.m15097c(sQLiteDatabase, bufferedReader);
                bufferedReader.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC3488b.m6408s(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (SQLiteException | IOException unused) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i8, int i9) {
        AbstractC5444k.m9028h(sQLiteDatabase, "db");
        if (i8 < 2) {
            sQLiteDatabase.execSQL("CREATE TABLE master_routes (\n                mode INTEGER NOT NULL, item_id TEXT NOT NULL, entry_id TEXT NOT NULL, source_id TEXT NOT NULL,\n                retired INTEGER NOT NULL DEFAULT 0, present INTEGER NOT NULL DEFAULT 1,\n                PRIMARY KEY (mode, item_id, entry_id)\n            ) WITHOUT ROWID");
            sQLiteDatabase.execSQL("CREATE TABLE master_version (id INTEGER PRIMARY KEY CHECK (id = 1), digest TEXT NOT NULL)");
        }
        if (i8 < 3) {
            Set set = f39142o;
            String m8443n = AbstractC5147m.m8443n("source_id IN (", AbstractC1147p.m2306R0(set, null, null, null, 0, null, new C9124O3(21), 31), ")");
            Set set2 = set;
            sQLiteDatabase.delete("playback_sources", m8443n, (String[]) set2.toArray(new String[0]));
            sQLiteDatabase.delete("master_routes", m8443n, (String[]) set2.toArray(new String[0]));
        }
    }
}
