package p272f4;

import androidx.work.impl.workers.ConstraintTrackingWorker;
import p111M6.AbstractC3097c;
import p166T3.AbstractC4520u;

/* renamed from: f4.f */
/* loaded from: classes3.dex */
public final class C7177f extends AbstractC3097c {

    /* renamed from: p */
    public ConstraintTrackingWorker f28878p;

    /* renamed from: q */
    public AbstractC4520u f28879q;

    /* renamed from: r */
    public /* synthetic */ Object f28880r;

    /* renamed from: s */
    public final /* synthetic */ ConstraintTrackingWorker f28881s;

    /* renamed from: t */
    public int f28882t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7177f(ConstraintTrackingWorker constraintTrackingWorker, AbstractC3097c abstractC3097c) {
        super(abstractC3097c);
        this.f28881s = constraintTrackingWorker;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        this.f28880r = obj;
        this.f28882t |= Integer.MIN_VALUE;
        return ConstraintTrackingWorker.m10838h(this.f28881s, this);
    }
}
