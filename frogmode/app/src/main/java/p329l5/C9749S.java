package p329l5;

import com.google.android.gms.internal.cast.AbstractC6689e;
import java.util.List;
import p008B.AbstractC0203L;
import p017C.C0404d;
import p041E6.C0900B;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5045f;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p244c1.AbstractC6456k;
import p266e7.AbstractC7049p;
import p320k5.C9071I4;
import p320k5.C9132P2;
import p320k5.C9181U7;

/* renamed from: l5.S */
/* loaded from: classes3.dex */
public final class C9749S implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f41227m;

    /* renamed from: n */
    public final /* synthetic */ C9132P2 f41228n;

    /* renamed from: o */
    public final /* synthetic */ C9181U7 f41229o;

    public C9749S(C9132P2 c9132p2, C9181U7 c9181u7) {
        this.f41227m = 1;
        this.f41228n = c9132p2;
        this.f41229o = c9181u7;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        switch (this.f41227m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC6456k.m11120b(this.f41229o, this.f41228n, c5155q, 0);
                }
                break;
            case 1:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    C9132P2 c9132p2 = this.f41228n;
                    String m11939H = AbstractC6689e.m11939H(c9132p2);
                    String str = c9132p2.f38367r;
                    if (AbstractC7049p.m12354c1(str)) {
                        str = null;
                    }
                    String str2 = c9132p2.f38353d;
                    if (AbstractC7049p.m12354c1(str2)) {
                        str2 = null;
                    }
                    int i8 = c9132p2.f38358i;
                    Integer valueOf = Integer.valueOf(i8);
                    if (i8 <= 0) {
                        valueOf = null;
                    }
                    List m2295G0 = AbstractC1147p.m2295G0(AbstractC1145n.m2276j0(new String[]{str, str2, valueOf != null ? AbstractC0203L.m511l(valueOf.intValue(), " min") : null, "Frog-Source"}));
                    C9181U7 c9181u7 = this.f41229o;
                    Boolean valueOf2 = Boolean.valueOf(c9181u7.f38641c.m15208g(c9132p2.f38350a));
                    c5155q2.m8506Y(-1633490746);
                    boolean m8520g = c5155q2.m8520g(c9181u7) | c5155q2.m8520g(c9132p2);
                    Object m8497O = c5155q2.m8497O();
                    if (m8520g || m8497O == C5145l.f20694a) {
                        m8497O = new C9996t(c9181u7, c9132p2, 2);
                        c5155q2.m8525i0(m8497O);
                    }
                    c5155q2.m8536q(false);
                    AbstractC6689e.m11935D(c9132p2, null, m2295G0, m11939H, valueOf2, (InterfaceC5040a) m8497O, null, null, c5155q2, 0, 194);
                }
                break;
            case 2:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue3 & 17) == 16 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    C9181U7 c9181u72 = this.f41229o;
                    C9071I4 c9071i4 = c9181u72.f38641c;
                    C9132P2 c9132p22 = this.f41228n;
                    int i9 = c9132p22.f38350a;
                    String str3 = c9071i4.m15208g(i9) ? "Saved" : "Save to My List";
                    boolean m15208g = c9181u72.f38641c.m15208g(i9);
                    c5155q3.m8506Y(-1633490746);
                    boolean m8520g2 = c5155q3.m8520g(c9181u72) | c5155q3.m8520g(c9132p22);
                    Object m8497O2 = c5155q3.m8497O();
                    if (m8520g2 || m8497O2 == C5145l.f20694a) {
                        m8497O2 = new C9996t(c9181u72, c9132p22, 4);
                        c5155q3.m8525i0(m8497O2);
                    }
                    c5155q3.m8536q(false);
                    AbstractC9778V1.m15941c(str3, m15208g, (InterfaceC5040a) m8497O2, null, 0, c5155q3, 0, 24);
                }
                break;
            case 3:
                C5155q c5155q4 = (C5155q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue4 & 17) == 16 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    AbstractC6456k.m11120b(this.f41229o, this.f41228n, c5155q4, 0);
                }
                break;
            case 4:
                C5155q c5155q5 = (C5155q) obj2;
                int intValue5 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue5 & 17) == 16 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    AbstractC6456k.m11120b(this.f41229o, this.f41228n, c5155q5, 0);
                }
                break;
            default:
                C5155q c5155q6 = (C5155q) obj2;
                int intValue6 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue6 & 17) == 16 && c5155q6.m8487E()) {
                    c5155q6.m8500S();
                } else {
                    AbstractC6456k.m11120b(this.f41229o, this.f41228n, c5155q6, 0);
                }
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C9749S(C9181U7 c9181u7, C9132P2 c9132p2, int i8) {
        this.f41227m = i8;
        this.f41229o = c9181u7;
        this.f41228n = c9132p2;
    }
}
