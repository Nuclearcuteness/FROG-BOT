package p150R4;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p342n0.C10243b;
import p342n0.C10257p;
import p342n0.InterfaceC10251j;

/* renamed from: R4.W2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3844W2 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f13958m;

    /* renamed from: n */
    public final /* synthetic */ C10257p f13959n;

    public /* synthetic */ C3844W2(C10257p c10257p, int i8) {
        this.f13958m = i8;
        this.f13959n = c10257p;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f13958m) {
            case 0:
                return this.f13959n;
            case 1:
                InterfaceC10251j interfaceC10251j = (InterfaceC10251j) obj;
                AbstractC5444k.m9028h(interfaceC10251j, "$this$focusProperties");
                interfaceC10251j.mo3057f(new C3844W2(this.f13959n, 0));
                return C0900B.f3255a;
            case 2:
                InterfaceC10251j interfaceC10251j2 = (InterfaceC10251j) obj;
                AbstractC5444k.m9028h(interfaceC10251j2, "$this$focusProperties");
                interfaceC10251j2.mo3053b(this.f13959n);
                return C0900B.f3255a;
            case 3:
                InterfaceC10251j interfaceC10251j3 = (InterfaceC10251j) obj;
                AbstractC5444k.m9028h(interfaceC10251j3, "$this$focusProperties");
                interfaceC10251j3.mo3052a(this.f13959n);
                return C0900B.f3255a;
            case 4:
                InterfaceC10251j interfaceC10251j4 = (InterfaceC10251j) obj;
                AbstractC5444k.m9028h(interfaceC10251j4, "$this$focusProperties");
                interfaceC10251j4.mo3053b(this.f13959n);
                return C0900B.f3255a;
            case 5:
                InterfaceC10251j interfaceC10251j5 = (InterfaceC10251j) obj;
                AbstractC5444k.m9028h(interfaceC10251j5, "$this$focusProperties");
                interfaceC10251j5.mo3053b(this.f13959n);
                return C0900B.f3255a;
            case 6:
                InterfaceC10251j interfaceC10251j6 = (InterfaceC10251j) obj;
                AbstractC5444k.m9028h(interfaceC10251j6, "$this$focusProperties");
                interfaceC10251j6.mo3057f(new C3844W2(this.f13959n, 0));
                return C0900B.f3255a;
            case 7:
                InterfaceC10251j interfaceC10251j7 = (InterfaceC10251j) obj;
                AbstractC5444k.m9028h(interfaceC10251j7, "$this$focusProperties");
                interfaceC10251j7.mo3056e(this.f13959n);
                return C0900B.f3255a;
            case 8:
                InterfaceC10251j interfaceC10251j8 = (InterfaceC10251j) obj;
                AbstractC5444k.m9028h(interfaceC10251j8, "$this$focusProperties");
                interfaceC10251j8.mo3057f(new C3844W2(this.f13959n, 9));
                return C0900B.f3255a;
            default:
                C10243b c10243b = (C10243b) obj;
                if (c10243b == null || c10243b.f43688a != 3) {
                    return C10257p.f43720b;
                }
                C10257p c10257p = this.f13959n;
                return c10257p == null ? C10257p.f43720b : c10257p;
        }
    }
}
