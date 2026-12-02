package p234b0;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;
import p129P.AbstractC3489c;
import p195W6.AbstractC5433A;
import p195W6.AbstractC5444k;

/* renamed from: b0.f */
/* loaded from: classes3.dex */
public class C6285f extends AbstractC6283d {

    /* renamed from: p */
    public final C6284e f25454p;

    /* renamed from: q */
    public Object f25455q;

    /* renamed from: r */
    public boolean f25456r;

    /* renamed from: s */
    public int f25457s;

    public C6285f(C6284e c6284e, AbstractC6295p[] abstractC6295pArr) {
        super(c6284e.f25450o, abstractC6295pArr);
        this.f25454p = c6284e;
        this.f25457s = c6284e.f25452q;
    }

    /* renamed from: d */
    public final void m10845d(int i8, C6294o c6294o, Object obj, int i9) {
        int i10 = i9 * 5;
        AbstractC6295p[] abstractC6295pArr = this.f25445m;
        if (i10 <= 30) {
            int m6452c0 = 1 << AbstractC3489c.m6452c0(i8, i10);
            if (c6294o.m10854h(m6452c0)) {
                abstractC6295pArr[i9].m10870a(c6294o.f25468d, Integer.bitCount(c6294o.f25465a) * 2, c6294o.m10852f(m6452c0));
                this.f25446n = i9;
                return;
            } else {
                int m10865t = c6294o.m10865t(m6452c0);
                C6294o m10864s = c6294o.m10864s(m10865t);
                abstractC6295pArr[i9].m10870a(c6294o.f25468d, Integer.bitCount(c6294o.f25465a) * 2, m10865t);
                m10845d(i8, m10864s, obj, i9 + 1);
                return;
            }
        }
        AbstractC6295p abstractC6295p = abstractC6295pArr[i9];
        Object[] objArr = c6294o.f25468d;
        abstractC6295p.m10870a(objArr, objArr.length, 0);
        while (true) {
            AbstractC6295p abstractC6295p2 = abstractC6295pArr[i9];
            if (AbstractC5444k.m9023c(abstractC6295p2.f25469m[abstractC6295p2.f25471o], obj)) {
                this.f25446n = i9;
                return;
            } else {
                abstractC6295pArr[i9].f25471o += 2;
            }
        }
    }

    @Override // p234b0.AbstractC6283d, java.util.Iterator
    public final Object next() {
        if (this.f25454p.f25452q != this.f25457s) {
            throw new ConcurrentModificationException();
        }
        if (!this.f25447o) {
            throw new NoSuchElementException();
        }
        AbstractC6295p abstractC6295p = this.f25445m[this.f25446n];
        this.f25455q = abstractC6295p.f25469m[abstractC6295p.f25471o];
        this.f25456r = true;
        return super.next();
    }

    @Override // p234b0.AbstractC6283d, java.util.Iterator
    public final void remove() {
        if (!this.f25456r) {
            throw new IllegalStateException();
        }
        boolean z8 = this.f25447o;
        C6284e c6284e = this.f25454p;
        if (!z8) {
            AbstractC5433A.m9009c(c6284e).remove(this.f25455q);
        } else {
            if (!z8) {
                throw new NoSuchElementException();
            }
            AbstractC6295p abstractC6295p = this.f25445m[this.f25446n];
            Object obj = abstractC6295p.f25469m[abstractC6295p.f25471o];
            AbstractC5433A.m9009c(c6284e).remove(this.f25455q);
            m10845d(obj != null ? obj.hashCode() : 0, c6284e.f25450o, obj, 0);
        }
        this.f25455q = null;
        this.f25456r = false;
        this.f25457s = c6284e.f25452q;
    }
}
