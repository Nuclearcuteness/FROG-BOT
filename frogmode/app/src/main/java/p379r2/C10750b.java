package p379r2;

import android.media.MediaCodec;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import p055G2.C1229n;
import p159S4.C4115U0;
import p317k2.C8991t;

/* renamed from: r2.b */
/* loaded from: classes3.dex */
public final /* synthetic */ class C10750b implements MediaCodec.OnFrameRenderedListener {

    /* renamed from: a */
    public final /* synthetic */ int f45714a;

    /* renamed from: b */
    public final /* synthetic */ C1229n f45715b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC10759k f45716c;

    public /* synthetic */ C10750b(InterfaceC10759k interfaceC10759k, C1229n c1229n, int i8) {
        this.f45714a = i8;
        this.f45716c = interfaceC10759k;
        this.f45715b = c1229n;
    }

    @Override // android.media.MediaCodec.OnFrameRenderedListener
    public final void onFrameRendered(MediaCodec mediaCodec, long j8, long j9) {
        switch (this.f45714a) {
            case 0:
                C4115U0 c4115u0 = (C4115U0) this.f45716c;
                C1229n c1229n = this.f45715b;
                c4115u0.getClass();
                if (Build.VERSION.SDK_INT >= 30) {
                    c1229n.m2571a(j8);
                    break;
                } else {
                    Handler handler = c1229n.f4219m;
                    handler.sendMessageAtFrontOfQueue(Message.obtain(handler, 0, (int) (j8 >> 32), (int) j8));
                    break;
                }
            default:
                C8991t c8991t = (C8991t) this.f45716c;
                C1229n c1229n2 = this.f45715b;
                c8991t.getClass();
                if (Build.VERSION.SDK_INT >= 30) {
                    c1229n2.m2571a(j8);
                    break;
                } else {
                    Handler handler2 = c1229n2.f4219m;
                    handler2.sendMessageAtFrontOfQueue(Message.obtain(handler2, 0, (int) (j8 >> 32), (int) j8));
                    break;
                }
        }
    }
}
