package p330l6;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import p129P.AbstractC3487a;
import p241b7.AbstractC6437i;

/* renamed from: l6.b */
/* loaded from: classes3.dex */
public final class C10060b extends AbstractList implements RandomAccess, Serializable {

    /* renamed from: m */
    public final int[] f43173m;

    /* renamed from: n */
    public final int f43174n;

    /* renamed from: o */
    public final int f43175o;

    public C10060b(int i8, int i9, int[] iArr) {
        this.f43173m = iArr;
        this.f43174n = i8;
        this.f43175o = i9;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (obj instanceof Integer) {
            return AbstractC6437i.m11018H(((Integer) obj).intValue(), this.f43174n, this.f43175o, this.f43173m) != -1;
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C10060b)) {
            return super.equals(obj);
        }
        C10060b c10060b = (C10060b) obj;
        int size = size();
        if (c10060b.size() != size) {
            return false;
        }
        for (int i8 = 0; i8 < size; i8++) {
            if (this.f43173m[this.f43174n + i8] != c10060b.f43173m[c10060b.f43174n + i8]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i8) {
        AbstractC3487a.m6350q(i8, size());
        return Integer.valueOf(this.f43173m[this.f43174n + i8]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i8 = 1;
        for (int i9 = this.f43174n; i9 < this.f43175o; i9++) {
            i8 = (i8 * 31) + this.f43173m[i9];
        }
        return i8;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Integer) obj).intValue();
        int[] iArr = this.f43173m;
        int i8 = this.f43174n;
        int m11018H = AbstractC6437i.m11018H(intValue, i8, this.f43175o, iArr);
        if (m11018H >= 0) {
            return m11018H - i8;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int i8;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            int i9 = this.f43175o;
            while (true) {
                i9--;
                i8 = this.f43174n;
                if (i9 < i8) {
                    i9 = -1;
                    break;
                }
                if (this.f43173m[i9] == intValue) {
                    break;
                }
            }
            if (i9 >= 0) {
                return i9 - i8;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i8, Object obj) {
        Integer num = (Integer) obj;
        AbstractC3487a.m6350q(i8, size());
        int i9 = this.f43174n + i8;
        int[] iArr = this.f43173m;
        int i10 = iArr[i9];
        num.getClass();
        iArr[i9] = num.intValue();
        return Integer.valueOf(i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f43175o - this.f43174n;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i8, int i9) {
        AbstractC3487a.m6355v(i8, i9, size());
        if (i8 == i9) {
            return Collections.EMPTY_LIST;
        }
        int i10 = this.f43174n;
        return new C10060b(i8 + i10, i10 + i9, this.f43173m);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        StringBuilder sb = new StringBuilder(size() * 5);
        sb.append('[');
        int[] iArr = this.f43173m;
        int i8 = this.f43174n;
        sb.append(iArr[i8]);
        while (true) {
            i8++;
            if (i8 >= this.f43175o) {
                sb.append(']');
                return sb.toString();
            }
            sb.append(", ");
            sb.append(iArr[i8]);
        }
    }
}
