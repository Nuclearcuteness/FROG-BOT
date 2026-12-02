package p300i5;

import com.anilili.data.model.Category;
import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.EpisodesResult;
import com.anilili.data.model.SourceVariant;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p437y4.C12221l1;

/* renamed from: i5.m8 */
/* loaded from: classes3.dex */
public final class C8169m8 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f34839q;

    /* renamed from: r */
    public /* synthetic */ Object f34840r;

    /* renamed from: s */
    public final /* synthetic */ C7893J8 f34841s;

    /* renamed from: t */
    public final /* synthetic */ EpisodeItem f34842t;

    /* renamed from: u */
    public final /* synthetic */ C7851F6 f34843u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8169m8(C7893J8 c7893j8, EpisodeItem episodeItem, C7851F6 c7851f6, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f34841s = c7893j8;
        this.f34842t = episodeItem;
        this.f34843u = c7851f6;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8169m8) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C8169m8 c8169m8 = new C8169m8(this.f34841s, this.f34842t, this.f34843u, interfaceC2717d);
        c8169m8.f34840r = obj;
        return c8169m8;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f34839q;
        C0900B c0900b = C0900B.f3255a;
        EpisodeItem episodeItem = this.f34842t;
        C7893J8 c7893j8 = this.f34841s;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C7851F6 c7851f6 = this.f34843u;
                C12221l1 c12221l1 = c7893j8.f32585b;
                int i9 = c7893j8.f32595g;
                double number = episodeItem.getNumber();
                String str = c7851f6.f32265c;
                Category category = c7851f6.f32266d;
                SourceVariant sourceVariant = c7851f6.f32267e;
                EpisodesResult episodesResult = c7893j8.f32610n0;
                this.f34839q = 1;
                if (c12221l1.m19409J(i9, number, str, category, sourceVariant, episodesResult, this) == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            m7903z = c0900b;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            if (m1988a instanceof CancellationException) {
                throw m1988a;
            }
            c7893j8.f32560C.remove(new Double(episodeItem.getNumber()));
        }
        return c0900b;
    }
}
