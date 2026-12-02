package p039E4;

import java.util.Comparator;
import java.util.Set;
import p109M4.C3028Y;
import p437y4.C12263z1;
import p442z0.AbstractC12295c;

/* renamed from: E4.D */
/* loaded from: classes.dex */
public final class C0801D implements Comparator {

    /* renamed from: m */
    public final /* synthetic */ int f2876m;

    public /* synthetic */ C0801D(int i8) {
        this.f2876m = i8;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f2876m) {
            case 0:
                return AbstractC12295c.m19535l(Long.valueOf(((C0799B) obj2).f2870j), Long.valueOf(((C0799B) obj).f2870j));
            case 1:
                return AbstractC12295c.m19535l(Long.valueOf(C3028Y.m5316l(((C3028Y) obj2).f10913c)), Long.valueOf(C3028Y.m5316l(((C3028Y) obj).f10913c)));
            default:
                C12263z1 c12263z1 = C12263z1.f51811a;
                Set set = C12263z1.f51824n;
                return AbstractC12295c.m19535l(Boolean.valueOf(set.contains((String) obj2)), Boolean.valueOf(set.contains((String) obj)));
        }
    }
}
