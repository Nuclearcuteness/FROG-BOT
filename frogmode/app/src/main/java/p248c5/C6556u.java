package p248c5;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.anilili.data.model.Media;
import com.anilili.data.model.StreamItem;
import com.anilili.data.model.SubtitleItem;
import java.util.Iterator;
import java.util.List;
import p009B0.C0283N;
import p018C0.C0430d;
import p041E6.C0900B;
import p041E6.C0914m;
import p050F6.AbstractC1147p;
import p085J7.AbstractC1965l;
import p091K4.C2591r3;
import p109M4.C3057n0;
import p117N4.EnumC3170a;
import p129P.AbstractC3487a;
import p141Q4.C3679c;
import p172U1.C4711s;
import p172U1.C4720w0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.C5130d0;
import p188W.C5132e0;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p193W4.C5399s2;
import p195W6.AbstractC5444k;
import p241b7.C6433e;
import p244c1.AbstractC6463r;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p300i5.AbstractC8276x5;
import p300i5.C7809B4;
import p300i5.C8001V5;
import p301i6.AbstractC8318Q;
import p320k5.C9181U7;
import p320k5.C9193W1;
import p320k5.C9462y6;
import p322k7.C9528m0;
import p329l5.AbstractC9761T2;
import p329l5.C9681K2;
import p329l5.C9708N2;
import p329l5.C9717O2;
import p329l5.C9724P0;
import p340m7.C10207e;
import p396t3.C11122w;
import p407v.C11363c;
import p446z4.C12414J;
import p446z4.C12428Y;
import p446z4.C12429Z;
import p449z7.C12505z;

