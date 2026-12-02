package p211Y4;

import p008B.AbstractC0203L;
import p041E6.C0900B;
import p162T.AbstractC4237E3;
import p186V6.InterfaceC5044e;
import p188W.C5155q;

/* renamed from: Y4.j */
/* loaded from: classes3.dex */
public final class C5767j implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f22847m;

    /* renamed from: n */
    public final /* synthetic */ int f22848n;

    /* renamed from: o */
    public final /* synthetic */ EnumC5776s f22849o;

    /* renamed from: p */
    public final /* synthetic */ int f22850p;

    public /* synthetic */ C5767j(int i8, EnumC5776s enumC5776s, int i9, int i10) {
        this.f22847m = i10;
        this.f22848n = i8;
        this.f22849o = enumC5776s;
        this.f22850p = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        String str;
        String str2;
        switch (this.f22847m) {
            case 0:
                C5155q c5155q = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    int i8 = this.f22848n;
                    EnumC5776s enumC5776s = this.f22849o;
                    if (i8 > 0) {
                        StringBuilder m518s = AbstractC0203L.m518s(enumC5776s.f22884m, "  ");
                        m518s.append(this.f22850p);
                        str = m518s.toString();
                    } else {
                        str = enumC5776s.f22884m;
                    }
                    AbstractC4237E3.m7395b(str, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 0, 0, 131070);
                }
                break;
            default:
                C5155q c5155q2 = (C5155q) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    int i9 = this.f22848n;
                    EnumC5776s enumC5776s2 = this.f22849o;
                    if (i9 > 0) {
                        StringBuilder m518s2 = AbstractC0203L.m518s(enumC5776s2.f22884m, "  ");
                        m518s2.append(this.f22850p);
                        str2 = m518s2.toString();
                    } else {
                        str2 = enumC5776s2.f22884m;
                    }
                    AbstractC4237E3.m7395b(str2, null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q2, 0, 0, 131070);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
