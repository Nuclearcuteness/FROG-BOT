package p304j$.util.stream;

import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Supplier;
import p304j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.F1 */
/* loaded from: classes2.dex */
public final class C8613F1 extends AbstractC8658O1 implements InterfaceC8653N1 {

    /* renamed from: b */
    public final /* synthetic */ Supplier f36616b;

    /* renamed from: c */
    public final /* synthetic */ BiConsumer f36617c;

    /* renamed from: d */
    public final /* synthetic */ BinaryOperator f36618d;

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

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: l */
    public final /* synthetic */ void mo14466l() {
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: o */
    public final /* synthetic */ boolean mo14468o() {
        return false;
    }

    @Override // p304j$.util.stream.InterfaceC8653N1
    /* renamed from: h */
    public final void mo14465h(InterfaceC8653N1 interfaceC8653N1) {
        this.f36685a = this.f36618d.apply(this.f36685a, ((C8613F1) interfaceC8653N1).f36685a);
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public final void mo14467m(long j8) {
        this.f36685a = this.f36616b.get();
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void m14499q(Object obj) {
        this.f36617c.accept(this.f36685a, obj);
    }

    public C8613F1(Supplier supplier, BiConsumer biConsumer, BinaryOperator binaryOperator) {
        this.f36616b = supplier;
        this.f36617c = biConsumer;
        this.f36618d = binaryOperator;
    }
}
