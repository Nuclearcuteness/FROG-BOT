package p118N5;

import android.os.Message;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import p110M5.InterfaceC3092k;
import p110M5.InterfaceC3093l;
import p220Z5.HandlerC5847e;
import p349o.AbstractC10303E;

/* renamed from: N5.d */
/* loaded from: classes3.dex */
public final class HandlerC3184d extends HandlerC5847e {
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i8 = message.what;
        if (i8 != 1) {
            if (i8 != 2) {
                Log.wtf("BasePendingResult", AbstractC10303E.m16467u(i8, "Don't know how to handle message: "), new Exception());
                return;
            } else {
                ((BasePendingResult) message.obj).m11611U(Status.f26695r);
                return;
            }
        }
        Pair pair = (Pair) message.obj;
        try {
            ((InterfaceC3093l) pair.first).mo2782a((InterfaceC3092k) pair.second);
        } catch (RuntimeException e3) {
            int i9 = BasePendingResult.f26701v;
            throw e3;
        }
    }
}
