package p125O4;

import java.util.Set;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p300i5.C7997V1;
import p320k5.AbstractC9375p0;
import p320k5.C9132P2;

/* renamed from: O4.I0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3283I0 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f11826m;

    /* renamed from: n */
    public final /* synthetic */ Set f11827n;

    public /* synthetic */ C3283I0(int i8, Set set) {
        this.f11826m = i8;
        this.f11827n = set;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        boolean z8;
        switch (this.f11826m) {
            case 0:
                C3374e0 c3374e0 = (C3374e0) obj;
                AbstractC5444k.m9028h(c3374e0, "it");
                if (c3374e0.m6065j()) {
                    if (this.f11827n.contains(c3374e0.f12175a)) {
                        z8 = true;
                        return Boolean.valueOf(z8);
                    }
                }
                z8 = false;
                return Boolean.valueOf(z8);
            case 1:
                C7997V1 c7997v1 = (C7997V1) obj;
                AbstractC5444k.m9028h(c7997v1, "it");
                return Boolean.valueOf(this.f11827n.contains(c7997v1.f33535b));
            default:
                C9132P2 c9132p2 = (C9132P2) obj;
                AbstractC5444k.m9028h(c9132p2, "it");
                return Boolean.valueOf(this.f11827n.contains(AbstractC9375p0.m15590a(c9132p2)));
        }
    }
}
