package p067H5;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import com.frogmode.skeleton.R;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import com.google.android.gms.internal.cast.AbstractC6769y;
import com.google.android.gms.internal.cast.C6598H0;
import com.google.android.gms.internal.cast.EnumC6706i0;
import java.util.ArrayList;
import java.util.Arrays;
import p007A7.C0178b;
import p049F5.C1094b;
import p049F5.C1095c;
import p055G2.AbstractC1225j;
import p058G5.C1298a;
import p058G5.C1299b;
import p058G5.C1301d;
import p058G5.C1303f;
import p058G5.C1320w;
import p083J5.C1930b;
import p095L.C2770w;
import p134P5.AbstractC3556s;
import p147R1.C3751c;
import p244c1.AbstractC6456k;
import p300i5.AbstractC7972S3;
import p307j1.AbstractC8910v;
import p307j1.C8897i;
import p307j1.C8899k;

/* renamed from: H5.g */
/* loaded from: classes3.dex */
public final class C1480g {

    /* renamed from: u */
    public static final C1930b f5159u = new C1930b("MediaNotificationProxy", null);

    /* renamed from: a */
    public final Context f5160a;

    /* renamed from: b */
    public final NotificationManager f5161b;

    /* renamed from: c */
    public final C1303f f5162c;

    /* renamed from: d */
    public final ComponentName f5163d;

    /* renamed from: e */
    public final ComponentName f5164e;

    /* renamed from: f */
    public ArrayList f5165f = new ArrayList();

    /* renamed from: g */
    public int[] f5166g;

    /* renamed from: h */
    public final long f5167h;

    /* renamed from: i */
    public final C0178b f5168i;

    /* renamed from: j */
    public final Resources f5169j;

    /* renamed from: k */
    public C1479f f5170k;

    /* renamed from: l */
    public C2770w f5171l;

    /* renamed from: m */
    public C8897i f5172m;

    /* renamed from: n */
    public C8897i f5173n;

    /* renamed from: o */
    public C8897i f5174o;

    /* renamed from: p */
    public C8897i f5175p;

    /* renamed from: q */
    public C8897i f5176q;

    /* renamed from: r */
    public C8897i f5177r;

    /* renamed from: s */
    public C8897i f5178s;

    /* renamed from: t */
    public C8897i f5179t;

