package p091K4;

import java.util.Comparator;
import p125O4.C3444s1;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;

/* renamed from: K4.ra */
/* loaded from: classes3.dex */
public final class C2598ra implements Comparator {

    /* renamed from: m */
    public final /* synthetic */ int f9342m;

    /* renamed from: n */
    public final /* synthetic */ boolean f9343n;

    public /* synthetic */ C2598ra(int i8, boolean z8) {
        this.f9342m = i8;
        this.f9343n = z8;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f9342m) {
            case 0:
                C2584qa c2584qa = (C2584qa) obj;
                Integer num = 0;
                boolean z8 = this.f9343n;
                Integer num2 = (z8 && AbstractC5444k.m9023c(c2584qa.f9301d, "eng")) ? 1 : num;
                C2584qa c2584qa2 = (C2584qa) obj2;
                if (z8 && AbstractC5444k.m9023c(c2584qa2.f9301d, "eng")) {
                    num = 1;
                }
                return AbstractC12295c.m19535l(num2, num);
            default:
                C3444s1 c3444s1 = (C3444s1) obj;
                Integer num3 = 1;
                boolean z9 = this.f9343n;
                Integer num4 = (z9 && c3444s1.f12440c) ? 0 : num3;
                C3444s1 c3444s12 = (C3444s1) obj2;
                if (z9 && c3444s12.f12440c) {
                    num3 = 0;
                }
                return AbstractC12295c.m19535l(num4, num3);
        }
    }
}
