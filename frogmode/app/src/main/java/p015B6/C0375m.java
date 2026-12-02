package p015B6;

import p041E6.C0900B;
import p062H0.C1353I;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p377r0.InterfaceC10742d;

/* renamed from: B6.m */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0375m implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f1284m;

    /* renamed from: n */
    public final /* synthetic */ C1353I f1285n;

    public /* synthetic */ C0375m(C1353I c1353i, int i8) {
        this.f1284m = i8;
        this.f1285n = c1353i;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj;
        switch (this.f1284m) {
            case 0:
                AbstractC5444k.m9028h(interfaceC10742d, "$this$record");
                this.f1285n.m2900a();
                break;
            default:
                AbstractC5444k.m9028h(interfaceC10742d, "$this$record");
                this.f1285n.m2900a();
                break;
        }
        return C0900B.f3255a;
    }
}
