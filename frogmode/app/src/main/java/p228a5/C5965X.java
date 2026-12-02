package p228a5;

import com.anilili.data.model.EpisodeItem;
import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5444k;

/* renamed from: a5.X */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5965X implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f23615m = 1;

    /* renamed from: n */
    public final /* synthetic */ int f23616n;

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f23615m) {
            case 0:
                ((Integer) obj2).getClass();
                AbstractC5927D0.m9795B(this.f23616n, AbstractC5157r.m8587h0(1), (C5155q) obj);
                return C0900B.f3255a;
            default:
                ((Integer) obj).intValue();
                EpisodeItem episodeItem = (EpisodeItem) obj2;
                AbstractC5444k.m9028h(episodeItem, "episode");
                return this.f23616n + ":" + episodeItem.getPipeId();
        }
    }

    public /* synthetic */ C5965X(int i8, int i9) {
        this.f23616n = i8;
    }
}
