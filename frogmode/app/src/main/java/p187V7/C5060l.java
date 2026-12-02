package p187V7;

import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import p020C2.C0445e;
import p091K4.C2081G3;
import p153R7.AbstractC4002a;
import p169T7.AbstractC4587d;
import p178U7.AbstractC4814i;
import p178U7.C4806a;
import p178U7.C4812g;
import p188W.AbstractC5147m;
import p196W7.C5470F;
import p196W7.C5472G;
import p304j$.lang.Iterable;
import p304j$.util.Collection;
import p304j$.util.Spliterator;
import p304j$.util.Spliterators;
import p304j$.util.function.Predicate$CC;
import p304j$.util.stream.Collectors;

/* renamed from: V7.l */
/* loaded from: classes.dex */
public class C5060l extends AbstractC5065q implements Iterable, Iterable {

    /* renamed from: s */
    public static final List f20475s = Collections.EMPTY_LIST;

    /* renamed from: t */
    public static final C5059k f20476t = new C5059k(0);

    /* renamed from: u */
    public static final String f20477u;

    /* renamed from: p */
    public final C5472G f20478p;

    /* renamed from: q */
    public C5059k f20479q;

    /* renamed from: r */
    public C5051c f20480r;

    static {
        Pattern.compile("\\s+");
        f20477u = "/baseUri";
    }

    public C5060l(C5472G c5472g, String str, C5051c c5051c) {
        AbstractC4587d.m7631I(c5472g);
        this.f20479q = f20476t;
        this.f20480r = c5051c;
        this.f20478p = c5472g;
        if (AbstractC4814i.m7974g(str)) {
            return;
        }
        m8290M(str);
    }

    /* renamed from: S */
    public static void m8253S(StringBuilder sb, C5072x c5072x) {
        String S7 = c5072x.m8281S();
        C5060l c5060l = c5072x.f20497m;
        if (AbstractC5147m.m8426E(c5060l)) {
            int i8 = 0;
            while (!c5060l.f20478p.m9055j()) {
                c5060l = c5060l.f20497m;
                i8++;
                if (i8 < 6 && c5060l != null) {
                }
            }
            sb.append(S7);
        }
        if (!(c5072x instanceof C5052d)) {
            AbstractC4814i.m7969b(S7, sb, C5072x.m8310U(sb));
            return;
        }
        sb.append(S7);
    }

    @Override // p187V7.AbstractC5065q
    /* renamed from: A */
    public final String mo8254A() {
        return (String) Collection.EL.stream(this.f20479q).map(new C4812g(2)).collect(AbstractC4814i.m7979l(""));
    }

    @Override // p187V7.AbstractC5065q
    /* renamed from: B */
    public final String mo8255B() {
        return this.f20478p.m9054i();
    }

    @Override // p187V7.AbstractC5065q
    /* renamed from: D */
    public void mo8239D(C4806a c4806a, C5055g c5055g) {
        int m8244b = c5055g.m8244b();
        C5472G c5472g = this.f20478p;
        String m7963f = m8244b == 2 ? C4806a.m7963f(c5472g.m9047b()) : c5472g.m9047b();
        c4806a.m7964a('<').m7965b(m7963f);
        C5051c c5051c = this.f20480r;
        if (c5051c != null) {
            c5051c.m8232n(c4806a, c5055g);
        }
        if (!this.f20479q.isEmpty()) {
            c4806a.m7964a('>');
            return;
        }
        int m8244b2 = c5055g.m8244b();
        C5472G c5472g2 = this.f20478p;
        boolean z8 = m8244b2 == 2 || !c5472g2.m9053h().equals("http://www.w3.org/1999/xhtml");
        if (z8 && (c5472g2.m9048c(32) || (c5472g2.m9051f() && (c5472g2.m9050e() || c5472g2.m9052g())))) {
            c4806a.m7965b(" />");
        } else if (z8 || !c5472g2.m9050e()) {
            c4806a.m7965b("></").m7965b(m7963f).m7964a('>');
        } else {
            c4806a.m7964a('>');
        }
    }

    @Override // p187V7.AbstractC5065q
    /* renamed from: F */
    public final C5060l mo8256F() {
        return this.f20497m;
    }

