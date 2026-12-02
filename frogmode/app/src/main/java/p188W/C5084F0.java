package p188W;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p062H0.C1412v;
import p195W6.AbstractC5444k;
import p384s.C10838r;
import p384s.C10844x;

/* renamed from: W.F0 */
/* loaded from: classes.dex */
public final class C5084F0 {

    /* renamed from: a */
    public final C5080D0 f20557a;

    /* renamed from: b */
    public int[] f20558b;

    /* renamed from: c */
    public Object[] f20559c;

    /* renamed from: d */
    public ArrayList f20560d;

    /* renamed from: e */
    public HashMap f20561e;

    /* renamed from: f */
    public C10838r f20562f;

    /* renamed from: g */
    public int f20563g;

    /* renamed from: h */
    public int f20564h;

    /* renamed from: i */
    public int f20565i;

    /* renamed from: j */
    public int f20566j;

    /* renamed from: k */
    public int f20567k;

    /* renamed from: l */
    public int f20568l;

    /* renamed from: m */
    public int f20569m;

    /* renamed from: n */
    public int f20570n;

    /* renamed from: o */
    public int f20571o;

    /* renamed from: p */
    public final C1412v f20572p;

    /* renamed from: q */
    public final C1412v f20573q;

    /* renamed from: r */
    public final C1412v f20574r;

    /* renamed from: s */
    public C10838r f20575s;

    /* renamed from: t */
    public int f20576t;

    /* renamed from: u */
    public int f20577u;

    /* renamed from: v */
    public int f20578v;

    /* renamed from: w */
    public boolean f20579w;

    /* renamed from: x */
    public C5144k0 f20580x;

    public C5084F0(C5080D0 c5080d0) {
        this.f20557a = c5080d0;
        int[] iArr = c5080d0.f20535m;
        this.f20558b = iArr;
        Object[] objArr = c5080d0.f20537o;
        this.f20559c = objArr;
        this.f20560d = c5080d0.f20542t;
        this.f20561e = c5080d0.f20543u;
        this.f20562f = c5080d0.f20544v;
        int i8 = c5080d0.f20536n;
        this.f20563g = i8;
        this.f20564h = (iArr.length / 5) - i8;
        int i9 = c5080d0.f20538p;
        this.f20567k = i9;
        this.f20568l = objArr.length - i9;
        this.f20569m = i8;
        this.f20572p = new C1412v();
        this.f20573q = new C1412v();
        this.f20574r = new C1412v();
        this.f20577u = i8;
        this.f20578v = -1;
    }

    /* renamed from: h */
    public static int m8338h(int i8, int i9, int i10, int i11) {
        return i8 > i9 ? -(((i11 - i10) - i8) + 1) : i8;
    }

    /* renamed from: A */
    public final boolean m8339A() {
        C5127c m8347I;
        if (this.f20570n != 0) {
            AbstractC5157r.m8546A("Cannot remove group while inserting");
            throw null;
        }
        int i8 = this.f20576t;
        int i9 = this.f20565i;
        int m8356f = m8356f(this.f20558b, m8365p(i8));
        int m8365p = m8365p(this.f20576t);
        int m8594n = AbstractC5157r.m8594n(this.f20558b, m8365p) + this.f20576t;
        this.f20576t = m8594n;
        this.f20565i = m8356f(this.f20558b, m8365p(m8594n));
        int m8599s = AbstractC5157r.m8597q(this.f20558b, m8365p) ? 1 : AbstractC5157r.m8599s(this.f20558b, m8365p);
        int i10 = this.f20578v;
        HashMap hashMap = this.f20561e;
        if (hashMap != null && (m8347I = m8347I(i10)) != null) {
        }
        C5144k0 c5144k0 = this.f20580x;
        if (c5144k0 != null) {
            while (true) {
                ArrayList arrayList = c5144k0.f20693a;
                if (arrayList.isEmpty() || ((Number) AbstractC1147p.m2299K0(arrayList)).intValue() < i8) {
                    break;
                }
                c5144k0.m8418v();
            }
        }
        boolean m8340B = m8340B(i8, this.f20576t - i8);
        m8341C(m8356f, this.f20565i - m8356f, i8 - 1);
        this.f20576t = i8;
        this.f20565i = i9;
        this.f20571o -= m8599s;
        return m8340B;
    }

