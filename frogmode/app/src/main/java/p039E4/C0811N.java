package p039E4;

import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import com.anilili.MainActivity;
import java.util.Set;
import p041E6.C0900B;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p124O3.AbstractC3247c;
import p124O3.C3249e;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p202X4.C5664j;
import p266e7.AbstractC7056w;
import p293h7.InterfaceC7631D;
import p304j$.util.concurrent.ConcurrentHashMap;
import p333m0.AbstractC10102f;

/* renamed from: E4.N */
/* loaded from: classes3.dex */
public final class C0811N extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C0799B f2912q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0811N(C0799B c0799b, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f2912q = c0799b;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C0811N c0811n = (C0811N) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c0811n.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C0811N(this.f2912q, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        Context applicationContext;
        C3249e c3249e;
        SharedPreferences sharedPreferences;
        long j8;
        String lastPathSegment;
        Long m12395M0;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        ConcurrentHashMap concurrentHashMap = AbstractC0836g0.f2994a;
        Context context = C0812O.f2916d;
        if (context == null) {
            AbstractC5444k.m9032l("appContext");
            throw null;
        }
        C0799B c0799b = this.f2912q;
        double d8 = c0799b.f2864d;
        boolean z8 = AbstractC10102f.f43275g;
        C0900B c0900b = C0900B.f3255a;
        if (z8) {
            long currentTimeMillis = System.currentTimeMillis();
            ConcurrentHashMap concurrentHashMap2 = AbstractC0836g0.f2994a;
            int i8 = c0799b.f2861a;
            Long l8 = (Long) concurrentHashMap2.get(Integer.valueOf(i8));
            if (currentTimeMillis - (l8 != null ? l8.longValue() : 0L) >= 60000) {
                concurrentHashMap2.put(Integer.valueOf(i8), Long.valueOf(currentTimeMillis));
                try {
                    applicationContext = context.getApplicationContext();
                    Intent intent = new Intent(applicationContext, (Class<?>) MainActivity.class);
                    intent.setAction("android.intent.action.VIEW");
                    intent.setFlags(603979776);
                    Set set = C5664j.f22576a;
                    intent.putExtra("com.miruronative.extra.ROUTE", C5664j.m9468d(i8, c0799b.f2866f, c0799b.f2867g, AbstractC0802E.m1836b(d8)));
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("type", (Integer) 3);
                    contentValues.put("watch_next_type", (Integer) 0);
                    contentValues.put("last_engagement_time_utc_millis", Long.valueOf(currentTimeMillis));
                    contentValues.put("title", c0799b.f2862b);
                    String str = c0799b.f2865e;
                    if (str == null) {
                        str = "Episode " + AbstractC0802E.m1836b(d8);
                    }
                    contentValues.put("episode_title", str);
                    int i9 = (int) d8;
                    String valueOf = String.valueOf(i9);
                    if (Build.VERSION.SDK_INT >= 24) {
                        contentValues.put("episode_display_number", valueOf);
                    } else {
                        contentValues.put("episode_number", Integer.valueOf(i9));
                    }
                    contentValues.put("internal_provider_id", String.valueOf(i8));
                    Uri parse = Uri.parse(intent.toUri(1));
                    contentValues.put("intent_uri", parse == null ? null : parse.toString());
                    String str2 = c0799b.f2863c;
                    if (str2 != null) {
                        Uri parse2 = Uri.parse(str2);
                        contentValues.put("poster_art_uri", parse2 == null ? null : parse2.toString());
                    }
                    long j9 = c0799b.f2869i;
                    if (j9 > 0) {
                        contentValues.put("duration_millis", Integer.valueOf((int) j9));
                        long j10 = c0799b.f2868h;
                        if (j10 < 0) {
                            j10 = 0;
                        }
                        contentValues.put("last_playback_position_millis", Integer.valueOf((int) j10));
                    }
                    c3249e = new C3249e();
                    c3249e.f11728a = contentValues;
                    sharedPreferences = applicationContext.getSharedPreferences("anilili_watch_next", 0);
                    j8 = sharedPreferences.getLong(String.valueOf(i8), -1L);
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                if (j8 <= 0 || applicationContext.getContentResolver().update(ContentUris.withAppendedId(AbstractC3247c.f11729a, j8), c3249e.m5750a(), null, null) <= 0) {
                    Uri insert = applicationContext.getContentResolver().insert(AbstractC3247c.f11729a, c3249e.m5750a());
                    if (insert == null || (lastPathSegment = insert.getLastPathSegment()) == null || (m12395M0 = AbstractC7056w.m12395M0(lastPathSegment)) == null) {
                        m7903z = null;
                    } else {
                        long longValue = m12395M0.longValue();
                        sharedPreferences.edit().putLong(String.valueOf(i8), longValue).apply();
                        C3057n0.f11008a.m5415e("WatchNext published id=" + i8 + " programId=" + longValue);
                        m7903z = c0900b;
                    }
                    C0914m.m1988a(m7903z);
                }
            }
        }
        return c0900b;
    }
}
