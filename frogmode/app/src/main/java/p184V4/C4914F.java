package p184V4;

import com.anilili.data.model.Media;
import java.util.List;
import p017C.InterfaceC0425y;
import p026D.C0506n;
import p041E6.C0900B;
import p159S4.C4108S;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p228a5.C5963W;
import p261e0.C6928a;
import p320k5.C9132P2;
import p329l5.InterfaceC9841c;

/* renamed from: V4.F */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4914F implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f19688m;

    /* renamed from: n */
    public final /* synthetic */ List f19689n;

    public /* synthetic */ C4914F(int i8, List list) {
        this.f19688m = i8;
        this.f19689n = list;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f19688m) {
            case 0:
                return Integer.valueOf(((Media) this.f19689n.get(((Integer) obj).intValue())).getId());
            case 1:
                InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyRow");
                C5963W c5963w = new C5963W(19);
                List list = this.f19689n;
                interfaceC0425y.mo988c(list.size(), new C5000n1(c5963w, 16, list), new C4108S(24, list, false), new C6928a(new C0506n(2, list), true, -632812321));
                return C0900B.f3255a;
            case 2:
                return ((InterfaceC9841c) this.f19689n.get(((Integer) obj).intValue())).getKey();
            default:
                return Integer.valueOf(((C9132P2) this.f19689n.get(((Integer) obj).intValue())).f38350a);
        }
    }
}
