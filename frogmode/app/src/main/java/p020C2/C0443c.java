package p020C2;

import java.util.ArrayList;
import p003A2.C0061c;
import p129P.AbstractC3489c;
import p271f3.C7157a;
import p301i6.AbstractC8318Q;
import p301i6.C8305D;
import p301i6.C8315N;
import p301i6.C8316O;
import p301i6.C8348k0;
import p301i6.C8354n0;
import p301i6.C8365t;

/* renamed from: C2.c */
/* loaded from: classes3.dex */
public final class C0443c implements InterfaceC0441a {

    /* renamed from: n */
    public static final C8305D f1548n = new C8305D(new C8365t(new C0061c(4), C8348k0.f35963n), new C8365t(new C0061c(5), C8348k0.f35964o));

    /* renamed from: m */
    public final ArrayList f1549m = new ArrayList();

    @Override // p020C2.InterfaceC0441a
    /* renamed from: a */
    public final AbstractC8318Q mo1040a(long j8) {
        ArrayList arrayList = this.f1549m;
        if (!arrayList.isEmpty()) {
            if (j8 >= ((C7157a) arrayList.get(0)).f28821b) {
                ArrayList arrayList2 = new ArrayList();
                for (int i8 = 0; i8 < arrayList.size(); i8++) {
                    C7157a c7157a = (C7157a) arrayList.get(i8);
                    if (j8 >= c7157a.f28821b && j8 < c7157a.f28823d) {
                        arrayList2.add(c7157a);
                    }
                    if (j8 < c7157a.f28821b) {
                        break;
                    }
                }
                C8354n0 m13927w = AbstractC8318Q.m13927w(f1548n, arrayList2);
                C8315N c8315n = new C8315N(4);
                for (int i9 = 0; i9 < m13927w.f35982p; i9++) {
                    c8315n.m13908e(((C7157a) m13927w.get(i9)).f28820a);
                }
                return c8315n.m13918i();
            }
        }
        C8316O c8316o = AbstractC8318Q.f35904n;
        return C8354n0.f35980q;
    }

    @Override // p020C2.InterfaceC0441a
    /* renamed from: c */
    public final long mo1041c(long j8) {
        int i8 = 0;
        long j9 = -9223372036854775807L;
        while (true) {
            ArrayList arrayList = this.f1549m;
            if (i8 >= arrayList.size()) {
                break;
            }
            long j10 = ((C7157a) arrayList.get(i8)).f28821b;
            long j11 = ((C7157a) arrayList.get(i8)).f28823d;
            if (j8 < j10) {
                j9 = j9 == -9223372036854775807L ? j10 : Math.min(j9, j10);
            } else {
                if (j8 < j11) {
                    j9 = j9 == -9223372036854775807L ? j11 : Math.min(j9, j11);
                }
                i8++;
            }
        }
        if (j9 != -9223372036854775807L) {
            return j9;
        }
        return Long.MIN_VALUE;
    }

    @Override // p020C2.InterfaceC0441a
    public final void clear() {
        this.f1549m.clear();
    }

    @Override // p020C2.InterfaceC0441a
    /* renamed from: d */
    public final long mo1042d(long j8) {
        ArrayList arrayList = this.f1549m;
        if (arrayList.isEmpty()) {
            return -9223372036854775807L;
        }
        if (j8 < ((C7157a) arrayList.get(0)).f28821b) {
            return -9223372036854775807L;
        }
        long j9 = ((C7157a) arrayList.get(0)).f28821b;
        for (int i8 = 0; i8 < arrayList.size(); i8++) {
            long j10 = ((C7157a) arrayList.get(i8)).f28821b;
            long j11 = ((C7157a) arrayList.get(i8)).f28823d;
            if (j11 > j8) {
                if (j10 > j8) {
                    break;
                }
                j9 = Math.max(j9, j10);
            } else {
                j9 = Math.max(j9, j11);
            }
        }
        return j9;
    }

    @Override // p020C2.InterfaceC0441a
    /* renamed from: e */
    public final boolean mo1043e(C7157a c7157a, long j8) {
        long j9 = c7157a.f28821b;
        AbstractC3489c.m6489z(j9 != -9223372036854775807L);
        AbstractC3489c.m6489z(c7157a.f28822c != -9223372036854775807L);
        boolean z8 = j9 <= j8 && j8 < c7157a.f28823d;
        ArrayList arrayList = this.f1549m;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (j9 >= ((C7157a) arrayList.get(size)).f28821b) {
                arrayList.add(size + 1, c7157a);
                return z8;
            }
        }
        arrayList.add(0, c7157a);
        return z8;
    }

    @Override // p020C2.InterfaceC0441a
    /* renamed from: g */
    public final void mo1044g(long j8) {
        int i8 = 0;
        while (true) {
            ArrayList arrayList = this.f1549m;
            if (i8 >= arrayList.size()) {
                return;
            }
            long j9 = ((C7157a) arrayList.get(i8)).f28821b;
            if (j8 > j9 && j8 > ((C7157a) arrayList.get(i8)).f28823d) {
                arrayList.remove(i8);
                i8--;
            } else if (j8 < j9) {
                return;
            }
            i8++;
        }
    }
}
