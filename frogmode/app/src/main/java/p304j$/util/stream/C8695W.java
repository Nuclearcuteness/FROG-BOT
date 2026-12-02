package p304j$.util.stream;

import java.util.function.IntConsumer;
import p304j$.util.C8584r;
import p304j$.util.InterfaceC8512G;
import p304j$.util.Objects;

/* renamed from: j$.util.stream.W */
/* loaded from: classes2.dex */
public final class C8695W extends AbstractC8724b2 {

    /* renamed from: b */
    public boolean f36762b;

    /* renamed from: c */
    public final C8584r f36763c;

    /* renamed from: d */
    public final /* synthetic */ C8685U f36764d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8695W(C8685U c8685u, InterfaceC8754h2 interfaceC8754h2) {
        super(interfaceC8754h2);
        this.f36764d = c8685u;
        InterfaceC8754h2 interfaceC8754h22 = this.f36811a;
        Objects.requireNonNull(interfaceC8754h22);
        this.f36763c = new C8584r(interfaceC8754h22, 1);
    }

    @Override // p304j$.util.stream.AbstractC8724b2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public final void mo14467m(long j8) {
        this.f36811a.mo14467m(-1L);
    }

    @Override // p304j$.util.stream.InterfaceC8744f2, p304j$.util.stream.InterfaceC8754h2
    public final void accept(int i8) {
        IntStream intStream = (IntStream) ((C8631J) this.f36764d.f36723n).apply(i8);
        if (intStream != null) {
            try {
                boolean z8 = this.f36762b;
                C8584r c8584r = this.f36763c;
                if (!z8) {
                    intStream.sequential().forEach(c8584r);
                } else {
                    InterfaceC8512G spliterator = intStream.sequential().spliterator();
                    while (!this.f36811a.mo14468o() && spliterator.tryAdvance((IntConsumer) c8584r)) {
                    }
                }
            } catch (Throwable th) {
                try {
                    intStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (intStream != null) {
            intStream.close();
        }
    }

    @Override // p304j$.util.stream.AbstractC8724b2, p304j$.util.stream.InterfaceC8754h2
    /* renamed from: o */
    public final boolean mo14468o() {
        this.f36762b = true;
        return this.f36811a.mo14468o();
    }
}
