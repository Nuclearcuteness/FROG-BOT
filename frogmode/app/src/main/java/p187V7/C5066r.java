package p187V7;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p169T7.AbstractC4587d;

/* renamed from: V7.r */
/* loaded from: classes3.dex */
public final class C5066r implements Iterator {

    /* renamed from: m */
    public AbstractC5065q f20499m;

    /* renamed from: n */
    public AbstractC5065q f20500n;

    /* renamed from: o */
    public AbstractC5065q f20501o;

    /* renamed from: p */
    public AbstractC5065q f20502p;

    /* renamed from: q */
    public AbstractC5065q f20503q;

    /* renamed from: r */
    public final Class f20504r;

    public C5066r(AbstractC5065q abstractC5065q, Class cls) {
        AbstractC4587d.m7631I(abstractC5065q);
        this.f20504r = cls;
        if (cls.isInstance(abstractC5065q)) {
            this.f20500n = abstractC5065q;
        }
        this.f20501o = abstractC5065q;
        this.f20502p = abstractC5065q;
        this.f20499m = abstractC5065q;
        this.f20503q = abstractC5065q.mo8256F();
    }

    /* renamed from: a */
    public final void m8302a() {
        AbstractC5065q abstractC5065q;
        if (this.f20500n != null) {
            return;
        }
        if (this.f20503q != null && this.f20501o.f20497m == null) {
            this.f20501o = this.f20502p;
        }
        AbstractC5065q abstractC5065q2 = this.f20501o;
        loop0: while (true) {
            abstractC5065q = null;
            if (abstractC5065q2.mo8270l() > 0) {
                abstractC5065q2 = (AbstractC5065q) abstractC5065q2.mo8273q().get(0);
            } else {
                AbstractC5065q abstractC5065q3 = this.f20499m;
                abstractC5065q3.getClass();
                if (abstractC5065q3 == abstractC5065q2) {
                    abstractC5065q2 = null;
                } else if (abstractC5065q2.m8300x() != null) {
                    abstractC5065q2 = abstractC5065q2.m8300x();
                } else {
                    do {
                        abstractC5065q2 = abstractC5065q2.mo8256F();
                        if (abstractC5065q2 == null) {
                            break loop0;
                        }
                        AbstractC5065q abstractC5065q4 = this.f20499m;
                        abstractC5065q4.getClass();
                        if (abstractC5065q4 == abstractC5065q2) {
                            break loop0;
                        }
                    } while (abstractC5065q2.m8300x() == null);
                    abstractC5065q2 = abstractC5065q2.m8300x();
                }
            }
            if (abstractC5065q2 == null) {
                break;
            } else if (this.f20504r.isInstance(abstractC5065q2)) {
                abstractC5065q = abstractC5065q2;
                break;
            }
        }
        this.f20500n = abstractC5065q;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        m8302a();
        return this.f20500n != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        m8302a();
        AbstractC5065q abstractC5065q = this.f20500n;
        if (abstractC5065q == null) {
            throw new NoSuchElementException();
        }
        this.f20502p = this.f20501o;
        this.f20501o = abstractC5065q;
        this.f20503q = abstractC5065q.mo8256F();
        this.f20500n = null;
        return abstractC5065q;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f20501o.m8286H();
    }
}
