package p329l5;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5443j;
import p320k5.C9101L7;
import p320k5.C9181U7;

/* renamed from: l5.L4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9692L4 extends AbstractC5442i implements InterfaceC5040a {

    /* renamed from: u */
    public final /* synthetic */ C9181U7 f40940u;

    /* renamed from: v */
    public final /* synthetic */ int f40941v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9692L4(int i8, C9181U7 c9181u7) {
        super(0, AbstractC5443j.class, "watch", "LiveTvDetailScreen$watch(Lcom/frogmode/skeleton/Session;I)V", 0);
        this.f40940u = c9181u7;
        this.f40941v = i8;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        this.f40940u.m15318o(new C9101L7(this.f40941v, 1));
        return C0900B.f3255a;
    }
}
