package p205X7;

import java.util.List;
import p178U7.AbstractC4814i;
import p187V7.AbstractC5065q;
import p187V7.C5053e;
import p187V7.C5056h;
import p187V7.C5057i;
import p187V7.C5060l;
import p187V7.C5068t;
import p187V7.C5072x;
import p196W7.C5472G;
import p196W7.C5476I;

/* renamed from: X7.g */
/* loaded from: classes3.dex */
public final class C5684g extends AbstractC5693p {

    /* renamed from: b */
    public static boolean f22591b = false;

    /* renamed from: a */
    public final /* synthetic */ int f22592a;

    public /* synthetic */ C5684g(int i8) {
        this.f22592a = i8;
    }

    @Override // p205X7.AbstractC5693p
    /* renamed from: c */
    public int mo9469c() {
        switch (this.f22592a) {
            case 0:
                return 10;
            case 6:
                return 1;
            case 7:
                return -1;
            case 8:
                return 1;
            default:
                return super.mo9469c();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p205X7.AbstractC5693p
    /* renamed from: d */
    public final boolean mo9474d(C5060l c5060l, C5060l c5060l2) {
        C5060l c5060l3;
        C5682e c5682e;
        switch (this.f22592a) {
            case 0:
                break;
            case 1:
                for (AbstractC5065q m8296s = c5060l2.m8296s(); m8296s != null; m8296s = m8296s.m8300x()) {
                    if (!(m8296s instanceof C5072x)) {
                        if (!(m8296s instanceof C5053e) && !(m8296s instanceof C5057i)) {
                            break;
                        }
                    } else if (!AbstractC4814i.m7974g(((C5072x) m8296s).m8279Q())) {
                        break;
                    }
                }
                break;
            case 2:
                C5060l c5060l4 = c5060l2.f20497m;
                if (c5060l4 == null || (c5060l4 instanceof C5056h) || c5060l2 != c5060l4.m8263Y()) {
                }
                break;
            case 3:
                C5060l c5060l5 = c5060l2.f20497m;
                if (c5060l5 != null && !(c5060l5 instanceof C5056h)) {
                    int size = c5060l5.f20479q.size() - 1;
                    while (true) {
                        if (size >= 0) {
                            AbstractC5065q abstractC5065q = (AbstractC5065q) c5060l5.f20479q.get(size);
                            if (abstractC5065q instanceof C5060l) {
                                c5060l3 = (C5060l) abstractC5065q;
                            } else {
                                size--;
                            }
                        } else {
                            c5060l3 = null;
                        }
                    }
                    if (c5060l2 == c5060l3) {
                    }
                }
                break;
            case 4:
                C5060l c5060l6 = c5060l2.f20497m;
                if (c5060l6 != null && !(c5060l6 instanceof C5056h)) {
                    if (c5060l6 == null) {
                        c5682e = new C5682e(0);
                    } else {
                        List<C5060l> m8260U = c5060l6.m8260U();
                        C5682e c5682e2 = new C5682e(m8260U.size() - 1);
                        for (C5060l c5060l7 : m8260U) {
                            if (c5060l7 != c5060l2) {
                                c5682e2.add(c5060l7);
                            }
                        }
                        c5682e = c5682e2;
                    }
                    if (c5682e.isEmpty()) {
                    }
                }
                break;
            case 5:
                C5060l c5060l8 = c5060l2.f20497m;
                if (c5060l8 != null && !(c5060l8 instanceof C5056h)) {
                    int i8 = 0;
                    for (C5060l m8263Y = c5060l8.m8263Y(); m8263Y != null; m8263Y = m8263Y.m8299w()) {
                        if (m8263Y.f20478p.m9054i().equals(c5060l2.f20478p.m9054i())) {
                            i8++;
                        }
                        if (i8 > 1) {
                            if (i8 != 1) {
                            }
                        }
                    }
                    if (i8 != 1) {
                    }
                }
                break;
            case 6:
                if (c5060l instanceof C5056h) {
                    c5060l = c5060l.m8263Y();
                }
                if (c5060l2 == c5060l) {
                }
                break;
            case 7:
                if (!(c5060l2 instanceof C5068t)) {
                    for (AbstractC5065q abstractC5065q2 : c5060l2.m8262X(C5072x.class)) {
                        C5472G c5472g = c5060l2.f20478p;
                        C5068t c5068t = new C5068t(new C5476I(C5476I.f22196d, null).m9076s(c5472g.f22192n, null, c5472g.f22191m, true), c5060l2.mo8269k(), c5060l2.mo8268j());
                        abstractC5065q2.m8288K(c5068t);
                        c5068t.m8257Q(abstractC5065q2);
                    }
                    break;
                }
                break;
            default:
                if (c5060l == c5060l2) {
                }
                break;
        }
        return true;
    }

    public final String toString() {
        switch (this.f22592a) {
            case 0:
                return "*";
            case 1:
                return ":empty";
            case 2:
                return ":first-child";
            case 3:
                return ":last-child";
            case 4:
                return ":only-child";
            case 5:
                return ":only-of-type";
            case 6:
                return ":root";
            case 7:
                return ":matchText";
            default:
                return ">";
        }
    }
}
