package p188W;

import p195W6.AbstractC5444k;
import p277g0.AbstractC7343C;

/* renamed from: W.J0 */
/* loaded from: classes.dex */
public final class C5092J0 extends AbstractC7343C {

    /* renamed from: c */
    public Object f20587c;

    public C5092J0(Object obj) {
        this.f20587c = obj;
    }

    @Override // p277g0.AbstractC7343C
    /* renamed from: a */
    public final void mo8330a(AbstractC7343C abstractC7343C) {
        AbstractC5444k.m9026f(abstractC7343C, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord>");
        this.f20587c = ((C5092J0) abstractC7343C).f20587c;
    }

    @Override // p277g0.AbstractC7343C
    /* renamed from: b */
    public final AbstractC7343C mo8331b() {
        return new C5092J0(this.f20587c);
    }
}
