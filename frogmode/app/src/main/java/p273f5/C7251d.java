package p273f5;

import p008B.C0183B;
import p041E6.C0900B;
import p167T4.AbstractC4582z;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5046g;
import p188W.C5155q;
import p195W6.AbstractC5444k;

/* renamed from: f5.d */
/* loaded from: classes3.dex */
public final class C7251d implements InterfaceC5046g {

    /* renamed from: m */
    public final /* synthetic */ int f29482m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f29483n;

    public /* synthetic */ C7251d(int i8, InterfaceC5040a interfaceC5040a) {
        this.f29482m = i8;
        this.f29483n = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.f29482m) {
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
                    AbstractC4582z.m7611j("Appearance", "Background from an anime", null, booleanValue ? this.f29483n : null, null, null, c5155q, 438, 48);
                }
                break;
            case 1:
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
                    AbstractC4582z.m7611j("Appearance", "Your own background", null, booleanValue2 ? this.f29483n : null, null, null, c5155q2, 438, 48);
                }
                break;
            case 2:
                boolean booleanValue3 = ((Boolean) obj2).booleanValue();
                C5155q c5155q3 = (C5155q) obj3;
                int intValue3 = ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue3 & 48) == 0) {
                    intValue3 |= c5155q3.m8522h(booleanValue3) ? 32 : 16;
                }
                if ((intValue3 & 145) == 144 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    AbstractC4582z.m7611j("Servers", "Server priority", "Up to 3, tried in the order you pick them", booleanValue3 ? this.f29483n : null, null, null, c5155q3, 54, 48);
                }
                break;
            case 3:
                boolean booleanValue4 = ((Boolean) obj2).booleanValue();
                C5155q c5155q4 = (C5155q) obj3;
                int intValue4 = ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue4 & 48) == 0) {
                    intValue4 |= c5155q4.m8522h(booleanValue4) ? 32 : 16;
                }
                if ((intValue4 & 145) == 144 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    AbstractC4582z.m7611j("Servers", "Preferred server languages", "Choose any number of languages", booleanValue4 ? this.f29483n : null, null, null, c5155q4, 438, 48);
                }
                break;
            case 4:
                boolean booleanValue5 = ((Boolean) obj2).booleanValue();
                C5155q c5155q5 = (C5155q) obj3;
                int intValue5 = ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue5 & 48) == 0) {
                    intValue5 |= c5155q5.m8522h(booleanValue5) ? 32 : 16;
                }
                if ((intValue5 & 145) == 144 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    AbstractC4582z.m7611j("Simkl", "Connect Simkl", null, booleanValue5 ? this.f29483n : null, null, null, c5155q5, 438, 48);
                }
                break;
            default:
                boolean booleanValue6 = ((Boolean) obj2).booleanValue();
                C5155q c5155q6 = (C5155q) obj3;
                int intValue6 = ((Number) obj4).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
                if ((intValue6 & 48) == 0) {
                    intValue6 |= c5155q6.m8522h(booleanValue6) ? 32 : 16;
                }
                if ((intValue6 & 145) == 144 && c5155q6.m8487E()) {
                    c5155q6.m8500S();
                } else {
                    AbstractC4582z.m7611j("Appearance", "Custom colour", null, booleanValue6 ? this.f29483n : null, null, null, c5155q6, 438, 48);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
