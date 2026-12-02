package p050F6;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;
import p008B.AbstractC0203L;
import p195W6.AbstractC5444k;
import p349o.AbstractC10303E;

/* renamed from: F6.K */
/* loaded from: classes3.dex */
public final class C1129K extends AbstractC1137f implements RandomAccess {

    /* renamed from: m */
    public final Object[] f3925m;

    /* renamed from: n */
    public final int f3926n;

    /* renamed from: o */
    public int f3927o;

    /* renamed from: p */
    public int f3928p;

    public C1129K(int i8, Object[] objArr) {
        this.f3925m = objArr;
        if (i8 < 0) {
            throw new IllegalArgumentException(AbstractC10303E.m16467u(i8, "ring buffer filled size should not be negative but it is ").toString());
        }
        if (i8 <= objArr.length) {
            this.f3926n = objArr.length;
            this.f3928p = i8;
        } else {
            StringBuilder m16470x = AbstractC10303E.m16470x("ring buffer filled size: ", i8, " cannot be larger than the buffer size: ");
            m16470x.append(objArr.length);
            throw new IllegalArgumentException(m16470x.toString().toString());
        }
    }

    @Override // p050F6.AbstractC1132a
    /* renamed from: a */
    public final int mo2237a() {
        return this.f3928p;
    }

    @Override // java.util.List
    public final Object get(int i8) {
        int mo2237a = mo2237a();
        if (i8 < 0 || i8 >= mo2237a) {
            throw new IndexOutOfBoundsException(AbstractC0203L.m509j(i8, mo2237a, "index: ", ", size: "));
        }
        return this.f3925m[(this.f3927o + i8) % this.f3926n];
    }

    /* renamed from: h */
    public final void m2239h(int i8) {
        if (i8 < 0) {
            throw new IllegalArgumentException(AbstractC10303E.m16467u(i8, "n shouldn't be negative but it is ").toString());
        }
        if (i8 > this.f3928p) {
            StringBuilder m16470x = AbstractC10303E.m16470x("n shouldn't be greater than the buffer size: n = ", i8, ", size = ");
            m16470x.append(this.f3928p);
            throw new IllegalArgumentException(m16470x.toString().toString());
        }
        if (i8 > 0) {
            int i9 = this.f3927o;
            int i10 = this.f3926n;
            int i11 = (i9 + i8) % i10;
            Object[] objArr = this.f3925m;
            if (i9 > i11) {
                Arrays.fill(objArr, i9, i10, (Object) null);
                Arrays.fill(objArr, 0, i11, (Object) null);
            } else {
                Arrays.fill(objArr, i9, i11, (Object) null);
            }
            this.f3927o = i11;
            this.f3928p -= i8;
        }
    }

    @Override // p050F6.AbstractC1137f, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new C1128J(this);
    }

    @Override // p050F6.AbstractC1132a, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[mo2237a()]);
    }

    @Override // p050F6.AbstractC1132a, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        Object[] objArr2;
        AbstractC5444k.m9028h(objArr, "array");
        int length = objArr.length;
        int i8 = this.f3928p;
        if (length < i8) {
            objArr = Arrays.copyOf(objArr, i8);
            AbstractC5444k.m9027g(objArr, "copyOf(...)");
        }
        int i9 = this.f3928p;
        int i10 = this.f3927o;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            objArr2 = this.f3925m;
            if (i12 >= i9 || i10 >= this.f3926n) {
                break;
            }
            objArr[i12] = objArr2[i10];
            i12++;
            i10++;
        }
        while (i12 < i9) {
            objArr[i12] = objArr2[i11];
            i12++;
            i11++;
        }
        if (i9 < objArr.length) {
            objArr[i9] = null;
        }
        return objArr;
    }
}
