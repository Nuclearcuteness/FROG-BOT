package p415w;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p342n0.InterfaceC10251j;

/* renamed from: w.M */
/* loaded from: classes.dex */
public final class C11643M extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: o */
    public static final C11643M f49339o = new C11643M(1, 0);

    /* renamed from: p */
    public static final C11643M f49340p = new C11643M(1, 1);

    /* renamed from: q */
    public static final C11643M f49341q = new C11643M(1, 2);

    /* renamed from: n */
    public final /* synthetic */ int f49342n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11643M(int i8, int i9) {
        super(i8);
        this.f49342n = i9;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f49342n) {
            case 0:
                ((InterfaceC10251j) obj).mo3055d(false);
                return C0900B.f3255a;
            case 1:
                return C0900B.f3255a;
            default:
                return new C11633D0(((Number) obj).intValue());
        }
    }
}
