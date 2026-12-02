package p272f4;

import androidx.work.impl.workers.ConstraintTrackingWorker;
import p111M6.AbstractC3097c;

/* renamed from: f4.c */
/* loaded from: classes3.dex */
public final class C7174c extends AbstractC3097c {

    /* renamed from: p */
    public /* synthetic */ Object f28863p;

    /* renamed from: q */
    public final /* synthetic */ ConstraintTrackingWorker f28864q;

    /* renamed from: r */
    public int f28865r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7174c(ConstraintTrackingWorker constraintTrackingWorker, AbstractC3097c abstractC3097c) {
        super(abstractC3097c);
        this.f28864q = constraintTrackingWorker;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        this.f28863p = obj;
        this.f28865r |= Integer.MIN_VALUE;
        return ConstraintTrackingWorker.m10837g(this.f28864q, null, null, null, this);
    }
}
