package p304j$.util;

import java.util.Collections;
import java.util.Comparator;
import java.util.function.Function;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;
import p304j$.util.Comparator;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: j$.util.d */
/* loaded from: classes2.dex */
public final class EnumC8561d implements Comparator, Comparator {
    public static final EnumC8561d INSTANCE;

    /* renamed from: a */
    public static final /* synthetic */ EnumC8561d[] f36527a;

    @Override // java.util.Comparator, p304j$.util.Comparator
    public final /* synthetic */ Comparator thenComparing(Comparator comparator) {
        return Comparator.CC.$default$thenComparing(this, comparator);
    }

    @Override // java.util.Comparator, p304j$.util.Comparator
    public final /* synthetic */ java.util.Comparator thenComparing(Function function) {
        return Comparator.CC.$default$thenComparing(this, function);
    }

    @Override // java.util.Comparator, p304j$.util.Comparator
    public final /* synthetic */ java.util.Comparator thenComparing(Function function, java.util.Comparator comparator) {
        return Comparator.CC.$default$thenComparing(this, function, comparator);
    }

    @Override // java.util.Comparator, p304j$.util.Comparator
    public final /* synthetic */ java.util.Comparator thenComparingDouble(ToDoubleFunction toDoubleFunction) {
        return Comparator.CC.$default$thenComparingDouble(this, toDoubleFunction);
    }

    @Override // java.util.Comparator, p304j$.util.Comparator
    public final /* synthetic */ java.util.Comparator thenComparingInt(ToIntFunction toIntFunction) {
        java.util.Comparator m14402a;
        m14402a = Comparator.EL.m14402a(this, Comparator.CC.comparingInt(toIntFunction));
        return m14402a;
    }

    @Override // java.util.Comparator, p304j$.util.Comparator
    public final /* synthetic */ java.util.Comparator thenComparingLong(ToLongFunction toLongFunction) {
        return Comparator.CC.$default$thenComparingLong(this, toLongFunction);
    }

    public static EnumC8561d valueOf(String str) {
        return (EnumC8561d) Enum.valueOf(EnumC8561d.class, str);
    }

    public static EnumC8561d[] values() {
        return (EnumC8561d[]) f36527a.clone();
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ((Comparable) obj).compareTo((Comparable) obj2);
    }

    static {
        EnumC8561d enumC8561d = new EnumC8561d("INSTANCE", 0);
        INSTANCE = enumC8561d;
        f36527a = new EnumC8561d[]{enumC8561d};
    }

    @Override // java.util.Comparator, p304j$.util.Comparator
    public final java.util.Comparator reversed() {
        return Collections.reverseOrder();
    }
}
