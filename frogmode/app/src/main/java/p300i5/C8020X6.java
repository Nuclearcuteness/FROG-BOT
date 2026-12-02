package p300i5;

import android.content.Context;
import com.anilili.data.model.StreamItem;
import com.anilili.playback.PlaybackService;
import p019C1.C0431a;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p100L4.C2880c2;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p125O4.AbstractC3265D2;
import p125O4.C3440r1;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;

/* renamed from: i5.X6 */
/* loaded from: classes3.dex */
public final class C8020X6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ Context f33644q;

    /* renamed from: r */
    public final /* synthetic */ StreamItem f33645r;

    /* renamed from: s */
    public final /* synthetic */ C7851F6 f33646s;

    /* renamed from: t */
    public final /* synthetic */ boolean f33647t;

    /* renamed from: u */
    public final /* synthetic */ C3440r1 f33648u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5040a f33649v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5040a f33650w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8020X6(Context context, StreamItem streamItem, C7851F6 c7851f6, boolean z8, C3440r1 c3440r1, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f33644q = context;
        this.f33645r = streamItem;
        this.f33646s = c7851f6;
        this.f33647t = z8;
        this.f33648u = c3440r1;
        this.f33649v = interfaceC5040a;
        this.f33650w = interfaceC5040a2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C8020X6 c8020x6 = (C8020X6) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c8020x6.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8020X6(this.f33644q, this.f33645r, this.f33646s, this.f33647t, this.f33648u, this.f33649v, this.f33650w, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        String str;
        String m8443n;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C0431a c0431a = PlaybackService.f26556M;
        AbstractC4759u.m7879W();
        C7851F6 c7851f6 = this.f33646s;
        boolean z8 = this.f33647t;
        String str2 = c7851f6.f32274l;
        if (z8) {
            m8443n = str2;
        } else {
            String displayNumber = c7851f6.m13462g().getDisplayNumber();
            String title = c7851f6.m13462g().getTitle();
            if (title == null || (str = ": ".concat(title)) == null) {
                str = "";
            }
            m8443n = AbstractC5147m.m8443n("Episode ", displayNumber, str);
        }
        (AbstractC3265D2.m5776G(this.f33644q, AbstractC3265D2.m5831w(this.f33645r, str2, m8443n, c7851f6.f32280r, c7851f6.f32270h.getSubtitles()), (String) ((C9528m0) C2880c2.f10276l.f40064m).getValue(), this.f33648u) ? this.f33649v : this.f33650w).mo15a();
        return C0900B.f3255a;
    }
}
