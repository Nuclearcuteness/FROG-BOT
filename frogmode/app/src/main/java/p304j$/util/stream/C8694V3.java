package p304j$.util.stream;

import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import java.util.function.DoublePredicate;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.InterfaceC8509D;
import p304j$.util.InterfaceC8518M;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.V3 */
/* loaded from: classes2.dex */
public final class C8694V3 extends AbstractC8714Z3 implements DoubleConsumer, InterfaceC8509D {

    /* renamed from: e */
    public double f36760e;

    /* renamed from: f */
    public final /* synthetic */ int f36761f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8694V3(Spliterator spliterator, int i8) {
        super(spliterator);
        this.f36761f = i8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8694V3(Spliterator spliterator, AbstractC8714Z3 abstractC8714Z3, int i8) {
        super(spliterator, abstractC8714Z3);
        this.f36761f = i8;
    }

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return AbstractC8385a.m14041b(this, doubleConsumer);
    }

    @Override // p304j$.util.stream.AbstractC8714Z3, p304j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        AbstractC8385a.m14049j(this, consumer);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return AbstractC8385a.m14016B(this, consumer);
    }

    @Override // p304j$.util.InterfaceC8518M
    public final void forEachRemaining(DoubleConsumer doubleConsumer) {
        while (tryAdvance(doubleConsumer)) {
        }
    }

    @Override // java.util.function.DoubleConsumer
    public final void accept(double d8) {
        this.f36791d = (this.f36791d + 1) & 63;
        this.f36760e = d8;
    }

    @Override // p304j$.util.stream.AbstractC8714Z3
    /* renamed from: c */
    public final Spliterator mo14546c(Spliterator spliterator) {
        switch (this.f36761f) {
            case 0:
                return new C8694V3((InterfaceC8509D) spliterator, this, 0);
            default:
                return new C8694V3((InterfaceC8509D) spliterator, this, 1);
        }
    }

    @Override // p304j$.util.stream.AbstractC8714Z3, p304j$.util.Spliterator
    public /* bridge */ /* synthetic */ InterfaceC8518M trySplit() {
        switch (this.f36761f) {
            case 1:
                return trySplit();
            default:
                return super.trySplit();
        }
    }

    @Override // p304j$.util.stream.AbstractC8714Z3, p304j$.util.Spliterator
    public /* bridge */ /* synthetic */ Spliterator trySplit() {
        switch (this.f36761f) {
            case 1:
                return trySplit();
            default:
                return super.trySplit();
        }
    }

    @Override // p304j$.util.InterfaceC8509D
    public final boolean tryAdvance(DoubleConsumer doubleConsumer) {
        switch (this.f36761f) {
            case 0:
                boolean z8 = this.f36790c;
                Spliterator spliterator = this.f36788a;
                if (z8) {
                    this.f36790c = false;
                    boolean tryAdvance = ((InterfaceC8509D) spliterator).tryAdvance((DoubleConsumer) this);
                    if (tryAdvance && m14562b()) {
                        DoublePredicate doublePredicate = null;
                        doublePredicate.test(this.f36760e);
                        throw null;
                    }
                    if (!tryAdvance) {
                        return tryAdvance;
                    }
                    doubleConsumer.accept(this.f36760e);
                    return tryAdvance;
                }
                return ((InterfaceC8509D) spliterator).tryAdvance(doubleConsumer);
            default:
                if (this.f36790c && m14562b() && ((InterfaceC8509D) this.f36788a).tryAdvance((DoubleConsumer) this)) {
                    DoublePredicate doublePredicate2 = null;
                    doublePredicate2.test(this.f36760e);
                    throw null;
                }
                this.f36790c = false;
                return false;
        }
    }

    @Override // p304j$.util.stream.AbstractC8714Z3, p304j$.util.Spliterator
    public InterfaceC8509D trySplit() {
        switch (this.f36761f) {
            case 1:
                if (this.f36789b.get()) {
                    return null;
                }
                return (InterfaceC8509D) super.trySplit();
            default:
                return super.trySplit();
        }
    }

    @Override // p304j$.util.InterfaceC8518M
    public /* bridge */ /* synthetic */ boolean tryAdvance(Object obj) {
        switch (this.f36761f) {
            case 1:
                tryAdvance((DoubleConsumer) obj);
                return false;
            default:
                return tryAdvance((DoubleConsumer) obj);
        }
    }
}
