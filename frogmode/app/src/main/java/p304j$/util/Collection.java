package p304j$.util;

import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.SortedSet;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import p304j$.lang.Iterable;
import p304j$.util.List;
import p304j$.util.stream.Stream;
import p304j$.util.stream.StreamSupport;

/* loaded from: classes2.dex */
public interface Collection<E> extends Iterable<E> {
    @Override // p304j$.util.Collection, p304j$.lang.Iterable
    void forEach(Consumer<? super E> consumer);

    Stream<E> parallelStream();

    boolean removeIf(Predicate<? super E> predicate);

    @Override // java.lang.Iterable, p304j$.util.List, p304j$.util.Collection, p304j$.lang.Iterable
    Spliterator<E> spliterator();

    Stream<E> stream();

    <T> T[] toArray(IntFunction<T[]> intFunction);

    /* renamed from: j$.util.Collection$-EL, reason: invalid class name */
    public final /* synthetic */ class EL {
        public static /* synthetic */ Stream stream(java.util.Collection collection) {
            return collection instanceof Collection ? ((Collection) collection).stream() : CC.$default$stream(collection);
        }

        /* renamed from: b */
        public static Spliterator m14401b(java.util.Collection collection) {
            if (collection instanceof Collection) {
                return ((Collection) collection).spliterator();
            }
            if (collection instanceof LinkedHashSet) {
                return Spliterators.spliterator((LinkedHashSet) collection, 17);
            }
            if (!(collection instanceof SortedSet)) {
                return collection instanceof Set ? Spliterators.spliterator((Set) collection, 1) : collection instanceof List ? List.CC.$default$spliterator((java.util.List) collection) : CC.$default$spliterator(collection);
            }
            SortedSet sortedSet = (SortedSet) collection;
            return new C8506A(sortedSet, sortedSet);
        }

        /* renamed from: a */
        public static void m14400a(java.util.Collection collection, Consumer consumer) {
            if (collection instanceof Collection) {
                ((Collection) collection).forEach(consumer);
                return;
            }
            Objects.requireNonNull(consumer);
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                consumer.accept(it.next());
            }
        }
    }

    /* renamed from: j$.util.Collection$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static boolean $default$removeIf(java.util.Collection collection, Predicate predicate) {
            boolean removeIf;
            if (!DesugarCollections.f36390a.isInstance(collection)) {
                Objects.requireNonNull(predicate);
                Iterator<E> it = collection.iterator();
                boolean z8 = false;
                while (it.hasNext()) {
                    if (predicate.test(it.next())) {
                        it.remove();
                        z8 = true;
                    }
                }
                return z8;
            }
            Field field = DesugarCollections.f36391b;
            if (field == null) {
                try {
                    java.util.Collection collection2 = (java.util.Collection) DesugarCollections.f36392c.get(collection);
                    return collection2 instanceof Collection ? ((Collection) collection2).removeIf(predicate) : $default$removeIf(collection2, predicate);
                } catch (IllegalAccessException e3) {
                    throw new Error("Runtime illegal access in synchronized collection removeIf fall-back.", e3);
                }
            }
            try {
                synchronized (field.get(collection)) {
                    java.util.Collection collection3 = (java.util.Collection) DesugarCollections.f36392c.get(collection);
                    removeIf = collection3 instanceof Collection ? ((Collection) collection3).removeIf(predicate) : $default$removeIf(collection3, predicate);
                }
                return removeIf;
            } catch (IllegalAccessException e8) {
                throw new Error("Runtime illegal access in synchronized collection removeIf.", e8);
            }
        }

        public static Spliterator $default$spliterator(java.util.Collection collection) {
            return Spliterators.spliterator(collection, 0);
        }

        public static Stream $default$stream(java.util.Collection collection) {
            return StreamSupport.stream(EL.m14401b(collection), false);
        }
    }
}
