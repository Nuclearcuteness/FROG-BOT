package p273f5;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.format.Formatter;
import android.webkit.WebView;
import androidx.lifecycle.EnumC6222o;
import androidx.lifecycle.InterfaceC6228u;
import androidx.lifecycle.InterfaceC6230w;
import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.SourceVariant;
import com.anilili.data.model.StreamItem;
import com.anilili.data.model.SubtitleItem;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import org.chromium.net.UrlRequest;
import org.json.JSONArray;
import org.json.JSONObject;
import p004A3.C0145s;
import p008B.AbstractC0203L;
import p008B.C0208P;
import p009B0.C0307x;
import p015B6.C0375m;
import p017C.InterfaceC0425y;
import p041E6.C0900B;
import p041E6.C0907f;
import p041E6.C0911j;
import p041E6.C0914m;
import p041E6.C0917p;
import p044F0.C1012Z;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.C1119A;
import p055G2.RunnableC1237v;
import p059G6.C1325c;
import p059G6.C1326d;
import p062H0.C1353I;
import p068H7.C1497g;
import p078J.C1883t;
import p100L4.C2792A;
import p100L4.EnumC2904i2;
import p100L4.EnumC2916l2;
import p100L4.EnumC2941u;
import p119N6.C3208b;
import p125O4.AbstractC3252A1;
import p125O4.EnumC3464x1;
import p129P.AbstractC3487a;
import p136P7.InterfaceC3590l;
import p150R4.C3906j3;
import p159S4.C4077H0;
import p159S4.C4148g;
import p159S4.C4158j0;
import p174U3.AbstractC4759u;
import p184V4.C4949V;
import p184V4.C5000n1;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.C5089I;
import p188W.C5128c0;
import p188W.C5130d0;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p193W4.C5359i2;
import p193W4.C5411w;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p195W6.C5453t;
import p213Y6.AbstractC5779a;
import p241b7.C6434f;
import p247c4.C6491A;
import p261e0.C6928a;
import p264e5.C6976W;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7047n;
import p282g5.C7497c;
import p290h4.AbstractC7578i;
import p290h4.C7574e;
import p290h4.C7575f;
import p290h4.C7576g;
import p290h4.C7577h;
import p293h7.AbstractC7635F;
import p293h7.C7703r;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7701q;
import p300i5.AbstractC7979T1;
import p300i5.AbstractC7985T7;
import p300i5.AbstractC8276x5;
import p300i5.C7851F6;
import p300i5.C7994U7;
import p300i5.C8110h;
import p300i5.C8130j;
import p300i5.C8246u5;
import p300i5.EnumC8007W2;
import p302i7.C8382d;
import p316k1.AbstractC8970b;
import p320k5.AbstractC9053G4;
import p320k5.AbstractC9202X1;
import p320k5.AbstractC9391q7;
import p320k5.C9126O5;
import p320k5.C9132P2;
import p320k5.C9135P5;
import p320k5.C9144Q5;
import p320k5.C9154R7;
import p320k5.C9167T2;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p320k5.C9215Y5;
import p320k5.C9230a2;
import p320k5.C9263d5;
import p320k5.C9346l8;
import p320k5.EnumC9062H4;
import p320k5.EnumC9257d;
import p320k5.EnumC9348m0;
import p329l5.AbstractC9674J4;
import p329l5.AbstractC9802X7;
import p329l5.C9629E4;
import p329l5.C9631E6;
import p329l5.C9647G4;
import p329l5.C9749S;
import p329l5.C9812Z;
import p329l5.C9894h5;
import p329l5.C9906j;
import p329l5.C9925l0;
import p329l5.C9964p3;
import p333m0.AbstractC10102f;
import p333m0.AbstractC10108l;
import p333m0.C10100d;
import p333m0.C10101e;
import p339m6.InterfaceFutureC10167G;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p350o0.C10334d;
import p350o0.C10336f;
import p359p0.C10516Y;
import p359p0.C10532h;
import p359p0.C10548x;
import p359p0.InterfaceC10511T;
import p377r0.C10740b;
import p377r0.InterfaceC10742d;
import p380r4.C10777d;
import p380r4.C10784k;
import p385s0.C10849c;
import p396t3.C11122w;
import p400u0.AbstractC11205b;
import p407v.C11363c;
import p436y3.C12068C;
import p436y3.C12104p;
import p442z0.AbstractC12295c;
import p449z7.AbstractC12477K;
import p449z7.C12476J;
import p449z7.C12505z;