    public C1480g(Context context) {
        this.f5160a = context;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        this.f5161b = notificationManager;
        C1930b c1930b = C1094b.f3856k;
        AbstractC3556s.m6541b();
        C1094b c1094b = C1094b.f3858m;
        AbstractC3556s.m6544e(c1094b);
        AbstractC3556s.m6541b();
        C1095c c1095c = c1094b.f3863e;
        AbstractC3556s.m6544e(c1095c);
        C1298a c1298a = c1095c.f3879r;
        AbstractC3556s.m6544e(c1298a);
        C1303f c1303f = c1298a.f4438p;
        AbstractC3556s.m6544e(c1303f);
        this.f5162c = c1303f;
        c1298a.m2677b();
        Resources resources = context.getResources();
        this.f5169j = resources;
        this.f5163d = new ComponentName(context.getApplicationContext(), c1298a.f4435m);
        String str = c1303f.f4495p;
        if (TextUtils.isEmpty(str)) {
            this.f5164e = null;
        } else {
            this.f5164e = new ComponentName(context.getApplicationContext(), str);
        }
        this.f5167h = c1303f.f4494o;
        int dimensionPixelSize = resources.getDimensionPixelSize(c1303f.f4475D);
        this.f5168i = new C0178b(context.getApplicationContext(), new C1299b(1, dimensionPixelSize, dimensionPixelSize));
        if (AbstractC7972S3.m13611z() && notificationManager != null) {
            NotificationChannel m2534e = AbstractC1225j.m2534e(context.getResources().getString(R.string.media_notification_channel_name));
            m2534e.setShowBadge(false);
            notificationManager.createNotificationChannel(m2534e);
        }
        C6598H0.m11815a(EnumC6706i0.f27100q0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public final C8897i m3163a(String str) {
        char c6;
        int i8;
        int i9;
        PendingIntent pendingIntent;
        PendingIntent pendingIntent2;
        switch (str.hashCode()) {
            case -1699820260:
                if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                    c6 = 4;
                    break;
                }
                c6 = 65535;
                break;
            case -945151566:
                if (str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT)) {
                    c6 = 1;
                    break;
                }
                c6 = 65535;
                break;
            case -945080078:
                if (str.equals(MediaIntentReceiver.ACTION_SKIP_PREV)) {
                    c6 = 2;
                    break;
                }
                c6 = 65535;
                break;
            case -668151673:
                if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                    c6 = 5;
                    break;
                }
                c6 = 65535;
                break;
            case -124479363:
                if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                    c6 = 6;
                    break;
                }
                c6 = 65535;
                break;
            case 235550565:
                if (str.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK)) {
                    c6 = 0;
                    break;
                }
                c6 = 65535;
                break;
            case 1362116196:
                if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                    c6 = 3;
                    break;
                }
                c6 = 65535;
                break;
            default:
                c6 = 65535;
                break;
        }
        long j8 = this.f5167h;
        Resources resources = this.f5169j;
        Context context = this.f5160a;
        ComponentName componentName = this.f5163d;
        C1303f c1303f = this.f5162c;
        switch (c6) {
            case 0:
                C1479f c1479f = this.f5170k;
                int i10 = c1479f.f5154c;
                if (!c1479f.f5153b) {
                    if (this.f5172m == null) {
                        Intent intent = new Intent(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK);
                        intent.setComponent(componentName);
                        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, AbstractC6769y.f27197a);
                        int i11 = c1303f.f4499t;
                        String string = resources.getString(c1303f.f4479H);
                        IconCompat m10289b = i11 == 0 ? null : IconCompat.m10289b(null, "", i11);
                        Bundle bundle = new Bundle();
                        CharSequence m14789c = C8899k.m14789c(string);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        this.f5172m = new C8897i(m10289b, m14789c, broadcast, bundle, arrayList2.isEmpty() ? null : (AbstractC8910v[]) arrayList2.toArray(new AbstractC8910v[arrayList2.size()]), arrayList.isEmpty() ? null : (AbstractC8910v[]) arrayList.toArray(new AbstractC8910v[arrayList.size()]), true, true);
                    }
                    return this.f5172m;
                }
                if (this.f5173n == null) {
                    if (i10 == 2) {
                        i8 = c1303f.f4497r;
                        i9 = c1303f.f4477F;
                    } else {
                        i8 = c1303f.f4498s;
                        i9 = c1303f.f4478G;
                    }
                    Intent intent2 = new Intent(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK);
                    intent2.setComponent(componentName);
                    PendingIntent broadcast2 = PendingIntent.getBroadcast(context, 0, intent2, AbstractC6769y.f27197a);
                    String string2 = resources.getString(i9);
                    IconCompat m10289b2 = i8 == 0 ? null : IconCompat.m10289b(null, "", i8);
                    Bundle bundle2 = new Bundle();
                    CharSequence m14789c2 = C8899k.m14789c(string2);
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    this.f5173n = new C8897i(m10289b2, m14789c2, broadcast2, bundle2, arrayList4.isEmpty() ? null : (AbstractC8910v[]) arrayList4.toArray(new AbstractC8910v[arrayList4.size()]), arrayList3.isEmpty() ? null : (AbstractC8910v[]) arrayList3.toArray(new AbstractC8910v[arrayList3.size()]), true, true);
                }
                return this.f5173n;
            case 1:
                boolean z8 = this.f5170k.f5157f;
                if (this.f5174o == null) {
                    if (z8) {
                        Intent intent3 = new Intent(MediaIntentReceiver.ACTION_SKIP_NEXT);
                        intent3.setComponent(componentName);
                        pendingIntent = PendingIntent.getBroadcast(context, 0, intent3, AbstractC6769y.f27197a);
                    } else {
                        pendingIntent = null;
                    }
                    int i12 = c1303f.f4500u;
                    String string3 = resources.getString(c1303f.f4480I);
                    IconCompat m10289b3 = i12 == 0 ? null : IconCompat.m10289b(null, "", i12);
                    Bundle bundle3 = new Bundle();
                    CharSequence m14789c3 = C8899k.m14789c(string3);
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    this.f5174o = new C8897i(m10289b3, m14789c3, pendingIntent, bundle3, arrayList6.isEmpty() ? null : (AbstractC8910v[]) arrayList6.toArray(new AbstractC8910v[arrayList6.size()]), arrayList5.isEmpty() ? null : (AbstractC8910v[]) arrayList5.toArray(new AbstractC8910v[arrayList5.size()]), true, true);
                }
                return this.f5174o;
            case 2:
                boolean z9 = this.f5170k.f5158g;
                if (this.f5175p == null) {
                    if (z9) {
                        Intent intent4 = new Intent(MediaIntentReceiver.ACTION_SKIP_PREV);
                        intent4.setComponent(componentName);
                        pendingIntent2 = PendingIntent.getBroadcast(context, 0, intent4, AbstractC6769y.f27197a);
                    } else {
                        pendingIntent2 = null;
                    }
                    int i13 = c1303f.f4501v;
                    String string4 = resources.getString(c1303f.f4481J);
                    IconCompat m10289b4 = i13 == 0 ? null : IconCompat.m10289b(null, "", i13);
                    Bundle bundle4 = new Bundle();
                    CharSequence m14789c4 = C8899k.m14789c(string4);
                    ArrayList arrayList7 = new ArrayList();
                    ArrayList arrayList8 = new ArrayList();
                    this.f5175p = new C8897i(m10289b4, m14789c4, pendingIntent2, bundle4, arrayList8.isEmpty() ? null : (AbstractC8910v[]) arrayList8.toArray(new AbstractC8910v[arrayList8.size()]), arrayList7.isEmpty() ? null : (AbstractC8910v[]) arrayList7.toArray(new AbstractC8910v[arrayList7.size()]), true, true);
                }
                return this.f5175p;
            case 3:
                if (this.f5176q == null) {
                    Intent intent5 = new Intent(MediaIntentReceiver.ACTION_FORWARD);
                    intent5.setComponent(componentName);
                    intent5.putExtra(MediaIntentReceiver.EXTRA_SKIP_STEP_MS, j8);
                    PendingIntent broadcast3 = PendingIntent.getBroadcast(context, 0, intent5, AbstractC6769y.f27197a | 134217728);
                    C1930b c1930b = AbstractC1484k.f5205a;
                    int i14 = c1303f.f4502w;
                    if (j8 == 10000) {
                        i14 = c1303f.f4503x;
                    } else if (j8 == 30000) {
                        i14 = c1303f.f4504y;
                    }
                    String string5 = resources.getString(j8 == 10000 ? c1303f.f4483L : j8 != 30000 ? c1303f.f4482K : c1303f.f4484M);
                    IconCompat m10289b5 = i14 == 0 ? null : IconCompat.m10289b(null, "", i14);
                    Bundle bundle5 = new Bundle();
                    CharSequence m14789c5 = C8899k.m14789c(string5);
                    ArrayList arrayList9 = new ArrayList();
                    ArrayList arrayList10 = new ArrayList();
                    this.f5176q = new C8897i(m10289b5, m14789c5, broadcast3, bundle5, arrayList10.isEmpty() ? null : (AbstractC8910v[]) arrayList10.toArray(new AbstractC8910v[arrayList10.size()]), arrayList9.isEmpty() ? null : (AbstractC8910v[]) arrayList9.toArray(new AbstractC8910v[arrayList9.size()]), true, true);
                }
                return this.f5176q;
            case 4:
                if (this.f5177r == null) {
                    Intent intent6 = new Intent(MediaIntentReceiver.ACTION_REWIND);
                    intent6.setComponent(componentName);
                    intent6.putExtra(MediaIntentReceiver.EXTRA_SKIP_STEP_MS, j8);
                    PendingIntent broadcast4 = PendingIntent.getBroadcast(context, 0, intent6, AbstractC6769y.f27197a | 134217728);
                    C1930b c1930b2 = AbstractC1484k.f5205a;
                    int i15 = c1303f.f4505z;
                    if (j8 == 10000) {
                        i15 = c1303f.f4472A;
                    } else if (j8 == 30000) {
                        i15 = c1303f.f4473B;
                    }
                    String string6 = resources.getString(j8 == 10000 ? c1303f.f4486O : j8 != 30000 ? c1303f.f4485N : c1303f.f4487P);
                    IconCompat m10289b6 = i15 == 0 ? null : IconCompat.m10289b(null, "", i15);
                    Bundle bundle6 = new Bundle();
                    CharSequence m14789c6 = C8899k.m14789c(string6);
                    ArrayList arrayList11 = new ArrayList();
                    ArrayList arrayList12 = new ArrayList();
                    this.f5177r = new C8897i(m10289b6, m14789c6, broadcast4, bundle6, arrayList12.isEmpty() ? null : (AbstractC8910v[]) arrayList12.toArray(new AbstractC8910v[arrayList12.size()]), arrayList11.isEmpty() ? null : (AbstractC8910v[]) arrayList11.toArray(new AbstractC8910v[arrayList11.size()]), true, true);
                }
                return this.f5177r;
            case 5:
                if (this.f5179t == null) {
                    Intent intent7 = new Intent(MediaIntentReceiver.ACTION_STOP_CASTING);
                    intent7.setComponent(componentName);
                    PendingIntent broadcast5 = PendingIntent.getBroadcast(context, 0, intent7, AbstractC6769y.f27197a);
                    int i16 = c1303f.f4474C;
                    String string7 = resources.getString(c1303f.f4488Q);
                    IconCompat m10289b7 = i16 == 0 ? null : IconCompat.m10289b(null, "", i16);
                    Bundle bundle7 = new Bundle();
                    CharSequence m14789c7 = C8899k.m14789c(string7);
                    ArrayList arrayList13 = new ArrayList();
                    ArrayList arrayList14 = new ArrayList();
                    this.f5179t = new C8897i(m10289b7, m14789c7, broadcast5, bundle7, arrayList14.isEmpty() ? null : (AbstractC8910v[]) arrayList14.toArray(new AbstractC8910v[arrayList14.size()]), arrayList13.isEmpty() ? null : (AbstractC8910v[]) arrayList13.toArray(new AbstractC8910v[arrayList13.size()]), true, true);
                }
                return this.f5179t;
            case 6:
                if (this.f5178s == null) {
                    Intent intent8 = new Intent(MediaIntentReceiver.ACTION_DISCONNECT);
                    intent8.setComponent(componentName);
                    PendingIntent broadcast6 = PendingIntent.getBroadcast(context, 0, intent8, AbstractC6769y.f27197a);
                    int i17 = c1303f.f4474C;
                    String string8 = resources.getString(c1303f.f4488Q, "");
                    IconCompat m10289b8 = i17 == 0 ? null : IconCompat.m10289b(null, "", i17);
                    Bundle bundle8 = new Bundle();
                    CharSequence m14789c8 = C8899k.m14789c(string8);
                    ArrayList arrayList15 = new ArrayList();
                    ArrayList arrayList16 = new ArrayList();
                    this.f5178s = new C8897i(m10289b8, m14789c8, broadcast6, bundle8, arrayList16.isEmpty() ? null : (AbstractC8910v[]) arrayList16.toArray(new AbstractC8910v[arrayList16.size()]), arrayList15.isEmpty() ? null : (AbstractC8910v[]) arrayList15.toArray(new AbstractC8910v[arrayList15.size()]), true, true);
                }
                return this.f5178s;
            default:
                C1930b c1930b3 = f5159u;
                Log.e(c1930b3.f6967a, c1930b3.m3979d("Action: %s is not a pre-defined action.", str));
                return null;
        }
    }

    /* renamed from: b */
    public final void m3164b() {
        PendingIntent activities;
        C8897i m3163a;
        int i8 = 0;
        NotificationManager notificationManager = this.f5161b;
        if (notificationManager == null || this.f5170k == null) {
            return;
        }
        C2770w c2770w = this.f5171l;
        Bitmap bitmap = c2770w == null ? null : (Bitmap) c2770w.f9799o;
        Context context = this.f5160a;
        C8899k c8899k = new C8899k(context, "cast_media_notification");
        c8899k.m14800l(bitmap);
        C1303f c1303f = this.f5162c;
        c8899k.f37235z.icon = c1303f.f4496q;
        c8899k.f37214e = C8899k.m14789c(this.f5170k.f5155d);
        c8899k.f37215f = C8899k.m14789c(this.f5169j.getString(c1303f.f4476E, this.f5170k.f5156e));
        c8899k.m14797i(2, true);
        c8899k.f37220k = false;
        c8899k.f37231v = 1;
        ComponentName componentName = this.f5164e;
        if (componentName == null) {
            activities = null;
        } else {
            Intent intent = new Intent();
            intent.putExtra("targetActivity", componentName);
            intent.setAction(componentName.flattenToString());
            intent.setComponent(componentName);
            ArrayList arrayList = new ArrayList();
            ComponentName component = intent.getComponent();
            if (component == null) {
                component = intent.resolveActivity(context.getPackageManager());
            }
            if (component != null) {
                int size = arrayList.size();
                try {
                    for (Intent m11130m = AbstractC6456k.m11130m(context, component); m11130m != null; m11130m = AbstractC6456k.m11130m(context, m11130m.getComponent())) {
                        arrayList.add(size, m11130m);
                    }
                } catch (PackageManager.NameNotFoundException e3) {
                    Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                    throw new IllegalArgumentException(e3);
                }
            }
            arrayList.add(intent);
            int i9 = AbstractC6769y.f27197a | 134217728;
            if (arrayList.isEmpty()) {
                throw new IllegalStateException("No intents added to TaskStackBuilder; cannot getPendingIntent");
            }
            Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            activities = PendingIntent.getActivities(context, 1, intentArr, i9, null);
        }
        if (activities != null) {
            c8899k.f37216g = activities;
        }
        C1320w c1320w = c1303f.f4489R;
        C1930b c1930b = f5159u;
        if (c1320w != null) {
            c1930b.m3977b("actionsProvider != null", new Object[0]);
            int[] m3183b = AbstractC1484k.m3183b(c1320w);
            this.f5166g = m3183b == null ? null : (int[]) m3183b.clone();
            ArrayList m3182a = AbstractC1484k.m3182a(c1320w);
            this.f5165f = new ArrayList();
            if (m3182a != null) {
                int size2 = m3182a.size();
                int i10 = 0;
                while (i10 < size2) {
                    Object obj = m3182a.get(i10);
                    i10++;
                    C1301d c1301d = (C1301d) obj;
                    String str = c1301d.f4457m;
                    boolean equals = str.equals(MediaIntentReceiver.ACTION_TOGGLE_PLAYBACK);
                    String str2 = c1301d.f4457m;
                    if (equals || str.equals(MediaIntentReceiver.ACTION_SKIP_NEXT) || str.equals(MediaIntentReceiver.ACTION_SKIP_PREV) || str.equals(MediaIntentReceiver.ACTION_FORWARD) || str.equals(MediaIntentReceiver.ACTION_REWIND) || str.equals(MediaIntentReceiver.ACTION_STOP_CASTING) || str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                        m3163a = m3163a(str2);
                    } else {
                        Intent intent2 = new Intent(str2);
                        intent2.setComponent(this.f5163d);
                        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent2, AbstractC6769y.f27197a);
                        int i11 = c1301d.f4458n;
                        IconCompat m10289b = i11 == 0 ? null : IconCompat.m10289b(null, "", i11);
                        Bundle bundle = new Bundle();
                        CharSequence m14789c = C8899k.m14789c(c1301d.f4459o);
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        m3163a = new C8897i(m10289b, m14789c, broadcast, bundle, arrayList3.isEmpty() ? null : (AbstractC8910v[]) arrayList3.toArray(new AbstractC8910v[arrayList3.size()]), arrayList2.isEmpty() ? null : (AbstractC8910v[]) arrayList2.toArray(new AbstractC8910v[arrayList2.size()]), true, true);
                    }
                    if (m3163a != null) {
                        this.f5165f.add(m3163a);
                    }
                }
            }
        } else {
            c1930b.m3977b("actionsProvider == null", new Object[0]);
            this.f5165f = new ArrayList();
            ArrayList arrayList4 = c1303f.f4492m;
            int size3 = arrayList4.size();
            int i12 = 0;
            while (i12 < size3) {
                Object obj2 = arrayList4.get(i12);
                i12++;
                C8897i m3163a2 = m3163a((String) obj2);
                if (m3163a2 != null) {
                    this.f5165f.add(m3163a2);
                }
            }
            int[] iArr = c1303f.f4493n;
            this.f5166g = (int[]) Arrays.copyOf(iArr, iArr.length).clone();
        }
        ArrayList arrayList5 = this.f5165f;
        int size4 = arrayList5.size();
        while (i8 < size4) {
            Object obj3 = arrayList5.get(i8);
            i8++;
            C8897i c8897i = (C8897i) obj3;
            if (c8897i != null) {
                c8899k.f37211b.add(c8897i);
            }
        }
        C3751c c3751c = new C3751c();
        c3751c.f13563d = null;
        int[] iArr2 = this.f5166g;
        if (iArr2 != null) {
            c3751c.f13563d = iArr2;
        }
        MediaSessionCompat$Token mediaSessionCompat$Token = this.f5170k.f5152a;
        if (mediaSessionCompat$Token != null) {
            c3751c.f13564e = mediaSessionCompat$Token;
        }
        c8899k.m14807s(c3751c);
        notificationManager.notify("castMediaNotification", 1, c8899k.m14791b());
    }
}
