package p329l5;

import java.util.Map;
import p041E6.C0900B;
import p078J.C1883t;
import p121O0.AbstractC3234v;
import p121O0.C3223k;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5042c;
import p188W.C5089I;
import p195W6.AbstractC5444k;
import p320k5.C9181U7;

/* renamed from: l5.h */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9888h implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f42161m;

    /* renamed from: n */
    public final /* synthetic */ C9181U7 f42162n;

    public /* synthetic */ C9888h(int i8, C9181U7 c9181u7) {
        this.f42161m = i8;
        this.f42162n = c9181u7;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f42161m) {
            case 0:
                AbstractC5444k.m9028h((C5089I) obj, "$this$DisposableEffect");
                return new C1883t(13, this.f42162n);
            case 1:
                String str = (String) obj;
                AbstractC5444k.m9028h(str, "it");
                this.f42162n.m15324u(str);
                return C0900B.f3255a;
            case 2:
                C3223k c3223k = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k, "$this$semantics");
                AbstractC3234v.m5635f(c3223k, "Mode " + this.f42162n.f38639a.m15198a() + ". Triple tap to choose another");
                return C0900B.f3255a;
            case 3:
                Map.Entry entry = (Map.Entry) obj;
                AbstractC5444k.m9028h(entry, "it");
                return Boolean.valueOf(this.f42162n.f38641c.f38000h.contains(entry.getKey()));
            default:
                this.f42162n.f38656r.m8390g(AbstractC3487a.m6301E(((int) (((Float) obj).floatValue() * 20)) * 5, 0, 95));
                return C0900B.f3255a;
        }
    }
}
