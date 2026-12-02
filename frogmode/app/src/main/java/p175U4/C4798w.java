package p175U4;

import android.content.Context;
import p041E6.C0900B;
import p125O4.C3355a1;
import p125O4.C3356a2;
import p125O4.C3374e0;
import p125O4.C3467y0;
import p186V6.InterfaceC5040a;

/* renamed from: U4.w */
/* loaded from: classes3.dex */
public final class C4798w implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f19020m;

    /* renamed from: n */
    public final /* synthetic */ Context f19021n;

    /* renamed from: o */
    public final /* synthetic */ C3356a2 f19022o;

    public C4798w(C3356a2 c3356a2, Context context) {
        this.f19020m = 0;
        this.f19022o = c3356a2;
        this.f19021n = context;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        Context context = this.f19021n;
        C3356a2 c3356a2 = this.f19022o;
        switch (this.f19020m) {
            case 0:
                C3374e0 c3374e0 = c3356a2.f12095b;
                if (c3374e0 != null) {
                    boolean m6066k = c3374e0.m6066k();
                    String str = c3356a2.f12094a;
                    if (!m6066k) {
                        C3467y0.f12539a.m6274q(context, str);
                        break;
                    } else {
                        C3467y0.f12539a.m6278x(context, str);
                        break;
                    }
                }
                break;
            case 1:
                C3467y0.f12539a.m6279y(context, c3356a2.f12094a);
                break;
            default:
                C3355a1 c3355a1 = C3355a1.f12085a;
                C3355a1.f12085a.m5987n(context, c3356a2.f12094a, false);
                break;
        }
        return c0900b;
    }

    public /* synthetic */ C4798w(Context context, C3356a2 c3356a2, int i8) {
        this.f19020m = i8;
        this.f19021n = context;
        this.f19022o = c3356a2;
    }
}
