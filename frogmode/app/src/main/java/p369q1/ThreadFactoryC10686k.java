package p369q1;

import java.util.concurrent.ThreadFactory;

/* renamed from: q1.k */
/* loaded from: classes3.dex */
public final class ThreadFactoryC10686k implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new C10685j(runnable);
    }
}
