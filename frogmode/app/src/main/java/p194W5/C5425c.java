package p194W5;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import p051F7.C1160c;
import p055G2.C1228m;
import p101L5.C2963e;
import p185V5.BinderC5038b;
import p185V5.InterfaceC5037a;

/* renamed from: W5.c */
/* loaded from: classes3.dex */
public final class C5425c {

    /* renamed from: c */
    public static Boolean f22060c = null;

    /* renamed from: d */
    public static String f22061d = null;

    /* renamed from: e */
    public static boolean f22062e = false;

    /* renamed from: f */
    public static int f22063f = -1;

    /* renamed from: g */
    public static Boolean f22064g;

    /* renamed from: k */
    public static C5431i f22068k;

    /* renamed from: l */
    public static C5432j f22069l;

    /* renamed from: a */
    public final Context f22070a;

    /* renamed from: h */
    public static final ThreadLocal f22065h = new ThreadLocal();

    /* renamed from: i */
    public static final C1160c f22066i = new C1160c(2);

    /* renamed from: j */
    public static final C5429g f22067j = new C5429g(0);

    /* renamed from: b */
    public static final C5429g f22059b = new C5429g(1);

    public C5425c(Context context) {
        this.f22070a = context;
    }

    /* renamed from: a */
    public static C5425c m8884a(C5429g c5429g, Context context, String str) {
        long j8;
        long j9;
        C5425c c5425c;
        Boolean bool;
        InterfaceC5037a m9001R1;
        C5425c c5425c2;
        C5432j c5432j;
        InterfaceC5037a m9005R1;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new C5424b("null application Context");
        }
        ThreadLocal threadLocal = f22065h;
        C5430h c5430h = (C5430h) threadLocal.get();
        C5430h c5430h2 = new C5430h();
        threadLocal.set(c5430h2);
        C1160c c1160c = f22066i;
        Long l8 = (Long) c1160c.get();
        long longValue = l8.longValue();
        try {
            j9 = 0;
            try {
                c1160c.set(Long.valueOf(SystemClock.elapsedRealtime()));
                C1228m m8999x0 = c5429g.m8999x0(f22067j, context, str);
                int i8 = m8999x0.f4216a;
                j8 = longValue;
                try {
                    Log.i("DynamiteModule", "Considering local module " + str + ":" + i8 + " and remote module " + str + ":" + m8999x0.f4217b);
                    int i9 = m8999x0.f4218c;
                    if (i9 != 0) {
                        if (i9 == -1) {
                            if (m8999x0.f4216a != 0) {
                                i9 = -1;
                            }
                        }
                        boolean z8 = true;
                        if (i9 != 1 || m8999x0.f4217b != 0) {
                            if (i9 == -1) {
                                Log.i("DynamiteModule", "Selected local version of ".concat(str));
                                c5425c = new C5425c(applicationContext);
                            } else {
                                if (i9 != 1) {
                                    throw new C5424b("VersionPolicy returned invalid code:" + i9);
                                }
                                try {
                                    int i10 = m8999x0.f4217b;
                                    try {
                                        synchronized (C5425c.class) {
                                            if (!m8887d(context)) {
                                                throw new C5424b("Remote loading disabled");
                                            }
                                            bool = f22060c;
                                        }
                                        if (bool == null) {
                                            throw new C5424b("Failed to determine which loading route to use.");
                                        }
                                        if (bool.booleanValue()) {
                                            Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i10);
                                            synchronized (C5425c.class) {
                                                c5432j = f22069l;
                                            }
                                            if (c5432j == null) {
                                                throw new C5424b("DynamiteLoaderV2 was not cached.");
                                            }
                                            C5430h c5430h3 = (C5430h) threadLocal.get();
                                            if (c5430h3 == null || c5430h3.f22084a == null) {
                                                throw new C5424b("No result cursor");
                                            }
                                            Context applicationContext2 = context.getApplicationContext();
                                            Cursor cursor = c5430h3.f22084a;
                                            new BinderC5038b(null);
                                            synchronized (C5425c.class) {
                                                if (f22063f < 2) {
                                                    z8 = false;
                                                }
                                            }
                                            if (z8) {
                                                Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                                                m9005R1 = c5432j.m9006S1(new BinderC5038b(applicationContext2), str, i10, new BinderC5038b(cursor));
                                            } else {
                                                Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                                m9005R1 = c5432j.m9005R1(new BinderC5038b(applicationContext2), str, i10, new BinderC5038b(cursor));
                                            }
                                            Context context2 = (Context) BinderC5038b.m8219R1(m9005R1);
                                            if (context2 == null) {
                                                throw new C5424b("Failed to get module context");
                                            }
                                            c5425c2 = new C5425c(context2);
                                        } else {
                                            Log.i("DynamiteModule", "Selected remote version of " + str + ", version >= " + i10);
                                            C5431i m8888e = m8888e(context);
                                            if (m8888e == null) {
                                                throw new C5424b("Failed to create IDynamiteLoader.");
                                            }
                                            Parcel m9629W = m8888e.m9629W(m8888e.m9630k0(), 6);
                                            int readInt = m9629W.readInt();
                                            m9629W.recycle();
                                            if (readInt >= 3) {
                                                C5430h c5430h4 = (C5430h) threadLocal.get();
                                                if (c5430h4 == null) {
                                                    throw new C5424b("No cached result cursor holder");
                                                }
                                                m9001R1 = m8888e.m9002S1(new BinderC5038b(context), str, i10, new BinderC5038b(c5430h4.f22084a));
                                            } else if (readInt == 2) {
                                                Log.w("DynamiteModule", "IDynamite loader version = 2");
                                                m9001R1 = m8888e.m9003T1(new BinderC5038b(context), str, i10);
                                            } else {
                                                Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                                m9001R1 = m8888e.m9001R1(new BinderC5038b(context), str, i10);
                                            }
                                            Object m8219R1 = BinderC5038b.m8219R1(m9001R1);
                                            if (m8219R1 == null) {
                                                throw new C5424b("Failed to load remote module.");
                                            }
                                            c5425c2 = new C5425c((Context) m8219R1);
                                        }
                                        c5425c = c5425c2;
                                    } catch (C5424b e3) {
                                        throw e3;
                                    } catch (RemoteException e8) {
                                        throw new C5424b("Failed to load remote module.", e8);
                                    } catch (Throwable th) {
                                        throw new C5424b("Failed to load remote module.", th);
                                    }
                                } catch (C5424b e9) {
                                    Log.w("DynamiteModule", "Failed to load remote module: " + e9.getMessage());
                                    int i11 = m8999x0.f4216a;
                                    if (i11 != 0) {
                                        C1228m c1228m = new C1228m();
                                        c1228m.f4217b = 0;
                                        c1228m.f4216a = i11;
                                        if (i11 != 0) {
                                            c1228m.f4218c = -1;
                                        }
                                        if (c1228m.f4218c == -1) {
                                            Log.i("DynamiteModule", "Selected local version of ".concat(str));
                                            c5425c = new C5425c(applicationContext);
                                        }
                                    }
                                    throw new C5424b("Remote load failed. No local fallback found.", e9);
                                }
                            }
                            if (j8 == 0) {
                                f22066i.remove();
                            } else {
                                f22066i.set(l8);
                            }
                            Cursor cursor2 = c5430h2.f22084a;
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            f22065h.set(c5430h);
                            return c5425c;
                        }
                    }
                    throw new C5424b("No acceptable module " + str + " found. Local version is " + m8999x0.f4216a + " and remote version is " + m8999x0.f4217b + ".");
                } catch (Throwable th2) {
                    th = th2;
                    if (j8 == j9) {
                        f22066i.remove();
                    } else {
                        f22066i.set(l8);
                    }
                    Cursor cursor3 = c5430h2.f22084a;
                    if (cursor3 != null) {
                        cursor3.close();
                    }
                    f22065h.set(c5430h);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                j8 = longValue;
            }
        } catch (Throwable th4) {
            th = th4;
            j8 = longValue;
            j9 = 0;
        }
    }

    /* renamed from: b */
    public static int m8885b(Context context, String str, boolean z8, boolean z9) {
        Throwable th;
        Exception exc;
        boolean z10;
        try {
            try {
                boolean z11 = true;
                Cursor query = context.getContentResolver().query(new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z8 ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartTime", String.valueOf(((Long) f22066i.get()).longValue())).build(), null, null, null, null);
                if (query != null) {
                    try {
                        if (query.moveToFirst()) {
                            boolean z12 = false;
                            int i8 = query.getInt(0);
                            if (i8 > 0) {
                                synchronized (C5425c.class) {
                                    try {
                                        f22061d = query.getString(2);
                                        int columnIndex = query.getColumnIndex("loaderVersion");
                                        if (columnIndex >= 0) {
                                            f22063f = query.getInt(columnIndex);
                                        }
                                        int columnIndex2 = query.getColumnIndex("disableStandaloneDynamiteLoader2");
                                        if (columnIndex2 >= 0) {
                                            z10 = query.getInt(columnIndex2) != 0;
                                            f22062e = z10;
                                        } else {
                                            z10 = false;
                                        }
                                    } catch (Throwable th2) {
                                        throw th2;
                                    }
                                }
                                C5430h c5430h = (C5430h) f22065h.get();
                                if (c5430h == null || c5430h.f22084a != null) {
                                    z11 = false;
                                } else {
                                    c5430h.f22084a = query;
                                }
                                r1 = z11 ? null : query;
                                z12 = z10;
                            } else {
                                r1 = query;
                            }
                            if (z9 && z12) {
                                throw new C5424b("forcing fallback to container DynamiteLoader impl");
                            }
                            if (r1 != null) {
                                r1.close();
                            }
                            return i8;
                        }
                    } catch (Exception e3) {
                        exc = e3;
                        if (exc instanceof C5424b) {
                            throw exc;
                        }
                        throw new C5424b("V2 version check failed: " + exc.getMessage(), exc);
                    } catch (Throwable th3) {
                        r1 = query;
                        th = th3;
                        if (r1 == null) {
                            throw th;
                        }
                        r1.close();
                        throw th;
                    }
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new C5424b("Failed to connect to dynamite module ContentResolver.");
            } catch (Exception e8) {
                exc = e8;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* renamed from: c */
    public static void m8886c(ClassLoader classLoader) {
        try {
            C5432j c5432j = null;
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder != null) {
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                if (queryLocalInterface instanceof C5432j) {
                    c5432j = (C5432j) queryLocalInterface;
                } else {
                    try {
                        c5432j = new C5432j(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2", 1);
                    } catch (IllegalAccessException e3) {
                        e = e3;
                        throw new C5424b("Failed to instantiate dynamite loader", e);
                    } catch (InstantiationException e8) {
                        e = e8;
                        throw new C5424b("Failed to instantiate dynamite loader", e);
                    } catch (NoSuchMethodException e9) {
                        e = e9;
                        throw new C5424b("Failed to instantiate dynamite loader", e);
                    } catch (InvocationTargetException e10) {
                        e = e10;
                        throw new C5424b("Failed to instantiate dynamite loader", e);
                    }
                }
            }
            f22069l = c5432j;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e11) {
            e = e11;
        }
    }

    /* renamed from: d */
    public static boolean m8887d(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(f22064g)) {
            return true;
        }
        boolean z8 = false;
        if (f22064g == null) {
            ProviderInfo resolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", 0);
            if (C2963e.f10704b.m5242b(context, 10000000) == 0 && resolveContentProvider != null && "com.google.android.gms".equals(resolveContentProvider.packageName)) {
                z8 = true;
            }
            f22064g = Boolean.valueOf(z8);
            if (z8 && (applicationInfo = resolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                f22062e = true;
            }
        }
        if (!z8) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z8;
    }

    /* renamed from: e */
    public static C5431i m8888e(Context context) {
        C5431i c5431i;
        synchronized (C5425c.class) {
            C5431i c5431i2 = f22068k;
            if (c5431i2 != null) {
                return c5431i2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    c5431i = null;
                } else {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    c5431i = queryLocalInterface instanceof C5431i ? (C5431i) queryLocalInterface : new C5431i(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader", 1);
                }
                if (c5431i != null) {
                    f22068k = c5431i;
                    return c5431i;
                }
            } catch (Exception e3) {
                Log.e("DynamiteModule", "Failed to load IDynamiteLoader from GmsCore: " + e3.getMessage());
            }
            return null;
        }
    }
}
