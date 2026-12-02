package p223a0;

import java.util.Arrays;
import java.util.ListIterator;
import p050F6.AbstractC1145n;
import p096L0.C2774a;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p188W.AbstractC5157r;
import p195W6.AbstractC5444k;

/* renamed from: a0.e */
/* loaded from: classes3.dex */
public final class C5857e extends AbstractC5855c {

    /* renamed from: m */
    public final Object[] f23082m;

    /* renamed from: n */
    public final Object[] f23083n;

    /* renamed from: o */
    public final int f23084o;

    /* renamed from: p */
    public final int f23085p;

    public C5857e(int i8, int i9, Object[] objArr, Object[] objArr2) {
        this.f23082m = objArr;
        this.f23083n = objArr2;
        this.f23084o = i8;
        this.f23085p = i9;
        if (mo2237a() > 32) {
            int length = objArr2.length;
            return;
        }
        AbstractC5157r.m8583f0("Trie-based persistent vector should have at least 33 elements, got " + mo2237a());
        throw null;
    }

    /* renamed from: p */
    public static Object[] m9695p(Object[] objArr, int i8, int i9, Object obj, C2774a c2774a) {
        Object[] copyOf;
        int m6450b0 = AbstractC3489c.m6450b0(i9, i8);
        if (i8 == 0) {
            if (m6450b0 == 0) {
                copyOf = new Object[32];
            } else {
                copyOf = Arrays.copyOf(objArr, 32);
                AbstractC5444k.m9027g(copyOf, "copyOf(this, newSize)");
            }
            AbstractC1145n.m2266Z(m6450b0 + 1, m6450b0, 31, objArr, copyOf);
            c2774a.f9824a = objArr[31];
            copyOf[m6450b0] = obj;
            return copyOf;
        }
        Object[] copyOf2 = Arrays.copyOf(objArr, 32);
        AbstractC5444k.m9027g(copyOf2, "copyOf(this, newSize)");
        int i10 = i8 - 5;
        Object obj2 = objArr[m6450b0];
        AbstractC5444k.m9026f(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        copyOf2[m6450b0] = m9695p((Object[]) obj2, i10, i9, obj, c2774a);
        while (true) {
            m6450b0++;
            if (m6450b0 >= 32 || copyOf2[m6450b0] == null) {
                break;
            }
            Object obj3 = objArr[m6450b0];
            AbstractC5444k.m9026f(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            copyOf2[m6450b0] = m9695p((Object[]) obj3, i10, 0, c2774a.f9824a, c2774a);
        }
        return copyOf2;
    }

    /* renamed from: s */
    public static Object[] m9696s(Object[] objArr, int i8, int i9, C2774a c2774a) {
        Object[] m9696s;
        int m6450b0 = AbstractC3489c.m6450b0(i9, i8);
        if (i8 == 5) {
            c2774a.f9824a = objArr[m6450b0];
            m9696s = null;
        } else {
            Object obj = objArr[m6450b0];
            AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            m9696s = m9696s((Object[]) obj, i8 - 5, i9, c2774a);
        }
        if (m9696s == null && m6450b0 == 0) {
            return null;
        }
        Object[] copyOf = Arrays.copyOf(objArr, 32);
        AbstractC5444k.m9027g(copyOf, "copyOf(this, newSize)");
        copyOf[m6450b0] = m9696s;
        return copyOf;
    }

    /* renamed from: y */
    public static Object[] m9697y(Object[] objArr, int i8, int i9, Object obj) {
        int m6450b0 = AbstractC3489c.m6450b0(i9, i8);
        Object[] copyOf = Arrays.copyOf(objArr, 32);
        AbstractC5444k.m9027g(copyOf, "copyOf(this, newSize)");
        if (i8 == 0) {
            copyOf[m6450b0] = obj;
            return copyOf;
        }
        Object obj2 = copyOf[m6450b0];
        AbstractC5444k.m9026f(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        copyOf[m6450b0] = m9697y((Object[]) obj2, i8 - 5, i9, obj);
        return copyOf;
    }

    @Override // p050F6.AbstractC1132a
    /* renamed from: a */
    public final int mo2237a() {
        return this.f23084o;
    }

    @Override // java.util.List
    public final Object get(int i8) {
        Object[] objArr;
        AbstractC3487a.m6351r(i8, mo2237a());
        if (m9703x() <= i8) {
            objArr = this.f23083n;
        } else {
            objArr = this.f23082m;
            for (int i9 = this.f23085p; i9 > 0; i9 -= 5) {
                Object obj = objArr[AbstractC3489c.m6450b0(i8, i9)];
                AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArr = (Object[]) obj;
            }
        }
        return objArr[i8 & 31];
    }

    @Override // p223a0.AbstractC5855c
    /* renamed from: h */
    public final AbstractC5855c mo9688h(int i8, Object obj) {
        int i9 = this.f23084o;
        AbstractC3487a.m6354u(i8, i9);
        if (i8 == i9) {
            return mo9689j(obj);
        }
        int m9703x = m9703x();
        Object[] objArr = this.f23082m;
        if (i8 >= m9703x) {
            return m9698q(i8 - m9703x, obj, objArr);
        }
        C2774a c2774a = new C2774a(null);
        return m9698q(0, c2774a.f9824a, m9695p(objArr, this.f23085p, i8, obj, c2774a));
    }

    @Override // p223a0.AbstractC5855c
    /* renamed from: j */
    public final AbstractC5855c mo9689j(Object obj) {
        int m9703x = m9703x();
        int i8 = this.f23084o;
        int i9 = i8 - m9703x;
        Object[] objArr = this.f23082m;
        Object[] objArr2 = this.f23083n;
        if (i9 >= 32) {
            Object[] objArr3 = new Object[32];
            objArr3[0] = obj;
            return m9699t(objArr, objArr2, objArr3);
        }
        Object[] copyOf = Arrays.copyOf(objArr2, 32);
        AbstractC5444k.m9027g(copyOf, "copyOf(this, newSize)");
        copyOf[i9] = obj;
        return new C5857e(i8 + 1, this.f23085p, objArr, copyOf);
    }

    @Override // p223a0.AbstractC5855c
    /* renamed from: l */
    public final C5858f mo9691l() {
        return new C5858f(this, this.f23082m, this.f23083n, this.f23085p);
    }

    @Override // p050F6.AbstractC1137f, java.util.List
    public final ListIterator listIterator(int i8) {
        AbstractC3487a.m6354u(i8, this.f23084o);
        return new C5859g(i8, this.f23084o, (this.f23085p / 5) + 1, this.f23082m, this.f23083n);
    }

    @Override // p223a0.AbstractC5855c
    /* renamed from: m */
    public final AbstractC5855c mo9692m(C5854b c5854b) {
        C5858f c5858f = new C5858f(this, this.f23082m, this.f23083n, this.f23085p);
        c5858f.m9711G(c5854b);
        return c5858f.m9718j();
    }

    @Override // p223a0.AbstractC5855c
    /* renamed from: n */
    public final AbstractC5855c mo9693n(int i8) {
        AbstractC3487a.m6351r(i8, this.f23084o);
        int m9703x = m9703x();
        Object[] objArr = this.f23082m;
        int i9 = this.f23085p;
        return i8 >= m9703x ? m9702w(objArr, m9703x, i9, i8 - m9703x) : m9702w(m9701v(objArr, i9, i8, new C2774a(this.f23083n[0])), m9703x, i9, 0);
    }

    @Override // p223a0.AbstractC5855c
    /* renamed from: o */
    public final AbstractC5855c mo9694o(int i8, Object obj) {
        int i9 = this.f23084o;
        AbstractC3487a.m6351r(i8, i9);
        int m9703x = m9703x();
        Object[] objArr = this.f23082m;
        Object[] objArr2 = this.f23083n;
        int i10 = this.f23085p;
        if (m9703x > i8) {
            return new C5857e(i9, i10, m9697y(objArr, i10, i8, obj), objArr2);
        }
        Object[] copyOf = Arrays.copyOf(objArr2, 32);
        AbstractC5444k.m9027g(copyOf, "copyOf(this, newSize)");
        copyOf[i8 & 31] = obj;
        return new C5857e(i9, i10, objArr, copyOf);
    }

    /* renamed from: q */
    public final C5857e m9698q(int i8, Object obj, Object[] objArr) {
        int m9703x = m9703x();
        int i9 = this.f23084o;
        int i10 = i9 - m9703x;
        Object[] objArr2 = this.f23083n;
        Object[] copyOf = Arrays.copyOf(objArr2, 32);
        AbstractC5444k.m9027g(copyOf, "copyOf(this, newSize)");
        if (i10 < 32) {
            AbstractC1145n.m2266Z(i8 + 1, i8, i10, objArr2, copyOf);
            copyOf[i8] = obj;
            return new C5857e(i9 + 1, this.f23085p, objArr, copyOf);
        }
        Object obj2 = objArr2[31];
        AbstractC1145n.m2266Z(i8 + 1, i8, i10 - 1, objArr2, copyOf);
        copyOf[i8] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj2;
        return m9699t(objArr, copyOf, objArr3);
    }

    /* renamed from: t */
    public final C5857e m9699t(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i8 = this.f23084o;
        int i9 = i8 >> 5;
        int i10 = this.f23085p;
        if (i9 <= (1 << i10)) {
            return new C5857e(i8 + 1, i10, m9700u(i10, objArr, objArr2), objArr3);
        }
        Object[] objArr4 = new Object[32];
        objArr4[0] = objArr;
        int i11 = i10 + 5;
        return new C5857e(i8 + 1, i11, m9700u(i11, objArr4, objArr2), objArr3);
    }

    /* renamed from: u */
    public final Object[] m9700u(int i8, Object[] objArr, Object[] objArr2) {
        Object[] objArr3;
        int m6450b0 = AbstractC3489c.m6450b0(mo2237a() - 1, i8);
        if (objArr != null) {
            objArr3 = Arrays.copyOf(objArr, 32);
            AbstractC5444k.m9027g(objArr3, "copyOf(this, newSize)");
        } else {
            objArr3 = new Object[32];
        }
        if (i8 == 5) {
            objArr3[m6450b0] = objArr2;
            return objArr3;
        }
        objArr3[m6450b0] = m9700u(i8 - 5, (Object[]) objArr3[m6450b0], objArr2);
        return objArr3;
    }

    /* renamed from: v */
    public final Object[] m9701v(Object[] objArr, int i8, int i9, C2774a c2774a) {
        Object[] copyOf;
        int m6450b0 = AbstractC3489c.m6450b0(i9, i8);
        if (i8 == 0) {
            if (m6450b0 == 0) {
                copyOf = new Object[32];
            } else {
                copyOf = Arrays.copyOf(objArr, 32);
                AbstractC5444k.m9027g(copyOf, "copyOf(this, newSize)");
            }
            AbstractC1145n.m2266Z(m6450b0, m6450b0 + 1, 32, objArr, copyOf);
            copyOf[31] = c2774a.f9824a;
            c2774a.f9824a = objArr[m6450b0];
            return copyOf;
        }
        int m6450b02 = objArr[31] == null ? AbstractC3489c.m6450b0(m9703x() - 1, i8) : 31;
        Object[] copyOf2 = Arrays.copyOf(objArr, 32);
        AbstractC5444k.m9027g(copyOf2, "copyOf(this, newSize)");
        int i10 = i8 - 5;
        int i11 = m6450b0 + 1;
        if (i11 <= m6450b02) {
            while (true) {
                Object obj = copyOf2[m6450b02];
                AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                copyOf2[m6450b02] = m9701v((Object[]) obj, i10, 0, c2774a);
                if (m6450b02 == i11) {
                    break;
                }
                m6450b02--;
            }
        }
        Object obj2 = copyOf2[m6450b0];
        AbstractC5444k.m9026f(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        copyOf2[m6450b0] = m9701v((Object[]) obj2, i10, i9, c2774a);
        return copyOf2;
    }

    /* renamed from: w */
    public final AbstractC5855c m9702w(Object[] objArr, int i8, int i9, int i10) {
        int i11 = this.f23084o - i8;
        if (i11 != 1) {
            Object[] objArr2 = this.f23083n;
            Object[] copyOf = Arrays.copyOf(objArr2, 32);
            AbstractC5444k.m9027g(copyOf, "copyOf(this, newSize)");
            int i12 = i11 - 1;
            if (i10 < i12) {
                AbstractC1145n.m2266Z(i10, i10 + 1, i11, objArr2, copyOf);
            }
            copyOf[i12] = null;
            return new C5857e((i8 + i11) - 1, i9, objArr, copyOf);
        }
        if (i9 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
                AbstractC5444k.m9027g(objArr, "copyOf(this, newSize)");
            }
            return new C5862j(objArr);
        }
        C2774a c2774a = new C2774a(null);
        Object[] m9696s = m9696s(objArr, i9, i8 - 1, c2774a);
        AbstractC5444k.m9025e(m9696s);
        Object obj = c2774a.f9824a;
        AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr3 = (Object[]) obj;
        if (m9696s[1] != null) {
            return new C5857e(i8, i9, m9696s, objArr3);
        }
        Object obj2 = m9696s[0];
        AbstractC5444k.m9026f(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        return new C5857e(i8, i9 - 5, (Object[]) obj2, objArr3);
    }

    /* renamed from: x */
    public final int m9703x() {
        return (this.f23084o - 1) & (-32);
    }
}
