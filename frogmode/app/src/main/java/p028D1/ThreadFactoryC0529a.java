package p028D1;

import java.util.concurrent.ThreadFactory;

/* renamed from: D1.a */
/* loaded from: classes.dex */
public final /* synthetic */ class ThreadFactoryC0529a implements ThreadFactory {

    /* renamed from: a */
    public final /* synthetic */ String f1884a;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.f1884a);
        thread.setPriority(10);
        return thread;
    }
}
