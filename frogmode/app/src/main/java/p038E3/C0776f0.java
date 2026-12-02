package p038E3;

/* renamed from: E3.f0 */
/* loaded from: classes3.dex */
public final class C0776f0 {

    /* renamed from: a */
    public int f2735a;

    /* renamed from: b */
    public int f2736b;

    /* renamed from: c */
    public int f2737c;

    /* renamed from: d */
    public int f2738d;

    /* renamed from: e */
    public int f2739e;

    /* renamed from: a */
    public boolean m1776a() {
        int i8 = this.f2735a;
        int i9 = 2;
        if ((i8 & 7) != 0) {
            int i10 = this.f2738d;
            int i11 = this.f2736b;
            if (((i10 > i11 ? 1 : i10 == i11 ? 2 : 4) & i8) == 0) {
                return false;
            }
        }
        if ((i8 & 112) != 0) {
            int i12 = this.f2738d;
            int i13 = this.f2737c;
            if ((((i12 > i13 ? 1 : i12 == i13 ? 2 : 4) << 4) & i8) == 0) {
                return false;
            }
        }
        if ((i8 & 1792) != 0) {
            int i14 = this.f2739e;
            int i15 = this.f2736b;
            if ((((i14 > i15 ? 1 : i14 == i15 ? 2 : 4) << 8) & i8) == 0) {
                return false;
            }
        }
        if ((i8 & 28672) != 0) {
            int i16 = this.f2739e;
            int i17 = this.f2737c;
            if (i16 > i17) {
                i9 = 1;
            } else if (i16 != i17) {
                i9 = 4;
            }
            if ((i8 & (i9 << 12)) == 0) {
                return false;
            }
        }
        return true;
    }
}