    /* renamed from: B */
    public final boolean m8340B(int i8, int i9) {
        if (i9 > 0) {
            ArrayList arrayList = this.f20560d;
            m8370u(i8);
            if (!arrayList.isEmpty()) {
                HashMap hashMap = this.f20561e;
                int i10 = i8 + i9;
                int m8598r = AbstractC5157r.m8598r(this.f20560d, i10, m8362m() - this.f20564h);
                if (m8598r >= this.f20560d.size()) {
                    m8598r--;
                }
                int i11 = m8598r + 1;
                int i12 = 0;
                while (m8598r >= 0) {
                    C5127c c5127c = (C5127c) this.f20560d.get(m8598r);
                    int m8353c = m8353c(c5127c);
                    if (m8353c < i8) {
                        break;
                    }
                    if (m8353c < i10) {
                        c5127c.f20662a = Integer.MIN_VALUE;
                        if (hashMap != null) {
                        }
                        if (i12 == 0) {
                            i12 = m8598r + 1;
                        }
                        i11 = m8598r;
                    }
                    m8598r--;
                }
                r0 = i11 < i12;
                if (r0) {
                    this.f20560d.subList(i11, i12).clear();
                }
            }
            this.f20563g = i8;
            this.f20564h += i9;
            int i13 = this.f20569m;
            if (i13 > i8) {
                this.f20569m = Math.max(i8, i13 - i9);
            }
            int i14 = this.f20577u;
            if (i14 >= this.f20563g) {
                this.f20577u = i14 - i9;
            }
            int i15 = this.f20578v;
            if (i15 >= 0 && AbstractC5157r.m8592l(this.f20558b, m8365p(i15))) {
                m8349K(i15);
            }
        }
        return r0;
    }

    /* renamed from: C */
    public final void m8341C(int i8, int i9, int i10) {
        if (i9 > 0) {
            int i11 = this.f20568l;
            int i12 = i8 + i9;
            m8371v(i12, i10);
            this.f20567k = i8;
            this.f20568l = i11 + i9;
            Arrays.fill(this.f20559c, i8, i12, (Object) null);
            int i13 = this.f20566j;
            if (i13 >= i8) {
                this.f20566j = i13 - i9;
            }
        }
    }

    /* renamed from: D */
    public final void m8342D() {
        int i8 = this.f20577u;
        this.f20576t = i8;
        this.f20565i = m8356f(this.f20558b, m8365p(i8));
    }

    /* renamed from: E */
    public final int m8343E(int[] iArr, int i8) {
        if (i8 >= m8362m()) {
            return this.f20559c.length - this.f20568l;
        }
        int m8602v = AbstractC5157r.m8602v(iArr, i8);
        return m8602v < 0 ? (this.f20559c.length - this.f20568l) + m8602v + 1 : m8602v;
    }

    /* renamed from: F */
    public final int m8344F(int i8, int i9) {
        int m8343E = m8343E(this.f20558b, m8365p(i8));
        int i10 = m8343E + i9;
        if (i10 >= m8343E && i10 < m8356f(this.f20558b, m8365p(i8 + 1))) {
            return i10;
        }
        AbstractC5157r.m8546A("Write to an invalid slot index " + i9 + " for group " + i8);
        throw null;
    }

    /* renamed from: G */
    public final void m8345G() {
        if (this.f20570n != 0) {
            AbstractC5157r.m8546A("Key must be supplied when inserting");
            throw null;
        }
        C5112U c5112u = C5145l.f20694a;
        m8346H(c5112u, false, c5112u, 0);
    }

