package p304j$.util.stream;

import java.util.Comparator;
import java.util.function.Consumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.Objects;
import p304j$.util.Spliterator;
import p304j$.util.function.Consumer$CC;

/* renamed from: j$.util.stream.v3 */
/* loaded from: classes2.dex */
public final class C8825v3 extends AbstractC8835x3 implements Spliterator, Consumer {

    /* renamed from: f */
    public Object f36961f;

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
    }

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

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void m14499q(Object obj) {
        this.f36961f = obj;
    }

    @Override // p304j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        Objects.requireNonNull(consumer);
        while (m14668d() != EnumC8830w3.NO_MORE && this.f36974a.tryAdvance(this)) {
            if (m14667b(1L) == 1) {
                consumer.m14499q(this.f36961f);
                this.f36961f = null;
                return true;
            }
        }
        return false;
    }

    @Override // p304j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        Objects.requireNonNull(consumer);
        C8730c3 c8730c3 = null;
        while (true) {
            EnumC8830w3 m14668d = m14668d();
            if (m14668d == EnumC8830w3.NO_MORE) {
                return;
            }
            EnumC8830w3 enumC8830w3 = EnumC8830w3.MAYBE_MORE;
            Spliterator spliterator = this.f36974a;
            if (m14668d == enumC8830w3) {
                int i8 = this.f36976c;
                if (c8730c3 == null) {
                    c8730c3 = new C8730c3(i8);
                } else {
                    c8730c3.f36832a = 0;
                }
                long j8 = 0;
                while (spliterator.tryAdvance(c8730c3)) {
                    j8++;
                    if (j8 >= i8) {
                        break;
                    }
                }
                if (j8 == 0) {
                    return;
                }
                long m14667b = m14667b(j8);
                for (int i9 = 0; i9 < m14667b; i9++) {
                    consumer.m14499q(c8730c3.f36821b[i9]);
                }
            } else {
                spliterator.forEachRemaining(consumer);
                return;
            }
        }
    }

    @Override // p304j$.util.stream.AbstractC8835x3
    /* renamed from: c */
    public final Spliterator mo14616c(Spliterator spliterator) {
        return new C8825v3(spliterator, this);
    }
}
