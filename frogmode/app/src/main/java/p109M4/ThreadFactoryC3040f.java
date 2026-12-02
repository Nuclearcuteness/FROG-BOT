package p109M4;

import java.util.concurrent.ThreadFactory;

/* renamed from: M4.f */
/* loaded from: classes.dex */
public final /* synthetic */ class ThreadFactoryC3040f implements ThreadFactory {

    /* renamed from: a */
    public final /* synthetic */ int f10963a;

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f10963a) {
            case 0:
                Thread thread = new Thread(runnable, "anilili-nonfatal-crash-log");
                thread.setDaemon(true);
                return thread;
            default:
                Thread thread2 = new Thread(runnable, "episode-download");
                thread2.setDaemon(true);
                return thread2;
        }
    }
}