    /* renamed from: H */
    public final void m8346H(Object obj, boolean z8, Object obj2, int i8) {
        int i9;
        HashMap hashMap;
        C5127c m8347I;
        int i10 = this.f20578v;
        boolean z9 = this.f20570n > 0;
        this.f20574r.m3100b(this.f20571o);
        C5112U c5112u = C5145l.f20694a;
        if (z9) {
            int i11 = this.f20576t;
            int m8356f = m8356f(this.f20558b, m8365p(i11));
            m8367r(1);
            this.f20565i = m8356f;
            this.f20566j = m8356f;
            int m8365p = m8365p(i11);
            int i12 = obj != c5112u ? 1 : 0;
            int i13 = (z8 || obj2 == c5112u) ? 0 : 1;
            int m8338h = m8338h(m8356f, this.f20567k, this.f20568l, this.f20559c.length);
            if (m8338h >= 0 && this.f20569m < i11) {
                m8338h = -(((this.f20559c.length - this.f20568l) - m8338h) + 1);
            }
            int[] iArr = this.f20558b;
            int i14 = this.f20578v;
            int i15 = z8 ? 1073741824 : 0;
            int i16 = i12 != 0 ? 536870912 : 0;
            int i17 = i13 != 0 ? 268435456 : 0;
            int i18 = m8365p * 5;
            iArr[i18] = i8;
            iArr[i18 + 1] = i15 | i16 | i17;
            iArr[i18 + 2] = i14;
            iArr[i18 + 3] = 0;
            iArr[i18 + 4] = m8338h;
            int i19 = (z8 ? 1 : 0) + i12 + i13;
            if (i19 > 0) {
                m8368s(i19, i11);
                Object[] objArr = this.f20559c;
                int i20 = this.f20565i;
                if (z8) {
                    objArr[i20] = obj2;
                    i20++;
                }
                if (i12 != 0) {
                    objArr[i20] = obj;
                    i20++;
                }
                if (i13 != 0) {
                    objArr[i20] = obj2;
                    i20++;
                }
                this.f20565i = i20;
            }
            this.f20571o = 0;
            i9 = i11 + 1;
            this.f20578v = i11;
            this.f20576t = i9;
            if (i10 >= 0 && (hashMap = this.f20561e) != null && (m8347I = m8347I(i10)) != null) {
            }
        } else {
            this.f20572p.m3100b(i10);
            this.f20573q.m3100b((m8362m() - this.f20564h) - this.f20577u);
            int i21 = this.f20576t;
            int m8365p2 = m8365p(i21);
            if (!AbstractC5444k.m9023c(obj2, c5112u)) {
                if (z8) {
                    m8350L(this.f20576t, obj2);
                } else {
                    m8348J(obj2);
                }
            }
            this.f20565i = m8343E(this.f20558b, m8365p2);
            this.f20566j = m8356f(this.f20558b, m8365p(this.f20576t + 1));
            this.f20571o = AbstractC5157r.m8599s(this.f20558b, m8365p2);
            this.f20578v = i21;
            this.f20576t = i21 + 1;
            i9 = i21 + this.f20558b[(m8365p2 * 5) + 3];
        }
        this.f20577u = i9;
    }

    /* renamed from: I */
    public final C5127c m8347I(int i8) {
        ArrayList arrayList;
        int m8577c0;
        if (i8 < 0 || i8 >= m8363n() || (m8577c0 = AbstractC5157r.m8577c0((arrayList = this.f20560d), i8, m8363n())) < 0) {
            return null;
        }
        return (C5127c) arrayList.get(m8577c0);
    }

    /* renamed from: J */
    public final void m8348J(Object obj) {
        int m8365p = m8365p(this.f20576t);
        if (!AbstractC5157r.m8595o(this.f20558b, m8365p)) {
            AbstractC5157r.m8546A("Updating the data of a group that was not created with a data slot");
            throw null;
        }
        Object[] objArr = this.f20559c;
        int[] iArr = this.f20558b;
        int m8356f = m8356f(iArr, m8365p);
        int i8 = 1;
        switch (iArr[(m8365p * 5) + 1] >> 29) {
            case 0:
                i8 = 0;
                break;
            case 1:
            case 2:
            case 4:
                break;
            case 3:
            case 5:
            case 6:
                i8 = 2;
                break;
            default:
                i8 = 3;
                break;
        }
        objArr[m8357g(i8 + m8356f)] = obj;
    }

    /* renamed from: K */
    public final void m8349K(int i8) {
        if (i8 >= 0) {
            C5144k0 c5144k0 = this.f20580x;
            if (c5144k0 == null) {
                c5144k0 = new C5144k0(0);
                this.f20580x = c5144k0;
            }
            c5144k0.m8397a(i8);
        }
    }

