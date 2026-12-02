package p021C3;

import android.content.Context;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p367q.ExecutorC10653a;

/* renamed from: C3.g */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0455g implements Runnable {

    /* renamed from: m */
    public final /* synthetic */ int f1590m;

    /* renamed from: n */
    public final /* synthetic */ Context f1591n;

    public /* synthetic */ RunnableC0455g(Context context, int i8) {
        this.f1590m = i8;
        this.f1591n = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1590m) {
            case 0:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new RunnableC0455g(this.f1591n, 1));
                break;
            default:
                AbstractC0453e.m1135b(this.f1591n, new ExecutorC10653a(1), AbstractC0453e.f1587a, false);
                break;
        }
    }
}
