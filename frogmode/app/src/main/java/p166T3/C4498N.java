package p166T3;

import androidx.work.Worker;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5445l;

/* renamed from: T3.N */
/* loaded from: classes3.dex */
public final class C4498N extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f17415n;

    /* renamed from: o */
    public final /* synthetic */ Worker f17416o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4498N(Worker worker, int i8) {
        super(0);
        this.f17415n = i8;
        this.f17416o = worker;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f17415n) {
            case 0:
                this.f17416o.getClass();
                throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for `getForegroundInfo()`");
            default:
                return this.f17416o.mo10809d();
        }
    }
}
