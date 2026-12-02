package p188W;

import java.util.ArrayList;
import p062H0.C1412v;

/* renamed from: W.C0 */
/* loaded from: classes.dex */
public final class C5078C0 {

    /* renamed from: a */
    public final C5080D0 f20519a;

    /* renamed from: b */
    public final int[] f20520b;

    /* renamed from: c */
    public final int f20521c;

    /* renamed from: d */
    public final Object[] f20522d;

    /* renamed from: e */
    public final int f20523e;

    /* renamed from: f */
    public boolean f20524f;

    /* renamed from: g */
    public int f20525g;

    /* renamed from: h */
    public int f20526h;

    /* renamed from: i */
    public int f20527i;

    /* renamed from: j */
    public final C1412v f20528j;

    /* renamed from: k */
    public int f20529k;

    /* renamed from: l */
    public int f20530l;

    /* renamed from: m */
    public int f20531m;

    /* renamed from: n */
    public boolean f20532n;

    public C5078C0(C5080D0 c5080d0) {
        this.f20519a = c5080d0;
        this.f20520b = c5080d0.f20535m;
        int i8 = c5080d0.f20536n;
        this.f20521c = i8;
        this.f20522d = c5080d0.f20537o;
        this.f20523e = c5080d0.f20538p;
        this.f20526h = i8;
        this.f20527i = -1;
        this.f20528j = new C1412v();
    }

    /* renamed from: a */
    public final C5127c m8312a(int i8) {
        ArrayList arrayList = this.f20519a.f20542t;
        int m8577c0 = AbstractC5157r.m8577c0(arrayList, i8, this.f20521c);
        if (m8577c0 >= 0) {
            return (C5127c) arrayList.get(m8577c0);
        }
        C5127c c5127c = new C5127c(i8);
        arrayList.add(-(m8577c0 + 1), c5127c);
        return c5127c;
    }

    /* renamed from: b */
    public final Object m8313b(int[] iArr, int i8) {
        int i9;
        if (!AbstractC5157r.m8595o(iArr, i8)) {
            return C5145l.f20694a;
        }
        int i10 = i8 * 5;
        if (i10 >= iArr.length) {
            i9 = iArr.length;
        } else {
            int i11 = iArr[i10 + 4];
            int i12 = 1;
            switch (iArr[i10 + 1] >> 29) {
                case 0:
                    i12 = 0;
                    break;
                case 1:
                case 2:
                case 4:
                    break;
                case 3:
                case 5:
                case 6:
                    i12 = 2;
                    break;
                default:
                    i12 = 3;
                    break;
            }
            i9 = i12 + i11;
        }
        return this.f20522d[i9];
    }

    /* renamed from: c */
    public final void m8314c() {
        int i8;
        this.f20524f = true;
        C5080D0 c5080d0 = this.f20519a;
        c5080d0.getClass();
        if (this.f20519a != c5080d0 || (i8 = c5080d0.f20539q) <= 0) {
            AbstractC5157r.m8546A("Unexpected reader close()");
            throw null;
        }
        c5080d0.f20539q = i8 - 1;
    }

    /* renamed from: d */
    public final void m8315d() {
        if (this.f20529k == 0) {
            if (!(this.f20525g == this.f20526h)) {
                AbstractC5157r.m8546A("endGroup() not called at the end of a group");
                throw null;
            }
            int i8 = this.f20527i;
            int[] iArr = this.f20520b;
            int m8600t = AbstractC5157r.m8600t(iArr, i8);
            this.f20527i = m8600t;
            int i9 = this.f20521c;
            this.f20526h = m8600t < 0 ? i9 : AbstractC5157r.m8594n(iArr, m8600t) + m8600t;
            int m3099a = this.f20528j.m3099a();
            if (m3099a < 0) {
                this.f20530l = 0;
                this.f20531m = 0;
            } else {
                this.f20530l = m3099a;
                this.f20531m = m8600t >= i9 - 1 ? this.f20523e : AbstractC5157r.m8593m(iArr, m8600t + 1);
            }
        }
    }

    /* renamed from: e */
    public final Object m8316e() {
        int i8 = this.f20525g;
        if (i8 < this.f20526h) {
            return m8313b(this.f20520b, i8);
        }
        return 0;
    }

    /* renamed from: f */
    public final int m8317f() {
        int i8 = this.f20525g;
        if (i8 >= this.f20526h) {
            return 0;
        }
        return this.f20520b[i8 * 5];
    }

