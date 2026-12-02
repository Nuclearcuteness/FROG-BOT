package com.google.android.gms.internal.cast;

/* renamed from: com.google.android.gms.internal.cast.J */
/* loaded from: classes3.dex */
public final class C6605J extends AbstractC6609K {

    /* renamed from: o */
    public final transient int f26831o;

    /* renamed from: p */
    public final transient int f26832p;

    /* renamed from: q */
    public final /* synthetic */ AbstractC6609K f26833q;

    public C6605J(AbstractC6609K abstractC6609K, int i8, int i9) {
        this.f26833q = abstractC6609K;
        this.f26831o = i8;
        this.f26832p = i9;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6597H
    /* renamed from: b */
    public final int mo11812b() {
        return this.f26833q.mo11813h() + this.f26831o + this.f26832p;
    }

    @Override // java.util.List
    public final Object get(int i8) {
        AbstractC6577C.m11709V(i8, this.f26832p);
        return this.f26833q.get(i8 + this.f26831o);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6597H
    /* renamed from: h */
    public final int mo11813h() {
        return this.f26833q.mo11813h() + this.f26831o;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6597H
    /* renamed from: j */
    public final Object[] mo11814j() {
        return this.f26833q.mo11814j();
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6609K, java.util.List
    /* renamed from: k */
    public final AbstractC6609K subList(int i8, int i9) {
        AbstractC6577C.m11711X(i8, i9, this.f26832p);
        int i10 = this.f26831o;
        return this.f26833q.subList(i8 + i10, i9 + i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f26832p;
    }
}
