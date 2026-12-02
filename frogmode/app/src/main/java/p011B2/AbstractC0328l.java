package p011B2;

import p172U1.C4711s;
import p225a2.C5889m;
import p225a2.InterfaceC5884h;

/* renamed from: B2.l */
/* loaded from: classes3.dex */
public abstract class AbstractC0328l extends AbstractC0322f {

    /* renamed from: v */
    public final long f1083v;

    public AbstractC0328l(InterfaceC5884h interfaceC5884h, C5889m c5889m, C4711s c4711s, int i8, Object obj, long j8, long j9, long j10) {
        super(interfaceC5884h, c5889m, 1, c4711s, i8, obj, j8, j9);
        c4711s.getClass();
        this.f1083v = j10;
    }

    /* renamed from: a */
    public long mo837a() {
        long j8 = this.f1083v;
        if (j8 != -1) {
            return j8 + 1;
        }
        return -1L;
    }

    /* renamed from: b */
    public abstract boolean mo838b();
}
