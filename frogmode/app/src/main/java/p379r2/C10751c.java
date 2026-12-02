package p379r2;

import android.os.HandlerThread;
import p159S4.C4115U0;
import p292h6.InterfaceC7622h;

/* renamed from: r2.c */
/* loaded from: classes3.dex */
public final /* synthetic */ class C10751c implements InterfaceC7622h {

    /* renamed from: m */
    public final /* synthetic */ int f45717m;

    /* renamed from: n */
    public final /* synthetic */ int f45718n;

    public /* synthetic */ C10751c(int i8, int i9) {
        this.f45717m = i9;
        this.f45718n = i8;
    }

    @Override // p292h6.InterfaceC7622h
    public final Object get() {
        switch (this.f45717m) {
            case 0:
                return new HandlerThread(C4115U0.m7295p(this.f45718n, "ExoPlayer:MediaCodecAsyncAdapter:"));
            default:
                return new HandlerThread(C4115U0.m7295p(this.f45718n, "ExoPlayer:MediaCodecQueueingThread:"));
        }
    }
}
