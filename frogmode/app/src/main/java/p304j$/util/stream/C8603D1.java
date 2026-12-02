package p304j$.util.stream;

import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import p304j$.util.Optional;
import p304j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.D1 */
/* loaded from: classes2.dex */
public final class C8603D1 implements InterfaceC8653N1 {

    /* renamed from: a */
    public boolean f36596a;

    /* renamed from: b */
    public Object f36597b;

    /* renamed from: c */
    public final /* synthetic */ BinaryOperator f36598c;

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

    public C8603D1(BinaryOperator binaryOperator) {
        this.f36598c = binaryOperator;
    }

    @Override // p304j$.util.stream.InterfaceC8653N1
    /* renamed from: h */
    public final void mo14465h(InterfaceC8653N1 interfaceC8653N1) {
        C8603D1 c8603d1 = (C8603D1) interfaceC8653N1;
        if (c8603d1.f36596a) {
            return;
        }
        m14499q(c8603d1.f36597b);
    }

    @Override // p304j$.util.stream.InterfaceC8754h2
    /* renamed from: m */
    public final void mo14467m(long j8) {
        this.f36596a = true;
        this.f36597b = null;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void m14499q(Object obj) {
        if (this.f36596a) {
            this.f36596a = false;
            this.f36597b = obj;
        } else {
            this.f36597b = this.f36598c.apply(this.f36597b, obj);
        }
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        return this.f36596a ? Optional.f36405b : new Optional(this.f36597b);
    }
}
