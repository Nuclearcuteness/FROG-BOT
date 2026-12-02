package p197X;

import java.util.ArrayList;
import p050F6.AbstractC1145n;
import p062H0.C1373b0;
import p188W.AbstractC5157r;
import p188W.C5084F0;
import p188W.C5127c;
import p247c4.C6491A;

/* renamed from: X.p */
/* loaded from: classes.dex */
public final class C5596p extends AbstractC5578C {

    /* renamed from: c */
    public static final C5596p f22416c = new C5596p(1, 0, 2);

    @Override // p197X.AbstractC5578C
    /* renamed from: a */
    public final void mo9192a(C5579D c5579d, C6491A c6491a, C5084F0 c5084f0, C1373b0 c1373b0) {
        C5127c c5127c;
        int m8353c;
        int m9198b = c5579d.m9198b(0);
        Throwable th = null;
        if (!(c5084f0.f20570n == 0)) {
            AbstractC5157r.m8546A("Cannot move a group while inserting");
            throw null;
        }
        if (!(m9198b >= 0)) {
            AbstractC5157r.m8546A("Parameter offset is out of bounds");
            throw null;
        }
        if (m9198b == 0) {
            return;
        }
        int i8 = c5084f0.f20576t;
        int i9 = c5084f0.f20578v;
        int i10 = c5084f0.f20577u;
        int i11 = i8;
        while (m9198b > 0) {
            i11 += c5084f0.f20558b[(c5084f0.m8365p(i11) * 5) + 3];
            if (i11 > i10) {
                AbstractC5157r.m8546A("Parameter offset is out of bounds");
                throw null;
            }
            m9198b--;
        }
        int i12 = c5084f0.f20558b[(c5084f0.m8365p(i11) * 5) + 3];
        int m8356f = c5084f0.m8356f(c5084f0.f20558b, c5084f0.m8365p(c5084f0.f20576t));
        int m8356f2 = c5084f0.m8356f(c5084f0.f20558b, c5084f0.m8365p(i11));
        int i13 = i11 + i12;
        int m8356f3 = c5084f0.m8356f(c5084f0.f20558b, c5084f0.m8365p(i13));
        int i14 = m8356f3 - m8356f2;
        c5084f0.m8368s(i14, Math.max(c5084f0.f20576t - 1, 0));
        c5084f0.m8367r(i12);
        int[] iArr = c5084f0.f20558b;
        int m8365p = c5084f0.m8365p(i13) * 5;
        AbstractC1145n.m2265Y(c5084f0.m8365p(i8) * 5, m8365p, (i12 * 5) + m8365p, iArr, iArr);
        if (i14 > 0) {
            Object[] objArr = c5084f0.f20559c;
            AbstractC1145n.m2266Z(m8356f, c5084f0.m8357g(m8356f2 + i14), c5084f0.m8357g(m8356f3 + i14), objArr, objArr);
        }
        int i15 = m8356f2 + i14;
        int i16 = i15 - m8356f;
        int i17 = c5084f0.f20567k;
        int i18 = c5084f0.f20568l;
        int length = c5084f0.f20559c.length;
        int i19 = c5084f0.f20569m;
        int i20 = i8 + i12;
        int i21 = i8;
        while (i21 < i20) {
            Throwable th2 = th;
            int m8365p2 = c5084f0.m8365p(i21);
            int i22 = i20;
            int i23 = i21;
            iArr[(m8365p2 * 5) + 4] = C5084F0.m8338h(C5084F0.m8338h(c5084f0.m8356f(iArr, m8365p2) - i16, i19 < m8365p2 ? 0 : i17, i18, length), c5084f0.f20567k, c5084f0.f20568l, c5084f0.f20559c.length);
            i21 = i23 + 1;
            th = th2;
            i20 = i22;
            i16 = i16;
        }
        Throwable th3 = th;
        int i24 = i13 + i12;
        int m8363n = c5084f0.m8363n();
        int m8598r = AbstractC5157r.m8598r(c5084f0.f20560d, i13, m8363n);
        ArrayList arrayList = new ArrayList();
        if (m8598r >= 0) {
            while (m8598r < c5084f0.f20560d.size() && (m8353c = c5084f0.m8353c((c5127c = (C5127c) c5084f0.f20560d.get(m8598r)))) >= i13 && m8353c < i24) {
                arrayList.add(c5127c);
                c5084f0.f20560d.remove(m8598r);
            }
        }
        int i25 = i8 - i13;
        int size = arrayList.size();
        for (int i26 = 0; i26 < size; i26++) {
            C5127c c5127c2 = (C5127c) arrayList.get(i26);
            int m8353c2 = c5084f0.m8353c(c5127c2) + i25;
            if (m8353c2 >= c5084f0.f20563g) {
                c5127c2.f20662a = -(m8363n - m8353c2);
            } else {
                c5127c2.f20662a = m8353c2;
            }
            c5084f0.f20560d.add(AbstractC5157r.m8598r(c5084f0.f20560d, m8353c2, m8363n), c5127c2);
        }
        if (c5084f0.m8340B(i13, i12)) {
            AbstractC5157r.m8546A("Unexpectedly removed anchors");
            throw th3;
        }
        c5084f0.m8361l(i9, c5084f0.f20577u, i8);
        if (i14 > 0) {
            c5084f0.m8341C(i15, i14, i13 - 1);
        }
    }

    @Override // p197X.AbstractC5578C
    /* renamed from: b */
    public final String mo9193b(int i8) {
        return i8 == 0 ? "offset" : super.mo9193b(i8);
    }
}
