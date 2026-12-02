package p304j$.util.stream;

import java.util.function.Consumer;
import java.util.function.IntBinaryOperator;
import java.util.function.IntConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.C8578l;
import p304j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.J1 */
/* loaded from: classes2.dex */
public final class C8633J1 implements InterfaceC8653N1, InterfaceC8744f2 {

    /* renamed from: a */
    public boolean f36662a;

    /* renamed from: b */
    public int f36663b;

    /* renamed from: c */
    public final /* synthetic */ IntBinaryOperator f36664c;

    @Override // p304j$.util.stream.InterfaceC8754h2, p304j$.util.stream.InterfaceC8739e2, java.util.function.DoubleConsumer
    public final /* synthetic */ void accept(double d8) {
        AbstractC8808s1.m14643a();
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
        mo14500n((Integer) obj);
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return AbstractC8385a.m14042c(this, intConsumer);
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: l */
    public final /* synthetic */ void mo14466l() {
    }

    @Override // p304j$.util.stream.InterfaceC8744f2
    /* renamed from: n */
    public final /* synthetic */ void mo14500n(Integer num) {
        AbstractC8808s1.m14646g(this, num);
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: o */
    public final /* synthetic */ boolean mo14468o() {
        return false;
    }

    public C8633J1(IntBinaryOperator intBinaryOperator) {
        this.f36664c = intBinaryOperator;
    }

    @Override // p304j$.util.stream.InterfaceC8653N1
    /* renamed from: h */
    public final void mo14465h(InterfaceC8653N1 interfaceC8653N1) {
        C8633J1 c8633j1 = (C8633J1) interfaceC8653N1;
        if (c8633j1.f36662a) {
            return;
        }
        accept(c8633j1.f36663b);
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public final void mo14467m(long j8) {
        this.f36662a = true;
        this.f36663b = 0;
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    public final void accept(int i8) {
        if (this.f36662a) {
            this.f36662a = false;
            this.f36663b = i8;
        } else {
            this.f36663b = this.f36664c.applyAsInt(this.f36663b, i8);
        }
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        return this.f36662a ? C8578l.f36558c : new C8578l(this.f36663b);
    }
}
