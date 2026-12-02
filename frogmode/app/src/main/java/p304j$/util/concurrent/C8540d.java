package p304j$.util.concurrent;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: j$.util.concurrent.d */
/* loaded from: classes2.dex */
public final class C8540d extends AbstractC8537a implements Iterator {
    @Override // java.util.Iterator
    public final Object next() {
        C8547k c8547k = this.f36495b;
        if (c8547k == null) {
            throw new NoSuchElementException();
        }
        Object obj = c8547k.f36487b;
        Object obj2 = c8547k.f36488c;
        this.f36475j = c8547k;
        m14437a();
        return new C8546j(obj, obj2, this.f36474i);
    }
}
