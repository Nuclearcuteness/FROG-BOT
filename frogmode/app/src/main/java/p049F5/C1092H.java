package p049F5;

import java.util.HashSet;
import java.util.Iterator;
import p040E5.C0876d;
import p164T1.C4481k;

/* renamed from: F5.H */
/* loaded from: classes3.dex */
public final class C1092H {

    /* renamed from: a */
    public final /* synthetic */ int f3852a;

    /* renamed from: b */
    public final /* synthetic */ Object f3853b;

    public /* synthetic */ C1092H(int i8, Object obj) {
        this.f3852a = i8;
        this.f3853b = obj;
    }

    /* renamed from: a */
    public void m2193a(int i8) {
        switch (this.f3852a) {
            case 0:
                Iterator it = new HashSet(((C1096d) this.f3853b).f3890d).iterator();
                while (it.hasNext()) {
                    ((C1092H) it.next()).m2193a(i8);
                }
                break;
        }
    }

    /* renamed from: c */
    public void m2195c(int i8) {
        switch (this.f3852a) {
            case 0:
                C1096d c1096d = (C1096d) this.f3853b;
                C1096d.m2208e(c1096d, i8);
                c1096d.m2212a(i8);
                Iterator it = new HashSet(c1096d.f3890d).iterator();
                while (it.hasNext()) {
                    ((C1092H) it.next()).m2195c(i8);
                }
                break;
        }
    }

    /* renamed from: e */
    public void m2197e(C0876d c0876d) {
        switch (this.f3852a) {
            case 0:
                Iterator it = new HashSet(((C1096d) this.f3853b).f3890d).iterator();
                while (it.hasNext()) {
                    ((C1092H) it.next()).m2197e(c0876d);
                }
                break;
        }
    }

    /* renamed from: g */
    public void m2199g() {
        switch (this.f3852a) {
            case 0:
                Iterator it = new HashSet(((C1096d) this.f3853b).f3890d).iterator();
                while (it.hasNext()) {
                    ((C1092H) it.next()).m2199g();
                }
                break;
        }
    }

    /* renamed from: i */
    public void m2201i(int i8) {
        switch (this.f3852a) {
            case 0:
                Iterator it = new HashSet(((C1096d) this.f3853b).f3890d).iterator();
                while (it.hasNext()) {
                    ((C1092H) it.next()).m2201i(i8);
                }
                break;
        }
    }

    /* renamed from: k */
    public final void m2203k() {
        switch (this.f3852a) {
            case 0:
                Iterator it = new HashSet(((C1096d) this.f3853b).f3890d).iterator();
                while (it.hasNext()) {
                    ((C1092H) it.next()).m2203k();
                }
                break;
            default:
                C4481k c4481k = (C4481k) this.f3853b;
                c4481k.m7535k1();
                c4481k.f17349y.m9383b();
                break;
        }
    }

    /* renamed from: h */
    public final void m2200h() {
    }

    /* renamed from: b */
    public final void m2194b(int i8) {
    }

    /* renamed from: d */
    public final void m2196d(int i8) {
    }

    /* renamed from: f */
    public final void m2198f(C0876d c0876d) {
    }

    /* renamed from: j */
    public final void m2202j(int i8) {
    }
}
