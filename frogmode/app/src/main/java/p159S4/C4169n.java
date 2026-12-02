package p159S4;

import com.anilili.data.model.StudioNode;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;

/* renamed from: S4.n */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4169n implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f15577m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5042c f15578n;

    /* renamed from: o */
    public final /* synthetic */ StudioNode f15579o;

    public /* synthetic */ C4169n(InterfaceC5042c interfaceC5042c, StudioNode studioNode, int i8) {
        this.f15577m = i8;
        this.f15578n = interfaceC5042c;
        this.f15579o = studioNode;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f15577m) {
            case 0:
                this.f15578n.mo350c(this.f15579o);
                break;
            default:
                this.f15578n.mo350c(this.f15579o);
                break;
        }
        return C0900B.f3255a;
    }
}
