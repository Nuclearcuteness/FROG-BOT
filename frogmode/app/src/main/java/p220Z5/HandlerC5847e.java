package p220Z5;

import android.os.Handler;
import android.os.Looper;

/* renamed from: Z5.e */
/* loaded from: classes3.dex */
public class HandlerC5847e extends Handler {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC5847e(Looper looper, int i8) {
        super(looper);
        switch (i8) {
            case 1:
                super(looper);
                Looper.getMainLooper();
                break;
            case 2:
            default:
                Looper.getMainLooper();
                break;
            case 3:
                super(looper);
                Looper.getMainLooper();
                break;
        }
    }
}
