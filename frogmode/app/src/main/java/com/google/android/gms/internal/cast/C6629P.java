package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.P */
/* loaded from: classes3.dex */
public final class C6629P extends AbstractC6609K {

    /* renamed from: q */
    public static final C6629P f26869q = new C6629P(0, new Object[0]);

    /* renamed from: o */
    public final transient Object[] f26870o;

    /* renamed from: p */
    public final transient int f26871p;

    public C6629P(int i8, Object[] objArr) {
        this.f26870o = objArr;
        this.f26871p = i8;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6609K, com.google.android.gms.internal.cast.AbstractC6597H
    /* renamed from: a */
    public final int mo11811a(Object[] objArr) {
        Object[] objArr2 = this.f26870o;
        int i8 = this.f26871p;
        System.arraycopy(objArr2, 0, objArr, 0, i8);
        return i8;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6597H
    /* renamed from: b */
    public final int mo11812b() {
        return this.f26871p;
    }

    @Override // java.util.List
    public final Object get(int i8) {
        AbstractC6577C.m11709V(i8, this.f26871p);
        Object obj = this.f26870o[i8];
        obj.getClass();
        return obj;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6597H
    /* renamed from: h */
    public final int mo11813h() {
        return 0;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6597H
    /* renamed from: j */
    public final Object[] mo11814j() {
        return this.f26870o;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f26871p;
    }
}
