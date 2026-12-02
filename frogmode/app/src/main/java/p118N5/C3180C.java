package p118N5;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Map;
import p095L.C2770w;
import p101L5.C2961c;
import p110M5.C3085d;
import p110M5.C3091j;
import p283g6.C7516d;
import p403u3.C11272S;

/* renamed from: N5.C */
/* loaded from: classes3.dex */
public final class C3180C extends AbstractC3201u {

    /* renamed from: b */
    public final C3192l f11496b;

    /* renamed from: c */
    public final C7516d f11497c;

    /* renamed from: d */
    public final C3181a f11498d;

    public C3180C(int i8, C3192l c3192l, C7516d c7516d, C3181a c3181a) {
        super(i8);
        this.f11497c = c7516d;
        this.f11496b = c3192l;
        this.f11498d = c3181a;
        if (i8 == 2 && c3192l.f11529b) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // p118N5.AbstractC3201u
    /* renamed from: a */
    public final boolean mo5559a(C3196p c3196p) {
        return this.f11496b.f11529b;
    }

    @Override // p118N5.AbstractC3201u
    /* renamed from: b */
    public final C2961c[] mo5560b(C3196p c3196p) {
        return (C2961c[]) this.f11496b.f11528a;
    }

    @Override // p118N5.AbstractC3201u
    /* renamed from: c */
    public final void mo5561c(Status status) {
        this.f11498d.getClass();
        this.f11497c.m13037c(status.f26699o != null ? new C3091j(status) : new C3085d(status));
    }

    @Override // p118N5.AbstractC3201u
    /* renamed from: d */
    public final void mo5562d(RuntimeException runtimeException) {
        this.f11497c.m13037c(runtimeException);
    }

    @Override // p118N5.AbstractC3201u
    /* renamed from: e */
    public final void mo5563e(C3196p c3196p) {
        C7516d c7516d = this.f11497c;
        try {
            C3192l c3192l = this.f11496b;
            ((InterfaceC3191k) ((C3192l) c3192l.f11531d).f11531d).accept(c3196p.f11536f, c7516d);
        } catch (DeadObjectException e3) {
            throw e3;
        } catch (RemoteException e8) {
            mo5561c(AbstractC3201u.m5602g(e8));
        } catch (RuntimeException e9) {
            c7516d.m13037c(e9);
        }
    }

    @Override // p118N5.AbstractC3201u
    /* renamed from: f */
    public final void mo5564f(C11272S c11272s, boolean z8) {
        Boolean valueOf = Boolean.valueOf(z8);
        Map map = (Map) c11272s.f47927o;
        C7516d c7516d = this.f11497c;
        map.put(c7516d, valueOf);
        c7516d.f30983a.m1209a(new C2770w(c11272s, false, c7516d, 17));
    }
}
