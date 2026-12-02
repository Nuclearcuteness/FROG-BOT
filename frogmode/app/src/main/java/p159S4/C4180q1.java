package p159S4;

import java.util.List;
import p008B.AbstractC0203L;
import p017C.InterfaceC0425y;
import p041E6.C0900B;
import p129P.AbstractC3487a;
import p150R4.C3958u0;
import p184V4.AbstractC4912E0;
import p184V4.AbstractC4925I1;
import p186V6.InterfaceC5042c;
import p188W.C5130d0;
import p193W4.C5398s1;
import p195W6.AbstractC5444k;
import p261e0.C6928a;
import p302i7.C8382d;
import p329l5.C9647G4;
import p329l5.C9894h5;
import p342n0.C10243b;
import p342n0.InterfaceC10251j;
import p359p0.C10505M;

/* renamed from: S4.q1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4180q1 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f15620m;

    /* renamed from: n */
    public final /* synthetic */ List f15621n;

    /* renamed from: o */
    public final /* synthetic */ C5130d0 f15622o;

    public /* synthetic */ C4180q1(int i8, C5130d0 c5130d0, List list) {
        this.f15620m = i8;
        this.f15621n = list;
        this.f15622o = c5130d0;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        int i8 = 6;
        int i9 = 1;
        C0900B c0900b = C0900B.f3255a;
        C5130d0 c5130d0 = this.f15622o;
        List list = this.f15621n;
        switch (this.f15620m) {
            case 0:
                InterfaceC10251j interfaceC10251j = (InterfaceC10251j) obj;
                AbstractC5444k.m9028h(interfaceC10251j, "$this$focusProperties");
                interfaceC10251j.mo3057f(new C4180q1(i9, c5130d0, list));
                break;
            case 1:
                break;
            case 2:
                InterfaceC10251j interfaceC10251j2 = (InterfaceC10251j) obj;
                AbstractC5444k.m9028h(interfaceC10251j2, "$this$focusProperties");
                interfaceC10251j2.mo3057f(new C4180q1(3, c5130d0, list));
                break;
            case 3:
                int i10 = ((C10243b) obj).f43688a;
                float f8 = AbstractC4925I1.f19757a;
                int m8389f = c5130d0.m8389f();
                AbstractC5444k.m9028h(list, "targets");
                if (i10 != 5 && i10 != 6) {
                    break;
                } else {
                    break;
                }
            case 4:
                int intValue = ((Integer) obj).intValue();
                float f9 = AbstractC4925I1.f19757a;
                int m8389f2 = c5130d0.m8389f();
                int size = list.size();
                C10505M c10505m = AbstractC4912E0.f19679a;
                c5130d0.m8390g(size > 1 ? (((AbstractC3487a.m6301E(m8389f2, 0, size - 1) + intValue) % size) + size) % size : 0);
                break;
            case 5:
                InterfaceC10251j interfaceC10251j3 = (InterfaceC10251j) obj;
                AbstractC5444k.m9028h(interfaceC10251j3, "$this$focusProperties");
                interfaceC10251j3.mo3057f(new C4180q1(i8, c5130d0, list));
                break;
            case 6:
                int i11 = ((C10243b) obj).f43688a;
                float f10 = AbstractC4925I1.f19757a;
                int m8389f3 = c5130d0.m8389f();
                AbstractC5444k.m9028h(list, "targets");
                if (i11 != 5 && i11 != 6) {
                    break;
                } else {
                    break;
                }
            case 7:
                InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyRow");
                AbstractC0203L.m502c(interfaceC0425y, list.size(), null, new C6928a(new C3958u0(list, i8, c5130d0), true, -1993190546), 6);
                break;
            default:
                InterfaceC0425y interfaceC0425y2 = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y2, "$this$LazyRow");
                interfaceC0425y2.mo988c(list.size(), new C8382d(new C9894h5(2), 25, list), new C9647G4(5, list), new C6928a(new C5398s1(list, c5130d0, 4), true, -632812321));
                break;
        }
        return c0900b;
    }
}
