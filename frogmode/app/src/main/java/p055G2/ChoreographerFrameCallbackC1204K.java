package p055G2;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.view.Choreographer;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;

/* renamed from: G2.K */
/* loaded from: classes3.dex */
public final class ChoreographerFrameCallbackC1204K implements Choreographer.FrameCallback, Handler.Callback {

    /* renamed from: q */
    public static final ChoreographerFrameCallbackC1204K f4129q = new ChoreographerFrameCallbackC1204K();

    /* renamed from: m */
    public volatile long f4130m = -9223372036854775807L;

    /* renamed from: n */
    public final Handler f4131n;

    /* renamed from: o */
    public Choreographer f4132o;

    /* renamed from: p */
    public int f4133p;

    public ChoreographerFrameCallbackC1204K() {
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        String str = AbstractC5617G.f22445a;
        Handler handler = new Handler(looper, this);
        this.f4131n = handler;
        handler.sendEmptyMessage(1);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j8) {
        this.f4130m = j8;
        Choreographer choreographer = this.f4132o;
        choreographer.getClass();
        choreographer.postFrameCallbackDelayed(this, 500L);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i8 = message.what;
        if (i8 == 1) {
            try {
                this.f4132o = Choreographer.getInstance();
            } catch (RuntimeException e3) {
                AbstractC5622e.m9365l("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e3);
            }
            return true;
        }
        if (i8 == 2) {
            Choreographer choreographer = this.f4132o;
            if (choreographer != null) {
                int i9 = this.f4133p + 1;
                this.f4133p = i9;
                if (i9 == 1) {
                    choreographer.postFrameCallback(this);
                }
            }
            return true;
        }
        if (i8 != 3) {
            return false;
        }
        Choreographer choreographer2 = this.f4132o;
        if (choreographer2 != null) {
            int i10 = this.f4133p - 1;
            this.f4133p = i10;
            if (i10 == 0) {
                choreographer2.removeFrameCallback(this);
                this.f4130m = -9223372036854775807L;
            }
        }
        return true;
    }
}
