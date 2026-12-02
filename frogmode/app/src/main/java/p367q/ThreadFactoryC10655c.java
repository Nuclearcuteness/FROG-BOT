package p367q;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: q.c */
/* loaded from: classes.dex */
public final class ThreadFactoryC10655c implements ThreadFactory {

    /* renamed from: a */
    public final AtomicInteger f45403a = new AtomicInteger(0);

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setName("arch_disk_io_" + this.f45403a.getAndIncrement());
        return thread;
    }
}
