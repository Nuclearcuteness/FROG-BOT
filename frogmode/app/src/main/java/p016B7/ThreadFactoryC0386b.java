package p016B7;

import java.util.concurrent.ThreadFactory;
import p195W6.AbstractC5444k;

/* renamed from: B7.b */
/* loaded from: classes.dex */
public final /* synthetic */ class ThreadFactoryC0386b implements ThreadFactory {

    /* renamed from: a */
    public final /* synthetic */ String f1311a;

    /* renamed from: b */
    public final /* synthetic */ boolean f1312b;

    public /* synthetic */ ThreadFactoryC0386b(String str, boolean z8) {
        this.f1311a = str;
        this.f1312b = z8;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        String str = this.f1311a;
        AbstractC5444k.m9028h(str, "$name");
        Thread thread = new Thread(runnable, str);
        thread.setDaemon(this.f1312b);
        return thread;
    }
}
