package p159S4;

import com.anilili.data.model.Media;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;

/* renamed from: S4.k0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4161k0 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f15477m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5042c f15478n;

    /* renamed from: o */
    public final /* synthetic */ Media f15479o;

    public /* synthetic */ C4161k0(InterfaceC5042c interfaceC5042c, Media media, int i8) {
        this.f15477m = i8;
        this.f15478n = interfaceC5042c;
        this.f15479o = media;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f15477m) {
            case 0:
                this.f15478n.mo350c(Integer.valueOf(this.f15479o.getId()));
                break;
            case 1:
                this.f15478n.mo350c(Integer.valueOf(this.f15479o.getId()));
                break;
            case 2:
                this.f15478n.mo350c(this.f15479o);
                break;
            case 3:
                this.f15478n.mo350c(Integer.valueOf(this.f15479o.getId()));
                break;
            case 4:
                this.f15478n.mo350c(Integer.valueOf(this.f15479o.getId()));
                break;
            case 5:
                this.f15478n.mo350c(Integer.valueOf(this.f15479o.getId()));
                break;
            case 6:
                this.f15478n.mo350c(this.f15479o);
                break;
            case 7:
                this.f15478n.mo350c(Integer.valueOf(this.f15479o.getId()));
                break;
            default:
                this.f15478n.mo350c(Integer.valueOf(this.f15479o.getId()));
                break;
        }
        return C0900B.f3255a;
    }
}
