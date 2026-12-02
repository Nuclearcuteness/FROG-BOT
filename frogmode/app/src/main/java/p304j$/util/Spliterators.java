package p304j$.util;

import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class Spliterators {

    /* renamed from: a */
    public static final C8529Y f36417a = new C8529Y();

    /* renamed from: b */
    public static final C8527W f36418b = new C8527W();

    /* renamed from: c */
    public static final C8528X f36419c = new C8528X();

    /* renamed from: d */
    public static final C8526V f36420d = new C8526V();

    /* renamed from: a */
    public static void m14411a(int i8, int i9, int i10) {
        if (i9 <= i10) {
            if (i9 < 0) {
                throw new ArrayIndexOutOfBoundsException(i9);
            }
            if (i10 > i8) {
                throw new ArrayIndexOutOfBoundsException(i10);
            }
            return;
        }
        throw new ArrayIndexOutOfBoundsException("origin(" + i9 + ") > fence(" + i10 + ")");
    }

    public static <T> Spliterator<T> spliterator(Collection<? extends T> collection, int i8) {
        return new C8532a0((Collection) Objects.requireNonNull(collection), i8);
    }

    public static <T> Spliterator<T> spliteratorUnknownSize(Iterator<? extends T> it, int i8) {
        return new C8532a0((Iterator) Objects.requireNonNull(it), i8);
    }
}
