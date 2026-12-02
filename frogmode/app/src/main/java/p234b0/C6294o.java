package p234b0;

import java.util.Arrays;
import p042E7.C0943p;
import p050F6.AbstractC1145n;
import p129P.AbstractC3487a;
import p129P.AbstractC3489c;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p195W6.AbstractC5444k;
import p241b7.C6432d;
import p252d0.C6817a;
import p252d0.C6818b;

/* renamed from: b0.o */
/* loaded from: classes.dex */
public final class C6294o {

    /* renamed from: e */
    public static final C6294o f25464e = new C6294o(0, 0, new Object[0], null);

    /* renamed from: a */
    public int f25465a;

    /* renamed from: b */
    public int f25466b;

    /* renamed from: c */
    public final C6818b f25467c;

    /* renamed from: d */
    public Object[] f25468d;

    public C6294o(int i8, int i9, Object[] objArr, C6818b c6818b) {
        this.f25465a = i8;
        this.f25466b = i9;
        this.f25467c = c6818b;
        this.f25468d = objArr;
    }

    /* renamed from: j */
    public static C6294o m10846j(int i8, Object obj, Object obj2, int i9, Object obj3, Object obj4, int i10, C6818b c6818b) {
        if (i10 > 30) {
            return new C6294o(0, 0, new Object[]{obj, obj2, obj3, obj4}, c6818b);
        }
        int m6452c0 = AbstractC3489c.m6452c0(i8, i10);
        int m6452c02 = AbstractC3489c.m6452c0(i9, i10);
        if (m6452c0 != m6452c02) {
            return new C6294o((1 << m6452c0) | (1 << m6452c02), 0, m6452c0 < m6452c02 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, c6818b);
        }
        return new C6294o(0, 1 << m6452c0, new Object[]{m10846j(i8, obj, obj2, i9, obj3, obj4, i10 + 5, c6818b)}, c6818b);
    }

    /* renamed from: a */
    public final Object[] m10847a(int i8, int i9, int i10, Object obj, Object obj2, int i11, C6818b c6818b) {
        Object obj3 = this.f25468d[i8];
        C6294o m10846j = m10846j(obj3 != null ? obj3.hashCode() : 0, obj3, m10869x(i8), i10, obj, obj2, i11 + 5, c6818b);
        int m10865t = m10865t(i9);
        int i12 = m10865t + 1;
        Object[] objArr = this.f25468d;
        Object[] objArr2 = new Object[objArr.length - 1];
        AbstractC1145n.m2269c0(0, i8, 6, objArr, objArr2);
        AbstractC1145n.m2266Z(i8, i8 + 2, i12, objArr, objArr2);
        objArr2[m10865t - 1] = m10846j;
        AbstractC1145n.m2266Z(m10865t, i12, objArr.length, objArr, objArr2);
        return objArr2;
    }

    /* renamed from: b */
    public final int m10848b() {
        if (this.f25466b == 0) {
            return this.f25468d.length / 2;
        }
        int bitCount = Integer.bitCount(this.f25465a);
        int length = this.f25468d.length;
        for (int i8 = bitCount * 2; i8 < length; i8++) {
            bitCount += m10864s(i8).m10848b();
        }
        return bitCount;
    }

    /* renamed from: c */
    public final boolean m10849c(Object obj) {
        C6432d m6331f0 = AbstractC3487a.m6331f0(2, AbstractC3487a.m6345m0(0, this.f25468d.length));
        int i8 = m6331f0.f25935m;
        int i9 = m6331f0.f25936n;
        int i10 = m6331f0.f25937o;
        if ((i10 > 0 && i8 <= i9) || (i10 < 0 && i9 <= i8)) {
            while (!AbstractC5444k.m9023c(obj, this.f25468d[i8])) {
                if (i8 != i9) {
                    i8 += i10;
                }
            }
            return true;
        }
        return false;
    }

    /* renamed from: d */
    public final boolean m10850d(int i8, Object obj, int i9) {
        int m6452c0 = 1 << AbstractC3489c.m6452c0(i8, i9);
        if (m10854h(m6452c0)) {
            return AbstractC5444k.m9023c(obj, this.f25468d[m10852f(m6452c0)]);
        }
        if (!m10855i(m6452c0)) {
            return false;
        }
        C6294o m10864s = m10864s(m10865t(m6452c0));
        return i9 == 30 ? m10864s.m10849c(obj) : m10864s.m10850d(i8, obj, i9 + 5);
    }

