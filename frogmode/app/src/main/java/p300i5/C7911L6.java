package p300i5;

import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;

/* renamed from: i5.L6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7911L6 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f32791m;

    /* renamed from: n */
    public final /* synthetic */ C7851F6 f32792n;

    public /* synthetic */ C7911L6(C7851F6 c7851f6, int i8) {
        this.f32791m = i8;
        this.f32792n = c7851f6;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        boolean z8;
        boolean z9;
        C7994U7 c7994u7 = (C7994U7) obj;
        switch (this.f32791m) {
            case 0:
                AbstractC5444k.m9028h(c7994u7, "option");
                C7851F6 c7851f6 = this.f32792n;
                if (AbstractC5444k.m9023c(c7994u7.f33519a, c7851f6.f32265c)) {
                    if (c7994u7.f33523e == c7851f6.m13466k()) {
                        z8 = true;
                        return Boolean.valueOf(z8);
                    }
                }
                z8 = false;
                return Boolean.valueOf(z8);
            default:
                AbstractC5444k.m9028h(c7994u7, "option");
                C7851F6 c7851f62 = this.f32792n;
                if (AbstractC5444k.m9023c(c7994u7.f33519a, c7851f62.f32265c)) {
                    if (c7994u7.f33523e == c7851f62.m13466k()) {
                        z9 = true;
                        return Boolean.valueOf(z9);
                    }
                }
                z9 = false;
                return Boolean.valueOf(z9);
        }
    }
}
