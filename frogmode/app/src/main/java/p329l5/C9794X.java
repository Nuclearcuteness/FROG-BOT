package p329l5;

import java.util.List;
import p008B.AbstractC0203L;
import p017C.InterfaceC0425y;
import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p261e0.C6928a;
import p273f5.C7295r1;
import p302i7.C8382d;
import p320k5.C9181U7;

/* renamed from: l5.X */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9794X implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f41557m;

    /* renamed from: n */
    public final /* synthetic */ List f41558n;

    /* renamed from: o */
    public final /* synthetic */ C9181U7 f41559o;

    public /* synthetic */ C9794X(List list, C9181U7 c9181u7, int i8) {
        this.f41557m = i8;
        this.f41558n = list;
        this.f41559o = c9181u7;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        C9181U7 c9181u7 = this.f41559o;
        List list = this.f41558n;
        InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj;
        switch (this.f41557m) {
            case 0:
                AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyRow");
                C9803Y c9803y = C9803Y.f41590t;
                interfaceC0425y.mo988c(list.size(), new C7295r1(7, list), new C7295r1(8, list, false), new C6928a(new C9812Z(list, c9181u7, 0), true, -632812321));
                break;
            case 1:
                AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyRow");
                interfaceC0425y.mo988c(list.size(), null, new C7295r1(12, list, false), new C6928a(new C9812Z(list, c9181u7, 2), true, -632812321));
                break;
            case 2:
                AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyRow");
                interfaceC0425y.mo988c(list.size(), new C8382d(new C9906j(29), 22, list), new C9647G4(2, list), new C6928a(new C9812Z(list, c9181u7, 7), true, -632812321));
                break;
            case 3:
                AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyRow");
                AbstractC0203L.m501b(interfaceC0425y, "adult-all", new C6928a(new C9616D0(8, c9181u7), true, 184967324), 2);
                interfaceC0425y.mo988c(list.size(), new C9631E6(new C9894h5(13), 2, list), new C9647G4(15, list), new C6928a(new C9812Z(list, c9181u7, 8), true, -632812321));
                break;
            case 4:
                AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyRow");
                interfaceC0425y.mo988c(list.size(), new C9631E6(new C9894h5(24), 4, list), new C9631E6(new C9894h5(25), 5, list), new C6928a(new C9812Z(list, c9181u7, 9), true, -632812321));
                break;
            case 5:
                AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyRow");
                interfaceC0425y.mo988c(list.size(), new C9631E6(new C9894h5(26), 6, list), new C9647G4(17, list), new C6928a(new C9812Z(list, c9181u7, 10), true, -632812321));
                break;
            default:
                AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyRow");
                interfaceC0425y.mo988c(list.size(), new C9631E6(new C9912j5(3), 13, list), new C9647G4(22, list), new C6928a(new C9812Z(list, c9181u7, 12), true, -1091073711));
                break;
        }
        return c0900b;
    }
}