    /* renamed from: L */
    public final void m8350L(int i8, Object obj) {
        int m8365p = m8365p(i8);
        int[] iArr = this.f20558b;
        if (m8365p < iArr.length && AbstractC5157r.m8597q(iArr, m8365p)) {
            this.f20559c[m8357g(m8356f(this.f20558b, m8365p))] = obj;
            return;
        }
        AbstractC5157r.m8546A("Updating the node of a group at " + i8 + " that was not created with as a node group");
        throw null;
    }

    /* renamed from: a */
    public final void m8351a(int i8) {
        boolean z8 = false;
        if (!(i8 >= 0)) {
            AbstractC5157r.m8546A("Cannot seek backwards");
            throw null;
        }
        if (!(this.f20570n <= 0)) {
            AbstractC5157r.m8585g0("Cannot call seek() while inserting");
            throw null;
        }
        if (i8 == 0) {
            return;
        }
        int i9 = this.f20576t + i8;
        if (i9 >= this.f20578v && i9 <= this.f20577u) {
            z8 = true;
        }
        if (z8) {
            this.f20576t = i9;
            int m8356f = m8356f(this.f20558b, m8365p(i9));
            this.f20565i = m8356f;
            this.f20566j = m8356f;
            return;
        }
        AbstractC5157r.m8546A("Cannot seek outside the current group (" + this.f20578v + '-' + this.f20577u + ')');
        throw null;
    }

    /* renamed from: b */
    public final C5127c m8352b(int i8) {
        ArrayList arrayList = this.f20560d;
        int m8577c0 = AbstractC5157r.m8577c0(arrayList, i8, m8363n());
        if (m8577c0 >= 0) {
            return (C5127c) arrayList.get(m8577c0);
        }
        if (i8 > this.f20563g) {
            i8 = -(m8363n() - i8);
        }
        C5127c c5127c = new C5127c(i8);
        arrayList.add(-(m8577c0 + 1), c5127c);
        return c5127c;
    }

    /* renamed from: c */
    public final int m8353c(C5127c c5127c) {
        int i8 = c5127c.f20662a;
        return i8 < 0 ? m8363n() + i8 : i8;
    }

    /* renamed from: d */
    public final void m8354d() {
        int i8 = this.f20570n;
        this.f20570n = i8 + 1;
        if (i8 == 0) {
            this.f20573q.m3100b((m8362m() - this.f20564h) - this.f20577u);
        }
    }

    /* renamed from: e */
    public final void m8355e(boolean z8) {
        this.f20579w = true;
        if (z8 && this.f20572p.f4925b == 0) {
            m8370u(m8363n());
            m8371v(this.f20559c.length - this.f20568l, this.f20563g);
            int i8 = this.f20567k;
            Arrays.fill(this.f20559c, i8, this.f20568l + i8, (Object) null);
            m8375z();
        }
        int[] iArr = this.f20558b;
        int i9 = this.f20563g;
        Object[] objArr = this.f20559c;
        int i10 = this.f20567k;
        ArrayList arrayList = this.f20560d;
        HashMap hashMap = this.f20561e;
        C10838r c10838r = this.f20562f;
        C5080D0 c5080d0 = this.f20557a;
        c5080d0.getClass();
        if (!c5080d0.f20540r) {
            AbstractC5157r.m8583f0("Unexpected writer close()");
            throw null;
        }
        c5080d0.f20540r = false;
        c5080d0.f20535m = iArr;
        c5080d0.f20536n = i9;
        c5080d0.f20537o = objArr;
        c5080d0.f20538p = i10;
        c5080d0.f20542t = arrayList;
        c5080d0.f20543u = hashMap;
        c5080d0.f20544v = c10838r;
    }

    /* renamed from: f */
    public final int m8356f(int[] iArr, int i8) {
        if (i8 >= m8362m()) {
            return this.f20559c.length - this.f20568l;
        }
        int m8593m = AbstractC5157r.m8593m(iArr, i8);
        return m8593m < 0 ? (this.f20559c.length - this.f20568l) + m8593m + 1 : m8593m;
    }

    /* renamed from: g */
    public final int m8357g(int i8) {
        return i8 < this.f20567k ? i8 : i8 + this.f20568l;
    }

