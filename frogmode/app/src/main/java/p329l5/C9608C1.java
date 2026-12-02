package p329l5;

import p041E6.C0900B;
import p121O0.AbstractC3234v;
import p121O0.C3223k;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;

/* renamed from: l5.C1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9608C1 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f40499m;

    /* renamed from: n */
    public final /* synthetic */ int f40500n;

    /* renamed from: o */
    public final /* synthetic */ int f40501o;

    public /* synthetic */ C9608C1(int i8, int i9, int i10) {
        this.f40499m = i10;
        this.f40500n = i8;
        this.f40501o = i9;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C3223k c3223k = (C3223k) obj;
        switch (this.f40499m) {
            case 0:
                AbstractC5444k.m9028h(c3223k, "$this$semantics");
                AbstractC3234v.m5635f(c3223k, "Page " + (this.f40500n + 1) + " of " + this.f40501o);
                break;
            default:
                AbstractC5444k.m9028h(c3223k, "$this$semantics");
                AbstractC3234v.m5635f(c3223k, "Go to page, page " + (this.f40500n + 1) + " of " + this.f40501o);
                break;
        }
        return C0900B.f3255a;
    }
}