    /* renamed from: Q */
    public final void m8257Q(AbstractC5065q abstractC5065q) {
        AbstractC4587d.m7631I(abstractC5065q);
        m8287J(abstractC5065q);
        mo8273q();
        this.f20479q.add(abstractC5065q);
        abstractC5065q.m8291N(this.f20479q.size() - 1);
    }

    /* renamed from: R */
    public final C5060l m8258R(String str) {
        String m9053h = this.f20478p.m9053h();
        C5470F m7184z = AbstractC4002a.m7184z(this);
        C5060l c5060l = new C5060l(m7184z.m9045c().m9075r(str, m9053h, m7184z.m9044b()), mo8269k(), null);
        m8257Q(c5060l);
        return c5060l;
    }

    /* renamed from: T */
    public final List m8259T() {
        List list;
        Integer num;
        C5051c c5051c = this.f20480r;
        if (c5051c == null || !c5051c.m8231m()) {
            return null;
        }
        Map m8237u = this.f20480r.m8237u();
        WeakReference weakReference = (WeakReference) m8237u.get("jsoup.childEls");
        if (weakReference == null || (list = (List) weakReference.get()) == null || (num = (Integer) m8237u.get("jsoup.childElsMod")) == null || num.intValue() != this.f20479q.m8252b()) {
            return null;
        }
        return list;
    }

