package p017C;

import p041E6.C0900B;
import p121O0.AbstractC3234v;
import p121O0.C3223k;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;

/* renamed from: C.j */
/* loaded from: classes.dex */
public final class C0410j extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f1407n;

    /* renamed from: o */
    public final /* synthetic */ String f1408o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0410j(String str, int i8) {
        super(1);
        this.f1407n = i8;
        this.f1408o = str;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f1407n) {
            case 0:
                ((Number) obj).intValue();
                break;
            case 1:
                C3223k c3223k = (C3223k) obj;
                AbstractC3234v.m5635f(c3223k, this.f1408o);
                AbstractC3234v.m5639j(c3223k, 5);
                break;
            default:
                C3223k c3223k2 = (C3223k) obj;
                AbstractC3234v.m5635f(c3223k2, this.f1408o);
                AbstractC3234v.m5639j(c3223k2, 5);
                break;
        }
        return C0900B.f3255a;
    }
}
