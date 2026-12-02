package p117N4;

import p186V6.InterfaceC5042c;
import p225a2.C5901y;

/* renamed from: N4.e */
/* loaded from: classes3.dex */
public final class C3174e implements InterfaceC5042c {

    /* renamed from: n */
    public static final C3174e f11454n = new C3174e(0);

    /* renamed from: o */
    public static final C3174e f11455o = new C3174e(1);

    /* renamed from: m */
    public final /* synthetic */ int f11456m;

    public /* synthetic */ C3174e(int i8) {
        this.f11456m = i8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f11456m) {
            case 0:
                return Boolean.valueOf(obj instanceof C3171b);
            default:
                return Boolean.valueOf(obj instanceof C5901y);
        }
    }
}
