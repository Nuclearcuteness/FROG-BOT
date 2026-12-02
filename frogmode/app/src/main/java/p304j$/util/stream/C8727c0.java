package p304j$.util.stream;

import java.util.function.LongConsumer;
import p304j$.util.C8848v;
import p304j$.util.InterfaceC8515J;
import p304j$.util.Objects;
import p304j$.util.function.C8572h;

/* renamed from: j$.util.stream.c0 */
/* loaded from: classes2.dex */
public final class C8727c0 extends AbstractC8729c2 {

    /* renamed from: b */
    public boolean f36817b;

    /* renamed from: c */
    public final C8848v f36818c;

    /* renamed from: d */
    public final /* synthetic */ C8732d0 f36819d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8727c0(C8732d0 c8732d0, InterfaceC8754h2 interfaceC8754h2) {
        super(interfaceC8754h2);
        this.f36819d = c8732d0;
        InterfaceC8754h2 interfaceC8754h22 = this.f36820a;
        Objects.requireNonNull(interfaceC8754h22);
        this.f36818c = new C8848v(interfaceC8754h22, 1);
    }

    @Override // p304j$.util.stream.AbstractC8729c2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public final void mo14467m(long j8) {
        this.f36820a.mo14467m(-1L);
    }

    @Override // p304j$.util.stream.InterfaceC8749g2, p304j$.util.stream.InterfaceC8754h2
    public final void accept(long j8) {
        InterfaceC8762j0 interfaceC8762j0 = (InterfaceC8762j0) ((C8572h) this.f36819d.f36830n).apply(j8);
        if (interfaceC8762j0 != null) {
            try {
                boolean z8 = this.f36817b;
                C8848v c8848v = this.f36818c;
                if (!z8) {
                    interfaceC8762j0.sequential().forEach(c8848v);
                } else {
                    InterfaceC8515J spliterator = interfaceC8762j0.sequential().spliterator();
                    while (!this.f36820a.mo14468o() && spliterator.tryAdvance((LongConsumer) c8848v)) {
                    }
                }
            } catch (Throwable th) {
                try {
                    interfaceC8762j0.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (interfaceC8762j0 != null) {
            interfaceC8762j0.close();
        }
    }

    @Override // p304j$.util.stream.AbstractC8729c2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: o */
    public final boolean mo14468o() {
        this.f36817b = true;
        return this.f36820a.mo14468o();
    }
}
