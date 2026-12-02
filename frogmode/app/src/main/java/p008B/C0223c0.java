package p008B;

import p041E6.C0900B;
import p044F0.AbstractC1006T;
import p044F0.AbstractC1007U;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p213Y6.AbstractC5779a;

/* renamed from: B.c0 */
/* loaded from: classes.dex */
public final class C0223c0 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f776n = 1;

    /* renamed from: o */
    public final /* synthetic */ int f777o;

    /* renamed from: p */
    public final /* synthetic */ AbstractC1007U f778p;

    /* renamed from: q */
    public final /* synthetic */ int f779q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0223c0(int i8, AbstractC1007U abstractC1007U, int i9) {
        super(1);
        this.f777o = i8;
        this.f778p = abstractC1007U;
        this.f779q = i9;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f776n) {
            case 0:
                AbstractC1006T.m2108d(this.f777o, this.f779q, (AbstractC1006T) obj, this.f778p);
                break;
            default:
                AbstractC1006T.m2108d(AbstractC5779a.m9570M((this.f777o - r0.f3638m) / 2.0f), AbstractC5779a.m9570M((this.f779q - r0.f3639n) / 2.0f), (AbstractC1006T) obj, this.f778p);
                break;
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0223c0(AbstractC1007U abstractC1007U, int i8, int i9) {
        super(1);
        this.f778p = abstractC1007U;
        this.f777o = i8;
        this.f779q = i9;
    }
}
