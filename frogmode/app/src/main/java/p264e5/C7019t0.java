package p264e5;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.chromium.net.UrlRequest;
import p031D4.C0624m;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p062H0.AbstractC1382g;
import p070I0.C1660z;
import p091K4.C2171M9;
import p100L4.C2797B1;
import p100L4.C2802D0;
import p100L4.C2803D1;
import p100L4.C2820J0;
import p100L4.C2827L1;
import p100L4.C2861X0;
import p100L4.C2867Z0;
import p100L4.C2880c2;
import p100L4.C2883d1;
import p100L4.C2898h0;
import p100L4.C2899h1;
import p100L4.C2934r1;
import p100L4.C2940t1;
import p100L4.C2945v0;
import p100L4.C2946v1;
import p100L4.C2957z0;
import p100L4.C2958z1;
import p100L4.EnumC2795B;
import p100L4.EnumC2798C;
import p100L4.EnumC2801D;
import p100L4.EnumC2884d2;
import p100L4.EnumC2896g2;
import p100L4.EnumC2923o;
import p100L4.EnumC2926p;
import p100L4.EnumC2929q;
import p100L4.EnumC2935s;
import p100L4.EnumC2950x;
import p100L4.EnumC2953y;
import p100L4.EnumC2956z;
import p119N6.C3208b;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p269f1.AbstractC7082i;
import p269f1.ViewTreeObserverOnGlobalFocusChangeListenerC7085l;
import p293h7.AbstractC7635F;
import p322k7.C9528m0;
import p322k7.InterfaceC9495S;
import p333m0.AbstractC10108l;
import p342n0.C10243b;
import p342n0.C10257p;
import p342n0.InterfaceC10248g;
import p442z0.AbstractC12295c;
import p446z4.C12438e;
import p446z4.C12447k;

