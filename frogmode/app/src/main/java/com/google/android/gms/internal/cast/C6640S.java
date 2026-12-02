package com.google.android.gms.internal.cast;

import java.util.Iterator;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.cast.S */
/* loaded from: classes3.dex */
public final class C6640S extends AbstractC6621N {

    /* renamed from: p */
    public final transient C6656W f26879p;

    /* renamed from: q */
    public final transient Object[] f26880q;

    /* renamed from: r */
    public final transient int f26881r;

    public C6640S(C6656W c6656w, Object[] objArr, int i8) {
        this.f26879p = c6656w;
        this.f26880q = objArr;
        this.f26881r = i8;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6597H
    /* renamed from: a */
    public final int mo11811a(Object[] objArr) {
        AbstractC6609K abstractC6609K = this.f26860n;
        if (abstractC6609K == null) {
            abstractC6609K = m11876m();
            this.f26860n = abstractC6609K;
        }
        return abstractC6609K.mo11811a(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        Object value = entry.getValue();
        return value != null && value.equals(this.f26879p.get(key));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        AbstractC6609K abstractC6609K = this.f26860n;
        if (abstractC6609K == null) {
            abstractC6609K = m11876m();
            this.f26860n = abstractC6609K;
        }
        return abstractC6609K.listIterator(0);
    }

    /* renamed from: m */
    public final AbstractC6609K m11876m() {
        return new C6633Q(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f26881r;
    }
}
