package p197X;

import p062H0.C1373b0;
import p188W.AbstractC5157r;
import p188W.C5084F0;
import p188W.C5154p0;
import p188W.C5172y0;
import p247c4.C6491A;

/* renamed from: X.x */
/* loaded from: classes3.dex */
public final class C5604x extends AbstractC5578C {

    /* renamed from: c */
    public static final C5604x f22424c = new C5604x(1, 0, 2);

    @Override // p197X.AbstractC5578C
    /* renamed from: a */
    public final void mo9192a(C5579D c5579d, C6491A c6491a, C5084F0 c5084f0, C1373b0 c1373b0) {
        int m9198b = c5579d.m9198b(0);
        int m8364o = c5084f0.m8364o();
        int i8 = c5084f0.f20578v;
        int m8343E = c5084f0.m8343E(c5084f0.f20558b, c5084f0.m8365p(i8));
        int m8356f = c5084f0.m8356f(c5084f0.f20558b, c5084f0.m8365p(i8 + 1));
        for (int max = Math.max(m8343E, m8356f - m9198b); max < m8356f; max++) {
            Object obj = c5084f0.f20559c[c5084f0.m8357g(max)];
            if (obj instanceof C5172y0) {
                c1373b0.m2988h(((C5172y0) obj).f20859a, m8364o - max, -1, -1);
            } else if (obj instanceof C5154p0) {
                ((C5154p0) obj).m8479d();
            }
        }
        AbstractC5157r.m8575b0(m9198b > 0);
        int i9 = c5084f0.f20578v;
        int m8343E2 = c5084f0.m8343E(c5084f0.f20558b, c5084f0.m8365p(i9));
        int m8356f2 = c5084f0.m8356f(c5084f0.f20558b, c5084f0.m8365p(i9 + 1)) - m9198b;
        AbstractC5157r.m8575b0(m8356f2 >= m8343E2);
        c5084f0.m8341C(m8356f2, m9198b, i9);
        int i10 = c5084f0.f20565i;
        if (i10 >= m8343E2) {
            c5084f0.f20565i = i10 - m9198b;
        }
    }

    @Override // p197X.AbstractC5578C
    /* renamed from: b */
    public final String mo9193b(int i8) {
        return i8 == 0 ? "count" : super.mo9193b(i8);
    }
}
