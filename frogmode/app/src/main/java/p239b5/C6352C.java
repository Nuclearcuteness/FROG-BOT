package p239b5;

import p066H4.C1466s;
import p186V6.InterfaceC5042c;
import p188W.C5089I;
import p195W6.AbstractC5444k;

/* renamed from: b5.C */
/* loaded from: classes3.dex */
public final /* synthetic */ class C6352C implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f25663m;

    /* renamed from: n */
    public final /* synthetic */ C1466s f25664n;

    public /* synthetic */ C6352C(C1466s c1466s, int i8) {
        this.f25663m = i8;
        this.f25664n = c1466s;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C5089I c5089i = (C5089I) obj;
        switch (this.f25663m) {
            case 0:
                AbstractC5444k.m9028h(c5089i, "$this$DisposableEffect");
                return new C6356G(this.f25664n, 0);
            default:
                AbstractC5444k.m9028h(c5089i, "$this$DisposableEffect");
                return new C6356G(this.f25664n, 1);
        }
    }
}
