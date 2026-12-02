package p109M4;

import android.net.Uri;
import androidx.compose.foundation.layout.AbstractC6075a;
import java.util.List;
import org.chromium.net.UrlRequest;
import p008B.AbstractC0203L;
import p008B.C0183B;
import p008B.InterfaceC0267y0;
import p017C.C0404d;
import p039E4.C0812O;
import p041E6.C0900B;
import p100L4.C2880c2;
import p150R4.AbstractC3780G1;
import p159S4.AbstractC4167m0;
import p162T.AbstractC4237E3;
import p167T4.AbstractC4537L;
import p167T4.AbstractC4554b0;
import p175U4.C4785j;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5045f;
import p188W.AbstractC5147m;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p264e5.C6946B;
import p273f5.AbstractC7277l1;
import p273f5.C7200F0;
import p273f5.C7270j0;
import p273f5.C7290q;
import p295i0.C7735n;
import p349o.AbstractC10303E;
import p442z0.AbstractC12295c;

/* renamed from: M4.S */
/* loaded from: classes3.dex */
public final class C3022S implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ int f10889m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f10890n;

    public /* synthetic */ C3022S(int i8, InterfaceC5122Z interfaceC5122Z) {
        this.f10889m = i8;
        this.f10890n = interfaceC5122Z;
    }

    /* renamed from: f */
    private final Object m5310f(Object obj, Object obj2, Object obj3) {
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0404d) obj, "$this$item");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            List list = AbstractC7277l1.f29576a;
            boolean booleanValue = ((Boolean) this.f10890n.getValue()).booleanValue();
            C2880c2 c2880c2 = C2880c2.f10210a;
            c5155q.m8506Y(5004770);
            boolean m8524i = c5155q.m8524i(c2880c2);
            Object m8497O = c5155q.m8497O();
            if (m8524i || m8497O == C5145l.f20694a) {
                C7200F0 c7200f0 = new C7200F0(1, c2880c2, C2880c2.class, "setAutoSkipIntroOutro", "setAutoSkipIntroOutro(Z)V", 0, 0);
                c5155q.m8525i0(c7200f0);
                m8497O = c7200f0;
            }
            c5155q.m8536q(false);
            AbstractC4554b0.m7599e("Auto-skip intro, recap and outro", booleanValue, (InterfaceC5042c) ((AbstractC5442i) m8497O), null, "Use provider or AniSkip timings when available", false, c5155q, 24582, 40);
        }
        return C0900B.f3255a;
    }

    /* renamed from: g */
    private final Object m5311g(Object obj, Object obj2, Object obj3) {
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0404d) obj, "$this$item");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            List list = AbstractC7277l1.f29576a;
            boolean booleanValue = ((Boolean) this.f10890n.getValue()).booleanValue();
            C2880c2 c2880c2 = C2880c2.f10210a;
            c5155q.m8506Y(5004770);
            boolean m8524i = c5155q.m8524i(c2880c2);
            Object m8497O = c5155q.m8497O();
            if (m8524i || m8497O == C5145l.f20694a) {
                C7200F0 c7200f0 = new C7200F0(1, c2880c2, C2880c2.class, "setAutoSkipFiller", "setAutoSkipFiller(Z)V", 0, 1);
                c5155q.m8525i0(c7200f0);
                m8497O = c7200f0;
            }
            c5155q.m8536q(false);
            AbstractC4554b0.m7599e("Skip filler episodes", booleanValue, (InterfaceC5042c) ((AbstractC5442i) m8497O), null, "Next and auto-play go to the next episode that isn't filler", false, c5155q, 24582, 40);
        }
        return C0900B.f3255a;
    }

    /* renamed from: h */
    private final Object m5312h(Object obj, Object obj2, Object obj3) {
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0404d) obj, "$this$item");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            List list = AbstractC7277l1.f29576a;
            boolean booleanValue = ((Boolean) this.f10890n.getValue()).booleanValue();
            C2880c2 c2880c2 = C2880c2.f10210a;
            c5155q.m8506Y(5004770);
            boolean m8524i = c5155q.m8524i(c2880c2);
            Object m8497O = c5155q.m8497O();
            if (m8524i || m8497O == C5145l.f20694a) {
                C7200F0 c7200f0 = new C7200F0(1, c2880c2, C2880c2.class, "setSubtitlesByDefault", "setSubtitlesByDefault(Z)V", 0, 2);
                c5155q.m8525i0(c7200f0);
                m8497O = c7200f0;
            }
            c5155q.m8536q(false);
            AbstractC4554b0.m7599e("Show subtitles by default", booleanValue, (InterfaceC5042c) ((AbstractC5442i) m8497O), null, "Text baked into the video cannot be hidden", false, c5155q, 24582, 40);
        }
        return C0900B.f3255a;
    }

    /* renamed from: j */
    private final Object m5313j(Object obj, Object obj2, Object obj3) {
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h((C0404d) obj, "$this$item");
        if ((intValue & 17) == 16 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            List list = AbstractC7277l1.f29576a;
            boolean booleanValue = ((Boolean) this.f10890n.getValue()).booleanValue();
            C2880c2 c2880c2 = C2880c2.f10210a;
            c5155q.m8506Y(5004770);
            boolean m8524i = c5155q.m8524i(c2880c2);
            Object m8497O = c5155q.m8497O();
            if (m8524i || m8497O == C5145l.f20694a) {
                C7200F0 c7200f0 = new C7200F0(1, c2880c2, C2880c2.class, "setSubtitlesWithDub", "setSubtitlesWithDub(Z)V", 0, 3);
                c5155q.m8525i0(c7200f0);
                m8497O = c7200f0;
            }
            c5155q.m8536q(false);
            AbstractC4554b0.m7599e("Also on dubbed audio", booleanValue, (InterfaceC5042c) ((AbstractC5442i) m8497O), null, "Applies from the next episode", false, c5155q, 24582, 40);
        }
        return C0900B.f3255a;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C5112U c5112u = C5145l.f20694a;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f10890n;
        switch (this.f10889m) {
            case 0:
                C5155q c5155q = (C5155q) obj2;
                int intValue = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$TextButton");
                if ((intValue & 17) == 16 && c5155q.m8487E()) {
                    c5155q.m8500S();
                } else {
                    AbstractC4237E3.m7395b(((Uri) interfaceC5122Z.getValue()) == null ? "Attach screenshot" : "Change screenshot", null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q, 0, 0, 131070);
                }
                return c0900b;
            case 1:
                C5155q c5155q2 = (C5155q) obj2;
                int intValue2 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue2 & 17) == 16 && c5155q2.m8487E()) {
                    c5155q2.m8500S();
                } else {
                    AbstractC4167m0.m7355l(48, c5155q2, AbstractC5147m.m8443n("No episode matches “", (String) interfaceC5122Z.getValue(), "”."), false);
                }
                return c0900b;
            case 2:
                C5155q c5155q3 = (C5155q) obj2;
                int intValue3 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((InterfaceC0267y0) obj, "$this$Badge");
                if ((intValue3 & 17) == 16 && c5155q3.m8487E()) {
                    c5155q3.m8500S();
                } else {
                    AbstractC4237E3.m7395b(((Number) interfaceC5122Z.getValue()).intValue() > 99 ? "99+" : String.valueOf(((Number) interfaceC5122Z.getValue()).intValue()), null, 0L, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, null, c5155q3, 0, 0, 131070);
                }
                return c0900b;
            case 3:
                C5155q c5155q4 = (C5155q) obj2;
                int intValue4 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue4 & 17) == 16 && c5155q4.m8487E()) {
                    c5155q4.m8500S();
                } else {
                    String str = (String) interfaceC5122Z.getValue();
                    c5155q4.m8506Y(5004770);
                    Object m8497O = c5155q4.m8497O();
                    if (m8497O == c5112u) {
                        m8497O = new C4785j(16, interfaceC5122Z);
                        c5155q4.m8525i0(m8497O);
                    }
                    c5155q4.m8536q(false);
                    AbstractC3780G1.m6994J(28080, 32, (InterfaceC5042c) m8497O, c5155q4, AbstractC6075a.m10201l(C7735n.f31624m, 0.0f, 0.0f, 0.0f, 10, 7), str, "Search settings", null);
                }
                return c0900b;
            case 4:
                C5155q c5155q5 = (C5155q) obj2;
                int intValue5 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0183B) obj, "$this$MidnightChoicePicker");
                if ((intValue5 & 17) == 16 && c5155q5.m8487E()) {
                    c5155q5.m8500S();
                } else {
                    String m511l = AbstractC0203L.m511l(AbstractC7277l1.m12549L(interfaceC5122Z), "%");
                    c5155q5.m8506Y(5004770);
                    boolean m8520g = c5155q5.m8520g(interfaceC5122Z);
                    Object m8497O2 = c5155q5.m8497O();
                    if (m8520g || m8497O2 == c5112u) {
                        m8497O2 = new C6946B(11, interfaceC5122Z);
                        c5155q5.m8525i0(m8497O2);
                    }
                    InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O2;
                    boolean m16445I = AbstractC10303E.m16445I(c5155q5, false, 5004770, interfaceC5122Z);
                    Object m8497O3 = c5155q5.m8497O();
                    if (m16445I || m8497O3 == c5112u) {
                        m8497O3 = new C6946B(12, interfaceC5122Z);
                        c5155q5.m8525i0(m8497O3);
                    }
                    InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m8497O3;
                    c5155q5.m8536q(false);
                    AbstractC4537L.m7589g("Fine tune", m511l, interfaceC5040a, interfaceC5040a2, null, "−5%", "+5%", ((Number) interfaceC5122Z.getValue()).intValue() > 50, ((Number) interfaceC5122Z.getValue()).intValue() < 95, c5155q5, 1769478, 16);
                }
                return c0900b;
            case 5:
                C5155q c5155q6 = (C5155q) obj2;
                int intValue6 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue6 & 17) == 16 && c5155q6.m8487E()) {
                    c5155q6.m8500S();
                } else {
                    List list = AbstractC7277l1.f29576a;
                    boolean booleanValue = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                    C2880c2 c2880c2 = C2880c2.f10210a;
                    c5155q6.m8506Y(5004770);
                    boolean m8524i = c5155q6.m8524i(c2880c2);
                    Object m8497O4 = c5155q6.m8497O();
                    if (m8524i || m8497O4 == c5112u) {
                        m8497O4 = new C7270j0(1, c2880c2, C2880c2.class, "setHideAdultContent", "setHideAdultContent(Z)V", 0, 8);
                        c5155q6.m8525i0(m8497O4);
                    }
                    c5155q6.m8536q(false);
                    AbstractC4554b0.m7599e("Hide adult content", booleanValue, (InterfaceC5042c) ((AbstractC5442i) m8497O4), null, "Keep hentai out of Home, Search, Browse and Schedule", false, c5155q6, 24582, 40);
                }
                return c0900b;
            case 6:
                C5155q c5155q7 = (C5155q) obj2;
                int intValue7 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue7 & 17) == 16 && c5155q7.m8487E()) {
                    c5155q7.m8500S();
                } else {
                    List list2 = AbstractC7277l1.f29576a;
                    boolean booleanValue2 = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                    C2880c2 c2880c22 = C2880c2.f10210a;
                    c5155q7.m8506Y(5004770);
                    boolean m8524i2 = c5155q7.m8524i(c2880c22);
                    Object m8497O5 = c5155q7.m8497O();
                    if (m8524i2 || m8497O5 == c5112u) {
                        m8497O5 = new C7270j0(1, c2880c22, C2880c2.class, "setHideAiringTomorrowFromContinue", "setHideAiringTomorrowFromContinue(Z)V", 0, 9);
                        c5155q7.m8525i0(m8497O5);
                    }
                    c5155q7.m8536q(false);
                    AbstractC4554b0.m7599e("Only episodes you can watch", booleanValue2, (InterfaceC5042c) ((AbstractC5442i) m8497O5), null, "Drop a title from Continue Watching until its next episode is out", false, c5155q7, 6, 40);
                }
                return c0900b;
            case 7:
                C5155q c5155q8 = (C5155q) obj2;
                int intValue8 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue8 & 17) == 16 && c5155q8.m8487E()) {
                    c5155q8.m8500S();
                } else {
                    List list3 = AbstractC7277l1.f29576a;
                    boolean booleanValue3 = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                    C2880c2 c2880c23 = C2880c2.f10210a;
                    c5155q8.m8506Y(5004770);
                    boolean m8524i3 = c5155q8.m8524i(c2880c23);
                    Object m8497O6 = c5155q8.m8497O();
                    if (m8524i3 || m8497O6 == c5112u) {
                        m8497O6 = new C7270j0(1, c2880c23, C2880c2.class, "setShowColourPages", "setShowColourPages(Z)V", 0, 10);
                        c5155q8.m8525i0(m8497O6);
                    }
                    c5155q8.m8536q(false);
                    AbstractC4554b0.m7599e("Colour anime pages by the show", booleanValue3, (InterfaceC5042c) ((AbstractC5442i) m8497O6), null, "Each anime's page takes its own colour from its poster", false, c5155q8, 24582, 40);
                }
                return c0900b;
            case 8:
                C5155q c5155q9 = (C5155q) obj2;
                int intValue9 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue9 & 17) == 16 && c5155q9.m8487E()) {
                    c5155q9.m8500S();
                } else {
                    List list4 = AbstractC7277l1.f29576a;
                    boolean booleanValue4 = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                    C2880c2 c2880c24 = C2880c2.f10210a;
                    c5155q9.m8506Y(5004770);
                    boolean m8524i4 = c5155q9.m8524i(c2880c24);
                    Object m8497O7 = c5155q9.m8497O();
                    if (m8524i4 || m8497O7 == c5112u) {
                        m8497O7 = new C7270j0(1, c2880c24, C2880c2.class, "setPlayerAccent", "setPlayerAccent(Z)V", 0, 11);
                        c5155q9.m8525i0(m8497O7);
                    }
                    c5155q9.m8536q(false);
                    AbstractC4554b0.m7599e("Accent in the player", booleanValue4, (InterfaceC5042c) ((AbstractC5442i) m8497O7), null, "Colour the seek bar and player menus; off keeps them white over the video", false, c5155q9, 24582, 40);
                }
                return c0900b;
            case 9:
                C5155q c5155q10 = (C5155q) obj2;
                int intValue10 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue10 & 17) == 16 && c5155q10.m8487E()) {
                    c5155q10.m8500S();
                } else {
                    List list5 = AbstractC7277l1.f29576a;
                    boolean booleanValue5 = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                    C2880c2 c2880c25 = C2880c2.f10210a;
                    c5155q10.m8506Y(5004770);
                    boolean m8524i5 = c5155q10.m8524i(c2880c25);
                    Object m8497O8 = c5155q10.m8497O();
                    if (m8524i5 || m8497O8 == c5112u) {
                        m8497O8 = new C7270j0(1, c2880c25, C2880c2.class, "setAppIconMatchesTheme", "setAppIconMatchesTheme(Z)V", 0, 12);
                        c5155q10.m8525i0(m8497O8);
                    }
                    c5155q10.m8536q(false);
                    AbstractC4554b0.m7599e("Match app icon to theme", booleanValue5, (InterfaceC5042c) ((AbstractC5442i) m8497O8), null, "Colour the home-screen icon with the accent preset. It changes after you leave the app, and some launchers make you re-add it", false, c5155q10, 6, 40);
                }
                return c0900b;
            case 10:
                C5155q c5155q11 = (C5155q) obj2;
                int intValue11 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue11 & 17) == 16 && c5155q11.m8487E()) {
                    c5155q11.m8500S();
                } else {
                    List list6 = AbstractC7277l1.f29576a;
                    boolean booleanValue6 = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                    C2880c2 c2880c26 = C2880c2.f10210a;
                    c5155q11.m8506Y(5004770);
                    boolean m8524i6 = c5155q11.m8524i(c2880c26);
                    Object m8497O9 = c5155q11.m8497O();
                    if (m8524i6 || m8497O9 == c5112u) {
                        m8497O9 = new C7270j0(1, c2880c26, C2880c2.class, "setSearchAsYouType", "setSearchAsYouType(Z)V", 0, 15);
                        c5155q11.m8525i0(m8497O9);
                    }
                    c5155q11.m8536q(false);
                    AbstractC4554b0.m7599e("Search as you type", booleanValue6, (InterfaceC5042c) ((AbstractC5442i) m8497O9), null, "Off: no suggestions, results wait for the search key", false, c5155q11, 24582, 40);
                }
                return c0900b;
            case 11:
                C5155q c5155q12 = (C5155q) obj2;
                int intValue12 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue12 & 17) == 16 && c5155q12.m8487E()) {
                    c5155q12.m8500S();
                } else {
                    List list7 = AbstractC7277l1.f29576a;
                    boolean booleanValue7 = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                    C2880c2 c2880c27 = C2880c2.f10210a;
                    c5155q12.m8506Y(5004770);
                    boolean m8524i7 = c5155q12.m8524i(c2880c27);
                    Object m8497O10 = c5155q12.m8497O();
                    if (m8524i7 || m8497O10 == c5112u) {
                        m8497O10 = new C7270j0(1, c2880c27, C2880c2.class, "setBlurEpisodeImages", "setBlurEpisodeImages(Z)V", 0, 16);
                        c5155q12.m8525i0(m8497O10);
                    }
                    c5155q12.m8536q(false);
                    AbstractC4554b0.m7599e("Blur episode images", booleanValue7, (InterfaceC5042c) ((AbstractC5442i) m8497O10), null, "Hide possible spoilers in episode thumbnails", false, c5155q12, 24582, 40);
                }
                return c0900b;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C5155q c5155q13 = (C5155q) obj2;
                int intValue13 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue13 & 17) == 16 && c5155q13.m8487E()) {
                    c5155q13.m8500S();
                } else {
                    List list8 = AbstractC7277l1.f29576a;
                    boolean booleanValue8 = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                    C2880c2 c2880c28 = C2880c2.f10210a;
                    c5155q13.m8506Y(5004770);
                    boolean m8524i8 = c5155q13.m8524i(c2880c28);
                    Object m8497O11 = c5155q13.m8497O();
                    if (m8524i8 || m8497O11 == c5112u) {
                        m8497O11 = new C7270j0(1, c2880c28, C2880c2.class, "setShowSeriesLogos", "setShowSeriesLogos(Z)V", 0, 17);
                        c5155q13.m8525i0(m8497O11);
                    }
                    c5155q13.m8536q(false);
                    AbstractC4554b0.m7599e("Series logos", booleanValue8, (InterfaceC5042c) ((AbstractC5442i) m8497O11), null, "Show a series' logo instead of its name on its page and in the player", false, c5155q13, 24582, 40);
                }
                return c0900b;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C5155q c5155q14 = (C5155q) obj2;
                int intValue14 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue14 & 17) == 16 && c5155q14.m8487E()) {
                    c5155q14.m8500S();
                } else {
                    List list9 = AbstractC7277l1.f29576a;
                    boolean booleanValue9 = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                    C2880c2 c2880c29 = C2880c2.f10210a;
                    c5155q14.m8506Y(5004770);
                    boolean m8524i9 = c5155q14.m8524i(c2880c29);
                    Object m8497O12 = c5155q14.m8497O();
                    if (m8524i9 || m8497O12 == c5112u) {
                        m8497O12 = new C7270j0(1, c2880c29, C2880c2.class, "setAppBackdropBlur", "setAppBackdropBlur(Z)V", 0, 18);
                        c5155q14.m8525i0(m8497O12);
                    }
                    c5155q14.m8536q(false);
                    AbstractC4554b0.m7599e("Blur background", booleanValue9, (InterfaceC5042c) ((AbstractC5442i) m8497O12), null, "Soften the picture so it reads as a backdrop, not a poster", false, c5155q14, 24582, 40);
                }
                return c0900b;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C5155q c5155q15 = (C5155q) obj2;
                int intValue15 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue15 & 17) == 16 && c5155q15.m8487E()) {
                    c5155q15.m8500S();
                } else {
                    List list10 = AbstractC7277l1.f29576a;
                    boolean z8 = !((List) interfaceC5122Z.getValue()).isEmpty();
                    C0812O c0812o = C0812O.f2913a;
                    c5155q15.m8506Y(5004770);
                    boolean m8524i10 = c5155q15.m8524i(c0812o);
                    Object m8497O13 = c5155q15.m8497O();
                    if (m8524i10 || m8497O13 == c5112u) {
                        m8497O13 = new C7290q(0, c0812o, C0812O.class, "clearHistory", "clearHistory()V", 0, 1);
                        c5155q15.m8525i0(m8497O13);
                    }
                    c5155q15.m8536q(false);
                    AbstractC4554b0.m7596b("Clear viewing history", null, "Empties Continue Watching on this device", null, (InterfaceC5040a) ((AbstractC5442i) m8497O13), z8, true, false, false, null, null, null, c5155q15, 1573254, 0, 8074);
                }
                return c0900b;
            case AbstractC12295c.f51960e /* 15 */:
                C5155q c5155q16 = (C5155q) obj2;
                int intValue16 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue16 & 17) == 16 && c5155q16.m8487E()) {
                    c5155q16.m8500S();
                } else {
                    List list11 = AbstractC7277l1.f29576a;
                    boolean booleanValue10 = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                    C2880c2 c2880c210 = C2880c2.f10210a;
                    c5155q16.m8506Y(5004770);
                    boolean m8524i11 = c5155q16.m8524i(c2880c210);
                    Object m8497O14 = c5155q16.m8497O();
                    if (m8524i11 || m8497O14 == c5112u) {
                        m8497O14 = new C7270j0(1, c2880c210, C2880c2.class, "setPreferDub", "setPreferDub(Z)V", 0, 20);
                        c5155q16.m8525i0(m8497O14);
                    }
                    c5155q16.m8536q(false);
                    AbstractC4554b0.m7599e("Prefer dubbed audio", booleanValue10, (InterfaceC5042c) ((AbstractC5442i) m8497O14), null, "Use dub first when available", false, c5155q16, 24582, 40);
                }
                return c0900b;
            case 16:
                C5155q c5155q17 = (C5155q) obj2;
                int intValue17 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue17 & 17) == 16 && c5155q17.m8487E()) {
                    c5155q17.m8500S();
                } else {
                    List list12 = AbstractC7277l1.f29576a;
                    boolean booleanValue11 = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                    C2880c2 c2880c211 = C2880c2.f10210a;
                    c5155q17.m8506Y(5004770);
                    boolean m8524i12 = c5155q17.m8524i(c2880c211);
                    Object m8497O15 = c5155q17.m8497O();
                    if (m8524i12 || m8497O15 == c5112u) {
                        m8497O15 = new C7270j0(1, c2880c211, C2880c2.class, "setTvDoubleBackToExit", "setTvDoubleBackToExit(Z)V", 0, 21);
                        c5155q17.m8525i0(m8497O15);
                    }
                    c5155q17.m8536q(false);
                    AbstractC4554b0.m7599e("Press Back twice to leave", booleanValue11, (InterfaceC5042c) ((AbstractC5442i) m8497O15), null, "Off: one press leaves a playing episode", false, c5155q17, 24582, 40);
                }
                return c0900b;
            case 17:
                C5155q c5155q18 = (C5155q) obj2;
                int intValue18 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue18 & 17) == 16 && c5155q18.m8487E()) {
                    c5155q18.m8500S();
                } else {
                    List list13 = AbstractC7277l1.f29576a;
                    boolean booleanValue12 = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                    C2880c2 c2880c212 = C2880c2.f10210a;
                    c5155q18.m8506Y(5004770);
                    boolean m8524i13 = c5155q18.m8524i(c2880c212);
                    Object m8497O16 = c5155q18.m8497O();
                    if (m8524i13 || m8497O16 == c5112u) {
                        m8497O16 = new C7270j0(1, c2880c212, C2880c2.class, "setPlayOnOpen", "setPlayOnOpen(Z)V", 0, 19);
                        c5155q18.m8525i0(m8497O16);
                    }
                    c5155q18.m8536q(false);
                    AbstractC4554b0.m7599e("Play when an episode opens", booleanValue12, (InterfaceC5042c) ((AbstractC5442i) m8497O16), null, "Off: the player waits for you to press play", false, c5155q18, 24582, 40);
                }
                return c0900b;
            case 18:
                C5155q c5155q19 = (C5155q) obj2;
                int intValue19 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue19 & 17) == 16 && c5155q19.m8487E()) {
                    c5155q19.m8500S();
                } else {
                    List list14 = AbstractC7277l1.f29576a;
                    boolean booleanValue13 = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                    C2880c2 c2880c213 = C2880c2.f10210a;
                    c5155q19.m8506Y(5004770);
                    boolean m8524i14 = c5155q19.m8524i(c2880c213);
                    Object m8497O17 = c5155q19.m8497O();
                    if (m8524i14 || m8497O17 == c5112u) {
                        m8497O17 = new C7270j0(1, c2880c213, C2880c2.class, "setPlayerGestures", "setPlayerGestures(Z)V", 0, 24);
                        c5155q19.m8525i0(m8497O17);
                    }
                    c5155q19.m8536q(false);
                    AbstractC4554b0.m7599e("Volume gesture", booleanValue13, (InterfaceC5042c) ((AbstractC5442i) m8497O17), null, "Swipe vertically on the right half of the picture", false, c5155q19, 24582, 40);
                }
                return c0900b;
            case 19:
                C5155q c5155q20 = (C5155q) obj2;
                int intValue20 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue20 & 17) == 16 && c5155q20.m8487E()) {
                    c5155q20.m8500S();
                } else {
                    List list15 = AbstractC7277l1.f29576a;
                    boolean booleanValue14 = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                    C2880c2 c2880c214 = C2880c2.f10210a;
                    c5155q20.m8506Y(5004770);
                    boolean m8524i15 = c5155q20.m8524i(c2880c214);
                    Object m8497O18 = c5155q20.m8497O();
                    if (m8524i15 || m8497O18 == c5112u) {
                        m8497O18 = new C7270j0(1, c2880c214, C2880c2.class, "setPlayerSeekGesture", "setPlayerSeekGesture(Z)V", 0, 25);
                        c5155q20.m8525i0(m8497O18);
                    }
                    c5155q20.m8536q(false);
                    AbstractC4554b0.m7599e("Drag to seek", booleanValue14, (InterfaceC5042c) ((AbstractC5442i) m8497O18), null, "Swipe left and right to move through the episode", false, c5155q20, 24582, 40);
                }
                return c0900b;
            case 20:
                C5155q c5155q21 = (C5155q) obj2;
                int intValue21 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue21 & 17) == 16 && c5155q21.m8487E()) {
                    c5155q21.m8500S();
                } else {
                    List list16 = AbstractC7277l1.f29576a;
                    boolean booleanValue15 = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                    C2880c2 c2880c215 = C2880c2.f10210a;
                    c5155q21.m8506Y(5004770);
                    boolean m8524i16 = c5155q21.m8524i(c2880c215);
                    Object m8497O19 = c5155q21.m8497O();
                    if (m8524i16 || m8497O19 == c5112u) {
                        m8497O19 = new C7270j0(1, c2880c215, C2880c2.class, "setPlayerStatusBar", "setPlayerStatusBar(Z)V", 0, 26);
                        c5155q21.m8525i0(m8497O19);
                    }
                    c5155q21.m8536q(false);
                    AbstractC4554b0.m7599e("Status bar over the player", booleanValue15, (InterfaceC5042c) ((AbstractC5442i) m8497O19), null, "Show the clock and battery with the player's controls", false, c5155q21, 24582, 40);
                }
                return c0900b;
            case 21:
                C5155q c5155q22 = (C5155q) obj2;
                int intValue22 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue22 & 17) == 16 && c5155q22.m8487E()) {
                    c5155q22.m8500S();
                } else {
                    List list17 = AbstractC7277l1.f29576a;
                    boolean booleanValue16 = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                    C2880c2 c2880c216 = C2880c2.f10210a;
                    c5155q22.m8506Y(5004770);
                    boolean m8524i17 = c5155q22.m8524i(c2880c216);
                    Object m8497O20 = c5155q22.m8497O();
                    if (m8524i17 || m8497O20 == c5112u) {
                        m8497O20 = new C7270j0(1, c2880c216, C2880c2.class, "setOpenEpisodesInExternalPlayer", "setOpenEpisodesInExternalPlayer(Z)V", 0, 23);
                        c5155q22.m8525i0(m8497O20);
                    }
                    c5155q22.m8536q(false);
                    AbstractC4554b0.m7599e("Open episodes in external player", booleanValue16, (InterfaceC5042c) ((AbstractC5442i) m8497O20), null, "Skip Frog Anime's player and open another installed video app", false, c5155q22, 24582, 40);
                }
                return c0900b;
            case 22:
                C5155q c5155q23 = (C5155q) obj2;
                int intValue23 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue23 & 17) == 16 && c5155q23.m8487E()) {
                    c5155q23.m8500S();
                } else {
                    List list18 = AbstractC7277l1.f29576a;
                    boolean booleanValue17 = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                    C2880c2 c2880c217 = C2880c2.f10210a;
                    c5155q23.m8506Y(5004770);
                    boolean m8524i18 = c5155q23.m8524i(c2880c217);
                    Object m8497O21 = c5155q23.m8497O();
                    if (m8524i18 || m8497O21 == c5112u) {
                        m8497O21 = new C7270j0(1, c2880c217, C2880c2.class, "setAutoplay", "setAutoplay(Z)V", 0, 27);
                        c5155q23.m8525i0(m8497O21);
                    }
                    c5155q23.m8536q(false);
                    AbstractC4554b0.m7599e("Autoplay next episode", booleanValue17, (InterfaceC5042c) ((AbstractC5442i) m8497O21), null, "Continue automatically after the credits", false, c5155q23, 24582, 40);
                }
                return c0900b;
            case 23:
                C5155q c5155q24 = (C5155q) obj2;
                int intValue24 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue24 & 17) == 16 && c5155q24.m8487E()) {
                    c5155q24.m8500S();
                } else {
                    List list19 = AbstractC7277l1.f29576a;
                    boolean booleanValue18 = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                    C2880c2 c2880c218 = C2880c2.f10210a;
                    c5155q24.m8506Y(5004770);
                    boolean m8524i19 = c5155q24.m8524i(c2880c218);
                    Object m8497O22 = c5155q24.m8497O();
                    if (m8524i19 || m8497O22 == c5112u) {
                        m8497O22 = new C7270j0(1, c2880c218, C2880c2.class, "setPictureInPicture", "setPictureInPicture(Z)V", 0, 28);
                        c5155q24.m8525i0(m8497O22);
                    }
                    c5155q24.m8536q(false);
                    AbstractC4554b0.m7599e("Keep playing in a mini player", booleanValue18, (InterfaceC5042c) ((AbstractC5442i) m8497O22), null, "Off: leaving the app pauses the episode instead of shrinking it into a floating window", false, c5155q24, 6, 40);
                }
                return c0900b;
            case 24:
                C5155q c5155q25 = (C5155q) obj2;
                int intValue25 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue25 & 17) == 16 && c5155q25.m8487E()) {
                    c5155q25.m8500S();
                } else {
                    List list20 = AbstractC7277l1.f29576a;
                    boolean booleanValue19 = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                    C2880c2 c2880c219 = C2880c2.f10210a;
                    c5155q25.m8506Y(5004770);
                    boolean m8524i20 = c5155q25.m8524i(c2880c219);
                    Object m8497O23 = c5155q25.m8497O();
                    if (m8524i20 || m8497O23 == c5112u) {
                        m8497O23 = new C7270j0(1, c2880c219, C2880c2.class, "setPauseDetailsOverlay", "setPauseDetailsOverlay(Z)V", 0, 29);
                        c5155q25.m8525i0(m8497O23);
                    }
                    c5155q25.m8536q(false);
                    AbstractC4554b0.m7599e("Show details when paused", booleanValue19, (InterfaceC5042c) ((AbstractC5442i) m8497O23), null, "After 15s paused. Off: pausing leaves the picture alone", false, c5155q25, 24582, 40);
                }
                return c0900b;
            case 25:
                return m5310f(obj, obj2, obj3);
            case 26:
                return m5311g(obj, obj2, obj3);
            case 27:
                return m5312h(obj, obj2, obj3);
            case 28:
                return m5313j(obj, obj2, obj3);
            default:
                C5155q c5155q26 = (C5155q) obj2;
                int intValue26 = ((Number) obj3).intValue();
                AbstractC5444k.m9028h((C0404d) obj, "$this$item");
                if ((intValue26 & 17) == 16 && c5155q26.m8487E()) {
                    c5155q26.m8500S();
                } else {
                    List list21 = AbstractC7277l1.f29576a;
                    boolean booleanValue20 = ((Boolean) interfaceC5122Z.getValue()).booleanValue();
                    C2880c2 c2880c220 = C2880c2.f10210a;
                    c5155q26.m8506Y(5004770);
                    boolean m8524i21 = c5155q26.m8524i(c2880c220);
                    Object m8497O24 = c5155q26.m8497O();
                    if (m8524i21 || m8497O24 == c5112u) {
                        m8497O24 = new C7200F0(1, c2880c220, C2880c2.class, "setAutoSyncAniList", "setAutoSyncAniList(Z)V", 0, 4);
                        c5155q26.m8525i0(m8497O24);
                    }
                    c5155q26.m8536q(false);
                    AbstractC4554b0.m7599e("Sync episode progress", booleanValue20, (InterfaceC5042c) ((AbstractC5442i) m8497O24), null, "Update watched episodes while playing", false, c5155q26, 24582, 40);
                }
                return c0900b;
        }
    }
}
