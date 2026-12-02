package p304j$.util.stream;

import java.util.function.Consumer;
import java.util.function.DoubleBinaryOperator;
import java.util.function.DoubleConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.C8577k;
import p304j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.y1 */
/* loaded from: classes2.dex */
public final class C8838y1 implements InterfaceC8653N1, InterfaceC8739e2 {

    /* renamed from: a */
    public boolean f36980a;

    /* renamed from: b */
    public double f36981b;

    /* renamed from: c */
    public final /* synthetic */ DoubleBinaryOperator f36982c;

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
    /* renamed from: accept */
    public final /* bridge */ /* synthetic */ void m14499q(Object obj) {
        mo14469q((Double) obj);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return AbstractC8385a.m14041b(this, doubleConsumer);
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

    @Override // p304j$.util.stream.InterfaceC8739e2
    /* renamed from: q */
    public final /* synthetic */ void mo14469q(Double d8) {
        AbstractC8808s1.m14644e(this, d8);
    }

    public C8838y1(DoubleBinaryOperator doubleBinaryOperator) {
        this.f36982c = doubleBinaryOperator;
    }

    @Override // p304j$.util.stream.InterfaceC8653N1
    /* renamed from: h */
    public final void mo14465h(InterfaceC8653N1 interfaceC8653N1) {
        C8838y1 c8838y1 = (C8838y1) interfaceC8653N1;
        if (c8838y1.f36980a) {
            return;
        }
        accept(c8838y1.f36981b);
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public final void mo14467m(long j8) {
        this.f36980a = true;
        this.f36981b = 0.0d;
    }

    @Override // p304j$.util.stream.InterfaceC8754h2, p304j$.util.stream.InterfaceC8739e2, java.util.function.DoubleConsumer
    public final void accept(double d8) {
        if (this.f36980a) {
            this.f36980a = false;
            this.f36981b = d8;
        } else {
            this.f36981b = this.f36982c.applyAsDouble(this.f36981b, d8);
        }
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        return this.f36980a ? C8577k.f36555c : new C8577k(this.f36981b);
    }
}
