package p113N0;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;

/* renamed from: N0.d */
/* loaded from: classes3.dex */
public final class C3156d extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: o */
    public static final C3156d f11312o = new C3156d(1, 0);

    /* renamed from: p */
    public static final C3156d f11313p = new C3156d(1, 1);

    /* renamed from: q */
    public static final C3156d f11314q = new C3156d(1, 2);

    /* renamed from: n */
    public final /* synthetic */ int f11315n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3156d(int i8, int i9) {
        super(i8);
        this.f11315n = i9;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f11315n) {
            case 0:
                ((Number) obj).longValue();
                return C0900B.f3255a;
            case 1:
                return Integer.valueOf(((C3164l) obj).f11335b);
            default:
                return Integer.valueOf(((C3164l) obj).f11336c.m11112a());
        }
    }
}