/* renamed from: f5.i0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7267i0 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f29544m;

    /* renamed from: n */
    public final /* synthetic */ Object f29545n;

    /* renamed from: o */
    public final /* synthetic */ Object f29546o;

    /* renamed from: p */
    public final /* synthetic */ Object f29547p;

    public /* synthetic */ C7267i0(InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, C9181U7 c9181u7) {
        this.f29544m = 24;
        this.f29545n = interfaceC5122Z;
        this.f29546o = interfaceC5122Z2;
        this.f29547p = c9181u7;
    }

    /* renamed from: f */
    private final Object m12537f(Object obj) {
        InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj;
        AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyRow");
        C9894h5 c9894h5 = new C9894h5(5);
        List list = (List) this.f29546o;
        interfaceC0425y.mo988c(list.size(), new C9631E6(c9894h5, 0, list), new C9647G4(10, list), new C6928a(new C4158j0(list, (C9181U7) this.f29545n, (C9180U6) this.f29547p, 10), true, -632812321));
        return C0900B.f3255a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:185:0x0658, code lost:
    
        if (r1 == null) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x05a1, code lost:
    
        if (p320k5.AbstractC9391q7.m15619c(r15, r4, r2) == false) goto L146;
     */
    /* JADX WARN: Removed duplicated region for block: B:114:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x04f4  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x07eb  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0825  */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo350c(Object obj) {
        C12104p c12104p;
        String str;
        EnumC3464x1 m5762b;
        Object m7903z;
        StreamItem copy;
        Long m12395M0;
        InterfaceC3590l mo2384l;
        List m15621e;
        Map m15618b;
        String m12375x1;
        String str2;
        Iterator it;
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        JSONObject optJSONObject3;
        String str3;
        int i8 = 21;
        int i9 = 8;
        boolean z8 = false;
        r2 = false;
        boolean z9 = false;
        C0900B c0900b = C0900B.f3255a;
        Object obj2 = this.f29547p;
        Object obj3 = this.f29545n;
        Object obj4 = this.f29546o;
        switch (this.f29544m) {
            case 0:
                EnumC2916l2 enumC2916l2 = (EnumC2916l2) obj;
                AbstractC5444k.m9028h(enumC2916l2, "option");
                List list = AbstractC7277l1.f29576a;
                Long l8 = (Long) ((C5136g0) obj4).getValue();
                if (l8 != null) {
                    Long l9 = (enumC2916l2 != ((EnumC2916l2) ((InterfaceC5122Z) obj3).getValue()) || enumC2916l2 == EnumC2916l2.f10518r) ? null : l8;
                    if (l9 != null) {
                        long longValue = l9.longValue();
                        Long l10 = enumC2916l2.f10523o;
                        if (l10 != null && longValue >= l10.longValue()) {
                            l9 = null;
                        }
                        if (l9 != null) {
                            return AbstractC5147m.m8442m(Formatter.formatShortFileSize((Context) obj2, l9.longValue()), " now");
                        }
                    }
                }
                return null;
            case 1:
                InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyRow");
                C3208b c3208b = EnumC2904i2.f10457s;
                interfaceC0425y.mo988c(c3208b.mo2237a(), new C5000n1(new C7264h0(19), 25, c3208b), new C0208P(i8, c3208b), new C6928a(new C4949V(c3208b, (EnumC2904i2) obj4, (InterfaceC5042c) obj2, (InterfaceC5122Z) obj3, 2), true, -632812321));
                return c0900b;
            case 2:
                AbstractC7578i abstractC7578i = (AbstractC7578i) obj;
                if (abstractC7578i instanceof C7576g) {
                    InterfaceC5042c interfaceC5042c = (InterfaceC5042c) obj4;
                    if (interfaceC5042c != null) {
                        interfaceC5042c.mo350c(abstractC7578i);
                    }
                } else if (abstractC7578i instanceof C7577h) {
                    InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) obj3;
                    if (interfaceC5042c2 != null) {
                        interfaceC5042c2.mo350c(abstractC7578i);
                    }
                } else if (abstractC7578i instanceof C7575f) {
                    InterfaceC5042c interfaceC5042c3 = (InterfaceC5042c) obj2;
                    if (interfaceC5042c3 != null) {
                        interfaceC5042c3.mo350c(abstractC7578i);
                    }
                } else if (!(abstractC7578i instanceof C7574e)) {
                    throw new C0907f();
                }
                return c0900b;
            case 3:
                AbstractC7578i abstractC7578i2 = (AbstractC7578i) obj;
                if (abstractC7578i2 instanceof C7576g) {
                    AbstractC11205b abstractC11205b = (AbstractC11205b) obj4;
                    C7576g c7576g = (C7576g) abstractC7578i2;
                    if (abstractC11205b == null) {
                        return c7576g;
                    }
                    c7576g.getClass();
                    return new C7576g(abstractC11205b);
                }
                if (!(abstractC7578i2 instanceof C7575f)) {
                    return abstractC7578i2;
                }
                C7575f c7575f = (C7575f) abstractC7578i2;
                C10777d c10777d = c7575f.f31293b;
                if (c10777d.f45878c instanceof C10784k) {
                    AbstractC11205b abstractC11205b2 = (AbstractC11205b) obj3;
                    return abstractC11205b2 != null ? new C7575f(abstractC11205b2, c10777d) : c7575f;
                }
                AbstractC11205b abstractC11205b3 = (AbstractC11205b) obj2;
                return abstractC11205b3 != null ? new C7575f(abstractC11205b3, c10777d) : c7575f;
            case 4:
                AbstractC5444k.m9028h((C5089I) obj, "$this$DisposableEffect");
                C12068C c12068c = (C12068C) obj4;
                InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) obj3;
                if (c12068c == null || (c12104p = (C12104p) obj2) == null) {
                    interfaceC5122Z.setValue(Boolean.FALSE);
                    return new C8130j(0);
                }
                C8110h c8110h = new C8110h(c12068c, c12104p, interfaceC5122Z);
                c12068c.m19252a(c12104p, c8110h, 4);
                interfaceC5122Z.setValue(Boolean.valueOf(C12068C.m19250i(c12104p, 1)));
                return new C0145s(c12068c, 4, c8110h);
            case 5:
                AbstractC5444k.m9028h((C5089I) obj, "$this$DisposableEffect");
                Set set = AbstractC7979T1.f33363a;
                final WebView webView = (WebView) ((InterfaceC5122Z) obj3).getValue();
                InterfaceC6230w interfaceC6230w = (InterfaceC6230w) obj4;
                if (interfaceC6230w == null || webView == null) {
                    return new C8130j(3);
                }
                final Activity m6308M = AbstractC3487a.m6308M((Context) obj2);
                InterfaceC6228u interfaceC6228u = new InterfaceC6228u() { // from class: i5.F0
                    @Override // androidx.lifecycle.InterfaceC6228u
                    /* renamed from: i */
                    public final void mo368i(InterfaceC6230w interfaceC6230w2, EnumC6222o enumC6222o) {
                        boolean isInPictureInPictureMode;
                        int i10 = AbstractC7885J0.f32517a[enumC6222o.ordinal()];
                        WebView webView2 = webView;
                        if (i10 != 1) {
                            if (i10 == 2) {
                                AbstractC7979T1.m13615D(webView2, "pause", null, AbstractC7979T1.f33369g, 4);
                                webView2.onPause();
                                webView2.pauseTimers();
                                return;
                            } else {
                                if (i10 == 3 || i10 == 4) {
                                    webView2.resumeTimers();
                                    webView2.onResume();
                                    return;
                                }
                                return;
                            }
                        }
                        Set set2 = AbstractC7979T1.f33363a;
                        Activity activity = m6308M;
                        if (activity != null && Build.VERSION.SDK_INT >= 24) {
                            isInPictureInPictureMode = activity.isInPictureInPictureMode();
                            if (isInPictureInPictureMode) {
                                return;
                            }
                        }
                        AbstractC7979T1.m13615D(webView2, "pause", null, AbstractC7979T1.f33369g, 4);
                        webView2.onPause();
                        webView2.pauseTimers();
                    }
                };
                interfaceC6230w.mo3697h().mo5282a(interfaceC6228u);
                return new C0145s(interfaceC6230w, 5, interfaceC6228u);
            case 6:
                C5128c0 c5128c0 = (C5128c0) obj4;
                C5128c0 c5128c02 = (C5128c0) obj2;
                if (((Boolean) obj).booleanValue()) {
                    Set set2 = AbstractC7979T1.f33363a;
                    c5128c02.m8387g(c5128c0.m8386f());
                    c5128c0.m8387g(((Number) ((InterfaceC5122Z) obj3).getValue()).floatValue());
                } else {
                    Set set3 = AbstractC7979T1.f33363a;
                    c5128c0.m8387g(c5128c02.m8386f());
                }
                return c0900b;
            case 7:
                EpisodeItem episodeItem = (EpisodeItem) obj;
                AbstractC5444k.m9028h(episodeItem, "episode");
                Integer num = (Integer) ((Map) obj4).get(episodeItem.getPipeId());
                int intValue = num != null ? num.intValue() : -1;
                if (intValue >= 0) {
                    ((InterfaceC5042c) obj3).mo350c(Integer.valueOf(intValue));
                    ((InterfaceC5040a) obj2).mo15a();
                }
                return c0900b;
            case 8:
                Context context = (Context) obj2;
                Uri uri = (Uri) obj;
                if (uri != null) {
                    try {
                        context.getContentResolver().takePersistableUriPermission(uri, 1);
                    } catch (Throwable th) {
                        AbstractC4759u.m7903z(th);
                    }
                    AbstractC7635F.m13243x((InterfaceC7631D) obj4, null, null, new C8246u5(null, (InterfaceC5042c) obj3, context, uri), 3);
                }
                return c0900b;
            case 9:
                Integer num2 = (Integer) obj;
                num2.getClass();
                List list2 = AbstractC8276x5.f35673a;
                ((C5136g0) obj4).setValue(Boolean.FALSE);
                ((InterfaceC5040a) obj3).mo15a();
                ((InterfaceC5042c) obj2).mo350c(num2);
                return c0900b;
            case 10:
                EnumC8007W2 enumC8007W2 = (EnumC8007W2) obj;
                AbstractC5444k.m9028h(enumC8007W2, "zone");
                if (enumC8007W2 == EnumC8007W2.f33580n) {
                    List list3 = AbstractC8276x5.f35673a;
                    C11122w c11122w = (C11122w) ((C5136g0) obj4).getValue();
                    if (c11122w != null) {
                        ((C5136g0) obj3).setValue(Boolean.valueOf(AbstractC8276x5.m13808P(c11122w)));
                    }
                } else {
                    List list4 = AbstractC8276x5.f35673a;
                    AbstractC5147m.m8423B((C5130d0) obj2, 1);
                }
                return c0900b;
            case 11:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                List list5 = AbstractC8276x5.f35673a;
                C11122w c11122w2 = (C11122w) ((C5136g0) obj4).getValue();
                if (c11122w2 != null) {
                    C5128c0 c5128c03 = (C5128c0) obj2;
                    if (booleanValue) {
                        c5128c03.m8387g(c11122w2.mo5718k().f18258a);
                        c11122w2.mo5706e(((Number) ((InterfaceC5122Z) obj3).getValue()).floatValue());
                    } else {
                        c11122w2.mo5706e(c5128c03.m8386f());
                    }
                }
                return c0900b;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C5089I c5089i = (C5089I) obj;
                AbstractC5444k.m9028h(c5089i, "$this$DisposableEffect");
                C5453t c5453t = new C5453t();
                c5453t.f22109m = true;
                InterfaceFutureC10167G interfaceFutureC10167G = (InterfaceFutureC10167G) obj3;
                interfaceFutureC10167G.mo11832c(new RunnableC1237v(c5453t, c5089i, interfaceFutureC10167G, (C5136g0) obj4), AbstractC8970b.m15039x((Context) obj2));
                return new C1883t(10, c5453t);
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C7994U7 c7994u7 = (C7994U7) obj;
                AbstractC5444k.m9028h(c7994u7, "option");
                ((InterfaceC5040a) obj4).mo15a();
                C7851F6 c7851f6 = (C7851F6) obj3;
                String str4 = c7851f6.f32265c;
                String str5 = c7994u7.f33519a;
                boolean m9023c = AbstractC5444k.m9023c(str5, str4);
                SourceVariant sourceVariant = c7994u7.f33523e;
                if (!m9023c || sourceVariant != c7851f6.m13466k()) {
                    ((InterfaceC5044e) obj2).mo3i(str5, sourceVariant.getRoute());
                }
                return c0900b;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C7994U7 c7994u72 = (C7994U7) obj;
                AbstractC5444k.m9028h(c7994u72, "option");
                AbstractC7985T7.m13658l((InterfaceC5122Z) obj3, false);
                C7851F6 c7851f62 = (C7851F6) obj4;
                String str6 = c7851f62.f32265c;
                String str7 = c7994u72.f33519a;
                boolean m9023c2 = AbstractC5444k.m9023c(str7, str6);
                SourceVariant sourceVariant2 = c7994u72.f33523e;
                if (!m9023c2 || sourceVariant2 != c7851f62.f32267e) {
                    ((InterfaceC5044e) obj2).mo3i(str7, sourceVariant2.getRoute());
                }
                return c0900b;
            case AbstractC12295c.f51960e /* 15 */:
                C12476J c12476j = (C12476J) obj;
                AbstractC5444k.m9028h(c12476j, "response");
                C9263d5 c9263d5 = (C9263d5) obj4;
                boolean m9023c3 = AbstractC5444k.m9023c(c9263d5.f39042a, "1tube-hosted");
                int i10 = c12476j.f52603p;
                if (m9023c3 && i10 == 202) {
                    String m19737c = C12476J.m19737c("Retry-After", c12476j);
                    throw new C9135P5(((m19737c == null || (m12395M0 = AbstractC7056w.m12395M0(m19737c)) == null) ? 2L : AbstractC3487a.m6303G(m12395M0.longValue(), 1L, 10L)) * 1000);
                }
                if (!c12476j.m19739e()) {
                    throw new C9126O5(i10);
                }
                C1497g c1497g = c12476j.f52600m;
                if (!AbstractC9053G4.m15183n((C12505z) c1497g.f5254b)) {
                    throw new IllegalStateException("Invalid HTTPS media destination");
                }
                AbstractC12477K abstractC12477K = c12476j.f52606s;
                if (abstractC12477K == null) {
                    throw new IllegalStateException("Source returned an empty response");
                }
                String m19737c2 = C12476J.m19737c("Content-Type", c12476j);
                byte[] m19743c = c12476j.m19741l(4096L).m19743c();
                C12505z c12505z = (C12505z) c1497g.f5254b;
                if (m19737c2 != null) {
                    String str8 = !AbstractC7056w.m12384B0(AbstractC7049p.m12333E1(AbstractC7049p.m12376y1(';', m19737c2, m19737c2)).toString(), "application/octet-stream", true) ? m19737c2 : null;
                    if (str8 != null) {
                        str = str8;
                        m5762b = AbstractC3252A1.m5762b(str, m19743c);
                        C9215Y5 c9215y5 = C9215Y5.f38841a;
                        String str9 = (String) obj2;
                        String str10 = c9263d5.f39044c;
                        if (m5762b == null) {
                            copy = r21.copy((r32 & 1) != 0 ? r21.url : null, (r32 & 2) != 0 ? r21.type : null, (r32 & 4) != 0 ? r21.quality : null, (r32 & 8) != 0 ? r21.audio : C12476J.m19737c("Content-Language", c12476j), (r32 & 16) != 0 ? r21.referer : null, (r32 & 32) != 0 ? r21.isActive : false, (r32 & 64) != 0 ? r21.width : null, (r32 & 128) != 0 ? r21.height : null, (r32 & 256) != 0 ? r21.playlistKey : null, (r32 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? r21.headers : null, (r32 & 1024) != 0 ? r21.avoidCronet : false, (r32 & 2048) != 0 ? r21.clipStartMs : 0L, (r32 & 4096) != 0 ? r21.clipEndMs : null, (r32 & 8192) != 0 ? C9215Y5.m15368e(c12505z.f52740i, str9, str10, m5762b).verifiedFile : null);
                            return new C9144Q5(c9263d5, AbstractC4759u.m7871M(copy), (ArrayList) null, 12);
                        }
                        if (m19737c2 == null) {
                            m19737c2 = "";
                        }
                        if (C9215Y5.m15380r(m19737c2) || AbstractC7056w.m12391I0(AbstractC7049p.m12338J1(new String(m19743c, AbstractC7034a.f28352a), 65279, ' ', '\r', '\n', '\t'), "<", false)) {
                            throw new C9346l8("Source returned a website player");
                        }
                        InterfaceC3590l mo2384l2 = abstractC12477K.mo2384l();
                        if (mo2384l2.mo6574j(1048577L)) {
                            throw new IllegalStateException("Source data response is too large");
                        }
                        String m12363l1 = AbstractC7049p.m12363l1(AbstractC7049p.m12333E1(mo2384l2.mo6583v()).toString(), "\ufeff");
                        String m12334F1 = AbstractC7049p.m12334F1(m12363l1, '\"');
                        if (!C9215Y5.m15371h(m12334F1)) {
                            m12334F1 = null;
                        }
                        if (m12334F1 != null) {
                            return new C9144Q5(c9263d5, AbstractC4759u.m7871M(C9215Y5.m15368e(m12334F1, str9, str10, null)), (ArrayList) null, 12);
                        }
                        try {
                            m7903z = AbstractC7049p.m12371t1(m12363l1, '[') ? new JSONObject().put("streams", new JSONArray(m12363l1)) : new JSONObject(m12363l1);
                        } catch (Throwable th2) {
                            m7903z = AbstractC4759u.m7903z(th2);
                        }
                        if (C0914m.m1988a(m7903z) != null) {
                            throw new IllegalStateException("Custom source must return direct media or supported JSON");
                        }
                        JSONObject jSONObject = (JSONObject) m7903z;
                        AbstractC5444k.m9025e(jSONObject);
                        ArrayList m15378p = C9215Y5.m15378p(jSONObject, str9, str10);
                        if (m15378p.isEmpty()) {
                            throw new IllegalStateException("Custom source returned no playable streams");
                        }
                        return new C9144Q5(c9263d5, m15378p, C9215Y5.m15379q(jSONObject), 8);
                    }
                }
                EnumC3464x1 m5761a = AbstractC3252A1.m5761a("", c12505z.m19787b());
                if (m5761a != null) {
                    str = m5761a.f12528m;
                } else {
                    EnumC3464x1 m5761a2 = AbstractC3252A1.m5761a("", ((C12505z) obj3).m19787b());
                    str = m5761a2 != null ? m5761a2.f12528m : null;
                }
                m5762b = AbstractC3252A1.m5762b(str, m19743c);
                C9215Y5 c9215y52 = C9215Y5.f38841a;
                String str92 = (String) obj2;
                String str102 = c9263d5.f39044c;
                if (m5762b == null) {
                }
                break;
            case 16:
                ArrayList arrayList = new ArrayList();
                for (Object obj5 : (List) obj) {
                    if (!((C9154R7) obj5).f38483a.f38554a.equals((String) obj2)) {
                        arrayList.add(obj5);
                    }
                }
                return AbstractC1147p.m2318d1(arrayList, new C9154R7((C9167T2) obj4, (String) obj3));
            case 17:
                C12476J c12476j2 = (C12476J) obj;
                if (!c12476j2.m19739e()) {
                    throw new C9126O5(c12476j2.f52603p);
                }
                AbstractC12477K abstractC12477K2 = c12476j2.f52606s;
                if (abstractC12477K2 == null || (mo2384l = abstractC12477K2.mo2384l()) == null) {
                    throw new IOException("Empty source catalogue");
                }
                if (mo2384l.mo6574j(2000001L)) {
                    throw new IOException("Source catalogue is too large");
                }
                JSONObject jSONObject2 = new JSONObject(mo2384l.mo6583v());
                C9263d5 c9263d52 = (C9263d5) obj2;
                C7047n c7047n = AbstractC9391q7.f39635a;
                JSONObject optJSONObject4 = jSONObject2.optJSONObject("mp4Data");
                JSONObject optJSONObject5 = (optJSONObject4 == null || (optJSONObject3 = optJSONObject4.optJSONObject("downloadInfo")) == null) ? null : optJSONObject3.optJSONObject("data");
                String str11 = c9263d52.f39042a;
                if (AbstractC5444k.m9023c(str11, "primeflix-downloads")) {
                    C1326d m7859A = AbstractC4759u.m7859A();
                    m7859A.addAll(AbstractC9391q7.m15621e(optJSONObject5 != null ? optJSONObject5.optJSONArray("downloads") : null));
                    JSONObject optJSONObject6 = jSONObject2.optJSONObject("mkvData");
                    m7859A.addAll(AbstractC9391q7.m15621e(optJSONObject6 != null ? optJSONObject6.optJSONArray("files") : null));
                    JSONObject optJSONObject7 = jSONObject2.optJSONObject("mkvV2Data");
                    if (optJSONObject7 != null) {
                        m7859A.add(optJSONObject7);
                    }
                    JSONObject optJSONObject8 = jSONObject2.optJSONObject("mkvV3Data");
                    if (optJSONObject8 != null) {
                        m7859A.add(optJSONObject8);
                    }
                    m15621e = AbstractC4759u.m7898t(m7859A);
                } else {
                    m15621e = AbstractC5444k.m9023c(str11, "1tube-downloads") ? AbstractC9391q7.m15621e(jSONObject2.optJSONArray("sources")) : AbstractC9391q7.m15621e(jSONObject2.optJSONArray("streams"));
                }
                C1326d m7859A2 = AbstractC4759u.m7859A();
                Iterator it2 = m15621e.iterator();
                while (it2.hasNext()) {
                    JSONObject jSONObject3 = (JSONObject) it2.next();
                    String optString = jSONObject3.optString("url");
                    AbstractC5444k.m9027g(optString, "optString(...)");
                    C12505z m15620d = AbstractC9391q7.m15620d(optString);
                    if (m15620d != null) {
                        JSONObject optJSONObject9 = jSONObject3.optJSONObject("behaviorHints");
                        if (AbstractC7056w.m12391I0(str11, "addon-", z8)) {
                            m15618b = AbstractC9391q7.m15618b(jSONObject3);
                            if (m15618b != null) {
                                if (optJSONObject9 != null || (r13 = optJSONObject9.optString("filename")) == null) {
                                    String optString2 = jSONObject3.optString("filename");
                                }
                                AbstractC5444k.m9025e(optString2);
                                String m12375x12 = AbstractC7049p.m12375x1('/', optString2, optString2);
                                m12375x1 = AbstractC7049p.m12375x1('\\', m12375x12, m12375x12);
                                String str12 = "";
                                if (AbstractC7049p.m12354c1(m12375x1)) {
                                    str2 = m12375x1;
                                } else {
                                    str2 = (String) AbstractC1147p.m2308T0(m15620d.f52737f);
                                    if (str2 == null) {
                                        str2 = "";
                                    }
                                }
                                C0911j c0911j = (C0911j) obj4;
                                String str13 = (String) obj3;
                                if (AbstractC7049p.m12354c1(m12375x1) || !AbstractC9391q7.f39638d.m12325e(str2)) {
                                    it = it2;
                                    break;
                                } else {
                                    List m2345h0 = AbstractC1148q.m2345h0(jSONObject3.optString("description"), jSONObject3.optString("title"));
                                    ArrayList arrayList2 = new ArrayList();
                                    for (Object obj6 : m2345h0) {
                                        Iterator it3 = it2;
                                        if (!AbstractC7049p.m12354c1((String) obj6)) {
                                            arrayList2.add(obj6);
                                        }
                                        it2 = it3;
                                    }
                                    it = it2;
                                    if (!arrayList2.isEmpty()) {
                                        int size = arrayList2.size();
                                        int i11 = 0;
                                        while (i11 < size) {
                                            Object obj7 = arrayList2.get(i11);
                                            i11++;
                                            int i12 = size;
                                            String str14 = (String) obj7;
                                            AbstractC5444k.m9025e(str14);
                                            if (AbstractC9391q7.m15619c(str14, c0911j, null)) {
                                                size = i12;
                                            } else {
                                                it2 = it;
                                                z8 = false;
                                            }
                                        }
                                    }
                                    if (str13 != null) {
                                        if (!arrayList2.isEmpty()) {
                                            int size2 = arrayList2.size();
                                            int i13 = 0;
                                            while (i13 < size2) {
                                                Object obj8 = arrayList2.get(i13);
                                                i13++;
                                                String str15 = (String) obj8;
                                                AbstractC5444k.m9025e(str15);
                                                if (AbstractC9391q7.m15619c(str15, c0911j, str13)) {
                                                }
                                            }
                                        }
                                        it2 = it;
                                        z8 = false;
                                    }
                                    JSONArray optJSONArray = jSONObject3.optJSONArray("subtitles");
                                    if (optJSONArray == null) {
                                        optJSONArray = optJSONObject5 != null ? optJSONObject5.optJSONArray("captions") : null;
                                    }
                                    C1326d m7859A3 = AbstractC4759u.m7859A();
                                    for (JSONObject jSONObject4 : AbstractC9391q7.m15621e(optJSONArray)) {
                                        String optString3 = jSONObject4.optString("url");
                                        AbstractC5444k.m9027g(optString3, "optString(...)");
                                        C12505z m15620d2 = AbstractC9391q7.m15620d(optString3);
                                        if (m15620d2 != null) {
                                            String optString4 = jSONObject4.optString("lang");
                                            if (AbstractC7049p.m12354c1(optString4)) {
                                                optString4 = jSONObject4.optString("lan");
                                            }
                                            AbstractC5444k.m9027g(optString4, "ifBlank(...)");
                                            String obj9 = AbstractC7049p.m12333E1(optString4).toString();
                                            String optString5 = jSONObject4.optString("lanName");
                                            if (AbstractC7049p.m12354c1(optString5)) {
                                                optString5 = AbstractC7049p.m12354c1(obj9) ? "Subtitle" : obj9;
                                            }
                                            m7859A3.add(new SubtitleItem(m15620d2.f52740i, optString5, obj9, (String) null, (String) null, (Map) null, 56, (AbstractC5439f) null));
                                        }
                                    }
                                    C1326d m7898t = AbstractC4759u.m7898t(m7859A3);
                                    String optString6 = jSONObject3.optString("quality");
                                    if (AbstractC7049p.m12354c1(optString6)) {
                                        int optInt = jSONObject3.optInt("resolution");
                                        Integer valueOf = Integer.valueOf(optInt);
                                        if (optInt <= 0) {
                                            valueOf = null;
                                        }
                                        if (valueOf != null) {
                                            optString6 = AbstractC0203L.m511l(valueOf.intValue(), "p");
                                            break;
                                        } else {
                                            optString6 = null;
                                            break;
                                        }
                                    }
                                    str12 = optString6;
                                    String str16 = !AbstractC7049p.m12354c1(str12) ? str12 : null;
                                    C9215Y5 c9215y53 = C9215Y5.f38841a;
                                    m7859A2.add(new C9230a2(new StreamItem(m15620d.f52740i, "", str16, C9215Y5.m15375m(jSONObject3, null), (String) m15618b.get("Referer"), false, null, null, null, m15618b, true, 0L, null, null, 14592, null), m7898t));
                                    it2 = it;
                                    z8 = false;
                                }
                            }
                        } else if (optJSONObject9 == null || (optJSONObject = optJSONObject9.optJSONObject("proxyHeaders")) == null || (optJSONObject2 = optJSONObject.optJSONObject("request")) == null || optJSONObject2.length() <= 0) {
                            m15618b = C1119A.f3913m;
                            if (optJSONObject9 != null) {
                            }
                            String optString22 = jSONObject3.optString("filename");
                            AbstractC5444k.m9025e(optString22);
                            String m12375x122 = AbstractC7049p.m12375x1('/', optString22, optString22);
                            m12375x1 = AbstractC7049p.m12375x1('\\', m12375x122, m12375x122);
                            String str122 = "";
                            if (AbstractC7049p.m12354c1(m12375x1)) {
                            }
                            C0911j c0911j2 = (C0911j) obj4;
                            String str132 = (String) obj3;
                            if (AbstractC7049p.m12354c1(m12375x1)) {
                            }
                            it = it2;
                        }
                    }
                }
                C1326d m7898t2 = AbstractC4759u.m7898t(m7859A2);
                HashSet hashSet = new HashSet();
                ArrayList arrayList3 = new ArrayList();
                ListIterator listIterator = m7898t2.listIterator(0);
                while (true) {
                    C1325c c1325c = (C1325c) listIterator;
                    if (!c1325c.hasNext()) {
                        return arrayList3;
                    }
                    Object next = c1325c.next();
                    if (hashSet.add(((C9230a2) next).f38902a.getUrl())) {
                        arrayList3.add(next);
                    }
                }
                break;
            case 18:
                InterfaceC0425y interfaceC0425y2 = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y2, "$this$LazyColumn");
                C9132P2 c9132p2 = (C9132P2) obj4;
                C9181U7 c9181u7 = (C9181U7) obj3;
                AbstractC0203L.m501b(interfaceC0425y2, null, new C6928a(new C9749S(c9132p2, c9181u7), true, -975439642), 3);
                AbstractC0203L.m501b(interfaceC0425y2, null, new C6928a(new C9925l0(c9181u7, c9132p2, (StreamItem) obj2), true, 76063517), 3);
                return c0900b;
            case 19:
                C10101e c10101e = (C10101e) obj;
                AbstractC5444k.m9028h(c10101e, "$this$drawWithCache");
                C9180U6 c9180u6 = (C9180U6) obj4;
                return c10101e.m16032a(new C10100d(new C7497c((C11363c) obj2, C2792A.m5118y(AbstractC1148q.m2345h0(new C10548x(c9180u6.f38628i), new C10548x(c9180u6.f38625f)), 0.0f, 0.0f, 14), AbstractC3487a.m6332g((int) C10336f.m16555e(c10101e.f43267m.mo2995c()), (int) C10336f.m16552b(c10101e.f43267m.mo2995c())), (InterfaceC5122Z) obj3), z8 ? 1 : 0));
            case 20:
                InterfaceC0425y interfaceC0425y3 = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y3, "$this$LazyRow");
                ArrayList arrayList4 = (ArrayList) obj4;
                int i14 = 7;
                interfaceC0425y3.mo988c(arrayList4.size(), new C8382d(new C9906j(19), i14, arrayList4), new C1012Z(20, arrayList4, false), new C6928a(new C4158j0(arrayList4, (EnumC9062H4) obj3, (InterfaceC5042c) obj2, i14), true, -632812321));
                return c0900b;
            case 21:
                C10516Y c10516y = (C10516Y) obj;
                AbstractC5444k.m9028h(c10516y, "$this$graphicsLayer");
                C11363c c11363c = (C11363c) obj4;
                c10516y.m16936s(((Number) c11363c.m18567d()).floatValue());
                c10516y.m16929k(((Number) c11363c.m18567d()).floatValue() / 46.0f);
                C11363c c11363c2 = (C11363c) obj3;
                c10516y.m16937u(C10336f.m16552b(c10516y.f44639D) * (-((Number) c11363c2.m18567d()).floatValue()) * 0.12f);
                c10516y.m16921a(1.0f - (((Number) c11363c2.m18567d()).floatValue() * 0.5f));
                float floatValue = (((Number) ((C11363c) obj2).m18567d()).floatValue() * 0.05f) + 1.0f;
                c10516y.m16930l(floatValue);
                c10516y.m16931m(floatValue);
                return c0900b;
            case 22:
                List list6 = (List) obj2;
                InterfaceC10742d interfaceC10742d = (InterfaceC10742d) obj;
                AbstractC5444k.m9028h(interfaceC10742d, "$this$Canvas");
                float m16554d = C10336f.m16554d(interfaceC10742d.mo2902c()) / 2.0f;
                AbstractC10303E.m16451e(interfaceC10742d, C10548x.f44714b, m16554d, 0L, null, 124);
                EnumC9062H4 enumC9062H4 = (EnumC9062H4) obj4;
                long j8 = enumC9062H4.f37949p.f38620a;
                float mo627y = m16554d - interfaceC10742d.mo627y(2);
                if (mo627y < 0.0f) {
                    mo627y = 0.0f;
                }
                AbstractC10303E.m16451e(interfaceC10742d, j8, mo627y, 0L, null, 124);
                C10334d c10334d = (C10334d) obj3;
                float max = Math.max(c10334d.m16543d(), c10334d.m16542c());
                if (max > 0.0f) {
                    float m16554d2 = (C10336f.m16554d(interfaceC10742d.mo2902c()) * 0.57f) / max;
                    C6491A mo2890C = interfaceC10742d.mo2890C();
                    long m11270B = mo2890C.m11270B();
                    mo2890C.m11306w().mo17011m();
                    try {
                        C0307x c0307x = (C0307x) mo2890C.f26214n;
                        C6491A c6491a = (C6491A) c0307x.f990n;
                        c0307x.m724P(C10333c.m16533f(AbstractC10102f.m16054b0(c6491a.m11270B())), C10333c.m16534g(AbstractC10102f.m16054b0(c6491a.m11270B())));
                        c0307x.m722N(m16554d2, m16554d2, 0L);
                        c0307x.m724P(-C10333c.m16533f(c10334d.m16541b()), -C10333c.m16534g(c10334d.m16541b()));
                        Iterator it4 = list6.iterator();
                        while (it4.hasNext()) {
                            AbstractC10303E.m16456j(interfaceC10742d, (InterfaceC10511T) it4.next(), enumC9062H4.f37949p.f38624e, null, 60);
                        }
                    } finally {
                        AbstractC10303E.m16438B(mo2890C, m11270B);
                    }
                }
                return c0900b;
            case 23:
                C1353I c1353i = (C1353I) obj;
                AbstractC5444k.m9028h(c1353i, "$this$drawWithContent");
                C10532h c10532h = (C10532h) ((InterfaceC5122Z) obj3).getValue();
                if (c10532h == null) {
                    C10849c c10849c = (C10849c) obj4;
                    AbstractC10303E.m16446J(c1353i, c10849c, new C0375m(c1353i, 1));
                    AbstractC10108l.m16121X(c1353i, c10849c);
                    ((C7703r) ((InterfaceC7701q) obj2)).m13344c0(c0900b);
                } else {
                    C10740b c10740b = c1353i.f4678m;
                    AbstractC10303E.m16452f(c1353i, c10532h, 0L, 0L, AbstractC3487a.m6332g(AbstractC5779a.m9570M(C10336f.m16555e(c10740b.f45701n.m11270B())), AbstractC5779a.m9570M(C10336f.m16552b(c10740b.f45701n.m11270B()))), 0.0f, null, 2, 494);
                }
                return c0900b;
            case 24:
                InterfaceC0425y interfaceC0425y4 = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y4, "$this$LazyRow");
                AbstractC0203L.m501b(interfaceC0425y4, null, new C6928a(new C7206H0(4, (InterfaceC5122Z) obj3), true, 1043813135), 3);
                List list7 = (List) ((InterfaceC5122Z) obj4).getValue();
                C9964p3 c9964p3 = C9964p3.f42621t;
                interfaceC0425y4.mo988c(list7.size(), new C7295r1(18, list7), new C7295r1(19, list7, false), new C6928a(new C9812Z(list7, (C9181U7) obj2, 3), true, -632812321));
                return c0900b;
            case 25:
                InterfaceC0425y interfaceC0425y5 = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y5, "$this$LazyRow");
                C4148g c4148g = (C4148g) obj3;
                List m2291C0 = ((EnumC2941u) obj4) == EnumC2941u.f10624p ? AbstractC1147p.m2291C0(c4148g.m7334c()) : c4148g.m7334c();
                interfaceC0425y5.mo988c(m2291C0.size(), new C8382d(new C6976W(23), i9, m2291C0), new C7295r1(21, m2291C0, false), new C6928a(new C4158j0(m2291C0, c4148g, (C4077H0) obj2, 9), true, -1091073711));
                return c0900b;
            case 26:
                Integer num3 = (Integer) obj;
                num3.getClass();
                C5359i2 c5359i2 = (C5359i2) obj4;
                if (c5359i2 != null) {
                    ((InterfaceC5122Z) obj3).setValue(new C0917p(c5359i2.f21756b, ((C5411w) obj2).f22018b, num3));
                }
                return c0900b;
            case 27:
                InterfaceC0425y interfaceC0425y6 = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y6, "$this$LazyRow");
                List list8 = AbstractC9674J4.f40847a;
                C5130d0 c5130d0 = (C5130d0) obj4;
                List m2332r1 = AbstractC1147p.m2332r1(new C6434f(c5130d0.m8389f(), c5130d0.m8389f() + 16, 1));
                interfaceC0425y6.mo988c(m2332r1.size(), new C7295r1(new C3906j3(12), m2332r1, 27), new C7295r1(28, m2332r1, false), new C6928a(new C9629E4(m2332r1, (C9181U7) obj2, (InterfaceC5122Z) obj3), true, -632812321));
                return c0900b;
            case 28:
                return m12537f(obj);
            default:
                C0911j c0911j3 = (C0911j) obj;
                AbstractC5444k.m9028h(c0911j3, "<destruct>");
                C9132P2 c9132p22 = (C9132P2) c0911j3.f3268m;
                if (AbstractC9802X7.m15987F(c9132p22, (EnumC9348m0) obj4, (EnumC9257d) obj3) && ((str3 = (String) obj2) == null || AbstractC9202X1.m15360a(str3, c9132p22))) {
                    z9 = true;
                }
                return Boolean.valueOf(z9);
        }
    }

    public /* synthetic */ C7267i0(Object obj, Object obj2, C5136g0 c5136g0, int i8) {
        this.f29544m = i8;
        this.f29545n = obj;
        this.f29547p = obj2;
        this.f29546o = c5136g0;
    }

    public /* synthetic */ C7267i0(Object obj, Object obj2, Object obj3, int i8) {
        this.f29544m = i8;
        this.f29546o = obj;
        this.f29545n = obj2;
        this.f29547p = obj3;
    }

    public /* synthetic */ C7267i0(Object obj, Object obj2, Object obj3, boolean z8, int i8) {
        this.f29544m = i8;
        this.f29546o = obj;
        this.f29547p = obj2;
        this.f29545n = obj3;
    }
}
