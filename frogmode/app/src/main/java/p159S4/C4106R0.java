package p159S4;

import androidx.compose.foundation.layout.AbstractC6075a;
import p008B.AbstractC0203L;
import p008B.C0183B;
import p041E6.C0900B;
import p167T4.AbstractC4582z;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5045f;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p295i0.C7735n;

/* renamed from: S4.R0 */
/* loaded from: classes3.dex */
public final class C4106R0 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ boolean f15100m;

    /* renamed from: n */
    public final /* synthetic */ boolean f15101n;

    /* renamed from: o */
    public final /* synthetic */ int f15102o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5040a f15103p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5040a f15104q;

    public C4106R0(int i8, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, boolean z8, boolean z9) {
        this.f15100m = z8;
        this.f15101n = z9;
        this.f15102o = i8;
        this.f15103p = interfaceC5040a;
        this.f15104q = interfaceC5040a2;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightDialogHost");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            int i8 = this.f15102o;
            boolean z8 = this.f15100m;
            AbstractC4582z.m7614m(3072, this.f15103p, c5155q, AbstractC6075a.m10201l(C7735n.f31624m, 0.0f, 16, 0.0f, 0.0f, 13), z8 ? "Not enough space" : this.f15101n ? "Download anyway" : i8 == 1 ? "Download 1 episode" : AbstractC0203L.m513n("Download ", i8, " episodes"), i8 > 0 && !z8);
            AbstractC4582z.m7606e(null, null, null, "Cancel", this.f15104q, false, null, null, c5155q, 3072, 231);
        }
        return C0900B.f3255a;
    }
}
