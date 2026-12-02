package p188W;

import p195W6.AbstractC5444k;
import p277g0.AbstractC7343C;

/* renamed from: W.H0 */
/* loaded from: classes.dex */
public final class C5088H0 extends AbstractC7343C {

    /* renamed from: c */
    public int f20584c;

    public C5088H0(int i8) {
        this.f20584c = i8;
    }

    @Override // p277g0.AbstractC7343C
    /* renamed from: a */
    public final void mo8330a(AbstractC7343C abstractC7343C) {
        AbstractC5444k.m9026f(abstractC7343C, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        this.f20584c = ((C5088H0) abstractC7343C).f20584c;
    }

    @Override // p277g0.AbstractC7343C
    /* renamed from: b */
    public final AbstractC7343C mo8331b() {
        return new C5088H0(this.f20584c);
    }
}