    /* renamed from: i */
    public final void m8358i() {
        C10844x c10844x;
        boolean z8 = this.f20570n > 0;
        int i8 = this.f20576t;
        int i9 = this.f20577u;
        int i10 = this.f20578v;
        int m8365p = m8365p(i10);
        int i11 = this.f20571o;
        int i12 = i8 - i10;
        boolean m8597q = AbstractC5157r.m8597q(this.f20558b, m8365p);
        C1412v c1412v = this.f20574r;
        if (z8) {
            C10838r c10838r = this.f20575s;
            if (c10838r != null && (c10844x = (C10844x) c10838r.m17424f(i10)) != null) {
                Object[] objArr = c10844x.f46110a;
                int i13 = c10844x.f46111b;
                for (int i14 = 0; i14 < i13; i14++) {
                    m8374y(objArr[i14]);
                }
            }
            AbstractC5157r.m8603w(m8365p, i12, this.f20558b);
            AbstractC5157r.m8604x(m8365p, i11, this.f20558b);
            int m3099a = c1412v.m3099a();
            if (m8597q) {
                i11 = 1;
            }
            this.f20571o = m3099a + i11;
            int m8373x = m8373x(this.f20558b, i10);
            this.f20578v = m8373x;
            int m8363n = m8373x < 0 ? m8363n() : m8365p(m8373x + 1);
            int m8356f = m8363n >= 0 ? m8356f(this.f20558b, m8363n) : 0;
            this.f20565i = m8356f;
            this.f20566j = m8356f;
            return;
        }
        if (i8 != i9) {
            AbstractC5157r.m8546A("Expected to be at the end of a group");
            throw null;
        }
        int[] iArr = this.f20558b;
        int i15 = iArr[(m8365p * 5) + 3];
        int m8599s = AbstractC5157r.m8599s(iArr, m8365p);
        AbstractC5157r.m8603w(m8365p, i12, this.f20558b);
        AbstractC5157r.m8604x(m8365p, i11, this.f20558b);
        int m3099a2 = this.f20572p.m3099a();
        this.f20577u = (m8362m() - this.f20564h) - this.f20573q.m3099a();
        this.f20578v = m3099a2;
        int m8373x2 = m8373x(this.f20558b, i10);
        int m3099a3 = c1412v.m3099a();
        this.f20571o = m3099a3;
        if (m8373x2 == m3099a2) {
            this.f20571o = m3099a3 + (m8597q ? 0 : i11 - m8599s);
            return;
        }
        int i16 = i12 - i15;
        int i17 = m8597q ? 0 : i11 - m8599s;
        if (i16 != 0 || i17 != 0) {
            while (m8373x2 != 0 && m8373x2 != m3099a2 && (i17 != 0 || i16 != 0)) {
                int m8365p2 = m8365p(m8373x2);
                if (i16 != 0) {
                    int[] iArr2 = this.f20558b;
                    AbstractC5157r.m8603w(m8365p2, iArr2[(m8365p2 * 5) + 3] + i16, iArr2);
                }
                if (i17 != 0) {
                    int[] iArr3 = this.f20558b;
                    AbstractC5157r.m8604x(m8365p2, AbstractC5157r.m8599s(iArr3, m8365p2) + i17, iArr3);
                }
                if (AbstractC5157r.m8597q(this.f20558b, m8365p2)) {
                    i17 = 0;
                }
                m8373x2 = m8373x(this.f20558b, m8373x2);
            }
        }
        this.f20571o += i17;
    }

    /* renamed from: j */
    public final void m8359j() {
        int i8 = this.f20570n;
        if (!(i8 > 0)) {
            AbstractC5157r.m8585g0("Unbalanced begin/end insert");
            throw null;
        }
        int i9 = i8 - 1;
        this.f20570n = i9;
        if (i9 == 0) {
            if (this.f20574r.f4925b == this.f20572p.f4925b) {
                this.f20577u = (m8362m() - this.f20564h) - this.f20573q.m3099a();
            } else {
                AbstractC5157r.m8546A("startGroup/endGroup mismatch while inserting");
                throw null;
            }
        }
    }

    /* renamed from: k */
    public final void m8360k(int i8) {
        boolean z8 = false;
        if (!(this.f20570n <= 0)) {
            AbstractC5157r.m8546A("Cannot call ensureStarted() while inserting");
            throw null;
        }
        int i9 = this.f20578v;
        if (i9 != i8) {
            if (i8 >= i9 && i8 < this.f20577u) {
                z8 = true;
            }
            if (!z8) {
                AbstractC5157r.m8546A("Started group at " + i8 + " must be a subgroup of the group at " + i9);
                throw null;
            }
            int i10 = this.f20576t;
            int i11 = this.f20565i;
            int i12 = this.f20566j;
            this.f20576t = i8;
            m8345G();
            this.f20576t = i10;
            this.f20565i = i11;
            this.f20566j = i12;
        }
    }

