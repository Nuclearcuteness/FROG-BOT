package p300i5;

import android.content.Context;
import android.widget.Toast;
import com.anilili.data.model.StreamItem;
import com.anilili.data.model.SubtitleItem;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.CancellationException;
import p005A4.AbstractC0165m;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p117N4.EnumC3170a;
import p125O4.AbstractC3362b3;
import p125O4.C3281H2;
import p125O4.C3357a3;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p349o.AbstractC10303E;

/* renamed from: i5.M4 */
/* loaded from: classes3.dex */
public final class C7919M4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f32864q;

    /* renamed from: r */
    public /* synthetic */ Object f32865r;

    /* renamed from: s */
    public final /* synthetic */ Context f32866s;

    /* renamed from: t */
    public final /* synthetic */ C3281H2 f32867t;

    /* renamed from: u */
    public final /* synthetic */ C5136g0 f32868u;

    /* renamed from: v */
    public final /* synthetic */ String f32869v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f32870w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f32871x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f32872y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7919M4(Context context, C3281H2 c3281h2, C5136g0 c5136g0, String str, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f32866s = context;
        this.f32867t = c3281h2;
        this.f32868u = c5136g0;
        this.f32869v = str;
        this.f32870w = interfaceC5122Z;
        this.f32871x = interfaceC5122Z2;
        this.f32872y = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7919M4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        InterfaceC5122Z interfaceC5122Z = this.f32871x;
        C7919M4 c7919m4 = new C7919M4(this.f32866s, this.f32867t, this.f32868u, this.f32869v, this.f32870w, interfaceC5122Z, this.f32872y, interfaceC2717d);
        c7919m4.f32865r = obj;
        return c7919m4;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        Object m13216H;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f32864q;
        Context context = this.f32866s;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C3281H2 c3281h2 = this.f32867t;
                C5136g0 c5136g0 = this.f32868u;
                List list = AbstractC8276x5.f35673a;
                StreamItem streamItem = (StreamItem) c5136g0.getValue();
                C3281H2 c3281h22 = new C3281H2(AbstractC8276x5.m13818Z(c3281h2.f11822a, streamItem), AbstractC8276x5.m13818Z(c3281h2.f11823b, streamItem));
                this.f32864q = 1;
                List list2 = AbstractC3362b3.f12114a;
                m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C3357a3(context, c3281h22, null), this);
                if (m13216H == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                m13216H = obj;
            }
            m7903z = (SubtitleItem) m13216H;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (!(m7903z instanceof C0913l)) {
            SubtitleItem subtitleItem = (SubtitleItem) m7903z;
            List list3 = AbstractC8276x5.f35673a;
            InterfaceC5122Z interfaceC5122Z = this.f32870w;
            ArrayList m2318d1 = AbstractC1147p.m2318d1((List) interfaceC5122Z.getValue(), subtitleItem);
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            int size = m2318d1.size();
            int i9 = 0;
            while (i9 < size) {
                Object obj2 = m2318d1.get(i9);
                i9++;
                if (hashSet.add(((SubtitleItem) obj2).getUrl())) {
                    arrayList.add(obj2);
                }
            }
            interfaceC5122Z.setValue(arrayList);
            this.f32871x.setValue(subtitleItem.getUrl());
            AbstractC8276x5.m13832g0(this.f32869v, true);
            AbstractC0165m.m381D("PlayerSurface signs merged label=", AbstractC7049p.m12332D1(80, subtitleItem.getLabel()), " mime=", subtitleItem.getMimeType(), C3057n0.f11008a);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            if (m1988a instanceof CancellationException) {
                throw m1988a;
            }
            Toast.makeText(context, AbstractC3656a.m6791P(EnumC3170a.f11402W, new Object[0], null, m1988a, AbstractC10303E.m16471y("stage", "signs_merge"), 2).m5556e(null), 1).show();
        }
        List list4 = AbstractC8276x5.f35673a;
        this.f32872y.setValue(Boolean.FALSE);
        return C0900B.f3255a;
    }
}
