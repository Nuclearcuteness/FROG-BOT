package p125O4;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p339m6.AbstractC10183h;

/* renamed from: O4.Q */
/* loaded from: classes3.dex */
public final class C3314Q implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f11921m;

    /* renamed from: n */
    public final /* synthetic */ AbstractC10183h f11922n;

    public /* synthetic */ C3314Q(AbstractC10183h abstractC10183h, int i8) {
        this.f11921m = i8;
        this.f11922n = abstractC10183h;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f11921m) {
            case 0:
                this.f11922n.cancel(false);
                break;
            default:
                this.f11922n.cancel(false);
                break;
        }
        return C0900B.f3255a;
    }
}
