package p101L5;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.frogmode.skeleton.R;
import com.google.android.gms.common.GooglePlayServicesIncorrectManifestValueException;
import com.google.android.gms.common.GooglePlayServicesMissingManifestValueException;
import java.util.Iterator;
import p008B.AbstractC0203L;
import p134P5.AbstractC3556s;
import p176U5.C4803b;
import p176U5.C4804c;
import p188W.AbstractC5147m;
import p222a.AbstractC5852a;

/* renamed from: L5.e */
/* loaded from: classes3.dex */
public class C2963e {

    /* renamed from: a */
    public static final int f10703a;

    /* renamed from: b */
    public static final C2963e f10704b;

    static {
        int i8 = AbstractC2966h.f10707c;
        f10703a = 12451000;
        f10704b = new C2963e();
    }

    /* renamed from: c */
    public static void m5240c(Context context) {
        int i8 = AbstractC2966h.f10707c;
        C2963e c2963e = f10704b;
        int m5242b = c2963e.m5242b(context, 11925000);
        if (m5242b != 0) {
            Intent m5241a = c2963e.m5241a(m5242b, context, "e");
            Log.e("GooglePlayServicesUtil", "GooglePlayServices not available due to error " + m5242b);
            if (m5241a != null) {
                throw new C2965g("Google Play Services not available");
            }
            throw new C2964f();
        }
    }

