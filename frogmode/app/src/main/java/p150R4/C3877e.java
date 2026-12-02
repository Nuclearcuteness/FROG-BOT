package p150R4;

import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.EpisodeMetadataKt;
import com.anilili.data.model.Media;
import p041E6.C0900B;
import p121O0.AbstractC3234v;
import p121O0.C3223k;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;

/* renamed from: R4.e */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3877e implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f14122m;

    /* renamed from: n */
    public final /* synthetic */ Media f14123n;

    public /* synthetic */ C3877e(int i8, Media media) {
        this.f14122m = i8;
        this.f14123n = media;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f14122m) {
            case 0:
                C3223k c3223k = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k, "$this$semantics");
                AbstractC3234v.m5635f(c3223k, this.f14123n.getTitle().getPreferred());
                return C0900B.f3255a;
            default:
                EpisodeItem episodeItem = (EpisodeItem) obj;
                AbstractC5444k.m9028h(episodeItem, "it");
                return Boolean.valueOf(EpisodeMetadataKt.episodeIsUnaired$default(episodeItem, this.f14123n, 0L, null, 12, null));
        }
    }
}
