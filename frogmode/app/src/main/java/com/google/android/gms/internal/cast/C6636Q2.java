package com.google.android.gms.internal.cast;

import java.util.Iterator;

/* renamed from: com.google.android.gms.internal.cast.Q2 */
/* loaded from: classes3.dex */
public final class C6636Q2 implements Iterator {

    /* renamed from: m */
    public final Iterator f26875m;

    public C6636Q2(C6639R2 c6639r2) {
        this.f26875m = c6639r2.f26878m.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f26875m.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return (String) this.f26875m.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
