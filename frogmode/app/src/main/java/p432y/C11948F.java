package p432y;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p350o0.C10333c;

/* renamed from: y.F */
/* loaded from: classes3.dex */
public final class C11948F extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: o */
    public static final C11948F f50475o = new C11948F(1, 0);

    /* renamed from: p */
    public static final C11948F f50476p = new C11948F(1, 1);

    /* renamed from: q */
    public static final C11948F f50477q = new C11948F(1, 2);

    /* renamed from: n */
    public final /* synthetic */ int f50478n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11948F(int i8, int i9) {
        super(i8);
        this.f50478n = i9;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final /* synthetic */ Object mo350c(Object obj) {
        switch (this.f50478n) {
            case 0:
                long j8 = ((C10333c) obj).f44133a;
                return C0900B.f3255a;
            case 1:
                return Boolean.TRUE;
            default:
                ((Number) obj).floatValue();
                return C0900B.f3255a;
        }
    }
}
