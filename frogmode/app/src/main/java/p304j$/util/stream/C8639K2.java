package p304j$.util.stream;

import java.util.Arrays;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.C8523S;
import p304j$.util.InterfaceC8509D;
import p304j$.util.Objects;

/* renamed from: j$.util.stream.K2 */
/* loaded from: classes2.dex */
public class C8639K2 extends AbstractC8669Q2 implements DoubleConsumer {
    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return AbstractC8385a.m14041b(this, doubleConsumer);
    }

    @Override // p304j$.util.stream.AbstractC8669Q2
    /* renamed from: s */
    public final void mo14519s(Object obj, int i8, int i9, Object obj2) {
        double[] dArr = (double[]) obj;
        DoubleConsumer doubleConsumer = (DoubleConsumer) obj2;
        while (i8 < i9) {
            doubleConsumer.accept(dArr[i8]);
            i8++;
        }
    }

    @Override // p304j$.util.stream.AbstractC8669Q2
    /* renamed from: t */
    public final int mo14520t(Object obj) {
        return ((double[]) obj).length;
    }

    @Override // java.lang.Iterable, p304j$.lang.Iterable
    public final void forEach(Consumer consumer) {
        if (consumer instanceof DoubleConsumer) {
            mo14487f((DoubleConsumer) consumer);
        } else {
            if (AbstractC8605D3.f36600a) {
                AbstractC8605D3.m14494a(getClass(), "{0} calling SpinedBuffer.OfDouble.forEach(Consumer)");
                throw null;
            }
            AbstractC8385a.m14049j((C8634J2) spliterator(), consumer);
        }
    }

    @Override // p304j$.util.stream.AbstractC8669Q2
    /* renamed from: w */
    public final Object[] mo14521w() {
        return new double[8][];
    }

    @Override // p304j$.util.stream.AbstractC8669Q2
    /* renamed from: c */
    public final Object mo14518c(int i8) {
        return new double[i8];
    }

    @Override // java.util.function.DoubleConsumer
    public void accept(double d8) {
        m14530x();
        double[] dArr = (double[]) this.f36707e;
        int i8 = this.f36814b;
        this.f36814b = i8 + 1;
        dArr[i8] = d8;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        InterfaceC8509D spliterator = spliterator();
        Objects.requireNonNull(spliterator);
        return new C8523S(spliterator);
    }

    @Override // p304j$.util.stream.AbstractC8669Q2, java.lang.Iterable, p304j$.lang.Iterable, p304j$.util.List, p304j$.util.Collection
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public InterfaceC8509D spliterator() {
        return new C8634J2(this, 0, this.f36815c, 0, this.f36814b);
    }

    public final String toString() {
        double[] dArr = (double[]) mo14486e();
        if (dArr.length < 200) {
            return String.format("%s[length=%d, chunks=%d]%s", getClass().getSimpleName(), Integer.valueOf(dArr.length), Integer.valueOf(this.f36815c), Arrays.toString(dArr));
        }
        return String.format("%s[length=%d, chunks=%d]%s...", getClass().getSimpleName(), Integer.valueOf(dArr.length), Integer.valueOf(this.f36815c), Arrays.toString(Arrays.copyOf(dArr, 200)));
    }
}
