package p304j$.util.stream;

import java.util.Arrays;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import p304j$.com.android.tools.p305r8.AbstractC8385a;
import p304j$.util.C8521P;
import p304j$.util.InterfaceC8512G;
import p304j$.util.Objects;

/* renamed from: j$.util.stream.M2 */
/* loaded from: classes2.dex */
public class C8649M2 extends AbstractC8669Q2 implements IntConsumer {
    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return AbstractC8385a.m14042c(this, intConsumer);
    }

    @Override // p304j$.util.stream.AbstractC8669Q2
    /* renamed from: s */
    public final void mo14519s(Object obj, int i8, int i9, Object obj2) {
        int[] iArr = (int[]) obj;
        IntConsumer intConsumer = (IntConsumer) obj2;
        while (i8 < i9) {
            intConsumer.accept(iArr[i8]);
            i8++;
        }
    }

    @Override // p304j$.util.stream.AbstractC8669Q2
    /* renamed from: t */
    public final int mo14520t(Object obj) {
        return ((int[]) obj).length;
    }

    @Override // java.lang.Iterable, p304j$.lang.Iterable
    public final void forEach(Consumer consumer) {
        if (consumer instanceof IntConsumer) {
            mo14487f((IntConsumer) consumer);
        } else {
            if (AbstractC8605D3.f36600a) {
                AbstractC8605D3.m14494a(getClass(), "{0} calling SpinedBuffer.OfInt.forEach(Consumer)");
                throw null;
            }
            AbstractC8385a.m14050k((C8644L2) spliterator(), consumer);
        }
    }

    @Override // p304j$.util.stream.AbstractC8669Q2
    /* renamed from: w */
    public final Object[] mo14521w() {
        return new int[8][];
    }

    @Override // p304j$.util.stream.AbstractC8669Q2
    /* renamed from: c */
    public final Object mo14518c(int i8) {
        return new int[i8];
    }

    @Override // java.util.function.IntConsumer
    public void accept(int i8) {
        m14530x();
        int[] iArr = (int[]) this.f36707e;
        int i9 = this.f36814b;
        this.f36814b = i9 + 1;
        iArr[i9] = i8;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        InterfaceC8512G spliterator = spliterator();
        Objects.requireNonNull(spliterator);
        return new C8521P(spliterator);
    }

    @Override // p304j$.util.stream.AbstractC8669Q2, java.lang.Iterable, p304j$.lang.Iterable, p304j$.util.List, p304j$.util.Collection
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public InterfaceC8512G spliterator() {
        return new C8644L2(this, 0, this.f36815c, 0, this.f36814b);
    }

    public final String toString() {
        int[] iArr = (int[]) mo14486e();
        if (iArr.length < 200) {
            return String.format("%s[length=%d, chunks=%d]%s", getClass().getSimpleName(), Integer.valueOf(iArr.length), Integer.valueOf(this.f36815c), Arrays.toString(iArr));
        }
        return String.format("%s[length=%d, chunks=%d]%s...", getClass().getSimpleName(), Integer.valueOf(iArr.length), Integer.valueOf(this.f36815c), Arrays.toString(Arrays.copyOf(iArr, 200)));
    }
}
