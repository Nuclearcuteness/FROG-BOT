package p082J4;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import com.anilili.MainActivity;
import com.anilili.MiruroApp;
import com.anilili.data.model.AppNotification;
import com.frogmode.skeleton.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import p008B.AbstractC0203L;
import p013B4.C0340b;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p070I0.AbstractC1573U;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p202X4.C5664j;
import p266e7.AbstractC7049p;
import p307j1.C8898j;
import p307j1.C8899k;
import p316k1.AbstractC8970b;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p414v7.C11561E;
import p423w7.C11862s;

/* renamed from: J4.f */
/* loaded from: classes.dex */
public final class C1912f {

    /* renamed from: a */
    public static final C1912f f6914a = new C1912f();

    /* renamed from: b */
    public static final C11862s f6915b = AbstractC10102f.m16041H(new C0340b(5));

    /* renamed from: c */
    public static Context f6916c;

    /* renamed from: a */
    public static void m3943a(Context context) {
        context.getApplicationContext().getSharedPreferences("anilili_anilist_notifications", 0).edit().remove("delivered_ids").apply();
    }

    /* renamed from: b */
    public static void m3944b(Context context) {
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationManager m3946d = m3946d(context);
            AbstractC1573U.m3464l();
            NotificationChannel m3454b = AbstractC1573U.m3454b();
            m3454b.setDescription("New episodes and updates for the anime you track");
            m3946d.createNotificationChannel(m3454b);
        }
    }

    /* renamed from: c */
    public static void m3945c(MiruroApp miruroApp) {
        Context applicationContext = miruroApp.getApplicationContext();
        f6916c = applicationContext;
        if (applicationContext != null) {
            m3944b(applicationContext);
        } else {
            AbstractC5444k.m9032l("appContext");
            throw null;
        }
    }

    /* renamed from: d */
    public static NotificationManager m3946d(Context context) {
        Object systemService = context.getSystemService("notification");
        AbstractC5444k.m9026f(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        return (NotificationManager) systemService;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a3, code lost:
    
        if (r13 == null) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0158 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m3947e(Context context, AppNotification appNotification, AbstractC3097c abstractC3097c) {
        C1910d c1910d;
        int i8;
        C0911j c0911j;
        Integer mediaId;
        String str;
        PendingIntent activity;
        String str2;
        String str3;
        Object m3959d;
        String str4;
        C0911j c0911j2;
        Context context2;
        C8899k c8899k;
        if (abstractC3097c instanceof C1910d) {
            c1910d = (C1910d) abstractC3097c;
            int i9 = c1910d.f6906y;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c1910d.f6906y = i9 - Integer.MIN_VALUE;
                Object obj = c1910d.f6904w;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c1910d.f6906y;
                C0900B c0900b = C0900B.f3255a;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    Integer mediaId2 = appNotification.getMediaId();
                    if (mediaId2 != null) {
                        if (appNotification.getKind() != AppNotification.Kind.AIRING) {
                            mediaId2 = null;
                        }
                        if (mediaId2 != null) {
                            int intValue = mediaId2.intValue();
                            Integer episode = appNotification.getEpisode();
                            if (episode != null) {
                                c0911j = new C0911j(new Integer(intValue), new Integer(episode.intValue()));
                                if (c0911j == null && !AbstractC1915i.m3956a(context, ((Number) c0911j.f3268m).intValue(), ((Number) c0911j.f3269n).intValue(), "anilist_feed")) {
                                    return c0900b;
                                }
                                mediaId = appNotification.getMediaId();
                                if (mediaId != null) {
                                    Set set = C5664j.f22576a;
                                    str = C5664j.m9465a(mediaId.intValue(), null);
                                }
                                str = "notifications";
                                int id = appNotification.getId();
                                Intent intent = new Intent(context, (Class<?>) MainActivity.class);
                                intent.setFlags(603979776);
                                intent.putExtra("com.miruronative.extra.ROUTE", str);
                                activity = PendingIntent.getActivity(context, id, intent, 201326592);
                                if (appNotification.getKind() != AppNotification.Kind.AIRING) {
                                    Integer episode2 = appNotification.getEpisode();
                                    if (episode2 == null || (str2 = AbstractC0203L.m513n("Episode ", episode2.intValue(), " is out")) == null) {
                                        str2 = "A new episode is out";
                                    }
                                } else if (appNotification.getDetail() != null) {
                                    str2 = appNotification.getDetail();
                                } else if (appNotification.getBadge() != null) {
                                    String badge = appNotification.getBadge();
                                    Locale locale = Locale.US;
                                    str2 = AbstractC0203L.m516q(locale, "US", badge, locale, "toLowerCase(...)");
                                    if (str2.length() > 0) {
                                        StringBuilder sb = new StringBuilder();
                                        sb.append((Object) AbstractC3487a.m6333g0(str2.charAt(0), locale));
                                        String substring = str2.substring(1);
                                        AbstractC5444k.m9027g(substring, "substring(...)");
                                        sb.append(substring);
                                        str2 = sb.toString();
                                    }
                                } else {
                                    str2 = "Tap to open";
                                }
                                str3 = appNotification.getMediaId() == null ? "View anime" : "Open notifications";
                                C8899k c8899k2 = new C8899k(context, "anilist_account_notifications");
                                c8899k2.m14806r();
                                String image = appNotification.getImage();
                                c1910d.f6897p = context;
                                c1910d.f6898q = appNotification;
                                c1910d.f6899r = c0911j;
                                c1910d.f6900s = activity;
                                c1910d.f6901t = str2;
                                c1910d.f6902u = str3;
                                c1910d.f6903v = c8899k2;
                                c1910d.f6906y = 1;
                                m3959d = AbstractC1915i.m3959d(context, image, c1910d);
                                if (m3959d != enumC2975a) {
                                    return enumC2975a;
                                }
                                str4 = str2;
                                obj = m3959d;
                                c0911j2 = c0911j;
                                context2 = context;
                                c8899k = c8899k2;
                            }
                        }
                    }
                    c0911j = null;
                    if (c0911j == null) {
                    }
                    mediaId = appNotification.getMediaId();
                    if (mediaId != null) {
                    }
                    str = "notifications";
                    int id2 = appNotification.getId();
                    Intent intent2 = new Intent(context, (Class<?>) MainActivity.class);
                    intent2.setFlags(603979776);
                    intent2.putExtra("com.miruronative.extra.ROUTE", str);
                    activity = PendingIntent.getActivity(context, id2, intent2, 201326592);
                    if (appNotification.getKind() != AppNotification.Kind.AIRING) {
                    }
                    if (appNotification.getMediaId() == null) {
                    }
                    C8899k c8899k22 = new C8899k(context, "anilist_account_notifications");
                    c8899k22.m14806r();
                    String image2 = appNotification.getImage();
                    c1910d.f6897p = context;
                    c1910d.f6898q = appNotification;
                    c1910d.f6899r = c0911j;
                    c1910d.f6900s = activity;
                    c1910d.f6901t = str2;
                    c1910d.f6902u = str3;
                    c1910d.f6903v = c8899k22;
                    c1910d.f6906y = 1;
                    m3959d = AbstractC1915i.m3959d(context, image2, c1910d);
                    if (m3959d != enumC2975a) {
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c8899k = c1910d.f6903v;
                    String str5 = c1910d.f6902u;
                    str4 = c1910d.f6901t;
                    activity = c1910d.f6900s;
                    c0911j2 = c1910d.f6899r;
                    AppNotification appNotification2 = c1910d.f6898q;
                    context2 = c1910d.f6897p;
                    AbstractC4759u.m7881Y(obj);
                    str3 = str5;
                    appNotification = appNotification2;
                }
                c8899k.m14800l((Bitmap) obj);
                c8899k.m14796h(appNotification.getTitle());
                c8899k.m14795g(str4);
                C8898j c8898j = new C8898j(0);
                c8898j.m14787q(str4);
                c8899k.m14807s(c8898j);
                c8899k.m14794f(activity);
                c8899k.m14790a(R.drawable.ic_notification, str3, activity);
                c8899k.m14792d();
                c8899k.m14798j();
                c8899k.m14793e();
                c8899k.m14803o(0);
                Notification m14791b = c8899k.m14791b();
                AbstractC5444k.m9027g(m14791b, "build(...)");
                if (c0911j2 == null) {
                    m3946d(context2).notify("episode", AbstractC1915i.m3958c(((Number) c0911j2.f3268m).intValue(), ((Number) c0911j2.f3269n).intValue()), m14791b);
                    return c0900b;
                }
                m3946d(context2).notify(appNotification.getId(), m14791b);
                return c0900b;
            }
        }
        c1910d = new C1910d(this, abstractC3097c);
        Object obj2 = c1910d.f6904w;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c1910d.f6906y;
        C0900B c0900b2 = C0900B.f3255a;
        if (i8 != 0) {
        }
        c8899k.m14800l((Bitmap) obj2);
        c8899k.m14796h(appNotification.getTitle());
        c8899k.m14795g(str4);
        C8898j c8898j2 = new C8898j(0);
        c8898j2.m14787q(str4);
        c8899k.m14807s(c8898j2);
        c8899k.m14794f(activity);
        c8899k.m14790a(R.drawable.ic_notification, str3, activity);
        c8899k.m14792d();
        c8899k.m14798j();
        c8899k.m14793e();
        c8899k.m14803o(0);
        Notification m14791b2 = c8899k.m14791b();
        AbstractC5444k.m9027g(m14791b2, "build(...)");
        if (c0911j2 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0188 A[LOOP:1: B:21:0x0182->B:23:0x0188, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m3948f(Context context, List list, AbstractC3097c abstractC3097c) {
        C1911e c1911e;
        int i8;
        Object obj;
        List list2;
        Context context2;
        Iterator it;
        Object m7903z;
        Iterator it2;
        if (abstractC3097c instanceof C1911e) {
            c1911e = (C1911e) abstractC3097c;
            int i9 = c1911e.f6913v;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c1911e.f6913v = i9 - Integer.MIN_VALUE;
                Object obj2 = c1911e.f6911t;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c1911e.f6913v;
                C1912f c1912f = f6914a;
                C0900B c0900b = C0900B.f3255a;
                C11862s c11862s = f6915b;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    Context context3 = f6916c;
                    if (context3 == null) {
                        context3 = context.getApplicationContext();
                        f6916c = context3;
                        AbstractC5444k.m9025e(context3);
                        m3944b(context3);
                    }
                    Context context4 = context3;
                    if (Build.VERSION.SDK_INT < 33 || AbstractC8970b.m15025j(context4, "android.permission.POST_NOTIFICATIONS") == 0) {
                        String string = context4.getSharedPreferences("anilili_anilist_notifications", 0).getString("delivered_ids", null);
                        Object obj3 = C1157z.f3959m;
                        if (string != null && !AbstractC7049p.m12354c1(string)) {
                            try {
                                m7903z = (List) c11862s.m19038b(string, AbstractC10108l.m16108K(C11561E.f49173a));
                            } catch (Throwable th) {
                                m7903z = AbstractC4759u.m7903z(th);
                            }
                            if (!(m7903z instanceof C0913l)) {
                                obj3 = m7903z;
                            }
                            obj3 = (List) obj3;
                        }
                        HashSet m2330p1 = AbstractC1147p.m2330p1((Iterable) obj3);
                        ArrayList arrayList = new ArrayList();
                        for (Object obj4 : list) {
                            AppNotification appNotification = (AppNotification) obj4;
                            if (appNotification.getUnread() && !m2330p1.contains(new Integer(appNotification.getId()))) {
                                arrayList.add(obj4);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            Iterator it3 = AbstractC1147p.m2291C0(AbstractC1147p.m2326l1(arrayList, 8)).iterator();
                            obj = obj3;
                            list2 = arrayList;
                            context2 = context4;
                            it = it3;
                        }
                    }
                    return c0900b;
                }
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = c1911e.f6910s;
                list2 = c1911e.f6909r;
                obj = (List) c1911e.f6908q;
                context2 = c1911e.f6907p;
                AbstractC4759u.m7881Y(obj2);
                while (it.hasNext()) {
                    AppNotification appNotification2 = (AppNotification) it.next();
                    AbstractC5444k.m9025e(context2);
                    c1911e.f6907p = context2;
                    c1911e.f6908q = (List) obj;
                    c1911e.f6909r = list2;
                    c1911e.f6910s = it;
                    c1911e.f6913v = 1;
                    if (c1912f.m3947e(context2, appNotification2, c1911e) == enumC2975a) {
                        return enumC2975a;
                    }
                }
                AbstractC5444k.m9025e(context2);
                Intent intent = new Intent(context2, (Class<?>) MainActivity.class);
                intent.setFlags(603979776);
                intent.putExtra("com.miruronative.extra.ROUTE", "notifications");
                PendingIntent activity = PendingIntent.getActivity(context2, -1001, intent, 201326592);
                C8899k c8899k = new C8899k(context2, "anilist_account_notifications");
                c8899k.m14806r();
                c8899k.m14796h(context2.getString(R.string.app_name));
                c8899k.m14794f(activity);
                c8899k.m14798j();
                c8899k.m14799k();
                c8899k.m14792d();
                c8899k.m14793e();
                Notification m14791b = c8899k.m14791b();
                AbstractC5444k.m9027g(m14791b, "build(...)");
                m3946d(context2).notify(-1001, m14791b);
                List list3 = list2;
                ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(list3, 10));
                it2 = list3.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new Integer(((AppNotification) it2.next()).getId()));
                }
                context2.getSharedPreferences("anilili_anilist_notifications", 0).edit().putString("delivered_ids", c11862s.m19039c(AbstractC10108l.m16108K(C11561E.f49173a), AbstractC1147p.m2326l1(AbstractC1147p.m2295G0(AbstractC1147p.m2317c1(arrayList2, (Iterable) obj)), 400))).apply();
                return c0900b;
            }
        }
        c1911e = new C1911e(this, abstractC3097c);
        Object obj22 = c1911e.f6911t;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c1911e.f6913v;
        C1912f c1912f2 = f6914a;
        C0900B c0900b2 = C0900B.f3255a;
        C11862s c11862s2 = f6915b;
        if (i8 != 0) {
        }
        while (it.hasNext()) {
        }
        AbstractC5444k.m9025e(context2);
        Intent intent2 = new Intent(context2, (Class<?>) MainActivity.class);
        intent2.setFlags(603979776);
        intent2.putExtra("com.miruronative.extra.ROUTE", "notifications");
        PendingIntent activity2 = PendingIntent.getActivity(context2, -1001, intent2, 201326592);
        C8899k c8899k2 = new C8899k(context2, "anilist_account_notifications");
        c8899k2.m14806r();
        c8899k2.m14796h(context2.getString(R.string.app_name));
        c8899k2.m14794f(activity2);
        c8899k2.m14798j();
        c8899k2.m14799k();
        c8899k2.m14792d();
        c8899k2.m14793e();
        Notification m14791b2 = c8899k2.m14791b();
        AbstractC5444k.m9027g(m14791b2, "build(...)");
        m3946d(context2).notify(-1001, m14791b2);
        List list32 = list2;
        ArrayList arrayList22 = new ArrayList(AbstractC1149r.m2354q0(list32, 10));
        it2 = list32.iterator();
        while (it2.hasNext()) {
        }
        context2.getSharedPreferences("anilili_anilist_notifications", 0).edit().putString("delivered_ids", c11862s2.m19039c(AbstractC10108l.m16108K(C11561E.f49173a), AbstractC1147p.m2326l1(AbstractC1147p.m2295G0(AbstractC1147p.m2317c1(arrayList22, (Iterable) obj)), 400))).apply();
        return c0900b2;
    }
}
