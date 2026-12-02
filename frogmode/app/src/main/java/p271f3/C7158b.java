package p271f3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p003A2.C0061c;
import p129P.AbstractC3489c;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5622e;
import p301i6.AbstractC8318Q;
import p301i6.C8316O;
import p301i6.C8348k0;
import p301i6.C8354n0;
import p301i6.C8365t;

/* renamed from: f3.b */
/* loaded from: classes3.dex */
public final class C7158b implements InterfaceC7160d {

    /* renamed from: o */
    public static final C8365t f28824o = new C8365t(new C0061c(28), C8348k0.f35963n);

    /* renamed from: m */
    public final AbstractC8318Q f28825m;

    /* renamed from: n */
    public final long[] f28826n;

    /* JADX WARN: Removed duplicated region for block: B:45:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C7158b(C8354n0 c8354n0) {
        int i8 = 0;
        int i9 = c8354n0.f35982p;
        if (i9 == 1) {
            C8316O listIterator = c8354n0.listIterator(0);
            Object next = listIterator.next();
            if (listIterator.hasNext()) {
                StringBuilder sb = new StringBuilder("expected one element but was: <");
                sb.append(next);
                while (i8 < 4 && listIterator.hasNext()) {
                    sb.append(", ");
                    sb.append(listIterator.next());
                    i8++;
                }
                if (listIterator.hasNext()) {
                    sb.append(", ...");
                }
                sb.append('>');
                throw new IllegalArgumentException(sb.toString());
            }
            C7157a c7157a = (C7157a) next;
            long j8 = c7157a.f28821b;
            long j9 = j8 == -9223372036854775807L ? 0L : j8;
            AbstractC8318Q abstractC8318Q = c7157a.f28820a;
            long j10 = c7157a.f28822c;
            if (j10 == -9223372036854775807L) {
                this.f28825m = AbstractC8318Q.m13924t(abstractC8318Q);
                this.f28826n = new long[]{j9};
                return;
            } else {
                C8316O c8316o = AbstractC8318Q.f35904n;
                this.f28825m = AbstractC8318Q.m13925u(abstractC8318Q, C8354n0.f35980q);
                this.f28826n = new long[]{j9, j10 + j9};
                return;
            }
        }
        long[] jArr = new long[i9 * 2];
        this.f28826n = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        C8354n0 m13927w = AbstractC8318Q.m13927w(f28824o, c8354n0);
        int i10 = 0;
        while (i8 < m13927w.f35982p) {
            C7157a c7157a2 = (C7157a) m13927w.get(i8);
            long j11 = c7157a2.f28821b;
            j11 = j11 == -9223372036854775807L ? 0L : j11;
            long j12 = c7157a2.f28822c;
            long j13 = j11 + j12;
            AbstractC8318Q abstractC8318Q2 = c7157a2.f28820a;
            if (i10 != 0) {
                int i11 = i10 - 1;
                long j14 = this.f28826n[i11];
                if (j14 >= j11) {
                    if (j14 == j11 && ((AbstractC8318Q) arrayList.get(i11)).isEmpty()) {
                        arrayList.set(i11, abstractC8318Q2);
                    } else {
                        AbstractC5622e.m9364k("CuesWithTimingSubtitle", "Truncating unsupported overlapping cues.");
                        this.f28826n[i11] = j11;
                        arrayList.set(i11, abstractC8318Q2);
                    }
                    if (j12 == -9223372036854775807L) {
                        this.f28826n[i10] = j13;
                        arrayList.add(C8354n0.f35980q);
                        i10++;
                    }
                    i8++;
                }
            }
            this.f28826n[i10] = j11;
            arrayList.add(abstractC8318Q2);
            i10++;
            if (j12 == -9223372036854775807L) {
            }
            i8++;
        }
        this.f28825m = AbstractC8318Q.m13922p(arrayList);
    }

    @Override // p271f3.InterfaceC7160d
    /* renamed from: a */
    public final int mo430a(long j8) {
        int m9282a = AbstractC5617G.m9282a(this.f28826n, j8, false);
        if (m9282a < this.f28825m.size()) {
            return m9282a;
        }
        return -1;
    }

    @Override // p271f3.InterfaceC7160d
    /* renamed from: e */
    public final long mo434e(int i8) {
        AbstractC3489c.m6489z(i8 < this.f28825m.size());
        return this.f28826n[i8];
    }

    @Override // p271f3.InterfaceC7160d
    /* renamed from: m */
    public final List mo442m(long j8) {
        int m9290e = AbstractC5617G.m9290e(this.f28826n, j8, false);
        if (m9290e != -1) {
            return (AbstractC8318Q) this.f28825m.get(m9290e);
        }
        C8316O c8316o = AbstractC8318Q.f35904n;
        return C8354n0.f35980q;
    }

    @Override // p271f3.InterfaceC7160d
    /* renamed from: n */
    public final int mo443n() {
        return this.f28825m.size();
    }
}
