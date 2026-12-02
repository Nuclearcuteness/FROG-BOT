package p082J4;

import android.app.AlarmManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.anilili.data.model.AiringSchedule;
import com.anilili.data.model.Media;
import com.anilili.data.reminder.AiringReminderReceiver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p013B4.C0340b;
import p041E6.C0913l;
import p050F6.AbstractC1147p;
import p050F6.C1120B;
import p050F6.C1157z;
import p070I0.AbstractC1573U;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p423w7.C11862s;

/* renamed from: J4.s */
/* loaded from: classes.dex */
public abstract class AbstractC1925s {

    /* renamed from: b */
    public static Context f6955b;

    /* renamed from: d */
    public static final C9528m0 f6957d;

    /* renamed from: e */
    public static final C9497U f6958e;

    /* renamed from: a */
    public static final C11862s f6954a = AbstractC10102f.m16041H(new C0340b(7));

    /* renamed from: c */
    public static Object f6956c = C1157z.f3959m;

    static {
        C9528m0 m15748b = AbstractC9502Z.m15748b(C1120B.f3914m);
        f6957d = m15748b;
        f6958e = new C9497U(m15748b);
    }

    /* renamed from: a */
    public static PendingIntent m3964a(C1928v c1928v, int i8) {
        Context context = f6955b;
        if (context == null) {
            AbstractC5444k.m9032l("context");
            throw null;
        }
        Intent putExtra = new Intent(context, (Class<?>) AiringReminderReceiver.class).putExtra("title", c1928v.f6962d);
        int i9 = c1928v.f6961c;
        Intent putExtra2 = putExtra.putExtra("episode", i9);
        int i10 = c1928v.f6960b;
        Intent putExtra3 = putExtra2.putExtra("mediaId", i10).putExtra("reminderId", c1928v.f6959a).putExtra("cover", c1928v.f6964f);
        AbstractC5444k.m9027g(putExtra3, "putExtra(...)");
        Context context2 = f6955b;
        if (context2 != null) {
            return PendingIntent.getBroadcast(context2, (i10 * 31) + i9, putExtra3, i8 | 67108864);
        }
        AbstractC5444k.m9032l("context");
        throw null;
    }

    /* renamed from: b */
    public static String m3965b(AiringSchedule airingSchedule) {
        AbstractC5444k.m9028h(airingSchedule, "item");
        Media media = airingSchedule.getMedia();
        return (media != null ? Integer.valueOf(media.getId()) : null) + ":" + airingSchedule.getEpisode() + ":" + airingSchedule.getAiringAt();
    }

