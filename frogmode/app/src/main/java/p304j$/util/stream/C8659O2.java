package p304j$.util.stream;

import java.util.Arrays;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.function.LongConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.C8522Q;
import p304j$.util.InterfaceC8515J;
import p304j$.util.Objects;

/* renamed from: j$.util.stream.O2 */
/* loaded from: classes2.dex */
public class C8659O2 extends AbstractC8669Q2 implements LongConsumer {
    public final /* synthetic */ LongConsumer andThen(LongConsumer longConsumer) {
        return AbstractC8385a.m14043d(this, longConsumer);
    }

    @Override // p304j$.util.stream.AbstractC8669Q2
    /* renamed from: s */
    public final void mo14519s(Object obj, int i8, int i9, Object obj2) {
        long[] jArr = (long[]) obj;
        LongConsumer longConsumer = (LongConsumer) obj2;
        while (i8 < i9) {
            longConsumer.accept(jArr[i8]);
            i8++;
        }
    }

    @Override // p304j$.util.stream.AbstractC8669Q2
    /* renamed from: t */
    public final int mo14520t(Object obj) {
        return ((long[]) obj).length;
    }

    @Override // java.lang.Iterable, p304j$.lang.Iterable
    public final void forEach(Consumer consumer) {
        if (consumer instanceof LongConsumer) {
            mo14487f((LongConsumer) consumer);
        } else {
            if (AbstractC8605D3.f36600a) {
                AbstractC8605D3.m14494a(getClass(), "{0} calling SpinedBuffer.OfLong.forEach(Consumer)");
                throw null;
            }
            AbstractC8385a.m14051l((C8654N2) spliterator(), consumer);
        }
    }

    @Override // p304j$.util.stream.AbstractC8669Q2
    /* renamed from: w */
    public final Object[] mo14521w() {
        return new long[8][];
    }

    @Override // p304j$.util.stream.AbstractC8669Q2
    /* renamed from: c */
    public final Object mo14518c(int i8) {
        return new long[i8];
    }

    @Override // java.util.function.LongConsumer
    public void accept(long j8) {
        m14530x();
        long[] jArr = (long[]) this.f36707e;
        int i8 = this.f36814b;
        this.f36814b = i8 + 1;
        jArr[i8] = j8;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        InterfaceC8515J spliterator = spliterator();
        Objects.requireNonNull(spliterator);
        return new C8522Q(spliterator);
    }

    @Override // p304j$.util.stream.AbstractC8669Q2, java.lang.Iterable, p304j$.lang.Iterable, p304j$.util.List, p304j$.util.Collection
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public InterfaceC8515J spliterator() {
        return new C8654N2(this, 0, this.f36815c, 0, this.f36814b);
    }

    public final String toString() {
        long[] jArr = (long[]) mo14486e();
        if (jArr.length < 200) {
            return String.format("%s[length=%d, chunks=%d]%s", getClass().getSimpleName(), Integer.valueOf(jArr.length), Integer.valueOf(this.f36815c), Arrays.toString(jArr));
        }
        return String.format("%s[length=%d, chunks=%d]%s...", getClass().getSimpleName(), Integer.valueOf(jArr.length), Integer.valueOf(this.f36815c), Arrays.toString(Arrays.copyOf(jArr, 200)));
    }
}
