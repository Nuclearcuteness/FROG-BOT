package p091K4;

import com.anilili.data.remote.ListProgressSyncWorker;
import p111M6.AbstractC3097c;

/* renamed from: K4.s8 */
/* loaded from: classes3.dex */
public final class C2610s8 extends AbstractC3097c {

    /* renamed from: p */
    public int f9371p;

    /* renamed from: q */
    public int f9372q;

    /* renamed from: r */
    public /* synthetic */ Object f9373r;

    /* renamed from: s */
    public final /* synthetic */ ListProgressSyncWorker f9374s;

    /* renamed from: t */
    public int f9375t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2610s8(ListProgressSyncWorker listProgressSyncWorker, AbstractC3097c abstractC3097c) {
        super(abstractC3097c);
        this.f9374s = listProgressSyncWorker;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        this.f9373r = obj;
        this.f9375t |= Integer.MIN_VALUE;
        return this.f9374s.m11582h(0, 0, null, this);
    }
}
