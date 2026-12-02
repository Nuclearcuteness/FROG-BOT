package p205X7;

import java.util.ArrayList;
import p178U7.AbstractC4814i;
import p187V7.AbstractC5065q;
import p187V7.C5060l;

/* renamed from: X7.A */
/* loaded from: classes3.dex */
public final class C5674A extends AbstractC5677D {

    /* renamed from: d */
    public final ArrayList f22578d;

    /* renamed from: e */
    public int f22579e;

    public C5674A(AbstractC5693p abstractC5693p) {
        super(abstractC5693p);
        ArrayList arrayList = new ArrayList();
        this.f22578d = arrayList;
        this.f22579e = 2;
        arrayList.add(abstractC5693p);
        this.f22579e = abstractC5693p.mo9469c() + this.f22579e;
    }

    @Override // p205X7.AbstractC5693p
    /* renamed from: c */
    public final int mo9469c() {
        return this.f22579e;
    }

    @Override // p205X7.AbstractC5677D, p205X7.AbstractC5693p
    /* renamed from: g */
    public final void mo9470g() {
        ArrayList arrayList = this.f22578d;
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            ((AbstractC5693p) obj).mo9470g();
        }
        super.mo9470g();
    }

    @Override // p205X7.AbstractC5677D
    /* renamed from: k */
    public final boolean mo9471k(C5060l c5060l, AbstractC5065q abstractC5065q) {
        if (abstractC5065q == c5060l) {
            return false;
        }
        ArrayList arrayList = this.f22578d;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (abstractC5065q == null || !((AbstractC5693p) arrayList.get(size)).m9485f(c5060l, abstractC5065q)) {
                return false;
            }
            abstractC5065q = abstractC5065q.mo8256F();
        }
        return true;
    }

    public final String toString() {
        return AbstractC4814i.m7978k(" > ", this.f22578d);
    }
}
