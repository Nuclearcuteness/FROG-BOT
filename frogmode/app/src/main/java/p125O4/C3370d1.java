package p125O4;

import com.anilili.playback.EpisodeExportWorker;
import p111M6.AbstractC3097c;

/* renamed from: O4.d1 */
/* loaded from: classes3.dex */
public final class C3370d1 extends AbstractC3097c {

    /* renamed from: p */
    public String f12149p;

    /* renamed from: q */
    public /* synthetic */ Object f12150q;

    /* renamed from: r */
    public final /* synthetic */ EpisodeExportWorker f12151r;

    /* renamed from: s */
    public int f12152s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3370d1(EpisodeExportWorker episodeExportWorker, AbstractC3097c abstractC3097c) {
        super(abstractC3097c);
        this.f12151r = episodeExportWorker;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        this.f12150q = obj;
        this.f12152s |= Integer.MIN_VALUE;
        return this.f12151r.mo10806d(this);
    }
}
