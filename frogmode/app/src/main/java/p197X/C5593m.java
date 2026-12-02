package p197X;

import java.util.ArrayList;
import p062H0.C1351G;
import p062H0.C1373b0;
import p186V6.InterfaceC5040a;
import p188W.C5084F0;
import p188W.C5127c;
import p188W.C5154p0;
import p188W.C5172y0;
import p247c4.C6491A;

/* renamed from: X.m */
/* loaded from: classes.dex */
public final class C5593m extends AbstractC5578C {

    /* renamed from: e */
    public static final C5593m f22410e;

    /* renamed from: g */
    public static final C5593m f22412g;

    /* renamed from: c */
    public final /* synthetic */ int f22413c;

    /* renamed from: d */
    public static final C5593m f22409d = new C5593m(1, 2, 0);

    /* renamed from: f */
    public static final C5593m f22411f = new C5593m(1, 2, 2);

    static {
        int i8 = 1;
        f22410e = new C5593m(i8, i8, 1);
        int i9 = 1;
        f22412g = new C5593m(i9, i9, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5593m(int i8, int i9, int i10) {
        super(i8, i9);
        this.f22413c = i10;
    }

    @Override // p197X.AbstractC5578C
    /* renamed from: a */
    public final void mo9192a(C5579D c5579d, C6491A c6491a, C5084F0 c5084f0, C1373b0 c1373b0) {
        int i8;
        int i9;
        switch (this.f22413c) {
            case 0:
                Object mo15a = ((InterfaceC5040a) c5579d.m9199c(0)).mo15a();
                C5127c c5127c = (C5127c) c5579d.m9199c(1);
                c5579d.m9198b(0);
                c5127c.getClass();
                c5084f0.m8350L(c5084f0.m8353c(c5127c), mo15a);
                c6491a.getClass();
                c6491a.m11301q(mo15a);
                break;
            case 1:
                C5127c c5127c2 = (C5127c) c5579d.m9199c(0);
                int m9198b = c5579d.m9198b(0);
                c6491a.m11291b0();
                c5127c2.getClass();
                Object m8372w = c5084f0.m8372w(c5084f0.m8353c(c5127c2));
                c6491a.getClass();
                ((C1351G) c6491a.f26216p).m2884x(m9198b, (C1351G) m8372w);
                break;
            case 2:
                Object m9199c = c5579d.m9199c(0);
                C5127c c5127c3 = (C5127c) c5579d.m9199c(1);
                int m9198b2 = c5579d.m9198b(0);
                if (m9199c instanceof C5172y0) {
                    ((ArrayList) c1373b0.f4808c).add(((C5172y0) m9199c).f20859a);
                }
                int m8353c = c5084f0.m8353c(c5127c3);
                int m8357g = c5084f0.m8357g(c5084f0.m8344F(m8353c, m9198b2));
                Object[] objArr = c5084f0.f20559c;
                Object obj = objArr[m8357g];
                objArr[m8357g] = m9199c;
                if (!(obj instanceof C5172y0)) {
                    if (obj instanceof C5154p0) {
                        ((C5154p0) obj).m8479d();
                        break;
                    }
                } else {
                    int m8364o = c5084f0.m8364o() - c5084f0.m8344F(m8353c, m9198b2);
                    C5172y0 c5172y0 = (C5172y0) obj;
                    C5127c c5127c4 = c5172y0.f20860b;
                    if (c5127c4 == null || !c5127c4.m8384a()) {
                        i8 = -1;
                        i9 = -1;
                    } else {
                        i8 = c5084f0.m8353c(c5127c4);
                        i9 = c5084f0.m8364o() - c5084f0.m8356f(c5084f0.f20558b, c5084f0.m8365p(c5084f0.m8366q(i8) + i8));
                    }
                    c1373b0.m2988h(c5172y0.f20859a, m8364o, i8, i9);
                    break;
                }
                break;
            default:
                Object m9199c2 = c5579d.m9199c(0);
                int m9198b3 = c5579d.m9198b(0);
                if (m9199c2 instanceof C5172y0) {
                    ((ArrayList) c1373b0.f4808c).add(((C5172y0) m9199c2).f20859a);
                }
                int m8357g2 = c5084f0.m8357g(c5084f0.m8344F(c5084f0.f20576t, m9198b3));
                Object[] objArr2 = c5084f0.f20559c;
                Object obj2 = objArr2[m8357g2];
                objArr2[m8357g2] = m9199c2;
                if (!(obj2 instanceof C5172y0)) {
                    if (obj2 instanceof C5154p0) {
                        ((C5154p0) obj2).m8479d();
                        break;
                    }
                } else {
                    c1373b0.m2988h(((C5172y0) obj2).f20859a, c5084f0.m8364o() - c5084f0.m8344F(c5084f0.f20576t, m9198b3), -1, -1);
                    break;
                }
                break;
        }
    }

    @Override // p197X.AbstractC5578C
    /* renamed from: b */
    public final String mo9193b(int i8) {
        switch (this.f22413c) {
            case 0:
                if (i8 != 0) {
                    break;
                }
                break;
            case 1:
                if (i8 != 0) {
                    break;
                }
                break;
            case 2:
                if (i8 != 0) {
                    break;
                }
                break;
            default:
                if (i8 != 0) {
                    break;
                }
                break;
        }
        return super.mo9193b(i8);
    }

    @Override // p197X.AbstractC5578C
    /* renamed from: c */
    public final String mo9194c(int i8) {
        switch (this.f22413c) {
            case 0:
                if (i8 != 0) {
                    if (i8 != 1) {
                        break;
                    }
                }
                break;
            case 1:
                if (i8 != 0) {
                    break;
                }
                break;
            case 2:
                if (i8 != 0) {
                    if (i8 != 1) {
                        break;
                    }
                }
                break;
            default:
                if (i8 != 0) {
                    break;
                }
                break;
        }
        return super.mo9194c(i8);
    }
}