/* renamed from: c5.u */
/* loaded from: classes3.dex */
public final /* synthetic */ class C6556u implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f26493m;

    /* renamed from: n */
    public final /* synthetic */ Object f26494n;

    /* renamed from: o */
    public final /* synthetic */ Object f26495o;

    /* renamed from: p */
    public final /* synthetic */ Object f26496p;

    /* renamed from: q */
    public final /* synthetic */ Object f26497q;

    /* renamed from: r */
    public final /* synthetic */ Object f26498r;

    /* renamed from: s */
    public final /* synthetic */ Object f26499s;

    public /* synthetic */ C6556u(int i8, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, Context context, Object obj, C10207e c10207e) {
        this.f26493m = i8;
        this.f26494n = context;
        this.f26496p = obj;
        this.f26497q = interfaceC5122Z;
        this.f26495o = c10207e;
        this.f26498r = interfaceC5122Z2;
        this.f26499s = interfaceC5122Z3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x028f, code lost:
    
        if ((r0 instanceof p041E6.C0913l) == false) goto L101;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01dd A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019f  */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.Object] */
    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo15a() {
        Object m7903z;
        String str;
        SubtitleItem subtitleItem;
        SubtitleItem subtitleItem2;
        SubtitleItem subtitleItem3;
        InterfaceC5122Z interfaceC5122Z;
        Object obj;
        Object obj2;
        Object obj3;
        C0900B c0900b = C0900B.f3255a;
        Object obj4 = this.f26498r;
        Object obj5 = this.f26499s;
        Object obj6 = this.f26495o;
        Object obj7 = this.f26494n;
        Object obj8 = this.f26497q;
        Object obj9 = this.f26496p;
        switch (this.f26493m) {
            case 0:
                AbstractC7635F.m13243x((C10207e) obj6, null, null, new C6557v((C6535S) obj9, ((C0430d) obj7).m1029b(AbstractC6463r.m11197q(Float.MAX_VALUE, Float.MAX_VALUE)), (InterfaceC5040a) obj8, (InterfaceC5042c) obj4, (Media) obj5, null), 3);
                break;
            case 1:
                Context context = (Context) obj4;
                if (!((Boolean) ((InterfaceC5122Z) obj7).getValue()).booleanValue()) {
                    ((InterfaceC5122Z) obj8).setValue(Boolean.FALSE);
                    C12414J c12414j = C12414J.f52388a;
                    C9528m0 c9528m0 = C12414J.f52399l;
                    if (!(c9528m0.getValue() instanceof C12429Z)) {
                        c9528m0.m15773k(null, C12428Y.f52418a);
                    }
                    if (!((C3679c) obj9).m6847i()) {
                        try {
                            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(C12414J.m19653b())).addFlags(268435456));
                            m7903z = c0900b;
                        } catch (Throwable th) {
                            m7903z = AbstractC4759u.m7903z(th);
                        }
                        Throwable m1988a = C0914m.m1988a(m7903z);
                        if (m1988a != null) {
                            C3057n0.f11008a.m5419t("Simkl browser sign-in could not open", m1988a);
                        }
                        break;
                    }
                    ((InterfaceC5122Z) obj5).setValue(Boolean.TRUE);
                    break;
                } else {
                    ((InterfaceC5122Z) obj6).setValue(Boolean.TRUE);
                    break;
                }
            case 2:
                List list = AbstractC8276x5.f35673a;
                C11122w c11122w = (C11122w) ((C5136g0) obj9).getValue();
                String str2 = (String) ((InterfaceC5122Z) obj8).getValue();
                if (c11122w != null) {
                    AbstractC8318Q abstractC8318Q = c11122w.mo5663I().f18708a;
                    AbstractC5444k.m9027g(abstractC8318Q, "getGroups(...)");
                    int size = abstractC8318Q.size();
                    int i8 = 0;
                    while (true) {
                        if (i8 < size) {
                            obj2 = abstractC8318Q.get(i8);
                            i8++;
                            C4720w0 c4720w0 = (C4720w0) obj2;
                            if (c4720w0.f18698b.f18451c != 3 || !c4720w0.m7819b()) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    C4720w0 c4720w02 = (C4720w0) obj2;
                    if (c4720w02 != null) {
                        C6433e it = AbstractC3487a.m6345m0(0, c4720w02.f18697a).iterator();
                        while (true) {
                            if (it.f25940o) {
                                obj3 = it.next();
                                if (c4720w02.f18701e[((Number) obj3).intValue()]) {
                                }
                            } else {
                                obj3 = null;
                            }
                        }
                        Integer num = (Integer) obj3;
                        C4711s m7818a = num != null ? c4720w02.m7818a(num.intValue()) : null;
                        if (m7818a != null) {
                            str = m7818a.f18554d;
                            List list2 = (List) obj7;
                            AbstractC5444k.m9028h(list2, "subtitles");
                            if (str2 == null) {
                                Iterator it2 = list2.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        obj = it2.next();
                                        if (AbstractC5444k.m9023c(((SubtitleItem) obj).getUrl(), str2)) {
                                        }
                                    } else {
                                        obj = null;
                                    }
                                }
                                subtitleItem = (SubtitleItem) obj;
                            } else {
                                String m11488G = AbstractC6537b.m11488G(str);
                                if (m11488G != null) {
                                    Iterator it3 = list2.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            subtitleItem2 = it3.next();
                                            if (AbstractC5444k.m9023c(AbstractC6537b.m11488G(((SubtitleItem) subtitleItem2).getLanguage()), m11488G)) {
                                            }
                                        } else {
                                            subtitleItem2 = 0;
                                        }
                                    }
                                    SubtitleItem subtitleItem4 = subtitleItem2;
                                    if (subtitleItem4 != null) {
                                        subtitleItem3 = subtitleItem4;
                                        interfaceC5122Z = (InterfaceC5122Z) obj4;
                                        if (c11122w == null && subtitleItem3 != null) {
                                            long mo5670L0 = c11122w.mo5670L0();
                                            long j8 = mo5670L0 < 0 ? 0L : mo5670L0;
                                            interfaceC5122Z.setValue(new C8001V5(null, null, null, 28));
                                            AbstractC7635F.m13243x((InterfaceC7631D) obj6, null, null, new C7809B4((Context) obj5, subtitleItem3, j8, interfaceC5122Z, null), 3);
                                            break;
                                        } else {
                                            interfaceC5122Z.setValue(new C8001V5(AbstractC1965l.m4113g(EnumC3170a.f11406Y, new Object[0], null, 6).m5556e(null), null, null, 26));
                                            break;
                                        }
                                    }
                                }
                                subtitleItem = (SubtitleItem) AbstractC1147p.m2322h1(list2);
                            }
                            subtitleItem3 = subtitleItem;
                            interfaceC5122Z = (InterfaceC5122Z) obj4;
                            if (c11122w == null) {
                            }
                            interfaceC5122Z.setValue(new C8001V5(AbstractC1965l.m4113g(EnumC3170a.f11406Y, new Object[0], null, 6).m5556e(null), null, null, 26));
                        }
                    }
                }
                str = null;
                List list22 = (List) obj7;
                AbstractC5444k.m9028h(list22, "subtitles");
                if (str2 == null) {
                }
                subtitleItem3 = subtitleItem;
                interfaceC5122Z = (InterfaceC5122Z) obj4;
                if (c11122w == null) {
                }
                interfaceC5122Z.setValue(new C8001V5(AbstractC1965l.m4113g(EnumC3170a.f11406Y, new Object[0], null, 6).m5556e(null), null, null, 26));
                break;
            case 3:
                AbstractC8276x5.m13845q((StreamItem) obj6, (List) obj9, (C5136g0) obj8, (C5132e0) obj4, (InterfaceC5122Z) obj5, (C11122w) obj7, null);
                break;
            case 4:
                AbstractC7635F.m13243x((C10207e) obj6, null, null, new C9724P0((C9193W1) obj7, (C9181U7) obj9, (Context) obj8, (C12505z) obj4, (InterfaceC5122Z) obj5, null), 3);
                break;
            case 5:
                float f8 = (int) (((C0283N) obj7).f927I >> 32);
                C11363c c11363c = (C11363c) obj6;
                InterfaceC7631D interfaceC7631D = (InterfaceC7631D) obj9;
                if (((Number) c11363c.m18567d()).floatValue() <= f8 * 0.26f) {
                    if (((Number) c11363c.m18567d()).floatValue() >= (-f8) * 0.26f) {
                        AbstractC7635F.m13243x(interfaceC7631D, null, null, new C9681K2(c11363c, null), 3);
                        break;
                    } else {
                        List list3 = AbstractC9761T2.f41287a;
                        AbstractC7635F.m13243x(interfaceC7631D, null, null, new C9708N2(c11363c, f8, (C5130d0) obj5, null), 3);
                        break;
                    }
                } else {
                    List list4 = AbstractC9761T2.f41287a;
                    AbstractC7635F.m13243x(interfaceC7631D, null, null, new C9717O2(c11363c, f8, (C9181U7) obj8, (InterfaceC5122Z) obj4, null), 3);
                    break;
                }
            case 6:
                InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) obj8;
                AbstractC6537b.m11509n((C10207e) obj6, (InterfaceC5122Z) obj4, interfaceC5122Z2, (InterfaceC5122Z) obj5, "Could not remove this download.", new C2591r3((Context) obj7, (C9462y6) obj9, interfaceC5122Z2, null, 9));
                break;
            default:
                InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) obj8;
                AbstractC6537b.m11509n((C10207e) obj6, (InterfaceC5122Z) obj4, (InterfaceC5122Z) obj5, interfaceC5122Z3, "Could not remove this chapter.", new C2591r3((Context) obj7, (C5399s2) obj9, interfaceC5122Z3, null, 10));
                break;
        }
        return c0900b;
    }

    public /* synthetic */ C6556u(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i8) {
        this.f26493m = i8;
        this.f26494n = obj;
        this.f26495o = obj2;
        this.f26496p = obj3;
        this.f26497q = obj4;
        this.f26498r = obj5;
        this.f26499s = obj6;
    }

    public /* synthetic */ C6556u(C10207e c10207e, C9193W1 c9193w1, C9181U7 c9181u7, Context context, C12505z c12505z, InterfaceC5122Z interfaceC5122Z) {
        this.f26493m = 4;
        this.f26495o = c10207e;
        this.f26494n = c9193w1;
        this.f26496p = c9181u7;
        this.f26497q = context;
        this.f26498r = c12505z;
        this.f26499s = interfaceC5122Z;
    }
}
