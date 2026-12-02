package p070I0;

import java.util.Comparator;
import p041E6.C0911j;
import p121O0.C3228p;
import p350o0.C10334d;

/* renamed from: I0.G */
/* loaded from: classes3.dex */
public final class C1542G implements Comparator {

    /* renamed from: n */
    public static final C1542G f5399n = new C1542G(0);

    /* renamed from: o */
    public static final C1542G f5400o = new C1542G(1);

    /* renamed from: p */
    public static final C1542G f5401p = new C1542G(2);

    /* renamed from: m */
    public final /* synthetic */ int f5402m;

    public /* synthetic */ C1542G(int i8) {
        this.f5402m = i8;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f5402m) {
            case 0:
                C10334d m5620f = ((C3228p) obj).m5620f();
                C10334d m5620f2 = ((C3228p) obj2).m5620f();
                int compare = Float.compare(m5620f.f44135a, m5620f2.f44135a);
                if (compare != 0) {
                    return compare;
                }
                int compare2 = Float.compare(m5620f.f44136b, m5620f2.f44136b);
                if (compare2 != 0) {
                    return compare2;
                }
                int compare3 = Float.compare(m5620f.f44138d, m5620f2.f44138d);
                return compare3 != 0 ? compare3 : Float.compare(m5620f.f44137c, m5620f2.f44137c);
            case 1:
                C10334d m5620f3 = ((C3228p) obj).m5620f();
                C10334d m5620f4 = ((C3228p) obj2).m5620f();
                int compare4 = Float.compare(m5620f4.f44137c, m5620f3.f44137c);
                if (compare4 != 0) {
                    return compare4;
                }
                int compare5 = Float.compare(m5620f3.f44136b, m5620f4.f44136b);
                if (compare5 != 0) {
                    return compare5;
                }
                int compare6 = Float.compare(m5620f3.f44138d, m5620f4.f44138d);
                return compare6 != 0 ? compare6 : Float.compare(m5620f4.f44135a, m5620f3.f44135a);
            default:
                C0911j c0911j = (C0911j) obj;
                C0911j c0911j2 = (C0911j) obj2;
                int compare7 = Float.compare(((C10334d) c0911j.f3268m).f44136b, ((C10334d) c0911j2.f3268m).f44136b);
                return compare7 != 0 ? compare7 : Float.compare(((C10334d) c0911j.f3268m).f44138d, ((C10334d) c0911j2.f3268m).f44138d);
        }
    }
}
