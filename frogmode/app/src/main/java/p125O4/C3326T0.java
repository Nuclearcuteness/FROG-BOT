package p125O4;

import java.util.Comparator;
import p442z0.AbstractC12295c;

/* renamed from: O4.T0 */
/* loaded from: classes.dex */
public final class C3326T0 implements Comparator {

    /* renamed from: m */
    public final /* synthetic */ int f11964m;

    public /* synthetic */ C3326T0(int i8) {
        this.f11964m = i8;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f11964m) {
            case 0:
                return AbstractC12295c.m19535l(Long.valueOf(((C3395i1) obj2).m6089b()), Long.valueOf(((C3395i1) obj).m6089b()));
            default:
                return AbstractC12295c.m19535l(Long.valueOf(((C3356a2) obj2).m5992d()), Long.valueOf(((C3356a2) obj).m5992d()));
        }
    }
}
