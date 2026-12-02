package com.google.android.gms.internal.cast;

import java.util.Iterator;
import p244c1.AbstractC6453h;

/* renamed from: com.google.android.gms.internal.cast.X */
/* loaded from: classes3.dex */
public final class C6660X extends AbstractC6621N {

    /* renamed from: u */
    public static final Object[] f26922u;

    /* renamed from: v */
    public static final C6660X f26923v;

    /* renamed from: p */
    public final transient Object[] f26924p;

    /* renamed from: q */
    public final transient int f26925q;

    /* renamed from: r */
    public final transient Object[] f26926r;

    /* renamed from: s */
    public final transient int f26927s;

    /* renamed from: t */
    public final transient int f26928t;

    static {
        Object[] objArr = new Object[0];
        f26922u = objArr;
        f26923v = new C6660X(0, 0, 0, objArr, objArr);
    }

    public C6660X(int i8, int i9, int i10, Object[] objArr, Object[] objArr2) {
        this.f26924p = objArr;
        this.f26925q = i8;
        this.f26926r = objArr2;
        this.f26927s = i9;
        this.f26928t = i10;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6597H
    /* renamed from: a */
    public final int mo11811a(Object[] objArr) {
        Object[] objArr2 = this.f26924p;
        int i8 = this.f26928t;
        System.arraycopy(objArr2, 0, objArr, 0, i8);
        return i8;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6597H
    /* renamed from: b */
    public final int mo11812b() {
        return this.f26928t;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.f26926r;
            if (objArr.length != 0) {
                int m11080I = AbstractC6453h.m11080I(obj.hashCode());
                while (true) {
                    int i8 = m11080I & this.f26927s;
                    Object obj2 = objArr[i8];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    m11080I = i8 + 1;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6597H
    /* renamed from: h */
    public final int mo11813h() {
        return 0;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6621N, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f26925q;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        AbstractC6609K abstractC6609K = this.f26860n;
        if (abstractC6609K == null) {
            abstractC6609K = AbstractC6609K.m11824l(this.f26928t, this.f26924p);
            this.f26860n = abstractC6609K;
        }
        return abstractC6609K.listIterator(0);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6597H
    /* renamed from: j */
    public final Object[] mo11814j() {
        return this.f26924p;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f26928t;
    }
}
