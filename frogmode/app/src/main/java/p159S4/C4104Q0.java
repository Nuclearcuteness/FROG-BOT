package p159S4;

import p008B.C0183B;
import p041E6.C0900B;
import p167T4.AbstractC4582z;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5046g;
import p188W.C5155q;
import p195W6.AbstractC5444k;

/* renamed from: S4.Q0 */
/* loaded from: classes3.dex */
public final class C4104Q0 implements InterfaceC5046g {

    /* renamed from: m */
    public final /* synthetic */ int f15089m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f15090n;

    /* renamed from: o */
    public final /* synthetic */ String f15091o;

    /* renamed from: p */
    public final /* synthetic */ String f15092p;

    /* renamed from: q */
    public final /* synthetic */ String f15093q;

    public /* synthetic */ C4104Q0(InterfaceC5040a interfaceC5040a, String str, String str2, String str3, int i8) {
        this.f15089m = i8;
        this.f15090n = interfaceC5040a;
        this.f15091o = str;
        this.f15092p = str2;
        this.f15093q = str3;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.f15089m) {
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
                    AbstractC4582z.m7611j("Download episodes", this.f15091o, this.f15092p, booleanValue ? this.f15090n : null, null, this.f15093q, c5155q, 6, 16);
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
                    AbstractC4582z.m7611j("Download", this.f15091o, this.f15092p, booleanValue2 ? this.f15090n : null, null, this.f15093q, c5155q2, 6, 16);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
