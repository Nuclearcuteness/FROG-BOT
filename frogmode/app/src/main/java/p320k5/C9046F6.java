package p320k5;

import com.frogmode.skeleton.OfflineMediaWorker;
import p111M6.AbstractC3097c;

/* renamed from: k5.F6 */
/* loaded from: classes3.dex */
public final class C9046F6 extends AbstractC3097c {

    /* renamed from: p */
    public /* synthetic */ Object f37875p;

    /* renamed from: q */
    public final /* synthetic */ OfflineMediaWorker f37876q;

    /* renamed from: r */
    public int f37877r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9046F6(OfflineMediaWorker offlineMediaWorker, AbstractC3097c abstractC3097c) {
        super(abstractC3097c);
        this.f37876q = offlineMediaWorker;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        this.f37875p = obj;
        this.f37877r |= Integer.MIN_VALUE;
        return this.f37876q.mo10806d(this);
    }
}
