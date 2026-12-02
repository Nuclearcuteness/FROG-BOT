package p091K4;

import com.anilili.data.remote.ListProgressSyncWorker;
import p111M6.AbstractC3097c;
import p446z4.EnumC12436d;

/* renamed from: K4.q8 */
/* loaded from: classes3.dex */
public final class C2582q8 extends AbstractC3097c {

    /* renamed from: p */
    public int f9288p;

    /* renamed from: q */
    public int f9289q;

    /* renamed from: r */
    public int f9290r;

    /* renamed from: s */
    public int f9291s;

    /* renamed from: t */
    public EnumC12436d f9292t;

    /* renamed from: u */
    public ListProgressSyncWorker f9293u;

    /* renamed from: v */
    public /* synthetic */ Object f9294v;

    /* renamed from: w */
    public final /* synthetic */ ListProgressSyncWorker f9295w;

    /* renamed from: x */
    public int f9296x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2582q8(ListProgressSyncWorker listProgressSyncWorker, AbstractC3097c abstractC3097c) {
        super(abstractC3097c);
        this.f9295w = listProgressSyncWorker;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        this.f9294v = obj;
        this.f9296x |= Integer.MIN_VALUE;
        return this.f9295w.mo10806d(this);
    }
}
