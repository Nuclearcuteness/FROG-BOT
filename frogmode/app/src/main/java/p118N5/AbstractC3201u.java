package p118N5;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import p101L5.C2961c;
import p403u3.C11272S;

/* renamed from: N5.u */
/* loaded from: classes3.dex */
public abstract class AbstractC3201u {

    /* renamed from: a */
    public final int f11558a;

    public AbstractC3201u(int i8) {
        this.f11558a = i8;
    }

    /* renamed from: g */
    public static Status m5602g(RemoteException remoteException) {
        return new Status(19, remoteException.getClass().getSimpleName() + ": " + remoteException.getLocalizedMessage(), null, null);
    }

    /* renamed from: a */
    public abstract boolean mo5559a(C3196p c3196p);

    /* renamed from: b */
    public abstract C2961c[] mo5560b(C3196p c3196p);

    /* renamed from: c */
    public abstract void mo5561c(Status status);

    /* renamed from: d */
    public abstract void mo5562d(RuntimeException runtimeException);

    /* renamed from: e */
    public abstract void mo5563e(C3196p c3196p);

    /* renamed from: f */
    public abstract void mo5564f(C11272S c11272s, boolean z8);
}
