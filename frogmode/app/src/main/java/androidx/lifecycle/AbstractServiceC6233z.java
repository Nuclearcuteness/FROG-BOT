package androidx.lifecycle;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.support.v4.media.session.C6062z;
import p106M1.AbstractC2997b;
import p195W6.AbstractC5444k;

/* renamed from: androidx.lifecycle.z */
/* loaded from: classes3.dex */
public abstract class AbstractServiceC6233z extends Service implements InterfaceC6230w {

    /* renamed from: m */
    public final C6062z f24898m = new C6062z(this);

    @Override // androidx.lifecycle.InterfaceC6230w
    /* renamed from: h */
    public final AbstractC2997b mo3697h() {
        return (C6232y) this.f24898m.f24121n;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        AbstractC5444k.m9028h(intent, "intent");
        this.f24898m.m10085T(EnumC6222o.ON_START);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        this.f24898m.m10085T(EnumC6222o.ON_CREATE);
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        EnumC6222o enumC6222o = EnumC6222o.ON_STOP;
        C6062z c6062z = this.f24898m;
        c6062z.m10085T(enumC6222o);
        c6062z.m10085T(EnumC6222o.ON_DESTROY);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onStart(Intent intent, int i8) {
        this.f24898m.m10085T(EnumC6222o.ON_START);
        super.onStart(intent, i8);
    }
}
