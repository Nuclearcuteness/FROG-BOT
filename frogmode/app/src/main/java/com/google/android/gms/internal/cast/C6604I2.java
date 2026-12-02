package com.google.android.gms.internal.cast;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
import p008B.AbstractC0203L;

/* renamed from: com.google.android.gms.internal.cast.I2 */
/* loaded from: classes3.dex */
public final class C6604I2 extends AbstractC6666Y1 implements RandomAccess {

    /* renamed from: p */
    public static final C6604I2 f26828p = new C6604I2(new Object[0], 0, false);

    /* renamed from: n */
    public Object[] f26829n;

    /* renamed from: o */
    public int f26830o;

    public C6604I2(Object[] objArr, int i8, boolean z8) {
        super(z8);
        this.f26829n = objArr;
        this.f26830o = i8;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i8, Object obj) {
        int i9;
        m11903a();
        if (i8 < 0 || i8 > (i9 = this.f26830o)) {
            throw new IndexOutOfBoundsException(AbstractC0203L.m509j(i8, this.f26830o, "Index:", ", Size:"));
        }
        int i10 = i8 + 1;
        Object[] objArr = this.f26829n;
        if (i9 < objArr.length) {
            System.arraycopy(objArr, i8, objArr, i10, i9 - i8);
        } else {
            Object[] objArr2 = new Object[((i9 * 3) / 2) + 1];
            System.arraycopy(objArr, 0, objArr2, 0, i8);
            System.arraycopy(this.f26829n, i8, objArr2, i10, this.f26830o - i8);
            this.f26829n = objArr2;
        }
        this.f26829n[i8] = obj;
        this.f26830o++;
        ((AbstractList) this).modCount++;
    }

    /* renamed from: b */
    public final void m11820b(int i8) {
        if (i8 < 0 || i8 >= this.f26830o) {
            throw new IndexOutOfBoundsException(AbstractC0203L.m509j(i8, this.f26830o, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i8) {
        m11820b(i8);
        return this.f26829n[i8];
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC6728n2
    /* renamed from: r */
    public final /* bridge */ /* synthetic */ InterfaceC6728n2 mo11821r(int i8) {
        if (i8 >= this.f26830o) {
            return new C6604I2(Arrays.copyOf(this.f26829n, i8), this.f26830o, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6666Y1, java.util.AbstractList, java.util.List
    public final Object remove(int i8) {
        m11903a();
        m11820b(i8);
        Object[] objArr = this.f26829n;
        Object obj = objArr[i8];
        if (i8 < this.f26830o - 1) {
            System.arraycopy(objArr, i8 + 1, objArr, i8, (r2 - i8) - 1);
        }
        this.f26830o--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i8, Object obj) {
        m11903a();
        m11820b(i8);
        Object[] objArr = this.f26829n;
        Object obj2 = objArr[i8];
        objArr[i8] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f26830o;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6666Y1, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m11903a();
        int i8 = this.f26830o;
        Object[] objArr = this.f26829n;
        if (i8 == objArr.length) {
            this.f26829n = Arrays.copyOf(objArr, ((i8 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f26829n;
        int i9 = this.f26830o;
        this.f26830o = i9 + 1;
        objArr2[i9] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
