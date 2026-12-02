package p091K4;

import com.anilili.data.remote.SimklSyncWorker;
import p111M6.AbstractC3097c;

/* renamed from: K4.xb */
/* loaded from: classes3.dex */
public final class C2683xb extends AbstractC3097c {

    /* renamed from: p */
    public int f9602p;

    /* renamed from: q */
    public String f9603q;

    /* renamed from: r */
    public String f9604r;

    /* renamed from: s */
    public /* synthetic */ Object f9605s;

    /* renamed from: t */
    public final /* synthetic */ SimklSyncWorker f9606t;

    /* renamed from: u */
    public int f9607u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2683xb(SimklSyncWorker simklSyncWorker, AbstractC3097c abstractC3097c) {
        super(abstractC3097c);
        this.f9606t = simklSyncWorker;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        this.f9605s = obj;
        this.f9607u |= Integer.MIN_VALUE;
        return this.f9606t.mo10806d(this);
    }
}
