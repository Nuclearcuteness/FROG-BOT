package p159S4;

import com.anilili.data.model.Media;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;

/* renamed from: S4.N */
/* loaded from: classes3.dex */
public final class C4094N implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f15011m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5042c f15012n;

    /* renamed from: o */
    public final /* synthetic */ Media f15013o;

    public /* synthetic */ C4094N(InterfaceC5042c interfaceC5042c, Media media, int i8) {
        this.f15011m = i8;
        this.f15012n = interfaceC5042c;
        this.f15013o = media;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f15011m) {
            case 0:
                this.f15012n.mo350c(Integer.valueOf(this.f15013o.getId()));
                break;
            case 1:
                this.f15012n.mo350c(Integer.valueOf(this.f15013o.getId()));
                break;
            case 2:
                this.f15012n.mo350c(Integer.valueOf(this.f15013o.getId()));
                break;
            case 3:
                this.f15012n.mo350c(Integer.valueOf(this.f15013o.getId()));
                break;
            case 4:
                this.f15012n.mo350c(this.f15013o);
                break;
            case 5:
                this.f15012n.mo350c(Integer.valueOf(this.f15013o.getId()));
                break;
            case 6:
                this.f15012n.mo350c(Integer.valueOf(this.f15013o.getId()));
                break;
            case 7:
                this.f15012n.mo350c(Integer.valueOf(this.f15013o.getId()));
                break;
            case 8:
                this.f15012n.mo350c(Integer.valueOf(this.f15013o.getId()));
                break;
            default:
                this.f15012n.mo350c(Integer.valueOf(this.f15013o.getId()));
                break;
        }
        return C0900B.f3255a;
    }
}
