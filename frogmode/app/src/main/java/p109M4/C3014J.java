package p109M4;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.p231ui.focus.AbstractC6093a;
import com.frogmode.skeleton.R;
import p008B.AbstractC0203L;
import p008B.InterfaceC0267y0;
import p017C.C0404d;
import p041E6.C0900B;
import p085J7.AbstractC1965l;
import p129P.AbstractC3487a;
import p140Q3.AbstractC3656a;
import p141Q4.AbstractC3682f;
import p141Q4.C3679c;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4352e2;
import p162T.AbstractC4425t0;
import p167T4.C4535J;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p239b5.AbstractC6426z0;
import p239b5.C6416u0;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p342n0.C10257p;
import p359p0.C10548x;
import p408v0.C11428g;

/* renamed from: M4.J */
/* loaded from: classes3.dex */
public final class C3014J implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f10866m;

    /* renamed from: n */
    public final /* synthetic */ boolean f10867n;

    public /* synthetic */ C3014J(int i8, boolean z8) {
        this.f10866m = i8;
        this.f10867n = z8;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f10866m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC4237E3.m7395b(this.f10867n ? "Preparing…" : "Share report", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 0, 0, 131070);
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$Button");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    C7735n c7735n = C7735n.f31624m;
                    if (this.f10867n) {
                        c5155q2.m8506Y(-906924509);
                        AbstractC4352e2.m7457b(2, 0, 390, 24, ((C10548x) c5155q2.m8530l(AbstractC4425t0.f17068a)).f44723a, 0L, c5155q2, AbstractC6079e.m10221l(c7735n, 18));
                        c5155q2.m8536q(false);
                    } else {
                        c5155q2.m8506Y(-906606139);
                        AbstractC4239F0.m7398b(AbstractC3487a.m6310O(), "Download", AbstractC6079e.m10221l(c7735n, 20), 0L, c5155q2, 432, 8);
                        c5155q2.m8536q(false);
                    }
                }
                break;
            case 2:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$Button");
                if ((intValue3 & 17) == 16 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    boolean z8 = this.f10867n;
                    AbstractC4239F0.m7397a(AbstractC4759u.m7873Q(z8 ? R.drawable.ic_sort_descending : R.drawable.ic_sort_ascending, 0, c5155q3), z8 ? "Newest first" : "Oldest first", AbstractC6079e.m10221l(C7735n.f31624m, 20), 0L, c5155q3, 384, 8);
                }
                break;
            case 3:
                InterfaceC7738q interfaceC7738q = (InterfaceC7738q) obj;
                C5155q c5155q4 = (C5155q) obj2;
                ((Number) obj3).intValue();
                AbstractC5444k.m9028h(interfaceC7738q, "$this$composed");
                c5155q4.m8506Y(2026907456);
                C3679c c3679c = (C3679c) c5155q4.m8530l(AbstractC3682f.f13371a);
                c5155q4.m8506Y(1849434622);
                Object m8497O = c5155q4.m8497O();
                C5112U c5112u = C5145l.f20694a;
                if (m8497O == c5112u) {
                    m8497O = AbstractC0203L.m520u(c5155q4);
                }
                C10257p c10257p = (C10257p) m8497O;
                c5155q4.m8536q(false);
                boolean z9 = c3679c.m6847i() && this.f10867n;
                if (z9) {
                    C0900B c0900b = C0900B.f3255a;
                    c5155q4.m8506Y(5004770);
                    Object m8497O2 = c5155q4.m8497O();
                    if (m8497O2 == c5112u) {
                        m8497O2 = new C4535J(c10257p, null);
                        c5155q4.m8525i0(m8497O2);
                    }
                    c5155q4.m8536q(false);
                    AbstractC5157r.m8584g((InterfaceC5044e) m8497O2, c5155q4, c0900b);
                }
                if (z9) {
                    interfaceC7738q = AbstractC6093a.m10257b(interfaceC7738q, c10257p);
                }
                c5155q4.m8536q(false);
                break;
            case 4:
                C5155q c5155q5 = (C5155q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue4 & 17) == 16 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    C11428g m6779D = AbstractC3656a.m6779D();
                    C7735n c7735n2 = C7735n.f31624m;
                    AbstractC4239F0.m7398b(m6779D, null, AbstractC6079e.m10221l(c7735n2, 18), 0L, c5155q5, 432, 8);
                    AbstractC4237E3.m7395b(this.f10867n ? "Select none" : "Select all", AbstractC6075a.m10201l(c7735n2, 6, 0.0f, 0.0f, 0.0f, 14), 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q5, 48, 0, 131068);
                }
                break;
            case 5:
                C5155q c5155q6 = (C5155q) obj2;
                int intValue5 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue5 & 17) == 16 && c5155q6.m8487E()) {
                    c5155q6.m8500S();
                } else {
                    boolean z10 = this.f10867n;
                    C11428g m4100B = z10 ? AbstractC1965l.m4100B() : AbstractC3487a.m6311P();
                    C7735n c7735n3 = C7735n.f31624m;
                    AbstractC4239F0.m7398b(m4100B, null, AbstractC6079e.m10221l(c7735n3, 18), 0L, c5155q6, 432, 8);
                    AbstractC4759u.m7893n(c5155q6, AbstractC6079e.m10225p(c7735n3, 4));
                    AbstractC4237E3.m7395b(z10 ? "Carousel" : "Expand", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q6, 0, 0, 131070);
                }
                break;
            case 6:
                C5155q c5155q7 = (C5155q) obj2;
                int intValue6 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue6 & 17) == 16 && c5155q7.m8487E()) {
                    c5155q7.m8500S();
                } else {
                    c5155q7.m8506Y(5004770);
                    boolean z11 = this.f10867n;
                    boolean m8522h = c5155q7.m8522h(z11);
                    Object m8497O3 = c5155q7.m8497O();
                    if (m8522h || m8497O3 == C5145l.f20694a) {
                        m8497O3 = new C6416u0(0, z11);
                        c5155q7.m8525i0(m8497O3);
                    }
                    c5155q7.m8536q(false);
                    AbstractC6426z0.m10979e((InterfaceC5040a) m8497O3, c5155q7, 0);
                }
                break;
            default:
                C5155q c5155q8 = (C5155q) obj2;
                int intValue7 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue7 & 17) == 16 && c5155q8.m8487E()) {
                    c5155q8.m8500S();
                } else {
                    AbstractC4237E3.m7395b(this.f10867n ? "Not now" : "Skip", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q8, 0, 0, 131070);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
