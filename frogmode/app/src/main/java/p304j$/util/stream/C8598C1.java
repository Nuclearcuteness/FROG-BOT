package p304j$.util.stream;

import java.util.function.BiFunction;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import p304j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.C1 */
/* loaded from: classes2.dex */
public final class C8598C1 extends AbstractC8658O1 implements InterfaceC8653N1 {

    /* renamed from: b */
    public final /* synthetic */ Object f36586b;

    /* renamed from: c */
    public final /* synthetic */ BiFunction f36587c;

    /* renamed from: d */
    public final /* synthetic */ BinaryOperator f36588d;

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
        this.f36685a = this.f36588d.apply(this.f36685a, ((C8598C1) interfaceC8653N1).f36685a);
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public final void mo14467m(long j8) {
        this.f36685a = this.f36586b;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void m14499q(Object obj) {
        this.f36685a = this.f36587c.apply(this.f36685a, obj);
    }

    public C8598C1(Object obj, BiFunction biFunction, BinaryOperator binaryOperator) {
        this.f36586b = obj;
        this.f36587c = biFunction;
        this.f36588d = binaryOperator;
    }
}
