package p134P5;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.frogmode.skeleton.R;
import java.util.Locale;
import org.chromium.net.UrlRequest;
import p101L5.AbstractC2966h;
import p176U5.C4804c;
import p222a.AbstractC5852a;
import p307j1.AbstractC8900l;
import p360p1.C10555e;
import p360p1.C10558h;
import p384s.C10817H;
import p442z0.AbstractC12295c;

/* renamed from: P5.l */
/* loaded from: classes3.dex */
public abstract class AbstractC3549l {

    /* renamed from: a */
    public static final C10817H f12891a = new C10817H(0);

    /* renamed from: b */
    public static Locale f12892b;

    /* renamed from: a */
    public static String m6529a(Context context) {
        String packageName = context.getPackageName();
        try {
            Context context2 = C4804c.m7959a(context).f19059m;
            return context2.getPackageManager().getApplicationLabel(context2.getPackageManager().getApplicationInfo(packageName, 0)).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            return TextUtils.isEmpty(str) ? packageName : str;
        }
    }

    /* renamed from: b */
    public static String m6530b(Context context, int i8) {
        Resources resources = context.getResources();
        String m6529a = m6529a(context);
        if (i8 == 1) {
            return resources.getString(R.string.common_google_play_services_install_text, m6529a);
        }
        if (i8 == 2) {
            return AbstractC5852a.m9646I(context) ? resources.getString(R.string.common_google_play_services_wear_update_text) : resources.getString(R.string.common_google_play_services_update_text, m6529a);
        }
        if (i8 == 3) {
            return resources.getString(R.string.common_google_play_services_enable_text, m6529a);
        }
        if (i8 == 5) {
            return m6532d(context, "common_google_play_services_invalid_account_text", m6529a);
        }
        if (i8 == 7) {
            return m6532d(context, "common_google_play_services_network_error_text", m6529a);
        }
        if (i8 == 9) {
            return resources.getString(R.string.common_google_play_services_unsupported_text, m6529a);
        }
        if (i8 == 20) {
            return m6532d(context, "common_google_play_services_restricted_profile_text", m6529a);
        }
        switch (i8) {
            case 16:
                return m6532d(context, "common_google_play_services_api_unavailable_text", m6529a);
            case 17:
                return m6532d(context, "common_google_play_services_sign_in_failed_text", m6529a);
            case 18:
                return resources.getString(R.string.common_google_play_services_updating_text, m6529a);
            default:
                return resources.getString(R.string.common_google_play_services_unknown_issue, m6529a);
        }
    }

    /* renamed from: c */
    public static String m6531c(Context context, int i8) {
        Resources resources = context.getResources();
        switch (i8) {
            case 1:
                return resources.getString(R.string.common_google_play_services_install_title);
            case 2:
                return resources.getString(R.string.common_google_play_services_update_title);
            case 3:
                return resources.getString(R.string.common_google_play_services_enable_title);
            case 4:
            case 6:
            case 18:
                return null;
            case 5:
                Log.e("GoogleApiAvailability", "An invalid account was specified when connecting. Please provide a valid account.");
                return m6533e(context, "common_google_play_services_invalid_account_title");
            case 7:
                Log.e("GoogleApiAvailability", "Network error occurred. Please retry request later.");
                return m6533e(context, "common_google_play_services_network_error_title");
            case 8:
                Log.e("GoogleApiAvailability", "Internal error occurred. Please see logs for detailed information");
                return null;
            case 9:
                Log.e("GoogleApiAvailability", "Google Play services is invalid. Cannot recover.");
                return null;
            case 10:
                Log.e("GoogleApiAvailability", "Developer error occurred. Please see logs for detailed information");
                return null;
            case 11:
                Log.e("GoogleApiAvailability", "The application is not licensed to the user.");
                return null;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
            case AbstractC12295c.f51960e /* 15 */:
            case 19:
            default:
                Log.e("GoogleApiAvailability", "Unexpected error code " + i8);
                return null;
            case 16:
                Log.e("GoogleApiAvailability", "One of the API components you attempted to connect to is not available.");
                return null;
            case 17:
                Log.e("GoogleApiAvailability", "The specified account could not be signed in.");
                return m6533e(context, "common_google_play_services_sign_in_failed_title");
            case 20:
                Log.e("GoogleApiAvailability", "The current user profile is restricted and could not use authenticated features.");
                return m6533e(context, "common_google_play_services_restricted_profile_title");
        }
    }

    /* renamed from: d */
    public static String m6532d(Context context, String str, String str2) {
        Resources resources = context.getResources();
        String m6533e = m6533e(context, str);
        if (m6533e == null) {
            m6533e = resources.getString(R.string.common_google_play_services_unknown_issue);
        }
        return String.format(resources.getConfiguration().locale, m6533e, str2);
    }

    /* renamed from: e */
    public static String m6533e(Context context, String str) {
        Resources resources;
        C10817H c10817h = f12891a;
        synchronized (c10817h) {
            try {
                Configuration configuration = context.getResources().getConfiguration();
                Locale locale = (Build.VERSION.SDK_INT >= 24 ? new C10555e(new C10558h(AbstractC8900l.m14812e(configuration))) : C10555e.m17072a(configuration.locale)).f44730a.get(0);
                if (!locale.equals(f12892b)) {
                    c10817h.clear();
                    f12892b = locale;
                }
                String str2 = (String) c10817h.get(str);
                if (str2 != null) {
                    return str2;
                }
                int i8 = AbstractC2966h.f10707c;
                try {
                    resources = context.getPackageManager().getResourcesForApplication("com.google.android.gms");
                } catch (PackageManager.NameNotFoundException unused) {
                    resources = null;
                }
                if (resources != null) {
                    int identifier = resources.getIdentifier(str, "string", "com.google.android.gms");
                    if (identifier == 0) {
                        Log.w("GoogleApiAvailability", "Missing resource: ".concat(str));
                    } else {
                        String string = resources.getString(identifier);
                        if (!TextUtils.isEmpty(string)) {
                            f12891a.put(str, string);
                            return string;
                        }
                        Log.w("GoogleApiAvailability", "Got empty resource: ".concat(str));
                    }
                }
                return null;
            } finally {
            }
        }
    }
}
