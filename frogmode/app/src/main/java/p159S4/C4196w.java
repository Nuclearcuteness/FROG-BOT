package p159S4;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p342n0.C10257p;
import p342n0.InterfaceC10251j;

/* renamed from: S4.w */
/* loaded from: classes.dex */
public final /* synthetic */ class C4196w implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f15722m;

    /* renamed from: n */
    public final /* synthetic */ C10257p f15723n;

    public /* synthetic */ C4196w(C10257p c10257p, int i8) {
        this.f15722m = i8;
        this.f15723n = c10257p;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        InterfaceC10251j interfaceC10251j = (InterfaceC10251j) obj;
        switch (this.f15722m) {
            case 0:
                AbstractC5444k.m9028h(interfaceC10251j, "$this$focusProperties");
                interfaceC10251j.mo3053b(this.f15723n);
                break;
            case 1:
                AbstractC5444k.m9028h(interfaceC10251j, "$this$focusProperties");
                interfaceC10251j.mo3053b(this.f15723n);
                break;
            default:
                AbstractC5444k.m9028h(interfaceC10251j, "$this$focusProperties");
                interfaceC10251j.mo3056e(this.f15723n);
                break;
        }
        return C0900B.f3255a;
    }
}
