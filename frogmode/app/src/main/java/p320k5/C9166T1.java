package p320k5;

import p186V6.InterfaceC5042c;

/* renamed from: k5.T1 */
/* loaded from: classes3.dex */
public final class C9166T1 implements InterfaceC5042c {

    /* renamed from: n */
    public static final C9166T1 f38551n = new C9166T1(0);

    /* renamed from: o */
    public static final C9166T1 f38552o = new C9166T1(1);

    /* renamed from: m */
    public final /* synthetic */ int f38553m;

    public /* synthetic */ C9166T1(int i8) {
        this.f38553m = i8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f38553m) {
            case 0:
                ((Number) obj).intValue();
                return null;
            default:
                return Boolean.valueOf(obj instanceof C9126O5);
        }
    }
}
