package p329l5;

import p041E6.C0900B;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5045f;
import p195W6.AbstractC5444k;
import p320k5.C9132P2;
import p320k5.C9181U7;

/* renamed from: l5.f */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9870f implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f42029m;

    /* renamed from: n */
    public final /* synthetic */ C9181U7 f42030n;

    /* renamed from: o */
    public final /* synthetic */ C9132P2 f42031o;

    public /* synthetic */ C9870f(C9181U7 c9181u7, C9132P2 c9132p2, int i8) {
        this.f42029m = i8;
        this.f42030n = c9181u7;
        this.f42031o = c9132p2;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        String str = (String) obj;
        Long l8 = (Long) obj2;
        switch (this.f42029m) {
            case 0:
                long longValue = l8.longValue();
                long longValue2 = ((Long) obj3).longValue();
                AbstractC5444k.m9028h(str, "<unused var>");
                if (longValue2 > 30000) {
                    this.f42030n.f38641c.m15212k(this.f42031o, 1, AbstractC3487a.m6300D(longValue / longValue2, 0.0f, 1.0f), false);
                }
                break;
            default:
                long longValue3 = l8.longValue();
                long longValue4 = ((Long) obj3).longValue();
                AbstractC5444k.m9028h(str, "<unused var>");
                if (longValue4 > 30000) {
                    this.f42030n.f38641c.m15212k(this.f42031o, 1, AbstractC3487a.m6300D(longValue3 / longValue4, 0.0f, 1.0f), false);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