    /* renamed from: l */
    public final void m8361l(int i8, int i9, int i10) {
        if (i8 >= this.f20563g) {
            i8 = -((m8363n() - i8) + 2);
        }
        while (i10 < i9) {
            this.f20558b[(m8365p(i10) * 5) + 2] = i8;
            int i11 = this.f20558b[(m8365p(i10) * 5) + 3] + i10;
            m8361l(i10, i11, i10 + 1);
            i10 = i11;
        }
    }

    /* renamed from: m */
    public final int m8362m() {
        return this.f20558b.length / 5;
    }

    /* renamed from: n */
    public final int m8363n() {
        return m8362m() - this.f20564h;
    }

    /* renamed from: o */
    public final int m8364o() {
        return this.f20559c.length - this.f20568l;
    }

    /* renamed from: p */
    public final int m8365p(int i8) {
        return i8 < this.f20563g ? i8 : i8 + this.f20564h;
    }

    /* renamed from: q */
    public final int m8366q(int i8) {
        return AbstractC5157r.m8594n(this.f20558b, m8365p(i8));
    }

    /* renamed from: r */
    public final void m8367r(int i8) {
        if (i8 > 0) {
            int i9 = this.f20576t;
            m8370u(i9);
            int i10 = this.f20563g;
            int i11 = this.f20564h;
            int[] iArr = this.f20558b;
            int length = iArr.length / 5;
            int i12 = length - i11;
            if (i11 < i8) {
                int max = Math.max(Math.max(length * 2, i12 + i8), 32);
                int[] iArr2 = new int[max * 5];
                int i13 = max - i12;
                AbstractC1145n.m2265Y(0, 0, i10 * 5, iArr, iArr2);
                AbstractC1145n.m2265Y((i10 + i13) * 5, (i11 + i10) * 5, length * 5, iArr, iArr2);
                this.f20558b = iArr2;
                i11 = i13;
            }
            int i14 = this.f20577u;
            if (i14 >= i10) {
                this.f20577u = i14 + i8;
            }
            int i15 = i10 + i8;
            this.f20563g = i15;
            this.f20564h = i11 - i8;
            int m8338h = m8338h(i12 > 0 ? m8356f(this.f20558b, m8365p(i9 + i8)) : 0, this.f20569m >= i10 ? this.f20567k : 0, this.f20568l, this.f20559c.length);
            for (int i16 = i10; i16 < i15; i16++) {
                this.f20558b[(i16 * 5) + 4] = m8338h;
            }
            int i17 = this.f20569m;
            if (i17 >= i10) {
                this.f20569m = i17 + i8;
            }
        }
    }

    /* renamed from: s */
    public final void m8368s(int i8, int i9) {
        if (i8 > 0) {
            m8371v(this.f20565i, i9);
            int i10 = this.f20567k;
            int i11 = this.f20568l;
            if (i11 < i8) {
                Object[] objArr = this.f20559c;
                int length = objArr.length;
                int i12 = length - i11;
                int max = Math.max(Math.max(length * 2, i12 + i8), 32);
                Object[] objArr2 = new Object[max];
                for (int i13 = 0; i13 < max; i13++) {
                    objArr2[i13] = null;
                }
                int i14 = max - i12;
                AbstractC1145n.m2266Z(0, 0, i10, objArr, objArr2);
                AbstractC1145n.m2266Z(i10 + i14, i11 + i10, length, objArr, objArr2);
                this.f20559c = objArr2;
                i11 = i14;
            }
            int i15 = this.f20566j;
            if (i15 >= i10) {
                this.f20566j = i15 + i8;
            }
            this.f20567k = i10 + i8;
            this.f20568l = i11 - i8;
        }
    }

