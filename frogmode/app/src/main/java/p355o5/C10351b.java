package p355o5;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.util.SparseArray;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;
import org.chromium.net.C10375b;
import p101L5.C2967i;
import p134P5.C3540c;
import p188W.AbstractC5147m;
import p364p5.AbstractC10623a;
import p364p5.AbstractC10637o;
import p364p5.AbstractC10639q;
import p364p5.AbstractC10640r;
import p364p5.AbstractC10641s;
import p364p5.AbstractC10644v;
import p364p5.C10624b;
import p364p5.C10625c;
import p364p5.C10626d;
import p364p5.C10627e;
import p364p5.C10628f;
import p364p5.C10629g;
import p364p5.C10630h;
import p364p5.C10631i;
import p364p5.C10632j;
import p364p5.C10633k;
import p364p5.C10634l;
import p364p5.C10636n;
import p364p5.EnumC10642t;
import p364p5.EnumC10643u;
import p373q5.C10711h;
import p374q6.C10721d;
import p381r5.InterfaceC10797g;

/* renamed from: o5.b */
/* loaded from: classes3.dex */
public final class C10351b implements InterfaceC10797g {

    /* renamed from: a */
    public final C10375b f44204a;

    /* renamed from: b */
    public final ConnectivityManager f44205b;

    /* renamed from: c */
    public final Context f44206c;

    /* renamed from: d */
    public final URL f44207d;

    /* renamed from: e */
    public final C2967i f44208e;

    /* renamed from: f */
    public final C2967i f44209f;

    /* renamed from: g */
    public final int f44210g;

    public C10351b(Context context, C2967i c2967i, C2967i c2967i2) {
        C10721d c10721d = new C10721d();
        C10625c c10625c = C10625c.f45313a;
        c10721d.m17195a(AbstractC10637o.class, c10625c);
        c10721d.m17195a(C10631i.class, c10625c);
        C10628f c10628f = C10628f.f45326a;
        c10721d.m17195a(AbstractC10641s.class, c10628f);
        c10721d.m17195a(C10634l.class, c10628f);
        C10626d c10626d = C10626d.f45315a;
        c10721d.m17195a(AbstractC10639q.class, c10626d);
        c10721d.m17195a(C10632j.class, c10626d);
        C10624b c10624b = C10624b.f45300a;
        c10721d.m17195a(AbstractC10623a.class, c10624b);
        c10721d.m17195a(C10630h.class, c10624b);
        C10627e c10627e = C10627e.f45318a;
        c10721d.m17195a(AbstractC10640r.class, c10627e);
        c10721d.m17195a(C10633k.class, c10627e);
        C10629g c10629g = C10629g.f45334a;
        c10721d.m17195a(AbstractC10644v.class, c10629g);
        c10721d.m17195a(C10636n.class, c10629g);
        c10721d.f45654d = true;
        this.f44204a = new C10375b(7, c10721d);
        this.f44206c = context;
        this.f44205b = (ConnectivityManager) context.getSystemService("connectivity");
        this.f44207d = m16578b(C10350a.f44199c);
        this.f44208e = c2967i2;
        this.f44209f = c2967i;
        this.f44210g = 40000;
    }

    /* renamed from: b */
    public static URL m16578b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e3) {
            throw new IllegalArgumentException(AbstractC5147m.m8427F("Invalid url: ", str), e3);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a7, code lost:
    
        if (((p364p5.EnumC10642t) p364p5.EnumC10642t.f45369m.get(r0)) != null) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0110  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C10711h m16579a(C10711h c10711h) {
        int type;
        int subtype;
        HashMap hashMap;
        NetworkInfo activeNetworkInfo = this.f44205b.getActiveNetworkInfo();
        C3540c m17191c = c10711h.m17191c();
        int i8 = Build.VERSION.SDK_INT;
        HashMap hashMap2 = (HashMap) m17191c.f12847q;
        if (hashMap2 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        hashMap2.put("sdk-version", String.valueOf(i8));
        m17191c.m6522a("model", Build.MODEL);
        m17191c.m6522a("hardware", Build.HARDWARE);
        m17191c.m6522a("device", Build.DEVICE);
        m17191c.m6522a("product", Build.PRODUCT);
        m17191c.m6522a("os-uild", Build.ID);
        m17191c.m6522a("manufacturer", Build.MANUFACTURER);
        m17191c.m6522a("fingerprint", Build.FINGERPRINT);
        Calendar.getInstance();
        long offset = TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
        HashMap hashMap3 = (HashMap) m17191c.f12847q;
        if (hashMap3 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        hashMap3.put("tz-offset", String.valueOf(offset));
        int i9 = -1;
        if (activeNetworkInfo == null) {
            SparseArray sparseArray = EnumC10643u.f45371m;
            type = -1;
        } else {
            type = activeNetworkInfo.getType();
        }
        HashMap hashMap4 = (HashMap) m17191c.f12847q;
        if (hashMap4 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        hashMap4.put("net-type", String.valueOf(type));
        if (activeNetworkInfo != null) {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                SparseArray sparseArray2 = EnumC10642t.f45369m;
                subtype = 100;
            }
            hashMap = (HashMap) m17191c.f12847q;
            if (hashMap != null) {
                throw new IllegalStateException("Property \"autoMetadata\" has not been set");
            }
            hashMap.put("mobile-subtype", String.valueOf(subtype));
            m17191c.m6522a("country", Locale.getDefault().getCountry());
            m17191c.m6522a("locale", Locale.getDefault().getLanguage());
            Context context = this.f44206c;
            m17191c.m6522a("mcc_mnc", ((TelephonyManager) context.getSystemService("phone")).getSimOperator());
            try {
                i9 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException e3) {
                Log.e("TransportRuntime.".concat("CctTransportBackend"), "Unable to find version code for package", e3);
            }
            m17191c.m6522a("application_build", Integer.toString(i9));
            return m17191c.m6524d();
        }
        SparseArray sparseArray3 = EnumC10642t.f45369m;
        subtype = 0;
        hashMap = (HashMap) m17191c.f12847q;
        if (hashMap != null) {
        }
    }
}
