package p273f5;

import java.util.Comparator;
import p039E4.C0799B;
import p041E6.C0911j;
import p442z0.AbstractC12295c;

/* renamed from: f5.e */
/* loaded from: classes3.dex */
public final class C7254e implements Comparator {

    /* renamed from: m */
    public final /* synthetic */ int f29498m;

    public /* synthetic */ C7254e(int i8) {
        this.f29498m = i8;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f29498m) {
            case 0:
                return AbstractC12295c.m19535l(Long.valueOf(((C0799B) obj2).f2870j), Long.valueOf(((C0799B) obj).f2870j));
            default:
                return AbstractC12295c.m19535l((Integer) ((C0911j) obj).f3269n, (Integer) ((C0911j) obj2).f3269n);
        }
    }
}
