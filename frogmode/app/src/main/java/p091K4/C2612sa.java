package p091K4;

import java.util.ArrayList;
import java.util.Comparator;
import p442z0.AbstractC12295c;

/* renamed from: K4.sa */
/* loaded from: classes3.dex */
public final class C2612sa implements Comparator {

    /* renamed from: m */
    public final /* synthetic */ int f9377m = 0;

    /* renamed from: n */
    public final /* synthetic */ boolean f9378n;

    /* renamed from: o */
    public final /* synthetic */ Object f9379o;

    public C2612sa(C2598ra c2598ra, boolean z8) {
        this.f9379o = c2598ra;
        this.f9378n = z8;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Integer num;
        switch (this.f9377m) {
            case 0:
                int compare = ((C2598ra) this.f9379o).compare(obj, obj2);
                if (compare != 0) {
                    return compare;
                }
                C2584qa c2584qa = (C2584qa) obj;
                boolean z8 = this.f9378n;
                return AbstractC12295c.m19535l((z8 && c2584qa.f9302e) ? 0 : 1, (z8 && ((C2584qa) obj2).f9302e) ? 0 : 1);
            default:
                int intValue = ((Number) obj).intValue();
                ArrayList arrayList = (ArrayList) this.f9379o;
                int i8 = 0;
                boolean z9 = this.f9378n;
                if (z9) {
                    Integer num2 = (Integer) arrayList.get(intValue);
                    num = Integer.valueOf(num2 != null ? num2.intValue() : 0);
                } else {
                    num = 0;
                }
                int intValue2 = ((Number) obj2).intValue();
                if (z9) {
                    Integer num3 = (Integer) arrayList.get(intValue2);
                    i8 = Integer.valueOf(num3 != null ? num3.intValue() : 0);
                }
                return AbstractC12295c.m19535l(num, i8);
        }
    }

    public C2612sa(ArrayList arrayList, boolean z8) {
        this.f9378n = z8;
        this.f9379o = arrayList;
    }
}
