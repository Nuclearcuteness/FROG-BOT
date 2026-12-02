package p082J4;

import com.anilili.data.reminder.ReleaseSyncWorker;
import p111M6.AbstractC3097c;

/* renamed from: J4.q */
/* loaded from: classes3.dex */
public final class C1923q extends AbstractC3097c {

    /* renamed from: p */
    public Object f6945p;

    /* renamed from: q */
    public /* synthetic */ Object f6946q;

    /* renamed from: r */
    public final /* synthetic */ ReleaseSyncWorker f6947r;

    /* renamed from: s */
    public int f6948s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1923q(ReleaseSyncWorker releaseSyncWorker, AbstractC3097c abstractC3097c) {
        super(abstractC3097c);
        this.f6947r = releaseSyncWorker;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        this.f6946q = obj;
        this.f6948s |= Integer.MIN_VALUE;
        return this.f6947r.m11580g(null, this);
    }
}
