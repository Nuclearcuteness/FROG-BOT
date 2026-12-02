package p301i6;

import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import java.util.SortedSet;
import p304j$.util.Objects;

/* renamed from: i6.W */
/* loaded from: classes.dex */
public abstract class AbstractC8323W extends AbstractC8313L implements Set, p304j$.util.Set {

    /* renamed from: o */
    public static final /* synthetic */ int f35912o = 0;

    /* renamed from: n */
    public transient AbstractC8318Q f35913n;

    /* renamed from: n */
    public static int m13940n(int i8) {
        int max = Math.max(i8, 2);
        if (max >= 751619276) {
            if (max < 1073741824) {
                return 1073741824;
            }
            throw new IllegalArgumentException("collection too large");
        }
        int highestOneBit = Integer.highestOneBit(max - 1) << 1;
        while (highestOneBit * 0.7d < max) {
            highestOneBit <<= 1;
        }
        return highestOneBit;
    }

    /* renamed from: o */
    public static AbstractC8323W m13941o(int i8, Object... objArr) {
        if (i8 == 0) {
            return C8366t0.f36006v;
        }
        if (i8 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new C8378z0(obj);
        }
        int m13940n = m13940n(i8);
        Object[] objArr2 = new Object[m13940n];
        int i9 = m13940n - 1;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < i8; i12++) {
            Object obj2 = objArr[i12];
            AbstractC8367u.m13976d(i12, obj2);
            int hashCode = obj2.hashCode();
            int m13997z = AbstractC8367u.m13997z(hashCode);
            while (true) {
                int i13 = m13997z & i9;
                Object obj3 = objArr2[i13];
                if (obj3 == null) {
                    objArr[i11] = obj2;
                    objArr2[i13] = obj2;
                    i10 += hashCode;
                    i11++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                m13997z++;
            }
        }
        Arrays.fill(objArr, i11, i8, (Object) null);
        if (i11 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new C8378z0(obj4);
        }
        if (m13940n(i11) < m13940n / 2) {
            return m13941o(i11, objArr);
        }
        int length = objArr.length;
        if (i11 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i11);
        }
        return new C8366t0(i10, i9, i11, objArr, objArr2);
    }

    /* renamed from: p */
    public static AbstractC8323W m13942p(Collection collection) {
        if ((collection instanceof AbstractC8323W) && !(collection instanceof SortedSet)) {
            AbstractC8323W abstractC8323W = (AbstractC8323W) collection;
            if (!abstractC8323W.mo13915l()) {
                return abstractC8323W;
            }
        }
        Object[] array = collection.toArray();
        return m13941o(array.length, array);
    }

    @Override // p301i6.AbstractC8313L
    /* renamed from: a */
    public AbstractC8318Q mo13910a() {
        AbstractC8318Q abstractC8318Q = this.f35913n;
        if (abstractC8318Q != null) {
            return abstractC8318Q;
        }
        AbstractC8318Q mo13943q = mo13943q();
        this.f35913n = mo13943q;
        return mo13943q;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AbstractC8323W) && m13944s() && ((AbstractC8323W) obj).m13944s() && hashCode() != obj.hashCode()) {
            return false;
        }
        return AbstractC8367u.m13984m(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return AbstractC8367u.m13988q(this);
    }

    /* renamed from: q */
    public AbstractC8318Q mo13943q() {
        Object[] array = toArray(AbstractC8313L.f35897m);
        C8316O c8316o = AbstractC8318Q.f35904n;
        return AbstractC8318Q.m13920n(array.length, array);
    }

    /* renamed from: s */
    public boolean m13944s() {
        return this instanceof C8366t0;
    }
}
