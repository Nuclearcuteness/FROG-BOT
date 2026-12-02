package p301i6;

import java.io.Serializable;

/* renamed from: i6.k0 */
/* loaded from: classes3.dex */
public final class C8348k0 extends AbstractC8350l0 implements Serializable {

    /* renamed from: n */
    public static final C8348k0 f35963n = new C8348k0(0);

    /* renamed from: o */
    public static final C8348k0 f35964o = new C8348k0(1);

    /* renamed from: m */
    public final /* synthetic */ int f35965m;

    public /* synthetic */ C8348k0(int i8) {
        this.f35965m = i8;
    }

    @Override // p301i6.AbstractC8350l0
    /* renamed from: a */
    public final AbstractC8350l0 mo13960a() {
        switch (this.f35965m) {
            case 0:
                return f35964o;
            default:
                return f35963n;
        }
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f35965m) {
            case 0:
                Comparable comparable = (Comparable) obj;
                Comparable comparable2 = (Comparable) obj2;
                comparable.getClass();
                comparable2.getClass();
                return comparable.compareTo(comparable2);
            default:
                Comparable comparable3 = (Comparable) obj;
                Comparable comparable4 = (Comparable) obj2;
                comparable3.getClass();
                if (comparable3 == comparable4) {
                    return 0;
                }
                return comparable4.compareTo(comparable3);
        }
    }

    public final String toString() {
        switch (this.f35965m) {
            case 0:
                return "Ordering.natural()";
            default:
                return "Ordering.natural().reverse()";
        }
    }
}
