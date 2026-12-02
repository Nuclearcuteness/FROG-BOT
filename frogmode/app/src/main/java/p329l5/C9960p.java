package p329l5;

import android.app.Activity;
import p186V6.InterfaceC5042c;
import p188W.C5089I;
import p195W6.AbstractC5444k;
import p320k5.C9181U7;

/* renamed from: l5.p */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9960p implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f42609m;

    /* renamed from: n */
    public final /* synthetic */ Activity f42610n;

    /* renamed from: o */
    public final /* synthetic */ C9181U7 f42611o;

    public /* synthetic */ C9960p(Activity activity, C9181U7 c9181u7, int i8) {
        this.f42609m = i8;
        this.f42610n = activity;
        this.f42611o = c9181u7;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C5089I c5089i = (C5089I) obj;
        switch (this.f42609m) {
            case 0:
                AbstractC5444k.m9028h(c5089i, "$this$DisposableEffect");
                return new C9606C(this.f42610n, this.f42611o, 0);
            case 1:
                AbstractC5444k.m9028h(c5089i, "$this$DisposableEffect");
                return new C9606C(this.f42610n, this.f42611o, 1);
            case 2:
                AbstractC5444k.m9028h(c5089i, "$this$DisposableEffect");
                return new C9606C(this.f42610n, this.f42611o, 2);
            default:
                AbstractC5444k.m9028h(c5089i, "$this$DisposableEffect");
                return new C9606C(this.f42610n, this.f42611o, 3);
        }
    }
}
