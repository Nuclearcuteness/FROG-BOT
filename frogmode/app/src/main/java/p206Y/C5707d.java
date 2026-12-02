package p206Y;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1148q;
import p195W6.AbstractC5444k;

/* renamed from: Y.d */
/* loaded from: classes.dex */
public final class C5707d implements RandomAccess {

    /* renamed from: m */
    public Object[] f22630m;

    /* renamed from: n */
    public C5704a f22631n;

    /* renamed from: o */
    public int f22632o = 0;

    public C5707d(Object[] objArr) {
        this.f22630m = objArr;
    }

    /* renamed from: a */
    public final void m9501a(int i8, Object obj) {
        m9509i(this.f22632o + 1);
        Object[] objArr = this.f22630m;
        int i9 = this.f22632o;
        if (i8 != i9) {
            AbstractC1145n.m2266Z(i8 + 1, i8, i9, objArr, objArr);
        }
        objArr[i8] = obj;
        this.f22632o++;
    }

    /* renamed from: b */
    public final void m9502b(Object obj) {
        m9509i(this.f22632o + 1);
        Object[] objArr = this.f22630m;
        int i8 = this.f22632o;
        objArr[i8] = obj;
        this.f22632o = i8 + 1;
    }

    /* renamed from: c */
    public final void m9503c(int i8, C5707d c5707d) {
        if (c5707d.m9511k()) {
            return;
        }
        m9509i(this.f22632o + c5707d.f22632o);
        Object[] objArr = this.f22630m;
        int i9 = this.f22632o;
        if (i8 != i9) {
            AbstractC1145n.m2266Z(c5707d.f22632o + i8, i8, i9, objArr, objArr);
        }
        AbstractC1145n.m2266Z(i8, 0, c5707d.f22632o, c5707d.f22630m, objArr);
        this.f22632o += c5707d.f22632o;
    }

    /* renamed from: d */
    public final void m9504d(int i8, List list) {
        if (list.isEmpty()) {
            return;
        }
        m9509i(list.size() + this.f22632o);
        Object[] objArr = this.f22630m;
        if (i8 != this.f22632o) {
            AbstractC1145n.m2266Z(list.size() + i8, i8, this.f22632o, objArr, objArr);
        }
        int size = list.size();
        for (int i9 = 0; i9 < size; i9++) {
            objArr[i8 + i9] = list.get(i9);
        }
        this.f22632o = list.size() + this.f22632o;
    }

    /* renamed from: e */
    public final boolean m9505e(int i8, Collection collection) {
        int i9 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        m9509i(collection.size() + this.f22632o);
        Object[] objArr = this.f22630m;
        if (i8 != this.f22632o) {
            AbstractC1145n.m2266Z(collection.size() + i8, i8, this.f22632o, objArr, objArr);
        }
        for (Object obj : collection) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            objArr[i9 + i8] = obj;
            i9 = i10;
        }
        this.f22632o = collection.size() + this.f22632o;
        return true;
    }

    /* renamed from: f */
    public final List m9506f() {
        C5704a c5704a = this.f22631n;
        if (c5704a != null) {
            return c5704a;
        }
        C5704a c5704a2 = new C5704a(this);
        this.f22631n = c5704a2;
        return c5704a2;
    }

    /* renamed from: g */
    public final void m9507g() {
        Object[] objArr = this.f22630m;
        int i8 = this.f22632o;
        while (true) {
            i8--;
            if (-1 >= i8) {
                this.f22632o = 0;
                return;
            }
            objArr[i8] = null;
        }
    }

    /* renamed from: h */
    public final boolean m9508h(Object obj) {
        int i8 = this.f22632o - 1;
        if (i8 >= 0) {
            for (int i9 = 0; !AbstractC5444k.m9023c(this.f22630m[i9], obj); i9++) {
                if (i9 != i8) {
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: i */
    public final void m9509i(int i8) {
        Object[] objArr = this.f22630m;
        if (objArr.length < i8) {
            Object[] copyOf = Arrays.copyOf(objArr, Math.max(i8, objArr.length * 2));
            AbstractC5444k.m9027g(copyOf, "copyOf(this, newSize)");
            this.f22630m = copyOf;
        }
    }

    /* renamed from: j */
    public final int m9510j(Object obj) {
        int i8 = this.f22632o;
        if (i8 <= 0) {
            return -1;
        }
        Object[] objArr = this.f22630m;
        int i9 = 0;
        while (!AbstractC5444k.m9023c(obj, objArr[i9])) {
            i9++;
            if (i9 >= i8) {
                return -1;
            }
        }
        return i9;
    }

    /* renamed from: k */
    public final boolean m9511k() {
        return this.f22632o == 0;
    }

    /* renamed from: l */
    public final boolean m9512l() {
        return this.f22632o != 0;
    }

    /* renamed from: m */
    public final boolean m9513m(Object obj) {
        int m9510j = m9510j(obj);
        if (m9510j < 0) {
            return false;
        }
        m9514n(m9510j);
        return true;
    }

    /* renamed from: n */
    public final Object m9514n(int i8) {
        Object[] objArr = this.f22630m;
        Object obj = objArr[i8];
        int i9 = this.f22632o;
        if (i8 != i9 - 1) {
            AbstractC1145n.m2266Z(i8, i8 + 1, i9, objArr, objArr);
        }
        int i10 = this.f22632o - 1;
        this.f22632o = i10;
        objArr[i10] = null;
        return obj;
    }

    /* renamed from: o */
    public final void m9515o(int i8, int i9) {
        if (i9 > i8) {
            int i10 = this.f22632o;
            if (i9 < i10) {
                Object[] objArr = this.f22630m;
                AbstractC1145n.m2266Z(i8, i9, i10, objArr, objArr);
            }
            int i11 = this.f22632o;
            int i12 = i11 - (i9 - i8);
            int i13 = i11 - 1;
            if (i12 <= i13) {
                int i14 = i12;
                while (true) {
                    this.f22630m[i14] = null;
                    if (i14 == i13) {
                        break;
                    } else {
                        i14++;
                    }
                }
            }
            this.f22632o = i12;
        }
    }

    /* renamed from: p */
    public final void m9516p(Comparator comparator) {
        Arrays.sort(this.f22630m, 0, this.f22632o, comparator);
    }
}
