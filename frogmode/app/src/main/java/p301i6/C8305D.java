package p301i6;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;
import p188W.AbstractC5147m;

/* renamed from: i6.D */
/* loaded from: classes3.dex */
public final class C8305D extends AbstractC8350l0 implements Serializable {

    /* renamed from: m */
    public final Comparator[] f35890m;

    public C8305D(C8365t c8365t, C8365t c8365t2) {
        this.f35890m = new Comparator[]{c8365t, c8365t2};
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i8 = 0;
        while (true) {
            Comparator[] comparatorArr = this.f35890m;
            if (i8 >= comparatorArr.length) {
                return 0;
            }
            int compare = comparatorArr[i8].compare(obj, obj2);
            if (compare != 0) {
                return compare;
            }
            i8++;
        }
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C8305D) {
            return Arrays.equals(this.f35890m, ((C8305D) obj).f35890m);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f35890m);
    }

    public final String toString() {
        return AbstractC5147m.m8448s(new StringBuilder("Ordering.compound("), Arrays.toString(this.f35890m), ")");
    }
}
