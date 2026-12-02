package p403u3;

import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.support.v4.media.session.HandlerC6053q;
import android.util.Log;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import org.chromium.net.C10375b;
import p003A2.C0064d0;
import p384s.C10825e;

/* renamed from: u3.z */
/* loaded from: classes3.dex */
public abstract class AbstractServiceC11307z extends Service {

    /* renamed from: u */
    public static final boolean f48018u = Log.isLoggable("MBServiceCompat", 3);

    /* renamed from: m */
    public C0064d0 f48019m;

    /* renamed from: n */
    public final C10375b f48020n = new C10375b(20, this);

    /* renamed from: o */
    public final C11297p f48021o = new C11297p(this, "android.media.session.MediaController", -1, -1, null);

    /* renamed from: p */
    public final ArrayList f48022p = new ArrayList();

    /* renamed from: q */
    public final C10825e f48023q = new C10825e(0);

    /* renamed from: r */
    public C11297p f48024r;

    /* renamed from: s */
    public final HandlerC6053q f48025s;

    /* renamed from: t */
    public C11271Q f48026t;

    public AbstractServiceC11307z() {
        HandlerC6053q handlerC6053q = new HandlerC6053q();
        handlerC6053q.f24097b = this;
        this.f48025s = handlerC6053q;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        C0064d0 c0064d0 = this.f48019m;
        c0064d0.getClass();
        C11298q c11298q = (C11298q) c0064d0.f164o;
        c11298q.getClass();
        return c11298q.onBind(intent);
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 28) {
            this.f48019m = new C11303v(this);
        } else if (i8 >= 26) {
            this.f48019m = new C11302u(this);
        } else if (i8 >= 23) {
            this.f48019m = new C11300s(this);
        } else {
            this.f48019m = new C0064d0(this);
        }
        this.f48019m.mo198C();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        this.f48025s.f24097b = null;
    }

    @Override // android.app.Service
    public final void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
