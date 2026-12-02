package com.google.android.gms.internal.cast;

import java.util.Iterator;
import p188W.AbstractC5147m;

/* renamed from: com.google.android.gms.internal.cast.Y */
/* loaded from: classes3.dex */
public final class C6664Y extends AbstractC6621N {

    /* renamed from: p */
    public final transient Object f26929p;

    public C6664Y(Object obj) {
        this.f26929p = obj;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6597H
    /* renamed from: a */
    public final int mo11811a(Object[] objArr) {
        objArr[0] = this.f26929p;
        return 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f26929p.equals(obj);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6621N, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f26929p.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new C6625O(this.f26929p);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return AbstractC5147m.m8443n("[", this.f26929p.toString(), "]");
    }
}
