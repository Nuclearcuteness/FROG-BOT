package p234b0;

import java.util.Iterator;
import p050F6.AbstractC1139h;

/* renamed from: b0.i */
/* loaded from: classes3.dex */
public final class C6288i extends AbstractC1139h {

    /* renamed from: m */
    public final C6284e f25460m;

    public C6288i(C6284e c6284e) {
        this.f25460m = c6284e;
    }

    @Override // p050F6.AbstractC1139h
    /* renamed from: a */
    public final int mo2245a() {
        C6284e c6284e = this.f25460m;
        c6284e.getClass();
        return c6284e.f25453r;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f25460m.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f25460m.containsValue(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        AbstractC6295p[] abstractC6295pArr = new AbstractC6295p[8];
        for (int i8 = 0; i8 < 8; i8++) {
            abstractC6295pArr[i8] = new C6297r(1);
        }
        return new C6287h(this.f25460m, abstractC6295pArr);
    }
}
