package p277g0;

import p195W6.AbstractC5444k;
import p223a0.AbstractC5855c;

/* renamed from: g0.q */
/* loaded from: classes.dex */
public final class C7364q extends AbstractC7343C {

    /* renamed from: c */
    public AbstractC5855c f30197c;

    /* renamed from: d */
    public int f30198d;

    /* renamed from: e */
    public int f30199e;

    public C7364q(AbstractC5855c abstractC5855c) {
        this.f30197c = abstractC5855c;
    }

    @Override // p277g0.AbstractC7343C
    /* renamed from: a */
    public final void mo8330a(AbstractC7343C abstractC7343C) {
        synchronized (AbstractC7366s.f30201a) {
            AbstractC5444k.m9026f(abstractC7343C, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord.assign$lambda$0>");
            this.f30197c = ((C7364q) abstractC7343C).f30197c;
            this.f30198d = ((C7364q) abstractC7343C).f30198d;
            this.f30199e = ((C7364q) abstractC7343C).f30199e;
        }
    }

    @Override // p277g0.AbstractC7343C
    /* renamed from: b */
    public final AbstractC7343C mo8331b() {
        return new C7364q(this.f30197c);
    }
}
