package com.google.android.gms.internal.cast;

import java.util.NoSuchElementException;

/* renamed from: com.google.android.gms.internal.cast.O */
/* loaded from: classes3.dex */
public final class C6625O extends AbstractC6668Z {

    /* renamed from: m */
    public boolean f26867m;

    /* renamed from: n */
    public final /* synthetic */ Object f26868n;

    public C6625O(Object obj) {
        this.f26868n = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f26867m;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f26867m) {
            throw new NoSuchElementException();
        }
        this.f26867m = true;
        return this.f26868n;
    }
}