    /* JADX WARN: Type inference failed for: r8v7, types: [java.lang.Object, java.util.List] */
    /* renamed from: c */
    public static void m3966c(Context context) {
        Object m7903z;
        f6955b = context.getApplicationContext();
        if (Build.VERSION.SDK_INT >= 26) {
            Context context2 = f6955b;
            if (context2 == null) {
                AbstractC5444k.m9032l("context");
                throw null;
            }
            Object systemService = context2.getSystemService("notification");
            AbstractC5444k.m9026f(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            AbstractC1573U.m3464l();
            NotificationChannel m3451C = AbstractC1573U.m3451C();
            m3451C.setDescription("Alerts shortly before a saved anime episode airs");
            ((NotificationManager) systemService).createNotificationChannel(m3451C);
        }
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        Context context3 = f6955b;
        if (context3 == null) {
            AbstractC5444k.m9032l("context");
            throw null;
        }
        int i8 = 0;
        String string = context3.getSharedPreferences("anilili_reminders", 0).getString("scheduled_records", null);
        Object obj = C1157z.f3959m;
        if (string != null && !AbstractC7049p.m12354c1(string)) {
            try {
                m7903z = (List) f6954a.m19038b(string, AbstractC10108l.m16108K(C1928v.Companion.serializer()));
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            if (!(m7903z instanceof C0913l)) {
                obj = m7903z;
            }
            obj = (List) obj;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Iterable) obj) {
            if (((C1928v) obj2).f6963e > currentTimeMillis) {
                arrayList.add(obj2);
            }
        }
        f6956c = arrayList;
        int size = arrayList.size();
        while (i8 < size) {
            Object obj3 = arrayList.get(i8);
            i8++;
            m3968e((C1928v) obj3);
        }
        m3967d(f6956c);
    }

    /* renamed from: d */
    public static void m3967d(List list) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((C1928v) it.next()).f6959a);
        }
        C9528m0 c9528m0 = f6957d;
        c9528m0.getClass();
        c9528m0.m15773k(null, linkedHashSet);
        String m19039c = f6954a.m19039c(AbstractC10108l.m16108K(C1928v.Companion.serializer()), list);
        Context context = f6955b;
        if (context != null) {
            context.getSharedPreferences("anilili_reminders", 0).edit().putString("scheduled_records", m19039c).apply();
        } else {
            AbstractC5444k.m9032l("context");
            throw null;
        }
    }

    /* renamed from: e */
    public static void m3968e(C1928v c1928v) {
        PendingIntent m3964a = m3964a(c1928v, 134217728);
        if (m3964a == null) {
            return;
        }
        long j8 = (c1928v.f6963e * 1000) - 600000;
        long currentTimeMillis = System.currentTimeMillis() + 1000;
        if (j8 < currentTimeMillis) {
            j8 = currentTimeMillis;
        }
        Context context = f6955b;
        if (context == null) {
            AbstractC5444k.m9032l("context");
            throw null;
        }
        Object systemService = context.getSystemService("alarm");
        AbstractC5444k.m9026f(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
        AlarmManager alarmManager = (AlarmManager) systemService;
        if (Build.VERSION.SDK_INT >= 23) {
            alarmManager.setAndAllowWhileIdle(0, j8, m3964a);
        } else {
            alarmManager.setExact(0, j8, m3964a);
        }
    }

    /* renamed from: f */
    public static void m3969f(AiringSchedule airingSchedule) {
        Object obj;
        AbstractC5444k.m9028h(airingSchedule, "item");
        if (!((Set) f6957d.getValue()).contains(m3965b(airingSchedule))) {
            Media media = airingSchedule.getMedia();
            if (media == null) {
                return;
            }
            C1928v c1928v = new C1928v(m3965b(airingSchedule), media.getId(), airingSchedule.getEpisode(), media.getTitle().getPreferred(), airingSchedule.getAiringAt(), media.getCoverImage().getBest());
            m3968e(c1928v);
            List m7871M = AbstractC4759u.m7871M(c1928v);
            Iterable iterable = (Iterable) f6956c;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : iterable) {
                if (!AbstractC5444k.m9023c(((C1928v) obj2).f6959a, c1928v.f6959a)) {
                    arrayList.add(obj2);
                }
            }
            ArrayList m2317c1 = AbstractC1147p.m2317c1(m7871M, arrayList);
            f6956c = m2317c1;
            m3967d(m2317c1);
            return;
        }
        Iterator it = ((Iterable) f6956c).iterator();
        while (true) {
            if (it.hasNext()) {
                obj = it.next();
                if (AbstractC5444k.m9023c(((C1928v) obj).f6959a, m3965b(airingSchedule))) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        C1928v c1928v2 = (C1928v) obj;
        if (c1928v2 == null) {
            return;
        }
        PendingIntent m3964a = m3964a(c1928v2, 536870912);
        if (m3964a != null) {
            Context context = f6955b;
            if (context == null) {
                AbstractC5444k.m9032l("context");
                throw null;
            }
            Object systemService = context.getSystemService("alarm");
            AbstractC5444k.m9026f(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
            ((AlarmManager) systemService).cancel(m3964a);
            m3964a.cancel();
        }
        Iterable iterable2 = (Iterable) f6956c;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : iterable2) {
            if (!AbstractC5444k.m9023c(((C1928v) obj3).f6959a, c1928v2.f6959a)) {
                arrayList2.add(obj3);
            }
        }
        f6956c = arrayList2;
        m3967d(arrayList2);
    }
}
