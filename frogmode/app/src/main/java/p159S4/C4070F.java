package p159S4;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import p008B.InterfaceC0267y0;
import p041E6.C0900B;
import p129P.AbstractC3488b;
import p129P.AbstractC3489c;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p186V6.InterfaceC5045f;
import p188W.C5155q;
import p194W5.AbstractC5427e;
import p195W6.AbstractC5444k;
import p295i0.C7735n;
import p408v0.C11428g;

/* renamed from: S4.F */
/* loaded from: classes.dex */
public final class C4070F implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ boolean f14914m;

    /* renamed from: n */
    public final /* synthetic */ String f14915n;

    public C4070F(boolean z8, String str) {
        this.f14914m = z8;
        this.f14915n = str;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$OutlinedButton");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            String str = this.f14915n;
            boolean z8 = this.f14914m;
            C11428g m8936t = (z8 || str != null) ? AbstractC5427e.m8936t() : AbstractC3489c.m6442V();
            C7735n c7735n = C7735n.f31624m;
            float f8 = 18;
            AbstractC4239F0.m7398b(m8936t, null, AbstractC6079e.m10221l(c7735n, f8), 0L, c5155q, 432, 8);
            if (str == null) {
                str = z8 ? "In library" : "Add to list";
            }
            AbstractC4237E3.m7395b(str, AbstractC6075a.m10201l(c7735n, 6, 0.0f, 0.0f, 0.0f, 14), 0L, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, null, null, c5155q, 48, 3072, 122876);
            AbstractC4239F0.m7398b(AbstractC3488b.m6364E(), null, AbstractC6079e.m10221l(AbstractC6075a.m10201l(c7735n, 2, 0.0f, 0.0f, 0.0f, 14), f8), 0L, c5155q, 432, 8);
        }
        return C0900B.f3255a;
    }
}
