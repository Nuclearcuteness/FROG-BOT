package com.google.android.gms.internal.cast;

import java.util.Arrays;
import java.util.Set;
import p244c1.AbstractC6453h;
import p244c1.AbstractC6463r;
import p349o.AbstractC10303E;

/* renamed from: com.google.android.gms.internal.cast.N */
/* loaded from: classes3.dex */
public abstract class AbstractC6621N extends AbstractC6597H implements Set, p304j$.util.Set {

    /* renamed from: o */
    public static final /* synthetic */ int f26859o = 0;

    /* renamed from: n */
    public transient AbstractC6609K f26860n;

    /* renamed from: k */
    public static int m11868k(int i8) {
        int max = Math.max(i8, 2);
        if (max >= 751619276) {
            if (max < 1073741824) {
                return 1073741824;
            }
            throw new IllegalArgumentException("collection too large");
        }
        int highestOneBit = Integer.highestOneBit(max - 1);
        do {
            highestOneBit += highestOneBit;
        } while (highestOneBit * 0.7d < max);
        return highestOneBit;
    }

    /* renamed from: l */
    public static AbstractC6621N m11869l(int i8, Object... objArr) {
        if (i8 == 0) {
            return C6660X.f26923v;
        }
        if (i8 == 1) {
            Object obj = objArr[0];
            obj.getClass();
            return new C6664Y(obj);
        }
        int m11868k = m11868k(i8);
        Object[] objArr2 = new Object[m11868k];
        int i9 = m11868k - 1;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < i8; i12++) {
            Object obj2 = objArr[i12];
            if (obj2 == null) {
                throw new NullPointerException(AbstractC10303E.m16467u(i12, "at index "));
            }
            int hashCode = obj2.hashCode();
            int m11080I = AbstractC6453h.m11080I(hashCode);
            while (true) {
                int i13 = m11080I & i9;
                Object obj3 = objArr2[i13];
                if (obj3 == null) {
                    objArr[i11] = obj2;
                    objArr2[i13] = obj2;
                    i10 += hashCode;
                    i11++;
                    break;
                }
                if (!obj3.equals(obj2)) {
                    m11080I++;
                }
            }
        }
        Arrays.fill(objArr, i11, i8, (Object) null);
        if (i11 == 1) {
            Object obj4 = objArr[0];
            obj4.getClass();
            return new C6664Y(obj4);
        }
        if (m11868k(i11) < m11868k / 2) {
            return m11869l(i11, objArr);
        }
        int length = objArr.length;
        if (i11 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i11);
        }
        return new C6660X(i10, i9, i11, objArr, objArr2);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AbstractC6621N) && (this instanceof C6660X)) {
            AbstractC6621N abstractC6621N = (AbstractC6621N) obj;
            abstractC6621N.getClass();
            if (abstractC6621N instanceof C6660X) {
                if (((C6660X) this).f26925q != obj.hashCode()) {
                    return false;
                }
            }
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Set)) {
            return false;
        }
        Set set = (Set) obj;
        try {
            if (size() == set.size()) {
                return containsAll(set);
            }
            return false;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return AbstractC6463r.m11180N(this);
    }
}
