package p304j$.util.stream;

import java.util.function.Consumer;
import java.util.function.LongConsumer;
import java.util.function.LongPredicate;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.InterfaceC8515J;
import p304j$.util.InterfaceC8518M;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.X3 */
/* loaded from: classes2.dex */
public final class C8704X3 extends AbstractC8714Z3 implements LongConsumer, InterfaceC8515J {

    /* renamed from: e */
    public long f36777e;

    /* renamed from: f */
    public final /* synthetic */ int f36778f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8704X3(Spliterator spliterator, int i8) {
        super(spliterator);
        this.f36778f = i8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8704X3(Spliterator spliterator, AbstractC8714Z3 abstractC8714Z3, int i8) {
        super(spliterator, abstractC8714Z3);
        this.f36778f = i8;
    }

    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return AbstractC8385a.m14043d(this, longConsumer);
    }

    @Override // p304j$.util.stream.AbstractC8714Z3, p304j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        AbstractC8385a.m14051l(this, consumer);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return AbstractC8385a.m14018D(this, consumer);
    }

    @Override // p304j$.util.InterfaceC8518M
    public final void forEachRemaining(LongConsumer longConsumer) {
        while (tryAdvance(longConsumer)) {
        }
    }

    @Override // java.util.function.LongConsumer
    public final void accept(long j8) {
        this.f36791d = (this.f36791d + 1) & 63;
        this.f36777e = j8;
    }

    @Override // p304j$.util.stream.AbstractC8714Z3
    /* renamed from: c */
    public final Spliterator mo14546c(Spliterator spliterator) {
        switch (this.f36778f) {
            case 0:
                return new C8704X3((InterfaceC8515J) spliterator, this, 0);
            default:
                return new C8704X3((InterfaceC8515J) spliterator, this, 1);
        }
    }

    @Override // p304j$.util.stream.AbstractC8714Z3, p304j$.util.Spliterator
    public /* bridge */ /* synthetic */ InterfaceC8518M trySplit() {
        switch (this.f36778f) {
            case 1:
                return trySplit();
            default:
                return super.trySplit();
        }
    }

    @Override // p304j$.util.stream.AbstractC8714Z3, p304j$.util.Spliterator
    public /* bridge */ /* synthetic */ Spliterator trySplit() {
        switch (this.f36778f) {
            case 1:
                return trySplit();
            default:
                return super.trySplit();
        }
    }

    @Override // p304j$.util.InterfaceC8515J
    public final boolean tryAdvance(LongConsumer longConsumer) {
        switch (this.f36778f) {
            case 0:
                boolean z8 = this.f36790c;
                Spliterator spliterator = this.f36788a;
                if (z8) {
                    this.f36790c = false;
                    boolean tryAdvance = ((InterfaceC8515J) spliterator).tryAdvance((LongConsumer) this);
                    if (tryAdvance && m14562b()) {
                        LongPredicate longPredicate = null;
                        longPredicate.test(this.f36777e);
                        throw null;
                    }
                    if (!tryAdvance) {
                        return tryAdvance;
                    }
                    longConsumer.accept(this.f36777e);
                    return tryAdvance;
                }
                return ((InterfaceC8515J) spliterator).tryAdvance(longConsumer);
            default:
                if (this.f36790c && m14562b() && ((InterfaceC8515J) this.f36788a).tryAdvance((LongConsumer) this)) {
                    LongPredicate longPredicate2 = null;
                    longPredicate2.test(this.f36777e);
                    throw null;
                }
                this.f36790c = false;
                return false;
        }
    }

    @Override // p304j$.util.stream.AbstractC8714Z3, p304j$.util.Spliterator
    public InterfaceC8515J trySplit() {
        switch (this.f36778f) {
            case 1:
                if (this.f36789b.get()) {
                    return null;
                }
                return (InterfaceC8515J) super.trySplit();
            default:
                return super.trySplit();
        }
    }

    @Override // p304j$.util.InterfaceC8518M
    public /* bridge */ /* synthetic */ boolean tryAdvance(Object obj) {
        switch (this.f36778f) {
            case 1:
                tryAdvance((LongConsumer) obj);
                return false;
            default:
                return tryAdvance((LongConsumer) obj);
        }
    }
}
