package p303j;

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.support.v4.media.session.C6062z;
import android.util.Log;
import com.google.android.gms.internal.cast.AbstractC6773z;
import java.util.Calendar;
import p070I0.AbstractC1588b;

/* renamed from: j.r */
/* loaded from: classes3.dex */
public final class C8874r extends AbstractC1588b {

    /* renamed from: c */
    public final /* synthetic */ int f37086c = 0;

    /* renamed from: d */
    public final /* synthetic */ LayoutInflaterFactory2C8877u f37087d;

    /* renamed from: e */
    public final Object f37088e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8874r(LayoutInflaterFactory2C8877u layoutInflaterFactory2C8877u, C6062z c6062z) {
        super(layoutInflaterFactory2C8877u);
        this.f37087d = layoutInflaterFactory2C8877u;
        this.f37088e = c6062z;
    }

    @Override // p070I0.AbstractC1588b
    /* renamed from: e */
    public final IntentFilter mo3513e() {
        switch (this.f37086c) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            default:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.TIME_SET");
                intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter2.addAction("android.intent.action.TIME_TICK");
                return intentFilter2;
        }
    }

    @Override // p070I0.AbstractC1588b
    /* renamed from: g */
    public final int mo3515g() {
        Location location;
        boolean z8;
        long j8;
        Location location2;
        switch (this.f37086c) {
            case 0:
                return AbstractC8869m.m14706a((PowerManager) this.f37088e) ? 2 : 1;
            default:
                C6062z c6062z = (C6062z) this.f37088e;
                C8853A c8853a = (C8853A) c6062z.f24123p;
                if (c8853a.f36995b > System.currentTimeMillis()) {
                    z8 = c8853a.f36994a;
                } else {
                    Context context = (Context) c6062z.f24121n;
                    int m12090n = AbstractC6773z.m12090n(context, "android.permission.ACCESS_COARSE_LOCATION");
                    Location location3 = null;
                    LocationManager locationManager = (LocationManager) c6062z.f24122o;
                    if (m12090n == 0) {
                        try {
                        } catch (Exception e3) {
                            Log.d("TwilightManager", "Failed to get last known location", e3);
                        }
                        if (locationManager.isProviderEnabled("network")) {
                            location2 = locationManager.getLastKnownLocation("network");
                            location = location2;
                        }
                        location2 = null;
                        location = location2;
                    } else {
                        location = null;
                    }
                    if (AbstractC6773z.m12090n(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                        try {
                            if (locationManager.isProviderEnabled("gps")) {
                                location3 = locationManager.getLastKnownLocation("gps");
                            }
                        } catch (Exception e8) {
                            Log.d("TwilightManager", "Failed to get last known location", e8);
                        }
                    }
                    if (location3 == null || location == null ? location3 != null : location3.getTime() > location.getTime()) {
                        location = location3;
                    }
                    if (location != null) {
                        long currentTimeMillis = System.currentTimeMillis();
                        if (C8882z.f37173d == null) {
                            C8882z.f37173d = new C8882z();
                        }
                        C8882z c8882z = C8882z.f37173d;
                        c8882z.m14745a(currentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
                        c8882z.m14745a(currentTimeMillis, location.getLatitude(), location.getLongitude());
                        z8 = c8882z.f37176c == 1;
                        long j9 = c8882z.f37175b;
                        long j10 = c8882z.f37174a;
                        c8882z.m14745a(86400000 + currentTimeMillis, location.getLatitude(), location.getLongitude());
                        long j11 = c8882z.f37175b;
                        if (j9 == -1 || j10 == -1) {
                            j8 = currentTimeMillis + 43200000;
                        } else {
                            if (currentTimeMillis <= j10) {
                                j11 = currentTimeMillis > j9 ? j10 : j9;
                            }
                            j8 = j11 + 60000;
                        }
                        c8853a.f36994a = z8;
                        c8853a.f36995b = j8;
                    } else {
                        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                        int i8 = Calendar.getInstance().get(11);
                        if (i8 < 6 || i8 >= 22) {
                            z8 = true;
                        }
                    }
                }
                return z8 ? 2 : 1;
        }
    }

    @Override // p070I0.AbstractC1588b
    /* renamed from: m */
    public final void mo3521m() {
        switch (this.f37086c) {
            case 0:
                this.f37087d.m14720d(true);
                break;
            default:
                this.f37087d.m14720d(true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8874r(LayoutInflaterFactory2C8877u layoutInflaterFactory2C8877u, Context context) {
        super(layoutInflaterFactory2C8877u);
        this.f37087d = layoutInflaterFactory2C8877u;
        this.f37088e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }
}
