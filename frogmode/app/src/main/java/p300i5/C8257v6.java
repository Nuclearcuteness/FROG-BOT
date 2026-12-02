package p300i5;

import com.anilili.data.model.Category;
import com.anilili.data.model.EpisodesResult;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5443j;
import p195W6.C5434a;
import p195W6.C5435b;

/* renamed from: i5.v6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C8257v6 extends C5434a implements InterfaceC5044e {

    /* renamed from: t */
    public final /* synthetic */ Category f35512t;

    /* renamed from: u */
    public final /* synthetic */ Double f35513u;

    /* renamed from: v */
    public final /* synthetic */ boolean f35514v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8257v6(Category category, Double d8, boolean z8) {
        super(2, 4, AbstractC5443j.class, C5435b.f22092m, "carries", "invokeSuspend$carries(Lcom/anilili/data/model/Category;Ljava/lang/Double;ZLcom/anilili/data/model/EpisodesResult;)Z");
        this.f35512t = category;
        this.f35513u = d8;
        this.f35514v = z8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        Double d8 = this.f35513u;
        boolean z8 = this.f35514v;
        return Boolean.valueOf(C7801A6.m13451s(this.f35512t, d8, z8, (EpisodesResult) obj));
    }
}
