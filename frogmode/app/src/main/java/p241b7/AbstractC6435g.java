package p241b7;

import java.util.Iterator;
import p204X6.InterfaceC5668a;

/* renamed from: b7.g */
/* loaded from: classes3.dex */
public abstract class AbstractC6435g implements Iterable, InterfaceC5668a {

    /* renamed from: m */
    public final long f25943m;

    /* renamed from: n */
    public final long f25944n;

    /* renamed from: o */
    public final long f25945o;

    public AbstractC6435g(long j8, long j9) {
        this.f25943m = j8;
        if (j8 < j9) {
            long j10 = j9 % 1;
            long j11 = j8 % 1;
            long j12 = ((j10 < 0 ? j10 + 1 : j10) - (j11 < 0 ? j11 + 1 : j11)) % 1;
            j9 -= j12 < 0 ? j12 + 1 : j12;
        }
        this.f25944n = j9;
        this.f25945o = 1L;
    }

    /* renamed from: a */
    public final long m11009a() {
        return this.f25943m;
    }

    /* renamed from: h */
    public final long m11010h() {
        return this.f25944n;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C6436h(this.f25943m, this.f25944n, this.f25945o);
    }
}
