package p188W;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import p093K6.InterfaceC2723j;
import p195W6.AbstractC5433A;
import p195W6.AbstractC5444k;
import p261e0.C6928a;
import p261e0.C6932e;

/* renamed from: W.o */
/* loaded from: classes.dex */
public final class C5151o extends AbstractC5161t {

    /* renamed from: a */
    public final int f20705a;

    /* renamed from: b */
    public final boolean f20706b;

    /* renamed from: c */
    public final boolean f20707c;

    /* renamed from: d */
    public HashSet f20708d;

    /* renamed from: e */
    public final LinkedHashSet f20709e = new LinkedHashSet();

    /* renamed from: f */
    public final C5136g0 f20710f = AbstractC5157r.m8564S(C6932e.f27770p, C5112U.f20649p);

    /* renamed from: g */
    public final /* synthetic */ C5155q f20711g;

    public C5151o(C5155q c5155q, int i8, boolean z8, boolean z9, C5112U c5112u) {
        this.f20711g = c5155q;
        this.f20705a = i8;
        this.f20706b = z8;
        this.f20707c = z9;
    }

    @Override // p188W.AbstractC5161t
    /* renamed from: a */
    public final void mo8458a(C5165v c5165v, C6928a c6928a) {
        this.f20711g.f20742b.mo8458a(c5165v, c6928a);
    }

    @Override // p188W.AbstractC5161t
    /* renamed from: b */
    public final void mo8459b() {
        C5155q c5155q = this.f20711g;
        c5155q.f20766z--;
    }

    @Override // p188W.AbstractC5161t
    /* renamed from: c */
    public final boolean mo8460c() {
        return this.f20711g.f20742b.mo8460c();
    }

    @Override // p188W.AbstractC5161t
    /* renamed from: d */
    public final boolean mo8461d() {
        return this.f20706b;
    }

    @Override // p188W.AbstractC5161t
    /* renamed from: e */
    public final boolean mo8462e() {
        return this.f20707c;
    }

    @Override // p188W.AbstractC5161t
    /* renamed from: f */
    public final InterfaceC5142j0 mo8463f() {
        return (InterfaceC5142j0) this.f20710f.getValue();
    }

    @Override // p188W.AbstractC5161t
    /* renamed from: g */
    public final int mo8464g() {
        return this.f20705a;
    }

    @Override // p188W.AbstractC5161t
    /* renamed from: h */
    public final InterfaceC2723j mo8465h() {
        return this.f20711g.f20742b.mo8465h();
    }

    @Override // p188W.AbstractC5161t
    /* renamed from: i */
    public final void mo8466i(C5165v c5165v) {
        C5155q c5155q = this.f20711g;
        c5155q.f20742b.mo8466i(c5155q.f20747g);
        c5155q.f20742b.mo8466i(c5165v);
    }

    @Override // p188W.AbstractC5161t
    /* renamed from: j */
    public final void mo8467j(Set set) {
        HashSet hashSet = this.f20708d;
        if (hashSet == null) {
            hashSet = new HashSet();
            this.f20708d = hashSet;
        }
        hashSet.add(set);
    }

    @Override // p188W.AbstractC5161t
    /* renamed from: k */
    public final void mo8468k(C5155q c5155q) {
        this.f20709e.add(c5155q);
    }

    @Override // p188W.AbstractC5161t
    /* renamed from: l */
    public final void mo8469l(C5165v c5165v) {
        this.f20711g.f20742b.mo8469l(c5165v);
    }

    @Override // p188W.AbstractC5161t
    /* renamed from: m */
    public final void mo8470m() {
        this.f20711g.f20766z++;
    }

    @Override // p188W.AbstractC5161t
    /* renamed from: n */
    public final void mo8471n(C5155q c5155q) {
        HashSet hashSet = this.f20708d;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                Set set = (Set) it.next();
                AbstractC5444k.m9026f(c5155q, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
                set.remove(c5155q.f20743c);
            }
        }
        LinkedHashSet linkedHashSet = this.f20709e;
        AbstractC5433A.m9007a(linkedHashSet);
        linkedHashSet.remove(c5155q);
    }

    @Override // p188W.AbstractC5161t
    /* renamed from: o */
    public final void mo8472o(C5165v c5165v) {
        this.f20711g.f20742b.mo8472o(c5165v);
    }

    /* renamed from: p */
    public final void m8473p() {
        LinkedHashSet<C5155q> linkedHashSet = this.f20709e;
        if (linkedHashSet.isEmpty()) {
            return;
        }
        HashSet hashSet = this.f20708d;
        if (hashSet != null) {
            for (C5155q c5155q : linkedHashSet) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((Set) it.next()).remove(c5155q.f20743c);
                }
            }
        }
        linkedHashSet.clear();
    }
}
