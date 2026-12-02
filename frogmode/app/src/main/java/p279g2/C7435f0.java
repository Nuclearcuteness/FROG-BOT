package p279g2;

import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p003A2.AbstractC0057a;
import p003A2.C0032C;
import p003A2.C0046O;
import p003A2.C0047P;
import p003A2.C0094s0;
import p003A2.C0107z;
import p003A2.InterfaceC0037F;
import p003A2.InterfaceC0040I;
import p172U1.AbstractC4706p0;
import p199X1.AbstractC5617G;
import p199X1.C5614D;
import p225a2.InterfaceC5874I;
import p288h2.C7547h;
import p288h2.C7557r;
import p335m2.C10131l;
import p335m2.C10132m;

/* renamed from: g2.f0 */
/* loaded from: classes3.dex */
public final class C7435f0 {

    /* renamed from: a */
    public final C7557r f30595a;

    /* renamed from: e */
    public final C7410L f30599e;

    /* renamed from: h */
    public final C7547h f30602h;

    /* renamed from: i */
    public final C5614D f30603i;

    /* renamed from: k */
    public boolean f30605k;

    /* renamed from: l */
    public InterfaceC5874I f30606l;

    /* renamed from: j */
    public C0094s0 f30604j = new C0094s0();

    /* renamed from: c */
    public final IdentityHashMap f30597c = new IdentityHashMap();

    /* renamed from: d */
    public final HashMap f30598d = new HashMap();

    /* renamed from: b */
    public final ArrayList f30596b = new ArrayList();

    /* renamed from: f */
    public final HashMap f30600f = new HashMap();

    /* renamed from: g */
    public final HashSet f30601g = new HashSet();

    public C7435f0(C7410L c7410l, C7547h c7547h, C5614D c5614d, C7557r c7557r) {
        this.f30595a = c7557r;
        this.f30599e = c7410l;
        this.f30602h = c7547h;
        this.f30603i = c5614d;
    }

    /* renamed from: a */
    public final AbstractC4706p0 m12931a(int i8, ArrayList arrayList, C0094s0 c0094s0) {
        if (!arrayList.isEmpty()) {
            this.f30604j = c0094s0;
            for (int i9 = i8; i9 < arrayList.size() + i8; i9++) {
                C7433e0 c7433e0 = (C7433e0) arrayList.get(i9 - i8);
                ArrayList arrayList2 = this.f30596b;
                if (i9 > 0) {
                    C7433e0 c7433e02 = (C7433e0) arrayList2.get(i9 - 1);
                    c7433e0.f30575d = c7433e02.f30572a.f61A.f377e.mo42o() + c7433e02.f30575d;
                    c7433e0.f30576e = false;
                    c7433e0.f30574c.clear();
                } else {
                    c7433e0.f30575d = 0;
                    c7433e0.f30576e = false;
                    c7433e0.f30574c.clear();
                }
                int mo42o = c7433e0.f30572a.f61A.f377e.mo42o();
                for (int i10 = i9; i10 < arrayList2.size(); i10++) {
                    ((C7433e0) arrayList2.get(i10)).f30575d += mo42o;
                }
                arrayList2.add(i9, c7433e0);
                this.f30598d.put(c7433e0.f30573b, c7433e0);
                if (this.f30605k) {
                    m12935e(c7433e0);
                    if (this.f30597c.isEmpty()) {
                        this.f30601g.add(c7433e0);
                    } else {
                        C7431d0 c7431d0 = (C7431d0) this.f30600f.get(c7433e0);
                        if (c7431d0 != null) {
                            c7431d0.f30561a.m165d(c7431d0.f30562b);
                        }
                    }
                }
            }
        }
        return m12932b();
    }

    /* renamed from: b */
    public final AbstractC4706p0 m12932b() {
        ArrayList arrayList = this.f30596b;
        if (arrayList.isEmpty()) {
            return AbstractC4706p0.f18442a;
        }
        int i8 = 0;
        for (int i9 = 0; i9 < arrayList.size(); i9++) {
            C7433e0 c7433e0 = (C7433e0) arrayList.get(i9);
            c7433e0.f30575d = i8;
            i8 += c7433e0.f30572a.f61A.f377e.mo42o();
        }
        return new C7459r0(arrayList, this.f30604j);
    }

