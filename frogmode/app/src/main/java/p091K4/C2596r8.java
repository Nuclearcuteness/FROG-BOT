package p091K4;

import com.anilili.data.remote.ListProgressSyncWorker;
import p111M6.AbstractC3097c;

/* renamed from: K4.r8 */
/* loaded from: classes3.dex */
public final class C2596r8 extends AbstractC3097c {

    /* renamed from: p */
    public /* synthetic */ Object f9338p;

    /* renamed from: q */
    public final /* synthetic */ ListProgressSyncWorker f9339q;

    /* renamed from: r */
    public int f9340r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2596r8(ListProgressSyncWorker listProgressSyncWorker, AbstractC3097c abstractC3097c) {
        super(abstractC3097c);
        this.f9339q = listProgressSyncWorker;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        this.f9338p = obj;
        this.f9340r |= Integer.MIN_VALUE;
        return this.f9339q.m11581g(0, null, this);
    }
}
