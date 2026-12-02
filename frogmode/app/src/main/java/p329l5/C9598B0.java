package p329l5;

import java.util.List;
import p017C.C0404d;
import p041E6.C0900B;
import p050F6.C1157z;
import p186V6.InterfaceC5045f;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p320k5.C9181U7;
import p320k5.C9199W7;

/* renamed from: l5.B0 */
/* loaded from: classes3.dex */
public final class C9598B0 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f40453m;

    /* renamed from: n */
    public final /* synthetic */ C9181U7 f40454n;

    /* renamed from: o */
    public final /* synthetic */ C9199W7 f40455o;

    /* renamed from: p */
    public final /* synthetic */ int f40456p;

    public /* synthetic */ C9598B0(C9181U7 c9181u7, C9199W7 c9199w7, int i8, int i9) {
        this.f40453m = i9;
        this.f40454n = c9181u7;
        this.f40455o = c9199w7;
        this.f40456p = i8;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f40453m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    C9199W7 c9199w7 = this.f40455o;
                    List list = c9199w7 != null ? c9199w7.f38776b : null;
                    if (list == null) {
                        list = C1157z.f3959m;
                    }
                    AbstractC9802X7.m16007t(this.f40456p, 48, c5155q, "Popular tracks", list, this.f40454n);
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    C9199W7 c9199w72 = this.f40455o;
                    List list2 = c9199w72 != null ? c9199w72.f38778d : null;
                    if (list2 == null) {
                        list2 = C1157z.f3959m;
                    }
                    AbstractC9802X7.m16007t(this.f40456p, 48, c5155q2, "Artists", list2, this.f40454n);
                }
                break;
            case 2:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue3 & 17) == 16 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    C9199W7 c9199w73 = this.f40455o;
                    List list3 = c9199w73 != null ? c9199w73.f38776b : null;
                    if (list3 == null) {
                        list3 = C1157z.f3959m;
                    }
                    AbstractC9802X7.m16007t(this.f40456p, 48, c5155q3, "Recently added", list3, this.f40454n);
                }
                break;
            case 3:
                C5155q c5155q4 = (C5155q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue4 & 17) == 16 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    C9199W7 c9199w74 = this.f40455o;
                    List list4 = c9199w74 != null ? c9199w74.f38777c : null;
                    if (list4 == null) {
                        list4 = C1157z.f3959m;
                    }
                    AbstractC9802X7.m16007t(this.f40456p, 48, c5155q4, "Science fiction", list4, this.f40454n);
                }
                break;
            case 4:
                C5155q c5155q5 = (C5155q) obj2;
                int intValue5 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue5 & 17) == 16 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    C9199W7 c9199w75 = this.f40455o;
                    List list5 = c9199w75 != null ? c9199w75.f38778d : null;
                    if (list5 == null) {
                        list5 = C1157z.f3959m;
                    }
                    AbstractC9802X7.m16007t(this.f40456p, 48, c5155q5, "Crime & mystery", list5, this.f40454n);
                }
                break;
            default:
                C5155q c5155q6 = (C5155q) obj2;
                int intValue6 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue6 & 17) == 16 && c5155q6.m8487E()) {
                    c5155q6.m8500S();
                } else {
                    C9199W7 c9199w76 = this.f40455o;
                    List list6 = c9199w76 != null ? c9199w76.f38777c : null;
                    if (list6 == null) {
                        list6 = C1157z.f3959m;
                    }
                    AbstractC9802X7.m16007t(this.f40456p, 48, c5155q6, "Trending albums", list6, this.f40454n);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
