package p304j$.util.stream;

import java.util.function.Consumer;
import p304j$.util.Objects;
import p304j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.d2 */
/* loaded from: classes2.dex */
public abstract class AbstractC8734d2 implements InterfaceC8754h2 {

    /* renamed from: a */
    public final InterfaceC8754h2 f36831a;

    @Override // p304j$.util.stream.InterfaceC8754h2, p304j$.util.stream.InterfaceC8739e2, java.util.function.DoubleConsumer
    public final /* synthetic */ void accept(double d8) {
        AbstractC8808s1.m14643a();
        throw null;
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    public final /* synthetic */ void accept(int i8) {
        AbstractC8808s1.m14650k();
        throw null;
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    public final /* synthetic */ void accept(long j8) {
        AbstractC8808s1.m14651l();
        throw null;
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public AbstractC8734d2(InterfaceC8754h2 interfaceC8754h2) {
        this.f36831a = (InterfaceC8754h2) Objects.requireNonNull(interfaceC8754h2);
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public void mo14467m(long j8) {
        this.f36831a.mo14467m(j8);
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: l */
    public void mo14466l() {
        this.f36831a.mo14466l();
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: o */
    public boolean mo14468o() {
        return this.f36831a.mo14468o();
    }
}
