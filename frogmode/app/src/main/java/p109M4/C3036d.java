package p109M4;

import android.content.Context;
import android.webkit.WebView;
import com.google.android.gms.internal.cast.AbstractC6581D;
import com.google.android.gms.internal.cast.AbstractC6689e;
import java.util.ArrayList;
import java.util.List;
import org.chromium.net.UrlRequest;
import p008B.C0253r0;
import p009B0.C0283N;
import p009B0.C0305v;
import p015B6.C0377o;
import p041E6.C0900B;
import p041E6.C0907f;
import p085J7.AbstractC1965l;
import p091K4.C2166M4;
import p091K4.C2240R9;
import p091K4.C2461i;
import p100L4.C2880c2;
import p100L4.C2917m;
import p100L4.EnumC2904i2;
import p100L4.EnumC2913l;
import p100L4.EnumC2935s;
import p125O4.C3250A;
import p129P.AbstractC3487a;
import p133P4.AbstractC3524o;
import p133P4.C3531v;
import p133P4.InterfaceC3532w;
import p140Q3.AbstractC3656a;
import p150R4.AbstractC3771E0;
import p150R4.AbstractC3780G1;
import p150R4.EnumC3756A1;
import p159S4.AbstractC4167m0;
import p159S4.C4095N0;
import p159S4.C4119V1;
import p159S4.EnumC4098O0;
import p167T4.C4538M;
import p181V1.AbstractC4881d;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5128c0;
import p188W.C5130d0;
import p188W.C5132e0;
import p188W.C5136g0;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p193W4.AbstractC5343e2;
import p193W4.C5379n2;
import p193W4.EnumC5375m2;
import p195W6.AbstractC5444k;
import p213Y6.AbstractC5779a;
import p219Z4.C5841y;
import p222a.AbstractC5852a;
import p228a5.AbstractC5927D0;
import p228a5.AbstractC5944M;
import p228a5.AbstractC5988i;
import p239b5.AbstractC6419w;
import p248c5.AbstractC6537b;
import p257d5.AbstractC6858D;
import p257d5.C6862H;
import p261e0.C6928a;
import p264e5.AbstractC7027x0;
import p273f5.AbstractC7277l1;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC7979T1;
import p300i5.C7851F6;
import p300i5.C7893J8;
import p304j$.time.LocalDate;
import p320k5.C9132P2;
import p320k5.C9181U7;
import p322k7.C9528m0;
import p342n0.C10257p;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p395t2.AbstractC10980c;
import p396t3.C11122w;
import p442z0.AbstractC12295c;
import p446z4.EnumC12436d;

