package p300i5;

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

/* renamed from: i5.Z6 */
/* loaded from: classes3.dex */
public final class C8038Z6 implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ boolean f33811m;

    /* renamed from: n */
    public final /* synthetic */ boolean f33812n;

    /* renamed from: o */
    public final /* synthetic */ boolean f33813o;

    /* renamed from: p */
    public final /* synthetic */ int f33814p;

    /* renamed from: q */
    public final /* synthetic */ boolean f33815q;

    /* renamed from: r */
    public final /* synthetic */ boolean f33816r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5040a f33817s;

    /* renamed from: t */
    public final /* synthetic */ boolean f33818t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5040a f33819u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5040a f33820v;

    public C8038Z6(boolean z8, boolean z9, boolean z10, int i8, boolean z11, boolean z12, InterfaceC5040a interfaceC5040a, boolean z13, InterfaceC5040a interfaceC5040a2, InterfaceC5040a interfaceC5040a3) {
        this.f33811m = z8;
        this.f33812n = z9;
        this.f33813o = z10;
        this.f33814p = i8;
        this.f33815q = z11;
        this.f33816r = z12;
        this.f33817s = interfaceC5040a;
        this.f33818t = z13;
        this.f33819u = interfaceC5040a2;
        this.f33820v = interfaceC5040a3;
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
            AbstractC4582z.m7614m(3072, this.f33817s, c5155q, AbstractC6075a.m10201l(C7735n.f31624m, 0.0f, 16, 0.0f, 0.0f, 13), this.f33811m ? "Not enough space" : this.f33812n ? "Download anyway" : this.f33813o ? AbstractC0203L.m514o(new StringBuilder("Download "), this.f33814p, " episodes") : this.f33815q ? "Download movie" : "Download episode", this.f33816r);
            boolean z8 = this.f33818t;
            AbstractC4582z.m7606e(null, z8 ? "Remove download" : null, z8 ? this.f33819u : null, "Cancel", this.f33820v, false, null, null, c5155q, 3072, 225);
        }
        return C0900B.f3255a;
    }
}
