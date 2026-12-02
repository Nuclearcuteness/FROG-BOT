package p205X7;

import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.function.Supplier;
import p178U7.C4807b;
import p187V7.AbstractC5065q;
import p187V7.C5060l;
import p187V7.C5066r;
import p403u3.C11272S;

/* renamed from: X7.z */
/* loaded from: classes3.dex */
public final class C5703z extends AbstractC5677D {

    /* renamed from: e */
    public static final C11272S f22622e = new C11272S((Supplier) new C4807b(7));

    /* renamed from: d */
    public final boolean f22623d;

    public C5703z(AbstractC5693p abstractC5693p) {
        super(abstractC5693p);
        boolean z8 = false;
        if (abstractC5693p instanceof AbstractC5681d) {
            ArrayList arrayList = ((AbstractC5681d) abstractC5693p).f22583a;
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList.get(i8);
                i8++;
                AbstractC5693p abstractC5693p2 = (AbstractC5693p) obj;
                if ((abstractC5693p2 instanceof C5676C) || (abstractC5693p2 instanceof C5675B)) {
                    z8 = true;
                    break;
                }
            }
        }
        this.f22623d = z8;
    }

    @Override // p205X7.AbstractC5693p
    /* renamed from: c */
    public final int mo9469c() {
        return this.f22580a.mo9469c() * 10;
    }

    @Override // p205X7.AbstractC5677D, p205X7.AbstractC5693p
    /* renamed from: d */
    public final boolean mo9474d(C5060l c5060l, C5060l c5060l2) {
        boolean z8 = this.f22623d;
        AbstractC5693p abstractC5693p = this.f22580a;
        if (z8) {
            C5060l c5060l3 = c5060l2.f20497m;
            for (C5060l m8263Y = c5060l3 != null ? c5060l3.m8263Y() : c5060l2; m8263Y != null; m8263Y = m8263Y.m8299w()) {
                if (m8263Y != c5060l2 && abstractC5693p.mo9474d(c5060l2, m8263Y)) {
                    return true;
                }
            }
        }
        C11272S c11272s = f22622e;
        C5066r c5066r = (C5066r) c11272s.m18496A();
        if (c5066r.f20504r.isInstance(c5060l2)) {
            c5066r.f20500n = c5060l2;
        }
        c5066r.f20501o = c5060l2;
        c5066r.f20502p = c5060l2;
        c5066r.f20499m = c5060l2;
        c5066r.f20503q = c5060l2.mo8256F();
        while (c5066r.hasNext()) {
            try {
                c5066r.m8302a();
                AbstractC5065q abstractC5065q = c5066r.f20500n;
                if (abstractC5065q == null) {
                    throw new NoSuchElementException();
                }
                c5066r.f20502p = c5066r.f20501o;
                c5066r.f20501o = abstractC5065q;
                c5066r.f20503q = abstractC5065q.mo8256F();
                c5066r.f20500n = null;
                if (abstractC5065q != c5060l2 && abstractC5693p.m9485f(c5060l2, abstractC5065q)) {
                    return true;
                }
            } finally {
                c11272s.m18508O(c5066r);
            }
        }
        c11272s.m18508O(c5066r);
        return false;
    }

    @Override // p205X7.AbstractC5677D
    /* renamed from: k */
    public final boolean mo9471k(C5060l c5060l, AbstractC5065q abstractC5065q) {
        return false;
    }

    public final String toString() {
        return String.format(":has(%s)", this.f22580a);
    }
}
