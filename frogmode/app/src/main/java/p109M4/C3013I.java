package p109M4;

import android.net.Uri;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;

/* renamed from: M4.I */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3013I implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f10862m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5042c f10863n;

    /* renamed from: o */
    public final /* synthetic */ String f10864o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f10865p;

    public /* synthetic */ C3013I(InterfaceC5042c interfaceC5042c, String str, InterfaceC5122Z interfaceC5122Z, int i8) {
        this.f10862m = i8;
        this.f10863n = interfaceC5042c;
        this.f10864o = str;
        this.f10865p = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f10862m) {
            case 0:
                this.f10863n.mo350c(new C3024U((Uri) this.f10865p.getValue(), this.f10864o));
                break;
            case 1:
                this.f10865p.setValue(null);
                this.f10863n.mo350c(this.f10864o);
                break;
            default:
                this.f10865p.setValue(Boolean.FALSE);
                this.f10863n.mo350c(this.f10864o);
                break;
        }
        return C0900B.f3255a;
    }
}
