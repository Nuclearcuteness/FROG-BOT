package p300i5;

import android.content.Context;
import androidx.lifecycle.AbstractC6195S;
import com.anilili.data.model.Category;
import com.anilili.data.model.SourceVariant;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p100L4.C2880c2;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p133P4.C3531v;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7055v;
import p293h7.AbstractC7635F;
import p293h7.C7636F0;
import p293h7.InterfaceC7631D;
import p320k5.C9285f7;
import p320k5.EnumC9062H4;
import p322k7.C9528m0;
import p349o.AbstractC10303E;
import p395t2.AbstractC10980c;

/* renamed from: i5.M7 */
/* loaded from: classes3.dex */
public final class C7922M7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ Long f32897A;

    /* renamed from: B */
    public final /* synthetic */ InterfaceC5122Z f32898B;

    /* renamed from: q */
    public int f32899q;

    /* renamed from: r */
    public final /* synthetic */ EnumC9062H4 f32900r;

    /* renamed from: s */
    public final /* synthetic */ boolean f32901s;

    /* renamed from: t */
    public final /* synthetic */ int f32902t;

    /* renamed from: u */
    public final /* synthetic */ String f32903u;

    /* renamed from: v */
    public final /* synthetic */ String f32904v;

    /* renamed from: w */
    public final /* synthetic */ String f32905w;

    /* renamed from: x */
    public final /* synthetic */ C7893J8 f32906x;

    /* renamed from: y */
    public final /* synthetic */ Context f32907y;

    /* renamed from: z */
    public final /* synthetic */ boolean f32908z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7922M7(EnumC9062H4 enumC9062H4, boolean z8, int i8, String str, String str2, String str3, C7893J8 c7893j8, Context context, boolean z9, Long l8, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f32900r = enumC9062H4;
        this.f32901s = z8;
        this.f32902t = i8;
        this.f32903u = str;
        this.f32904v = str2;
        this.f32905w = str3;
        this.f32906x = c7893j8;
        this.f32907y = context;
        this.f32908z = z9;
        this.f32897A = l8;
        this.f32898B = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7922M7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7922M7(this.f32900r, this.f32901s, this.f32902t, this.f32903u, this.f32904v, this.f32905w, this.f32906x, this.f32907y, this.f32908z, this.f32897A, this.f32898B, interfaceC2717d);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01b0  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C0911j c0911j;
        C7636F0 c7636f0;
        C7636F0 c7636f02;
        C7636F0 c7636f03;
        C7636F0 c7636f04;
        C7636F0 c7636f05;
        C7636F0 c7636f06;
        C7636F0 c7636f07;
        C7636F0 c7636f08;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f32899q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C2880c2 c2880c2 = C2880c2.f10210a;
            this.f32899q = 1;
            if (C2880c2.m5164g(this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        EnumC9062H4 enumC9062H4 = this.f32900r;
        boolean z8 = enumC9062H4 == null && ((Boolean) ((C9528m0) C2880c2.f10264j.f40064m).getValue()).booleanValue() && !this.f32901s;
        Boolean valueOf = Boolean.valueOf(z8);
        float f8 = AbstractC7985T7.f33415a;
        this.f32898B.setValue(valueOf);
        C3057n0 c3057n0 = C3057n0.f11008a;
        StringBuilder sb = new StringBuilder("WatchScreen composed id=");
        sb.append(this.f32902t);
        sb.append(" provider=");
        String str = this.f32903u;
        sb.append(str);
        sb.append(" category=");
        String str2 = this.f32904v;
        sb.append(str2);
        sb.append(" episode=");
        String str3 = this.f32905w;
        AbstractC10303E.m16442F(sb, str3, c3057n0);
        C7893J8 c7893j8 = this.f32906x;
        c7893j8.getClass();
        Context context = this.f32907y;
        AbstractC5444k.m9028h(context, "context");
        c7893j8.f32603k = enumC9062H4;
        c7893j8.f32605l = enumC9062H4 != null ? C9285f7.f39141n.m15102b(context) : null;
        AbstractC5444k.m9028h(str, "providerName");
        AbstractC5444k.m9028h(str3, "episodeNumber");
        EnumC9062H4 enumC9062H42 = c7893j8.f32603k;
        StringBuilder sb2 = new StringBuilder();
        int i9 = this.f32902t;
        AbstractC5147m.m8425D(sb2, i9, "/", str, "/");
        AbstractC0203L.m525z(sb2, str2, "/", str3, "/external=");
        sb2.append(z8);
        sb2.append("/startMs=");
        Long l8 = this.f32897A;
        sb2.append(l8);
        sb2.append("/frog=");
        sb2.append(enumC9062H42);
        String sb3 = sb2.toString();
        if (AbstractC5444k.m9023c(sb3, c7893j8.f32615q) && (c7893j8.f32587c.getValue() instanceof C3531v)) {
            AbstractC10980c.m17938t("Watch start ignored duplicate key=", sb3, c3057n0);
        } else {
            AbstractC10980c.m17938t("Watch start key=", sb3, c3057n0);
            c7893j8.f32615q = sb3;
            c7893j8.f32595g = i9;
            c7893j8.f32597h = Category.Companion.from(str2);
            c7893j8.f32599i = SourceVariant.Companion.fromRoute(str2);
            c7893j8.f32601j = z8;
            c7893j8.f32565H = this.f32908z;
            if (l8 != null) {
                if (l8.longValue() <= 0) {
                    l8 = null;
                }
                if (l8 != null) {
                    long longValue = l8.longValue();
                    Double m12381w0 = AbstractC7055v.m12381w0(str3);
                    if (m12381w0 != null) {
                        c0911j = new C0911j(Double.valueOf(m12381w0.doubleValue()), Long.valueOf(longValue));
                        c7893j8.f32566I = c0911j;
                        c7893j8.f32611o = str;
                        c7636f0 = c7893j8.f32568K;
                        if (c7636f0 != null) {
                            c7636f0.mo13203c(null);
                        }
                        c7893j8.f32567J = null;
                        c7893j8.f32569L = false;
                        c7893j8.f32628y = null;
                        c7893j8.f32617r = "Anime";
                        c7893j8.f32619s = null;
                        c7893j8.f32621t = null;
                        c7893j8.f32623u = null;
                        c7893j8.f32625v = null;
                        c7893j8.f32626w = null;
                        c7893j8.f32627x = null;
                        c7893j8.f32558A.clear();
                        c7893j8.f32559B.clear();
                        c7893j8.f32572O.clear();
                        c7893j8.f32573P.clear();
                        c7893j8.f32574Q.clear();
                        c7893j8.f32575R.clear();
                        c7893j8.f32576S.clear();
                        c7893j8.f32564G.clear();
                        c7893j8.f32606l0 = false;
                        c7893j8.f32608m0 = false;
                        c7893j8.f32580W = C1157z.f3959m;
                        c7636f02 = c7893j8.f32581X;
                        if (c7636f02 != null) {
                            c7636f02.mo13203c(null);
                        }
                        c7636f03 = c7893j8.f32582Y;
                        if (c7636f03 != null) {
                            c7636f03.mo13203c(null);
                        }
                        c7636f04 = c7893j8.f32583Z;
                        if (c7636f04 != null) {
                            c7636f04.mo13203c(null);
                        }
                        c7636f05 = c7893j8.f32584a0;
                        if (c7636f05 != null) {
                            c7636f05.mo13203c(null);
                        }
                        c7636f06 = c7893j8.f32586b0;
                        if (c7636f06 != null) {
                            c7636f06.mo13203c(null);
                        }
                        c7636f07 = c7893j8.f32588c0;
                        if (c7636f07 != null) {
                            c7636f07.mo13203c(null);
                        }
                        c7893j8.f32590d0 = false;
                        c7893j8.f32592e0 = false;
                        c7636f08 = c7893j8.f32594f0;
                        if (c7636f08 != null) {
                            c7636f08.mo13203c(null);
                        }
                        c7893j8.f32596g0 = false;
                        c7893j8.f32582Y = AbstractC7635F.m13243x(AbstractC6195S.m10581j(c7893j8), null, null, new C7813B8(i9, null, c7893j8), 3);
                        c7893j8.f32581X = AbstractC7635F.m13243x(AbstractC6195S.m10581j(c7893j8), null, null, new C7883I8(c7893j8, str, i9, str3, sb3, null), 3);
                    }
                }
            }
            c0911j = null;
            c7893j8.f32566I = c0911j;
            c7893j8.f32611o = str;
            c7636f0 = c7893j8.f32568K;
            if (c7636f0 != null) {
            }
            c7893j8.f32567J = null;
            c7893j8.f32569L = false;
            c7893j8.f32628y = null;
            c7893j8.f32617r = "Anime";
            c7893j8.f32619s = null;
            c7893j8.f32621t = null;
            c7893j8.f32623u = null;
            c7893j8.f32625v = null;
            c7893j8.f32626w = null;
            c7893j8.f32627x = null;
            c7893j8.f32558A.clear();
            c7893j8.f32559B.clear();
            c7893j8.f32572O.clear();
            c7893j8.f32573P.clear();
            c7893j8.f32574Q.clear();
            c7893j8.f32575R.clear();
            c7893j8.f32576S.clear();
            c7893j8.f32564G.clear();
            c7893j8.f32606l0 = false;
            c7893j8.f32608m0 = false;
            c7893j8.f32580W = C1157z.f3959m;
            c7636f02 = c7893j8.f32581X;
            if (c7636f02 != null) {
            }
            c7636f03 = c7893j8.f32582Y;
            if (c7636f03 != null) {
            }
            c7636f04 = c7893j8.f32583Z;
            if (c7636f04 != null) {
            }
            c7636f05 = c7893j8.f32584a0;
            if (c7636f05 != null) {
            }
            c7636f06 = c7893j8.f32586b0;
            if (c7636f06 != null) {
            }
            c7636f07 = c7893j8.f32588c0;
            if (c7636f07 != null) {
            }
            c7893j8.f32590d0 = false;
            c7893j8.f32592e0 = false;
            c7636f08 = c7893j8.f32594f0;
            if (c7636f08 != null) {
            }
            c7893j8.f32596g0 = false;
            c7893j8.f32582Y = AbstractC7635F.m13243x(AbstractC6195S.m10581j(c7893j8), null, null, new C7813B8(i9, null, c7893j8), 3);
            c7893j8.f32581X = AbstractC7635F.m13243x(AbstractC6195S.m10581j(c7893j8), null, null, new C7883I8(c7893j8, str, i9, str3, sb3, null), 3);
        }
        return C0900B.f3255a;
    }
}
