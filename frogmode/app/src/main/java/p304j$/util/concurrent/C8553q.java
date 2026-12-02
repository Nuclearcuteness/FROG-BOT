package p304j$.util.concurrent;

/* renamed from: j$.util.concurrent.q */
/* loaded from: classes2.dex */
public final class C8553q extends C8547k {

    /* renamed from: e */
    public C8553q f36507e;

    /* renamed from: f */
    public C8553q f36508f;

    /* renamed from: g */
    public C8553q f36509g;

    /* renamed from: h */
    public C8553q f36510h;

    /* renamed from: i */
    public boolean f36511i;

    public C8553q(int i8, Object obj, Object obj2, C8547k c8547k, C8553q c8553q) {
        super(i8, obj, obj2, c8547k);
        this.f36507e = c8553q;
    }

    @Override // p304j$.util.concurrent.C8547k
    /* renamed from: a */
    public final C8547k mo14436a(Object obj, int i8) {
        return m14446b(i8, obj, null);
    }

    /* renamed from: b */
    public final C8553q m14446b(int i8, Object obj, Class cls) {
        if (obj == null) {
            return null;
        }
        C8553q c8553q = this;
        do {
            C8553q c8553q2 = c8553q.f36508f;
            C8553q c8553q3 = c8553q.f36509g;
            int i9 = c8553q.f36486a;
            if (i9 <= i8) {
                if (i9 >= i8) {
                    Object obj2 = c8553q.f36487b;
                    if (obj2 == obj || (obj2 != null && obj.equals(obj2))) {
                        return c8553q;
                    }
                    if (c8553q2 != null) {
                        if (c8553q3 != null) {
                            if (cls != null || (cls = ConcurrentHashMap.m14414c(obj)) != null) {
                                int i10 = ConcurrentHashMap.f36451g;
                                int compareTo = (obj2 == null || obj2.getClass() != cls) ? 0 : ((Comparable) obj).compareTo(obj2);
                                if (compareTo != 0) {
                                    if (compareTo >= 0) {
                                        c8553q2 = c8553q3;
                                    }
                                }
                            }
                            C8553q m14446b = c8553q3.m14446b(i8, obj, cls);
                            if (m14446b != null) {
                                return m14446b;
                            }
                        }
                    }
                }
                c8553q = c8553q3;
            }
            c8553q = c8553q2;
        } while (c8553q != null);
        return null;
    }
}
