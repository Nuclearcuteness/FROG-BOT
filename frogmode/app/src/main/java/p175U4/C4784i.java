package p175U4;

import android.content.Context;
import p041E6.C0900B;
import p125O4.C3355a1;
import p125O4.C3356a2;
import p125O4.C3374e0;
import p125O4.C3467y0;
import p186V6.InterfaceC5040a;
import p188W.InterfaceC5122Z;

/* renamed from: U4.i */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4784i implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f18965m;

    /* renamed from: n */
    public final /* synthetic */ Context f18966n;

    /* renamed from: o */
    public final /* synthetic */ C3356a2 f18967o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f18968p;

    public /* synthetic */ C4784i(C3356a2 c3356a2, Context context, InterfaceC5122Z interfaceC5122Z) {
        this.f18965m = 2;
        this.f18967o = c3356a2;
        this.f18966n = context;
        this.f18968p = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f18968p;
        Context context = this.f18966n;
        C3356a2 c3356a2 = this.f18967o;
        switch (this.f18965m) {
            case 0:
                AbstractC4775K.m7915l(c3356a2, context);
                interfaceC5122Z.setValue(null);
                break;
            case 1:
                C3374e0 c3374e0 = c3356a2.f12095b;
                String str = c3356a2.f12094a;
                if (c3374e0 != null) {
                    C3467y0.f12539a.m6277w(context, str);
                }
                if (c3356a2.f12096c != null) {
                    C3355a1.m5973c(context, str);
                }
                interfaceC5122Z.setValue(null);
                break;
            default:
                C3374e0 c3374e02 = c3356a2.f12095b;
                String str2 = c3356a2.f12094a;
                if (c3374e02 != null) {
                    C3467y0.f12539a.m6277w(context, str2);
                }
                if (c3356a2.f12096c != null) {
                    C3355a1 c3355a1 = C3355a1.f12085a;
                    C3355a1.m5973c(context, str2);
                }
                interfaceC5122Z.setValue(null);
                break;
        }
        return c0900b;
    }

    public /* synthetic */ C4784i(Context context, C3356a2 c3356a2, InterfaceC5122Z interfaceC5122Z, int i8) {
        this.f18965m = i8;
        this.f18966n = context;
        this.f18967o = c3356a2;
        this.f18968p = interfaceC5122Z;
    }
}
