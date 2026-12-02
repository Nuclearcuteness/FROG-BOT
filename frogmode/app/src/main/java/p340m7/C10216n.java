package p340m7;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p271f3.AbstractC7166j;

/* renamed from: m7.n */
/* loaded from: classes.dex */
public final class C10216n {

    /* renamed from: e */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f43600e = AtomicReferenceFieldUpdater.newUpdater(C10216n.class, Object.class, "_next$volatile");

    /* renamed from: f */
    public static final /* synthetic */ AtomicLongFieldUpdater f43601f = AtomicLongFieldUpdater.newUpdater(C10216n.class, "_state$volatile");

    /* renamed from: g */
    public static final C10225w f43602g = new C10225w("REMOVE_FROZEN");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;

    /* renamed from: a */
    public final int f43603a;

    /* renamed from: b */
    public final boolean f43604b;

    /* renamed from: c */
    public final int f43605c;

    /* renamed from: d */
    public final /* synthetic */ AtomicReferenceArray f43606d;

    public C10216n(int i8, boolean z8) {
        this.f43603a = i8;
        this.f43604b = z8;
        int i9 = i8 - 1;
        this.f43605c = i9;
        this.f43606d = new AtomicReferenceArray(i8);
        if (i9 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i8 & i9) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    /* renamed from: a */
    public final int m16327a(Runnable runnable) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f43601f;
            long j8 = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j8) != 0) {
                return (2305843009213693952L & j8) != 0 ? 2 : 1;
            }
            int i8 = (int) (1073741823 & j8);
            int i9 = (int) ((1152921503533105152L & j8) >> 30);
            int i10 = this.f43605c;
            if (((i9 + 2) & i10) == (i8 & i10)) {
                return 1;
            }
            AtomicReferenceArray atomicReferenceArray = this.f43606d;
            if (!this.f43604b && atomicReferenceArray.get(i9 & i10) != null) {
                int i11 = this.f43603a;
                if (i11 < 1024 || ((i9 - i8) & 1073741823) > (i11 >> 1)) {
                    return 1;
                }
            } else if (atomicLongFieldUpdater.compareAndSet(this, j8, ((-1152921503533105153L) & j8) | (((i9 + 1) & 1073741823) << 30))) {
                atomicReferenceArray.set(i9 & i10, runnable);
                C10216n c10216n = this;
                while ((atomicLongFieldUpdater.get(c10216n) & 1152921504606846976L) != 0) {
                    c10216n = c10216n.m16329c();
                    AtomicReferenceArray atomicReferenceArray2 = c10216n.f43606d;
                    int i12 = c10216n.f43605c & i9;
                    Object obj = atomicReferenceArray2.get(i12);
                    if ((obj instanceof C10215m) && ((C10215m) obj).f43599a == i9) {
                        atomicReferenceArray2.set(i12, runnable);
                    } else {
                        c10216n = null;
                    }
                    if (c10216n == null) {
                        return 0;
                    }
                }
                return 0;
            }
        }
    }

    /* renamed from: b */
    public final boolean m16328b() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j8;
        do {
            atomicLongFieldUpdater = f43601f;
            j8 = atomicLongFieldUpdater.get(this);
            if ((j8 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j8) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j8, 2305843009213693952L | j8));
        return true;
    }

    /* renamed from: c */
    public final C10216n m16329c() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j8;
        C10216n c10216n;
        while (true) {
            atomicLongFieldUpdater = f43601f;
            j8 = atomicLongFieldUpdater.get(this);
            if ((j8 & 1152921504606846976L) != 0) {
                c10216n = this;
                break;
            }
            long j9 = 1152921504606846976L | j8;
            c10216n = this;
            if (atomicLongFieldUpdater.compareAndSet(c10216n, j8, j9)) {
                j8 = j9;
                break;
            }
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f43600e;
            C10216n c10216n2 = (C10216n) atomicReferenceFieldUpdater.get(this);
            if (c10216n2 != null) {
                return c10216n2;
            }
            C10216n c10216n3 = new C10216n(c10216n.f43603a * 2, c10216n.f43604b);
            int i8 = (int) (1073741823 & j8);
            int i9 = (int) ((1152921503533105152L & j8) >> 30);
            while (true) {
                int i10 = c10216n.f43605c;
                int i11 = i8 & i10;
                if (i11 != (i10 & i9)) {
                    Object obj = c10216n.f43606d.get(i11);
                    if (obj == null) {
                        obj = new C10215m(i8);
                    }
                    c10216n3.f43606d.set(c10216n3.f43605c & i8, obj);
                    i8++;
                }
            }
            atomicLongFieldUpdater.set(c10216n3, (-1152921504606846977L) & j8);
            AbstractC7166j.m12526t(atomicReferenceFieldUpdater, this, c10216n3);
        }
    }

    /* renamed from: d */
    public final Object m16330d() {
        C10216n c10216n = this;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f43601f;
            long j8 = atomicLongFieldUpdater.get(c10216n);
            if ((j8 & 1152921504606846976L) != 0) {
                return f43602g;
            }
            int i8 = (int) (j8 & 1073741823);
            int i9 = c10216n.f43605c;
            int i10 = ((int) ((1152921503533105152L & j8) >> 30)) & i9;
            int i11 = i9 & i8;
            if (i10 == i11) {
                break;
            }
            AtomicReferenceArray atomicReferenceArray = c10216n.f43606d;
            Object obj = atomicReferenceArray.get(i11);
            boolean z8 = c10216n.f43604b;
            if (obj == null) {
                if (z8) {
                    break;
                }
            } else {
                if (obj instanceof C10215m) {
                    break;
                }
                long j9 = (i8 + 1) & 1073741823;
                if (atomicLongFieldUpdater.compareAndSet(c10216n, j8, (j8 & (-1073741824)) | j9)) {
                    atomicReferenceArray.set(i11, null);
                    return obj;
                }
                c10216n = this;
                if (z8) {
                    while (true) {
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f43601f;
                        long j10 = atomicLongFieldUpdater2.get(c10216n);
                        int i12 = (int) (j10 & 1073741823);
                        if ((j10 & 1152921504606846976L) != 0) {
                            c10216n = c10216n.m16329c();
                        } else {
                            C10216n c10216n2 = c10216n;
                            c10216n = c10216n2;
                            if (atomicLongFieldUpdater2.compareAndSet(c10216n2, j10, (j10 & (-1073741824)) | j9)) {
                                c10216n.f43606d.set(c10216n.f43605c & i12, null);
                                c10216n = null;
                            } else {
                                continue;
                            }
                        }
                        if (c10216n == null) {
                            return obj;
                        }
                    }
                }
            }
        }
        return null;
    }
}
