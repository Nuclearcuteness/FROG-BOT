package p076I6;

import java.util.Comparator;
import java.util.function.Function;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;
import java.util.function.ToLongFunction;
import p195W6.AbstractC5444k;
import p304j$.util.Comparator;

/* renamed from: I6.c */
/* loaded from: classes.dex */
public final class C1792c implements Comparator, p304j$.util.Comparator {

    /* renamed from: n */
    public static final C1792c f6367n = new C1792c(0);

    /* renamed from: o */
    public static final C1792c f6368o = new C1792c(1);

    /* renamed from: m */
    public final /* synthetic */ int f6369m;

    public /* synthetic */ C1792c(int i8) {
        this.f6369m = i8;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f6369m) {
            case 0:
                Comparable comparable = (Comparable) obj;
                Comparable comparable2 = (Comparable) obj2;
                AbstractC5444k.m9028h(comparable, "a");
                AbstractC5444k.m9028h(comparable2, "b");
                return comparable.compareTo(comparable2);
            default:
                Comparable comparable3 = (Comparable) obj;
                Comparable comparable4 = (Comparable) obj2;
                AbstractC5444k.m9028h(comparable3, "a");
                AbstractC5444k.m9028h(comparable4, "b");
                return comparable4.compareTo(comparable3);
        }
    }

    @Override // java.util.Comparator, p304j$.util.Comparator
    public final Comparator reversed() {
        switch (this.f6369m) {
            case 0:
                return f6368o;
            default:
                return f6367n;
        }
    }

    @Override // java.util.Comparator, p304j$.util.Comparator
    public final /* synthetic */ Comparator thenComparing(Comparator comparator) {
        int i8 = this.f6369m;
        return Comparator.CC.$default$thenComparing(this, comparator);
    }

    @Override // java.util.Comparator, p304j$.util.Comparator
    public final /* synthetic */ java.util.Comparator thenComparingDouble(ToDoubleFunction toDoubleFunction) {
        int i8 = this.f6369m;
        return Comparator.CC.$default$thenComparingDouble(this, toDoubleFunction);
    }

    @Override // java.util.Comparator, p304j$.util.Comparator
    public final /* synthetic */ java.util.Comparator thenComparingInt(ToIntFunction toIntFunction) {
        java.util.Comparator m14402a;
        int i8 = this.f6369m;
        m14402a = Comparator.EL.m14402a(this, Comparator.CC.comparingInt(toIntFunction));
        return m14402a;
    }

    @Override // java.util.Comparator, p304j$.util.Comparator
    public final /* synthetic */ java.util.Comparator thenComparingLong(ToLongFunction toLongFunction) {
        int i8 = this.f6369m;
        return Comparator.CC.$default$thenComparingLong(this, toLongFunction);
    }

    @Override // java.util.Comparator, p304j$.util.Comparator
    public final /* synthetic */ java.util.Comparator thenComparing(Function function) {
        int i8 = this.f6369m;
        return Comparator.CC.$default$thenComparing(this, function);
    }

    @Override // java.util.Comparator, p304j$.util.Comparator
    public final /* synthetic */ java.util.Comparator thenComparing(Function function, java.util.Comparator comparator) {
        int i8 = this.f6369m;
        return Comparator.CC.$default$thenComparing(this, function, comparator);
    }
}
