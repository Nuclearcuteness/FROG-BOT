package p150R4;

import p008B.C0183B;
import p041E6.C0900B;
import p167T4.AbstractC4582z;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5046g;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;

/* renamed from: R4.A */
/* loaded from: classes3.dex */
public final class C3754A implements InterfaceC5046g {

    /* renamed from: m */
    public final /* synthetic */ InterfaceC5040a f13568m;

    /* renamed from: n */
    public final /* synthetic */ String f13569n;

    /* renamed from: o */
    public final /* synthetic */ String f13570o;

    /* renamed from: p */
    public final /* synthetic */ String f13571p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f13572q;

    public C3754A(InterfaceC5040a interfaceC5040a, String str, String str2, String str3, InterfaceC5122Z interfaceC5122Z) {
        this.f13568m = interfaceC5040a;
        this.f13569n = str;
        this.f13570o = str2;
        this.f13571p = str3;
        this.f13572q = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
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
            AbstractC4582z.m7611j("My list", this.f13569n, this.f13570o, (booleanValue && ((String) this.f13572q.getValue()) == null) ? this.f13568m : null, null, this.f13571p, c5155q, 6, 16);
        }
        return C0900B.f3255a;
    }
}
