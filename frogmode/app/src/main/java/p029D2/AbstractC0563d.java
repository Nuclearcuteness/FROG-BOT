package p029D2;

import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;
import p011B2.AbstractC0322f;
import p129P.AbstractC3489c;
import p172U1.C4708q0;
import p172U1.C4711s;
import p199X1.AbstractC5617G;

/* renamed from: D2.d */
/* loaded from: classes3.dex */
public abstract class AbstractC0563d implements InterfaceC0583x {

    /* renamed from: a */
    public final C4708q0 f1968a;

    /* renamed from: b */
    public final int f1969b;

    /* renamed from: c */
    public final int[] f1970c;

    /* renamed from: d */
    public final C4711s[] f1971d;

    /* renamed from: e */
    public final long[] f1972e;

    /* renamed from: f */
    public int f1973f;

    public AbstractC0563d(C4708q0 c4708q0, int[] iArr) {
        int i8 = 0;
        AbstractC3489c.m6426F(iArr.length > 0);
        c4708q0.getClass();
        this.f1968a = c4708q0;
        int length = iArr.length;
        this.f1969b = length;
        this.f1971d = new C4711s[length];
        for (int i9 = 0; i9 < iArr.length; i9++) {
            this.f1971d[i9] = c4708q0.f18452d[iArr[i9]];
        }
        Arrays.sort(this.f1971d, new C0562c(0));
        this.f1970c = new int[this.f1969b];
        while (true) {
            int i10 = this.f1969b;
            if (i8 >= i10) {
                this.f1972e = new long[i10];
                return;
            } else {
                this.f1970c[i8] = c4708q0.m7802b(this.f1971d[i8]);
                i8++;
            }
        }
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: d */
    public final boolean mo137d(int i8, long j8) {
        return this.f1972e[i8] > j8;
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: e */
    public final C4711s mo138e(int i8) {
        return this.f1971d[i8];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            AbstractC0563d abstractC0563d = (AbstractC0563d) obj;
            if (this.f1968a.equals(abstractC0563d.f1968a) && Arrays.equals(this.f1970c, abstractC0563d.f1970c)) {
                return true;
            }
        }
        return false;
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: g */
    public final int mo140g(int i8) {
        return this.f1970c[i8];
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: h */
    public int mo141h(long j8, List list) {
        return list.size();
    }

    public final int hashCode() {
        if (this.f1973f == 0) {
            this.f1973f = Arrays.hashCode(this.f1970c) + (System.identityHashCode(this.f1968a) * 31);
        }
        return this.f1973f;
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: i */
    public final int mo142i(C4711s c4711s) {
        for (int i8 = 0; i8 < this.f1969b; i8++) {
            if (this.f1971d[i8] == c4711s) {
                return i8;
            }
        }
        return -1;
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: k */
    public final int mo144k() {
        return this.f1970c[mo148o()];
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: l */
    public final C4708q0 mo145l() {
        return this.f1968a;
    }

    @Override // p029D2.InterfaceC0583x
    public final int length() {
        return this.f1970c.length;
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: m */
    public final C4711s mo146m() {
        return this.f1971d[mo148o()];
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: p */
    public final boolean mo149p(int i8, long j8) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean mo137d = mo137d(i8, elapsedRealtime);
        int i9 = 0;
        while (i9 < this.f1969b && !mo137d) {
            mo137d = (i9 == i8 || mo137d(i9, elapsedRealtime)) ? false : true;
            i9++;
        }
        if (!mo137d) {
            return false;
        }
        long[] jArr = this.f1972e;
        long j9 = jArr[i8];
        String str = AbstractC5617G.f22445a;
        long j10 = elapsedRealtime + j8;
        if (((j8 ^ j10) & (elapsedRealtime ^ j10)) < 0) {
            j10 = Long.MAX_VALUE;
        }
        jArr[i8] = Math.max(j9, j10);
        return true;
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: s */
    public final /* synthetic */ void mo152s() {
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: t */
    public final /* synthetic */ boolean mo153t(long j8, AbstractC0322f abstractC0322f, List list) {
        return false;
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: u */
    public final /* synthetic */ void mo154u() {
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: v */
    public final int mo155v(int i8) {
        for (int i9 = 0; i9 < this.f1969b; i9++) {
            if (this.f1970c[i9] == i8) {
                return i9;
            }
        }
        return -1;
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: b */
    public void mo135b() {
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: f */
    public void mo139f() {
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: c */
    public final void mo136c(boolean z8) {
    }

    @Override // p029D2.InterfaceC0583x
    /* renamed from: q */
    public void mo150q(float f8) {
    }
}
