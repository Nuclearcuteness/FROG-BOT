package p188W;

import p195W6.AbstractC5444k;
import p277g0.AbstractC7343C;

/* renamed from: W.G0 */
/* loaded from: classes.dex */
public final class C5086G0 extends AbstractC7343C {

    /* renamed from: c */
    public float f20583c;

    public C5086G0(float f8) {
        this.f20583c = f8;
    }

    @Override // p277g0.AbstractC7343C
    /* renamed from: a */
    public final void mo8330a(AbstractC7343C abstractC7343C) {
        AbstractC5444k.m9026f(abstractC7343C, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        this.f20583c = ((C5086G0) abstractC7343C).f20583c;
    }

    @Override // p277g0.AbstractC7343C
    /* renamed from: b */
    public final AbstractC7343C mo8331b() {
        return new C5086G0(this.f20583c);
    }
}
