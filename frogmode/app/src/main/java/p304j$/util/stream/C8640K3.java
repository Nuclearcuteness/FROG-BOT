package p304j$.util.stream;

import java.util.function.LongPredicate;

/* renamed from: j$.util.stream.K3 */
/* loaded from: classes2.dex */
public final class C8640K3 extends AbstractC8729c2 {

    /* renamed from: b */
    public final boolean f36670b;

    public C8640K3(C8594B2 c8594b2, InterfaceC8754h2 interfaceC8754h2) {
        super(interfaceC8754h2);
        this.f36670b = true;
    }

    @Override // p304j$.util.stream.AbstractC8729c2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public final void mo14467m(long j8) {
        this.f36820a.mo14467m(-1L);
    }

    @Override // p304j$.util.stream.InterfaceC8749g2, p304j$.util.stream.InterfaceC8754h2
    public final void accept(long j8) {
        if (this.f36670b) {
            LongPredicate longPredicate = null;
            longPredicate.test(j8);
            throw null;
        }
    }

    @Override // p304j$.util.stream.AbstractC8729c2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: o */
    public final boolean mo14468o() {
        return !this.f36670b || this.f36820a.mo14468o();
    }
}
