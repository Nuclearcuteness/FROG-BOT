package p021C3;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.util.Log;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.Executor;
import p002A1.C0027a;

/* renamed from: C3.e */
/* loaded from: classes.dex */
public abstract class AbstractC0453e {

    /* renamed from: a */
    public static final C0027a f1587a = new C0027a(1);

    /* renamed from: a */
    public static void m1134a(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } finally {
            }
        } catch (IOException unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0072  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m1135b(Context context, Executor executor, InterfaceC0452d interfaceC0452d, boolean z8) {
        boolean m1133f;
        boolean z9;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        boolean z10 = false;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z8) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            long readLong = dataInputStream.readLong();
                            dataInputStream.close();
                            z9 = readLong == packageInfo.lastUpdateTime;
                            if (z9) {
                                interfaceC0452d.mo34e(2, null);
                            }
                        } finally {
                        }
                    } catch (IOException unused) {
                    }
                    if (z9) {
                        Log.d("ProfileInstaller", "Skipping profile installation for " + context.getPackageName());
                        AbstractC0459k.m1162c(context, false);
                        return;
                    }
                }
                z9 = false;
                if (z9) {
                }
            }
            Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
            C0451c c0451c = new C0451c(assets, executor, interfaceC0452d, name, new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof"));
            if (c0451c.m1128a()) {
                C0451c m1130c = c0451c.m1130c();
                m1130c.m1132e();
                m1133f = m1130c.m1133f();
                if (m1133f) {
                    m1134a(packageInfo, filesDir);
                }
            } else {
                m1133f = false;
            }
            if (m1133f && z8) {
                z10 = true;
            }
            AbstractC0459k.m1162c(context, z10);
        } catch (PackageManager.NameNotFoundException e3) {
            interfaceC0452d.mo34e(7, e3);
            AbstractC0459k.m1162c(context, false);
        }
    }
}
