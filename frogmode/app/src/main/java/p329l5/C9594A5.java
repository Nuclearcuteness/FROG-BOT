package p329l5;

import androidx.compose.p231ui.semantics.AppendedSemanticsElement;
import p008B.InterfaceC0267y0;
import p041E6.C0900B;
import p137Q0.C3617M;
import p162T.AbstractC4237E3;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p320k5.C9180U6;

/* renamed from: l5.A5 */
/* loaded from: classes3.dex */
public final class C9594A5 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f40445m;

    /* renamed from: n */
    public final /* synthetic */ int f40446n;

    /* renamed from: o */
    public final /* synthetic */ C9180U6 f40447o;

    public C9594A5(int i8, int i9, C9180U6 c9180u6) {
        this.f40445m = i8;
        this.f40446n = i9;
        this.f40447o = c9180u6;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            int i8 = this.f40445m;
            StringBuilder sb = new StringBuilder();
            sb.append(i8 + 1);
            sb.append(" / ");
            int i9 = this.f40446n;
            sb.append(i9);
            String sb2 = sb.toString();
            long j8 = this.f40447o.f38630k;
            C3617M c3617m = AbstractC9820Z7.f41710i;
            c5155q.m8506Y(-1633490746);
            boolean m8516e = c5155q.m8516e(i8) | c5155q.m8516e(i9);
            Object m8497O = c5155q.m8497O();
            if (m8516e || m8497O == C5145l.f20694a) {
                m8497O = new C9608C1(i8, i9, 1);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC4237E3.m7395b(sb2, new AppendedSemanticsElement((InterfaceC5042c) m8497O, false), j8, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, 0, 1572864, 65528);
        }
        return C0900B.f3255a;
    }
}
