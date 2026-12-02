package p304j$.util.concurrent;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: j$.util.concurrent.h */
/* loaded from: classes2.dex */
public final class C8544h extends AbstractC8537a implements Iterator, Enumeration {

    /* renamed from: k */
    public final /* synthetic */ int f36480k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8544h(C8547k[] c8547kArr, int i8, int i9, ConcurrentHashMap concurrentHashMap, int i10) {
        super(c8547kArr, i8, i9, concurrentHashMap);
        this.f36480k = i10;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f36480k) {
            case 0:
                C8547k c8547k = this.f36495b;
                if (c8547k == null) {
                    throw new NoSuchElementException();
                }
                this.f36475j = c8547k;
                m14437a();
                return c8547k.f36487b;
            default:
                C8547k c8547k2 = this.f36495b;
                if (c8547k2 == null) {
                    throw new NoSuchElementException();
                }
                Object obj = c8547k2.f36488c;
                this.f36475j = c8547k2;
                m14437a();
                return obj;
        }
    }

    @Override // java.util.Enumeration
    public final Object nextElement() {
        switch (this.f36480k) {
        }
        return next();
    }
}
