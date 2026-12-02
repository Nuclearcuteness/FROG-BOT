package p159S4;

import p041E6.C0900B;
import p141Q4.C3699w;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p342n0.C10257p;
import p342n0.InterfaceC10251j;

/* renamed from: S4.n1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4171n1 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f15585m;

    /* renamed from: n */
    public final /* synthetic */ boolean f15586n;

    /* renamed from: o */
    public final /* synthetic */ C3699w f15587o;

    public /* synthetic */ C4171n1(boolean z8, C3699w c3699w, int i8) {
        this.f15585m = i8;
        this.f15586n = z8;
        this.f15587o = c3699w;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f15585m) {
            case 0:
                InterfaceC10251j interfaceC10251j = (InterfaceC10251j) obj;
                AbstractC5444k.m9028h(interfaceC10251j, "$this$focusProperties");
                interfaceC10251j.mo3057f(new C4171n1(this.f15586n, this.f15587o, 1));
                return C0900B.f3255a;
            default:
                if (!this.f15586n) {
                    C3699w c3699w = this.f15587o;
                    if (c3699w.m6868a()) {
                        return c3699w.f13422a;
                    }
                }
                return C10257p.f43720b;
        }
    }
}
