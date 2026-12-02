package p304j$.util.stream;

import java.util.function.DoublePredicate;

/* renamed from: j$.util.stream.O3 */
/* loaded from: classes2.dex */
public final class C8660O3 extends AbstractC8718a2 {

    /* renamed from: b */
    public final boolean f36686b;

    public C8660O3(C8844z2 c8844z2, InterfaceC8754h2 interfaceC8754h2) {
        super(interfaceC8754h2);
        this.f36686b = true;
    }

    @Override // p304j$.util.stream.AbstractC8718a2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public final void mo14467m(long j8) {
        this.f36805a.mo14467m(-1L);
    }

    @Override // p304j$.util.stream.InterfaceC8739e2, java.util.function.DoubleConsumer
    public final void accept(double d8) {
        if (this.f36686b) {
            DoublePredicate doublePredicate = null;
            doublePredicate.test(d8);
            throw null;
        }
    }

    @Override // p304j$.util.stream.AbstractC8718a2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: o */
    public final boolean mo14468o() {
        return !this.f36686b || this.f36805a.mo14468o();
    }
}
