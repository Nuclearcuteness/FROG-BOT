package androidx.profileinstaller;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import java.io.File;
import p009B0.C0307x;
import p021C3.AbstractC0453e;
import p021C3.AbstractC0456h;
import p021C3.RunnableC0450b;
import p367q.ExecutorC10653a;

/* loaded from: classes.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Bundle extras;
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if ("androidx.profileinstaller.action.INSTALL_PROFILE".equals(action)) {
            AbstractC0453e.m1135b(context, new ExecutorC10653a(1), new C0307x(2, this), true);
            return;
        }
        if ("androidx.profileinstaller.action.SKIP_FILE".equals(action)) {
            Bundle extras2 = intent.getExtras();
            if (extras2 != null) {
                String string = extras2.getString("EXTRA_SKIP_FILE_OPERATION");
                if (!"WRITE_SKIP_FILE".equals(string)) {
                    if ("DELETE_SKIP_FILE".equals(string)) {
                        C0307x c0307x = new C0307x(2, this);
                        new File(context.getFilesDir(), "profileinstaller_profileWrittenFor_lastUpdateTime.dat").delete();
                        new RunnableC0450b(c0307x, 11, (Object) null, 1).run();
                        return;
                    }
                    return;
                }
                C0307x c0307x2 = new C0307x(2, this);
                try {
                    AbstractC0453e.m1134a(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
                    new RunnableC0450b(c0307x2, 10, (Object) null, 1).run();
                    return;
                } catch (PackageManager.NameNotFoundException e3) {
                    new RunnableC0450b(c0307x2, 7, e3, 1).run();
                    return;
                }
            }
            return;
        }
        if ("androidx.profileinstaller.action.SAVE_PROFILE".equals(action)) {
            C0307x c0307x3 = new C0307x(2, this);
            int myPid = Process.myPid();
            if (Build.VERSION.SDK_INT < 24) {
                c0307x3.mo34e(13, null);
                return;
            } else {
                Process.sendSignal(myPid, 10);
                c0307x3.mo34e(12, null);
                return;
            }
        }
        if (!"androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(action) || (extras = intent.getExtras()) == null) {
            return;
        }
        String string2 = extras.getString("EXTRA_BENCHMARK_OPERATION");
        C0307x c0307x4 = new C0307x(2, this);
        if ("DROP_SHADER_CACHE".equals(string2)) {
            AbstractC0456h.m1139d(context, c0307x4);
            return;
        }
        if (!"SAVE_PROFILE".equals(string2)) {
            c0307x4.mo34e(16, null);
            return;
        }
        int i8 = extras.getInt("EXTRA_PID", Process.myPid());
        if (Build.VERSION.SDK_INT < 24) {
            c0307x4.mo34e(13, null);
        } else {
            Process.sendSignal(i8, 10);
            c0307x4.mo34e(12, null);
        }
    }
}
