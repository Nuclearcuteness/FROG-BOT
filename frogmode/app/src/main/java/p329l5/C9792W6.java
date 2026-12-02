package p329l5;

import com.google.android.gms.internal.cast.AbstractC6569A;
import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p295i0.InterfaceC7738q;
import p320k5.EnumC9062H4;

/* renamed from: l5.W6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9792W6 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f41553m;

    /* renamed from: n */
    public final /* synthetic */ EnumC9062H4 f41554n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC7738q f41555o;

    public /* synthetic */ C9792W6(EnumC9062H4 enumC9062H4, InterfaceC7738q interfaceC7738q, int i8, int i9) {
        this.f41553m = i9;
        this.f41554n = enumC9062H4;
        this.f41555o = interfaceC7738q;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f41553m;
        C5155q c5155q = (C5155q) obj;
        ((Integer) obj2).getClass();
        switch (i8) {
            case 0:
                AbstractC6569A.m11659j(this.f41554n, this.f41555o, c5155q, AbstractC5157r.m8587h0(1));
                break;
            default:
                AbstractC6569A.m11662m(this.f41554n, this.f41555o, c5155q, AbstractC5157r.m8587h0(1));
                break;
        }
        return C0900B.f3255a;
    }
}
