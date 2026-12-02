package com.google.android.gms.internal.cast;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import p008B.AbstractC0203L;

/* renamed from: com.google.android.gms.internal.cast.v2 */
/* loaded from: classes3.dex */
public final class C6760v2 extends AbstractC6666Y1 implements RandomAccess, InterfaceC6724m2, InterfaceC6596G2 {

    /* renamed from: p */
    public static final C6760v2 f27179p = new C6760v2(new long[0], 0, false);

    /* renamed from: n */
    public long[] f27180n;

    /* renamed from: o */
    public int f27181o;

    public C6760v2(long[] jArr, int i8, boolean z8) {
        super(z8);
        this.f27180n = jArr;
        this.f27181o = i8;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i8, Object obj) {
        int i9;
        long longValue = ((Long) obj).longValue();
        m11903a();
        if (i8 < 0 || i8 > (i9 = this.f27181o)) {
            throw new IndexOutOfBoundsException(AbstractC0203L.m509j(i8, this.f27181o, "Index:", ", Size:"));
        }
        int i10 = i8 + 1;
        long[] jArr = this.f27180n;
        if (i9 < jArr.length) {
            System.arraycopy(jArr, i8, jArr, i10, i9 - i8);
        } else {
            long[] jArr2 = new long[((i9 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i8);
            System.arraycopy(this.f27180n, i8, jArr2, i10, this.f27181o - i8);
            this.f27180n = jArr2;
        }
        this.f27180n[i8] = longValue;
        this.f27181o++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6666Y1, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        m11903a();
        Charset charset = AbstractC6732o2.f27140a;
        collection.getClass();
        if (!(collection instanceof C6760v2)) {
            return super.addAll(collection);
        }
        C6760v2 c6760v2 = (C6760v2) collection;
        int i8 = c6760v2.f27181o;
        if (i8 == 0) {
            return false;
        }
        int i9 = this.f27181o;
        if (Integer.MAX_VALUE - i9 < i8) {
            throw new OutOfMemoryError();
        }
        int i10 = i9 + i8;
        long[] jArr = this.f27180n;
        if (i10 > jArr.length) {
            this.f27180n = Arrays.copyOf(jArr, i10);
        }
        System.arraycopy(c6760v2.f27180n, 0, this.f27180n, this.f27181o, c6760v2.f27181o);
        this.f27181o = i10;
        ((AbstractList) this).modCount++;
        return true;
    }

    /* renamed from: b */
    public final void m12050b(int i8) {
        if (i8 < 0 || i8 >= this.f27181o) {
            throw new IndexOutOfBoundsException(AbstractC0203L.m509j(i8, this.f27181o, "Index:", ", Size:"));
        }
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
        if (!(obj instanceof C6760v2)) {
            return super.equals(obj);
        }
        C6760v2 c6760v2 = (C6760v2) obj;
        if (this.f27181o != c6760v2.f27181o) {
            return false;
        }
        long[] jArr = c6760v2.f27180n;
        for (int i8 = 0; i8 < this.f27181o; i8++) {
            if (this.f27180n[i8] != jArr[i8]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i8) {
        m12050b(i8);
        return Long.valueOf(this.f27180n[i8]);
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6666Y1, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i8 = 1;
        for (int i9 = 0; i9 < this.f27181o; i9++) {
            long j8 = this.f27180n[i9];
            Charset charset = AbstractC6732o2.f27140a;
            i8 = (i8 * 31) + ((int) (j8 ^ (j8 >>> 32)));
        }
        return i8;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long longValue = ((Long) obj).longValue();
        int i8 = this.f27181o;
        for (int i9 = 0; i9 < i8; i9++) {
            if (this.f27180n[i9] == longValue) {
                return i9;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.cast.InterfaceC6728n2
    /* renamed from: r */
    public final /* bridge */ /* synthetic */ InterfaceC6728n2 mo11821r(int i8) {
        if (i8 >= this.f27181o) {
            return new C6760v2(Arrays.copyOf(this.f27180n, i8), this.f27181o, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6666Y1, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i8) {
        m11903a();
        m12050b(i8);
        long[] jArr = this.f27180n;
        long j8 = jArr[i8];
        if (i8 < this.f27181o - 1) {
            System.arraycopy(jArr, i8 + 1, jArr, i8, (r3 - i8) - 1);
        }
        this.f27181o--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j8);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i8, int i9) {
        m11903a();
        if (i9 < i8) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f27180n;
        System.arraycopy(jArr, i9, jArr, i8, this.f27181o - i9);
        this.f27181o -= i9 - i8;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i8, Object obj) {
        long longValue = ((Long) obj).longValue();
        m11903a();
        m12050b(i8);
        long[] jArr = this.f27180n;
        long j8 = jArr[i8];
        jArr[i8] = longValue;
        return Long.valueOf(j8);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f27181o;
    }

    @Override // com.google.android.gms.internal.cast.AbstractC6666Y1, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        long longValue = ((Long) obj).longValue();
        m11903a();
        int i8 = this.f27181o;
        long[] jArr = this.f27180n;
        if (i8 == jArr.length) {
            long[] jArr2 = new long[((i8 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i8);
            this.f27180n = jArr2;
        }
        long[] jArr3 = this.f27180n;
        int i9 = this.f27181o;
        this.f27181o = i9 + 1;
        jArr3[i9] = longValue;
        return true;
    }
}
