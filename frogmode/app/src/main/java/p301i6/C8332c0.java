package p301i6;

import java.util.NoSuchElementException;

/* renamed from: i6.c0 */
/* loaded from: classes3.dex */
public final class C8332c0 extends AbstractC8303B0 {

    /* renamed from: m */
    public final Object f35938m;

    /* renamed from: n */
    public boolean f35939n;

    public C8332c0(Object obj) {
        this.f35938m = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f35939n;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f35939n) {
            throw new NoSuchElementException();
        }
        this.f35939n = true;
        return this.f35938m;
    }
}
