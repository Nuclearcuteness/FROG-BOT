package p043F;

import java.util.List;
import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;

/* renamed from: F.c */
/* loaded from: classes.dex */
public final class C0964c extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f3488n;

    /* renamed from: o */
    public final /* synthetic */ List f3489o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0964c(int i8, List list) {
        super(0);
        this.f3488n = i8;
        this.f3489o = list;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f3488n) {
            case 0:
                Object obj = this.f3489o.get(2);
                AbstractC5444k.m9026f(obj, "null cannot be cast to non-null type kotlin.Int");
                return (Integer) obj;
            default:
                return this.f3489o;
        }
    }
}
