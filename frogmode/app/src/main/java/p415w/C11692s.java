package p415w;

import p041E6.C0900B;
import p062H0.C1353I;
import p121O0.AbstractC3234v;
import p121O0.C3219g;
import p121O0.C3223k;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;

/* renamed from: w.s */
/* loaded from: classes3.dex */
public final class C11692s extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: o */
    public static final C11692s f49506o = new C11692s(1, 0);

    /* renamed from: p */
    public static final C11692s f49507p = new C11692s(1, 1);

    /* renamed from: q */
    public static final C11692s f49508q = new C11692s(1, 2);

    /* renamed from: n */
    public final /* synthetic */ int f49509n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C11692s(int i8, int i9) {
        super(i8);
        this.f49509n = i9;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f49509n) {
            case 0:
                ((C1353I) obj).m2900a();
                break;
            case 1:
                ((Number) obj).longValue();
                break;
            default:
                AbstractC3234v.m5638i((C3223k) obj, C3219g.f11587d);
                break;
        }
        return C0900B.f3255a;
    }
}
