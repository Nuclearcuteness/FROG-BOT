package p273f5;

import p008B.C0183B;
import p041E6.C0900B;
import p100L4.EnumC2795B;
import p167T4.AbstractC4582z;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5046g;
import p188W.C5155q;
import p195W6.AbstractC5444k;

/* renamed from: f5.Q */
/* loaded from: classes3.dex */
public final class C7223Q implements InterfaceC5046g {

    /* renamed from: m */
    public final /* synthetic */ int f29349m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f29350n;

    public C7223Q(int i8, InterfaceC5040a interfaceC5040a) {
        this.f29349m = i8;
        this.f29350n = interfaceC5040a;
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
            AbstractC4582z.m7611j("Content", "Card details", this.f29349m + " of " + EnumC2795B.f9868y.mo2237a() + " on", booleanValue ? this.f29350n : null, null, null, c5155q, 54, 48);
        }
        return C0900B.f3255a;
    }
}
