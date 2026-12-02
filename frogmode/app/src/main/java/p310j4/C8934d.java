package p310j4;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p050F6.AbstractC1153v;
import p050F6.C1144m;
import p136P7.AbstractC3594p;
import p136P7.C3565A;
import p136P7.C3593o;
import p136P7.C3600v;
import p136P7.C3601w;
import p136P7.InterfaceC3573I;
import p136P7.InterfaceC3575K;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5458y;

/* renamed from: j4.d */
/* loaded from: classes.dex */
public final class C8934d extends AbstractC3594p {

    /* renamed from: b */
    public final C3601w f37442b;

    public C8934d(C3601w c3601w) {
        AbstractC5444k.m9028h(c3601w, "delegate");
        this.f37442b = c3601w;
    }

    @Override // p136P7.AbstractC3594p
    /* renamed from: a */
    public final void mo6616a(C3565A c3565a) {
        AbstractC5444k.m9028h(c3565a, "path");
        this.f37442b.mo6616a(c3565a);
    }

    @Override // p136P7.AbstractC3594p
    /* renamed from: d */
    public final List mo6617d(C3565A c3565a) {
        AbstractC5444k.m9028h(c3565a, "dir");
        List<C3565A> mo6617d = this.f37442b.mo6617d(c3565a);
        ArrayList arrayList = new ArrayList();
        for (C3565A c3565a2 : mo6617d) {
            AbstractC5444k.m9028h(c3565a2, "path");
            arrayList.add(c3565a2);
        }
        AbstractC1153v.m2356s0(arrayList);
        return arrayList;
    }

    @Override // p136P7.AbstractC3594p
    /* renamed from: f */
    public final C3593o mo6618f(C3565A c3565a) {
        AbstractC5444k.m9028h(c3565a, "path");
        C3593o mo6618f = this.f37442b.mo6618f(c3565a);
        if (mo6618f == null) {
            return null;
        }
        C3565A c3565a2 = mo6618f.f13001c;
        if (c3565a2 == null) {
            return mo6618f;
        }
        Map map = mo6618f.f13006h;
        AbstractC5444k.m9028h(map, "extras");
        return new C3593o(mo6618f.f12999a, mo6618f.f13000b, c3565a2, mo6618f.f13002d, mo6618f.f13003e, mo6618f.f13004f, mo6618f.f13005g, map);
    }

    @Override // p136P7.AbstractC3594p
    /* renamed from: g */
    public final C3600v mo6619g(C3565A c3565a) {
        return this.f37442b.mo6619g(c3565a);
    }

    @Override // p136P7.AbstractC3594p
    /* renamed from: h */
    public final InterfaceC3573I mo6620h(C3565A c3565a) {
        C3593o mo6618f;
        C3565A m6550b = c3565a.m6550b();
        if (m6550b != null) {
            C1144m c1144m = new C1144m();
            while (m6550b != null && !m6681c(m6550b)) {
                c1144m.addFirst(m6550b);
                m6550b = m6550b.m6550b();
            }
            Iterator<E> it = c1144m.iterator();
            while (it.hasNext()) {
                C3565A c3565a2 = (C3565A) it.next();
                AbstractC5444k.m9028h(c3565a2, "dir");
                C3601w c3601w = this.f37442b;
                c3601w.getClass();
                if (!c3565a2.m6553e().mkdir() && ((mo6618f = c3601w.mo6618f(c3565a2)) == null || !mo6618f.f13000b)) {
                    throw new IOException("failed to create directory: " + c3565a2);
                }
            }
        }
        return this.f37442b.mo6620h(c3565a);
    }

    @Override // p136P7.AbstractC3594p
    /* renamed from: i */
    public final InterfaceC3575K mo6621i(C3565A c3565a) {
        AbstractC5444k.m9028h(c3565a, "file");
        return this.f37442b.mo6621i(c3565a);
    }

    /* renamed from: j */
    public final void m14892j(C3565A c3565a, C3565A c3565a2) {
        AbstractC5444k.m9028h(c3565a, "source");
        AbstractC5444k.m9028h(c3565a2, "target");
        this.f37442b.mo6688j(c3565a, c3565a2);
    }

    public final String toString() {
        return AbstractC5458y.m9035a(C8934d.class).m9017c() + '(' + this.f37442b + ')';
    }
}