/* renamed from: M4.d */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3036d implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f10953m;

    /* renamed from: n */
    public final /* synthetic */ Object f10954n;

    /* renamed from: o */
    public final /* synthetic */ Object f10955o;

    /* renamed from: p */
    public final /* synthetic */ Object f10956p;

    public /* synthetic */ C3036d(InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, InterfaceC7738q interfaceC7738q, int i8) {
        this.f10953m = 13;
        this.f10954n = interfaceC5040a;
        this.f10956p = interfaceC5040a2;
        this.f10955o = interfaceC7738q;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C0900B c0900b = C0900B.f3255a;
        Object obj3 = this.f10955o;
        Object obj4 = this.f10956p;
        Object obj5 = this.f10954n;
        switch (this.f10953m) {
            case 0:
                ((Integer) obj2).getClass();
                AbstractC4881d.m8093a((String) obj3, (InterfaceC5040a) obj5, (InterfaceC5040a) obj4, (C5155q) obj, AbstractC5157r.m8587h0(433));
                return c0900b;
            case 1:
                ((Integer) obj2).getClass();
                AbstractC3487a.m6320a((C2461i) obj3, (InterfaceC5042c) obj4, (InterfaceC5040a) obj5, (C5155q) obj, AbstractC5157r.m8587h0(1));
                return c0900b;
            case 2:
                ((Integer) obj2).getClass();
                AbstractC3524o.m6505a((C2166M4) obj3, (InterfaceC5042c) obj4, (InterfaceC5040a) obj5, (C5155q) obj, AbstractC5157r.m8587h0(1));
                return c0900b;
            case 3:
                C10333c c10333c = (C10333c) obj2;
                ((C0305v) obj).m695a();
                long j8 = ((C0283N) obj3).f927I;
                float f8 = (int) (j8 >> 32);
                if (f8 < 1.0f) {
                    f8 = 1.0f;
                }
                float f9 = (int) (j8 & 4294967295L);
                if (f9 < 1.0f) {
                    f9 = 1.0f;
                }
                float f10 = ((C2917m) ((C9528m0) C2880c2.f10350z0.f40064m).getValue()).f10537i != EnumC2913l.f10507q ? -1.0f : 1.0f;
                float f11 = AbstractC3771E0.f13655a;
                C5128c0 c5128c0 = (C5128c0) obj5;
                c5128c0.m8387g(AbstractC3487a.m6300D(((C10333c.m16533f(c10333c.f44133a) / f8) * 100.0f) + c5128c0.m8386f(), 0.0f, 100.0f));
                C5128c0 c5128c02 = (C5128c0) obj4;
                c5128c02.m8387g(AbstractC3487a.m6300D((((C10333c.m16534g(c10333c.f44133a) * f10) / f9) * 100.0f) + c5128c02.m8386f(), 0.0f, 100.0f));
                int m9570M = AbstractC5779a.m9570M(c5128c0.m8386f());
                int m9570M2 = AbstractC5779a.m9570M(c5128c02.m8386f());
                C9528m0 c9528m0 = C2880c2.f10345y0;
                c9528m0.m15773k(null, C2917m.m5214a((C2917m) c9528m0.getValue(), 0, null, 0, 0, false, null, AbstractC3487a.m6301E(m9570M2, 0, 100), AbstractC3487a.m6301E(m9570M, 0, 100), null, null, null, 1855));
                return c0900b;
            case 4:
                ((Integer) obj2).getClass();
                AbstractC3780G1.m6998N((String) obj3, (InterfaceC7738q) obj5, (C6928a) obj4, (C5155q) obj, AbstractC5157r.m8587h0(385));
                return c0900b;
            case 5:
                ((Integer) obj2).getClass();
                AbstractC4167m0.m7367x((C4119V1) obj3, (InterfaceC5040a) obj5, (InterfaceC5040a) obj4, (C5155q) obj, AbstractC5157r.m8587h0(9));
                return c0900b;
            case 6:
                ((Integer) obj2).getClass();
                AbstractC4167m0.m7359p((ArrayList) obj3, (EnumC4098O0) obj5, (InterfaceC5042c) obj4, (C5155q) obj, AbstractC5157r.m8587h0(1));
                return c0900b;
            case 7:
                C4095N0 c4095n0 = (C4095N0) obj;
                EnumC3756A1 enumC3756A1 = (EnumC3756A1) obj2;
                AbstractC5444k.m9028h(c4095n0, "target");
                AbstractC5444k.m9028h(enumC3756A1, "action");
                int ordinal = enumC3756A1.ordinal();
                if (ordinal != 0) {
                    if (ordinal == 1 || ordinal == 2) {
                        ((InterfaceC5042c) obj3).mo350c(c4095n0.f15014a);
                    } else if (ordinal == 3) {
                        ((InterfaceC5122Z) obj5).setValue(c4095n0);
                    } else {
                        if (ordinal != 4) {
                            throw new C0907f();
                        }
                        ((InterfaceC5122Z) obj4).setValue(c4095n0);
                    }
                }
                return c0900b;
            case 8:
                ((Integer) obj2).getClass();
                AbstractC3656a.m6798e((List) obj3, (List) obj5, (InterfaceC5042c) obj4, (C5155q) obj, AbstractC5157r.m8587h0(385));
                return c0900b;
            case 9:
                ((Integer) obj2).getClass();
                AbstractC5343e2.m8823h((C5379n2) obj4, (String) obj3, (InterfaceC5040a) obj5, (C5155q) obj, AbstractC5157r.m8587h0(1));
                return c0900b;
            case 10:
                ((Integer) obj2).getClass();
                AbstractC5343e2.m8817b((EnumC5375m2) obj3, (C0377o) obj5, (InterfaceC5042c) obj4, (C5155q) obj, AbstractC5157r.m8587h0(385));
                return c0900b;
            case 11:
                ((Integer) obj2).getClass();
                AbstractC1965l.m4108b((C5841y) obj5, (String) obj3, (InterfaceC5042c) obj4, (C5155q) obj, AbstractC5157r.m8587h0(385));
                return c0900b;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                ((Integer) obj2).getClass();
                AbstractC5988i.m9865i((String) obj3, (String) obj5, (List) obj4, (C5155q) obj, AbstractC5157r.m8587h0(55));
                return c0900b;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                ((Integer) obj2).getClass();
                AbstractC5944M.m9840a((InterfaceC5040a) obj5, (InterfaceC5040a) obj4, (InterfaceC7738q) obj3, (C5155q) obj, AbstractC5157r.m8587h0(1));
                return c0900b;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                ((Integer) obj2).getClass();
                AbstractC5927D0.m9816f((InterfaceC3532w) obj3, (InterfaceC5040a) obj5, (InterfaceC7738q) obj4, (C5155q) obj, AbstractC5157r.m8587h0(49));
                return c0900b;
            case AbstractC12295c.f51960e /* 15 */:
                ((Integer) obj2).getClass();
                AbstractC5927D0.m9819i((InterfaceC5042c) obj3, (InterfaceC5040a) obj5, (InterfaceC7738q) obj4, (C5155q) obj, AbstractC5157r.m8587h0(55));
                return c0900b;
            case 16:
                ((Integer) obj2).getClass();
                AbstractC5852a.m9676o((EnumC12436d) obj3, (ArrayList) obj5, (InterfaceC7738q) obj4, (C5155q) obj, AbstractC5157r.m8587h0(385));
                return c0900b;
            case 17:
                ((Integer) obj2).getClass();
                AbstractC6419w.m10969b((C10257p) obj3, (InterfaceC5042c) obj4, (InterfaceC5040a) obj5, (C5155q) obj, AbstractC5157r.m8587h0(391));
                return c0900b;
            case 18:
                ((Integer) obj2).getClass();
                AbstractC6858D.m12170c((LocalDate) obj3, (LocalDate) obj5, (InterfaceC5042c) obj4, (C5155q) obj, AbstractC5157r.m8587h0(1));
                return c0900b;
            case 19:
                ((Integer) obj2).getClass();
                AbstractC6858D.m12174g((InterfaceC5042c) obj3, (C7735n) obj5, (C6862H) obj4, (C5155q) obj, AbstractC5157r.m8587h0(1));
                return c0900b;
            case 20:
                ((Integer) obj2).getClass();
                AbstractC7027x0.m12293d((String) obj3, (String) obj5, (C6928a) obj4, (C5155q) obj, AbstractC5157r.m8587h0(391));
                return c0900b;
            case 21:
                ((Integer) obj2).getClass();
                AbstractC7277l1.m12582j((C4538M) obj3, (C0253r0) obj5, (InterfaceC5042c) obj4, (C5155q) obj, AbstractC5157r.m8587h0(1));
                return c0900b;
            case 22:
                ((Integer) obj2).getClass();
                AbstractC6581D.m11785j((EnumC2904i2) obj3, (InterfaceC5042c) obj5, (C7735n) obj4, (C5155q) obj, AbstractC5157r.m8587h0(7));
                return c0900b;
            case 23:
                Long l8 = (Long) obj;
                long longValue = l8.longValue();
                String str = (String) obj2;
                AbstractC5444k.m9028h(str, "trigger");
                InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) obj3;
                if (((WebView) interfaceC5122Z.getValue()) == null) {
                    C3057n0 c3057n0 = C3057n0.f11008a;
                    StringBuilder sb = new StringBuilder("EmbedWebView skip seek rejected trigger=");
                    sb.append(str);
                    sb.append(" targetMs=");
                    sb.append(longValue);
                    AbstractC10303E.m16442F(sb, " webView=none", c3057n0);
                } else {
                    ((InterfaceC5122Z) obj5).setValue(l8);
                    C3057n0.f11008a.m5415e("EmbedWebView skip seek requested trigger=" + str + " positionMs=" + ((C5132e0) obj4).m8391f() + " targetMs=" + longValue);
                    AbstractC7979T1.m13619H((WebView) interfaceC5122Z.getValue(), l8);
                }
                return c0900b;
            case 24:
                Long l9 = (Long) obj;
                long longValue2 = l9.longValue();
                String str2 = (String) obj2;
                AbstractC5444k.m9028h(str2, "reason");
                ((InterfaceC5122Z) obj3).setValue(l9);
                ((C5132e0) obj5).m8392g(longValue2);
                C5130d0 c5130d0 = (C5130d0) obj4;
                AbstractC10980c.m17936r(c5130d0, 1);
                C3057n0.f11008a.m5415e("EmbedWebView TV seek queued " + str2 + " targetMs=" + longValue2 + " request=" + c5130d0.m8389f());
                return c0900b;
            case 25:
                ((Integer) obj2).getClass();
                AbstractC6537b.m11508m((C2240R9) obj3, (InterfaceC5040a) obj5, (InterfaceC7738q) obj4, (C5155q) obj, AbstractC5157r.m8587h0(1));
                return c0900b;
            case 26:
                Long l10 = (Long) obj;
                long longValue3 = l10.longValue();
                String str3 = (String) obj2;
                AbstractC5444k.m9028h(str3, "reason");
                ((C5136g0) obj3).setValue(l10);
                ((C5132e0) obj5).m8392g(longValue3);
                C5130d0 c5130d02 = (C5130d0) obj4;
                AbstractC5147m.m8423B(c5130d02, 1);
                C3057n0.f11008a.m5415e("PlayerSurface TV seek queued " + str3 + " targetMs=" + longValue3 + " request=" + c5130d02.m8389f());
                return c0900b;
            case 27:
                Long l11 = (Long) obj;
                long longValue4 = l11.longValue();
                String str4 = (String) obj2;
                AbstractC5444k.m9028h(str4, "trigger");
                C11122w c11122w = (C11122w) ((C5136g0) obj3).getValue();
                if (c11122w == null) {
                    C3057n0 c3057n02 = C3057n0.f11008a;
                    StringBuilder sb2 = new StringBuilder("PlayerSurface skip seek rejected trigger=");
                    sb2.append(str4);
                    sb2.append(" targetMs=");
                    sb2.append(longValue4);
                    AbstractC10303E.m16442F(sb2, " controller=none", c3057n02);
                } else {
                    ((C5136g0) obj5).setValue(l11);
                    C3057n0.f11008a.m5415e("PlayerSurface skip seek requested trigger=" + str4 + " positionMs=" + ((C5132e0) obj4).m8391f() + " targetMs=" + longValue4);
                    c11122w.mo5720l(longValue4);
                }
                return c0900b;
            case 28:
                List list = (List) obj;
                EnumC2935s enumC2935s = (EnumC2935s) obj2;
                AbstractC5444k.m9028h(list, "episodes");
                AbstractC5444k.m9028h(enumC2935s, "quality");
                C3250A c3250a = C3250A.f11730a;
                C7851F6 c7851f6 = (C7851F6) ((C3531v) obj5).f12820a;
                C3250A.m5758i((Context) obj3, c7851f6.f32269g, c7851f6.f32274l, c7851f6.f32275m, c7851f6.f32266d, c7851f6.f32265c, c7851f6.f32267e, list, ((C7893J8) obj4).f32610n0, enumC2935s, false, false);
                return c0900b;
            default:
                ((Integer) obj2).getClass();
                AbstractC6689e.m11970n((C9181U7) obj3, (C9132P2) obj5, (List) obj4, (C5155q) obj, AbstractC5157r.m8587h0(1));
                return c0900b;
        }
    }

    public /* synthetic */ C3036d(C5379n2 c5379n2, String str, InterfaceC5040a interfaceC5040a, int i8) {
        this.f10953m = 9;
        this.f10956p = c5379n2;
        this.f10955o = str;
        this.f10954n = interfaceC5040a;
    }

    public /* synthetic */ C3036d(C5841y c5841y, String str, InterfaceC5042c interfaceC5042c, int i8) {
        this.f10953m = 11;
        this.f10954n = c5841y;
        this.f10955o = str;
        this.f10956p = interfaceC5042c;
    }

    public /* synthetic */ C3036d(Object obj, InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a, int i8, int i9) {
        this.f10953m = i9;
        this.f10955o = obj;
        this.f10956p = interfaceC5042c;
        this.f10954n = interfaceC5040a;
    }

    public /* synthetic */ C3036d(Object obj, Object obj2, Object obj3, int i8) {
        this.f10953m = i8;
        this.f10955o = obj;
        this.f10954n = obj2;
        this.f10956p = obj3;
    }

    public /* synthetic */ C3036d(Object obj, Object obj2, Object obj3, int i8, int i9) {
        this.f10953m = i9;
        this.f10955o = obj;
        this.f10954n = obj2;
        this.f10956p = obj3;
    }
}