    /* renamed from: U */
    public final List m8260U() {
        List m8259T;
        if (this.f20479q.size() == 0) {
            return f20475s;
        }
        synchronized (this.f20479q) {
            try {
                m8259T = m8259T();
                if (m8259T == null) {
                    m8259T = m8262X(C5060l.class);
                    Map m8237u = mo8268j().m8237u();
                    m8237u.put("jsoup.childEls", new WeakReference(m8259T));
                    m8237u.put("jsoup.childElsMod", Integer.valueOf(this.f20479q.m8252b()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return m8259T;
    }

    @Override // p187V7.AbstractC5065q
    /* renamed from: V, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public C5060l mo8241n() {
        return (C5060l) super.mo8241n();
    }

    /* renamed from: W */
    public final int m8261W() {
        C5060l c5060l = this.f20497m;
        if (c5060l == null) {
            return 0;
        }
        List m8260U = c5060l.m8260U();
        int size = m8260U.size();
        for (int i8 = 0; i8 < size; i8++) {
            if (m8260U.get(i8) == this) {
                return i8;
            }
        }
        return 0;
    }

    /* renamed from: X */
    public final List m8262X(final Class cls) {
        return (List) Collection.EL.stream(this.f20479q).filter(new Predicate() { // from class: V7.j
            public final /* synthetic */ Predicate and(Predicate predicate) {
                return Predicate$CC.$default$and(this, predicate);
            }

            public final /* synthetic */ Predicate negate() {
                return Predicate$CC.$default$negate(this);
            }

            /* renamed from: or */
            public final /* synthetic */ Predicate m8250or(Predicate predicate) {
                return Predicate$CC.$default$or(this, predicate);
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return cls.isInstance((AbstractC5065q) obj);
            }
        }).map(new C2081G3(4, cls)).collect(Collectors.collectingAndThen(Collectors.toList(), new C4812g(1)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: Y */
    public final C5060l m8263Y() {
        int size = this.f20479q.size();
        for (int i8 = 0; i8 < size; i8++) {
            AbstractC5065q abstractC5065q = (AbstractC5065q) this.f20479q.get(i8);
            if (abstractC5065q instanceof C5060l) {
                return (C5060l) abstractC5065q;
            }
        }
        return null;
    }

    /* renamed from: Z */
    public final void m8264Z(List list) {
        AbstractC4587d.m7632J(list, "Children collection to be inserted must not be null.");
        int size = this.f20479q.size();
        AbstractC4587d.m7624B("Insert position out of bounds.", size >= 0);
        m8294b(size, (AbstractC5065q[]) list.toArray(new AbstractC5065q[0]));
    }

    /* renamed from: a0 */
    public void mo8265a0(C4806a c4806a, C5055g c5055g) {
        if (this.f20479q.isEmpty()) {
            return;
        }
        C4806a m7965b = c4806a.m7965b("</");
        int m8244b = c5055g.m8244b();
        C5472G c5472g = this.f20478p;
        m7965b.m7965b(m8244b == 2 ? C4806a.m7963f(c5472g.m9047b()) : c5472g.m9047b()).m7964a('>');
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b0 */
    public final String m8266b0() {
        StringBuilder m7970c = AbstractC4814i.m7970c();
        for (int i8 = 0; i8 < this.f20479q.size(); i8++) {
            AbstractC5065q abstractC5065q = (AbstractC5065q) this.f20479q.get(i8);
            if (abstractC5065q instanceof C5072x) {
                m8253S(m7970c, (C5072x) abstractC5065q);
            } else if (abstractC5065q.m8298v("br") && !C5072x.m8310U(m7970c)) {
                m7970c.append(" ");
            }
        }
        return AbstractC4814i.m7980m(m7970c).trim();
    }

    /* renamed from: c0 */
    public final String m8267c0() {
        StringBuilder m7970c = AbstractC4814i.m7970c();
        new C0445e(28, m7970c).m1065K(this);
        return AbstractC4814i.m7980m(m7970c).trim();
    }

    @Override // java.lang.Iterable, p304j$.lang.Iterable
    public final void forEach(Consumer consumer) {
        AbstractC4002a.m7157H(this, C5060l.class).forEach(consumer);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C5066r(this, C5060l.class);
    }

    @Override // p187V7.AbstractC5065q
    /* renamed from: j */
    public final C5051c mo8268j() {
        if (this.f20480r == null) {
            this.f20480r = new C5051c();
        }
        return this.f20480r;
    }

    @Override // p187V7.AbstractC5065q
    /* renamed from: k */
    public final String mo8269k() {
        String str;
        C5060l c5060l = this;
        while (true) {
            if (c5060l == null) {
                str = null;
                break;
            }
            C5051c c5051c = c5060l.f20480r;
            if (c5051c != null) {
                String str2 = f20477u;
                if (c5051c.m8230l(str2)) {
                    str = c5060l.f20480r.m8228j(str2);
                    break;
                }
            }
            c5060l = c5060l.f20497m;
        }
        return str != null ? str : "";
    }

    @Override // p187V7.AbstractC5065q
    /* renamed from: l */
    public final int mo8270l() {
        return this.f20479q.size();
    }

    @Override // p187V7.AbstractC5065q
    /* renamed from: o */
    public final AbstractC5065q mo8271o(AbstractC5065q abstractC5065q) {
        C5060l c5060l = (C5060l) super.mo8271o(abstractC5065q);
        C5059k c5059k = new C5059k(this.f20479q.size());
        c5060l.f20479q = c5059k;
        c5059k.addAll(this.f20479q);
        C5051c c5051c = this.f20480r;
        if (c5051c != null) {
            C5051c clone = c5051c.clone();
            c5060l.f20480r = clone;
            clone.m8238v(null, "jsoup.childEls");
        }
        return c5060l;
    }

    @Override // p187V7.AbstractC5065q
    /* renamed from: p */
    public final void mo8272p(String str) {
        mo8268j().m8235s(f20477u, str);
    }

    @Override // p187V7.AbstractC5065q
    /* renamed from: q */
    public final List mo8273q() {
        if (this.f20479q == f20476t) {
            this.f20479q = new C5059k(4);
        }
        return this.f20479q;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Spliterator spliterator() {
        p304j$.util.Spliterator spliteratorUnknownSize;
        spliteratorUnknownSize = Spliterators.spliteratorUnknownSize(iterator(), 0);
        return Spliterator.Wrapper.convert(spliteratorUnknownSize);
    }

    @Override // p187V7.AbstractC5065q
    /* renamed from: u */
    public final boolean mo8274u() {
        return this.f20480r != null;
    }

    @Override // p187V7.AbstractC5065q
    /* renamed from: y */
    public String mo8242y() {
        return this.f20478p.m9047b();
    }

    @Override // java.lang.Iterable, p304j$.lang.Iterable, p304j$.util.List, p304j$.util.Collection
    public final /* synthetic */ p304j$.util.Spliterator spliterator() {
        p304j$.util.Spliterator spliteratorUnknownSize;
        spliteratorUnknownSize = Spliterators.spliteratorUnknownSize(iterator(), 0);
        return spliteratorUnknownSize;
    }
}
