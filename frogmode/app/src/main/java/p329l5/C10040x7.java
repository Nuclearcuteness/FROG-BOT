package p329l5;

import java.util.List;
import p017C.C0404d;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p186V6.InterfaceC5045f;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p320k5.C9181U7;
import p320k5.EnumC9062H4;

/* renamed from: l5.x7 */
/* loaded from: classes3.dex */
public final class C10040x7 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f43089m;

    /* renamed from: n */
    public final /* synthetic */ C9181U7 f43090n;

    /* renamed from: o */
    public final /* synthetic */ List f43091o;

    /* renamed from: p */
    public final /* synthetic */ int f43092p;

    public /* synthetic */ C10040x7(C9181U7 c9181u7, List list, int i8, int i9) {
        this.f43089m = i9;
        this.f43090n = c9181u7;
        this.f43091o = list;
        this.f43092p = i8;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f43089m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC9802X7.m16007t(this.f43092p, 48, c5155q, "Trending posts", this.f43091o, this.f43090n);
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC9802X7.m16012y(this.f43090n, AbstractC1147p.m2326l1(AbstractC1147p.m2324j1(this.f43091o, new C9661I0(11)), 10), this.f43092p, c5155q2, 0);
                }
                break;
            case 2:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue3 & 17) == 16 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    C9181U7 c9181u7 = this.f43090n;
                    EnumC9062H4 enumC9062H4 = c9181u7.f38639a;
                    AbstractC9802X7.m16007t(this.f43092p, 0, c5155q3, enumC9062H4 == EnumC9062H4.f37937r ? "New Episodes" : enumC9062H4 == EnumC9062H4.f37938s ? "Recently Updated" : enumC9062H4 == EnumC9062H4.f37939t ? "Now Playing" : enumC9062H4 == EnumC9062H4.f37941v ? "Live Channels" : "On The Air", this.f43091o, c9181u7);
                }
                break;
            case 3:
                C5155q c5155q4 = (C5155q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue4 & 17) == 16 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    AbstractC9802X7.m16012y(this.f43090n, this.f43091o, this.f43092p, c5155q4, 0);
                }
                break;
            default:
                C5155q c5155q5 = (C5155q) obj2;
                int intValue5 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue5 & 17) == 16 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    AbstractC9802X7.m16007t(this.f43092p, 48, c5155q5, "Trending Now", this.f43091o, this.f43090n);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
