package p175U4;

import android.content.Context;
import android.net.Uri;
import p041E6.C0900B;
import p041E6.C0907f;
import p125O4.AbstractC3265D2;
import p125O4.C3355a1;
import p125O4.C3356a2;
import p125O4.C3395i1;
import p125O4.C3467y0;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;

/* renamed from: U4.E */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4769E implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f18879m;

    /* renamed from: n */
    public final /* synthetic */ Context f18880n;

    /* renamed from: o */
    public final /* synthetic */ C3356a2 f18881o;

    public /* synthetic */ C4769E(Context context, C3356a2 c3356a2, int i8) {
        this.f18879m = i8;
        this.f18880n = context;
        this.f18881o = c3356a2;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        String str;
        C0900B c0900b = C0900B.f3255a;
        Context context = this.f18880n;
        C3356a2 c3356a2 = this.f18881o;
        switch (this.f18879m) {
            case 0:
                C3395i1 c3395i1 = c3356a2.f12096c;
                Uri parse = (c3395i1 == null || (str = c3395i1.f12271b) == null) ? null : Uri.parse(str);
                AbstractC5444k.m9028h(context, "context");
                int ordinal = AbstractC3265D2.m5785P(context, parse).ordinal();
                if (ordinal == 0) {
                    return "Saved to Downloads";
                }
                if (ordinal == 1) {
                    return "Saved to removable storage";
                }
                if (ordinal == 2) {
                    return "Saved to the folder you chose";
                }
                throw new C0907f();
            case 1:
                C3467y0.f12539a.m6279y(context, c3356a2.f12094a);
                return c0900b;
            case 2:
                C3467y0.f12539a.m6278x(context, c3356a2.f12094a);
                return c0900b;
            case 3:
                C3467y0.f12539a.m6274q(context, c3356a2.f12094a);
                return c0900b;
            default:
                C3355a1 c3355a1 = C3355a1.f12085a;
                C3355a1.f12085a.m5987n(context, c3356a2.f12094a, false);
                return c0900b;
        }
    }
}
