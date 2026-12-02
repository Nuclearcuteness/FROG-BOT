package p304j$.util.stream;

import java.util.function.IntPredicate;

/* renamed from: j$.util.stream.H3 */
/* loaded from: classes2.dex */
public final class C8625H3 extends AbstractC8724b2 {

    /* renamed from: b */
    public final boolean f36643b;

    public C8625H3(C8589A2 c8589a2, InterfaceC8754h2 interfaceC8754h2) {
        super(interfaceC8754h2);
        this.f36643b = true;
    }

    @Override // p304j$.util.stream.AbstractC8724b2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public final void mo14467m(long j8) {
        this.f36811a.mo14467m(-1L);
    }

    @Override // p304j$.util.stream.InterfaceC8744f2, p304j$.util.stream.InterfaceC8754h2
    public final void accept(int i8) {
        if (this.f36643b) {
            IntPredicate intPredicate = null;
            intPredicate.test(i8);
            throw null;
        }
    }

    @Override // p304j$.util.stream.AbstractC8724b2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: o */
    public final boolean mo14468o() {
        return !this.f36643b || this.f36811a.mo14468o();
    }
}
