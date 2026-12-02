package p300i5;

import com.anilili.data.model.EpisodeItem;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p273f5.C7267i0;

/* renamed from: i5.n2 */
/* loaded from: classes3.dex */
public final class C8173n2 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f34868m;

    /* renamed from: n */
    public final /* synthetic */ C7267i0 f34869n;

    /* renamed from: o */
    public final /* synthetic */ EpisodeItem f34870o;

    public /* synthetic */ C8173n2(C7267i0 c7267i0, EpisodeItem episodeItem, int i8) {
        this.f34868m = i8;
        this.f34869n = c7267i0;
        this.f34870o = episodeItem;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        switch (this.f34868m) {
            case 0:
                this.f34869n.mo350c(this.f34870o);
                break;
            default:
                this.f34869n.mo350c(this.f34870o);
                break;
        }
        return C0900B.f3255a;
    }
}
