package p199X1;

import java.util.concurrent.ThreadFactory;

/* renamed from: X1.F */
/* loaded from: classes3.dex */
public final /* synthetic */ class ThreadFactoryC5616F implements ThreadFactory {

    /* renamed from: a */
    public final /* synthetic */ int f22443a;

    /* renamed from: b */
    public final /* synthetic */ String f22444b;

    public /* synthetic */ ThreadFactoryC5616F(String str, int i8) {
        this.f22443a = i8;
        this.f22444b = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f22443a) {
        }
        return new Thread(runnable, this.f22444b);
    }
}
