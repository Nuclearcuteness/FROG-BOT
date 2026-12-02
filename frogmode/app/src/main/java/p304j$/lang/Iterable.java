package p304j$.lang;

import java.util.Iterator;
import java.util.function.Consumer;
import p304j$.util.Objects;
import p304j$.util.Spliterator;

/* loaded from: classes2.dex */
public interface Iterable<T> {
    void forEach(Consumer<? super T> consumer);

    Spliterator<T> spliterator();

    /* renamed from: j$.lang.Iterable$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$forEach(java.lang.Iterable iterable, Consumer consumer) {
            Objects.requireNonNull(consumer);
            Iterator<T> it = iterable.iterator();
            while (it.hasNext()) {
                consumer.accept(it.next());
            }
        }
    }
}
