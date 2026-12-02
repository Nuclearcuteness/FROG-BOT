package p279g2;

import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import p003A2.C0094s0;
import p172U1.AbstractC4706p0;
import p172U1.C4700m0;
import p172U1.C4704o0;
import p199X1.AbstractC5617G;

/* renamed from: g2.r0 */
/* loaded from: classes3.dex */
public final class C7459r0 extends AbstractC4706p0 {

    /* renamed from: n */
    public static final /* synthetic */ int f30745n = 0;

    /* renamed from: e */
    public final int f30746e;

    /* renamed from: f */
    public final C0094s0 f30747f;

    /* renamed from: g */
    public final int f30748g;

    /* renamed from: h */
    public final int f30749h;

    /* renamed from: i */
    public final int[] f30750i;

    /* renamed from: j */
    public final int[] f30751j;

    /* renamed from: k */
    public final AbstractC4706p0[] f30752k;

    /* renamed from: l */
    public final Object[] f30753l;

    /* renamed from: m */
    public final HashMap f30754m;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C7459r0(ArrayList arrayList, C0094s0 c0094s0) {
        this(r0, r1, c0094s0);
        AbstractC4706p0[] abstractC4706p0Arr = new AbstractC4706p0[arrayList.size()];
        int size = arrayList.size();
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            abstractC4706p0Arr[i9] = ((InterfaceC7420W) obj).mo12780b();
            i9++;
        }
        Object[] objArr = new Object[arrayList.size()];
        int size2 = arrayList.size();
        int i11 = 0;
        while (i11 < size2) {
            Object obj2 = arrayList.get(i11);
            i11++;
            objArr[i8] = ((InterfaceC7420W) obj2).mo12779a();
            i8++;
        }
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: a */
    public final int mo338a(boolean z8) {
        if (this.f30746e != 0) {
            int i8 = 0;
            if (z8) {
                int[] iArr = this.f30747f.f344b;
                i8 = iArr.length > 0 ? iArr[0] : -1;
            }
            do {
                AbstractC4706p0[] abstractC4706p0Arr = this.f30752k;
                if (!abstractC4706p0Arr[i8].m7797p()) {
                    return abstractC4706p0Arr[i8].mo338a(z8) + this.f30751j[i8];
                }
                i8 = m12972q(i8, z8);
            } while (i8 != -1);
        }
        return -1;
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: b */
    public final int mo37b(Object obj) {
        int mo37b;
        if (obj instanceof Pair) {
            Pair pair = (Pair) obj;
            Object obj2 = pair.first;
            Object obj3 = pair.second;
            Integer num = (Integer) this.f30754m.get(obj2);
            int intValue = num == null ? -1 : num.intValue();
            if (intValue != -1 && (mo37b = this.f30752k[intValue].mo37b(obj3)) != -1) {
                return this.f30750i[intValue] + mo37b;
            }
        }
        return -1;
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: c */
    public final int mo339c(boolean z8) {
        int i8;
        int i9 = this.f30746e;
        if (i9 != 0) {
            if (z8) {
                int[] iArr = this.f30747f.f344b;
                i8 = iArr.length > 0 ? iArr[iArr.length - 1] : -1;
            } else {
                i8 = i9 - 1;
            }
            do {
                AbstractC4706p0[] abstractC4706p0Arr = this.f30752k;
                if (!abstractC4706p0Arr[i8].m7797p()) {
                    return abstractC4706p0Arr[i8].mo339c(z8) + this.f30751j[i8];
                }
                i8 = m12973r(i8, z8);
            } while (i8 != -1);
        }
        return -1;
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: e */
    public final int mo340e(int i8, int i9, boolean z8) {
        int[] iArr = this.f30751j;
        int m9288d = AbstractC5617G.m9288d(iArr, i8 + 1, false, false);
        int i10 = iArr[m9288d];
        AbstractC4706p0[] abstractC4706p0Arr = this.f30752k;
        int mo340e = abstractC4706p0Arr[m9288d].mo340e(i8 - i10, i9 != 2 ? i9 : 0, z8);
        if (mo340e != -1) {
            return i10 + mo340e;
        }
        int m12972q = m12972q(m9288d, z8);
        while (m12972q != -1 && abstractC4706p0Arr[m12972q].m7797p()) {
            m12972q = m12972q(m12972q, z8);
        }
        if (m12972q != -1) {
            return abstractC4706p0Arr[m12972q].mo338a(z8) + iArr[m12972q];
        }
        if (i9 == 2) {
            return mo338a(z8);
        }
        return -1;
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: f */
    public final C4700m0 mo38f(int i8, C4700m0 c4700m0, boolean z8) {
        int[] iArr = this.f30750i;
        int m9288d = AbstractC5617G.m9288d(iArr, i8 + 1, false, false);
        int i9 = this.f30751j[m9288d];
        this.f30752k[m9288d].mo38f(i8 - iArr[m9288d], c4700m0, z8);
        c4700m0.f18397c += i9;
        if (z8) {
            Object obj = this.f30753l[m9288d];
            Object obj2 = c4700m0.f18396b;
            obj2.getClass();
            c4700m0.f18396b = Pair.create(obj, obj2);
        }
        return c4700m0;
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: g */
    public final C4700m0 mo7793g(Object obj, C4700m0 c4700m0) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        Integer num = (Integer) this.f30754m.get(obj2);
        int intValue = num == null ? -1 : num.intValue();
        int i8 = this.f30751j[intValue];
        this.f30752k[intValue].mo7793g(obj3, c4700m0);
        c4700m0.f18397c += i8;
        c4700m0.f18396b = obj;
        return c4700m0;
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: h */
    public final int mo41h() {
        return this.f30749h;
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: k */
    public final int mo341k(int i8, int i9, boolean z8) {
        int[] iArr = this.f30751j;
        int m9288d = AbstractC5617G.m9288d(iArr, i8 + 1, false, false);
        int i10 = iArr[m9288d];
        AbstractC4706p0[] abstractC4706p0Arr = this.f30752k;
        int mo341k = abstractC4706p0Arr[m9288d].mo341k(i8 - i10, i9 != 2 ? i9 : 0, z8);
        if (mo341k != -1) {
            return i10 + mo341k;
        }
        int m12973r = m12973r(m9288d, z8);
        while (m12973r != -1 && abstractC4706p0Arr[m12973r].m7797p()) {
            m12973r = m12973r(m12973r, z8);
        }
        if (m12973r != -1) {
            return abstractC4706p0Arr[m12973r].mo339c(z8) + iArr[m12973r];
        }
        if (i9 == 2) {
            return mo339c(z8);
        }
        return -1;
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: l */
    public final Object mo39l(int i8) {
        int[] iArr = this.f30750i;
        int m9288d = AbstractC5617G.m9288d(iArr, i8 + 1, false, false);
        return Pair.create(this.f30753l[m9288d], this.f30752k[m9288d].mo39l(i8 - iArr[m9288d]));
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: m */
    public final C4704o0 mo40m(int i8, C4704o0 c4704o0, long j8) {
        int[] iArr = this.f30751j;
        int m9288d = AbstractC5617G.m9288d(iArr, i8 + 1, false, false);
        int i9 = iArr[m9288d];
        int i10 = this.f30750i[m9288d];
        this.f30752k[m9288d].mo40m(i8 - i9, c4704o0, j8);
        Object obj = this.f30753l[m9288d];
        if (!C4704o0.f18416q.equals(c4704o0.f18426a)) {
            obj = Pair.create(obj, c4704o0.f18426a);
        }
        c4704o0.f18426a = obj;
        c4704o0.f18439n += i10;
        c4704o0.f18440o += i10;
        return c4704o0;
    }

    @Override // p172U1.AbstractC4706p0
    /* renamed from: o */
    public final int mo42o() {
        return this.f30748g;
    }

    /* renamed from: q */
    public final int m12972q(int i8, boolean z8) {
        if (!z8) {
            if (i8 < this.f30746e - 1) {
                return i8 + 1;
            }
            return -1;
        }
        C0094s0 c0094s0 = this.f30747f;
        int i9 = c0094s0.f345c[i8] + 1;
        int[] iArr = c0094s0.f344b;
        if (i9 < iArr.length) {
            return iArr[i9];
        }
        return -1;
    }

    /* renamed from: r */
    public final int m12973r(int i8, boolean z8) {
        if (!z8) {
            if (i8 > 0) {
                return i8 - 1;
            }
            return -1;
        }
        C0094s0 c0094s0 = this.f30747f;
        int i9 = c0094s0.f345c[i8] - 1;
        if (i9 >= 0) {
            return c0094s0.f344b[i9];
        }
        return -1;
    }

    public C7459r0(AbstractC4706p0[] abstractC4706p0Arr, Object[] objArr, C0094s0 c0094s0) {
        this.f30747f = c0094s0;
        this.f30746e = c0094s0.f344b.length;
        int length = abstractC4706p0Arr.length;
        this.f30752k = abstractC4706p0Arr;
        this.f30750i = new int[length];
        this.f30751j = new int[length];
        this.f30753l = objArr;
        this.f30754m = new HashMap();
        int length2 = abstractC4706p0Arr.length;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        while (i8 < length2) {
            AbstractC4706p0 abstractC4706p0 = abstractC4706p0Arr[i8];
            this.f30752k[i11] = abstractC4706p0;
            this.f30751j[i11] = i9;
            this.f30750i[i11] = i10;
            i9 += abstractC4706p0.mo42o();
            i10 += this.f30752k[i11].mo41h();
            this.f30754m.put(objArr[i11], Integer.valueOf(i11));
            i8++;
            i11++;
        }
        this.f30748g = i9;
        this.f30749h = i10;
    }
}
