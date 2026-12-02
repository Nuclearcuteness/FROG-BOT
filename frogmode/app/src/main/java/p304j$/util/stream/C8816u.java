package p304j$.util.stream;

import java.util.function.DoubleConsumer;
import p304j$.util.C8580n;
import p304j$.util.InterfaceC8509D;
import p304j$.util.Objects;
import p304j$.util.function.C8572h;

/* renamed from: j$.util.stream.u */
/* loaded from: classes2.dex */
public final class C8816u extends AbstractC8718a2 {

    /* renamed from: b */
    public boolean f36949b;

    /* renamed from: c */
    public final C8580n f36950c;

    /* renamed from: d */
    public final /* synthetic */ C8801r f36951d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8816u(C8801r c8801r, InterfaceC8754h2 interfaceC8754h2) {
        super(interfaceC8754h2);
        this.f36951d = c8801r;
        InterfaceC8754h2 interfaceC8754h22 = this.f36805a;
        Objects.requireNonNull(interfaceC8754h22);
        this.f36950c = new C8580n(interfaceC8754h22, 1);
    }

    @Override // p304j$.util.stream.AbstractC8718a2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public final void mo14467m(long j8) {
        this.f36805a.mo14467m(-1L);
    }

    @Override // p304j$.util.stream.InterfaceC8739e2, java.util.function.DoubleConsumer
    public final void accept(double d8) {
        InterfaceC8591B interfaceC8591B = (InterfaceC8591B) ((C8572h) this.f36951d.f36921n).apply(d8);
        if (interfaceC8591B != null) {
            try {
                boolean z8 = this.f36949b;
                C8580n c8580n = this.f36950c;
                if (!z8) {
                    interfaceC8591B.sequential().forEach(c8580n);
                } else {
                    InterfaceC8509D spliterator = interfaceC8591B.sequential().spliterator();
                    while (!this.f36805a.mo14468o() && spliterator.tryAdvance((DoubleConsumer) c8580n)) {
                    }
                }
            } catch (Throwable th) {
                try {
                    interfaceC8591B.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (interfaceC8591B != null) {
            interfaceC8591B.close();
        }
    }

    @Override // p304j$.util.stream.AbstractC8718a2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: o */
    public final boolean mo14468o() {
        this.f36949b = true;
        return this.f36805a.mo14468o();
    }
}
