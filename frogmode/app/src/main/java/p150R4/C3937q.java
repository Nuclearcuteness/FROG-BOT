package p150R4;

import p008B.C0183B;
import p039E4.AbstractC0802E;
import p041E6.C0900B;
import p167T4.AbstractC4582z;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5046g;
import p188W.AbstractC5147m;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p446z4.EnumC12436d;

/* renamed from: R4.q */
/* loaded from: classes3.dex */
public final class C3937q implements InterfaceC5046g {

    /* renamed from: m */
    public final /* synthetic */ int f14402m = 0;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f14403n;

    /* renamed from: o */
    public final /* synthetic */ String f14404o;

    /* renamed from: p */
    public final /* synthetic */ String f14405p;

    /* renamed from: q */
    public final /* synthetic */ boolean f14406q;

    /* renamed from: r */
    public final /* synthetic */ Object f14407r;

    /* renamed from: s */
    public final /* synthetic */ Object f14408s;

    public C3937q(InterfaceC5040a interfaceC5040a, String str, String str2, String str3, String str4, boolean z8) {
        this.f14403n = interfaceC5040a;
        this.f14404o = str;
        this.f14405p = str2;
        this.f14407r = str3;
        this.f14408s = str4;
        this.f14406q = z8;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        String m8443n;
        switch (this.f14402m) {
            case 0:
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                C5155q c5155q = (C5155q) obj3;
                int intValue = ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue & 48) == 0) {
                    intValue |= c5155q.m8522h(booleanValue) ? 32 : 16;
                }
                if ((intValue & 145) == 144 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC4582z.m7611j(this.f14404o, this.f14405p, (String) this.f14407r, (!booleanValue || this.f14406q) ? null : this.f14403n, null, (String) this.f14408s, c5155q, 0, 16);
                }
                break;
            default:
                boolean booleanValue2 = ((Boolean) obj2).booleanValue();
                C5155q c5155q2 = (C5155q) obj3;
                int intValue2 = ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue2 & 48) == 0) {
                    intValue2 |= c5155q2.m8522h(booleanValue2) ? 32 : 16;
                }
                if ((intValue2 & 145) == 144 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    String str = ((EnumC12436d) this.f14408s).f52431m;
                    Double d8 = (Double) this.f14407r;
                    if (d8 == null || (m8443n = AbstractC5147m.m8428G(AbstractC0802E.m1837c(d8.doubleValue()), " / 10 on ", str)) == null) {
                        m8443n = AbstractC5147m.m8443n("Not scored on ", str, " yet");
                    }
                    AbstractC4582z.m7611j("Your score", this.f14404o, m8443n, (!booleanValue2 || this.f14406q) ? null : this.f14403n, null, this.f14405p, c5155q2, 0, 16);
                }
                break;
        }
        return C0900B.f3255a;
    }

    public C3937q(Double d8, EnumC12436d enumC12436d, InterfaceC5040a interfaceC5040a, String str, String str2, boolean z8) {
        this.f14407r = d8;
        this.f14408s = enumC12436d;
        this.f14403n = interfaceC5040a;
        this.f14404o = str;
        this.f14405p = str2;
        this.f14406q = z8;
    }
}
