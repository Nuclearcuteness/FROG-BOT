package p091K4;

import java.util.Comparator;
import p195W6.AbstractC5444k;
import p320k5.C9263d5;
import p442z0.AbstractC12295c;

/* renamed from: K4.Xa */
/* loaded from: classes3.dex */
public final class C2321Xa implements Comparator {

    /* renamed from: m */
    public final /* synthetic */ int f8388m;

    /* renamed from: n */
    public final /* synthetic */ String f8389n;

    public /* synthetic */ C2321Xa(String str, int i8) {
        this.f8388m = i8;
        this.f8389n = str;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        String str = this.f8389n;
        switch (this.f8388m) {
            case 0:
                Object obj3 = C2334Ya.f8418a;
                return AbstractC12295c.m19535l(Integer.valueOf(C2334Ya.m4473a((C2308Wa) obj, str)), Integer.valueOf(C2334Ya.m4473a((C2308Wa) obj2, str)));
            case 1:
                return AbstractC12295c.m19535l(Boolean.valueOf(!AbstractC5444k.m9023c(((C9263d5) obj).f39042a, str)), Boolean.valueOf(!AbstractC5444k.m9023c(((C9263d5) obj2).f39042a, str)));
            default:
                return AbstractC12295c.m19535l(Boolean.valueOf(!AbstractC5444k.m9023c((String) obj, str)), Boolean.valueOf(!AbstractC5444k.m9023c((String) obj2, str)));
        }
    }
}
