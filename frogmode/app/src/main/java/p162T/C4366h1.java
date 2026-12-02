package p162T;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;

/* renamed from: T.h1 */
/* loaded from: classes3.dex */
public final class C4366h1 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f16724n;

    /* renamed from: o */
    public final /* synthetic */ C4221B2 f16725o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5040a f16726p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4366h1(C4221B2 c4221b2, InterfaceC5040a interfaceC5040a, int i8) {
        super(1);
        this.f16724n = i8;
        this.f16725o = c4221b2;
        this.f16726p = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f16724n) {
            case 0:
                if (!this.f16725o.m7378c()) {
                    this.f16726p.mo15a();
                }
                break;
            default:
                if (!this.f16725o.m7378c()) {
                    this.f16726p.mo15a();
                }
                break;
        }
        return C0900B.f3255a;
    }
}
