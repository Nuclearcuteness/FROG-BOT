package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;
import p349o.AbstractC10303E;

/* renamed from: androidx.datastore.preferences.protobuf.Y */
/* loaded from: classes3.dex */
public final class C6126Y extends AbstractC6130b implements RandomAccess {

    /* renamed from: p */
    public static final C6126Y f24661p = new C6126Y(new Object[0], 0, false);

    /* renamed from: n */
    public Object[] f24662n;

    /* renamed from: o */
    public int f24663o;

    public C6126Y(Object[] objArr, int i8, boolean z8) {
        this.f24668m = z8;
        this.f24662n = objArr;
        this.f24663o = i8;
    }

    /* renamed from: j */
    public static C6126Y m10373j() {
        return f24661p;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        m10379a();
        int i8 = this.f24663o;
        Object[] objArr = this.f24662n;
        if (i8 == objArr.length) {
            this.f24662n = Arrays.copyOf(objArr, ((i8 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f24662n;
        int i9 = this.f24663o;
        this.f24663o = i9 + 1;
        objArr2[i9] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i8) {
        m10374k(i8);
        return this.f24662n[i8];
    }

    /* renamed from: k */
    public final void m10374k(int i8) {
        if (i8 < 0 || i8 >= this.f24663o) {
            StringBuilder m16470x = AbstractC10303E.m16470x("Index:", i8, ", Size:");
            m16470x.append(this.f24663o);
            throw new IndexOutOfBoundsException(m16470x.toString());
        }
    }

    /* renamed from: l */
    public final C6126Y m10375l(int i8) {
        if (i8 >= this.f24663o) {
            return new C6126Y(Arrays.copyOf(this.f24662n, i8), this.f24663o, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC6130b, java.util.AbstractList, java.util.List
    public final Object remove(int i8) {
        m10379a();
        m10374k(i8);
        Object[] objArr = this.f24662n;
        Object obj = objArr[i8];
        if (i8 < this.f24663o - 1) {
            System.arraycopy(objArr, i8 + 1, objArr, i8, (r2 - i8) - 1);
        }
        this.f24663o--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i8, Object obj) {
        m10379a();
        m10374k(i8);
        Object[] objArr = this.f24662n;
        Object obj2 = objArr[i8];
        objArr[i8] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f24663o;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i8, Object obj) {
        int i9;
        m10379a();
        if (i8 >= 0 && i8 <= (i9 = this.f24663o)) {
            Object[] objArr = this.f24662n;
            if (i9 < objArr.length) {
                System.arraycopy(objArr, i8, objArr, i8 + 1, i9 - i8);
            } else {
                Object[] objArr2 = new Object[((i9 * 3) / 2) + 1];
                System.arraycopy(objArr, 0, objArr2, 0, i8);
                System.arraycopy(this.f24662n, i8, objArr2, i8 + 1, this.f24663o - i8);
                this.f24662n = objArr2;
            }
            this.f24662n[i8] = obj;
            this.f24663o++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder m16470x = AbstractC10303E.m16470x("Index:", i8, ", Size:");
        m16470x.append(this.f24663o);
        throw new IndexOutOfBoundsException(m16470x.toString());
    }
}
