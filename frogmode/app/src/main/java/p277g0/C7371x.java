package p277g0;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import p004A3.C0109A;
import p004A3.C0143q;
import p050F6.AbstractC1147p;
import p125O4.C3424o0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p195W6.AbstractC5433A;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p206Y.C5707d;
import p247c4.C6491A;
import p384s.C10843w;
import p384s.C10846z;

/* renamed from: g0.x */
/* loaded from: classes.dex */
public final class C7371x {

    /* renamed from: a */
    public final AbstractC5445l f30221a;

    /* renamed from: c */
    public boolean f30223c;

    /* renamed from: g */
    public C3424o0 f30227g;

    /* renamed from: h */
    public C7370w f30228h;

    /* renamed from: b */
    public final AtomicReference f30222b = new AtomicReference(null);

    /* renamed from: d */
    public final C0143q f30224d = new C0143q(11, this);

    /* renamed from: e */
    public final C0109A f30225e = new C0109A(22, this);

    /* renamed from: f */
    public final C5707d f30226f = new C5707d(new C7370w[16]);

    /* renamed from: i */
    public long f30229i = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public C7371x(InterfaceC5042c interfaceC5042c) {
        this.f30221a = (AbstractC5445l) interfaceC5042c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static final boolean m12755a(C7371x c7371x) {
        boolean z8;
        Set set;
        synchronized (c7371x.f30226f) {
            z8 = c7371x.f30223c;
        }
        if (z8) {
            return false;
        }
        boolean z9 = false;
        while (true) {
            AtomicReference atomicReference = c7371x.f30222b;
            Object obj = atomicReference.get();
            Set set2 = null;
            r4 = null;
            List list = null;
            if (obj != null) {
                if (obj instanceof Set) {
                    set = (Set) obj;
                } else {
                    if (!(obj instanceof List)) {
                        AbstractC5157r.m8547B("Unexpected notification");
                        throw null;
                    }
                    List list2 = (List) obj;
                    set = (Set) list2.get(0);
                    if (list2.size() == 2) {
                        list = list2.get(1);
                    } else if (list2.size() > 2) {
                        list = list2.subList(1, list2.size());
                    }
                }
                List list3 = list;
                while (!atomicReference.compareAndSet(obj, list3)) {
                    if (atomicReference.get() != obj) {
                        break;
                    }
                }
                set2 = set;
            }
            if (set2 == null) {
                return z9;
            }
            synchronized (c7371x.f30226f) {
                C5707d c5707d = c7371x.f30226f;
                int i8 = c5707d.f22632o;
                if (i8 > 0) {
                    Object[] objArr = c5707d.f22630m;
                    int i9 = 0;
                    do {
                        z9 = ((C7370w) objArr[i9]).m12751b(set2) || z9;
                        i9++;
                    } while (i9 < i8);
                }
            }
        }
    }

    /* renamed from: b */
    public final void m12756b() {
        synchronized (this.f30226f) {
            C5707d c5707d = this.f30226f;
            int i8 = c5707d.f22632o;
            if (i8 > 0) {
                Object[] objArr = c5707d.f22630m;
                int i9 = 0;
                do {
                    C7370w c7370w = (C7370w) objArr[i9];
                    ((C10846z) c7370w.f30213e.f990n).m17462a();
                    c7370w.f30214f.m17462a();
                    ((C10846z) c7370w.f30219k.f990n).m17462a();
                    c7370w.f30220l.clear();
                    i9++;
                } while (i9 < i8);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0085 A[Catch: all -> 0x0093, TryCatch #0 {all -> 0x0093, blocks: (B:4:0x0007, B:6:0x000f, B:9:0x007a, B:13:0x0085, B:15:0x0095, B:17:0x008a, B:21:0x0022, B:24:0x002e, B:26:0x0043, B:28:0x0051, B:30:0x005b, B:32:0x0066, B:39:0x0073, B:42:0x009b), top: B:3:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0082  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m12757c(Object obj) {
        int i8;
        synchronized (this.f30226f) {
            try {
                C5707d c5707d = this.f30226f;
                int i9 = c5707d.f22632o;
                int i10 = 0;
                int i11 = 0;
                while (i10 < i9) {
                    C7370w c7370w = (C7370w) c5707d.f22630m[i10];
                    C10843w c10843w = (C10843w) c7370w.f30214f.m17468g(obj);
                    if (c10843w != null) {
                        Object[] objArr = c10843w.f46105b;
                        int[] iArr = c10843w.f46106c;
                        long[] jArr = c10843w.f46104a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i12 = 0;
                            while (true) {
                                long j8 = jArr[i12];
                                i8 = i10;
                                if ((((~j8) << 7) & j8 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i13 = 8 - ((~(i12 - length)) >>> 31);
                                    for (int i14 = 0; i14 < i13; i14++) {
                                        if ((j8 & 255) < 128) {
                                            int i15 = (i12 << 3) + i14;
                                            Object obj2 = objArr[i15];
                                            int i16 = iArr[i15];
                                            c7370w.m12753d(obj, obj2);
                                        }
                                        j8 >>= 8;
                                    }
                                    if (i13 != 8) {
                                        break;
                                    }
                                }
                                if (i12 == length) {
                                    break;
                                }
                                i12++;
                                i10 = i8;
                            }
                            if (c7370w.f30214f.f46122e == 0) {
                                i11++;
                            } else if (i11 > 0) {
                                Object[] objArr2 = c5707d.f22630m;
                                objArr2[i8 - i11] = objArr2[i8];
                            }
                            i10 = i8 + 1;
                        }
                    }
                    i8 = i10;
                    if (c7370w.f30214f.f46122e == 0) {
                    }
                    i10 = i8 + 1;
                }
                int i17 = i9 - i11;
                Arrays.fill(c5707d.f22630m, i17, i9, (Object) null);
                c5707d.f22632o = i17;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: d */
    public final void m12758d(Object obj, InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a) {
        Object obj2;
        C7370w c7370w;
        synchronized (this.f30226f) {
            C5707d c5707d = this.f30226f;
            int i8 = c5707d.f22632o;
            if (i8 > 0) {
                Object[] objArr = c5707d.f22630m;
                int i9 = 0;
                do {
                    obj2 = objArr[i9];
                    if (((C7370w) obj2).f30209a == interfaceC5042c) {
                        break;
                    } else {
                        i9++;
                    }
                } while (i9 < i8);
            }
            obj2 = null;
            c7370w = (C7370w) obj2;
            if (c7370w == null) {
                AbstractC5444k.m9026f(interfaceC5042c, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, kotlin.Unit>");
                AbstractC5433A.m9010d(1, interfaceC5042c);
                c7370w = new C7370w(interfaceC5042c);
                c5707d.m9502b(c7370w);
            }
        }
        C7370w c7370w2 = this.f30228h;
        long j8 = this.f30229i;
        if (j8 == -1 || j8 == AbstractC5157r.m8549D()) {
            try {
                this.f30228h = c7370w;
                this.f30229i = AbstractC5157r.m8549D();
                c7370w.m12750a(obj, this.f30225e, interfaceC5040a);
                return;
            } finally {
                this.f30228h = c7370w2;
                this.f30229i = j8;
            }
        }
        StringBuilder m8449t = AbstractC5147m.m8449t(j8, "Detected multithreaded access to SnapshotStateObserver: previousThreadId=", "), currentThread={id=");
        m8449t.append(AbstractC5157r.m8549D());
        m8449t.append(", name=");
        m8449t.append(Thread.currentThread().getName());
        m8449t.append("}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
        AbstractC5157r.m8583f0(m8449t.toString());
        throw null;
    }

    /* renamed from: e */
    public final void m12759e() {
        C0143q c0143q = this.f30224d;
        C6491A c6491a = AbstractC7361n.f30184a;
        AbstractC7361n.m12716f(C7359l.f30180p);
        synchronized (AbstractC7361n.f30185b) {
            AbstractC7361n.f30190g = AbstractC1147p.m2318d1((Collection) AbstractC7361n.f30190g, c0143q);
        }
        this.f30227g = new C3424o0(c0143q);
    }
}
