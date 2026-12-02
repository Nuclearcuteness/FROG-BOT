package p304j$.util.stream;

import java.util.Comparator;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.InterfaceC8518M;
import p304j$.util.Objects;
import p304j$.util.Spliterator;

/* renamed from: j$.util.stream.u3 */
/* loaded from: classes2.dex */
public abstract class AbstractC8820u3 extends AbstractC8835x3 implements InterfaceC8518M {
    /* renamed from: e */
    public abstract void mo14617e(Object obj);

    /* renamed from: f */
    public abstract AbstractC8725b3 mo14618f(int i8);

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return AbstractC8385a.m14054o(this);
    }

    @Override // p304j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i8) {
        return AbstractC8385a.m14056q(this, i8);
    }

    @Override // p304j$.util.Spliterator
    public final Comparator getComparator() {
        throw new IllegalStateException();
    }

    @Override // p304j$.util.InterfaceC8518M
    public final boolean tryAdvance(Object obj) {
        Objects.requireNonNull(obj);
        while (m14668d() != EnumC8830w3.NO_MORE && ((InterfaceC8518M) this.f36974a).tryAdvance(this)) {
            if (m14667b(1L) == 1) {
                mo14617e(obj);
                return true;
            }
        }
        return false;
    }

    @Override // p304j$.util.InterfaceC8518M
    public final void forEachRemaining(Object obj) {
        Objects.requireNonNull(obj);
        AbstractC8725b3 abstractC8725b3 = null;
        while (true) {
            EnumC8830w3 m14668d = m14668d();
            if (m14668d == EnumC8830w3.NO_MORE) {
                return;
            }
            EnumC8830w3 enumC8830w3 = EnumC8830w3.MAYBE_MORE;
            Spliterator spliterator = this.f36974a;
            if (m14668d == enumC8830w3) {
                int i8 = this.f36976c;
                if (abstractC8725b3 == null) {
                    abstractC8725b3 = mo14618f(i8);
                } else {
                    abstractC8725b3.f36812b = 0;
                }
                long j8 = 0;
                while (((InterfaceC8518M) spliterator).tryAdvance(abstractC8725b3)) {
                    j8++;
                    if (j8 >= i8) {
                        break;
                    }
                }
                if (j8 == 0) {
                    return;
                } else {
                    abstractC8725b3.mo14555b(obj, m14667b(j8));
                }
            } else {
                ((InterfaceC8518M) spliterator).forEachRemaining(obj);
                return;
            }
        }
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(IntConsumer intConsumer) {
        forEachRemaining((Object) intConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(IntConsumer intConsumer) {
        return tryAdvance((Object) intConsumer);
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
        forEachRemaining((Object) longConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(LongConsumer longConsumer) {
        return tryAdvance((Object) longConsumer);
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(DoubleConsumer doubleConsumer) {
        forEachRemaining((Object) doubleConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(DoubleConsumer doubleConsumer) {
        return tryAdvance((Object) doubleConsumer);
    }
}
