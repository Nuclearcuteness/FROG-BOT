package com.google.android.gms.internal.cast;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p008B.AbstractC0203L;

/* renamed from: com.google.android.gms.internal.cast.j2 */
/* loaded from: classes3.dex */
public final class C6712j2 extends AbstractC6666Y1 implements RandomAccess, InterfaceC6716k2, InterfaceC6596G2 {

    /* renamed from: p */
    public static final C6712j2 f27114p = new C6712j2(new int[0], 0, false);

    /* renamed from: n */
    public int[] f27115n;

    /* renamed from: o */
    public int f27116o;

    public C6712j2(int[] iArr, int i8, boolean z8) {
        super(z8);
        this.f27115n = iArr;
        this.f27116o = i8;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i8, Object obj) {
        int i9;
        int intValue = ((Integer) obj).intValue();
        m11903a();
        if (i8 < 0 || i8 > (i9 = this.f27116o)) {
            throw new IndexOutOfBoundsException(AbstractC0203L.m509j(i8, this.f27116o, "Index:", ", Size:"));
        }
        int i10 = i8 + 1;
        int[] iArr = this.f27115n;
        if (i9 < iArr.length) {
            System.arraycopy(iArr, i8, iArr, i10, i9 - i8);
        } else {
            int[] iArr2 = new int[((i9 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i8);
            System.arraycopy(this.f27115n, i8, iArr2, i10, this.f27116o - i8);
            this.f27115n = iArr2;
        }
        this.f27115n[i8] = intValue;
        this.f27116o++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6666Y1, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m11903a();
        Charset charset = AbstractC6732o2.f27140a;
        collection.getClass();
        if (!(collection instanceof C6712j2)) {
            return super.addAll(collection);
        }
        C6712j2 c6712j2 = (C6712j2) collection;
        int i8 = c6712j2.f27116o;
        if (i8 == 0) {
            return false;
        }
        int i9 = this.f27116o;
        if (Integer.MAX_VALUE - i9 < i8) {
            throw new OutOfMemoryError();
        }
        int i10 = i9 + i8;
        int[] iArr = this.f27115n;
        if (i10 > iArr.length) {
            this.f27115n = Arrays.copyOf(iArr, i10);
        }
        System.arraycopy(c6712j2.f27115n, 0, this.f27115n, this.f27116o, c6712j2.f27116o);
        this.f27116o = i10;
        ((AbstractList) this).modCount++;
        return true;
    }

    /* renamed from: b */
    public final void m12011b(int i8) {
        m11903a();
        int i9 = this.f27116o;
        int[] iArr = this.f27115n;
        if (i9 == iArr.length) {
            int[] iArr2 = new int[((i9 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i9);
            this.f27115n = iArr2;
        }
        int[] iArr3 = this.f27115n;
        int i10 = this.f27116o;
        this.f27116o = i10 + 1;
        iArr3[i10] = i8;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6666Y1, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6712j2)) {
            return super.equals(obj);
        }
        C6712j2 c6712j2 = (C6712j2) obj;
        if (this.f27116o != c6712j2.f27116o) {
            return false;
        }
        int[] iArr = c6712j2.f27115n;
        for (int i8 = 0; i8 < this.f27116o; i8++) {
            if (this.f27115n[i8] != iArr[i8]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i8) {
        m12012h(i8);
        return Integer.valueOf(this.f27115n[i8]);
    }

    /* renamed from: h */
    public final void m12012h(int i8) {
        if (i8 < 0 || i8 >= this.f27116o) {
            throw new IndexOutOfBoundsException(AbstractC0203L.m509j(i8, this.f27116o, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6666Y1, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i8 = 1;
        for (int i9 = 0; i9 < this.f27116o; i9++) {
            i8 = (i8 * 31) + this.f27115n[i9];
        }
        return i8;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Integer) obj).intValue();
        int i8 = this.f27116o;
        for (int i9 = 0; i9 < i8; i9++) {
            if (this.f27115n[i9] == intValue) {
                return i9;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC6728n2
    /* renamed from: r */
    public final InterfaceC6728n2 mo11821r(int i8) {
        if (i8 >= this.f27116o) {
            return new C6712j2(Arrays.copyOf(this.f27115n, i8), this.f27116o, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6666Y1, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i8) {
        m11903a();
        m12012h(i8);
        int[] iArr = this.f27115n;
        int i9 = iArr[i8];
        if (i8 < this.f27116o - 1) {
            System.arraycopy(iArr, i8 + 1, iArr, i8, (r2 - i8) - 1);
        }
        this.f27116o--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i9);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i8, int i9) {
        m11903a();
        if (i9 < i8) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f27115n;
        System.arraycopy(iArr, i9, iArr, i8, this.f27116o - i9);
        this.f27116o -= i9 - i8;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i8, Object obj) {
        int intValue = ((Integer) obj).intValue();
        m11903a();
        m12012h(i8);
        int[] iArr = this.f27115n;
        int i9 = iArr[i8];
        iArr[i8] = intValue;
        return Integer.valueOf(i9);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f27116o;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6666Y1, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        m12011b(((Integer) obj).intValue());
        return true;
    }
}
