package p091K4;

import com.anilili.data.remote.ListProgressSyncWorker;
import p111M6.AbstractC3097c;

/* renamed from: K4.t8 */
/* loaded from: classes3.dex */
public final class C2624t8 extends AbstractC3097c {

    /* renamed from: p */
    public int f9422p;

    /* renamed from: q */
    public int f9423q;

    /* renamed from: r */
    public /* synthetic */ Object f9424r;

    /* renamed from: s */
    public final /* synthetic */ ListProgressSyncWorker f9425s;

    /* renamed from: t */
    public int f9426t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2624t8(ListProgressSyncWorker listProgressSyncWorker, AbstractC3097c abstractC3097c) {
        super(abstractC3097c);
        this.f9425s = listProgressSyncWorker;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        this.f9424r = obj;
        this.f9426t |= Integer.MIN_VALUE;
        return this.f9425s.m11583i(0, 0, null, this);
    }
}
