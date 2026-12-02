package p219Z4;

import java.util.List;
import p017C.InterfaceC0425y;
import p041E6.C0900B;
import p137Q0.C3613I;
import p159S4.C4108S;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p261e0.C6928a;

/* renamed from: Z4.d */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5820d implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f22982m = 0;

    /* renamed from: n */
    public final /* synthetic */ boolean f22983n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5122Z f22984o;

    public /* synthetic */ C5820d(InterfaceC5122Z interfaceC5122Z, boolean z8) {
        this.f22984o = interfaceC5122Z;
        this.f22983n = z8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f22982m) {
            case 0:
                InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyColumn");
                List list = (List) this.f22984o.getValue();
                interfaceC0425y.mo988c(list.size(), null, new C4108S(17, list, false), new C6928a(new C5822f(this.f22983n, list), true, -632812321));
                break;
            default:
                C3613I c3613i = (C3613I) obj;
                AbstractC5444k.m9028h(c3613i, "it");
                if (!this.f22983n) {
                    this.f22984o.setValue(Boolean.valueOf(c3613i.m6701d()));
                }
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C5820d(boolean z8, InterfaceC5122Z interfaceC5122Z) {
        this.f22983n = z8;
        this.f22984o = interfaceC5122Z;
    }
}
