package p091K4;

import p186V6.InterfaceC5040a;
import p247c4.C6505n;
import p266e7.C7047n;

/* renamed from: K4.W3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2301W3 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ C2382c4 f8332m;

    /* renamed from: n */
    public final /* synthetic */ int f8333n;

    /* renamed from: o */
    public final /* synthetic */ String f8334o;

    /* renamed from: p */
    public final /* synthetic */ int f8335p;

    public /* synthetic */ C2301W3(C2382c4 c2382c4, int i8, String str, int i9) {
        this.f8332m = c2382c4;
        this.f8333n = i8;
        this.f8334o = str;
        this.f8335p = i9;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C6505n c6505n = this.f8332m.f8638v;
        c6505n.getClass();
        String str = this.f8334o;
        C7047n c7047n = AbstractC2257Sc.f8190a;
        return Boolean.valueOf(AbstractC2257Sc.f8190a.m12322a(c6505n.m11360l(this.f8333n, this.f8335p, str.equalsIgnoreCase("dub") ? "dub" : "sub")));
    }
}
