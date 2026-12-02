package p159S4;

import androidx.compose.foundation.layout.AbstractC6079e;
import p008B.InterfaceC0267y0;
import p041E6.C0900B;
import p153R7.AbstractC4002a;
import p162T.AbstractC4239F0;
import p169T7.AbstractC4587d;
import p186V6.InterfaceC5045f;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p295i0.C7735n;
import p408v0.C11428g;

/* renamed from: S4.J1 */
/* loaded from: classes3.dex */
public final class C4084J1 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ boolean f14965m;

    /* renamed from: n */
    public final /* synthetic */ String f14966n;

    /* renamed from: o */
    public final /* synthetic */ boolean f14967o;

    public C4084J1(String str, boolean z8, boolean z9) {
        this.f14965m = z8;
        this.f14966n = str;
        this.f14967o = z9;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$Button");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C11428g m7659u = this.f14965m ? AbstractC4587d.m7659u() : AbstractC4002a.m7179u();
            String str = this.f14966n;
            if (str == null) {
                str = this.f14967o ? "In library" : "Add to list";
            }
            AbstractC4239F0.m7398b(m7659u, str, AbstractC6079e.m10221l(C7735n.f31624m, 20), 0L, c5155q, 384, 8);
        }
        return C0900B.f3255a;
    }
}
