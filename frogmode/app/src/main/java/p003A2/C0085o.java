package p003A2;

import java.util.Arrays;
import java.util.List;
import p129P.AbstractC3489c;
import p279g2.C7415Q;
import p301i6.AbstractC8312K;
import p301i6.AbstractC8318Q;
import p301i6.AbstractC8367u;
import p301i6.C8316O;
import p301i6.C8354n0;

/* renamed from: A2.o */
/* loaded from: classes3.dex */
public final class C0085o implements InterfaceC0092r0 {

    /* renamed from: m */
    public final C8354n0 f293m;

    /* renamed from: n */
    public long f294n;

    public C0085o(List list, List list2) {
        C8316O c8316o = AbstractC8318Q.f35904n;
        AbstractC8367u.m13979g(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i8 = 0;
        AbstractC3489c.m6489z(list.size() == list2.size());
        int i9 = 0;
        while (i8 < list.size()) {
            C0083n c0083n = new C0083n((InterfaceC0092r0) list.get(i8), (List) list2.get(i8));
            int i10 = i9 + 1;
            int m13903g = AbstractC8312K.m13903g(objArr.length, i10);
            if (m13903g > objArr.length) {
                objArr = Arrays.copyOf(objArr, m13903g);
            }
            objArr[i9] = c0083n;
            i8++;
            i9 = i10;
        }
        this.f293m = AbstractC8318Q.m13920n(i9, objArr);
        this.f294n = -9223372036854775807L;
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: f */
    public final boolean mo156f() {
        int i8 = 0;
        while (true) {
            C8354n0 c8354n0 = this.f293m;
            if (i8 >= c8354n0.f35982p) {
                return false;
            }
            if (((C0083n) c8354n0.get(i8)).f291m.mo156f()) {
                return true;
            }
            i8++;
        }
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: j */
    public final boolean mo157j(C7415Q c7415q) {
        boolean z8;
        boolean z9 = false;
        do {
            long mo158l = mo158l();
            if (mo158l == Long.MIN_VALUE) {
                return z9;
            }
            int i8 = 0;
            z8 = false;
            while (true) {
                C8354n0 c8354n0 = this.f293m;
                if (i8 >= c8354n0.f35982p) {
                    break;
                }
                long mo158l2 = ((C0083n) c8354n0.get(i8)).f291m.mo158l();
                boolean z10 = mo158l2 != Long.MIN_VALUE && mo158l2 <= c7415q.f30485a;
                if (mo158l2 == mo158l || z10) {
                    z8 |= ((C0083n) c8354n0.get(i8)).f291m.mo157j(c7415q);
                }
                i8++;
            }
            z9 |= z8;
        } while (z8);
        return z9;
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: l */
    public final long mo158l() {
        int i8 = 0;
        long j8 = Long.MAX_VALUE;
        while (true) {
            C8354n0 c8354n0 = this.f293m;
            if (i8 >= c8354n0.f35982p) {
                break;
            }
            long mo158l = ((C0083n) c8354n0.get(i8)).f291m.mo158l();
            if (mo158l != Long.MIN_VALUE) {
                j8 = Math.min(j8, mo158l);
            }
            i8++;
        }
        if (j8 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j8;
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: p */
    public final long mo159p() {
        int i8 = 0;
        long j8 = Long.MAX_VALUE;
        long j9 = Long.MAX_VALUE;
        while (true) {
            C8354n0 c8354n0 = this.f293m;
            if (i8 >= c8354n0.f35982p) {
                break;
            }
            C0083n c0083n = (C0083n) c8354n0.get(i8);
            long mo159p = c0083n.f291m.mo159p();
            AbstractC8318Q abstractC8318Q = c0083n.f292n;
            if ((abstractC8318Q.contains(1) || abstractC8318Q.contains(2) || abstractC8318Q.contains(4)) && mo159p != Long.MIN_VALUE) {
                j8 = Math.min(j8, mo159p);
            }
            if (mo159p != Long.MIN_VALUE) {
                j9 = Math.min(j9, mo159p);
            }
            i8++;
        }
        if (j8 != Long.MAX_VALUE) {
            this.f294n = j8;
            return j8;
        }
        if (j9 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j10 = this.f294n;
        return j10 != -9223372036854775807L ? j10 : j9;
    }

    @Override // p003A2.InterfaceC0092r0
    /* renamed from: u */
    public final void mo160u(long j8) {
        int i8 = 0;
        while (true) {
            C8354n0 c8354n0 = this.f293m;
            if (i8 >= c8354n0.f35982p) {
                return;
            }
            ((C0083n) c8354n0.get(i8)).mo160u(j8);
            i8++;
        }
    }
}
