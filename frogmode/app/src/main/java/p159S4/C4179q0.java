package p159S4;

import com.anilili.data.model.Media;
import p041E6.C0900B;
import p041E6.C0911j;
import p184V4.AbstractC4925I1;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;

/* renamed from: S4.q0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4179q0 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f15618m = 1;

    /* renamed from: n */
    public final /* synthetic */ Media f15619n;

    public /* synthetic */ C4179q0(int i8, Media media) {
        this.f15619n = media;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f15618m) {
            case 0:
                return new C0911j(this.f15619n, ((C4148g) obj).f15381b);
            default:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(1);
                AbstractC4925I1.m8187g(this.f15619n, (C5155q) obj, m8587h0);
                return C0900B.f3255a;
        }
    }
}
