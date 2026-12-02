package p071I1;

import java.util.ArrayList;

/* renamed from: I1.K */
/* loaded from: classes3.dex */
public final class C1673K implements InterfaceC1672J {

    /* renamed from: a */
    public final int f5852a;

    /* renamed from: b */
    public final /* synthetic */ AbstractC1675M f5853b;

    public C1673K(AbstractC1675M abstractC1675M, int i8) {
        this.f5853b = abstractC1675M;
        this.f5852a = i8;
    }

    @Override // p071I1.InterfaceC1672J
    /* renamed from: a */
    public final boolean mo3608a(ArrayList arrayList, ArrayList arrayList2) {
        AbstractC1675M abstractC1675M = this.f5853b;
        AbstractComponentCallbacksC1710u abstractComponentCallbacksC1710u = abstractC1675M.f5896z;
        int i8 = this.f5852a;
        if (abstractComponentCallbacksC1710u == null || i8 >= 0 || !abstractComponentCallbacksC1710u.m3749i().m3626Q()) {
            return abstractC1675M.m3627R(arrayList, arrayList2, i8, 1);
        }
        return false;
    }
}
