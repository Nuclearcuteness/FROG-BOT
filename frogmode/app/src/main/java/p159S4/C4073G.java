package p159S4;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import p008B.InterfaceC0267y0;
import p013B4.C0339a;
import p017C.C0404d;
import p039E4.AbstractC0802E;
import p039E4.C0799B;
import p041E6.C0900B;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p141Q4.C3693q;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p184V4.AbstractC4912E0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5147m;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p295i0.C7735n;

/* renamed from: S4.G */
/* loaded from: classes.dex */
public final class C4073G implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f14924m = 0;

    /* renamed from: n */
    public final /* synthetic */ String f14925n;

    /* renamed from: o */
    public final /* synthetic */ Object f14926o;

    public C4073G(C3693q c3693q, String str, C0799B c0799b) {
        this.f14925n = str;
        this.f14926o = c0799b;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f14924m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$Button");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    C7735n c7735n = C7735n.f31624m;
                    c5155q.m8506Y(1872983897);
                    AbstractC4239F0.m7398b(AbstractC3487a.m6312Q(), null, AbstractC6079e.m10221l(c7735n, 19), 0L, c5155q, 432, 8);
                    c5155q.m8536q(false);
                    String str = this.f14925n;
                    boolean m6374O = AbstractC3488b.m6374O(str);
                    String str2 = "Watch";
                    C0799B c0799b = (C0799B) this.f14926o;
                    if (m6374O) {
                        boolean z8 = c0799b != null;
                        if (AbstractC3488b.m6374O(str) && z8) {
                            str2 = "Continue movie";
                        } else if (AbstractC3488b.m6374O(str)) {
                            str2 = "Watch movie";
                        } else if (z8) {
                            str2 = "Continue";
                        }
                    } else if (c0799b != null) {
                        str2 = AbstractC5147m.m8427F("Continue ", AbstractC0802E.m1836b(c0799b.f2864d));
                    }
                    AbstractC4237E3.m7395b(str2, AbstractC6075a.m10201l(c7735n, 5, 0.0f, 0.0f, 0.0f, 14), 0L, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, null, null, c5155q, 48, 3072, 122876);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    boolean z9 = this.f14925n == null;
                    c5155q2.m8506Y(5004770);
                    InterfaceC5042c interfaceC5042c = (InterfaceC5042c) this.f14926o;
                    boolean m8520g = c5155q2.m8520g(interfaceC5042c);
                    Object m8497O = c5155q2.m8497O();
                    if (m8520g || m8497O == C5145l.f20694a) {
                        m8497O = new C0339a(8, interfaceC5042c);
                        c5155q2.m8525i0(m8497O);
                    }
                    c5155q2.m8536q(false);
                    AbstractC4912E0.m8165b("All", z9, (InterfaceC5040a) m8497O, null, c5155q2, 6, 8);
                }
                break;
        }
        return C0900B.f3255a;
    }

    public C4073G(String str, InterfaceC5042c interfaceC5042c) {
        this.f14925n = str;
        this.f14926o = interfaceC5042c;
    }
}
