package p125O4;

import android.content.Context;
import android.os.Build;
import android.os.StatFs;
import android.os.storage.StorageManager;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.UUID;
import p041E6.C0913l;
import p050F6.AbstractC1147p;
import p100L4.C2880c2;
import p100L4.EnumC2916l2;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p236b2.C6336v;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p322k7.AbstractC9502Z;
import p322k7.C9497U;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p340m7.C10207e;

/* renamed from: O4.V1 */
/* loaded from: classes3.dex */
public final class C3335V1 {

    /* renamed from: b */
    public static volatile C6336v f11988b;

    /* renamed from: e */
    public static final C9528m0 f11991e;

    /* renamed from: f */
    public static final C9497U f11992f;

    /* renamed from: a */
    public static final C3335V1 f11987a = new C3335V1();

    /* renamed from: c */
    public static final C3277G2 f11989c = new C3277G2();

    /* renamed from: d */
    public static final C10207e f11990d = AbstractC7635F.m13221b(AbstractC4759u.m7874R(AbstractC7635F.m13223d(), AbstractC7655P.f31476b));

    static {
        C9528m0 m15748b = AbstractC9502Z.m15748b(null);
        f11991e = m15748b;
        f11992f = new C9497U(m15748b);
    }

    /* renamed from: c */
    public static C9497U m5905c() {
        return f11992f;
    }

    /* renamed from: d */
    public static boolean m5906d() {
        return ((C9528m0) C2880c2.f10186V0.f40064m).getValue() != EnumC2916l2.f10518r;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006e  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C3254B m5907e(Context context) {
        Object m7903z;
        Object m7903z2;
        Long l8;
        Object systemService;
        UUID uuidForPath;
        long cacheQuotaBytes;
        C6336v c6336v;
        Context applicationContext = context.getApplicationContext();
        File cacheDir = applicationContext.getCacheDir();
        try {
            m7903z = Long.valueOf(new StatFs(cacheDir.getAbsolutePath()).getAvailableBytes());
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        long j8 = 0;
        if (m7903z instanceof C0913l) {
            m7903z = 0L;
        }
        long longValue = ((Number) m7903z).longValue();
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                systemService = applicationContext.getSystemService((Class<Object>) StorageManager.class);
                StorageManager storageManager = (StorageManager) systemService;
                uuidForPath = storageManager.getUuidForPath(cacheDir);
                cacheQuotaBytes = storageManager.getCacheQuotaBytes(uuidForPath);
                m7903z2 = Long.valueOf(cacheQuotaBytes);
            } catch (Throwable th2) {
                m7903z2 = AbstractC4759u.m7903z(th2);
            }
            if (m7903z2 instanceof C0913l) {
                m7903z2 = null;
            }
            Long l9 = (Long) m7903z2;
            if (l9 != null && l9.longValue() > 0) {
                l8 = l9;
                boolean z8 = AbstractC10102f.f43275g;
                boolean z9 = AbstractC10102f.f43276h;
                c6336v = f11988b;
                if (c6336v != null) {
                    synchronized (c6336v) {
                        j8 = c6336v.f25589i;
                    }
                }
                return new C3254B(z8, z9, longValue, j8, l8);
            }
        }
        l8 = null;
        boolean z82 = AbstractC10102f.f43275g;
        boolean z92 = AbstractC10102f.f43276h;
        c6336v = f11988b;
        if (c6336v != null) {
        }
        return new C3254B(z82, z92, longValue, j8, l8);
    }

    /* renamed from: a */
    public final void m5908a(Context context) {
        HashSet hashSet;
        C6336v m5909b = m5909b(context);
        synchronized (m5909b) {
            hashSet = new HashSet(((HashMap) m5909b.f25583c.f5254b).keySet());
        }
        Iterator it = AbstractC1147p.m2332r1(hashSet).iterator();
        while (it.hasNext()) {
            try {
                m5909b.m10927n((String) it.next());
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: b */
    public final C6336v m5909b(Context context) {
        C6336v c6336v;
        AbstractC5444k.m9028h(context, "context");
        C6336v c6336v2 = f11988b;
        if (c6336v2 != null) {
            return c6336v2;
        }
        synchronized (this) {
            c6336v = f11988b;
            if (c6336v == null) {
                c6336v = new C6336v(new File(context.getApplicationContext().getCacheDir(), "media"), f11989c, C3266E.f11789b.m5837b(context));
                f11988b = c6336v;
                AbstractC7635F.m13243x(f11990d, null, null, new C3331U1(context.getApplicationContext(), c6336v, null), 3);
            }
        }
        return c6336v;
    }
}
