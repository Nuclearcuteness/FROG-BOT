package p402u2;

import android.os.Handler;
import android.os.HandlerThread;
import java.io.Closeable;
import java.io.OutputStream;
import p304j$.util.Objects;

/* renamed from: u2.w */
/* loaded from: classes3.dex */
public final class C11251w implements Closeable, AutoCloseable {

    /* renamed from: m */
    public final OutputStream f47854m;

    /* renamed from: n */
    public final HandlerThread f47855n;

    /* renamed from: o */
    public final Handler f47856o;

    /* renamed from: p */
    public final /* synthetic */ C11252x f47857p;

    public C11251w(C11252x c11252x, OutputStream outputStream) {
        this.f47857p = c11252x;
        this.f47854m = outputStream;
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:RtspMessageChannel:Sender");
        this.f47855n = handlerThread;
        handlerThread.start();
        this.f47856o = new Handler(handlerThread.getLooper());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Handler handler = this.f47856o;
        HandlerThread handlerThread = this.f47855n;
        Objects.requireNonNull(handlerThread);
        handler.post(new RunnableC11250v(handlerThread, 0));
        try {
            handlerThread.join();
        } catch (InterruptedException unused) {
            handlerThread.interrupt();
        }
    }
}
