package androidx.profileinstaller;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import androidx.profileinstaller.ProfileInstallerInitializer;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import p002A1.C0027a;
import p108M3.InterfaceC3001b;

/* loaded from: classes.dex */
public class ProfileInstallerInitializer implements InterfaceC3001b {
    @Override // p108M3.InterfaceC3001b
    /* renamed from: a */
    public final List mo5295a() {
        return Collections.EMPTY_LIST;
    }

    @Override // p108M3.InterfaceC3001b
    /* renamed from: b */
    public final Object mo5296b(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return new C0027a(3);
        }
        final Context applicationContext = context.getApplicationContext();
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: C3.f
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j8) {
                ProfileInstallerInitializer.this.getClass();
                (Build.VERSION.SDK_INT >= 28 ? Handler.createAsync(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new RunnableC0455g(applicationContext, 0), new Random().nextInt(Math.max(1000, 1)) + 5000);
            }
        });
        return new C0027a(3);
    }
}
