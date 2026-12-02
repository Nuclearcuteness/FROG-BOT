package p162T;

import p041E6.C0900B;
import p078J.C1883t;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;

/* renamed from: T.Y0 */
/* loaded from: classes3.dex */
public final class C4322Y0 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f16429n;

    /* renamed from: o */
    public final /* synthetic */ DialogC4326Z0 f16430o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4322Y0(DialogC4326Z0 dialogC4326Z0, int i8) {
        super(1);
        this.f16429n = i8;
        this.f16430o = dialogC4326Z0;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f16429n) {
            case 0:
                DialogC4326Z0 dialogC4326Z0 = this.f16430o;
                dialogC4326Z0.f16456q.getClass();
                dialogC4326Z0.f16455p.mo15a();
                return C0900B.f3255a;
            default:
                DialogC4326Z0 dialogC4326Z02 = this.f16430o;
                dialogC4326Z02.show();
                return new C1883t(2, dialogC4326Z02);
        }
    }
}
