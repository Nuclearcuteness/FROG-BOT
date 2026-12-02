package p320k5;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import java.io.BufferedReader;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.json.JSONObject;
import p050F6.AbstractC1145n;
import p050F6.C1146o;
import p129P.AbstractC3488b;
import p195W6.AbstractC5444k;
import p248c5.C6554s;
import p259d7.AbstractC6904o;
import p259d7.C6890a;
import p266e7.AbstractC7049p;

/* renamed from: k5.B1 */
/* loaded from: classes3.dex */
public final class C9005B1 {

    /* renamed from: a */
    public static final C9005B1 f37701a = new C9005B1();

    /* renamed from: c */
    public static void m15097c(SQLiteDatabase sQLiteDatabase, BufferedReader bufferedReader) {
        String readLine = bufferedReader.readLine();
        if (readLine == null) {
            readLine = "";
        }
        Pattern compile = Pattern.compile("#frog-routes-v1 [a-f0-9]{64}");
        AbstractC5444k.m9027g(compile, "compile(...)");
        if (!compile.matcher(readLine).matches()) {
            throw new IOException("Invalid route seed");
        }
        String m12373v1 = AbstractC7049p.m12373v1(' ', readLine, readLine);
        Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT digest FROM master_version WHERE id = 1", null);
        try {
            boolean z8 = false;
            if (rawQuery.moveToFirst()) {
                if (AbstractC5444k.m9023c(rawQuery.getString(0), m12373v1)) {
                    z8 = true;
                }
            }
            rawQuery.close();
            if (z8) {
                return;
            }
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            sQLiteDatabase.beginTransaction();
            try {
                sQLiteDatabase.execSQL("UPDATE master_routes SET present = 0");
                SQLiteStatement compileStatement = sQLiteDatabase.compileStatement("INSERT OR REPLACE INTO master_routes (mode, item_id, entry_id, source_id, retired)\n                    VALUES (?1, ?2, ?3, ?4, COALESCE((SELECT retired FROM master_routes\n                    WHERE mode = ?1 AND item_id = ?2 AND entry_id = ?3 AND source_id = ?4), 0))");
                try {
                    C6554s c6554s = new C6554s(messageDigest, 19, compileStatement);
                    try {
                        Iterator it = ((C6890a) AbstractC6904o.m12203p0(new C1146o(1, bufferedReader))).iterator();
                        while (it.hasNext()) {
                            c6554s.mo350c(it.next());
                        }
                        bufferedReader.close();
                        AbstractC3488b.m6408s(compileStatement, null);
                        byte[] digest = messageDigest.digest();
                        AbstractC5444k.m9027g(digest, "digest(...)");
                        if (!AbstractC5444k.m9023c(AbstractC1145n.m2280n0(digest, "", new C9124O3(22), 30), m12373v1)) {
                            throw new IOException("Incomplete master playback routes");
                        }
                        sQLiteDatabase.execSQL("DELETE FROM master_routes WHERE present = 0");
                        sQLiteDatabase.execSQL("INSERT OR REPLACE INTO master_version (id, digest) VALUES (1, ?)", new String[]{m12373v1});
                        sQLiteDatabase.setTransactionSuccessful();
                    } finally {
                    }
                } finally {
                }
            } finally {
                sQLiteDatabase.endTransaction();
            }
        } finally {
        }
    }

    /* renamed from: d */
    public static final double m15098d(long j8, JSONObject jSONObject) {
        return Math.abs((jSONObject.optDouble("duration", 0.0d) * 1000) - j8);
    }

    /* renamed from: e */
    public static final boolean m15099e(long j8, JSONObject jSONObject) {
        return j8 > 0 && m15098d(j8, jSONObject) <= 3500.0d;
    }

    /* renamed from: f */
    public static final String m15100f(JSONObject jSONObject, String str) {
        if (jSONObject.isNull(str)) {
            return "";
        }
        String optString = jSONObject.optString(str);
        AbstractC5444k.m9027g(optString, "optString(...)");
        return AbstractC7049p.m12333E1(optString).toString();
    }

    /* renamed from: a */
    public C9261d3 m15101a(Context context) {
        C9261d3 c9261d3;
        AbstractC5444k.m9028h(context, "context");
        C9261d3 c9261d32 = C9261d3.f39034f;
        if (c9261d32 != null) {
            return c9261d32;
        }
        synchronized (this) {
            c9261d3 = C9261d3.f39034f;
            if (c9261d3 == null) {
                Context applicationContext = context.getApplicationContext();
                AbstractC5444k.m9027g(applicationContext, "getApplicationContext(...)");
                c9261d3 = new C9261d3(applicationContext);
                C9261d3.f39034f = c9261d3;
            }
        }
        return c9261d3;
    }

    /* renamed from: b */
    public synchronized C9285f7 m15102b(Context context) {
        C9285f7 c9285f7;
        AbstractC5444k.m9028h(context, "context");
        c9285f7 = C9285f7.f39143p;
        if (c9285f7 == null) {
            Context applicationContext = context.getApplicationContext();
            AbstractC5444k.m9027g(applicationContext, "getApplicationContext(...)");
            c9285f7 = new C9285f7(applicationContext);
            C9285f7.f39143p = c9285f7;
        }
        return c9285f7;
    }
}
