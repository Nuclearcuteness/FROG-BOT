package p188W;

import p195W6.AbstractC5444k;
import p277g0.AbstractC7343C;

/* renamed from: W.I0 */
/* loaded from: classes.dex */
public final class C5090I0 extends AbstractC7343C {

    /* renamed from: c */
    public long f20585c;

    public C5090I0(long j8) {
        this.f20585c = j8;
    }

    @Override // p277g0.AbstractC7343C
    /* renamed from: a */
    public final void mo8330a(AbstractC7343C abstractC7343C) {
        AbstractC5444k.m9026f(abstractC7343C, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        this.f20585c = ((C5090I0) abstractC7343C).f20585c;
    }

    @Override // p277g0.AbstractC7343C
    /* renamed from: b */
    public final AbstractC7343C mo8331b() {
        return new C5090I0(this.f20585c);
    }
}
