package p049F5;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import androidx.media3.cast.DefaultCastOptionsProvider;
import com.google.android.gms.internal.cast.AbstractC6685d;
import com.google.android.gms.internal.cast.AbstractC6689e;
import com.google.android.gms.internal.cast.AbstractC6753u;
import com.google.android.gms.internal.cast.AbstractC6773z;
import com.google.android.gms.internal.cast.BinderC6681c;
import com.google.android.gms.internal.cast.BinderC6737q;
import com.google.android.gms.internal.cast.C6598H0;
import com.google.android.gms.internal.cast.C6620M2;
import com.google.android.gms.internal.cast.C6635Q1;
import com.google.android.gms.internal.cast.C6644T;
import com.google.android.gms.internal.cast.C6693f;
import com.google.android.gms.internal.cast.C6713k;
import com.google.android.gms.internal.cast.C6721m;
import com.google.android.gms.internal.cast.C6749t;
import com.google.android.gms.internal.cast.C6765x;
import com.google.android.gms.internal.cast.EnumC6706i0;
import com.google.android.gms.internal.cast.InterfaceC6757v;
import com.google.android.gms.internal.cast.InterfaceExecutorServiceC6631P1;
import com.google.android.gms.internal.cast.RunnableC6745s;
import com.google.android.gms.internal.cast.ScheduledExecutorServiceC6650U1;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import p008B.AbstractC0203L;
import p040E5.AbstractC0898z;
import p072I2.C1727L;
import p083J5.C1930b;
import p083J5.C1945q;
import p101L5.C2961c;
import p110M5.C3086e;
import p110M5.InterfaceC3083b;
import p118N5.C3192l;
import p134P5.AbstractC3556s;
import p176U5.C4803b;
import p176U5.C4804c;
import p188W.AbstractC5147m;
import p220Z5.HandlerC5847e;
import p246c3.C6483m;
import p283g6.InterfaceC7515c;
import p335m2.C10127h;
import p347n5.C10296b;
import p355o5.C10350a;
import p373q5.C10712i;
import p373q5.C10717n;
import p436y3.C12068C;
import p436y3.C12104p;

/* renamed from: F5.b */
/* loaded from: classes3.dex */
public final class C1094b {

    /* renamed from: k */
    public static final C1930b f3856k = new C1930b("CastContext", null);

    /* renamed from: l */
    public static final Object f3857l = new Object();

    /* renamed from: m */
    public static volatile C1094b f3858m;

    /* renamed from: a */
    public final Context f3859a;

    /* renamed from: b */
    public final InterfaceC1107o f3860b;

    /* renamed from: c */
    public final C1100h f3861c;

    /* renamed from: d */
    public final C1103k f3862d;

    /* renamed from: e */
    public final C1095c f3863e;

    /* renamed from: f */
    public final C1945q f3864f;

    /* renamed from: g */
    public final BinderC6681c f3865g;

    /* renamed from: h */
    public final C6721m f3866h;

    /* renamed from: i */
    public final C6749t f3867i;

    /* renamed from: j */
    public final C6693f f3868j;

