package p277g0;

import p195W6.AbstractC5444k;
import p214Z.InterfaceC5783d;

/* renamed from: g0.t */
/* loaded from: classes3.dex */
public final class C7367t extends AbstractC7343C {

    /* renamed from: c */
    public InterfaceC5783d f30202c;

    /* renamed from: d */
    public int f30203d;

    public C7367t(InterfaceC5783d interfaceC5783d) {
        this.f30202c = interfaceC5783d;
    }

    @Override // p277g0.AbstractC7343C
    /* renamed from: a */
    public final void mo8330a(AbstractC7343C abstractC7343C) {
        AbstractC5444k.m9026f(abstractC7343C, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord<K of androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord, V of androidx.compose.runtime.snapshots.SnapshotStateMap.StateMapStateRecord>");
        C7367t c7367t = (C7367t) abstractC7343C;
        synchronized (AbstractC7369v.f30208a) {
            this.f30202c = c7367t.f30202c;
            this.f30203d = c7367t.f30203d;
        }
    }

    @Override // p277g0.AbstractC7343C
    /* renamed from: b */
    public final AbstractC7343C mo8331b() {
        return new C7367t(this.f30202c);
    }
}
