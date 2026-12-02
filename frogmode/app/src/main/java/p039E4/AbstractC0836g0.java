package p039E4;

import android.content.ContentUris;
import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import p050F6.AbstractC1147p;
import p124O3.AbstractC3247c;
import p174U3.AbstractC4759u;
import p304j$.util.concurrent.ConcurrentHashMap;
import p333m0.AbstractC10102f;

/* renamed from: E4.g0 */
/* loaded from: classes3.dex */
public abstract class AbstractC0836g0 {

    /* renamed from: a */
    public static final ConcurrentHashMap f2994a = new ConcurrentHashMap();

    /* renamed from: a */
    public static void m1889a(Context context, int i8) {
        if (AbstractC10102f.f43275g) {
            try {
                Context applicationContext = context.getApplicationContext();
                SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("anilili_watch_next", 0);
                long j8 = sharedPreferences.getLong(String.valueOf(i8), -1L);
                if (j8 > 0) {
                    applicationContext.getContentResolver().delete(ContentUris.withAppendedId(AbstractC3247c.f11729a, j8), null, null);
                    sharedPreferences.edit().remove(String.valueOf(i8)).apply();
                }
            } catch (Throwable th) {
                AbstractC4759u.m7903z(th);
            }
        }
    }

    /* renamed from: b */
    public static void m1890b(Context context) {
        if (AbstractC10102f.f43275g) {
            try {
                Context applicationContext = context.getApplicationContext();
                SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("anilili_watch_next", 0);
                Iterator it = AbstractC1147p.m2332r1(sharedPreferences.getAll().keySet()).iterator();
                while (it.hasNext()) {
                    long j8 = sharedPreferences.getLong((String) it.next(), -1L);
                    if (j8 > 0) {
                        applicationContext.getContentResolver().delete(ContentUris.withAppendedId(AbstractC3247c.f11729a, j8), null, null);
                    }
                }
                sharedPreferences.edit().clear().apply();
            } catch (Throwable th) {
                AbstractC4759u.m7903z(th);
            }
        }
    }
}