    /* renamed from: e */
    public final boolean m10851e(C6294o c6294o) {
        if (this == c6294o) {
            return true;
        }
        if (this.f25466b != c6294o.f25466b || this.f25465a != c6294o.f25465a) {
            return false;
        }
        int length = this.f25468d.length;
        for (int i8 = 0; i8 < length; i8++) {
            if (this.f25468d[i8] != c6294o.f25468d[i8]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: f */
    public final int m10852f(int i8) {
        return Integer.bitCount((i8 - 1) & this.f25465a) * 2;
    }

    /* renamed from: g */
    public final Object m10853g(int i8, Object obj, int i9) {
        int m6452c0 = 1 << AbstractC3489c.m6452c0(i8, i9);
        if (m10854h(m6452c0)) {
            int m10852f = m10852f(m6452c0);
            if (AbstractC5444k.m9023c(obj, this.f25468d[m10852f])) {
                return m10869x(m10852f);
            }
            return null;
        }
        if (!m10855i(m6452c0)) {
            return null;
        }
        C6294o m10864s = m10864s(m10865t(m6452c0));
        if (i9 != 30) {
            return m10864s.m10853g(i8, obj, i9 + 5);
        }
        C6432d m6331f0 = AbstractC3487a.m6331f0(2, AbstractC3487a.m6345m0(0, m10864s.f25468d.length));
        int i10 = m6331f0.f25935m;
        int i11 = m6331f0.f25936n;
        int i12 = m6331f0.f25937o;
        if ((i12 <= 0 || i10 > i11) && (i12 >= 0 || i11 > i10)) {
            return null;
        }
        while (!AbstractC5444k.m9023c(obj, m10864s.f25468d[i10])) {
            if (i10 == i11) {
                return null;
            }
            i10 += i12;
        }
        return m10864s.m10869x(i10);
    }

    /* renamed from: h */
    public final boolean m10854h(int i8) {
        return (i8 & this.f25465a) != 0;
    }

    /* renamed from: i */
    public final boolean m10855i(int i8) {
        return (i8 & this.f25466b) != 0;
    }

    /* renamed from: k */
    public final C6294o m10856k(int i8, C6284e c6284e) {
        c6284e.m10844c(c6284e.f25453r - 1);
        c6284e.f25451p = m10869x(i8);
        Object[] objArr = this.f25468d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f25467c != c6284e.f25449n) {
            return new C6294o(0, 0, AbstractC3489c.m6477p(i8, objArr), c6284e.f25449n);
        }
        this.f25468d = AbstractC3489c.m6477p(i8, objArr);
        return this;
    }

    /* renamed from: l */
    public final C6294o m10857l(int i8, Object obj, Object obj2, int i9, C6284e c6284e) {
        C6284e c6284e2;
        C6294o m10857l;
        int m6452c0 = 1 << AbstractC3489c.m6452c0(i8, i9);
        boolean m10854h = m10854h(m6452c0);
        C6818b c6818b = this.f25467c;
        if (m10854h) {
            int m10852f = m10852f(m6452c0);
            if (!AbstractC5444k.m9023c(obj, this.f25468d[m10852f])) {
                c6284e.m10844c(c6284e.f25453r + 1);
                C6818b c6818b2 = c6284e.f25449n;
                if (c6818b != c6818b2) {
                    return new C6294o(this.f25465a ^ m6452c0, this.f25466b | m6452c0, m10847a(m10852f, m6452c0, i8, obj, obj2, i9, c6818b2), c6818b2);
                }
                this.f25468d = m10847a(m10852f, m6452c0, i8, obj, obj2, i9, c6818b2);
                this.f25465a ^= m6452c0;
                this.f25466b |= m6452c0;
                return this;
            }
            c6284e.f25451p = m10869x(m10852f);
            if (m10869x(m10852f) == obj2) {
                return this;
            }
            if (c6818b == c6284e.f25449n) {
                this.f25468d[m10852f + 1] = obj2;
                return this;
            }
            c6284e.f25452q++;
            Object[] objArr = this.f25468d;
            Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
            AbstractC5444k.m9027g(copyOf, "copyOf(this, size)");
            copyOf[m10852f + 1] = obj2;
            return new C6294o(this.f25465a, this.f25466b, copyOf, c6284e.f25449n);
        }
        if (!m10855i(m6452c0)) {
            c6284e.m10844c(c6284e.f25453r + 1);
            C6818b c6818b3 = c6284e.f25449n;
            int m10852f2 = m10852f(m6452c0);
            if (c6818b != c6818b3) {
                return new C6294o(this.f25465a | m6452c0, this.f25466b, AbstractC3489c.m6473n(this.f25468d, m10852f2, obj, obj2), c6818b3);
            }
            this.f25468d = AbstractC3489c.m6473n(this.f25468d, m10852f2, obj, obj2);
            this.f25465a |= m6452c0;
            return this;
        }
        int m10865t = m10865t(m6452c0);
        C6294o m10864s = m10864s(m10865t);
        if (i9 == 30) {
            C6432d m6331f0 = AbstractC3487a.m6331f0(2, AbstractC3487a.m6345m0(0, m10864s.f25468d.length));
            int i10 = m6331f0.f25935m;
            int i11 = m6331f0.f25936n;
            int i12 = m6331f0.f25937o;
            if ((i12 > 0 && i10 <= i11) || (i12 < 0 && i11 <= i10)) {
                while (!AbstractC5444k.m9023c(obj, m10864s.f25468d[i10])) {
                    if (i10 != i11) {
                        i10 += i12;
                    }
                }
                c6284e.f25451p = m10864s.m10869x(i10);
                if (m10864s.f25467c == c6284e.f25449n) {
                    m10864s.f25468d[i10 + 1] = obj2;
                    m10857l = m10864s;
                } else {
                    c6284e.f25452q++;
                    Object[] objArr2 = m10864s.f25468d;
                    Object[] copyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                    AbstractC5444k.m9027g(copyOf2, "copyOf(this, size)");
                    copyOf2[i10 + 1] = obj2;
                    m10857l = new C6294o(0, 0, copyOf2, c6284e.f25449n);
                }
                c6284e2 = c6284e;
            }
            c6284e.m10844c(c6284e.f25453r + 1);
            m10857l = new C6294o(0, 0, AbstractC3489c.m6473n(m10864s.f25468d, 0, obj, obj2), c6284e.f25449n);
            c6284e2 = c6284e;
        } else {
            c6284e2 = c6284e;
            m10857l = m10864s.m10857l(i8, obj, obj2, i9 + 5, c6284e2);
        }
        return m10864s == m10857l ? this : m10863r(m10865t, m10857l, c6284e2.f25449n);
    }

    /* renamed from: m */
    public final C6294o m10858m(C6294o c6294o, int i8, C6817a c6817a, C6284e c6284e) {
        int i9;
        Object[] objArr;
        C6294o m10846j;
        if (this == c6294o) {
            c6817a.f27294a += m10848b();
            return this;
        }
        int i10 = 1;
        if (i8 > 30) {
            C6818b c6818b = c6284e.f25449n;
            int i11 = c6294o.f25466b;
            Object[] objArr2 = this.f25468d;
            Object[] copyOf = Arrays.copyOf(objArr2, objArr2.length + c6294o.f25468d.length);
            AbstractC5444k.m9027g(copyOf, "copyOf(this, newSize)");
            int length = this.f25468d.length;
            C6432d m6331f0 = AbstractC3487a.m6331f0(2, AbstractC3487a.m6345m0(0, c6294o.f25468d.length));
            int i12 = m6331f0.f25935m;
            int i13 = m6331f0.f25936n;
            int i14 = m6331f0.f25937o;
            if ((i14 > 0 && i12 <= i13) || (i14 < 0 && i13 <= i12)) {
                while (true) {
                    if (m10849c(c6294o.f25468d[i12])) {
                        c6817a.f27294a++;
                    } else {
                        Object[] objArr3 = c6294o.f25468d;
                        copyOf[length] = objArr3[i12];
                        copyOf[length + 1] = objArr3[i12 + 1];
                        length += 2;
                    }
                    if (i12 == i13) {
                        break;
                    }
                    i12 += i14;
                }
            }
            if (length != this.f25468d.length) {
                if (length == c6294o.f25468d.length) {
                    return c6294o;
                }
                if (length == copyOf.length) {
                    return new C6294o(0, 0, copyOf, c6818b);
                }
                Object[] copyOf2 = Arrays.copyOf(copyOf, length);
                AbstractC5444k.m9027g(copyOf2, "copyOf(this, newSize)");
                return new C6294o(0, 0, copyOf2, c6818b);
            }
        } else {
            int i15 = this.f25466b | c6294o.f25466b;
            int i16 = this.f25465a;
            int i17 = c6294o.f25465a;
            int i18 = (i16 ^ i17) & (~i15);
            int i19 = i16 & i17;
            int i20 = i18;
            while (i19 != 0) {
                int lowestOneBit = Integer.lowestOneBit(i19);
                if (AbstractC5444k.m9023c(this.f25468d[m10852f(lowestOneBit)], c6294o.f25468d[c6294o.m10852f(lowestOneBit)])) {
                    i20 |= lowestOneBit;
                } else {
                    i15 |= lowestOneBit;
                }
                i19 ^= lowestOneBit;
            }
            if (!((i15 & i20) == 0)) {
                AbstractC5157r.m8585g0("Check failed.");
                throw null;
            }
            C6294o c6294o2 = (AbstractC5444k.m9023c(this.f25467c, c6284e.f25449n) && this.f25465a == i20 && this.f25466b == i15) ? this : new C6294o(i20, i15, new Object[Integer.bitCount(i15) + (Integer.bitCount(i20) * 2)], null);
            int i21 = i15;
            int i22 = 0;
            while (i21 != 0) {
                int lowestOneBit2 = Integer.lowestOneBit(i21);
                Object[] objArr4 = c6294o2.f25468d;
                int length2 = (objArr4.length - i10) - i22;
                if (m10855i(lowestOneBit2)) {
                    m10846j = m10864s(m10865t(lowestOneBit2));
                    if (c6294o.m10855i(lowestOneBit2)) {
                        m10846j = m10846j.m10858m(c6294o.m10864s(c6294o.m10865t(lowestOneBit2)), i8 + 5, c6817a, c6284e);
                        i9 = lowestOneBit2;
                        objArr = objArr4;
                    } else if (c6294o.m10854h(lowestOneBit2)) {
                        int m10852f = c6294o.m10852f(lowestOneBit2);
                        Object obj = c6294o.f25468d[m10852f];
                        Object m10869x = c6294o.m10869x(m10852f);
                        int i23 = c6284e.f25453r;
                        objArr = objArr4;
                        i9 = lowestOneBit2;
                        m10846j = m10846j.m10857l(obj != null ? obj.hashCode() : 0, obj, m10869x, i8 + 5, c6284e);
                        if (c6284e.f25453r == i23) {
                            c6817a.f27294a++;
                        }
                    } else {
                        i9 = lowestOneBit2;
                        objArr = objArr4;
                    }
                } else {
                    i9 = lowestOneBit2;
                    objArr = objArr4;
                    if (c6294o.m10855i(i9)) {
                        C6294o m10864s = c6294o.m10864s(c6294o.m10865t(i9));
                        if (m10854h(i9)) {
                            int m10852f2 = m10852f(i9);
                            Object obj2 = this.f25468d[m10852f2];
                            int i24 = i8 + 5;
                            if (m10864s.m10850d(obj2 != null ? obj2.hashCode() : 0, obj2, i24)) {
                                c6817a.f27294a++;
                            } else {
                                m10846j = m10864s.m10857l(obj2 != null ? obj2.hashCode() : 0, obj2, m10869x(m10852f2), i24, c6284e);
                            }
                        }
                        m10846j = m10864s;
                    } else {
                        int m10852f3 = m10852f(i9);
                        Object obj3 = this.f25468d[m10852f3];
                        Object m10869x2 = m10869x(m10852f3);
                        int m10852f4 = c6294o.m10852f(i9);
                        Object obj4 = c6294o.f25468d[m10852f4];
                        m10846j = m10846j(obj3 != null ? obj3.hashCode() : 0, obj3, m10869x2, obj4 != null ? obj4.hashCode() : 0, obj4, c6294o.m10869x(m10852f4), i8 + 5, c6284e.f25449n);
                    }
                }
                objArr[length2] = m10846j;
                i22++;
                i21 ^= i9;
                i10 = 1;
            }
            int i25 = 0;
            while (i20 != 0) {
                int lowestOneBit3 = Integer.lowestOneBit(i20);
                int i26 = i25 * 2;
                if (c6294o.m10854h(lowestOneBit3)) {
                    int m10852f5 = c6294o.m10852f(lowestOneBit3);
                    Object[] objArr5 = c6294o2.f25468d;
                    objArr5[i26] = c6294o.f25468d[m10852f5];
                    objArr5[i26 + 1] = c6294o.m10869x(m10852f5);
                    if (m10854h(lowestOneBit3)) {
                        c6817a.f27294a++;
                    }
                } else {
                    int m10852f6 = m10852f(lowestOneBit3);
                    Object[] objArr6 = c6294o2.f25468d;
                    objArr6[i26] = this.f25468d[m10852f6];
                    objArr6[i26 + 1] = m10869x(m10852f6);
                }
                i25++;
                i20 ^= lowestOneBit3;
            }
            if (!m10851e(c6294o2)) {
                return c6294o.m10851e(c6294o2) ? c6294o : c6294o2;
            }
        }
        return this;
    }

    /* renamed from: n */
    public final C6294o m10859n(int i8, Object obj, int i9, C6284e c6284e) {
        C6294o m10859n;
        int m6452c0 = 1 << AbstractC3489c.m6452c0(i8, i9);
        if (m10854h(m6452c0)) {
            int m10852f = m10852f(m6452c0);
            if (AbstractC5444k.m9023c(obj, this.f25468d[m10852f])) {
                return m10861p(m10852f, m6452c0, c6284e);
            }
        } else if (m10855i(m6452c0)) {
            int m10865t = m10865t(m6452c0);
            C6294o m10864s = m10864s(m10865t);
            if (i9 == 30) {
                C6432d m6331f0 = AbstractC3487a.m6331f0(2, AbstractC3487a.m6345m0(0, m10864s.f25468d.length));
                int i10 = m6331f0.f25935m;
                int i11 = m6331f0.f25936n;
                int i12 = m6331f0.f25937o;
                if ((i12 > 0 && i10 <= i11) || (i12 < 0 && i11 <= i10)) {
                    while (!AbstractC5444k.m9023c(obj, m10864s.f25468d[i10])) {
                        if (i10 != i11) {
                            i10 += i12;
                        }
                    }
                    m10859n = m10864s.m10856k(i10, c6284e);
                }
                m10859n = m10864s;
                break;
            }
            m10859n = m10864s.m10859n(i8, obj, i9 + 5, c6284e);
            return m10862q(m10864s, m10859n, m10865t, m6452c0, c6284e.f25449n);
        }
        return this;
    }

    /* renamed from: o */
    public final C6294o m10860o(int i8, Object obj, Object obj2, int i9, C6284e c6284e) {
        C6294o c6294o;
        C6294o m10860o;
        int m6452c0 = 1 << AbstractC3489c.m6452c0(i8, i9);
        if (m10854h(m6452c0)) {
            int m10852f = m10852f(m6452c0);
            if (AbstractC5444k.m9023c(obj, this.f25468d[m10852f]) && AbstractC5444k.m9023c(obj2, m10869x(m10852f))) {
                return m10861p(m10852f, m6452c0, c6284e);
            }
        } else if (m10855i(m6452c0)) {
            int m10865t = m10865t(m6452c0);
            C6294o m10864s = m10864s(m10865t);
            if (i9 == 30) {
                C6432d m6331f0 = AbstractC3487a.m6331f0(2, AbstractC3487a.m6345m0(0, m10864s.f25468d.length));
                int i10 = m6331f0.f25935m;
                int i11 = m6331f0.f25936n;
                int i12 = m6331f0.f25937o;
                if ((i12 > 0 && i10 <= i11) || (i12 < 0 && i11 <= i10)) {
                    while (true) {
                        if (!AbstractC5444k.m9023c(obj, m10864s.f25468d[i10]) || !AbstractC5444k.m9023c(obj2, m10864s.m10869x(i10))) {
                            if (i10 == i11) {
                                break;
                            }
                            i10 += i12;
                        } else {
                            m10860o = m10864s.m10856k(i10, c6284e);
                            break;
                        }
                    }
                    c6294o = m10864s;
                }
                m10860o = m10864s;
                c6294o = m10864s;
            } else {
                c6294o = m10864s;
                m10860o = c6294o.m10860o(i8, obj, obj2, i9 + 5, c6284e);
            }
            return m10862q(c6294o, m10860o, m10865t, m6452c0, c6284e.f25449n);
        }
        return this;
    }

    /* renamed from: p */
    public final C6294o m10861p(int i8, int i9, C6284e c6284e) {
        c6284e.m10844c(c6284e.f25453r - 1);
        c6284e.f25451p = m10869x(i8);
        Object[] objArr = this.f25468d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f25467c != c6284e.f25449n) {
            return new C6294o(i9 ^ this.f25465a, this.f25466b, AbstractC3489c.m6477p(i8, objArr), c6284e.f25449n);
        }
        this.f25468d = AbstractC3489c.m6477p(i8, objArr);
        this.f25465a ^= i9;
        return this;
    }

    /* renamed from: q */
    public final C6294o m10862q(C6294o c6294o, C6294o c6294o2, int i8, int i9, C6818b c6818b) {
        C6818b c6818b2 = this.f25467c;
        if (c6294o2 != null) {
            return (c6818b2 == c6818b || c6294o != c6294o2) ? m10863r(i8, c6294o2, c6818b) : this;
        }
        Object[] objArr = this.f25468d;
        if (objArr.length == 1) {
            return null;
        }
        if (c6818b2 != c6818b) {
            return new C6294o(this.f25465a, i9 ^ this.f25466b, AbstractC3489c.m6478q(i8, objArr), c6818b);
        }
        this.f25468d = AbstractC3489c.m6478q(i8, objArr);
        this.f25466b ^= i9;
        return this;
    }

    /* renamed from: r */
    public final C6294o m10863r(int i8, C6294o c6294o, C6818b c6818b) {
        Object[] objArr = this.f25468d;
        if (objArr.length == 1 && c6294o.f25468d.length == 2 && c6294o.f25466b == 0) {
            c6294o.f25465a = this.f25466b;
            return c6294o;
        }
        if (this.f25467c == c6818b) {
            objArr[i8] = c6294o;
            return this;
        }
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        AbstractC5444k.m9027g(copyOf, "copyOf(this, size)");
        copyOf[i8] = c6294o;
        return new C6294o(this.f25465a, this.f25466b, copyOf, c6818b);
    }

    /* renamed from: s */
    public final C6294o m10864s(int i8) {
        Object obj = this.f25468d[i8];
        AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode>");
        return (C6294o) obj;
    }

    /* renamed from: t */
    public final int m10865t(int i8) {
        return (this.f25468d.length - 1) - Integer.bitCount((i8 - 1) & this.f25466b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00d1, code lost:
    
        if (r14 != null) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00dd, code lost:
    
        r14.f3376o = m10868w(r12, r4, (p234b0.C6294o) r14.f3376o);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00e7, code lost:
    
        return r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00da, code lost:
    
        if (r14 == null) goto L35;
     */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C0943p m10866u(Object obj, int i8, Object obj2, int i9) {
        C0943p m10866u;
        int m6452c0 = 1 << AbstractC3489c.m6452c0(i8, i9);
        if (m10854h(m6452c0)) {
            int m10852f = m10852f(m6452c0);
            if (!AbstractC5444k.m9023c(obj, this.f25468d[m10852f])) {
                return new C0943p(new C6294o(this.f25465a ^ m6452c0, this.f25466b | m6452c0, m10847a(m10852f, m6452c0, i8, obj, obj2, i9, null), null), 1);
            }
            if (m10869x(m10852f) != obj2) {
                Object[] objArr = this.f25468d;
                Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
                AbstractC5444k.m9027g(copyOf, "copyOf(this, size)");
                copyOf[m10852f + 1] = obj2;
                return new C0943p(new C6294o(this.f25465a, this.f25466b, copyOf, null), 0);
            }
        } else {
            if (!m10855i(m6452c0)) {
                return new C0943p(new C6294o(this.f25465a | m6452c0, this.f25466b, AbstractC3489c.m6473n(this.f25468d, m10852f(m6452c0), obj, obj2), null), 1);
            }
            int m10865t = m10865t(m6452c0);
            C6294o m10864s = m10864s(m10865t);
            if (i9 == 30) {
                C6432d m6331f0 = AbstractC3487a.m6331f0(2, AbstractC3487a.m6345m0(0, m10864s.f25468d.length));
                int i10 = m6331f0.f25935m;
                int i11 = m6331f0.f25936n;
                int i12 = m6331f0.f25937o;
                if ((i12 > 0 && i10 <= i11) || (i12 < 0 && i11 <= i10)) {
                    while (!AbstractC5444k.m9023c(obj, m10864s.f25468d[i10])) {
                        if (i10 != i11) {
                            i10 += i12;
                        }
                    }
                    if (obj2 == m10864s.m10869x(i10)) {
                        m10866u = null;
                    } else {
                        Object[] objArr2 = m10864s.f25468d;
                        Object[] copyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                        AbstractC5444k.m9027g(copyOf2, "copyOf(this, size)");
                        copyOf2[i10 + 1] = obj2;
                        m10866u = new C0943p(new C6294o(0, 0, copyOf2, null), 0);
                    }
                }
                m10866u = new C0943p(new C6294o(0, 0, AbstractC3489c.m6473n(m10864s.f25468d, 0, obj, obj2), null), 1);
                break;
            }
            m10866u = m10864s.m10866u(obj, i8, obj2, i9 + 5);
        }
        return null;
    }

    /* renamed from: v */
    public final C6294o m10867v(int i8, C5112U c5112u, int i9) {
        C6294o m10867v;
        int m6452c0 = 1 << AbstractC3489c.m6452c0(i8, i9);
        if (m10854h(m6452c0)) {
            int m10852f = m10852f(m6452c0);
            if (AbstractC5444k.m9023c(c5112u, this.f25468d[m10852f])) {
                Object[] objArr = this.f25468d;
                if (objArr.length != 2) {
                    return new C6294o(this.f25465a ^ m6452c0, this.f25466b, AbstractC3489c.m6477p(m10852f, objArr), null);
                }
                return null;
            }
            return this;
        }
        if (m10855i(m6452c0)) {
            int m10865t = m10865t(m6452c0);
            C6294o m10864s = m10864s(m10865t);
            if (i9 == 30) {
                C6432d m6331f0 = AbstractC3487a.m6331f0(2, AbstractC3487a.m6345m0(0, m10864s.f25468d.length));
                int i10 = m6331f0.f25935m;
                int i11 = m6331f0.f25936n;
                int i12 = m6331f0.f25937o;
                if ((i12 > 0 && i10 <= i11) || (i12 < 0 && i11 <= i10)) {
                    while (!AbstractC5444k.m9023c(c5112u, m10864s.f25468d[i10])) {
                        if (i10 != i11) {
                            i10 += i12;
                        }
                    }
                    Object[] objArr2 = m10864s.f25468d;
                    m10867v = objArr2.length == 2 ? null : new C6294o(0, 0, AbstractC3489c.m6477p(i10, objArr2), null);
                }
                m10867v = m10864s;
                break;
            }
            m10867v = m10864s.m10867v(i8, c5112u, i9 + 5);
            if (m10867v == null) {
                Object[] objArr3 = this.f25468d;
                if (objArr3.length != 1) {
                    return new C6294o(this.f25465a, m6452c0 ^ this.f25466b, AbstractC3489c.m6478q(m10865t, objArr3), null);
                }
                return null;
            }
            if (m10864s != m10867v) {
                return m10868w(m10865t, m6452c0, m10867v);
            }
        }
        return this;
    }

    /* renamed from: w */
    public final C6294o m10868w(int i8, int i9, C6294o c6294o) {
        Object[] objArr = c6294o.f25468d;
        if (objArr.length != 2 || c6294o.f25466b != 0) {
            Object[] objArr2 = this.f25468d;
            Object[] copyOf = Arrays.copyOf(objArr2, objArr2.length);
            AbstractC5444k.m9027g(copyOf, "copyOf(this, newSize)");
            copyOf[i8] = c6294o;
            return new C6294o(this.f25465a, this.f25466b, copyOf, null);
        }
        if (this.f25468d.length == 1) {
            c6294o.f25465a = this.f25466b;
            return c6294o;
        }
        int m10852f = m10852f(i9);
        Object[] objArr3 = this.f25468d;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] copyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        AbstractC5444k.m9027g(copyOf2, "copyOf(this, newSize)");
        AbstractC1145n.m2266Z(i8 + 2, i8 + 1, objArr3.length, copyOf2, copyOf2);
        AbstractC1145n.m2266Z(m10852f + 2, m10852f, i8, copyOf2, copyOf2);
        copyOf2[m10852f] = obj;
        copyOf2[m10852f + 1] = obj2;
        return new C6294o(this.f25465a ^ i9, i9 ^ this.f25466b, copyOf2, null);
    }

    /* renamed from: x */
    public final Object m10869x(int i8) {
        return this.f25468d[i8 + 1];
    }
}