    /* renamed from: c */
    public final void m12933c() {
        Iterator it = this.f30601g.iterator();
        while (it.hasNext()) {
            C7433e0 c7433e0 = (C7433e0) it.next();
            if (c7433e0.f30574c.isEmpty()) {
                C7431d0 c7431d0 = (C7431d0) this.f30600f.get(c7433e0);
                if (c7431d0 != null) {
                    c7431d0.f30561a.m165d(c7431d0.f30562b);
                }
                it.remove();
            }
        }
    }

    /* renamed from: d */
    public final void m12934d(C7433e0 c7433e0) {
        if (c7433e0.f30576e && c7433e0.f30574c.isEmpty()) {
            C7431d0 c7431d0 = (C7431d0) this.f30600f.remove(c7433e0);
            c7431d0.getClass();
            C7421X c7421x = c7431d0.f30562b;
            AbstractC0057a abstractC0057a = c7431d0.f30561a;
            abstractC0057a.m171s(c7421x);
            C7429c0 c7429c0 = c7431d0.f30563c;
            abstractC0057a.m173v(c7429c0);
            abstractC0057a.m172u(c7429c0);
            this.f30601g.remove(c7433e0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [A2.I, g2.X] */
    /* renamed from: e */
    public final void m12935e(C7433e0 c7433e0) {
        C0032C c0032c = c7433e0.f30572a;
        ?? r12 = new InterfaceC0040I() { // from class: g2.X
            @Override // p003A2.InterfaceC0040I
            /* renamed from: a */
            public final void mo86a(AbstractC0057a abstractC0057a, AbstractC4706p0 abstractC4706p0) {
                C5614D c5614d = C7435f0.this.f30599e.f30469t;
                c5614d.m9246g(2);
                c5614d.m9247h(22);
            }
        };
        C7429c0 c7429c0 = new C7429c0(this, c7433e0);
        this.f30600f.put(c7433e0, new C7431d0(c0032c, r12, c7429c0));
        Handler m9309o = AbstractC5617G.m9309o(null);
        c0032c.getClass();
        C0047P c0047p = c0032c.f136o;
        c0047p.getClass();
        C0046O c0046o = new C0046O();
        c0046o.f102a = m9309o;
        c0046o.f103b = c7429c0;
        ((CopyOnWriteArrayList) c0047p.f107p).add(c0046o);
        Handler m9309o2 = AbstractC5617G.m9309o(null);
        C10132m c10132m = c0032c.f137p;
        c10132m.getClass();
        C10131l c10131l = new C10131l();
        c10131l.f43381a = m9309o2;
        c10131l.f43382b = c7429c0;
        c10132m.f43385c.add(c10131l);
        c0032c.m169m(r12, this.f30606l, this.f30595a);
    }

    /* renamed from: f */
    public final void m12936f(InterfaceC0037F interfaceC0037F) {
        IdentityHashMap identityHashMap = this.f30597c;
        C7433e0 c7433e0 = (C7433e0) identityHashMap.remove(interfaceC0037F);
        c7433e0.getClass();
        c7433e0.f30572a.mo52r(interfaceC0037F);
        c7433e0.f30574c.remove(((C0107z) interfaceC0037F).f412m);
        if (!identityHashMap.isEmpty()) {
            m12933c();
        }
        m12934d(c7433e0);
    }

    /* renamed from: g */
    public final void m12937g(int i8, int i9) {
        for (int i10 = i9 - 1; i10 >= i8; i10--) {
            ArrayList arrayList = this.f30596b;
            C7433e0 c7433e0 = (C7433e0) arrayList.remove(i10);
            this.f30598d.remove(c7433e0.f30573b);
            int i11 = -c7433e0.f30572a.f61A.f377e.mo42o();
            for (int i12 = i10; i12 < arrayList.size(); i12++) {
                ((C7433e0) arrayList.get(i12)).f30575d += i11;
            }
            c7433e0.f30576e = true;
            if (this.f30605k) {
                m12934d(c7433e0);
            }
        }
    }
}
