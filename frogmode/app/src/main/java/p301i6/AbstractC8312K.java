package p301i6;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: i6.K */
/* loaded from: classes3.dex */
public abstract class AbstractC8312K {

    /* renamed from: a */
    public Object[] f35894a;

    /* renamed from: b */
    public int f35895b;

    /* renamed from: c */
    public boolean f35896c;

    public AbstractC8312K(int i8) {
        AbstractC8367u.m13979g(i8, "initialCapacity");
        this.f35894a = new Object[i8];
        this.f35895b = 0;
    }

    /* renamed from: g */
    public static int m13903g(int i8, int i9) {
        if (i9 < 0) {
            throw new IllegalArgumentException("cannot store more than MAX_VALUE elements");
        }
        if (i9 <= i8) {
            return i8;
        }
        int i10 = i8 + (i8 >> 1) + 1;
        if (i10 < i9) {
            i10 = Integer.highestOneBit(i9 - 1) << 1;
        }
        if (i10 < 0) {
            return Integer.MAX_VALUE;
        }
        return i10;
    }

    /* renamed from: a */
    public final void m13904a(Object obj) {
        obj.getClass();
        m13909f(1);
        Object[] objArr = this.f35894a;
        int i8 = this.f35895b;
        this.f35895b = i8 + 1;
        objArr[i8] = obj;
    }

    /* renamed from: b */
    public final void m13905b(Object... objArr) {
        int length = objArr.length;
        for (int i8 = 0; i8 < length; i8++) {
            AbstractC8367u.m13976d(i8, objArr[i8]);
        }
        m13909f(length);
        System.arraycopy(objArr, 0, this.f35894a, this.f35895b, length);
        this.f35895b += length;
    }

    /* renamed from: c */
    public abstract AbstractC8312K mo13906c(Object obj);

    /* renamed from: d */
    public void m13907d(Object obj) {
        m13904a(obj);
    }

    /* renamed from: e */
    public final void m13908e(Iterable iterable) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            m13909f(collection.size());
            if (collection instanceof AbstractC8313L) {
                this.f35895b = ((AbstractC8313L) collection).mo13911b(this.f35895b, this.f35894a);
                return;
            }
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            mo13906c(it.next());
        }
    }

    /* renamed from: f */
    public final void m13909f(int i8) {
        Object[] objArr = this.f35894a;
        int m13903g = m13903g(objArr.length, this.f35895b + i8);
        if (m13903g > objArr.length || this.f35896c) {
            this.f35894a = Arrays.copyOf(this.f35894a, m13903g);
            this.f35896c = false;
        }
    }
}
