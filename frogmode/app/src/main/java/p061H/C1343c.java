package p061H;

import p041E6.C0900B;
import p041E6.InterfaceC0906e;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;

/* renamed from: H.c */
/* loaded from: classes3.dex */
public final class C1343c extends AbstractC5445l implements InterfaceC5040a {

    /* renamed from: n */
    public final /* synthetic */ int f4627n = 1;

    /* renamed from: o */
    public final /* synthetic */ boolean f4628o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC0906e f4629p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1343c(InterfaceC5040a interfaceC5040a, boolean z8) {
        super(0);
        this.f4628o = z8;
        this.f4629p = (AbstractC5445l) interfaceC5040a;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [V6.a, W6.l] */
    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f4627n) {
            case 0:
                ((InterfaceC5042c) this.f4629p).mo350c(Boolean.valueOf(!this.f4628o));
                break;
            default:
                if (this.f4628o) {
                    ((AbstractC5445l) this.f4629p).mo15a();
                }
                break;
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1343c(InterfaceC5042c interfaceC5042c, boolean z8) {
        super(0);
        this.f4629p = interfaceC5042c;
        this.f4628o = z8;
    }
}
