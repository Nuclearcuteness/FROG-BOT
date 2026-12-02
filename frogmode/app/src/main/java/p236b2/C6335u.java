package p236b2;

import android.os.ConditionVariable;

/* renamed from: b2.u */
/* loaded from: classes.dex */
public final class C6335u extends Thread {

    /* renamed from: m */
    public final /* synthetic */ ConditionVariable f25578m;

    /* renamed from: n */
    public final /* synthetic */ C6336v f25579n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6335u(C6336v c6336v, ConditionVariable conditionVariable) {
        super("ExoPlayer:SimpleCacheInit");
        this.f25579n = c6336v;
        this.f25578m = conditionVariable;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        synchronized (this.f25579n) {
            this.f25578m.open();
            C6336v.m10914a(this.f25579n);
            this.f25579n.f25582b.getClass();
        }
    }
}
