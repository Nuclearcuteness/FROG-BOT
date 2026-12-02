package p175U4;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import p008B.AbstractC0203L;
import p008B.InterfaceC0267y0;
import p041E6.C0900B;
import p085J7.AbstractC1957d;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p186V6.InterfaceC5045f;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p295i0.C7735n;
import p408v0.C11428g;

/* renamed from: U4.p */
/* loaded from: classes3.dex */
public final class C4791p implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f19003m;

    public C4791p(int i8) {
        this.f19003m = i8;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$FilledTonalButton");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C11428g m4087v = AbstractC1957d.m4087v();
            C7735n c7735n = C7735n.f31624m;
            AbstractC4239F0.m7398b(m4087v, null, AbstractC6079e.m10221l(c7735n, 18), 0L, c5155q, 432, 8);
            AbstractC4237E3.m7395b(AbstractC0203L.m514o(new StringBuilder("Save "), this.f19003m, " as MP4"), AbstractC6075a.m10201l(c7735n, 6, 0.0f, 0.0f, 0.0f, 14), 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 48, 0, 131068);
        }
        return C0900B.f3255a;
    }
}
