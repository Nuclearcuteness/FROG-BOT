package p162T;

import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p244c1.InterfaceC6447b;

/* renamed from: T.z2 */
/* loaded from: classes3.dex */
public final class C4457z2 extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ boolean f17216n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC6447b f17217o;

    /* renamed from: p */
    public final /* synthetic */ EnumC4226C2 f17218p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5042c f17219q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4457z2(boolean z8, InterfaceC6447b interfaceC6447b, EnumC4226C2 enumC4226C2, InterfaceC5042c interfaceC5042c) {
        super(0);
        this.f17216n = z8;
        this.f17217o = interfaceC6447b;
        this.f17218p = enumC4226C2;
        this.f17219q = interfaceC5042c;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        return new C4221B2(this.f17216n, this.f17217o, this.f17218p, this.f17219q);
    }
}
