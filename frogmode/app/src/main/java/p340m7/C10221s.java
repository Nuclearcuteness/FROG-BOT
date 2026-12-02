package p340m7;

import java.util.concurrent.atomic.AtomicReferenceArray;
import p357o7.C10359a;

/* renamed from: m7.s */
/* loaded from: classes.dex */
public final class C10221s {
    private volatile AtomicReferenceArray<Object> array;

    public C10221s(int i8) {
        this.array = new AtomicReferenceArray<>(i8);
    }

    /* renamed from: a */
    public final int m16331a() {
        return this.array.length();
    }

    /* renamed from: b */
    public final Object m16332b(int i8) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.array;
        if (i8 < atomicReferenceArray.length()) {
            return atomicReferenceArray.get(i8);
        }
        return null;
    }

    /* renamed from: c */
    public final void m16333c(int i8, C10359a c10359a) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.array;
        int length = atomicReferenceArray.length();
        if (i8 < length) {
            atomicReferenceArray.set(i8, c10359a);
            return;
        }
        int i9 = i8 + 1;
        int i10 = length * 2;
        if (i9 < i10) {
            i9 = i10;
        }
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(i9);
        for (int i11 = 0; i11 < length; i11++) {
            atomicReferenceArray2.set(i11, atomicReferenceArray.get(i11));
        }
        atomicReferenceArray2.set(i8, c10359a);
        this.array = atomicReferenceArray2;
    }
}
