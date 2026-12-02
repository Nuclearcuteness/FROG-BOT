package p150R4;

import p008B.C0183B;
import p041E6.C0900B;
import p167T4.AbstractC4582z;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5046g;
import p188W.AbstractC5147m;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p437y4.C12189b;
import p446z4.EnumC12436d;

/* renamed from: R4.J */
/* loaded from: classes3.dex */
public final class C3790J implements InterfaceC5046g {

    /* renamed from: m */
    public final /* synthetic */ EnumC12436d f13726m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f13727n;

    /* renamed from: o */
    public final /* synthetic */ String f13728o;

    /* renamed from: p */
    public final /* synthetic */ String f13729p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f13730q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f13731r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5122Z f13732s;

    public C3790J(EnumC12436d enumC12436d, InterfaceC5040a interfaceC5040a, String str, String str2, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3) {
        this.f13726m = enumC12436d;
        this.f13727n = interfaceC5040a;
        this.f13728o = str;
        this.f13729p = str2;
        this.f13730q = interfaceC5122Z;
        this.f13731r = interfaceC5122Z2;
        this.f13732s = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        String str;
        String str2;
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
            boolean booleanValue2 = ((Boolean) this.f13730q.getValue()).booleanValue();
            String str3 = this.f13726m.f52431m;
            InterfaceC5040a interfaceC5040a = null;
            if (booleanValue2) {
                str = AbstractC5147m.m8443n("Reading ", str3, "…");
            } else {
                InterfaceC5122Z interfaceC5122Z = this.f13731r;
                if (((C12189b) interfaceC5122Z.getValue()) == null) {
                    str2 = null;
                    if (booleanValue && !((Boolean) this.f13732s.getValue()).booleanValue()) {
                        interfaceC5040a = this.f13727n;
                    }
                    AbstractC4582z.m7611j("Episodes watched", this.f13728o, str2, interfaceC5040a, null, this.f13729p, c5155q, 0, 16);
                } else {
                    C12189b c12189b = (C12189b) interfaceC5122Z.getValue();
                    str = (c12189b != null ? Integer.valueOf(c12189b.f51443a) : null) + " watched on " + str3;
                }
            }
            str2 = str;
            if (booleanValue) {
                interfaceC5040a = this.f13727n;
            }
            AbstractC4582z.m7611j("Episodes watched", this.f13728o, str2, interfaceC5040a, null, this.f13729p, c5155q, 0, 16);
        }
        return C0900B.f3255a;
    }
}