    /* JADX WARN: Multi-variable type inference failed */
    public C1094b(Context context, C1095c c1095c, List list, BinderC6737q binderC6737q, C1945q c1945q) {
        C1111s c1111s;
        C1118z c1118z;
        InterfaceC6757v c6620m2;
        int i8 = 3;
        final int i9 = 0;
        final int i10 = 1;
        this.f3859a = context;
        this.f3863e = c1095c;
        this.f3864f = c1945q;
        this.f3866h = new C6721m(context);
        this.f3867i = binderC6737q.f27160j;
        CharSequence charSequence = null;
        if (TextUtils.isEmpty(c1095c.f3874m)) {
            this.f3868j = null;
        } else {
            this.f3868j = new C6693f(context, c1095c, binderC6737q);
        }
        HashMap hashMap = new HashMap();
        C6693f c6693f = this.f3868j;
        if (c6693f != null) {
            hashMap.put(c6693f.f27012b, c6693f.f27013c);
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C6693f c6693f2 = (C6693f) it.next();
                AbstractC3556s.m6545f(c6693f2, "Additional SessionProvider must not be null.");
                String str = c6693f2.f27012b;
                AbstractC3556s.m6543d(str, "Category for SessionProvider must not be null or empty string.");
                boolean containsKey = hashMap.containsKey(str);
                CharSequence charSequence2 = charSequence;
                String m8443n = AbstractC5147m.m8443n("SessionProvider for category ", str, " already added");
                if (containsKey) {
                    throw new IllegalArgumentException(String.valueOf(m8443n));
                }
                hashMap.put(str, c6693f2.f27013c);
                charSequence = charSequence2;
            }
        }
        CharSequence charSequence3 = charSequence;
        c1095c.f3873B = new C1089E(1);
        try {
            InterfaceC1107o m11929a = AbstractC6685d.m11929a(context, c1095c, binderC6737q, hashMap);
            this.f3860b = m11929a;
            try {
                C1105m c1105m = (C1105m) m11929a;
                Parcel m9626D0 = c1105m.m9626D0(c1105m.m9630k0(), 6);
                IBinder readStrongBinder = m9626D0.readStrongBinder();
                if (readStrongBinder == null) {
                    c1111s = charSequence3;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IDiscoveryManager");
                    c1111s = queryLocalInterface instanceof C1111s ? (C1111s) queryLocalInterface : new C1111s(readStrongBinder, "com.google.android.gms.cast.framework.IDiscoveryManager", 2);
                }
                m9626D0.recycle();
                this.f3862d = new C1103k(c1111s);
                try {
                    C1105m c1105m2 = (C1105m) m11929a;
                    Parcel m9626D02 = c1105m2.m9626D0(c1105m2.m9630k0(), 5);
                    IBinder readStrongBinder2 = m9626D02.readStrongBinder();
                    if (readStrongBinder2 == null) {
                        c1118z = charSequence3;
                    } else {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.cast.framework.ISessionManager");
                        c1118z = queryLocalInterface2 instanceof C1118z ? (C1118z) queryLocalInterface2 : new C1118z(readStrongBinder2, "com.google.android.gms.cast.framework.ISessionManager", 2);
                    }
                    m9626D02.recycle();
                    C1100h c1100h = new C1100h(c1118z, context);
                    this.f3861c = c1100h;
                    AbstractC3556s.m6543d("PrecacheManager", "The log tag cannot be null or empty.");
                    TextUtils.isEmpty(charSequence3);
                    C6749t c6749t = this.f3867i;
                    if (c6749t != null) {
                        c6749t.f27173f = c1100h;
                        HandlerC5847e handlerC5847e = c6749t.f27170c;
                        AbstractC3556s.m6544e(handlerC5847e);
                        handlerC5847e.post(new RunnableC6745s(c6749t, i10));
                    }
                    if (Build.VERSION.SDK_INT >= 23) {
                        ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(3);
                        c6620m2 = new C6765x(context, newFixedThreadPool instanceof InterfaceExecutorServiceC6631P1 ? (InterfaceExecutorServiceC6631P1) newFixedThreadPool : newFixedThreadPool instanceof ScheduledExecutorService ? new ScheduledExecutorServiceC6650U1((ScheduledExecutorService) newFixedThreadPool) : new C6635Q1(newFixedThreadPool));
                    } else {
                        c6620m2 = new C6620M2();
                    }
                    AbstractC3556s.m6543d("BaseNetUtils", "The log tag cannot be null or empty.");
                    TextUtils.isEmpty(charSequence3);
                    c6620m2.mo11867a();
                    BinderC6681c binderC6681c = new BinderC6681c();
                    this.f3865g = binderC6681c;
                    try {
                        C1105m c1105m3 = (C1105m) m11929a;
                        Parcel m9630k0 = c1105m3.m9630k0();
                        AbstractC6753u.m12047d(m9630k0, binderC6681c);
                        c1105m3.m9627P1(m9630k0, 3);
                        binderC6681c.f26968g.add(this.f3866h.f27127a);
                        if (!Collections.unmodifiableList(c1095c.f3885x).isEmpty()) {
                            C1930b c1930b = f3856k;
                            Log.i(c1930b.f6967a, c1930b.m3979d("Setting Route Discovery for appIds: ".concat(String.valueOf(Collections.unmodifiableList(this.f3863e.f3885x))), new Object[0]));
                            C6721m c6721m = this.f3866h;
                            List unmodifiableList = Collections.unmodifiableList(this.f3863e.f3885x);
                            c6721m.getClass();
                            C6721m.f27126f.m3977b(AbstractC0203L.m513n("SetRouteDiscovery for ", unmodifiableList.size(), " IDs"), new Object[0]);
                            LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
                            Iterator it2 = unmodifiableList.iterator();
                            while (it2.hasNext()) {
                                linkedHashSet.add(AbstractC6773z.m12079E((String) it2.next()));
                            }
                            C6721m.f27126f.m3977b("resetting routes. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(c6721m.f27129c.keySet())), new Object[0]);
                            HashMap hashMap2 = new HashMap();
                            synchronized (c6721m.f27129c) {
                                try {
                                    for (String str2 : linkedHashSet) {
                                        C6713k c6713k = (C6713k) c6721m.f27129c.get(AbstractC6773z.m12079E(str2));
                                        if (c6713k != null) {
                                            hashMap2.put(str2, c6713k);
                                        }
                                    }
                                    c6721m.f27129c.clear();
                                    c6721m.f27129c.putAll(hashMap2);
                                } finally {
                                }
                            }
                            C6721m.f27126f.m3977b("Routes reset. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(c6721m.f27129c.keySet())), new Object[0]);
                            synchronized (c6721m.f27130d) {
                                c6721m.f27130d.clear();
                                c6721m.f27130d.addAll(linkedHashSet);
                            }
                            c6721m.m12016m();
                        }
                        c1945q.m4016d(new String[]{"com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", "com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE", "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE", "com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED"}).m1210b(new InterfaceC7515c(this) { // from class: F5.C

                            /* renamed from: n */
                            public final /* synthetic */ C1094b f3845n;

                            {
                                this.f3845n = this;
                            }

                            @Override // p283g6.InterfaceC7515c
                            /* renamed from: d */
                            public final void mo2178d(Object obj) {
                                Set singleton;
                                byte[] bytes;
                                C6598H0 c6598h0;
                                EnumC6706i0 m11816b;
                                switch (i9) {
                                    case 0:
                                        C1094b c1094b = this.f3845n;
                                        Bundle bundle = (Bundle) obj;
                                        if (C6644T.f26884j) {
                                            Context context2 = c1094b.f3859a;
                                            C1945q c1945q2 = c1094b.f3864f;
                                            C6644T c6644t = new C6644T(context2, c1945q2, c1094b.f3861c, c1094b.f3867i, c1094b.f3865g);
                                            int i11 = bundle.containsKey("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE") ? bundle.getInt("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", 0) : (bundle.containsKey("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED") && bundle.getBoolean("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", false)) ? 1 : 0;
                                            boolean z8 = bundle.getBoolean("com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED", false);
                                            if (i11 == 0) {
                                                if (!z8) {
                                                    return;
                                                }
                                                i11 = 0;
                                                z8 = true;
                                            }
                                            String packageName = context2.getPackageName();
                                            Locale locale = Locale.ROOT;
                                            String m8442m = AbstractC5147m.m8442m(packageName, ".client_cast_analytics_data");
                                            c6644t.f26892h = bundle.getLong("com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE") == 0 ? 1 : 2;
                                            C10717n.m17194b(context2);
                                            C10717n m17193a = C10717n.m17193a();
                                            C10350a c10350a = C10350a.f44201e;
                                            m17193a.getClass();
                                            if (c10350a != null) {
                                                c10350a.getClass();
                                                singleton = Collections.unmodifiableSet(C10350a.f44200d);
                                            } else {
                                                singleton = Collections.singleton(new C10296b("proto"));
                                            }
                                            C10127h m17192a = C10712i.m17192a();
                                            c10350a.getClass();
                                            m17192a.f43374n = "cct";
                                            String str3 = c10350a.f44202a;
                                            String str4 = c10350a.f44203b;
                                            if (str4 == null && str3 == null) {
                                                bytes = null;
                                            } else {
                                                if (str4 == null) {
                                                    str4 = "";
                                                }
                                                bytes = AbstractC5147m.m8444o("1$", str3, "\\", str4).getBytes(Charset.forName("UTF-8"));
                                            }
                                            m17192a.f43375o = bytes;
                                            C10712i m16238p = m17192a.m16238p();
                                            C10296b c10296b = new C10296b("proto");
                                            if (!singleton.contains(c10296b)) {
                                                throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", c10296b, singleton));
                                            }
                                            c6644t.f26891g = new C10127h(m16238p, c10296b, m17193a, 7);
                                            if (bundle.containsKey("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE")) {
                                                c6644t.f26889e = Long.valueOf(bundle.getLong("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE"));
                                            }
                                            SharedPreferences sharedPreferences = context2.getApplicationContext().getSharedPreferences(m8442m, 0);
                                            if (i11 != 0) {
                                                C3192l m5577b = C3192l.m5577b();
                                                m5577b.f11531d = new C1727L(c1945q2, new String[]{"com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", "com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON"}, 1);
                                                m5577b.f11528a = new C2961c[]{AbstractC0898z.f3252c};
                                                m5577b.f11529b = false;
                                                m5577b.f11530c = 8426;
                                                c1945q2.m5472c(0, m5577b.m5578a()).m1210b(new C6483m(c6644t, packageName, i11, sharedPreferences));
                                            }
                                            if (z8) {
                                                AbstractC3556s.m6544e(sharedPreferences);
                                                C1930b c1930b2 = C6598H0.f26805i;
                                                synchronized (C6598H0.class) {
                                                    try {
                                                        if (C6598H0.f26807k == null) {
                                                            C6598H0.f26807k = new C6598H0(sharedPreferences, c6644t, packageName);
                                                        }
                                                        c6598h0 = C6598H0.f26807k;
                                                    } catch (Throwable th) {
                                                        throw th;
                                                    }
                                                }
                                                HashSet hashSet = c6598h0.f26813f;
                                                SharedPreferences sharedPreferences2 = c6598h0.f26809b;
                                                String string = sharedPreferences2.getString("feature_usage_sdk_version", null);
                                                String string2 = sharedPreferences2.getString("feature_usage_package_name", null);
                                                hashSet.clear();
                                                HashSet hashSet2 = c6598h0.f26814g;
                                                hashSet2.clear();
                                                c6598h0.f26815h = 0L;
                                                String str5 = C6598H0.f26806j;
                                                boolean equals = str5.equals(string);
                                                String str6 = c6598h0.f26810c;
                                                if (equals && str6.equals(string2)) {
                                                    c6598h0.f26815h = sharedPreferences2.getLong("feature_usage_last_report_time", 0L);
                                                    long currentTimeMillis = System.currentTimeMillis();
                                                    HashSet hashSet3 = new HashSet();
                                                    for (String str7 : sharedPreferences2.getAll().keySet()) {
                                                        if (str7.startsWith("feature_usage_timestamp_")) {
                                                            long j8 = sharedPreferences2.getLong(str7, 0L);
                                                            if (j8 != 0 && currentTimeMillis - j8 > 1209600000) {
                                                                hashSet3.add(str7);
                                                            } else if (str7.startsWith("feature_usage_timestamp_reported_feature_")) {
                                                                EnumC6706i0 m11816b2 = C6598H0.m11816b(str7.substring(41));
                                                                if (m11816b2 != null) {
                                                                    hashSet2.add(m11816b2);
                                                                    hashSet.add(m11816b2);
                                                                }
                                                            } else if (str7.startsWith("feature_usage_timestamp_detected_feature_") && (m11816b = C6598H0.m11816b(str7.substring(41))) != null) {
                                                                hashSet.add(m11816b);
                                                            }
                                                        }
                                                    }
                                                    c6598h0.m11817c(hashSet3);
                                                    AbstractC3556s.m6544e(c6598h0.f26812e);
                                                    AbstractC3556s.m6544e(c6598h0.f26811d);
                                                    c6598h0.f26812e.post(c6598h0.f26811d);
                                                } else {
                                                    HashSet hashSet4 = new HashSet();
                                                    for (String str8 : sharedPreferences2.getAll().keySet()) {
                                                        if (str8.startsWith("feature_usage_timestamp_")) {
                                                            hashSet4.add(str8);
                                                        }
                                                    }
                                                    hashSet4.add("feature_usage_last_report_time");
                                                    c6598h0.m11817c(hashSet4);
                                                    sharedPreferences2.edit().putString("feature_usage_sdk_version", str5).putString("feature_usage_package_name", str6).apply();
                                                }
                                                C6598H0.m11815a(EnumC6706i0.f27103s);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        this.f3845n.getClass();
                                        AbstractC6689e.m11957Z("com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES", (Bundle) obj);
                                        return;
                                }
                            }
                        });
                        C3192l m5577b = C3192l.m5577b();
                        m5577b.f11531d = new C1727L(c1945q, new String[]{"com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES"}, i8);
                        m5577b.f11528a = new C2961c[]{AbstractC0898z.f3253d};
                        m5577b.f11529b = false;
                        m5577b.f11530c = 8427;
                        c1945q.m5472c(0, m5577b.m5578a()).m1210b(new InterfaceC7515c(this) { // from class: F5.C

                            /* renamed from: n */
                            public final /* synthetic */ C1094b f3845n;

                            {
                                this.f3845n = this;
                            }

                            @Override // p283g6.InterfaceC7515c
                            /* renamed from: d */
                            public final void mo2178d(Object obj) {
                                Set singleton;
                                byte[] bytes;
                                C6598H0 c6598h0;
                                EnumC6706i0 m11816b;
                                switch (i10) {
                                    case 0:
                                        C1094b c1094b = this.f3845n;
                                        Bundle bundle = (Bundle) obj;
                                        if (C6644T.f26884j) {
                                            Context context2 = c1094b.f3859a;
                                            C1945q c1945q2 = c1094b.f3864f;
                                            C6644T c6644t = new C6644T(context2, c1945q2, c1094b.f3861c, c1094b.f3867i, c1094b.f3865g);
                                            int i11 = bundle.containsKey("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE") ? bundle.getInt("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", 0) : (bundle.containsKey("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED") && bundle.getBoolean("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", false)) ? 1 : 0;
                                            boolean z8 = bundle.getBoolean("com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED", false);
                                            if (i11 == 0) {
                                                if (!z8) {
                                                    return;
                                                }
                                                i11 = 0;
                                                z8 = true;
                                            }
                                            String packageName = context2.getPackageName();
                                            Locale locale = Locale.ROOT;
                                            String m8442m = AbstractC5147m.m8442m(packageName, ".client_cast_analytics_data");
                                            c6644t.f26892h = bundle.getLong("com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE") == 0 ? 1 : 2;
                                            C10717n.m17194b(context2);
                                            C10717n m17193a = C10717n.m17193a();
                                            C10350a c10350a = C10350a.f44201e;
                                            m17193a.getClass();
                                            if (c10350a != null) {
                                                c10350a.getClass();
                                                singleton = Collections.unmodifiableSet(C10350a.f44200d);
                                            } else {
                                                singleton = Collections.singleton(new C10296b("proto"));
                                            }
                                            C10127h m17192a = C10712i.m17192a();
                                            c10350a.getClass();
                                            m17192a.f43374n = "cct";
                                            String str3 = c10350a.f44202a;
                                            String str4 = c10350a.f44203b;
                                            if (str4 == null && str3 == null) {
                                                bytes = null;
                                            } else {
                                                if (str4 == null) {
                                                    str4 = "";
                                                }
                                                bytes = AbstractC5147m.m8444o("1$", str3, "\\", str4).getBytes(Charset.forName("UTF-8"));
                                            }
                                            m17192a.f43375o = bytes;
                                            C10712i m16238p = m17192a.m16238p();
                                            C10296b c10296b = new C10296b("proto");
                                            if (!singleton.contains(c10296b)) {
                                                throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", c10296b, singleton));
                                            }
                                            c6644t.f26891g = new C10127h(m16238p, c10296b, m17193a, 7);
                                            if (bundle.containsKey("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE")) {
                                                c6644t.f26889e = Long.valueOf(bundle.getLong("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE"));
                                            }
                                            SharedPreferences sharedPreferences = context2.getApplicationContext().getSharedPreferences(m8442m, 0);
                                            if (i11 != 0) {
                                                C3192l m5577b2 = C3192l.m5577b();
                                                m5577b2.f11531d = new C1727L(c1945q2, new String[]{"com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", "com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON"}, 1);
                                                m5577b2.f11528a = new C2961c[]{AbstractC0898z.f3252c};
                                                m5577b2.f11529b = false;
                                                m5577b2.f11530c = 8426;
                                                c1945q2.m5472c(0, m5577b2.m5578a()).m1210b(new C6483m(c6644t, packageName, i11, sharedPreferences));
                                            }
                                            if (z8) {
                                                AbstractC3556s.m6544e(sharedPreferences);
                                                C1930b c1930b2 = C6598H0.f26805i;
                                                synchronized (C6598H0.class) {
                                                    try {
                                                        if (C6598H0.f26807k == null) {
                                                            C6598H0.f26807k = new C6598H0(sharedPreferences, c6644t, packageName);
                                                        }
                                                        c6598h0 = C6598H0.f26807k;
                                                    } catch (Throwable th) {
                                                        throw th;
                                                    }
                                                }
                                                HashSet hashSet = c6598h0.f26813f;
                                                SharedPreferences sharedPreferences2 = c6598h0.f26809b;
                                                String string = sharedPreferences2.getString("feature_usage_sdk_version", null);
                                                String string2 = sharedPreferences2.getString("feature_usage_package_name", null);
                                                hashSet.clear();
                                                HashSet hashSet2 = c6598h0.f26814g;
                                                hashSet2.clear();
                                                c6598h0.f26815h = 0L;
                                                String str5 = C6598H0.f26806j;
                                                boolean equals = str5.equals(string);
                                                String str6 = c6598h0.f26810c;
                                                if (equals && str6.equals(string2)) {
                                                    c6598h0.f26815h = sharedPreferences2.getLong("feature_usage_last_report_time", 0L);
                                                    long currentTimeMillis = System.currentTimeMillis();
                                                    HashSet hashSet3 = new HashSet();
                                                    for (String str7 : sharedPreferences2.getAll().keySet()) {
                                                        if (str7.startsWith("feature_usage_timestamp_")) {
                                                            long j8 = sharedPreferences2.getLong(str7, 0L);
                                                            if (j8 != 0 && currentTimeMillis - j8 > 1209600000) {
                                                                hashSet3.add(str7);
                                                            } else if (str7.startsWith("feature_usage_timestamp_reported_feature_")) {
                                                                EnumC6706i0 m11816b2 = C6598H0.m11816b(str7.substring(41));
                                                                if (m11816b2 != null) {
                                                                    hashSet2.add(m11816b2);
                                                                    hashSet.add(m11816b2);
                                                                }
                                                            } else if (str7.startsWith("feature_usage_timestamp_detected_feature_") && (m11816b = C6598H0.m11816b(str7.substring(41))) != null) {
                                                                hashSet.add(m11816b);
                                                            }
                                                        }
                                                    }
                                                    c6598h0.m11817c(hashSet3);
                                                    AbstractC3556s.m6544e(c6598h0.f26812e);
                                                    AbstractC3556s.m6544e(c6598h0.f26811d);
                                                    c6598h0.f26812e.post(c6598h0.f26811d);
                                                } else {
                                                    HashSet hashSet4 = new HashSet();
                                                    for (String str8 : sharedPreferences2.getAll().keySet()) {
                                                        if (str8.startsWith("feature_usage_timestamp_")) {
                                                            hashSet4.add(str8);
                                                        }
                                                    }
                                                    hashSet4.add("feature_usage_last_report_time");
                                                    c6598h0.m11817c(hashSet4);
                                                    sharedPreferences2.edit().putString("feature_usage_sdk_version", str5).putString("feature_usage_package_name", str6).apply();
                                                }
                                                C6598H0.m11815a(EnumC6706i0.f27103s);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        this.f3845n.getClass();
                                        AbstractC6689e.m11957Z("com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES", (Bundle) obj);
                                        return;
                                }
                            }
                        });
                    } catch (RemoteException e3) {
                        throw new IllegalStateException("Failed to call addAppVisibilityListener", e3);
                    }
                } catch (RemoteException e8) {
                    throw new IllegalStateException("Failed to call getSessionManagerImpl", e8);
                }
            } catch (RemoteException e9) {
                throw new IllegalStateException("Failed to call getDiscoveryManagerImpl", e9);
            }
        } catch (RemoteException e10) {
            throw new IllegalStateException("Failed to call newCastContextImpl", e10);
        }
    }

    /* renamed from: b */
    public static C1094b m2205b(Context context) {
        AbstractC3556s.m6541b();
        if (f3858m == null) {
            synchronized (f3857l) {
                if (f3858m == null) {
                    Context applicationContext = context.getApplicationContext();
                    DefaultCastOptionsProvider m2206c = m2206c(applicationContext);
                    C1095c castOptions = m2206c.getCastOptions(applicationContext);
                    C1945q c1945q = new C1945q(applicationContext, C1945q.f7017j, InterfaceC3083b.f11095a, C3086e.f11097c);
                    try {
                        f3858m = new C1094b(applicationContext, castOptions, m2206c.getAdditionalSessionProviders(applicationContext), new BinderC6737q(applicationContext, C12068C.m19245d(applicationContext), castOptions, c1945q), c1945q);
                    } catch (C1097e e3) {
                        throw new RuntimeException(e3);
                    }
                }
            }
        }
        return f3858m;
    }

    /* renamed from: c */
    public static DefaultCastOptionsProvider m2206c(Context context) {
        C4803b m7959a;
        try {
            m7959a = C4804c.m7959a(context);
        } catch (PackageManager.NameNotFoundException | ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | NullPointerException | InvocationTargetException e3) {
            e = e3;
        }
        try {
            Bundle bundle = m7959a.f19059m.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle == null) {
                f3856k.m3978c(new Object[0]);
            }
            String string = bundle.getString("com.google.android.gms.cast.framework.OPTIONS_PROVIDER_CLASS_NAME");
            if (string != null) {
                return (DefaultCastOptionsProvider) Class.forName(string).asSubclass(DefaultCastOptionsProvider.class).getDeclaredConstructor(null).newInstance(null);
            }
            throw new IllegalStateException("The fully qualified name of the implementation of OptionsProvider must be provided as a metadata in the AndroidManifest.xml with key com.google.android.gms.cast.framework.OPTIONS_PROVIDER_CLASS_NAME.");
        } catch (ClassNotFoundException e8) {
            e = e8;
            throw new IllegalStateException("Failed to initialize CastContext.", e);
        } catch (IllegalAccessException e9) {
            e = e9;
            throw new IllegalStateException("Failed to initialize CastContext.", e);
        } catch (InstantiationException e10) {
            e = e10;
            throw new IllegalStateException("Failed to initialize CastContext.", e);
        } catch (NoSuchMethodException e11) {
            e = e11;
            throw new IllegalStateException("Failed to initialize CastContext.", e);
        } catch (NullPointerException e12) {
            e = e12;
            throw new IllegalStateException("Failed to initialize CastContext.", e);
        } catch (InvocationTargetException e13) {
            e = e13;
            throw new IllegalStateException("Failed to initialize CastContext.", e);
        }
    }

    /* renamed from: a */
    public final C12104p m2207a() {
        AbstractC3556s.m6541b();
        try {
            C1105m c1105m = (C1105m) this.f3860b;
            Parcel m9626D0 = c1105m.m9626D0(c1105m.m9630k0(), 1);
            Bundle bundle = (Bundle) AbstractC6753u.m12044a(m9626D0, Bundle.CREATOR);
            m9626D0.recycle();
            return C12104p.m19329b(bundle);
        } catch (RemoteException e3) {
            f3856k.m3976a(e3, "Unable to call %s on %s.", "getMergedSelectorAsBundle", InterfaceC1107o.class.getSimpleName());
            return null;
        }
    }
}
