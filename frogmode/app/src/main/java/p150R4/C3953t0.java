package p150R4;

import com.google.android.gms.internal.cast.AbstractC6689e;
import java.io.Serializable;
import java.util.List;
import p041E6.C0900B;
import p041E6.InterfaceC0906e;
import p167T4.AbstractC4582z;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p193W4.AbstractC5343e2;
import p247c4.AbstractC6513v;
import p257d5.AbstractC6858D;
import p257d5.C6871i;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p304j$.time.ZoneId;
import p320k5.C9132P2;

/* renamed from: R4.t0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3953t0 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14503m;

    /* renamed from: n */
    public final /* synthetic */ Object f14504n;

    /* renamed from: o */
    public final /* synthetic */ boolean f14505o;

    /* renamed from: p */
    public final /* synthetic */ Object f14506p;

    public /* synthetic */ C3953t0(int i8, InterfaceC5040a interfaceC5040a, String str, boolean z8) {
        this.f14503m = 5;
        this.f14505o = z8;
        this.f14504n = str;
        this.f14506p = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f14503m;
        C5155q c5155q = (C5155q) obj;
        ((Integer) obj2).getClass();
        switch (i8) {
            case 0:
                int m8587h0 = AbstractC5157r.m8587h0(385);
                AbstractC3771E0.m6979b((C7735n) this.f14506p, (String) this.f14504n, this.f14505o, c5155q, m8587h0);
                break;
            case 1:
                AbstractC4582z.m7605d((String) this.f14504n, this.f14505o, (InterfaceC7738q) this.f14506p, c5155q, AbstractC5157r.m8587h0(1));
                break;
            case 2:
                int m8587h02 = AbstractC5157r.m8587h0(385);
                AbstractC5343e2.m8824i((List) this.f14506p, this.f14505o, (InterfaceC5044e) this.f14504n, c5155q, m8587h02);
                break;
            case 3:
                int m8587h03 = AbstractC5157r.m8587h0(1);
                AbstractC6858D.m12175h((C6871i) this.f14506p, (ZoneId) this.f14504n, this.f14505o, c5155q, m8587h03);
                break;
            case 4:
                AbstractC6689e.m11963g((C9132P2) this.f14506p, this.f14505o, (InterfaceC5040a) this.f14504n, c5155q, AbstractC5157r.m8587h0(1));
                break;
            default:
                AbstractC6513v.m11414i(AbstractC5157r.m8587h0(1), (InterfaceC5040a) this.f14506p, c5155q, (String) this.f14504n, this.f14505o);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C3953t0(Object obj, Serializable serializable, boolean z8, int i8, int i9) {
        this.f14503m = i9;
        this.f14506p = obj;
        this.f14504n = serializable;
        this.f14505o = z8;
    }

    public /* synthetic */ C3953t0(Object obj, boolean z8, InterfaceC0906e interfaceC0906e, int i8, int i9) {
        this.f14503m = i9;
        this.f14506p = obj;
        this.f14505o = z8;
        this.f14504n = interfaceC0906e;
    }

    public /* synthetic */ C3953t0(String str, boolean z8, InterfaceC7738q interfaceC7738q, int i8) {
        this.f14503m = 1;
        this.f14504n = str;
        this.f14505o = z8;
        this.f14506p = interfaceC7738q;
    }
}
