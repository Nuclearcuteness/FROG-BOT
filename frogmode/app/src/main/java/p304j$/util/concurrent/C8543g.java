package p304j$.util.concurrent;

/* renamed from: j$.util.concurrent.g */
/* loaded from: classes2.dex */
public final class C8543g extends C8547k {

    /* renamed from: e */
    public final C8547k[] f36479e;

    public C8543g(C8547k[] c8547kArr) {
        super(-1, null, null);
        this.f36479e = c8547kArr;
    }

    @Override // p304j$.util.concurrent.C8547k
    /* renamed from: a */
    public final C8547k mo14436a(Object obj, int i8) {
        C8547k m14417k;
        Object obj2;
        C8547k[] c8547kArr = this.f36479e;
        loop0: while (true) {
            int length = c8547kArr.length;
            if (length == 0 || (m14417k = ConcurrentHashMap.m14417k(c8547kArr, (length - 1) & i8)) == null) {
                return null;
            }
            do {
                int i9 = m14417k.f36486a;
                if (i9 != i8 || ((obj2 = m14417k.f36487b) != obj && (obj2 == null || !obj.equals(obj2)))) {
                    if (i9 < 0) {
                        if (m14417k instanceof C8543g) {
                            c8547kArr = ((C8543g) m14417k).f36479e;
                        } else {
                            return m14417k.mo14436a(obj, i8);
                        }
                    } else {
                        m14417k = m14417k.f36489d;
                    }
                }
            } while (m14417k != null);
            return null;
        }
        return m14417k;
    }
}