    /* renamed from: t */
    public final void m8369t(C5080D0 c5080d0, int i8) {
        AbstractC5157r.m8575b0(this.f20570n > 0);
        if (i8 == 0 && this.f20576t == 0 && this.f20557a.f20536n == 0) {
            int[] iArr = c5080d0.f20535m;
            int i9 = iArr[(i8 * 5) + 3];
            int i10 = c5080d0.f20536n;
            if (i9 == i10) {
                int[] iArr2 = this.f20558b;
                Object[] objArr = this.f20559c;
                ArrayList arrayList = this.f20560d;
                HashMap hashMap = this.f20561e;
                C10838r c10838r = this.f20562f;
                Object[] objArr2 = c5080d0.f20537o;
                int i11 = c5080d0.f20538p;
                HashMap hashMap2 = c5080d0.f20543u;
                C10838r c10838r2 = c5080d0.f20544v;
                this.f20558b = iArr;
                this.f20559c = objArr2;
                this.f20560d = c5080d0.f20542t;
                this.f20563g = i10;
                this.f20564h = (iArr.length / 5) - i10;
                this.f20567k = i11;
                this.f20568l = objArr2.length - i11;
                this.f20569m = i10;
                this.f20561e = hashMap2;
                this.f20562f = c10838r2;
                c5080d0.f20535m = iArr2;
                c5080d0.f20536n = 0;
                c5080d0.f20537o = objArr;
                c5080d0.f20538p = 0;
                c5080d0.f20542t = arrayList;
                c5080d0.f20543u = hashMap;
                c5080d0.f20544v = c10838r;
                return;
            }
        }
        C5084F0 m8329k = c5080d0.m8329k();
        try {
            AbstractC5157r.m8560O(m8329k, i8, this, true, true, false);
            m8329k.m8355e(true);
        } catch (Throwable th) {
            m8329k.m8355e(false);
            throw th;
        }
    }