/* renamed from: e5.t0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7019t0 extends AbstractC5442i implements InterfaceC5042c {

    /* renamed from: u */
    public final /* synthetic */ int f28300u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7019t0(int i8, Object obj, Class cls, String str, String str2, int i9, int i10) {
        super(i8, i9, cls, obj, str, str2);
        this.f28300u = i10;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f28300u) {
            case 0:
                String str = (String) obj;
                AbstractC5444k.m9028h(str, "p0");
                ((C6961I0) this.f22094n).m12267r(str);
                return C0900B.f3255a;
            case 1:
                String str2 = (String) obj;
                AbstractC5444k.m9028h(str2, "p0");
                ((C6961I0) this.f22094n).m12267r(str2);
                return C0900B.f3255a;
            case 2:
                int i8 = ((C10243b) obj).f43688a;
                ViewTreeObserverOnGlobalFocusChangeListenerC7085l viewTreeObserverOnGlobalFocusChangeListenerC7085l = (ViewTreeObserverOnGlobalFocusChangeListenerC7085l) this.f22094n;
                viewTreeObserverOnGlobalFocusChangeListenerC7085l.getClass();
                View m12404c = AbstractC7082i.m12404c(viewTreeObserverOnGlobalFocusChangeListenerC7085l);
                if (m12404c.isFocused() || m12404c.hasFocus()) {
                    return C10257p.f43720b;
                }
                return AbstractC10108l.m16141t0(m12404c, AbstractC10108l.m16144w0(i8), AbstractC7082i.m12403b(((C1660z) AbstractC1382g.m3017r(viewTreeObserverOnGlobalFocusChangeListenerC7085l)).getFocusOwner(), (View) AbstractC1382g.m3017r(viewTreeObserverOnGlobalFocusChangeListenerC7085l), m12404c)) ? C10257p.f43720b : C10257p.f43721c;
            case 3:
                int i9 = ((C10243b) obj).f43688a;
                ViewTreeObserverOnGlobalFocusChangeListenerC7085l viewTreeObserverOnGlobalFocusChangeListenerC7085l2 = (ViewTreeObserverOnGlobalFocusChangeListenerC7085l) this.f22094n;
                viewTreeObserverOnGlobalFocusChangeListenerC7085l2.getClass();
                View m12404c2 = AbstractC7082i.m12404c(viewTreeObserverOnGlobalFocusChangeListenerC7085l2);
                if (!m12404c2.hasFocus()) {
                    return C10257p.f43720b;
                }
                InterfaceC10248g focusOwner = ((C1660z) AbstractC1382g.m3017r(viewTreeObserverOnGlobalFocusChangeListenerC7085l2)).getFocusOwner();
                View view = (View) AbstractC1382g.m3017r(viewTreeObserverOnGlobalFocusChangeListenerC7085l2);
                if (!(m12404c2 instanceof ViewGroup)) {
                    if (view.requestFocus()) {
                        return C10257p.f43720b;
                    }
                    throw new IllegalStateException("host view did not take focus");
                }
                Rect m12403b = AbstractC7082i.m12403b(focusOwner, view, m12404c2);
                Integer m16144w0 = AbstractC10108l.m16144w0(i9);
                int intValue = m16144w0 != null ? m16144w0.intValue() : 130;
                FocusFinder focusFinder = FocusFinder.getInstance();
                View view2 = viewTreeObserverOnGlobalFocusChangeListenerC7085l2.f28493z;
                View findNextFocus = view2 != null ? focusFinder.findNextFocus((ViewGroup) view, view2, intValue) : focusFinder.findNextFocusFromRect((ViewGroup) view, m12403b, intValue);
                if (findNextFocus != null && AbstractC7082i.m12402a(m12404c2, findNextFocus)) {
                    findNextFocus.requestFocus(intValue, m12403b);
                    return C10257p.f43721c;
                }
                if (view.requestFocus()) {
                    return C10257p.f43720b;
                }
                throw new IllegalStateException("host view did not take focus");
            case 4:
                Boolean bool = (Boolean) obj;
                boolean booleanValue = bool.booleanValue();
                ((C2880c2) this.f22094n).getClass();
                Iterator it = C2880c2.f10295o0.values().iterator();
                while (it.hasNext()) {
                    C9528m0 c9528m0 = (C9528m0) ((InterfaceC9495S) it.next());
                    c9528m0.getClass();
                    c9528m0.m15773k(null, bool);
                }
                AbstractC7635F.m13243x(C2880c2.f10216b, null, null, new C2898h0(booleanValue, null), 3);
                return C0900B.f3255a;
            case 5:
                String str3 = (String) obj;
                AbstractC5444k.m9028h(str3, "p0");
                ((C12438e) this.f22094n).getClass();
                return Boolean.valueOf(C12438e.m19671f(str3));
            case 6:
                String str4 = (String) obj;
                AbstractC5444k.m9028h(str4, "p0");
                ((C12438e) this.f22094n).getClass();
                return C12438e.m19669d(str4);
            case 7:
                String str5 = (String) obj;
                AbstractC5444k.m9028h(str5, "p0");
                ((C12447k) this.f22094n).getClass();
                return Boolean.valueOf(C12447k.m19683h(str5));
            case 8:
                String str6 = (String) obj;
                AbstractC5444k.m9028h(str6, "p0");
                ((C12447k) this.f22094n).getClass();
                String str7 = C12447k.f52463f;
                if (str7 == null) {
                    return null;
                }
                return C12447k.m19681d(str6, str7);
            case 9:
                String str8 = (String) obj;
                AbstractC5444k.m9028h(str8, "p0");
                ((C0624m) this.f22094n).getClass();
                return Boolean.valueOf(C0624m.m1477i(str8));
            case 10:
                String str9 = (String) obj;
                AbstractC5444k.m9028h(str9, "p0");
                ((C12447k) this.f22094n).getClass();
                return Boolean.valueOf(C12447k.m19683h(str9));
            case 11:
                int intValue2 = ((Number) obj).intValue();
                ((C2880c2) this.f22094n).getClass();
                C2880c2.m5196w0(intValue2);
                return C0900B.f3255a;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                float floatValue = ((Number) obj).floatValue();
                ((C2880c2) this.f22094n).getClass();
                C2880c2.m5172k0(floatValue);
                return C0900B.f3255a;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                float floatValue2 = ((Number) obj).floatValue();
                ((C2880c2) this.f22094n).getClass();
                float m19533j = AbstractC12295c.m19533j(floatValue2);
                C9528m0 c9528m02 = C2880c2.f10120I;
                Float valueOf = Float.valueOf(m19533j);
                c9528m02.getClass();
                c9528m02.m15773k(null, valueOf);
                AbstractC7635F.m13243x(C2880c2.f10216b, null, null, new C2867Z0(m19533j, null), 3);
                return C0900B.f3255a;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                EnumC2798C enumC2798C = (EnumC2798C) obj;
                AbstractC5444k.m9028h(enumC2798C, "p0");
                ((C2880c2) this.f22094n).getClass();
                C9528m0 c9528m03 = C2880c2.f10131K0;
                c9528m03.getClass();
                c9528m03.m15773k(null, enumC2798C);
                AbstractC7635F.m13243x(C2880c2.f10216b, null, null, new C2934r1(enumC2798C, null), 3);
                return C0900B.f3255a;
            case AbstractC12295c.f51960e /* 15 */:
                EnumC2798C enumC2798C2 = (EnumC2798C) obj;
                AbstractC5444k.m9028h(enumC2798C2, "p0");
                ((C2880c2) this.f22094n).getClass();
                C9528m0 c9528m04 = C2880c2.f10211a0;
                c9528m04.getClass();
                c9528m04.m15773k(null, enumC2798C2);
                AbstractC7635F.m13243x(C2880c2.f10216b, null, null, new C2958z1(enumC2798C2, null), 3);
                return C0900B.f3255a;
            case 16:
                EnumC2956z enumC2956z = (EnumC2956z) obj;
                AbstractC5444k.m9028h(enumC2956z, "p0");
                ((C2880c2) this.f22094n).getClass();
                C2880c2.m5188s0(enumC2956z);
                return C0900B.f3255a;
            case 17:
                EnumC2935s enumC2935s = (EnumC2935s) obj;
                AbstractC5444k.m9028h(enumC2935s, "p0");
                ((C2880c2) this.f22094n).getClass();
                C9528m0 c9528m05 = C2880c2.f10102E1;
                c9528m05.getClass();
                c9528m05.m15773k(null, enumC2935s);
                AbstractC7635F.m13243x(C2880c2.f10216b, null, null, new C2820J0(enumC2935s, null), 3);
                return C0900B.f3255a;
            case 18:
                EnumC2926p enumC2926p = (EnumC2926p) obj;
                AbstractC5444k.m9028h(enumC2926p, "p0");
                ((C2880c2) this.f22094n).getClass();
                C9528m0 c9528m06 = C2880c2.f10121I0;
                c9528m06.getClass();
                c9528m06.m15773k(null, enumC2926p);
                AbstractC7635F.m13243x(C2880c2.f10216b, null, null, new C2957z0(enumC2926p, null), 3);
                return C0900B.f3255a;
            case 19:
                Set set = (Set) obj;
                AbstractC5444k.m9028h(set, "p0");
                ((C2880c2) this.f22094n).getClass();
                C2880c2.m5174l0(set);
                return C0900B.f3255a;
            case 20:
                List list = (List) obj;
                AbstractC5444k.m9028h(list, "p0");
                ((C2880c2) this.f22094n).getClass();
                AbstractC5444k.m9028h(list, "value");
                C2880c2.m5162f(list);
                AbstractC7635F.m13243x(C2880c2.f10216b, null, null, new C2803D1(AbstractC1147p.m2306R0((Iterable) C2880c2.f10207Z1.getValue(), ",", null, null, 0, null, null, 62), null), 3);
                return C0900B.f3255a;
            case 21:
                Set set2 = (Set) obj;
                AbstractC5444k.m9028h(set2, "p0");
                ((C2880c2) this.f22094n).getClass();
                C3208b c3208b = EnumC2884d2.f10364r;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator it2 = c3208b.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (set2.contains((EnumC2884d2) next)) {
                        linkedHashSet.add(next);
                    }
                }
                C9528m0 c9528m07 = C2880c2.f10243f2;
                c9528m07.getClass();
                c9528m07.m15773k(null, linkedHashSet);
                C3208b c3208b2 = EnumC2884d2.f10364r;
                ArrayList arrayList = new ArrayList();
                Iterator it3 = c3208b2.iterator();
                while (it3.hasNext()) {
                    Object next2 = it3.next();
                    if (linkedHashSet.contains((EnumC2884d2) next2)) {
                        arrayList.add(next2);
                    }
                }
                AbstractC7635F.m13243x(C2880c2.f10216b, null, null, new C2940t1(AbstractC1147p.m2306R0(arrayList, ",", null, null, 0, null, new C2171M9(27), 30), null), 3);
                return C0900B.f3255a;
            case 22:
                Set set3 = (Set) obj;
                AbstractC5444k.m9028h(set3, "p0");
                ((C2880c2) this.f22094n).getClass();
                C3208b c3208b3 = EnumC2795B.f9868y;
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                Iterator it4 = c3208b3.iterator();
                while (it4.hasNext()) {
                    Object next3 = it4.next();
                    if (set3.contains((EnumC2795B) next3)) {
                        linkedHashSet2.add(next3);
                    }
                }
                C9528m0 c9528m08 = C2880c2.f10255h2;
                c9528m08.getClass();
                c9528m08.m15773k(null, linkedHashSet2);
                C3208b c3208b4 = EnumC2795B.f9868y;
                ArrayList arrayList2 = new ArrayList();
                Iterator it5 = c3208b4.iterator();
                while (it5.hasNext()) {
                    Object next4 = it5.next();
                    if (linkedHashSet2.contains((EnumC2795B) next4)) {
                        arrayList2.add(next4);
                    }
                }
                AbstractC7635F.m13243x(C2880c2.f10216b, null, null, new C2861X0(AbstractC1147p.m2306R0(arrayList2, ",", null, null, 0, null, new C2171M9(26), 30), null), 3);
                return C0900B.f3255a;
            case 23:
                EnumC2801D enumC2801D = (EnumC2801D) obj;
                AbstractC5444k.m9028h(enumC2801D, "p0");
                ((C2880c2) this.f22094n).getClass();
                C9528m0 c9528m09 = C2880c2.f10141M0;
                c9528m09.getClass();
                c9528m09.m15773k(null, enumC2801D);
                AbstractC7635F.m13243x(C2880c2.f10216b, null, null, new C2946v1(enumC2801D, null), 3);
                return C0900B.f3255a;
            case 24:
                EnumC2801D enumC2801D2 = (EnumC2801D) obj;
                AbstractC5444k.m9028h(enumC2801D2, "p0");
                ((C2880c2) this.f22094n).getClass();
                C9528m0 c9528m010 = C2880c2.f10223c0;
                c9528m010.getClass();
                c9528m010.m15773k(null, enumC2801D2);
                AbstractC7635F.m13243x(C2880c2.f10216b, null, null, new C2797B1(enumC2801D2, null), 3);
                return C0900B.f3255a;
            case 25:
                EnumC2950x enumC2950x = (EnumC2950x) obj;
                AbstractC5444k.m9028h(enumC2950x, "p0");
                ((C2880c2) this.f22094n).getClass();
                C9528m0 c9528m011 = C2880c2.f10086B0;
                c9528m011.getClass();
                c9528m011.m15773k(null, enumC2950x);
                AbstractC7635F.m13243x(C2880c2.f10216b, null, null, new C2883d1(enumC2950x, null), 3);
                return C0900B.f3255a;
            case 26:
                EnumC2929q enumC2929q = (EnumC2929q) obj;
                AbstractC5444k.m9028h(enumC2929q, "p0");
                ((C2880c2) this.f22094n).getClass();
                C9528m0 c9528m012 = C2880c2.f10335w0;
                c9528m012.getClass();
                c9528m012.m15773k(null, enumC2929q);
                AbstractC7635F.m13243x(C2880c2.f10216b, null, null, new C2802D0(enumC2929q, null), 3);
                return C0900B.f3255a;
            case 27:
                EnumC2923o enumC2923o = (EnumC2923o) obj;
                AbstractC5444k.m9028h(enumC2923o, "p0");
                ((C2880c2) this.f22094n).getClass();
                C9528m0 c9528m013 = C2880c2.f10096D0;
                c9528m013.getClass();
                c9528m013.m15773k(null, enumC2923o);
                AbstractC7635F.m13243x(C2880c2.f10216b, null, null, new C2945v0(enumC2923o, null), 3);
                return C0900B.f3255a;
            case 28:
                EnumC2896g2 enumC2896g2 = (EnumC2896g2) obj;
                AbstractC5444k.m9028h(enumC2896g2, "p0");
                ((C2880c2) this.f22094n).getClass();
                C9528m0 c9528m014 = C2880c2.f10212a1;
                c9528m014.getClass();
                c9528m014.m15773k(null, enumC2896g2);
                AbstractC7635F.m13243x(C2880c2.f10216b, null, null, new C2827L1(enumC2896g2, null), 3);
                return C0900B.f3255a;
            default:
                EnumC2953y enumC2953y = (EnumC2953y) obj;
                AbstractC5444k.m9028h(enumC2953y, "p0");
                ((C2880c2) this.f22094n).getClass();
                C9528m0 c9528m015 = C2880c2.f10171S0;
                c9528m015.getClass();
                c9528m015.m15773k(null, enumC2953y);
                AbstractC7635F.m13243x(C2880c2.f10216b, null, null, new C2899h1(enumC2953y, null), 3);
                return C0900B.f3255a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7019t0(int i8) {
        super(1, 0, C12438e.class, C12438e.f52436a, "isRedirect", "isRedirect(Ljava/lang/String;)Z");
        this.f28300u = i8;
        switch (i8) {
            case 6:
                super(1, 0, C12438e.class, C12438e.f52436a, "extractToken", "extractToken(Ljava/lang/String;)Ljava/lang/String;");
                break;
            case 7:
                super(1, 0, C12447k.class, C12447k.f52458a, "isRedirect", "isRedirect(Ljava/lang/String;)Z");
                break;
            case 8:
                super(1, 0, C12447k.class, C12447k.f52458a, "extractCode", "extractCode(Ljava/lang/String;)Ljava/lang/String;");
                break;
            case 9:
                super(1, 0, C0624m.class, C0624m.f2214a, "isRedirect", "isRedirect(Ljava/lang/String;)Z");
                break;
            case 10:
                super(1, 0, C12447k.class, C12447k.f52458a, "isRedirect", "isRedirect(Ljava/lang/String;)Z");
                break;
            case 11:
                super(1, 0, C2880c2.class, C2880c2.f10210a, "setWatchedThresholdPercent", "setWatchedThresholdPercent(I)V");
                break;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                super(1, 0, C2880c2.class, C2880c2.f10210a, "setDefaultPlaybackSpeed", "setDefaultPlaybackSpeed(F)V");
                break;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                super(1, 0, C2880c2.class, C2880c2.f10210a, "setHoldPlaybackSpeed", "setHoldPlaybackSpeed(F)V");
                break;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                super(1, 0, C2880c2.class, C2880c2.f10210a, "setPreferredAudioLanguage", "setPreferredAudioLanguage(Lcom/anilili/data/settings/PreferredAudioLanguage;)V");
                break;
            case AbstractC12295c.f51960e /* 15 */:
                super(1, 0, C2880c2.class, C2880c2.f10210a, "setSecondaryAudioLanguage", "setSecondaryAudioLanguage(Lcom/anilili/data/settings/PreferredAudioLanguage;)V");
                break;
            case 16:
                super(1, 0, C2880c2.class, C2880c2.f10210a, "setPlayerContentScale", "setPlayerContentScale(Lcom/anilili/data/settings/PlayerContentScale;)V");
                break;
            case 17:
                super(1, 0, C2880c2.class, C2880c2.f10210a, "setDownloadQuality", "setDownloadQuality(Lcom/anilili/data/settings/DownloadQuality;)V");
                break;
            case 18:
                super(1, 0, C2880c2.class, C2880c2.f10210a, "setDefaultQuality", "setDefaultQuality(Lcom/anilili/data/settings/DefaultQuality;)V");
                break;
            case 19:
                super(1, 0, C2880c2.class, C2880c2.f10210a, "setDisabledProviders", "setDisabledProviders(Ljava/util/Set;)V");
                break;
            case 20:
                super(1, 0, C2880c2.class, C2880c2.f10210a, "setServerPriority", "setServerPriority(Ljava/util/List;)V");
                break;
            case 21:
                super(1, 0, C2880c2.class, C2880c2.f10210a, "setPreferredSourceLanguages", "setPreferredSourceLanguages(Ljava/util/Set;)V");
                break;
            case 22:
                super(1, 0, C2880c2.class, C2880c2.f10210a, "setHiddenPosterElements", "setHiddenPosterElements(Ljava/util/Set;)V");
                break;
            case 23:
                super(1, 0, C2880c2.class, C2880c2.f10210a, "setPreferredSubtitleLanguage", "setPreferredSubtitleLanguage(Lcom/anilili/data/settings/PreferredSubtitleLanguage;)V");
                break;
            case 24:
                super(1, 0, C2880c2.class, C2880c2.f10210a, "setSecondarySubtitleLanguage", "setSecondarySubtitleLanguage(Lcom/anilili/data/settings/PreferredSubtitleLanguage;)V");
                break;
            case 25:
                super(1, 0, C2880c2.class, C2880c2.f10210a, "setMenuLanguage", "setMenuLanguage(Lcom/anilili/data/settings/MenuLanguage;)V");
                break;
            case 26:
                super(1, 0, C2880c2.class, C2880c2.f10210a, "setDiscordStatus", "setDiscordStatus(Lcom/anilili/data/settings/DiscordStatus;)V");
                break;
            case 27:
                super(1, 0, C2880c2.class, C2880c2.f10210a, "setClockFormat", "setClockFormat(Lcom/anilili/data/settings/ClockFormat;)V");
                break;
            case 28:
                super(1, 0, C2880c2.class, C2880c2.f10210a, "setThemeBackground", "setThemeBackground(Lcom/anilili/data/settings/ThemeBackground;)V");
                break;
            case 29:
                super(1, 0, C2880c2.class, C2880c2.f10210a, "setPlaybackBufferSize", "setPlaybackBufferSize(Lcom/anilili/data/settings/PlaybackBufferSize;)V");
                break;
            default:
                break;
        }
    }
}