    /* renamed from: a */
    public Intent m5241a(int i8, Context context, String str) {
        if (i8 != 1 && i8 != 2) {
            if (i8 != 3) {
                return null;
            }
            Uri fromParts = Uri.fromParts("package", "com.google.android.gms", null);
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(fromParts);
            return intent;
        }
        if (context != null && AbstractC5852a.m9646I(context)) {
            Intent intent2 = new Intent("com.google.android.clockwork.home.UPDATE_ANDROID_WEAR_ACTION");
            intent2.setPackage("com.google.android.wearable.app");
            return intent2;
        }
        StringBuilder sb = new StringBuilder("gcore_");
        sb.append(f10703a);
        sb.append("-");
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
        }
        sb.append("-");
        if (context != null) {
            sb.append(context.getPackageName());
        }
        sb.append("-");
        if (context != null) {
            try {
                C4803b m7959a = C4804c.m7959a(context);
                sb.append(m7959a.f19059m.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        String sb2 = sb.toString();
        Intent intent3 = new Intent("android.intent.action.VIEW");
        Uri.Builder appendQueryParameter = Uri.parse("market://details").buildUpon().appendQueryParameter("id", "com.google.android.gms");
        if (!TextUtils.isEmpty(sb2)) {
            appendQueryParameter.appendQueryParameter("pcampaignid", sb2);
        }
        intent3.setData(appendQueryParameter.build());
        intent3.setPackage("com.android.vending");
        intent3.addFlags(524288);
        return intent3;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01eb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01ec A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01af  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int m5242b(Context context, int i8) {
        boolean z8;
        PackageInfo packageInfo;
        Bundle bundle;
        boolean z9 = false;
        int i9 = AbstractC2966h.f10707c;
        try {
            context.getResources().getString(R.string.common_google_play_services_unknown_issue);
        } catch (Throwable unused) {
            Log.e("GooglePlayServicesUtil", "The Google Play services resources were not found. Check your project configuration to ensure that the resources are included.");
        }
        if (!"com.google.android.gms".equals(context.getPackageName()) && !AbstractC2966h.f10706b.get()) {
            synchronized (AbstractC3556s.f12912a) {
                try {
                    if (!AbstractC3556s.f12913b) {
                        AbstractC3556s.f12913b = true;
                        try {
                            bundle = C4804c.m7959a(context).f19059m.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                        } catch (PackageManager.NameNotFoundException e3) {
                            Log.wtf("MetadataValueReader", "This should never happen.", e3);
                        }
                        if (bundle != null) {
                            bundle.getString("com.google.app.id");
                            AbstractC3556s.f12914c = bundle.getInt("com.google.android.gms.version");
                        }
                    }
                } finally {
                }
            }
            int i10 = AbstractC3556s.f12914c;
            if (i10 == 0) {
                throw new GooglePlayServicesMissingManifestValueException();
            }
            if (i10 != 12451000) {
                throw new GooglePlayServicesIncorrectManifestValueException(AbstractC0203L.m510k(f10703a, i10, "The meta-data tag in your app's AndroidManifest.xml does not have the right value.  Expected ", " but found ", ".  You must have the following declaration within the <application> element:     <meta-data android:name=\"com.google.android.gms.version\" android:value=\"@integer/google_play_services_version\" />"));
            }
        }
        if (!AbstractC5852a.m9646I(context)) {
            if (AbstractC5852a.f23075m == null) {
                AbstractC5852a.f23075m = Boolean.valueOf(context.getPackageManager().hasSystemFeature("android.hardware.type.iot") || context.getPackageManager().hasSystemFeature("android.hardware.type.embedded"));
            }
            if (!AbstractC5852a.f23075m.booleanValue()) {
                z8 = true;
                if (i8 >= 0) {
                    throw new IllegalArgumentException();
                }
                String packageName = context.getPackageName();
                PackageManager packageManager = context.getPackageManager();
                int i11 = 9;
                if (z8) {
                    try {
                        packageInfo = packageManager.getPackageInfo("com.android.vending", 8256);
                    } catch (PackageManager.NameNotFoundException unused2) {
                        Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires the Google Play Store, but it is missing."));
                    }
                } else {
                    packageInfo = null;
                }
                try {
                    PackageInfo packageInfo2 = packageManager.getPackageInfo("com.google.android.gms", 64);
                    C2967i.m5256x(context);
                    if (C2967i.m5248J(packageInfo2)) {
                        if (z8) {
                            AbstractC3556s.m6544e(packageInfo);
                            if (!C2967i.m5248J(packageInfo)) {
                                Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play Store, but its signature is invalid."));
                            }
                        }
                        if (!z8 || packageInfo == null || packageInfo.signatures[0].equals(packageInfo2.signatures[0])) {
                            int i12 = packageInfo2.versionCode;
                            if ((i12 == -1 ? -1 : i12 / 1000) < (i8 != -1 ? i8 / 1000 : -1)) {
                                StringBuilder m8450u = AbstractC5147m.m8450u("Google Play services out of date for ", i8, packageName, ".  Requires ", " but found ");
                                m8450u.append(i12);
                                Log.w("GooglePlayServicesUtil", m8450u.toString());
                                i11 = 2;
                            } else {
                                ApplicationInfo applicationInfo = packageInfo2.applicationInfo;
                                if (applicationInfo == null) {
                                    try {
                                        applicationInfo = packageManager.getApplicationInfo("com.google.android.gms", 0);
                                    } catch (PackageManager.NameNotFoundException e8) {
                                        Log.wtf("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play services, but they're missing when getting application info."), e8);
                                        i11 = 1;
                                        if (i11 != 18) {
                                        }
                                        z9 = true;
                                        if (z9) {
                                        }
                                    }
                                }
                                i11 = !applicationInfo.enabled ? 3 : 0;
                            }
                        } else {
                            Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play Store, but its signature doesn't match that of Google Play services."));
                        }
                    } else {
                        Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play services, but their signature is invalid."));
                    }
                } catch (PackageManager.NameNotFoundException unused3) {
                    Log.w("GooglePlayServicesUtil", String.valueOf(packageName).concat(" requires Google Play services, but they are missing."));
                }
                if (i11 != 18) {
                    if (i11 == 1) {
                        try {
                            Iterator<PackageInstaller.SessionInfo> it = context.getPackageManager().getPackageInstaller().getAllSessions().iterator();
                            while (it.hasNext()) {
                                if ("com.google.android.gms".equals(it.next().getAppPackageName())) {
                                }
                            }
                            z9 = context.getPackageManager().getApplicationInfo("com.google.android.gms", 8192).enabled;
                        } catch (PackageManager.NameNotFoundException | Exception unused4) {
                        }
                    }
                    if (z9) {
                        return 18;
                    }
                    return i11;
                }
                z9 = true;
                if (z9) {
                }
            }
        }
        z8 = false;
        if (i8 >= 0) {
        }
    }
}
