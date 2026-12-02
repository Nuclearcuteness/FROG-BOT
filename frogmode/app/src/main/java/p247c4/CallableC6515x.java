package p247c4;

import android.database.Cursor;
import java.util.concurrent.Callable;
import p047F3.C1079r;
import p442z0.AbstractC12295c;

/* renamed from: c4.x */
/* loaded from: classes.dex */
public final class CallableC6515x implements Callable {

    /* renamed from: a */
    public final /* synthetic */ C1079r f26305a;

    /* renamed from: b */
    public final /* synthetic */ C6516y f26306b;

    public CallableC6515x(C6516y c6516y, C1079r c1079r) {
        this.f26306b = c6516y;
        this.f26305a = c1079r;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Boolean bool;
        Cursor m19516K = AbstractC12295c.m19516K(this.f26306b.f26307a, this.f26305a, false);
        try {
            if (m19516K.moveToFirst()) {
                bool = Boolean.valueOf(m19516K.getInt(0) != 0);
            } else {
                bool = Boolean.FALSE;
            }
            m19516K.close();
            return bool;
        } catch (Throwable th) {
            m19516K.close();
            throw th;
        }
    }

    public final void finalize() {
        this.f26305a.m2167i();
    }
}
