package p304j$.util.concurrent;

import java.util.concurrent.locks.LockSupport;
import p304j$.sun.misc.C8386a;

/* renamed from: j$.util.concurrent.p */
/* loaded from: classes2.dex */
public final class C8552p extends C8547k {

    /* renamed from: h */
    public static final C8386a f36502h;

    /* renamed from: i */
    public static final long f36503i;

    /* renamed from: e */
    public C8553q f36504e;

    /* renamed from: f */
    public volatile C8553q f36505f;

    /* renamed from: g */
    public volatile Thread f36506g;
    volatile int lockState;

    static {
        C8386a c8386a = C8386a.f36051b;
        f36502h = c8386a;
        f36503i = c8386a.m14073h(C8552p.class, "lockState");
    }

    /* renamed from: i */
    public static int m14442i(Object obj, Object obj2) {
        int compareTo;
        return (obj == null || obj2 == null || (compareTo = obj.getClass().getName().compareTo(obj2.getClass().getName())) == 0) ? System.identityHashCode(obj) <= System.identityHashCode(obj2) ? -1 : 1 : compareTo;
    }

    public C8552p(C8553q c8553q) {
        super(-2, null, null);
        int i8;
        this.f36505f = c8553q;
        C8553q c8553q2 = null;
        while (c8553q != null) {
            C8553q c8553q3 = (C8553q) c8553q.f36489d;
            c8553q.f36509g = null;
            c8553q.f36508f = null;
            if (c8553q2 == null) {
                c8553q.f36507e = null;
                c8553q.f36511i = false;
            } else {
                Object obj = c8553q.f36487b;
                int i9 = c8553q.f36486a;
                C8553q c8553q4 = c8553q2;
                Class<?> cls = null;
                while (true) {
                    Object obj2 = c8553q4.f36487b;
                    int i10 = c8553q4.f36486a;
                    if (i10 > i9) {
                        i8 = -1;
                    } else if (i10 < i9) {
                        i8 = 1;
                    } else {
                        if (cls != null || (cls = ConcurrentHashMap.m14414c(obj)) != null) {
                            int i11 = ConcurrentHashMap.f36451g;
                            int compareTo = (obj2 == null || obj2.getClass() != cls) ? 0 : ((Comparable) obj).compareTo(obj2);
                            if (compareTo != 0) {
                                i8 = compareTo;
                            }
                        }
                        i8 = m14442i(obj, obj2);
                    }
                    C8553q c8553q5 = i8 <= 0 ? c8553q4.f36508f : c8553q4.f36509g;
                    if (c8553q5 == null) {
                        break;
                    } else {
                        c8553q4 = c8553q5;
                    }
                }
                c8553q.f36507e = c8553q4;
                if (i8 <= 0) {
                    c8553q4.f36508f = c8553q;
                } else {
                    c8553q4.f36509g = c8553q;
                }
                c8553q = m14439c(c8553q2, c8553q);
            }
            c8553q2 = c8553q;
            c8553q = c8553q3;
        }
        this.f36504e = c8553q2;
    }

    /* renamed from: d */
    public final void m14443d() {
        if (f36502h.m14069c(this, f36503i, 0, 1)) {
            return;
        }
        boolean z8 = false;
        while (true) {
            int i8 = this.lockState;
            if ((i8 & (-3)) == 0) {
                if (f36502h.m14069c(this, f36503i, i8, 1)) {
                    break;
                }
            } else if ((i8 & 2) == 0) {
                if (f36502h.m14069c(this, f36503i, i8, i8 | 2)) {
                    this.f36506g = Thread.currentThread();
                    z8 = true;
                }
            } else if (z8) {
                LockSupport.park(this);
            }
        }
        if (z8) {
            this.f36506g = null;
        }
    }

