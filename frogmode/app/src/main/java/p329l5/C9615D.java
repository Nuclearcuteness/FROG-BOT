package p329l5;

import java.util.List;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p121O0.AbstractC3234v;
import p121O0.C3223k;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p320k5.C9132P2;

/* renamed from: l5.D */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9615D implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f40523m;

    /* renamed from: n */
    public final /* synthetic */ String f40524n;

    public /* synthetic */ C9615D(String str, int i8) {
        this.f40523m = i8;
        this.f40524n = str;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f40523m) {
            case 0:
                C3223k c3223k = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k, "$this$semantics");
                AbstractC3234v.m5635f(c3223k, this.f40524n + " profile image");
                return C0900B.f3255a;
            case 1:
                C3223k c3223k2 = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k2, "$this$semantics");
                AbstractC3234v.m5635f(c3223k2, this.f40524n);
                return C0900B.f3255a;
            case 2:
                C3223k c3223k3 = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k3, "$this$semantics");
                AbstractC3234v.m5635f(c3223k3, "Search " + this.f40524n + " numbers or titles");
                return C0900B.f3255a;
            case 3:
                List list = (List) obj;
                AbstractC5444k.m9028h(list, "it");
                return "albums-" + this.f40524n + "-" + ((C9132P2) AbstractC1147p.m2299K0(list)).f38350a;
            default:
                C3223k c3223k4 = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k4, "$this$semantics");
                AbstractC3234v.m5635f(c3223k4, this.f40524n);
                return C0900B.f3255a;
        }
    }
}
