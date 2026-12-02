package p258d6;

import android.content.Context;
import android.util.Log;
import java.lang.reflect.Method;
import org.chromium.net.ApiVersion;
import p101L5.C2963e;
import p101L5.C2964f;
import p101L5.C2965g;
import p134P5.AbstractC3556s;
import p194W5.C5424b;
import p194W5.C5425c;

/* renamed from: d6.a */
/* loaded from: classes3.dex */
public abstract class AbstractC6889a {

    /* renamed from: a */
    public static final C2963e f27672a = C2963e.f10704b;

    /* renamed from: b */
    public static final Object f27673b = new Object();

    /* renamed from: c */
    public static C5425c f27674c = null;

    /* renamed from: d */
    public static String f27675d = "0";

    /* renamed from: a */
    public static boolean m12187a() {
        C5425c c5425c;
        synchronized (f27673b) {
            c5425c = f27674c;
        }
        return c5425c != null;
    }

    /* renamed from: b */
    public static void m12188b(Context context) {
        synchronized (f27673b) {
            try {
                if (m12187a()) {
                    return;
                }
                AbstractC3556s.m6545f(context, "Context must not be null");
                ClassLoader classLoader = AbstractC6889a.class.getClassLoader();
                AbstractC3556s.m6544e(classLoader);
                try {
                    classLoader.loadClass("org.chromium.net.CronetEngine");
                    int apiLevel = ApiVersion.getApiLevel();
                    C2963e c2963e = f27672a;
                    c2963e.getClass();
                    C2963e.m5240c(context);
                    try {
                        C5425c m8884a = C5425c.m8884a(C5425c.f22059b, context, "com.google.android.gms.cronet_dynamite");
                        try {
                            Class<?> loadClass = m8884a.f22070a.getClassLoader().loadClass("org.chromium.net.impl.ImplVersion");
                            if (loadClass.getClassLoader() == AbstractC6889a.class.getClassLoader()) {
                                Log.e("a", "ImplVersion class is missing from Cronet module.");
                                throw new C2964f();
                            }
                            Method method = loadClass.getMethod("getApiLevel", null);
                            Method method2 = loadClass.getMethod("getCronetVersion", null);
                            Integer num = (Integer) method.invoke(null, null);
                            AbstractC3556s.m6544e(num);
                            int intValue = num.intValue();
                            String str = (String) method2.invoke(null, null);
                            AbstractC3556s.m6544e(str);
                            f27675d = str;
                            if (apiLevel <= intValue) {
                                f27674c = m8884a;
                                return;
                            }
                            if (c2963e.m5241a(2, context, "cr") == null) {
                                Log.e("a", "Unable to fetch error resolution intent");
                                throw new C2964f();
                            }
                            String str2 = f27675d;
                            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 174);
                            sb.append("Google Play Services update is required. The API Level of the client is ");
                            sb.append(apiLevel);
                            sb.append(". The API Level of the implementation is ");
                            sb.append(intValue);
                            sb.append(". The Cronet implementation version is ");
                            sb.append(str2);
                            throw new C2965g(sb.toString());
                        } catch (Exception e3) {
                            Log.e("a", "Unable to read Cronet version from the Cronet module ", e3);
                            throw ((C2964f) new C2964f().initCause(e3));
                        }
                    } catch (C5424b e8) {
                        Log.e("a", "Unable to load Cronet module", e8);
                        throw ((C2964f) new C2964f().initCause(e8));
                    }
                } catch (ClassNotFoundException e9) {
                    Log.e("a", "Cronet API is not available. Have you included all required dependencies?");
                    throw ((C2964f) new C2964f().initCause(e9));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
