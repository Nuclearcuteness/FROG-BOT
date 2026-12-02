package com.google.android.gms.internal.cast;

import java.util.AbstractMap;

/* renamed from: com.google.android.gms.internal.cast.Q */
/* loaded from: classes3.dex */
public final class C6633Q extends AbstractC6609K {

    /* renamed from: o */
    public final /* synthetic */ C6640S f26873o;

    public C6633Q(C6640S c6640s) {
        this.f26873o = c6640s;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i8) {
        C6640S c6640s = this.f26873o;
        AbstractC6577C.m11709V(i8, c6640s.f26881r);
        int i9 = i8 + i8;
        Object[] objArr = c6640s.f26880q;
        Object obj = objArr[i9];
        obj.getClass();
        Object obj2 = objArr[i9 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f26873o.f26881r;
    }
}
