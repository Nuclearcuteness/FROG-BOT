package p234b0;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p195W6.AbstractC5444k;
import p204X6.InterfaceC5668a;

/* renamed from: b0.d */
/* loaded from: classes.dex */
public abstract class AbstractC6283d implements Iterator, InterfaceC5668a {

    /* renamed from: m */
    public final AbstractC6295p[] f25445m;

    /* renamed from: n */
    public int f25446n;

    /* renamed from: o */
    public boolean f25447o = true;

    public AbstractC6283d(C6294o c6294o, AbstractC6295p[] abstractC6295pArr) {
        this.f25445m = abstractC6295pArr;
        abstractC6295pArr[0].m10870a(c6294o.f25468d, Integer.bitCount(c6294o.f25465a) * 2, 0);
        this.f25446n = 0;
        m10841a();
    }

    /* renamed from: a */
    public final void m10841a() {
        int i8 = this.f25446n;
        AbstractC6295p[] abstractC6295pArr = this.f25445m;
        AbstractC6295p abstractC6295p = abstractC6295pArr[i8];
        if (abstractC6295p.f25471o < abstractC6295p.f25470n) {
            return;
        }
        while (-1 < i8) {
            int m10842c = m10842c(i8);
            if (m10842c == -1) {
                AbstractC6295p abstractC6295p2 = abstractC6295pArr[i8];
                int i9 = abstractC6295p2.f25471o;
                Object[] objArr = abstractC6295p2.f25469m;
                if (i9 < objArr.length) {
                    int length = objArr.length;
                    abstractC6295p2.f25471o = i9 + 1;
                    m10842c = m10842c(i8);
                }
            }
            if (m10842c != -1) {
                this.f25446n = m10842c;
                return;
            }
            if (i8 > 0) {
                AbstractC6295p abstractC6295p3 = abstractC6295pArr[i8 - 1];
                int i10 = abstractC6295p3.f25471o;
                int length2 = abstractC6295p3.f25469m.length;
                abstractC6295p3.f25471o = i10 + 1;
            }
            abstractC6295pArr[i8].m10870a(C6294o.f25464e.f25468d, 0, 0);
            i8--;
        }
        this.f25447o = false;
    }

    /* renamed from: c */
    public final int m10842c(int i8) {
        AbstractC6295p[] abstractC6295pArr = this.f25445m;
        AbstractC6295p abstractC6295p = abstractC6295pArr[i8];
        int i9 = abstractC6295p.f25471o;
        if (i9 < abstractC6295p.f25470n) {
            return i8;
        }
        Object[] objArr = abstractC6295p.f25469m;
        if (i9 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i9];
        AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNodeBaseIterator>");
        C6294o c6294o = (C6294o) obj;
        if (i8 == 6) {
            AbstractC6295p abstractC6295p2 = abstractC6295pArr[i8 + 1];
            Object[] objArr2 = c6294o.f25468d;
            abstractC6295p2.m10870a(objArr2, objArr2.length, 0);
        } else {
            abstractC6295pArr[i8 + 1].m10870a(c6294o.f25468d, Integer.bitCount(c6294o.f25465a) * 2, 0);
        }
        return m10842c(i8 + 1);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f25447o;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.f25447o) {
            throw new NoSuchElementException();
        }
        Object next = this.f25445m[this.f25446n].next();
        m10841a();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
