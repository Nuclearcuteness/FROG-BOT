package p159S4;

import android.content.Context;
import android.widget.Toast;
import com.anilili.data.model.Category;
import com.anilili.data.model.EpisodesResult;
import com.anilili.data.model.Media;
import com.anilili.data.model.SourceVariant;
import java.util.ArrayList;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p100L4.EnumC2935s;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p125O4.C3250A;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p349o.AbstractC10303E;

/* renamed from: S4.e1 */
/* loaded from: classes3.dex */
public final class C4144e1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ boolean f15341A;

    /* renamed from: B */
    public final /* synthetic */ boolean f15342B;

    /* renamed from: C */
    public final /* synthetic */ InterfaceC5044e f15343C;

    /* renamed from: D */
    public final /* synthetic */ InterfaceC5122Z f15344D;

    /* renamed from: q */
    public int f15345q;

    /* renamed from: r */
    public /* synthetic */ Object f15346r;

    /* renamed from: s */
    public final /* synthetic */ Context f15347s;

    /* renamed from: t */
    public final /* synthetic */ int f15348t;

    /* renamed from: u */
    public final /* synthetic */ Media f15349u;

    /* renamed from: v */
    public final /* synthetic */ Category f15350v;

    /* renamed from: w */
    public final /* synthetic */ String f15351w;

    /* renamed from: x */
    public final /* synthetic */ SourceVariant f15352x;

    /* renamed from: y */
    public final /* synthetic */ ArrayList f15353y;

    /* renamed from: z */
    public final /* synthetic */ EnumC2935s f15354z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4144e1(Context context, int i8, Media media, Category category, String str, SourceVariant sourceVariant, ArrayList arrayList, EnumC2935s enumC2935s, boolean z8, boolean z9, InterfaceC5044e interfaceC5044e, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f15347s = context;
        this.f15348t = i8;
        this.f15349u = media;
        this.f15350v = category;
        this.f15351w = str;
        this.f15352x = sourceVariant;
        this.f15353y = arrayList;
        this.f15354z = enumC2935s;
        this.f15341A = z8;
        this.f15342B = z9;
        this.f15343C = interfaceC5044e;
        this.f15344D = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4144e1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4144e1 c4144e1 = new C4144e1(this.f15347s, this.f15348t, this.f15349u, this.f15350v, this.f15351w, this.f15352x, this.f15353y, this.f15354z, this.f15341A, this.f15342B, this.f15343C, this.f15344D, interfaceC2717d);
        c4144e1.f15346r = obj;
        return c4144e1;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        Object mo3i;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f15345q;
        int i9 = this.f15348t;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                InterfaceC5044e interfaceC5044e = this.f15343C;
                Integer num = new Integer(i9);
                this.f15345q = 1;
                mo3i = interfaceC5044e.mo3i(num, this);
                if (mo3i == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                mo3i = obj;
            }
            m7903z = (EpisodesResult) mo3i;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            AbstractC10303E.m16440D("Detail batch catalog failed id=", i9, C3057n0.f11008a, m1988a);
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        EpisodesResult episodesResult = (EpisodesResult) m7903z;
        this.f15344D.setValue(Boolean.FALSE);
        C0900B c0900b = C0900B.f3255a;
        Context context = this.f15347s;
        if (episodesResult == null || episodesResult.isEmpty()) {
            Toast.makeText(context, "No source lists these episodes yet.", 1).show();
            return c0900b;
        }
        C3250A c3250a = C3250A.f11730a;
        Media media = this.f15349u;
        C3250A.m5758i(context, this.f15348t, media.getTitle().getPreferred(), media.getCoverImage().getBest(), this.f15350v, this.f15351w, this.f15352x, this.f15353y, episodesResult, this.f15354z, this.f15341A, this.f15342B);
        return c0900b;
    }
}
