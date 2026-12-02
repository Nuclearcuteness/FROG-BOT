package p304j$.util.stream;

import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.Objects;
import p304j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.a2 */
/* loaded from: classes2.dex */
public abstract class AbstractC8718a2 implements InterfaceC8739e2 {

    /* renamed from: a */
    public final InterfaceC8754h2 f36805a;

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

    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
        mo14469q((Double) obj);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return AbstractC8385a.m14041b(this, doubleConsumer);
    }

    @Override // p304j$.util.stream.InterfaceC8739e2
    /* renamed from: q */
    public final /* synthetic */ void mo14469q(Double d8) {
        AbstractC8808s1.m14644e(this, d8);
    }

    public AbstractC8718a2(InterfaceC8754h2 interfaceC8754h2) {
        this.f36805a = (InterfaceC8754h2) Objects.requireNonNull(interfaceC8754h2);
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public void mo14467m(long j8) {
        this.f36805a.mo14467m(j8);
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: l */
    public void mo14466l() {
        this.f36805a.mo14466l();
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: o */
    public boolean mo14468o() {
        return this.f36805a.mo14468o();
    }
}