    public final String toString() {
        return "SlotWriter(current = " + this.f20576t + " end=" + this.f20577u + " size = " + m8363n() + " gap=" + this.f20563g + '-' + (this.f20563g + this.f20564h) + ')';
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005d, code lost:
    
        r2 = r8.f20558b;
        r3 = r9 * 5;
        r4 = r0 * 5;
        r5 = r1 * 5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0065, code lost:
    
        if (r9 >= r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0067, code lost:
    
        p050F6.AbstractC1145n.m2265Y(r4 + r3, r3, r5, r2, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006c, code lost:
    
        p050F6.AbstractC1145n.m2265Y(r5, r5 + r4, r3 + r4, r2, r2);
     */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m8370u(int i8) {
        C5127c c5127c;
        int i9;
        C5127c c5127c2;
        int i10;
        int i11;
        int i12 = this.f20564h;
        int i13 = this.f20563g;
        if (i13 != i8) {
            if (!this.f20560d.isEmpty()) {
                int m8362m = m8362m() - this.f20564h;
                if (i13 < i8) {
                    for (int m8598r = AbstractC5157r.m8598r(this.f20560d, i13, m8362m); m8598r < this.f20560d.size() && (i10 = (c5127c2 = (C5127c) this.f20560d.get(m8598r)).f20662a) < 0 && (i11 = i10 + m8362m) < i8; m8598r++) {
                        c5127c2.f20662a = i11;
                    }
                } else {
                    for (int m8598r2 = AbstractC5157r.m8598r(this.f20560d, i8, m8362m); m8598r2 < this.f20560d.size() && (i9 = (c5127c = (C5127c) this.f20560d.get(m8598r2)).f20662a) >= 0; m8598r2++) {
                        c5127c.f20662a = -(m8362m - i9);
                    }
                }
            }
            if (i8 < i13) {
                i13 = i8 + i12;
            }
            int m8362m2 = m8362m();
            AbstractC5157r.m8575b0(i13 < m8362m2);
            while (i13 < m8362m2) {
                int i14 = (i13 * 5) + 2;
                int i15 = this.f20558b[i14];
                int m8363n = i15 > -2 ? i15 : (m8363n() + i15) - (-2);
                if (m8363n >= i8) {
                    m8363n = -((m8363n() - m8363n) - (-2));
                }
                if (m8363n != i15) {
                    this.f20558b[i14] = m8363n;
                }
                i13++;
                if (i13 == i8) {
                    i13 += i12;
                }
            }
        }
        this.f20563g = i8;
    }

    /* renamed from: v */
    public final void m8371v(int i8, int i9) {
        int i10 = this.f20568l;
        int i11 = this.f20567k;
        int i12 = this.f20569m;
        if (i11 != i8) {
            Object[] objArr = this.f20559c;
            if (i8 < i11) {
                AbstractC1145n.m2266Z(i8 + i10, i8, i11, objArr, objArr);
            } else {
                AbstractC1145n.m2266Z(i11, i11 + i10, i8 + i10, objArr, objArr);
            }
        }
        int min = Math.min(i9 + 1, m8363n());
        if (i12 != min) {
            int length = this.f20559c.length - i10;
            if (min < i12) {
                int m8365p = m8365p(min);
                int m8365p2 = m8365p(i12);
                int i13 = this.f20563g;
                while (m8365p < m8365p2) {
                    int[] iArr = this.f20558b;
                    int i14 = (m8365p * 5) + 4;
                    int i15 = iArr[i14];
                    if (i15 < 0) {
                        AbstractC5157r.m8546A("Unexpected anchor value, expected a positive anchor");
                        throw null;
                    }
                    iArr[i14] = -((length - i15) + 1);
                    m8365p++;
                    if (m8365p == i13) {
                        m8365p += this.f20564h;
                    }
                }
            } else {
                int m8365p3 = m8365p(i12);
                int m8365p4 = m8365p(min);
                while (m8365p3 < m8365p4) {
                    int[] iArr2 = this.f20558b;
                    int i16 = (m8365p3 * 5) + 4;
                    int i17 = iArr2[i16];
                    if (i17 >= 0) {
                        AbstractC5157r.m8546A("Unexpected anchor value, expected a negative anchor");
                        throw null;
                    }
                    iArr2[i16] = i17 + length + 1;
                    m8365p3++;
                    if (m8365p3 == this.f20563g) {
                        m8365p3 += this.f20564h;
                    }
                }
            }
            this.f20569m = min;
        }
        this.f20567k = i8;
    }

    /* renamed from: w */
    public final Object m8372w(int i8) {
        int m8365p = m8365p(i8);
        if (AbstractC5157r.m8597q(this.f20558b, m8365p)) {
            return this.f20559c[m8357g(m8356f(this.f20558b, m8365p))];
        }
        return null;
    }

    /* renamed from: x */
    public final int m8373x(int[] iArr, int i8) {
        int m8600t = AbstractC5157r.m8600t(iArr, m8365p(i8));
        return m8600t > -2 ? m8600t : (m8363n() + m8600t) - (-2);
    }

    /* renamed from: y */
    public final Object m8374y(Object obj) {
        if (this.f20570n > 0) {
            m8368s(1, this.f20578v);
        }
        Object[] objArr = this.f20559c;
        int i8 = this.f20565i;
        this.f20565i = i8 + 1;
        Object obj2 = objArr[m8357g(i8)];
        int i9 = this.f20565i;
        if (i9 <= this.f20566j) {
            this.f20559c[m8357g(i9 - 1)] = obj;
            return obj2;
        }
        AbstractC5157r.m8546A("Writing to an invalid slot");
        throw null;
    }

    /* renamed from: z */
    public final void m8375z() {
        boolean z8;
        C5144k0 c5144k0 = this.f20580x;
        if (c5144k0 != null) {
            while (!c5144k0.f20693a.isEmpty()) {
                int m8418v = c5144k0.m8418v();
                int m8365p = m8365p(m8418v);
                int i8 = m8418v + 1;
                int m8366q = m8366q(m8418v) + m8418v;
                while (true) {
                    if (i8 >= m8366q) {
                        z8 = false;
                        break;
                    } else {
                        if ((this.f20558b[(m8365p(i8) * 5) + 1] & 201326592) != 0) {
                            z8 = true;
                            break;
                        }
                        i8 += m8366q(i8);
                    }
                }
                if (AbstractC5157r.m8592l(this.f20558b, m8365p) != z8) {
                    int[] iArr = this.f20558b;
                    int i9 = (m8365p * 5) + 1;
                    if (z8) {
                        iArr[i9] = iArr[i9] | 67108864;
                    } else {
                        iArr[i9] = iArr[i9] & (-67108865);
                    }
                    int m8373x = m8373x(iArr, m8418v);
                    if (m8373x >= 0) {
                        c5144k0.m8397a(m8373x);
                    }
                }
            }
        }
    }
}
