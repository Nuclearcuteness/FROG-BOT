package p082J4;

import android.app.AlarmManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.anilili.data.model.Media;
import com.anilili.data.model.NextAiringEpisode;
import com.anilili.data.reminder.AutomaticReleaseReceiver;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p013B4.C0340b;
import p041E6.C0913l;
import p050F6.C1157z;
import p070I0.AbstractC1573U;
import p100L4.C2880c2;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p423w7.C11862s;

/* renamed from: J4.g */
/* loaded from: classes.dex */
public abstract class AbstractC1913g {

    /* renamed from: b */
    public static Context f6918b;

    /* renamed from: a */
    public static final C11862s f6917a = AbstractC10102f.m16041H(new C0340b(6));

    /* renamed from: c */
    public static final Object f6919c = new Object();

    /* renamed from: d */
    public static Object f6920d = C1157z.f3959m;

    /* renamed from: a */
    public static void m3949a() {
        if (f6918b == null) {
            return;
        }
        synchronized (f6919c) {
            try {
                Iterator it = ((Iterable) f6920d).iterator();
                while (it.hasNext()) {
                    PendingIntent m3951c = m3951c((C1921o) it.next(), 536870912);
                    if (m3951c != null) {
                        Context context = f6918b;
                        if (context == null) {
                            AbstractC5444k.m9032l("appContext");
                            throw null;
                        }
                        Object systemService = context.getSystemService("alarm");
                        AbstractC5444k.m9026f(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
                        ((AlarmManager) systemService).cancel(m3951c);
                        m3951c.cancel();
                    }
                }
                C1157z c1157z = C1157z.f3959m;
                f6920d = c1157z;
                m3952d(c1157z);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object, java.util.List] */
    /* renamed from: b */
    public static void m3950b(Context context) {
        f6918b = context.getApplicationContext();
        if (Build.VERSION.SDK_INT >= 26) {
            Context context2 = f6918b;
            if (context2 == null) {
                AbstractC5444k.m9032l("appContext");
                throw null;
            }
            Object systemService = context2.getSystemService("notification");
            AbstractC5444k.m9026f(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            AbstractC1573U.m3464l();
            NotificationChannel m3476x = AbstractC1573U.m3476x();
            m3476x.setDescription("Alerts when a new episode airs for anime saved here or on AniList");
            ((NotificationManager) systemService).createNotificationChannel(m3476x);
        }
        long currentTimeMillis = (System.currentTimeMillis() / 1000) - 86400;
        synchronized (f6919c) {
            try {
                List m3953e = m3953e();
                ArrayList arrayList = new ArrayList();
                for (Object obj : m3953e) {
                    if (((C1921o) obj).f6942e >= currentTimeMillis) {
                        arrayList.add(obj);
                    }
                }
                f6920d = arrayList;
                int size = arrayList.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj2 = arrayList.get(i8);
                    i8++;
                    m3954f((C1921o) obj2);
                }
                m3952d(f6920d);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: c */
    public static PendingIntent m3951c(C1921o c1921o, int i8) {
        Context context = f6918b;
        if (context == null) {
            AbstractC5444k.m9032l("appContext");
            throw null;
        }
        int hashCode = c1921o.f6938a.hashCode();
        Context context2 = f6918b;
        if (context2 != null) {
            return PendingIntent.getBroadcast(context, hashCode, new Intent(context2, (Class<?>) AutomaticReleaseReceiver.class).putExtra("releaseId", c1921o.f6938a).putExtra("mediaId", c1921o.f6939b).putExtra("episode", c1921o.f6940c).putExtra("title", c1921o.f6941d).putExtra("cover", c1921o.f6943f), i8 | 67108864);
        }
        AbstractC5444k.m9032l("appContext");
        throw null;
    }

    /* renamed from: d */
    public static void m3952d(List list) {
        String m19039c = f6917a.m19039c(AbstractC10108l.m16108K(C1921o.Companion.serializer()), list);
        Context context = f6918b;
        if (context != null) {
            context.getSharedPreferences("anilili_release_alerts", 0).edit().putString("alarms", m19039c).apply();
        } else {
            AbstractC5444k.m9032l("appContext");
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [E6.l] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.List] */
    /* renamed from: e */
    public static List m3953e() {
        C1157z c1157z;
        Context context = f6918b;
        if (context == null) {
            AbstractC5444k.m9032l("appContext");
            throw null;
        }
        String string = context.getSharedPreferences("anilili_release_alerts", 0).getString("alarms", null);
        C1157z c1157z2 = C1157z.f3959m;
        if (string == null || AbstractC7049p.m12354c1(string)) {
            return c1157z2;
        }
        try {
            c1157z = (List) f6917a.m19038b(string, AbstractC10108l.m16108K(C1921o.Companion.serializer()));
        } catch (Throwable th) {
            c1157z = AbstractC4759u.m7903z(th);
        }
        if (!(c1157z instanceof C0913l)) {
            c1157z2 = c1157z;
        }
        return c1157z2;
    }

    /* renamed from: f */
    public static void m3954f(C1921o c1921o) {
        long j8 = c1921o.f6942e * 1000;
        long currentTimeMillis = System.currentTimeMillis() + 1000;
        if (j8 < currentTimeMillis) {
            j8 = currentTimeMillis;
        }
        PendingIntent m3951c = m3951c(c1921o, 134217728);
        if (m3951c == null) {
            return;
        }
        Context context = f6918b;
        if (context == null) {
            AbstractC5444k.m9032l("appContext");
            throw null;
        }
        Object systemService = context.getSystemService("alarm");
        AbstractC5444k.m9026f(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
        AlarmManager alarmManager = (AlarmManager) systemService;
        if (Build.VERSION.SDK_INT >= 23) {
            alarmManager.setAndAllowWhileIdle(0, j8, m3951c);
        } else {
            alarmManager.setExact(0, j8, m3951c);
        }
    }

    /* renamed from: g */
    public static void m3955g(ArrayList arrayList) {
        Integer episode;
        if (!((Boolean) ((C9528m0) C2880c2.f10329v.f40064m).getValue()).booleanValue()) {
            m3949a();
            return;
        }
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i8 = 0;
        int i9 = 0;
        while (true) {
            C1921o c1921o = null;
            if (i9 >= size) {
                break;
            }
            Object obj = arrayList.get(i9);
            i9++;
            Media media = (Media) obj;
            NextAiringEpisode nextAiringEpisode = media.getNextAiringEpisode();
            if (nextAiringEpisode != null && (episode = nextAiringEpisode.getEpisode()) != null) {
                int intValue = episode.intValue();
                Long airingAt = nextAiringEpisode.getAiringAt();
                if (airingAt != null) {
                    long longValue = airingAt.longValue();
                    if (longValue > currentTimeMillis) {
                        c1921o = new C1921o(media.getId() + ":" + intValue + ":" + longValue, media.getId(), intValue, media.getTitle().getPreferred(), longValue, media.getCoverImage().getBest());
                    }
                }
            }
            if (c1921o != null) {
                arrayList2.add(c1921o);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i10 = 0;
        while (i10 < size2) {
            Object obj2 = arrayList2.get(i10);
            i10++;
            if (hashSet.add(((C1921o) obj2).f6938a)) {
                arrayList3.add(obj2);
            }
        }
        HashSet hashSet2 = new HashSet();
        int size3 = arrayList3.size();
        int i11 = 0;
        while (i11 < size3) {
            Object obj3 = arrayList3.get(i11);
            i11++;
            hashSet2.add(((C1921o) obj3).f6938a);
        }
        synchronized (f6919c) {
            try {
                Iterable iterable = (Iterable) f6920d;
                ArrayList arrayList4 = new ArrayList();
                for (Object obj4 : iterable) {
                    if (!hashSet2.contains(((C1921o) obj4).f6938a)) {
                        arrayList4.add(obj4);
                    }
                }
                int size4 = arrayList4.size();
                int i12 = 0;
                while (i12 < size4) {
                    Object obj5 = arrayList4.get(i12);
                    i12++;
                    PendingIntent m3951c = m3951c((C1921o) obj5, 536870912);
                    if (m3951c != null) {
                        Context context = f6918b;
                        if (context == null) {
                            AbstractC5444k.m9032l("appContext");
                            throw null;
                        }
                        Object systemService = context.getSystemService("alarm");
                        AbstractC5444k.m9026f(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
                        ((AlarmManager) systemService).cancel(m3951c);
                        m3951c.cancel();
                    }
                }
                int size5 = arrayList3.size();
                while (i8 < size5) {
                    Object obj6 = arrayList3.get(i8);
                    i8++;
                    m3954f((C1921o) obj6);
                }
                f6920d = arrayList3;
                m3952d(arrayList3);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
