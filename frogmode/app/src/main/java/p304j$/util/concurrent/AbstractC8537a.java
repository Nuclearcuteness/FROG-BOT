package p304j$.util.concurrent;

/* renamed from: j$.util.concurrent.a */
/* loaded from: classes2.dex */
public abstract class AbstractC8537a extends C8551o {

    /* renamed from: i */
    public final ConcurrentHashMap f36474i;

    /* renamed from: j */
    public C8547k f36475j;

    public AbstractC8537a(C8547k[] c8547kArr, int i8, int i9, ConcurrentHashMap concurrentHashMap) {
        super(c8547kArr, i8, 0, i9);
        this.f36474i = concurrentHashMap;
        m14437a();
    }

    public final boolean hasNext() {
        return this.f36495b != null;
    }

    public final boolean hasMoreElements() {
        return this.f36495b != null;
    }

    public final void remove() {
        C8547k c8547k = this.f36475j;
        if (c8547k == null) {
            throw new IllegalStateException();
        }
        this.f36475j = null;
        this.f36474i.m14424g(c8547k.f36487b, null, null);
    }
}
