package p384s;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import p195W6.AbstractC5443j;
import p195W6.AbstractC5444k;
import p204X6.InterfaceC5668a;
import p204X6.InterfaceC5673f;
import p243c0.C6445c;

/* renamed from: s.B */
/* loaded from: classes.dex */
public final class C10811B implements InterfaceC5673f, Set, InterfaceC5668a {

    /* renamed from: m */
    public final /* synthetic */ C10812C f46012m;

    /* renamed from: n */
    public final /* synthetic */ C10812C f46013n;

    public C10811B(C10812C c10812c) {
        this.f46013n = c10812c;
        this.f46012m = c10812c;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        return this.f46013n.m17351a(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        AbstractC5444k.m9028h(collection, "elements");
        C10812C c10812c = this.f46013n;
        int i8 = c10812c.f46017d;
        for (Object obj : collection) {
            c10812c.f46015b[c10812c.m17354d(obj)] = obj;
        }
        return i8 != c10812c.f46017d;
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f46013n.m17352b();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f46012m.m17353c(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        AbstractC5444k.m9028h(collection, "elements");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.f46012m.m17353c(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f46012m.m17357g();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new C6445c(this.f46013n);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        return this.f46013n.m17360j(obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0093, code lost:
    
        if (((r5 & ((~r5) << 6)) & r12) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0095, code lost:
    
        r14 = -1;
     */
    @Override // java.util.Set, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean removeAll(Collection collection) {
        int i8;
        int i9;
        AbstractC5444k.m9028h(collection, "elements");
        C10812C c10812c = this.f46013n;
        int i10 = c10812c.f46017d;
        Iterator it = collection.iterator();
        while (true) {
            int i11 = 1;
            int i12 = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next != null) {
                c10812c.getClass();
                i8 = next.hashCode();
            } else {
                i8 = 0;
            }
            int i13 = i8 * (-862048943);
            int i14 = i13 ^ (i13 << 16);
            int i15 = i14 & 127;
            int i16 = c10812c.f46016c;
            int i17 = (i14 >>> 7) & i16;
            while (true) {
                long[] jArr = c10812c.f46014a;
                int i18 = i17 >> 3;
                int i19 = (i17 & 7) << 3;
                int i20 = i12;
                long j8 = (((-i19) >> 63) & (jArr[i18 + i11] << (64 - i19))) | (jArr[i18] >>> i19);
                long j9 = (i15 * 72340172838076673L) ^ j8;
                long j10 = -9187201950435737472L;
                long j11 = (~j9) & (j9 - 72340172838076673L) & (-9187201950435737472L);
                while (true) {
                    if (j11 == 0) {
                        break;
                    }
                    i9 = ((Long.numberOfTrailingZeros(j11) >> 3) + i17) & i16;
                    long j12 = j10;
                    if (AbstractC5444k.m9023c(c10812c.f46015b[i9], next)) {
                        break;
                    }
                    j11 &= j11 - 1;
                    j10 = j12;
                }
                i12 = i20 + 8;
                i17 = (i17 + i12) & i16;
                i11 = 1;
            }
            if (i9 >= 0) {
                c10812c.m17361k(i9);
            }
        }
        return i10 != c10812c.f46017d;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        AbstractC5444k.m9028h(collection, "elements");
        C10812C c10812c = this.f46013n;
        long[] jArr = c10812c.f46014a;
        int length = jArr.length - 2;
        if (length < 0) {
            return false;
        }
        int i8 = 0;
        boolean z8 = false;
        while (true) {
            long j8 = jArr[i8];
            if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i9 = 8 - ((~(i8 - length)) >>> 31);
                for (int i10 = 0; i10 < i9; i10++) {
                    if ((255 & j8) < 128) {
                        int i11 = (i8 << 3) + i10;
                        if (!collection.contains(c10812c.f46015b[i11])) {
                            c10812c.m17361k(i11);
                            z8 = true;
                        }
                    }
                    j8 >>= 8;
                }
                if (i9 != 8) {
                    return z8;
                }
            }
            if (i8 == length) {
                return z8;
            }
            i8++;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f46012m.f46017d;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return AbstractC5443j.m9019a(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        AbstractC5444k.m9028h(objArr, "array");
        return AbstractC5443j.m9020b(this, objArr);
    }
}
