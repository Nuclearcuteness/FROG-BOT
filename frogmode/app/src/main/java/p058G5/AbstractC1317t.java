package p058G5;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Iterator;
import p020C2.C0445e;
import p083J5.C1939k;
import p083J5.InterfaceC1941m;
import p110M5.InterfaceC3092k;

/* renamed from: G5.t */
/* loaded from: classes3.dex */
public abstract class AbstractC1317t extends BasePendingResult {

    /* renamed from: w */
    public C0445e f4545w;

    /* renamed from: x */
    public final boolean f4546x;

    /* renamed from: y */
    public final /* synthetic */ C1305h f4547y;

    public AbstractC1317t(C1305h c1305h, boolean z8) {
        this.f4547y = c1305h;
        this.f4546x = z8;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    /* renamed from: T */
    public final /* synthetic */ InterfaceC3092k mo2779T(Status status) {
        return new C1315r(status, 1);
    }

    /* renamed from: b0 */
    public abstract void mo2777b0();

    /* renamed from: c0 */
    public final InterfaceC1941m m2780c0() {
        if (this.f4545w == null) {
            this.f4545w = new C0445e(10, this);
        }
        return this.f4545w;
    }

    /* renamed from: d0 */
    public final void m2781d0() {
        if (!this.f4546x) {
            Iterator it = this.f4547y.f4514h.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                throw new ClassCastException();
            }
            Iterator it2 = this.f4547y.f4515i.iterator();
            while (it2.hasNext()) {
                ((AbstractC1304g) it2.next()).getClass();
            }
        }
        try {
            synchronized (this.f4547y.f4507a) {
                mo2777b0();
            }
        } catch (C1939k unused) {
            m11614X(new C1315r(new Status(2100, null, null, null), 1));
        }
    }
}
