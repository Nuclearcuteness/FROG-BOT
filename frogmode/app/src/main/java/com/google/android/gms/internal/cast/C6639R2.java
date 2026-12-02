package com.google.android.gms.internal.cast;

import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* renamed from: com.google.android.gms.internal.cast.R2 */
/* loaded from: classes3.dex */
public final class C6639R2 extends AbstractList implements RandomAccess, InterfaceC6744r2 {

    /* renamed from: m */
    public final C6740q2 f26878m;

    public C6639R2(C6740q2 c6740q2) {
        this.f26878m = c6740q2;
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC6744r2
    /* renamed from: e */
    public final List mo11873e() {
        return Collections.unmodifiableList(this.f26878m.f27162n);
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC6744r2
    /* renamed from: f */
    public final InterfaceC6744r2 mo11874f() {
        return this;
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC6744r2
    /* renamed from: g */
    public final Object mo11875g(int i8) {
        return this.f26878m.f27162n.get(i8);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i8) {
        return this.f26878m.get(i8);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new C6636Q2(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i8) {
        return new C6632P2(this, i8);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f26878m.f27162n.size();
    }
}
