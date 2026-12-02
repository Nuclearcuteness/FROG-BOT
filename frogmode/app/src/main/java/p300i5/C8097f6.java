package p300i5;

import java.util.Map;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.C1119A;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p295i0.InterfaceC7738q;
import p437y4.C12132F1;
import p437y4.C12141I1;
import p437y4.C12144J1;

/* renamed from: i5.f6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C8097f6 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f34284m = 0;

    /* renamed from: n */
    public final /* synthetic */ boolean f34285n;

    /* renamed from: o */
    public final /* synthetic */ long f34286o;

    /* renamed from: p */
    public final /* synthetic */ long f34287p;

    /* renamed from: q */
    public final /* synthetic */ Object f34288q;

    public /* synthetic */ C8097f6(long j8, long j9, boolean z8, InterfaceC7738q interfaceC7738q, int i8) {
        this.f34286o = j8;
        this.f34287p = j9;
        this.f34285n = z8;
        this.f34288q = interfaceC7738q;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C12141I1 c12141i1;
        Object obj3 = this.f34288q;
        switch (this.f34284m) {
            case 0:
                ((Integer) obj2).getClass();
                AbstractC8197p6.m13782e(this.f34286o, this.f34287p, this.f34285n, (InterfaceC7738q) obj3, (C5155q) obj, AbstractC5157r.m8587h0(1));
                return C0900B.f3255a;
            default:
                C12132F1 c12132f1 = (C12132F1) obj2;
                AbstractC5444k.m9028h((String) obj, "<unused var>");
                Map map = c12132f1 != null ? c12132f1.f51185a : null;
                if (map == null) {
                    map = C1119A.f3913m;
                }
                String str = (String) obj3;
                C12141I1 c12141i12 = (C12141I1) map.get(str);
                if (c12141i12 == null) {
                    C12144J1 c12144j1 = C12144J1.f51226a;
                    c12141i1 = C12144J1.m19370c(str);
                } else {
                    c12141i1 = c12141i12;
                }
                boolean z8 = this.f34285n;
                double d8 = c12141i1.f51213a;
                if (z8) {
                    d8 += (this.f34286o - d8) * 0.3d;
                }
                double d9 = z8 ? 1.0d : 0.0d;
                double d10 = c12141i1.f51214b;
                return new C12132F1(this.f34287p, AbstractC1125G.m2230i0(map, new C0911j(str, new C12141I1(d8, ((d9 - d10) * 0.3d) + d10, (c12141i12 != null ? c12141i12.f51215c : 0) + 1))));
        }
    }

    public /* synthetic */ C8097f6(String str, boolean z8, long j8, long j9) {
        this.f34288q = str;
        this.f34285n = z8;
        this.f34286o = j8;
        this.f34287p = j9;
    }
}
