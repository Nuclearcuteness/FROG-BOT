package p329l5;

import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p277g0.C7368u;

/* renamed from: l5.e5 */
/* loaded from: classes3.dex */
public final class C9867e5 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f42019m;

    /* renamed from: n */
    public final /* synthetic */ C7368u f42020n;

    /* renamed from: o */
    public final /* synthetic */ int f42021o;

    public /* synthetic */ C9867e5(C7368u c7368u, int i8, int i9) {
        this.f42019m = i9;
        this.f42020n = c7368u;
        this.f42021o = i8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f42019m) {
            case 0:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                int i8 = this.f42021o;
                C7368u c7368u = this.f42020n;
                if (booleanValue) {
                    c7368u.put(Integer.valueOf(i8), Boolean.TRUE);
                } else {
                    c7368u.remove(Integer.valueOf(i8));
                }
                break;
            default:
                boolean booleanValue2 = ((Boolean) obj).booleanValue();
                int i9 = this.f42021o;
                C7368u c7368u2 = this.f42020n;
                if (booleanValue2) {
                    c7368u2.put(Integer.valueOf(i9), Boolean.TRUE);
                } else {
                    c7368u2.remove(Integer.valueOf(i9));
                }
                break;
        }
        return C0900B.f3255a;
    }
}
