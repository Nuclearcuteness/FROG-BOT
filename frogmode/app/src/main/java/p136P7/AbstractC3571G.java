package p136P7;

import java.util.concurrent.atomic.AtomicReference;
import p195W6.AbstractC5444k;

/* renamed from: P7.G */
/* loaded from: classes.dex */
public abstract class AbstractC3571G {

    /* renamed from: a */
    public static final C3570F f12951a = new C3570F(new byte[0], 0, 0, false, false);

    /* renamed from: b */
    public static final int f12952b;

    /* renamed from: c */
    public static final AtomicReference[] f12953c;

    static {
        int highestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f12952b = highestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[highestOneBit];
        for (int i8 = 0; i8 < highestOneBit; i8++) {
            atomicReferenceArr[i8] = new AtomicReference();
        }
        f12953c = atomicReferenceArr;
    }

    /* renamed from: a */
    public static final void m6589a(C3570F c3570f) {
        AbstractC5444k.m9028h(c3570f, "segment");
        if (c3570f.f12949f != null || c3570f.f12950g != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (c3570f.f12947d) {
            return;
        }
        AtomicReference atomicReference = f12953c[(int) (Thread.currentThread().getId() & (f12952b - 1))];
        C3570F c3570f2 = f12951a;
        C3570F c3570f3 = (C3570F) atomicReference.getAndSet(c3570f2);
        if (c3570f3 == c3570f2) {
            return;
        }
        int i8 = c3570f3 != null ? c3570f3.f12946c : 0;
        if (i8 >= 65536) {
            atomicReference.set(c3570f3);
            return;
        }
        c3570f.f12949f = c3570f3;
        c3570f.f12945b = 0;
        c3570f.f12946c = i8 + 8192;
        atomicReference.set(c3570f);
    }

    /* renamed from: b */
    public static final C3570F m6590b() {
        AtomicReference atomicReference = f12953c[(int) (Thread.currentThread().getId() & (f12952b - 1))];
        C3570F c3570f = f12951a;
        C3570F c3570f2 = (C3570F) atomicReference.getAndSet(c3570f);
        if (c3570f2 == c3570f) {
            return new C3570F();
        }
        if (c3570f2 == null) {
            atomicReference.set(null);
            return new C3570F();
        }
        atomicReference.set(c3570f2.f12949f);
        c3570f2.f12949f = null;
        c3570f2.f12946c = 0;
        return c3570f2;
    }
}