    /* renamed from: g */
    public final Object m8318g(int i8, int i9) {
        int[] iArr = this.f20520b;
        int m8602v = AbstractC5157r.m8602v(iArr, i8);
        int i10 = i8 + 1;
        int i11 = m8602v + i9;
        return i11 < (i10 < this.f20521c ? iArr[(i10 * 5) + 4] : this.f20523e) ? this.f20522d[i11] : C5145l.f20694a;
    }

    /* renamed from: h */
    public final Object m8319h() {
        int i8;
        if (this.f20529k > 0 || (i8 = this.f20530l) >= this.f20531m) {
            this.f20532n = false;
            return C5145l.f20694a;
        }
        this.f20532n = true;
        this.f20530l = i8 + 1;
        return this.f20522d[i8];
    }

    /* renamed from: i */
    public final Object m8320i(int i8) {
        int[] iArr = this.f20520b;
        if (!AbstractC5157r.m8597q(iArr, i8)) {
            return null;
        }
        if (!AbstractC5157r.m8597q(iArr, i8)) {
            return C5145l.f20694a;
        }
        return this.f20522d[iArr[(i8 * 5) + 4]];
    }

    /* renamed from: j */
    public final Object m8321j(int[] iArr, int i8) {
        if (!AbstractC5157r.m8596p(iArr, i8)) {
            return null;
        }
        Object[] objArr = this.f20522d;
        int i9 = i8 * 5;
        int i10 = iArr[i9 + 4];
        int i11 = 1;
        switch (iArr[i9 + 1] >> 30) {
            case 0:
                i11 = 0;
                break;
            case 1:
            case 2:
            case 4:
                break;
            case 3:
            case 5:
            case 6:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        return objArr[i11 + i10];
    }

    /* renamed from: k */
    public final void m8322k(int i8) {
        if (!(this.f20529k == 0)) {
            AbstractC5157r.m8546A("Cannot reposition while in an empty region");
            throw null;
        }
        this.f20525g = i8;
        int[] iArr = this.f20520b;
        int i9 = this.f20521c;
        int m8600t = i8 < i9 ? AbstractC5157r.m8600t(iArr, i8) : -1;
        this.f20527i = m8600t;
        if (m8600t < 0) {
            this.f20526h = i9;
        } else {
            this.f20526h = AbstractC5157r.m8594n(iArr, m8600t) + m8600t;
        }
        this.f20530l = 0;
        this.f20531m = 0;
    }

    /* renamed from: l */
    public final int m8323l() {
        if (!(this.f20529k == 0)) {
            AbstractC5157r.m8546A("Cannot skip while in an empty region");
            throw null;
        }
        int i8 = this.f20525g;
        int[] iArr = this.f20520b;
        int m8599s = AbstractC5157r.m8597q(iArr, i8) ? 1 : AbstractC5157r.m8599s(iArr, this.f20525g);
        int i9 = this.f20525g;
        this.f20525g = AbstractC5157r.m8594n(iArr, i9) + i9;
        return m8599s;
    }

    /* renamed from: m */
    public final void m8324m() {
        if (!(this.f20529k == 0)) {
            AbstractC5157r.m8546A("Cannot skip the enclosing group while in an empty region");
            throw null;
        }
        this.f20525g = this.f20526h;
        this.f20530l = 0;
        this.f20531m = 0;
    }

    /* renamed from: n */
    public final void m8325n() {
        if (this.f20529k <= 0) {
            int i8 = this.f20527i;
            int i9 = this.f20525g;
            int[] iArr = this.f20520b;
            if (!(AbstractC5157r.m8600t(iArr, i9) == i8)) {
                AbstractC5157r.m8583f0("Invalid slot table detected");
                throw null;
            }
            int i10 = this.f20530l;
            int i11 = this.f20531m;
            C1412v c1412v = this.f20528j;
            if (i10 == 0 && i11 == 0) {
                c1412v.m3100b(-1);
            } else {
                c1412v.m3100b(i10);
            }
            this.f20527i = i9;
            this.f20526h = AbstractC5157r.m8594n(iArr, i9) + i9;
            int i12 = i9 + 1;
            this.f20525g = i12;
            this.f20530l = AbstractC5157r.m8602v(iArr, i9);
            this.f20531m = i9 >= this.f20521c - 1 ? this.f20523e : AbstractC5157r.m8593m(iArr, i12);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SlotReader(current=");
        sb.append(this.f20525g);
        sb.append(", key=");
        sb.append(m8317f());
        sb.append(", parent=");
        sb.append(this.f20527i);
        sb.append(", end=");
        return AbstractC5147m.m8446q(sb, this.f20526h, ')');
    }
}
