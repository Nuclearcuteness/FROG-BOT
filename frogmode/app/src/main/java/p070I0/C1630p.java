package p070I0;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;

/* renamed from: I0.p */
/* loaded from: classes.dex */
public final class C1630p extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: o */
    public static final C1630p f5692o = new C1630p(1, 0);

    /* renamed from: p */
    public static final C1630p f5693p = new C1630p(1, 1);

    /* renamed from: q */
    public static final C1630p f5694q = new C1630p(1, 2);

    /* renamed from: n */
    public final /* synthetic */ int f5695n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1630p(int i8, int i9) {
        super(i8);
        this.f5695n = i9;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f5695n) {
            case 0:
                return C0900B.f3255a;
            case 1:
                return Boolean.FALSE;
            default:
                return Boolean.valueOf(AbstractC1577W.m3485p(obj));
        }
    }
}
