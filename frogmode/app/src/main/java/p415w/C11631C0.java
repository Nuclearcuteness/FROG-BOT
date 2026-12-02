package p415w;

import p186V6.InterfaceC5040a;
import p195W6.AbstractC5445l;

/* renamed from: w.C0 */
/* loaded from: classes.dex */
public final class C11631C0 extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f49296n;

    /* renamed from: o */
    public final /* synthetic */ C11633D0 f49297o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11631C0(C11633D0 c11633d0, int i8) {
        super(0);
        this.f49296n = i8;
        this.f49297o = c11633d0;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f49296n) {
            case 0:
                return Boolean.valueOf(this.f49297o.f49301a.m8389f() > 0);
            default:
                C11633D0 c11633d0 = this.f49297o;
                return Boolean.valueOf(c11633d0.f49301a.m8389f() < c11633d0.f49304d.m8389f());
        }
    }
}
