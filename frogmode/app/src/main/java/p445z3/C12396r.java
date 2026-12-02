package p445z3;

import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;

/* renamed from: z3.r */
/* loaded from: classes3.dex */
public final class C12396r extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f52325n;

    /* renamed from: o */
    public final /* synthetic */ C12363D f52326o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C12396r(C12363D c12363d, int i8) {
        super(1);
        this.f52325n = i8;
        this.f52326o = c12363d;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f52325n) {
            case 0:
                AbstractC5444k.m9028h((AbstractC12403y) obj, "destination");
                return Boolean.valueOf(!this.f52326o.f52210m.containsKey(Integer.valueOf(r2.f52360r)));
            default:
                AbstractC5444k.m9028h((AbstractC12403y) obj, "destination");
                return Boolean.valueOf(!this.f52326o.f52210m.containsKey(Integer.valueOf(r2.f52360r)));
        }
    }
}
