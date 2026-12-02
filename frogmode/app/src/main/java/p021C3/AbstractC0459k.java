package p021C3;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.os.Build;
import java.io.File;
import java.io.IOException;
import p101L5.C2967i;
import p287h1.C7539m;

/* renamed from: C3.k */
/* loaded from: classes.dex */
public abstract class AbstractC0459k {

    /* renamed from: a */
    public static final C7539m f1605a = new C7539m();

    /* renamed from: b */
    public static final Object f1606b = new Object();

    /* renamed from: c */
    public static C2967i f1607c = null;

    /* renamed from: a */
    public static long m1160a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? AbstractC0457i.m1157a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    /* renamed from: b */
    public static C2967i m1161b() {
        C2967i c2967i = new C2967i(5);
        f1607c = c2967i;
        f1605a.m13051j(c2967i);
        return f1607c;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:33|34|35|(2:76|77)(1:37)|38|(9:45|(1:49)|(1:69)(1:56)|57|(2:65|66)|61|62|63|64)|(1:73)(1:(1:75))|(1:49)|(1:51)|69|57|(1:59)|65|66|61|62|63|64) */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00c5, code lost:
    
        r5 = 327680;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m1162c(Context context, boolean z8) {
        boolean z9;
        C0458j m1158a;
        C0458j c0458j;
        int i8;
        if (z8 || f1607c == null) {
            synchronized (f1606b) {
                if (!z8) {
                    if (f1607c != null) {
                        return;
                    }
                }
                int i9 = 0;
                try {
                    AssetFileDescriptor openFd = context.getAssets().openFd("dexopt/baseline.prof");
                    try {
                        z9 = openFd.getLength() > 0;
                        openFd.close();
                    } finally {
                    }
                } catch (IOException unused) {
                    z9 = false;
                }
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 28 && i10 != 30) {
                    File file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                    long length = file.length();
                    boolean z10 = file.exists() && length > 0;
                    File file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                    long length2 = file2.length();
                    boolean z11 = file2.exists() && length2 > 0;
                    try {
                        long m1160a = m1160a(context);
                        File file3 = new File(context.getFilesDir(), "profileInstalled");
                        if (file3.exists()) {
                            try {
                                m1158a = C0458j.m1158a(file3);
                            } catch (IOException unused2) {
                                m1161b();
                                return;
                            }
                        } else {
                            m1158a = null;
                        }
                        if (m1158a != null && m1158a.f1603c == m1160a && (i8 = m1158a.f1602b) != 2) {
                            i9 = i8;
                            if (z8 && z11 && i9 != 1) {
                                i9 = 2;
                            }
                            c0458j = new C0458j(1, (m1158a == null && m1158a.f1602b == 2 && i9 == 1 && length < m1158a.f1604d) ? 3 : i9, m1160a, length2);
                            if (m1158a != null || !m1158a.equals(c0458j)) {
                                c0458j.m1159b(file3);
                            }
                            m1161b();
                            return;
                        }
                        if (z10) {
                            i9 = 1;
                        } else if (z11) {
                            i9 = 2;
                        }
                        if (z8) {
                            i9 = 2;
                        }
                        c0458j = new C0458j(1, (m1158a == null && m1158a.f1602b == 2 && i9 == 1 && length < m1158a.f1604d) ? 3 : i9, m1160a, length2);
                        if (m1158a != null) {
                        }
                        c0458j.m1159b(file3);
                        m1161b();
                        return;
                    } catch (PackageManager.NameNotFoundException unused3) {
                        m1161b();
                        return;
                    }
                }
                m1161b();
            }
        }
    }
}
