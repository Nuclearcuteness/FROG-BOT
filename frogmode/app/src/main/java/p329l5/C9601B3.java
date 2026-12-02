package p329l5;

import p041E6.C0900B;
import p070I0.C1655x0;
import p070I0.InterfaceC1599e1;
import p186V6.InterfaceC5040a;
import p193W4.C5411w;
import p271f3.AbstractC7166j;
import p320k5.C9101L7;
import p320k5.C9181U7;
import p342n0.InterfaceC10248g;

/* renamed from: l5.B3 */
/* loaded from: classes3.dex */
public final class C9601B3 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ InterfaceC10248g f40462m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC1599e1 f40463n;

    /* renamed from: o */
    public final /* synthetic */ C9181U7 f40464o;

    /* renamed from: p */
    public final /* synthetic */ int f40465p;

    /* renamed from: q */
    public final /* synthetic */ C5411w f40466q;

    /* renamed from: r */
    public final /* synthetic */ int f40467r;

    public C9601B3(InterfaceC10248g interfaceC10248g, InterfaceC1599e1 interfaceC1599e1, C9181U7 c9181u7, int i8, C5411w c5411w, int i9) {
        this.f40462m = interfaceC10248g;
        this.f40463n = interfaceC1599e1;
        this.f40464o = c9181u7;
        this.f40465p = i8;
        this.f40466q = c5411w;
        this.f40467r = i9;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        AbstractC7166j.m12510d(this.f40462m);
        InterfaceC1599e1 interfaceC1599e1 = this.f40463n;
        if (interfaceC1599e1 != null) {
            ((C1655x0) interfaceC1599e1).m3563a();
        }
        C9181U7 c9181u7 = this.f40464o;
        int i8 = this.f40465p;
        c9181u7.f38647i.put(Integer.valueOf(i8), this.f40466q);
        c9181u7.m15318o(new C9101L7(i8, this.f40467r + 1));
        return C0900B.f3255a;
    }
}
