package p269f1;

import p041E6.C0900B;
import p055G2.RunnableC1218c;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;

/* renamed from: f1.a */
/* loaded from: classes3.dex */
public final class C7074a extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: o */
    public static final C7074a f28435o = new C7074a(1, 0);

    /* renamed from: p */
    public static final C7074a f28436p = new C7074a(1, 1);

    /* renamed from: q */
    public static final C7074a f28437q = new C7074a(1, 2);

    /* renamed from: r */
    public static final C7074a f28438r = new C7074a(1, 3);

    /* renamed from: n */
    public final /* synthetic */ int f28439n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7074a(int i8, int i9) {
        super(i8);
        this.f28439n = i9;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f28439n) {
            case 0:
                AbstractC7080g abstractC7080g = (AbstractC7080g) obj;
                abstractC7080g.getHandler().post(new RunnableC1218c(14, abstractC7080g.f28477z));
                break;
            case 1:
                break;
            case 2:
                break;
            default:
                break;
        }
        return C0900B.f3255a;
    }
}
