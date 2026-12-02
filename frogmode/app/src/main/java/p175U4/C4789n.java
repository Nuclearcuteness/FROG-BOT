package p175U4;

import android.content.Context;
import java.util.Iterator;
import p041E6.C0900B;
import p125O4.C3355a1;
import p125O4.C3356a2;
import p125O4.C3366c2;
import p125O4.C3374e0;
import p125O4.C3467y0;
import p186V6.InterfaceC5040a;
import p188W.InterfaceC5122Z;

/* renamed from: U4.n */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4789n implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f18995m;

    /* renamed from: n */
    public final /* synthetic */ C3366c2 f18996n;

    /* renamed from: o */
    public final /* synthetic */ Context f18997o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f18998p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f18999q;

    public /* synthetic */ C4789n(C3366c2 c3366c2, Context context, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, int i8) {
        this.f18995m = i8;
        this.f18996n = c3366c2;
        this.f18997o = context;
        this.f18998p = interfaceC5122Z;
        this.f18999q = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f18995m) {
            case 0:
                Iterator it = this.f18996n.f12137d.iterator();
                while (it.hasNext()) {
                    AbstractC4775K.m7915l((C3356a2) it.next(), this.f18997o);
                }
                this.f18998p.setValue(null);
                this.f18999q.setValue(null);
                break;
            default:
                for (C3356a2 c3356a2 : this.f18996n.f12137d) {
                    Context context = this.f18997o;
                    C3374e0 c3374e0 = c3356a2.f12095b;
                    String str = c3356a2.f12094a;
                    if (c3374e0 != null) {
                        C3467y0.f12539a.m6277w(context, str);
                    }
                    if (c3356a2.f12096c != null) {
                        C3355a1.m5973c(context, str);
                    }
                }
                this.f18998p.setValue(Boolean.FALSE);
                this.f18999q.setValue(null);
                break;
        }
        return C0900B.f3255a;
    }
}
