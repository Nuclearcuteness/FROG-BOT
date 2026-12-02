package p304j$.util.stream;

import java.util.function.Consumer;
import java.util.function.IntConsumer;
import java.util.function.IntPredicate;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.InterfaceC8512G;
import p304j$.util.InterfaceC8518M;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.W3 */
/* loaded from: classes2.dex */
public final class C8699W3 extends AbstractC8714Z3 implements IntConsumer, InterfaceC8512G {

    /* renamed from: e */
    public int f36766e;

    /* renamed from: f */
    public final /* synthetic */ int f36767f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8699W3(Spliterator spliterator, int i8) {
        super(spliterator);
        this.f36767f = i8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8699W3(Spliterator spliterator, AbstractC8714Z3 abstractC8714Z3, int i8) {
        super(spliterator, abstractC8714Z3);
        this.f36767f = i8;
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return AbstractC8385a.m14042c(this, intConsumer);
    }

    @Override // p304j$.util.stream.AbstractC8714Z3, p304j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        AbstractC8385a.m14050k(this, consumer);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return AbstractC8385a.m14017C(this, consumer);
    }

    @Override // p304j$.util.InterfaceC8518M
    public final void forEachRemaining(IntConsumer intConsumer) {
        while (tryAdvance(intConsumer)) {
        }
    }

    @Override // java.util.function.IntConsumer
    public final void accept(int i8) {
        this.f36791d = (this.f36791d + 1) & 63;
        this.f36766e = i8;
    }

    @Override // p304j$.util.stream.AbstractC8714Z3
    /* renamed from: c */
    public final Spliterator mo14546c(Spliterator spliterator) {
        switch (this.f36767f) {
            case 0:
                return new C8699W3((InterfaceC8512G) spliterator, this, 0);
            default:
                return new C8699W3((InterfaceC8512G) spliterator, this, 1);
        }
    }

    @Override // p304j$.util.stream.AbstractC8714Z3, p304j$.util.Spliterator
    public /* bridge */ /* synthetic */ InterfaceC8518M trySplit() {
        switch (this.f36767f) {
            case 1:
                return trySplit();
            default:
                return super.trySplit();
        }
    }

    @Override // p304j$.util.stream.AbstractC8714Z3, p304j$.util.Spliterator
    public /* bridge */ /* synthetic */ Spliterator trySplit() {
        switch (this.f36767f) {
            case 1:
                return trySplit();
            default:
                return super.trySplit();
        }
    }

    @Override // p304j$.util.InterfaceC8512G
    public final boolean tryAdvance(IntConsumer intConsumer) {
        switch (this.f36767f) {
            case 0:
                boolean z8 = this.f36790c;
                Spliterator spliterator = this.f36788a;
                if (z8) {
                    this.f36790c = false;
                    boolean tryAdvance = ((InterfaceC8512G) spliterator).tryAdvance((IntConsumer) this);
                    if (tryAdvance && m14562b()) {
                        IntPredicate intPredicate = null;
                        intPredicate.test(this.f36766e);
                        throw null;
                    }
                    if (!tryAdvance) {
                        return tryAdvance;
                    }
                    intConsumer.accept(this.f36766e);
                    return tryAdvance;
                }
                return ((InterfaceC8512G) spliterator).tryAdvance(intConsumer);
            default:
                if (this.f36790c && m14562b() && ((InterfaceC8512G) this.f36788a).tryAdvance((IntConsumer) this)) {
                    IntPredicate intPredicate2 = null;
                    intPredicate2.test(this.f36766e);
                    throw null;
                }
                this.f36790c = false;
                return false;
        }
    }

    @Override // p304j$.util.stream.AbstractC8714Z3, p304j$.util.Spliterator
    public InterfaceC8512G trySplit() {
        switch (this.f36767f) {
            case 1:
                if (this.f36789b.get()) {
                    return null;
                }
                return (InterfaceC8512G) super.trySplit();
            default:
                return super.trySplit();
        }
    }

    @Override // p304j$.util.InterfaceC8518M
    public /* bridge */ /* synthetic */ boolean tryAdvance(Object obj) {
        switch (this.f36767f) {
            case 1:
                tryAdvance((IntConsumer) obj);
                return false;
            default:
                return tryAdvance((IntConsumer) obj);
        }
    }
}
