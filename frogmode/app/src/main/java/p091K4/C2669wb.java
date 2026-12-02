package p091K4;

import com.anilili.data.remote.SimklSyncWorker;
import p111M6.AbstractC3097c;
import p423w7.C11869z;

/* renamed from: K4.wb */
/* loaded from: classes3.dex */
public final class C2669wb extends AbstractC3097c {

    /* renamed from: p */
    public int f9554p;

    /* renamed from: q */
    public Object f9555q;

    /* renamed from: r */
    public Object f9556r;

    /* renamed from: s */
    public C11869z f9557s;

    /* renamed from: t */
    public /* synthetic */ Object f9558t;

    /* renamed from: u */
    public final /* synthetic */ SimklSyncWorker f9559u;

    /* renamed from: v */
    public int f9560v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2669wb(SimklSyncWorker simklSyncWorker, AbstractC3097c abstractC3097c) {
        super(abstractC3097c);
        this.f9559u = simklSyncWorker;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        this.f9558t = obj;
        this.f9560v |= Integer.MIN_VALUE;
        return this.f9559u.m11585g(0, this, null, null);
    }
}
