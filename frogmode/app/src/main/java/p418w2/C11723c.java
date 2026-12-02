package p418w2;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.PowerManager;
import p363p4.C10614b;

/* renamed from: w2.c */
/* loaded from: classes.dex */
public final class C11723c implements Parcelable {
    public static final Parcelable.Creator<C11723c> CREATOR = new C10614b(1);

    /* renamed from: m */
    public final int f49590m;

    public C11723c(int i8) {
        this.f49590m = (i8 & 2) != 0 ? i8 | 1 : i8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x0041, code lost:
    
        if (r6.hasCapability(16) != false) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0057  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m18937a(Context context) {
        int i8;
        Network activeNetwork;
        Intent registerReceiver;
        int intExtra;
        int i9 = this.f49590m;
        if ((i9 & 1) != 0) {
            Object systemService = context.getSystemService("connectivity");
            systemService.getClass();
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                if (Build.VERSION.SDK_INT >= 24) {
                    activeNetwork = connectivityManager.getActiveNetwork();
                    if (activeNetwork != null) {
                        try {
                            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
                            if (networkCapabilities != null) {
                            }
                        } catch (SecurityException unused) {
                        }
                    }
                }
                if ((i9 & 2) != 0 && connectivityManager.isActiveNetworkMetered()) {
                    i8 = 2;
                    if (((i9 & 8) != 0) && ((registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"))) == null || ((intExtra = registerReceiver.getIntExtra("status", -1)) != 2 && intExtra != 5))) {
                        i8 |= 8;
                    }
                    if ((i9 & 4) != 0) {
                        Object systemService2 = context.getSystemService("power");
                        systemService2.getClass();
                        PowerManager powerManager = (PowerManager) systemService2;
                        if (!(Build.VERSION.SDK_INT >= 23 ? powerManager.isDeviceIdleMode() : !powerManager.isInteractive())) {
                            i8 |= 4;
                        }
                    }
                    if ((i9 & 16) != 0) {
                        return !(context.registerReceiver(null, new IntentFilter("android.intent.action.DEVICE_STORAGE_LOW")) == null) ? i8 | 16 : i8;
                    }
                    return i8;
                }
            }
            i8 = i9 & 3;
            if ((i9 & 8) != 0) {
                i8 |= 8;
            }
            if ((i9 & 4) != 0) {
            }
            if ((i9 & 16) != 0) {
            }
        }
        i8 = 0;
        if ((i9 & 8) != 0) {
        }
        if ((i9 & 4) != 0) {
        }
        if ((i9 & 16) != 0) {
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C11723c.class == obj.getClass()) {
            if (this.f49590m == ((C11723c) obj).f49590m) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f49590m;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i8) {
        parcel.writeInt(this.f49590m);
    }
}
