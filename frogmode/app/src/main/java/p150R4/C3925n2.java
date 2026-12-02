package p150R4;

import com.google.android.gms.internal.cast.AbstractC6569A;
import p008B.C0183B;
import p041E6.C0900B;
import p167T4.AbstractC4582z;
import p186V6.InterfaceC5046g;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p320k5.C9402s0;
import p320k5.EnumC9062H4;
import p399u.C11187j;

/* renamed from: R4.n2 */
/* loaded from: classes3.dex */
public final class C3925n2 implements InterfaceC5046g {

    /* renamed from: m */
    public final /* synthetic */ int f14357m;

    /* renamed from: n */
    public final /* synthetic */ Object f14358n;

    public /* synthetic */ C3925n2(int i8, Object obj) {
        this.f14357m = i8;
        this.f14358n = obj;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.f14357m) {
            case 0:
                ((Boolean) obj2).getClass();
                C5155q c5155q = (C5155q) obj3;
                int intValue = ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue & 129) == 128 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC4582z.m7611j("Filter", (String) this.f14358n, null, null, null, null, c5155q, 3462, 48);
                }
                break;
            default:
                EnumC9062H4 enumC9062H4 = (EnumC9062H4) obj2;
                ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C11187j) obj, "$this$AnimatedContent");
                AbstractC5444k.m9028h(enumC9062H4, "mode");
                AbstractC6569A.m11664o(((C9402s0) this.f14358n).m15643m(enumC9062H4), (C5155q) obj3, 0);
                break;
        }
        return C0900B.f3255a;
    }
}
