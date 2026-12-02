package com.google.android.gms.internal.cast;

import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.cast.U */
/* loaded from: classes3.dex */
public final class C6648U extends AbstractC6621N {

    /* renamed from: p */
    public final transient C6656W f26894p;

    /* renamed from: q */
    public final transient C6652V f26895q;

    public C6648U(C6656W c6656w, C6652V c6652v) {
        this.f26894p = c6656w;
        this.f26895q = c6652v;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6597H
    /* renamed from: a */
    public final int mo11811a(Object[] objArr) {
        return this.f26895q.mo11811a(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f26894p.get(obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.f26895q.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f26894p.f26908r;
    }
}
