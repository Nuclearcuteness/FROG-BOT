package p166T3;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import p195W6.AbstractC5444k;

/* renamed from: T3.b */
/* loaded from: classes.dex */
public final class ThreadFactoryC4501b implements ThreadFactory {

    /* renamed from: a */
    public final AtomicInteger f17431a = new AtomicInteger(0);

    /* renamed from: b */
    public final /* synthetic */ boolean f17432b;

    public ThreadFactoryC4501b(boolean z8) {
        this.f17432b = z8;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        AbstractC5444k.m9028h(runnable, "runnable");
        return new Thread(runnable, (this.f17432b ? "WM.task-" : "androidx.work-") + this.f17431a.incrementAndGet());
    }
}
