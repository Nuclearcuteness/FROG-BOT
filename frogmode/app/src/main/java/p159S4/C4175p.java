package p159S4;

import com.google.android.gms.internal.cast.AbstractC6569A;
import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p320k5.EnumC9336k8;

/* renamed from: S4.p */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4175p implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f15607m = 0;

    /* renamed from: n */
    public final /* synthetic */ long f15608n;

    /* renamed from: o */
    public final /* synthetic */ Object f15609o;

    public /* synthetic */ C4175p(long j8, Integer num, int i8) {
        this.f15608n = j8;
        this.f15609o = num;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f15607m;
        C5155q c5155q = (C5155q) obj;
        ((Integer) obj2).getClass();
        switch (i8) {
            case 0:
                AbstractC4167m0.m7357n(this.f15608n, (Integer) this.f15609o, c5155q, AbstractC5157r.m8587h0(1));
                break;
            default:
                AbstractC6569A.m11672w((EnumC9336k8) this.f15609o, this.f15608n, c5155q, AbstractC5157r.m8587h0(1));
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C4175p(EnumC9336k8 enumC9336k8, long j8, int i8) {
        this.f15609o = enumC9336k8;
        this.f15608n = j8;
    }
}