    @Override // p304j$.util.concurrent.C8547k
    /* renamed from: a */
    public final C8547k mo14436a(Object obj, int i8) {
        Object obj2;
        Thread thread;
        C8547k c8547k = this.f36505f;
        while (true) {
            C8553q c8553q = null;
            if (c8547k == null) {
                return null;
            }
            int i9 = this.lockState;
            if ((i9 & 3) != 0) {
                if (c8547k.f36486a != i8 || ((obj2 = c8547k.f36487b) != obj && (obj2 == null || !obj.equals(obj2)))) {
                    c8547k = c8547k.f36489d;
                }
            } else {
                C8386a c8386a = f36502h;
                long j8 = f36503i;
                if (c8386a.m14069c(this, j8, i9, i9 + 4)) {
                    try {
                        C8553q c8553q2 = this.f36504e;
                        if (c8553q2 != null) {
                            c8553q = c8553q2.m14446b(i8, obj, null);
                        }
                        if (c8386a.m14071e(this, j8) == 6 && (thread = this.f36506g) != null) {
                            LockSupport.unpark(thread);
                        }
                        return c8553q;
                    } finally {
                    }
                }
            }
        }
        return c8547k;
    }

    /* renamed from: e */
    public final C8553q m14444e(int i8, Object obj, Object obj2) {
        int i9;
        C8553q m14446b;
        C8553q m14446b2;
        C8553q c8553q = this.f36504e;
        Class<?> cls = null;
        boolean z8 = false;
        while (c8553q != null) {
            int i10 = c8553q.f36486a;
            if (i10 > i8) {
                i9 = -1;
            } else if (i10 < i8) {
                i9 = 1;
            } else {
                Object obj3 = c8553q.f36487b;
                if (obj3 == obj || (obj3 != null && obj.equals(obj3))) {
                    return c8553q;
                }
                if (cls != null || (cls = ConcurrentHashMap.m14414c(obj)) != null) {
                    int i11 = ConcurrentHashMap.f36451g;
                    int compareTo = (obj3 == null || obj3.getClass() != cls) ? 0 : ((Comparable) obj).compareTo(obj3);
                    if (compareTo != 0) {
                        i9 = compareTo;
                    }
                }
                if (!z8) {
                    C8553q c8553q2 = c8553q.f36508f;
                    if (c8553q2 != null && (m14446b2 = c8553q2.m14446b(i8, obj, cls)) != null) {
                        return m14446b2;
                    }
                    C8553q c8553q3 = c8553q.f36509g;
                    if (c8553q3 != null && (m14446b = c8553q3.m14446b(i8, obj, cls)) != null) {
                        return m14446b;
                    }
                    z8 = true;
                }
                i9 = m14442i(obj, obj3);
            }
            C8553q c8553q4 = i9 <= 0 ? c8553q.f36508f : c8553q.f36509g;
            if (c8553q4 == null) {
                C8553q c8553q5 = this.f36505f;
                C8553q c8553q6 = new C8553q(i8, obj, obj2, c8553q5, c8553q);
                this.f36505f = c8553q6;
                if (c8553q5 != null) {
                    c8553q5.f36510h = c8553q6;
                }
                if (i9 <= 0) {
                    c8553q.f36508f = c8553q6;
                } else {
                    c8553q.f36509g = c8553q6;
                }
                if (!c8553q.f36511i) {
                    c8553q6.f36511i = true;
                    return null;
                }
                m14443d();
                try {
                    this.f36504e = m14439c(this.f36504e, c8553q6);
                    return null;
                } finally {
                    this.lockState = 0;
                }
            }
            c8553q = c8553q4;
        }
        C8553q c8553q7 = new C8553q(i8, obj, obj2, null, null);
        this.f36504e = c8553q7;
        this.f36505f = c8553q7;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0091 A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:21:0x0030, B:25:0x0039, B:29:0x003f, B:31:0x004d, B:32:0x0068, B:34:0x006e, B:35:0x0070, B:41:0x0091, B:44:0x00a2, B:45:0x0099, B:47:0x009d, B:48:0x00a0, B:49:0x00a8, B:52:0x00b1, B:54:0x00b5, B:56:0x00b9, B:58:0x00bd, B:59:0x00c6, B:61:0x00c0, B:63:0x00c4, B:66:0x00ad, B:68:0x007a, B:70:0x007e, B:71:0x0081, B:72:0x0055, B:74:0x005b, B:76:0x005f, B:77:0x0062, B:78:0x0064), top: B:20:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b5 A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:21:0x0030, B:25:0x0039, B:29:0x003f, B:31:0x004d, B:32:0x0068, B:34:0x006e, B:35:0x0070, B:41:0x0091, B:44:0x00a2, B:45:0x0099, B:47:0x009d, B:48:0x00a0, B:49:0x00a8, B:52:0x00b1, B:54:0x00b5, B:56:0x00b9, B:58:0x00bd, B:59:0x00c6, B:61:0x00c0, B:63:0x00c4, B:66:0x00ad, B:68:0x007a, B:70:0x007e, B:71:0x0081, B:72:0x0055, B:74:0x005b, B:76:0x005f, B:77:0x0062, B:78:0x0064), top: B:20:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bd A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:21:0x0030, B:25:0x0039, B:29:0x003f, B:31:0x004d, B:32:0x0068, B:34:0x006e, B:35:0x0070, B:41:0x0091, B:44:0x00a2, B:45:0x0099, B:47:0x009d, B:48:0x00a0, B:49:0x00a8, B:52:0x00b1, B:54:0x00b5, B:56:0x00b9, B:58:0x00bd, B:59:0x00c6, B:61:0x00c0, B:63:0x00c4, B:66:0x00ad, B:68:0x007a, B:70:0x007e, B:71:0x0081, B:72:0x0055, B:74:0x005b, B:76:0x005f, B:77:0x0062, B:78:0x0064), top: B:20:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c0 A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:21:0x0030, B:25:0x0039, B:29:0x003f, B:31:0x004d, B:32:0x0068, B:34:0x006e, B:35:0x0070, B:41:0x0091, B:44:0x00a2, B:45:0x0099, B:47:0x009d, B:48:0x00a0, B:49:0x00a8, B:52:0x00b1, B:54:0x00b5, B:56:0x00b9, B:58:0x00bd, B:59:0x00c6, B:61:0x00c0, B:63:0x00c4, B:66:0x00ad, B:68:0x007a, B:70:0x007e, B:71:0x0081, B:72:0x0055, B:74:0x005b, B:76:0x005f, B:77:0x0062, B:78:0x0064), top: B:20:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ad A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:21:0x0030, B:25:0x0039, B:29:0x003f, B:31:0x004d, B:32:0x0068, B:34:0x006e, B:35:0x0070, B:41:0x0091, B:44:0x00a2, B:45:0x0099, B:47:0x009d, B:48:0x00a0, B:49:0x00a8, B:52:0x00b1, B:54:0x00b5, B:56:0x00b9, B:58:0x00bd, B:59:0x00c6, B:61:0x00c0, B:63:0x00c4, B:66:0x00ad, B:68:0x007a, B:70:0x007e, B:71:0x0081, B:72:0x0055, B:74:0x005b, B:76:0x005f, B:77:0x0062, B:78:0x0064), top: B:20:0x0030 }] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m14445f(C8553q c8553q) {
        C8553q c8553q2;
        C8553q c8553q3;
        C8553q c8553q4 = (C8553q) c8553q.f36489d;
        C8553q c8553q5 = c8553q.f36510h;
        if (c8553q5 == null) {
            this.f36505f = c8553q4;
        } else {
            c8553q5.f36489d = c8553q4;
        }
        if (c8553q4 != null) {
            c8553q4.f36510h = c8553q5;
        }
        if (this.f36505f == null) {
            this.f36504e = null;
            return true;
        }
        C8553q c8553q6 = this.f36504e;
        if (c8553q6 == null || c8553q6.f36509g == null || (c8553q2 = c8553q6.f36508f) == null || c8553q2.f36508f == null) {
            return true;
        }
        m14443d();
        try {
            C8553q c8553q7 = c8553q.f36508f;
            C8553q c8553q8 = c8553q.f36509g;
            if (c8553q7 != null && c8553q8 != null) {
                C8553q c8553q9 = c8553q8;
                while (true) {
                    C8553q c8553q10 = c8553q9.f36508f;
                    if (c8553q10 == null) {
                        break;
                    }
                    c8553q9 = c8553q10;
                }
                boolean z8 = c8553q9.f36511i;
                c8553q9.f36511i = c8553q.f36511i;
                c8553q.f36511i = z8;
                C8553q c8553q11 = c8553q9.f36509g;
                C8553q c8553q12 = c8553q.f36507e;
                if (c8553q9 == c8553q8) {
                    c8553q.f36507e = c8553q9;
                    c8553q9.f36509g = c8553q;
                } else {
                    C8553q c8553q13 = c8553q9.f36507e;
                    c8553q.f36507e = c8553q13;
                    if (c8553q13 != null) {
                        if (c8553q9 == c8553q13.f36508f) {
                            c8553q13.f36508f = c8553q;
                        } else {
                            c8553q13.f36509g = c8553q;
                        }
                    }
                    c8553q9.f36509g = c8553q8;
                    c8553q8.f36507e = c8553q9;
                }
                c8553q.f36508f = null;
                c8553q.f36509g = c8553q11;
                if (c8553q11 != null) {
                    c8553q11.f36507e = c8553q;
                }
                c8553q9.f36508f = c8553q7;
                c8553q7.f36507e = c8553q9;
                c8553q9.f36507e = c8553q12;
                if (c8553q12 == null) {
                    c8553q6 = c8553q9;
                } else if (c8553q == c8553q12.f36508f) {
                    c8553q12.f36508f = c8553q9;
                } else {
                    c8553q12.f36509g = c8553q9;
                }
                if (c8553q11 != null) {
                    c8553q7 = c8553q11;
                    if (c8553q7 != c8553q) {
                    }
                    if (!c8553q.f36511i) {
                    }
                    this.f36504e = c8553q6;
                    if (c8553q == c8553q7) {
                        if (c8553q != c8553q3.f36508f) {
                        }
                        c8553q.f36507e = null;
                    }
                    this.lockState = 0;
                    return false;
                }
                c8553q7 = c8553q;
                if (c8553q7 != c8553q) {
                }
                if (!c8553q.f36511i) {
                }
                this.f36504e = c8553q6;
                if (c8553q == c8553q7) {
                }
                this.lockState = 0;
                return false;
            }
            if (c8553q7 == null) {
                if (c8553q8 != null) {
                    c8553q7 = c8553q8;
                }
                c8553q7 = c8553q;
            }
            if (c8553q7 != c8553q) {
                C8553q c8553q14 = c8553q.f36507e;
                c8553q7.f36507e = c8553q14;
                if (c8553q14 == null) {
                    c8553q6 = c8553q7;
                } else if (c8553q == c8553q14.f36508f) {
                    c8553q14.f36508f = c8553q7;
                } else {
                    c8553q14.f36509g = c8553q7;
                }
                c8553q.f36507e = null;
                c8553q.f36509g = null;
                c8553q.f36508f = null;
            }
            if (!c8553q.f36511i) {
                c8553q6 = m14438b(c8553q6, c8553q7);
            }
            this.f36504e = c8553q6;
            if (c8553q == c8553q7 && (c8553q3 = c8553q.f36507e) != null) {
                if (c8553q != c8553q3.f36508f) {
                    c8553q3.f36508f = null;
                } else if (c8553q == c8553q3.f36509g) {
                    c8553q3.f36509g = null;
                }
                c8553q.f36507e = null;
            }
            this.lockState = 0;
            return false;
        } catch (Throwable th) {
            this.lockState = 0;
            throw th;
        }
    }

    /* renamed from: g */
    public static C8553q m14440g(C8553q c8553q, C8553q c8553q2) {
        C8553q c8553q3;
        if (c8553q2 != null && (c8553q3 = c8553q2.f36509g) != null) {
            C8553q c8553q4 = c8553q3.f36508f;
            c8553q2.f36509g = c8553q4;
            if (c8553q4 != null) {
                c8553q4.f36507e = c8553q2;
            }
            C8553q c8553q5 = c8553q2.f36507e;
            c8553q3.f36507e = c8553q5;
            if (c8553q5 == null) {
                c8553q3.f36511i = false;
                c8553q = c8553q3;
            } else if (c8553q5.f36508f == c8553q2) {
                c8553q5.f36508f = c8553q3;
            } else {
                c8553q5.f36509g = c8553q3;
            }
            c8553q3.f36508f = c8553q2;
            c8553q2.f36507e = c8553q3;
        }
        return c8553q;
    }

    /* renamed from: h */
    public static C8553q m14441h(C8553q c8553q, C8553q c8553q2) {
        C8553q c8553q3;
        if (c8553q2 != null && (c8553q3 = c8553q2.f36508f) != null) {
            C8553q c8553q4 = c8553q3.f36509g;
            c8553q2.f36508f = c8553q4;
            if (c8553q4 != null) {
                c8553q4.f36507e = c8553q2;
            }
            C8553q c8553q5 = c8553q2.f36507e;
            c8553q3.f36507e = c8553q5;
            if (c8553q5 == null) {
                c8553q3.f36511i = false;
                c8553q = c8553q3;
            } else if (c8553q5.f36509g == c8553q2) {
                c8553q5.f36509g = c8553q3;
            } else {
                c8553q5.f36508f = c8553q3;
            }
            c8553q3.f36509g = c8553q2;
            c8553q2.f36507e = c8553q3;
        }
        return c8553q;
    }

    /* renamed from: c */
    public static C8553q m14439c(C8553q c8553q, C8553q c8553q2) {
        C8553q c8553q3;
        c8553q2.f36511i = true;
        while (true) {
            C8553q c8553q4 = c8553q2.f36507e;
            if (c8553q4 == null) {
                c8553q2.f36511i = false;
                return c8553q2;
            }
            if (!c8553q4.f36511i || (c8553q3 = c8553q4.f36507e) == null) {
                break;
            }
            C8553q c8553q5 = c8553q3.f36508f;
            if (c8553q4 == c8553q5) {
                C8553q c8553q6 = c8553q3.f36509g;
                if (c8553q6 != null && c8553q6.f36511i) {
                    c8553q6.f36511i = false;
                    c8553q4.f36511i = false;
                    c8553q3.f36511i = true;
                    c8553q2 = c8553q3;
                } else {
                    if (c8553q2 == c8553q4.f36509g) {
                        c8553q = m14440g(c8553q, c8553q4);
                        C8553q c8553q7 = c8553q4.f36507e;
                        c8553q3 = c8553q7 == null ? null : c8553q7.f36507e;
                        c8553q4 = c8553q7;
                        c8553q2 = c8553q4;
                    }
                    if (c8553q4 != null) {
                        c8553q4.f36511i = false;
                        if (c8553q3 != null) {
                            c8553q3.f36511i = true;
                            c8553q = m14441h(c8553q, c8553q3);
                        }
                    }
                }
            } else if (c8553q5 != null && c8553q5.f36511i) {
                c8553q5.f36511i = false;
                c8553q4.f36511i = false;
                c8553q3.f36511i = true;
                c8553q2 = c8553q3;
            } else {
                if (c8553q2 == c8553q4.f36508f) {
                    c8553q = m14441h(c8553q, c8553q4);
                    C8553q c8553q8 = c8553q4.f36507e;
                    c8553q3 = c8553q8 == null ? null : c8553q8.f36507e;
                    c8553q4 = c8553q8;
                    c8553q2 = c8553q4;
                }
                if (c8553q4 != null) {
                    c8553q4.f36511i = false;
                    if (c8553q3 != null) {
                        c8553q3.f36511i = true;
                        c8553q = m14440g(c8553q, c8553q3);
                    }
                }
            }
        }
        return c8553q;
    }

    /* renamed from: b */
    public static C8553q m14438b(C8553q c8553q, C8553q c8553q2) {
        while (c8553q2 != null && c8553q2 != c8553q) {
            C8553q c8553q3 = c8553q2.f36507e;
            if (c8553q3 == null) {
                c8553q2.f36511i = false;
                return c8553q2;
            }
            if (c8553q2.f36511i) {
                c8553q2.f36511i = false;
                return c8553q;
            }
            C8553q c8553q4 = c8553q3.f36508f;
            if (c8553q4 == c8553q2) {
                C8553q c8553q5 = c8553q3.f36509g;
                if (c8553q5 != null && c8553q5.f36511i) {
                    c8553q5.f36511i = false;
                    c8553q3.f36511i = true;
                    c8553q = m14440g(c8553q, c8553q3);
                    c8553q3 = c8553q2.f36507e;
                    c8553q5 = c8553q3 == null ? null : c8553q3.f36509g;
                }
                if (c8553q5 != null) {
                    C8553q c8553q6 = c8553q5.f36508f;
                    C8553q c8553q7 = c8553q5.f36509g;
                    if ((c8553q7 == null || !c8553q7.f36511i) && (c8553q6 == null || !c8553q6.f36511i)) {
                        c8553q5.f36511i = true;
                    } else {
                        if (c8553q7 == null || !c8553q7.f36511i) {
                            if (c8553q6 != null) {
                                c8553q6.f36511i = false;
                            }
                            c8553q5.f36511i = true;
                            c8553q = m14441h(c8553q, c8553q5);
                            c8553q3 = c8553q2.f36507e;
                            c8553q5 = c8553q3 != null ? c8553q3.f36509g : null;
                        }
                        if (c8553q5 != null) {
                            c8553q5.f36511i = c8553q3 == null ? false : c8553q3.f36511i;
                            C8553q c8553q8 = c8553q5.f36509g;
                            if (c8553q8 != null) {
                                c8553q8.f36511i = false;
                            }
                        }
                        if (c8553q3 != null) {
                            c8553q3.f36511i = false;
                            c8553q = m14440g(c8553q, c8553q3);
                        }
                        c8553q2 = c8553q;
                    }
                }
                c8553q2 = c8553q3;
            } else {
                if (c8553q4 != null && c8553q4.f36511i) {
                    c8553q4.f36511i = false;
                    c8553q3.f36511i = true;
                    c8553q = m14441h(c8553q, c8553q3);
                    c8553q3 = c8553q2.f36507e;
                    c8553q4 = c8553q3 == null ? null : c8553q3.f36508f;
                }
                if (c8553q4 != null) {
                    C8553q c8553q9 = c8553q4.f36508f;
                    C8553q c8553q10 = c8553q4.f36509g;
                    if ((c8553q9 == null || !c8553q9.f36511i) && (c8553q10 == null || !c8553q10.f36511i)) {
                        c8553q4.f36511i = true;
                    } else {
                        if (c8553q9 == null || !c8553q9.f36511i) {
                            if (c8553q10 != null) {
                                c8553q10.f36511i = false;
                            }
                            c8553q4.f36511i = true;
                            c8553q = m14440g(c8553q, c8553q4);
                            c8553q3 = c8553q2.f36507e;
                            c8553q4 = c8553q3 != null ? c8553q3.f36508f : null;
                        }
                        if (c8553q4 != null) {
                            c8553q4.f36511i = c8553q3 == null ? false : c8553q3.f36511i;
                            C8553q c8553q11 = c8553q4.f36508f;
                            if (c8553q11 != null) {
                                c8553q11.f36511i = false;
                            }
                        }
                        if (c8553q3 != null) {
                            c8553q3.f36511i = false;
                            c8553q = m14441h(c8553q, c8553q3);
                        }
                        c8553q2 = c8553q;
                    }
                }
                c8553q2 = c8553q3;
            }
        }
        return c8553q;
    }
}
