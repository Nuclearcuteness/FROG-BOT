package p300i5;

import android.content.Context;
import com.anilili.data.model.StreamItem;
import com.anilili.data.model.SubtitleItem;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.CancellationException;
import p005A4.AbstractC0165m;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p100L4.C2880c2;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p125O4.AbstractC3362b3;
import p125O4.C3281H2;
import p125O4.C3357a3;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.C7636F0;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7692l0;
import p322k7.C9528m0;

/* renamed from: i5.d5 */
/* loaded from: classes3.dex */
public final class C8076d5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5122Z f34132A;

    /* renamed from: q */
    public C3281H2 f34133q;

    /* renamed from: r */
    public int f34134r;

    /* renamed from: s */
    public /* synthetic */ Object f34135s;

    /* renamed from: t */
    public final /* synthetic */ C3281H2 f34136t;

    /* renamed from: u */
    public final /* synthetic */ String f34137u;

    /* renamed from: v */
    public final /* synthetic */ boolean f34138v;

    /* renamed from: w */
    public final /* synthetic */ Context f34139w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f34140x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f34141y;

    /* renamed from: z */
    public final /* synthetic */ C5136g0 f34142z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8076d5(C3281H2 c3281h2, String str, boolean z8, Context context, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, C5136g0 c5136g0, InterfaceC5122Z interfaceC5122Z3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f34136t = c3281h2;
        this.f34137u = str;
        this.f34138v = z8;
        this.f34139w = context;
        this.f34140x = interfaceC5122Z;
        this.f34141y = interfaceC5122Z2;
        this.f34142z = c5136g0;
        this.f34132A = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8076d5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5136g0 c5136g0 = this.f34142z;
        InterfaceC5122Z interfaceC5122Z = this.f34132A;
        C8076d5 c8076d5 = new C8076d5(this.f34136t, this.f34137u, this.f34138v, this.f34139w, this.f34140x, this.f34141y, c5136g0, interfaceC5122Z, interfaceC2717d);
        c8076d5.f34135s = obj;
        return c8076d5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x005e, code lost:
    
        if (p100L4.C2880c2.m5164g(r13) == r1) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0105  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC7631D interfaceC7631D;
        C3281H2 c3281h2;
        InterfaceC7692l0 interfaceC7692l0;
        Exception e3;
        Object m13216H;
        SubtitleItem subtitleItem;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f34134r;
        InterfaceC5122Z interfaceC5122Z = this.f34141y;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z2 = this.f34140x;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                interfaceC7631D = (InterfaceC7631D) this.f34135s;
                c3281h2 = this.f34136t;
                if (c3281h2 != null) {
                    List list = AbstractC8276x5.f35673a;
                    if (((Boolean) interfaceC5122Z2.getValue()).booleanValue()) {
                        C2880c2 c2880c2 = C2880c2.f10210a;
                        this.f34135s = interfaceC7631D;
                        this.f34133q = c3281h2;
                        this.f34134r = 1;
                    }
                }
                return c0900b;
            }
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC7692l0 = (InterfaceC7692l0) this.f34135s;
                try {
                    AbstractC4759u.m7881Y(obj);
                    subtitleItem = (SubtitleItem) obj;
                } catch (Exception e8) {
                    e3 = e8;
                    C3057n0 c3057n0 = C3057n0.f11008a;
                    String simpleName = e3.getClass().getSimpleName();
                    String message = e3.getMessage();
                    AbstractC0165m.m381D("PlayerSurface signs merge failed ", simpleName, ": ", message == null ? AbstractC7049p.m12332D1(120, message) : null, c3057n0);
                    subtitleItem = null;
                    interfaceC7692l0.mo13203c(null);
                    if (subtitleItem != null) {
                    }
                    List list2 = AbstractC8276x5.f35673a;
                    interfaceC5122Z2.setValue(Boolean.FALSE);
                    return c0900b;
                }
                interfaceC7692l0.mo13203c(null);
                if (subtitleItem != null) {
                    List list3 = AbstractC8276x5.f35673a;
                    if (((String) interfaceC5122Z.getValue()) == null) {
                        InterfaceC5122Z interfaceC5122Z3 = this.f34132A;
                        ArrayList m2318d1 = AbstractC1147p.m2318d1((List) interfaceC5122Z3.getValue(), subtitleItem);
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
                        interfaceC5122Z3.setValue(arrayList);
                        interfaceC5122Z.setValue(subtitleItem.getUrl());
                        AbstractC0165m.m381D("PlayerSurface signs merged by default label=", AbstractC7049p.m12332D1(80, subtitleItem.getLabel()), " mime=", subtitleItem.getMimeType(), C3057n0.f11008a);
                    }
                }
                List list22 = AbstractC8276x5.f35673a;
                interfaceC5122Z2.setValue(Boolean.FALSE);
                return c0900b;
            }
            c3281h2 = this.f34133q;
            interfaceC7631D = (InterfaceC7631D) this.f34135s;
            AbstractC4759u.m7881Y(obj);
            if (((Boolean) ((C9528m0) C2880c2.f10265j0.f40064m).getValue()).booleanValue()) {
                List list4 = AbstractC8276x5.f35673a;
                if (((String) interfaceC5122Z.getValue()) == null) {
                    if (AbstractC8276x5.m13836i0(this.f34137u, ((Boolean) ((C9528m0) C2880c2.f10277l0.f40064m).getValue()).booleanValue(), ((Boolean) ((C9528m0) C2880c2.f10253h0.f40064m).getValue()).booleanValue(), this.f34138v)) {
                        C7636F0 m13243x = AbstractC7635F.m13243x(interfaceC7631D, null, null, new C8066c5(interfaceC5122Z2, null), 3);
                        try {
                            Context context = this.f34139w;
                            StreamItem streamItem = (StreamItem) this.f34142z.getValue();
                            C3281H2 c3281h22 = new C3281H2(AbstractC8276x5.m13818Z(c3281h2.f11822a, streamItem), AbstractC8276x5.m13818Z(c3281h2.f11823b, streamItem));
                            this.f34135s = m13243x;
                            this.f34133q = null;
                            this.f34134r = 2;
                            List list5 = AbstractC3362b3.f12114a;
                            m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C3357a3(context, c3281h22, null), this);
                        } catch (Exception e9) {
                            interfaceC7692l0 = m13243x;
                            e3 = e9;
                            C3057n0 c3057n02 = C3057n0.f11008a;
                            String simpleName2 = e3.getClass().getSimpleName();
                            String message2 = e3.getMessage();
                            AbstractC0165m.m381D("PlayerSurface signs merge failed ", simpleName2, ": ", message2 == null ? AbstractC7049p.m12332D1(120, message2) : null, c3057n02);
                            subtitleItem = null;
                            interfaceC7692l0.mo13203c(null);
                            if (subtitleItem != null) {
                            }
                            List list222 = AbstractC8276x5.f35673a;
                            interfaceC5122Z2.setValue(Boolean.FALSE);
                            return c0900b;
                        }
                        if (m13216H != enumC2975a) {
                            interfaceC7692l0 = m13243x;
                            obj = m13216H;
                            subtitleItem = (SubtitleItem) obj;
                            interfaceC7692l0.mo13203c(null);
                            if (subtitleItem != null) {
                            }
                            List list2222 = AbstractC8276x5.f35673a;
                            interfaceC5122Z2.setValue(Boolean.FALSE);
                            return c0900b;
                        }
                        return enumC2975a;
                    }
                }
            }
            List list6 = AbstractC8276x5.f35673a;
            interfaceC5122Z2.setValue(Boolean.FALSE);
            return c0900b;
        } catch (CancellationException e10) {
            throw e10;
        }
    }
}
