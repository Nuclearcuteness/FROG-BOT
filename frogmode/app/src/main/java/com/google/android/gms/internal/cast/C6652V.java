package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.V */
/* loaded from: classes3.dex */
public final class C6652V extends AbstractC6609K {

    /* renamed from: o */
    public final transient Object[] f26897o;

    /* renamed from: p */
    public final transient int f26898p;

    /* renamed from: q */
    public final transient int f26899q;

    public C6652V(Object[] objArr, int i8, int i9) {
        this.f26897o = objArr;
        this.f26898p = i8;
        this.f26899q = i9;
    }

    @Override // java.util.List
    public final Object get(int i8) {
        AbstractC6577C.m11709V(i8, this.f26899q);
        Object obj = this.f26897o[i8 + i8 + this.f26898p];
        obj.getClass();
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f26899q;
    }
}
