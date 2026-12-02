package p091K4;

import android.content.Context;
import android.content.SharedPreferences;
import com.anilili.MiruroApp;
import java.util.Locale;
import p109M4.C3057n0;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p304j$.util.concurrent.ConcurrentHashMap;
import p340m7.C10207e;
import p349o.AbstractC10303E;

/* renamed from: K4.R4 */
/* loaded from: classes.dex */
public abstract class AbstractC2235R4 {

    /* renamed from: a */
    public static volatile SharedPreferences f8113a;

    /* renamed from: b */
    public static volatile String f8114b;

    /* renamed from: c */
    public static volatile Context f8115c;

    /* renamed from: d */
    public static final ConcurrentHashMap f8116d = new ConcurrentHashMap();

    /* renamed from: a */
    public static void m4390a(String str) {
        SharedPreferences.Editor edit;
        SharedPreferences.Editor remove;
        SharedPreferences.Editor remove2;
        SharedPreferences.Editor remove3;
        AbstractC5444k.m9028h(str, "host");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        f8116d.remove(lowerCase);
        SharedPreferences sharedPreferences = f8113a;
        if (sharedPreferences != null && (edit = sharedPreferences.edit()) != null && (remove = edit.remove(lowerCase.concat(".cookie"))) != null && (remove2 = remove.remove(lowerCase.concat(".agent"))) != null && (remove3 = remove2.remove(lowerCase.concat(".earned"))) != null) {
            remove3.apply();
        }
        C3057n0.m5402f(C3057n0.f11008a, "cloudflare", "cloudflare.clearance.dropped", AbstractC10303E.m16471y("host", lowerCase), 8);
    }

    /* renamed from: b */
    public static void m4391b(MiruroApp miruroApp, C10207e c10207e) {
        AbstractC5444k.m9028h(c10207e, "scope");
        Context applicationContext = miruroApp.getApplicationContext();
        f8115c = applicationContext;
        AbstractC7635F.m13243x(c10207e, AbstractC7655P.f31476b, null, new C2222Q4(applicationContext, null), 2);
    }
}
