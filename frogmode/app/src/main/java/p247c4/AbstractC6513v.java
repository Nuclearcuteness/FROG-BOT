package p247c4;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import android.view.DragEvent;
import androidx.compose.animation.AbstractC6063a;
import androidx.compose.foundation.AbstractC6065a;
import androidx.compose.foundation.AbstractC6070f;
import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import androidx.compose.foundation.layout.C6076b;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.p231ui.graphics.AbstractC6096a;
import androidx.compose.p231ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.AbstractC6201Y;
import androidx.lifecycle.InterfaceC6210d0;
import androidx.lifecycle.InterfaceC6217j;
import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.Media;
import com.anilili.data.model.MediaTitle;
import com.anilili.p250ui.adaptive.AbstractC6567a;
import com.google.android.gms.internal.cast.AbstractC6581D;
import com.google.android.gms.internal.cast.AbstractC6611K1;
import com.google.android.gms.internal.cast.AbstractC6689e;
import com.google.android.gms.internal.cast.C6587E1;
import com.google.android.gms.internal.cast.C6607J1;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import p008B.AbstractC0200J0;
import p008B.AbstractC0203L;
import p008B.AbstractC0240l;
import p008B.AbstractC0254s;
import p008B.AbstractC0261v0;
import p008B.AbstractC0266y;
import p008B.C0181A;
import p008B.C0194G0;
import p008B.C0222c;
import p008B.C0230g;
import p008B.C0253r0;
import p008B.C0265x0;
import p017C.AbstractC0400M;
import p017C.C0396I;
import p017C.InterfaceC0425y;
import p039E4.C0799B;
import p039E4.C0812O;
import p039E4.C0862x;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p044F0.C1029i;
import p044F0.InterfaceC0997J;
import p047F3.C1065d;
import p047F3.C1079r;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.C1120B;
import p050F6.C1134c;
import p050F6.C1157z;
import p059G6.C1332j;
import p062H0.C1386i;
import p062H0.C1388j;
import p062H0.C1390k;
import p062H0.InterfaceC1392l;
import p066H4.C1456i;
import p066H4.C1466s;
import p066H4.InterfaceC1459l;
import p068H7.C1497g;
import p069I.AbstractC1523g;
import p069I.C1522f;
import p070I0.AbstractC1652w0;
import p070I0.InterfaceC1599e1;
import p078J.AbstractC1863j;
import p085J7.AbstractC1965l;
import p091K4.C1995A1;
import p100L4.C2880c2;
import p100L4.C2889f;
import p100L4.EnumC2941u;
import p106M1.C2996a;
import p109M4.C3016L;
import p109M4.C3018N;
import p109M4.C3034c;
import p109M4.C3057n0;
import p114N1.AbstractC3166b;
import p119N6.C3208b;
import p121O0.AbstractC3225m;
import p121O0.C3220h;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p129P.AbstractC3489c;
import p133P4.C3510a;
import p133P4.C3529t;
import p133P4.C3531v;
import p133P4.InterfaceC3532w;
import p137Q0.C3617M;
import p141Q4.AbstractC3682f;
import p141Q4.AbstractC3692p;
import p141Q4.C3679c;
import p141Q4.C3693q;
import p141Q4.C3699w;
import p150R4.C3830T0;
import p150R4.C3859a1;
import p150R4.C3870c2;
import p150R4.C3901i3;
import p150R4.C3922n;
import p150R4.C3933p0;
import p150R4.C3934p1;
import p150R4.C3939q1;
import p150R4.C3943r0;
import p150R4.C3953t0;
import p150R4.C3958u0;
import p150R4.C3963v0;
import p150R4.C3964v1;
import p150R4.C3974x1;
import p153R7.AbstractC4002a;
import p159S4.AbstractC4069E1;
import p159S4.AbstractC4092M0;
import p159S4.C4077H0;
import p159S4.C4079I;
import p159S4.C4097O;
import p159S4.C4148g;
import p162T.AbstractC4219B0;
import p162T.AbstractC4237E3;
import p162T.AbstractC4239F0;
import p162T.AbstractC4277M3;
import p162T.AbstractC4352e2;
import p162T.AbstractC4365h0;
import p162T.AbstractC4380k0;
import p162T.C4272L3;
import p162T.C4370i0;
import p162T.C4417r2;
import p167T4.AbstractC4537L;
import p167T4.AbstractC4582z;
import p167T4.C4565i;
import p167T4.C4566j;
import p174U3.AbstractC4759u;
import p175U4.C4772H;
import p175U4.C4801z;
import p176U5.AbstractC4802a;
import p180V0.C4871t;
import p181V1.AbstractC4881d;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.AbstractC5157r;
import p188W.C5112U;
import p188W.C5130d0;
import p188W.C5144k0;
import p188W.C5145l;
import p188W.C5154p0;
import p188W.C5155q;
import p188W.C5171y;
import p188W.InterfaceC5122Z;
import p188W.InterfaceC5142j0;
import p189W0.C5179E;
import p190W1.C5213a;
import p193W4.C5274J;
import p193W4.C5359i2;
import p193W4.C5370l1;
import p193W4.C5371l2;
import p193W4.C5399s2;
import p193W4.C5411w;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5458y;
import p199X1.AbstractC5617G;
import p199X1.AbstractC5619b;
import p210Y3.C5755l;
import p211Y4.C5772o;
import p213Y6.AbstractC5779a;
import p225a2.C5889m;
import p228a5.C5965X;
import p239b5.C6352C;
import p239b5.C6364O;
import p239b5.C6371W;
import p241b7.C6433e;
import p241b7.C6434f;
import p244c1.C6454i;
import p260e.C6922j;
import p261e0.AbstractC6929b;
import p261e0.C6928a;
import p264e5.C6946B;
import p264e5.C6971Q;
import p264e5.C6976W;
import p266e7.AbstractC7049p;
import p273f5.C7206H0;
import p273f5.C7242a;
import p273f5.C7245b;
import p273f5.C7248c;
import p273f5.C7251d;
import p273f5.C7254e;
import p273f5.C7257f;
import p273f5.C7260g;
import p273f5.C7263h;
import p273f5.C7267i0;
import p273f5.C7272k;
import p273f5.C7295r1;
import p281g4.C7494k;
import p282g5.AbstractC7504j;
import p285h.C7521b;
import p290h4.AbstractC7585p;
import p293h7.AbstractC7719z;
import p295i0.AbstractC7739r;
import p295i0.C7723b;
import p295i0.C7729h;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC8260w;
import p300i5.C7854G;
import p300i5.C7877I2;
import p300i5.C7930N5;
import p300i5.C8103g2;
import p300i5.C8223s2;
import p300i5.EnumC8040a;
import p300i5.EnumC8233t2;
import p301i6.C8364s0;
import p302i7.C8382d;
import p316k1.AbstractC8970b;
import p317k2.AbstractC8984m;
import p317k2.C8973b;
import p317k2.C8981j;
import p320k5.AbstractC9433v4;
import p320k5.AbstractC9460y4;
import p320k5.C9038E7;
import p320k5.C9071I4;
import p320k5.C9132P2;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p320k5.C9295g7;
import p320k5.C9402s0;
import p320k5.C9424u4;
import p320k5.C9442w4;
import p320k5.EnumC9062H4;
import p322k7.AbstractC9502Z;
import p322k7.InterfaceC9517h;
import p329l5.AbstractC9778V1;
import p329l5.AbstractC9820Z7;
import p329l5.C10000t3;
import p329l5.C10009u3;
import p329l5.C10018v3;
import p329l5.C10027w3;
import p329l5.C10045y3;
import p329l5.C9592A3;
import p329l5.C9615D;
import p329l5.C9622D6;
import p329l5.C9640F6;
import p329l5.C9703M6;
import p329l5.C9837b5;
import p329l5.C9897i;
import p329l5.C9915k;
import p333m0.AbstractC10102f;
import p333m0.C10100d;
import p340m7.C10207e;
import p342n0.C10257p;
import p342n0.InterfaceC10248g;
import p349o.AbstractC10303E;
import p359p0.AbstractC10513V;
import p359p0.C10525d0;
import p359p0.C10548x;
import p360p1.ExecutorC10553c;
import p380r4.C10781h;
import p389s4.C10886h;
import p389s4.EnumC10885g;
import p395t2.AbstractC10980c;
import p399u.AbstractC11155I;
import p399u.C11147A;
import p399u.C11160N;
import p399u.C11161O;
import p399u.C11162P;
import p399u.C11167V;
import p399u.C11179d0;
import p399u.C11183f0;
import p407v.AbstractC11344K0;
import p407v.AbstractC11365d;
import p408v0.AbstractC11418H;
import p408v0.C11427f;
import p408v0.C11428g;
import p412v4.AbstractC11539e;
import p437y4.C12186a;
import p437y4.C12201f;
import p442z0.AbstractC12295c;

/* renamed from: c4.v */
/* loaded from: classes3.dex */
public abstract class AbstractC6513v {
    /* renamed from: A */
    public static File m11396A(Context context, String str) {
        Object m7903z;
        AbstractC5444k.m9028h(context, "context");
        File file = new File(new File(context.getApplicationContext().getFilesDir(), "metadata-override"), str);
        if (!file.isFile() || file.length() == 0) {
            return null;
        }
        long lastModified = file.lastModified();
        try {
            m7903z = Long.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).lastUpdateTime);
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m7903z instanceof C0913l) {
            m7903z = 0L;
        }
        if (lastModified >= ((Number) m7903z).longValue()) {
            return file;
        }
        return null;
    }

    /* renamed from: B */
    public static C5889m m11397B(int i8) {
        String str = AbstractC5617G.f22445a;
        Locale locale = Locale.US;
        return new C5889m(Uri.parse("rtp://0.0.0.0:" + i8));
    }

    /* renamed from: C */
    public static final long m11398C(C5179E c5179e) {
        DragEvent dragEvent = (DragEvent) c5179e.f20878n;
        return AbstractC10102f.m16042I(dragEvent.getX(), dragEvent.getY());
    }

    /* renamed from: D */
    public static final InterfaceC9517h m11399D(C6516y c6516y, AbstractC7719z abstractC7719z, String str) {
        AbstractC5444k.m9028h(c6516y, "<this>");
        AbstractC5444k.m9028h(abstractC7719z, "dispatcher");
        AbstractC5444k.m9028h(str, "name");
        C1079r m2161c = C1079r.m2161c(1, "SELECT id, state, output, run_attempt_count, generation, required_network_type, required_network_request, requires_charging, requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        m2161c.mo2166h(1, str);
        CallableC6498g callableC6498g = new CallableC6498g(c6516y, m2161c, 1);
        return AbstractC9502Z.m15760n(AbstractC9502Z.m15754h(new C6512u(new C5755l(new C1065d(true, c6516y.f26307a, new String[]{"WorkTag", "WorkProgress", "workspec", "workname"}, callableC6498g, null)), 0)), abstractC7719z);
    }

    /* renamed from: E */
    public static String m11400E(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb = new StringBuilder(str2.length() + str.length());
        for (int i8 = 0; i8 < str.length(); i8++) {
            sb.append(str.charAt(i8));
            if (str2.length() > i8) {
                sb.append(str2.charAt(i8));
            }
        }
        return sb.toString();
    }

    /* renamed from: F */
    public static EnumC8233t2 m11401F(long j8, long j9, Long l8, Long l9) {
        if (j9 <= 0 || j8 < 0) {
            return EnumC8233t2.f35321o;
        }
        long j10 = j9 - j8;
        if (0 > j10 || j10 > 30000) {
            return EnumC8233t2.f35321o;
        }
        if (!AbstractC6689e.m11951T(j9, l8, l9)) {
            return EnumC8233t2.f35320n;
        }
        AbstractC5444k.m9025e(l9);
        return (j8 >= l9.longValue() || j10 <= 5000) ? EnumC8233t2.f35319m : EnumC8233t2.f35321o;
    }

    /* renamed from: G */
    public static Object m11402G(Context context, String str, InterfaceC5042c interfaceC5042c) {
        Object m7903z;
        AbstractC5444k.m9028h(context, "context");
        File m11396A = m11396A(context, str);
        if (m11396A != null) {
            try {
                FileInputStream fileInputStream = new FileInputStream(m11396A);
                try {
                    m7903z = interfaceC5042c.mo350c(fileInputStream);
                    fileInputStream.close();
                } finally {
                }
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            if (!(m7903z instanceof C0913l)) {
                return m7903z;
            }
            Throwable m1988a = C0914m.m1988a(m7903z);
            if (m1988a != null) {
                C3057n0.f11008a.m5419t("Downloaded " + str + " unreadable; using the bundled copy", m1988a);
            }
        }
        InputStream open = context.getAssets().open(str);
        AbstractC5444k.m9027g(open, "open(...)");
        try {
            Object mo350c = interfaceC5042c.mo350c(open);
            open.close();
            return mo350c;
        } finally {
        }
    }

    /* renamed from: H */
    public static final InterfaceC5040a m11403H(InterfaceC5042c interfaceC5042c, C5155q c5155q) {
        AbstractC5444k.m9028h(interfaceC5042c, "onProblem");
        c5155q.m8506Y(-1108173181);
        Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
        Object m8497O = c5155q.m8497O();
        C5112U c5112u = C5145l.f20694a;
        if (m8497O == c5112u) {
            m8497O = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q), c5155q);
        }
        C10207e c10207e = ((C5171y) m8497O).f20858m;
        C7521b c7521b = new C7521b(4);
        c5155q.m8506Y(-1746271574);
        boolean m8524i = c5155q.m8524i(c10207e) | c5155q.m8524i(context) | c5155q.m8520g(interfaceC5042c);
        Object m8497O2 = c5155q.m8497O();
        if (m8524i || m8497O2 == c5112u) {
            m8497O2 = new C3510a(c10207e, context, interfaceC5042c, 24);
            c5155q.m8525i0(m8497O2);
        }
        c5155q.m8536q(false);
        C6922j m6382Y = AbstractC3488b.m6382Y(c7521b, (InterfaceC5042c) m8497O2, c5155q, 0);
        c5155q.m8506Y(-1633490746);
        boolean m8524i2 = c5155q.m8524i(m6382Y) | c5155q.m8520g(interfaceC5042c);
        Object m8497O3 = c5155q.m8497O();
        if (m8524i2 || m8497O3 == c5112u) {
            m8497O3 = new C6971Q(m6382Y, 5, interfaceC5042c);
            c5155q.m8525i0(m8497O3);
        }
        InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O3;
        c5155q.m8536q(false);
        c5155q.m8536q(false);
        return interfaceC5040a;
    }

    /* renamed from: I */
    public static void m11404I(C5213a c5213a) {
        c5213a.f20973k = -3.4028235E38f;
        c5213a.f20972j = Integer.MIN_VALUE;
        CharSequence charSequence = c5213a.f20963a;
        if (charSequence instanceof Spanned) {
            if (!(charSequence instanceof Spannable)) {
                c5213a.f20963a = SpannableString.valueOf(charSequence);
                c5213a.f20964b = null;
            }
            CharSequence charSequence2 = c5213a.f20963a;
            charSequence2.getClass();
            Spannable spannable = (Spannable) charSequence2;
            for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
                if ((obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan)) {
                    spannable.removeSpan(obj);
                }
            }
        }
    }

    /* renamed from: J */
    public static float m11405J(int i8, float f8, int i9, int i10) {
        float f9;
        if (f8 == -3.4028235E38f) {
            return -3.4028235E38f;
        }
        if (i8 == 0) {
            f9 = i10;
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    return -3.4028235E38f;
                }
                return f8;
            }
            f9 = i9;
        }
        return f8 * f9;
    }

    /* renamed from: a */
    public static final void m11406a(InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8) {
        AbstractC5444k.m9028h(interfaceC5040a, "onDismiss");
        c5155q.m8509a0(1946013279);
        if ((i8 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = AbstractC5157r.m8564S(null, C5112U.f20651r);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
            c5155q.m8536q(false);
            C7272k c7272k = (C7272k) interfaceC5122Z.getValue();
            if (c7272k == null) {
                Object m506g = AbstractC0203L.m506g(213224305, 5004770, c5155q);
                if (m506g == c5112u) {
                    m506g = new C6371W(7, interfaceC5122Z);
                    c5155q.m8525i0(m506g);
                }
                c5155q.m8536q(false);
                m11411f((InterfaceC5042c) m506g, interfaceC5040a, c5155q, 54);
                c5155q.m8536q(false);
            } else {
                Object m506g2 = AbstractC0203L.m506g(213312035, 5004770, c5155q);
                if (m506g2 == c5112u) {
                    m506g2 = new C6946B(6, interfaceC5122Z);
                    c5155q.m8525i0(m506g2);
                }
                c5155q.m8536q(false);
                m11408c(c7272k, (InterfaceC5040a) m506g2, interfaceC5040a, c5155q, 432);
                c5155q.m8536q(false);
            }
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C6364O(i8, 3, interfaceC5040a);
        }
    }

    /* renamed from: b */
    public static final void m11407b(int i8, InterfaceC5040a interfaceC5040a, C5155q c5155q, InterfaceC7738q interfaceC7738q, String str, boolean z8) {
        int i9;
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-1547119515);
        int i10 = i8 | (c5155q2.m8520g(str) ? 4 : 2) | (c5155q2.m8522h(z8) ? 32 : 16) | (c5155q.m8520g(interfaceC7738q) ? 256 : 128) | (c5155q2.m8524i(interfaceC5040a) ? 2048 : 1024);
        if ((i10 & 1171) == 1170 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            InterfaceC7738q interfaceC7738q2 = C7735n.f31624m;
            C9180U6 c9180u6 = (C9180U6) c5155q2.m8530l(AbstractC9778V1.f41423a);
            InterfaceC7738q m15964z = AbstractC9778V1.m15964z(interfaceC7738q, c9180u6, 8, z8 ? C10548x.m17061c(0.12f, c9180u6.f38620a) : c9180u6.f38627h, z8 ? C10548x.m17061c(0.7f, c9180u6.f38620a) : c9180u6.f38629j, z8, false, 224);
            if (interfaceC5040a != null) {
                i9 = i10;
                interfaceC7738q2 = AbstractC6065a.m10179e(interfaceC7738q2, false, null, null, interfaceC5040a, 7);
            } else {
                i9 = i10;
            }
            InterfaceC7738q m10198i = AbstractC6075a.m10198i(m15964z.mo483j(interfaceC7738q2), 10, 9);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
            int i11 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10198i);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m587e);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            AbstractC4237E3.m7395b(str, null, z8 ? c9180u6.f38620a : c9180u6.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, null, C3617M.m6723a(AbstractC9820Z7.f41710i, 0L, AbstractC3488b.m6368I(10), null, null, 0L, null, null, 0, 0L, null, 16777213), c5155q, i9 & 14, 3072, 57338);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4566j(str, z8, interfaceC7738q, interfaceC5040a, i8);
        }
    }

    /* renamed from: c */
    public static final void m11408c(C7272k c7272k, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, C5155q c5155q, int i8) {
        int i9;
        c5155q.m8509a0(-746754932);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8520g(c7272k) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8524i(interfaceC5040a) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q.m8524i(interfaceC5040a2) ? 256 : 128;
        }
        int i10 = i9;
        if ((i10 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C3679c c3679c = (C3679c) c5155q.m8530l(AbstractC3682f.f13371a);
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C2880c2.f10311r1, c5155q);
            Integer valueOf = Integer.valueOf(c7272k.f29558a);
            c5155q.m8506Y(5004770);
            boolean z8 = (i10 & 14) == 4;
            Object m8497O = c5155q.m8497O();
            if (z8 || m8497O == C5145l.f20694a) {
                m8497O = new C7248c(c7272k, null);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC4582z.m7608g(interfaceC5040a, null, false, AbstractC6929b.m12224b(1403543806, new C3958u0(c7272k, interfaceC5040a2, 4), c5155q), AbstractC6929b.m12224b(-418614005, new C3963v0(5, interfaceC5040a), c5155q), null, AbstractC6929b.m12224b(-959043511, new C7245b(interfaceC5040a, c3679c.m6847i() ? 3 : 2, AbstractC5157r.m8567V(null, valueOf, (InterfaceC5044e) m8497O, c5155q, 6), c7272k, interfaceC5040a2, m8606z), c5155q), c5155q, ((i10 >> 3) & 14) | 1600512, 38);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3922n((Object) c7272k, interfaceC5040a, (Object) interfaceC5040a2, i8, 15);
        }
    }

    /* renamed from: d */
    public static final void m11409d(C12186a c12186a, boolean z8, boolean z9, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-2071947785);
        int i9 = i8 | (c5155q2.m8520g(c12186a) ? 4 : 2) | (c5155q2.m8522h(z8) ? 32 : 16) | (c5155q2.m8522h(z9) ? 256 : 128) | (c5155q2.m8524i(interfaceC5040a) ? 2048 : 1024) | (c5155q2.m8520g(interfaceC7738q) ? 16384 : 8192);
        if ((i9 & 9363) == 9362 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            C7735n c7735n = C7735n.f31624m;
            C1522f m3266b = AbstractC1523g.m3266b(10);
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC3682f.m6850c(AbstractC4537L.m7594l(AbstractC6075a.m10193d(interfaceC7738q, 1.7777778f), z9), m3266b, 0.0f, c5155q2, 0, 6), m3266b), AbstractC7504j.m13026d(c5155q2), AbstractC10513V.f44630a);
            c5155q2.m8506Y(1723021394);
            InterfaceC7738q m16044K = z8 ? AbstractC10102f.m16044K(c7735n, 2, ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16768a, m3266b) : c7735n;
            c5155q2.m8536q(false);
            InterfaceC7738q m10179e = AbstractC6065a.m10179e(m10176b.mo483j(m16044K), false, null, new C3220h(0), interfaceC5040a, 3);
            c5155q2.m8506Y(5004770);
            boolean z10 = (i9 & 14) == 4;
            Object m8497O = c5155q2.m8497O();
            if (z10 || m8497O == C5145l.f20694a) {
                m8497O = new C5370l1(7, c12186a);
                c5155q2.m8525i0(m8497O);
            }
            c5155q2.m8536q(false);
            InterfaceC7738q m5612a = AbstractC3225m.m5612a(m10179e, false, (InterfaceC5042c) m8497O);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
            int i10 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m5612a);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m587e);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            C6076b c6076b = C6076b.f24403a;
            AbstractC7585p.m13184c(c12186a.f51428b, null, AbstractC6079e.f24408c, null, C1029i.f3679a, c5155q, 1573296, 4024);
            float f8 = 6;
            AbstractC4237E3.m7395b(z8 ? "In use" : c12186a.f51429c, AbstractC6075a.m10198i(AbstractC6065a.m10176b(AbstractC6075a.m10197h(c6076b.mo590a(c7735n, C7723b.f31605s), f8), C10548x.m17061c(0.62f, C10548x.f44714b), AbstractC1523g.m3266b(5)), f8, 2), C10548x.f44717e, 0L, C4871t.f19474u, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16154o, c5155q, 196992, 0, 65496);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C7242a(c12186a, z8, z9, interfaceC5040a, interfaceC7738q, i8);
        }
    }

    /* renamed from: e */
    public static final void m11410e(String str, C5155q c5155q, int i8) {
        String str2;
        C5155q c5155q2;
        c5155q.m8509a0(1748199019);
        int i9 = (c5155q.m8520g(str) ? 4 : 2) | i8;
        if ((i9 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
            str2 = str;
            c5155q2 = c5155q;
        } else {
            str2 = str;
            c5155q2 = c5155q;
            AbstractC7585p.m13184c(str2, null, AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC6079e.m10222m(C7735n.f31624m, 30, 42), AbstractC1523g.m3266b(5)), AbstractC7504j.m13026d(c5155q), AbstractC10513V.f44630a), null, C1029i.f3679a, c5155q2, (i9 & 14) | 1572912, 4024);
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3870c2(i8, 8, str2);
        }
    }

    /* renamed from: f */
    public static final void m11411f(InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8) {
        InterfaceC5042c interfaceC5042c2;
        InterfaceC5040a interfaceC5040a2;
        c5155q.m8509a0(1414187108);
        int i9 = (i8 & 6) == 0 ? (c5155q.m8524i(interfaceC5042c) ? 4 : 2) | i8 : i8;
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8524i(interfaceC5040a) ? 32 : 16;
        }
        int i10 = i9;
        if ((i10 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
            interfaceC5042c2 = interfaceC5042c;
            interfaceC5040a2 = interfaceC5040a;
        } else {
            C3679c c3679c = (C3679c) c5155q.m8530l(AbstractC3682f.f13371a);
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8497O == obj) {
                m8497O = AbstractC5157r.m8564S("", C5112U.f20651r);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
            c5155q.m8536q(false);
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(C0812O.f2922j, c5155q);
            Object obj2 = (List) m8606z.getValue();
            c5155q.m8506Y(5004770);
            boolean m8520g = c5155q.m8520g(obj2);
            Object m8497O2 = c5155q.m8497O();
            Object obj3 = m8497O2;
            if (m8520g || m8497O2 == obj) {
                List m2324j1 = AbstractC1147p.m2324j1((List) m8606z.getValue(), new C7254e(0));
                HashSet hashSet = new HashSet();
                ArrayList arrayList = new ArrayList();
                for (Object obj4 : m2324j1) {
                    if (hashSet.add(Integer.valueOf(((C0799B) obj4).f2861a))) {
                        arrayList.add(obj4);
                    }
                }
                List<C0799B> m2326l1 = AbstractC1147p.m2326l1(arrayList, 6);
                ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(m2326l1, 10));
                for (C0799B c0799b : m2326l1) {
                    arrayList2.add(new C7272k(c0799b.f2862b, c0799b.f2861a, c0799b.f2863c));
                }
                c5155q.m8525i0(arrayList2);
                obj3 = arrayList2;
            }
            List list = (List) obj3;
            c5155q.m8536q(false);
            C1157z c1157z = C1157z.f3959m;
            c5155q.m8506Y(1849434622);
            Object m8497O3 = c5155q.m8497O();
            if (m8497O3 == obj) {
                m8497O3 = new C7260g(2, null);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            InterfaceC5122Z m8566U = AbstractC5157r.m8566U((InterfaceC5044e) m8497O3, c5155q, c1157z);
            String str = (String) interfaceC5122Z.getValue();
            c5155q.m8506Y(5004770);
            Object m8497O4 = c5155q.m8497O();
            if (m8497O4 == obj) {
                m8497O4 = new C7257f(interfaceC5122Z, null);
                c5155q.m8525i0(m8497O4);
            }
            c5155q.m8536q(false);
            InterfaceC5122Z m8567V = AbstractC5157r.m8567V(c1157z, str, (InterfaceC5044e) m8497O4, c5155q, 6);
            C3699w m11594a = AbstractC6567a.m11594a(c5155q);
            c5155q.m8506Y(1849434622);
            Object m8497O5 = c5155q.m8497O();
            if (m8497O5 == obj) {
                m8497O5 = AbstractC0203L.m520u(c5155q);
            }
            c5155q.m8536q(false);
            C6928a m12224b = AbstractC6929b.m12224b(316443734, new C7251d(0, interfaceC5040a), c5155q);
            C6928a m12224b2 = AbstractC6929b.m12224b(1916865315, new C3963v0(6, interfaceC5040a), c5155q);
            C3830T0 c3830t0 = new C3830T0(c3679c, m11594a, list, interfaceC5122Z, (C10257p) m8497O5, m8567V, interfaceC5042c, m8566U);
            interfaceC5042c2 = interfaceC5042c;
            interfaceC5040a2 = interfaceC5040a;
            AbstractC4582z.m7608g(interfaceC5040a2, null, false, m12224b, m12224b2, null, AbstractC6929b.m12224b(1332093665, c3830t0, c5155q), c5155q, ((i10 >> 3) & 14) | 1600512, 38);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3939q1(interfaceC5042c2, interfaceC5040a2, i8, 9);
        }
    }

    /* renamed from: g */
    public static final void m11412g(C9181U7 c9181u7, List list, C5155q c5155q, int i8) {
        C5155q c5155q2 = c5155q;
        c5155q2.m8509a0(-665397087);
        int i9 = (c5155q2.m8520g(c9181u7) ? 4 : 2) | i8 | (c5155q2.m8524i(list) ? 32 : 16);
        if ((i9 & 19) == 18 && c5155q2.m8487E()) {
            c5155q2.m8500S();
        } else {
            if (list.isEmpty()) {
                C5154p0 m8541v = c5155q2.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new C9622D6(c9181u7, list, i8, 0);
                    return;
                }
                return;
            }
            C9180U6 c9180u6 = (C9180U6) c5155q2.m8530l(AbstractC9778V1.f41423a);
            C7735n c7735n = C7735n.f31624m;
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q2, 0);
            int i10 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, c7735n);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q2, m591a);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q2, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q2, i10, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q2, m13360c);
            AbstractC9778V1.m15956r("Cast", null, null, c5155q2, 6, 14);
            AbstractC4759u.m7893n(c5155q2, AbstractC6079e.m10216g(c7735n, 8));
            C0253r0 m10190a = AbstractC6075a.m10190a(2, 16);
            C0230g m577h = AbstractC0240l.m577h(10);
            c5155q2.m8506Y(-1746271574);
            boolean m8524i = c5155q2.m8524i(list) | ((i9 & 14) == 4) | c5155q2.m8520g(c9180u6);
            Object m8497O = c5155q2.m8497O();
            if (m8524i || m8497O == C5145l.f20694a) {
                m8497O = new C7267i0(list, c9181u7, c9180u6, 28);
                c5155q2.m8525i0(m8497O);
            }
            c5155q2.m8536q(false);
            AbstractC12295c.m19527d(null, null, m10190a, false, m577h, null, null, false, (InterfaceC5042c) m8497O, c5155q, 24960, 235);
            c5155q2 = c5155q;
            c5155q2.m8536q(true);
        }
        C5154p0 m8541v2 = c5155q2.m8541v();
        if (m8541v2 != null) {
            m8541v2.f20721d = new C9622D6(c9181u7, list, i8, 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0073  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11413h(String str, InterfaceC5042c interfaceC5042c, int i8, String str2, C5155q c5155q, int i9, int i10) {
        String str3;
        int i11;
        int i12;
        C1386i c1386i;
        C9180U6 c9180u6;
        C7735n c7735n;
        String str4;
        int i13;
        boolean z8;
        String str5;
        InterfaceC5042c interfaceC5042c2;
        String str6;
        int i14;
        boolean z9;
        String str7;
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(str, "query");
        AbstractC5444k.m9028h(interfaceC5042c, "onQueryChange");
        c5155q2.m8509a0(-1854063624);
        int i15 = (c5155q2.m8520g(str) ? 4 : 2) | i9 | (c5155q2.m8524i(interfaceC5042c) ? 32 : 16) | (c5155q2.m8516e(i8) ? 256 : 128);
        int i16 = i10 & 8;
        if (i16 != 0) {
            i15 |= 3072;
        } else if ((i9 & 3072) == 0) {
            str3 = str2;
            i15 |= c5155q2.m8520g(str3) ? 2048 : 1024;
            i11 = i15;
            if ((i11 & 1171) == 1170 || !c5155q2.m8487E()) {
                String str8 = i16 == 0 ? "episode" : str3;
                C9180U6 c9180u62 = (C9180U6) c5155q2.m8530l(AbstractC9778V1.f41423a);
                C7735n c7735n2 = C7735n.f31624m;
                float f8 = 20;
                InterfaceC7738q m10218i = AbstractC6079e.m10218i(AbstractC6075a.m10199j(AbstractC9778V1.m15964z(AbstractC6075a.m10199j(AbstractC6079e.m10214e(c7735n2, 1.0f), f8, 0.0f, 2), c9180u62, 10, c9180u62.f38628i, c9180u62.f38629j, !AbstractC7049p.m12354c1(str), false, 224), 13, 0.0f, 2), 48, 0.0f, 2);
                C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q2, 48);
                i12 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n = c5155q2.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10218i);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j = C1390k.f4891b;
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8531l0();
                } else {
                    c5155q2.m8532m(c1388j);
                }
                C1386i c1386i2 = C1390k.f4895f;
                AbstractC5157r.m8579d0(c1386i2, c5155q2, m589b);
                C1386i c1386i3 = C1390k.f4894e;
                AbstractC5157r.m8579d0(c1386i3, c5155q2, m8533n);
                c1386i = C1390k.f4896g;
                if (!c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i12))) {
                    AbstractC10303E.m16437A(i12, c5155q2, i12, c1386i);
                }
                C1386i c1386i4 = C1390k.f4893d;
                AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c);
                String str9 = str8;
                AbstractC4239F0.m7398b(AbstractC3489c.m6448a0(), null, AbstractC6079e.m10221l(c7735n2, 19), c9180u62.f38620a, c5155q2, 432, 0);
                AbstractC4759u.m7893n(c5155q2, AbstractC6079e.m10225p(c7735n2, 9));
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
                }
                LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true);
                InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31599m, false);
                int i17 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, layoutWeightElement);
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8532m(c1388j);
                } else {
                    c5155q2.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i2, c5155q2, m587e);
                AbstractC5157r.m8579d0(c1386i3, c5155q2, m8533n2);
                if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i17))) {
                    AbstractC10303E.m16437A(i17, c5155q2, i17, c1386i);
                }
                AbstractC5157r.m8579d0(c1386i4, c5155q2, m13360c2);
                c5155q2.m8506Y(1165912502);
                if (AbstractC7049p.m12354c1(str)) {
                    str4 = str9;
                    i13 = i11;
                    c9180u6 = c9180u62;
                    c7735n = c7735n2;
                    z8 = false;
                    AbstractC4237E3.m7395b(AbstractC5147m.m8443n("Jump to ", str9, " or search title"), null, c9180u62.f38631l, 0L, null, null, 0L, null, 0L, 0, false, 1, 0, null, AbstractC9820Z7.f41706e, c5155q, 0, 1575936, 57338);
                    c5155q2 = c5155q;
                } else {
                    c9180u6 = c9180u62;
                    c7735n = c7735n2;
                    str4 = str9;
                    i13 = i11;
                    z8 = false;
                    c5155q2 = c5155q2;
                }
                c5155q2.m8536q(z8);
                InterfaceC7738q m10214e = AbstractC6079e.m10214e(c7735n, 1.0f);
                c5155q2.m8506Y(5004770);
                int i18 = i13;
                boolean z10 = (i18 & 7168) == 2048;
                Object m8497O = c5155q2.m8497O();
                C5112U c5112u = C5145l.f20694a;
                if (z10 || m8497O == c5112u) {
                    str5 = str4;
                    m8497O = new C9615D(str5, 2);
                    c5155q2.m8525i0(m8497O);
                } else {
                    str5 = str4;
                }
                c5155q2.m8536q(z8);
                InterfaceC7738q m5612a = AbstractC3225m.m5612a(m10214e, z8, (InterfaceC5042c) m8497O);
                C9180U6 c9180u63 = c9180u6;
                String str10 = str5;
                int i19 = (i18 & 14) | 100663296;
                int i20 = i18 & 112;
                C7735n c7735n3 = c7735n;
                AbstractC1863j.m3925a(str, interfaceC5042c, m5612a, false, C3617M.m6723a(AbstractC9820Z7.f41706e, c9180u63.f38630k, 0L, null, null, 0L, null, null, 0, 0L, null, 16777214), null, null, true, 0, 0, null, null, null, new C10525d0(c9180u63.f38620a), null, c5155q2, i19 | i20, 0, 48856);
                c5155q2.m8536q(true);
                c5155q2.m8506Y(-1241512751);
                if (AbstractC7049p.m12354c1(str)) {
                    interfaceC5042c2 = interfaceC5042c;
                    str6 = str10;
                    i14 = i20;
                    z9 = false;
                } else {
                    AbstractC4237E3.m7395b(String.valueOf(i8), null, c9180u63.f38620a, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, AbstractC9820Z7.f41710i, c5155q, 0, 1572864, 65530);
                    c5155q2 = c5155q;
                    AbstractC4759u.m7893n(c5155q2, AbstractC6079e.m10225p(c7735n3, 7));
                    C11428g m7944o = AbstractC4802a.m7944o();
                    str6 = str10;
                    String m8443n = AbstractC5147m.m8443n("Clear ", str6, " search");
                    InterfaceC7738q m10221l = AbstractC6079e.m10221l(c7735n3, f8);
                    c5155q2.m8506Y(5004770);
                    i14 = i20;
                    boolean z11 = i14 == 32;
                    Object m8497O2 = c5155q2.m8497O();
                    if (z11 || m8497O2 == c5112u) {
                        interfaceC5042c2 = interfaceC5042c;
                        m8497O2 = new C3974x1(interfaceC5042c2, 29);
                        c5155q2.m8525i0(m8497O2);
                    } else {
                        interfaceC5042c2 = interfaceC5042c;
                    }
                    z9 = false;
                    c5155q2.m8536q(false);
                    AbstractC4239F0.m7398b(m7944o, m8443n, AbstractC6065a.m10179e(m10221l, false, null, null, (InterfaceC5040a) m8497O2, 7), c9180u63.f38631l, c5155q2, 0, 0);
                }
                c5155q2.m8536q(z9);
                AbstractC6581D.m11786k("Search " + str6 + " numbers or titles", interfaceC5042c2, c5155q2, i14);
                c5155q2.m8536q(true);
                str7 = str6;
            } else {
                c5155q2.m8500S();
                interfaceC5042c2 = interfaceC5042c;
                str7 = str3;
            }
            C5154p0 m8541v = c5155q2.m8541v();
            if (m8541v != null) {
                m8541v.f20721d = new C3901i3(str, interfaceC5042c2, i8, str7, i9, i10);
                return;
            }
            return;
        }
        str3 = str2;
        i11 = i15;
        if ((i11 & 1171) == 1170) {
        }
        if (i16 == 0) {
        }
        C9180U6 c9180u622 = (C9180U6) c5155q2.m8530l(AbstractC9778V1.f41423a);
        C7735n c7735n22 = C7735n.f31624m;
        float f82 = 20;
        InterfaceC7738q m10218i2 = AbstractC6079e.m10218i(AbstractC6075a.m10199j(AbstractC9778V1.m15964z(AbstractC6075a.m10199j(AbstractC6079e.m10214e(c7735n22, 1.0f), f82, 0.0f, 2), c9180u622, 10, c9180u622.f38628i, c9180u622.f38629j, !AbstractC7049p.m12354c1(str), false, 224), 13, 0.0f, 2), 48, 0.0f, 2);
        C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q2, 48);
        i12 = c5155q2.f20740P;
        InterfaceC5142j0 m8533n3 = c5155q2.m8533n();
        InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q2, m10218i2);
        InterfaceC1392l.f4899d.getClass();
        C1388j c1388j2 = C1390k.f4891b;
        c5155q2.m8513c0();
        if (c5155q2.f20739O) {
        }
        C1386i c1386i22 = C1390k.f4895f;
        AbstractC5157r.m8579d0(c1386i22, c5155q2, m589b2);
        C1386i c1386i32 = C1390k.f4894e;
        AbstractC5157r.m8579d0(c1386i32, c5155q2, m8533n3);
        c1386i = C1390k.f4896g;
        if (!c5155q2.f20739O) {
        }
        AbstractC10303E.m16437A(i12, c5155q2, i12, c1386i);
        C1386i c1386i42 = C1390k.f4893d;
        AbstractC5157r.m8579d0(c1386i42, c5155q2, m13360c3);
        String str92 = str8;
        AbstractC4239F0.m7398b(AbstractC3489c.m6448a0(), null, AbstractC6079e.m10221l(c7735n22, 19), c9180u622.f38620a, c5155q2, 432, 0);
        AbstractC4759u.m7893n(c5155q2, AbstractC6079e.m10225p(c7735n22, 9));
        if (1.0f > 0.0d) {
        }
    }

    /* renamed from: i */
    public static final void m11414i(int i8, InterfaceC5040a interfaceC5040a, C5155q c5155q, String str, boolean z8) {
        AbstractC5444k.m9028h(str, "number");
        AbstractC5444k.m9028h(interfaceC5040a, "toggle");
        c5155q.m8509a0(1677831364);
        int i9 = (c5155q.m8522h(z8) ? 4 : 2) | i8 | (c5155q.m8520g(str) ? 32 : 16) | (c5155q.m8524i(interfaceC5040a) ? 256 : 128);
        if ((i9 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C9180U6 c9180u6 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
            AbstractC9778V1.m15954p(z8 ? AbstractC1965l.m4121q() : AbstractC4881d.m8070D(), AbstractC5147m.m8444o("Mark episode ", str, " ", z8 ? "unwatched" : "watched"), interfaceC5040a, null, z8 ? c9180u6.f38620a : c9180u6.f38631l, c5155q, i9 & 896, 8);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3953t0(i8, interfaceC5040a, str, z8);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:377:0x0675, code lost:
    
        if ((r11 >= 0) != false) goto L337;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0687  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x06a8  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x06c1  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x06e3  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x06ec  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0734  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x073f  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x075c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0805  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0815  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0825 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0839  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x084b  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0861 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x08d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x091b  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0971 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x09ab A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x09c6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x09d9  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0a02 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0a9c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0ac7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0afb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0b43  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0b8c  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0b99 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0bbd  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0bdb  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0be5 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0c47 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0cc8  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0cd9  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0cee A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0d92  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0ddc  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0f02  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0d94  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0cdb  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0cca  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0bdd  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0bc5  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0b8e  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0b57  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0b03  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0b12  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0a24  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0a45 A[LOOP:1: B:314:0x0a43->B:315:0x0a45, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0a65  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0a6d  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0a68  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0920  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x08e7  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x08f9  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x086a  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0879  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0881  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x087b  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x0875  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x084d  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0841  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0817  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x080a  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0742  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0737  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x06f4  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x06e8  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x06d2  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x06bc  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0698  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0643  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0580  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:434:0x049c A[LOOP:5: B:432:0x0496->B:434:0x049c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:440:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x0457  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x0452 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:457:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:505:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:511:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:520:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:523:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:527:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:535:0x01bb A[LOOP:7: B:533:0x01b7->B:535:0x01bb, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:538:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x037d  */
    /* JADX WARN: Type inference failed for: r11v33, types: [K6.d] */
    /* JADX WARN: Type inference failed for: r20v11 */
    /* JADX WARN: Type inference failed for: r20v4 */
    /* JADX WARN: Type inference failed for: r20v5, types: [java.lang.Object] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11415j(final C9181U7 c9181u7, int i8, C5155q c5155q, int i9) {
        Object obj;
        boolean z8;
        int i10;
        boolean m8516e;
        C6433e it;
        C4077H0 c4077h0;
        Object obj2;
        List list;
        List list2;
        boolean z9;
        Object m8497O;
        C5359i2 c5359i2;
        boolean z10;
        Object m8497O2;
        Long l8;
        boolean z11;
        boolean z12;
        List list3;
        List list4;
        boolean z13;
        boolean z14;
        boolean z15;
        C5359i2 c5359i22;
        InterfaceC5122Z interfaceC5122Z;
        boolean z16;
        Object m8497O3;
        InterfaceC5122Z interfaceC5122Z2;
        boolean z17;
        Object m8497O4;
        boolean z18;
        InterfaceC5122Z interfaceC5122Z3;
        Object m8564S;
        boolean z19;
        boolean z20;
        Object m8562Q;
        C5130d0 c5130d0;
        boolean z21;
        Object m8497O5;
        boolean m8520g;
        Object m8497O6;
        Set set;
        Iterator it2;
        Object obj3;
        Iterator it3;
        boolean m7239y;
        Object m8497O7;
        C5130d0 c5130d02;
        InterfaceC5122Z interfaceC5122Z4;
        int i11;
        boolean m8520g2;
        EnumC2941u enumC2941u;
        Object m15659d;
        List list5;
        boolean m7239y2;
        Object m8497O8;
        boolean m8520g3;
        Object m8497O9;
        String str;
        Object obj4;
        boolean z22;
        String str2;
        boolean m8520g4;
        Object m8497O10;
        Integer num;
        Integer valueOf;
        Integer num2;
        Integer num3;
        C5411w c5411w;
        int i12;
        boolean m8524i;
        Object m8497O11;
        C5155q c5155q2;
        boolean z23;
        int i13;
        List list6;
        int i14;
        C9132P2 c9132p2;
        InterfaceC5122Z interfaceC5122Z5;
        InterfaceC5122Z interfaceC5122Z6;
        String str3;
        List list7;
        InterfaceC10248g interfaceC10248g;
        boolean z24;
        InterfaceC5122Z interfaceC5122Z7;
        InterfaceC5122Z interfaceC5122Z8;
        C4148g c4148g;
        Set set2;
        InterfaceC5122Z interfaceC5122Z9;
        InterfaceC5122Z interfaceC5122Z10;
        C4077H0 c4077h02;
        InterfaceC1599e1 interfaceC1599e1;
        List list8;
        int i15;
        Integer num4;
        ?? r20;
        char c6;
        EnumC2941u enumC2941u2;
        List list9;
        int i16;
        Integer num5;
        C5399s2 c5399s2;
        Context context;
        C9295g7 c9295g7;
        InterfaceC5122Z interfaceC5122Z11;
        int i17;
        C9181U7 c9181u72;
        boolean m8520g5;
        Object m8497O12;
        InterfaceC5122Z interfaceC5122Z12;
        List list10;
        boolean m8520g6;
        String str4;
        Object m8562Q2;
        C9295g7 c9295g72;
        int m6301E;
        boolean m8520g7;
        Object m8497O13;
        C0396I m974a;
        boolean m8524i2;
        Object m8497O14;
        int i18;
        InterfaceC5122Z interfaceC5122Z13;
        List list11;
        C0396I c0396i;
        boolean m8516e2;
        Object m8497O15;
        boolean m8516e3;
        Object m8497O16;
        boolean z25;
        List list12;
        boolean m8520g8;
        Object m8497O17;
        boolean z26;
        int size;
        C5130d0 c5130d03;
        int i19;
        Set set3;
        boolean m8520g9;
        EnumC2941u enumC2941u3;
        Object m6468k0;
        boolean m8516e4;
        Object m8497O18;
        InterfaceC5122Z interfaceC5122Z14;
        boolean m8516e5;
        InterfaceC5122Z interfaceC5122Z15;
        int i20;
        Object m8562Q3;
        List list13;
        EnumC2941u enumC2941u4;
        C4077H0 c4077h03;
        boolean m8522h;
        Object m8497O19;
        List list14;
        Media media;
        C4148g c4148g2;
        boolean m8524i3;
        Object m8497O20;
        boolean z27;
        boolean m8522h2;
        Object m8497O21;
        InterfaceC5122Z interfaceC5122Z16;
        boolean z28;
        Object[] objArr;
        InterfaceC5122Z interfaceC5122Z17;
        InterfaceC5122Z interfaceC5122Z18;
        InterfaceC5122Z interfaceC5122Z19;
        C9132P2 c9132p22;
        boolean m8522h3;
        Object m8497O22;
        C4077H0 c4077h04;
        C9132P2 c9132p23;
        int i21;
        InterfaceC5122Z interfaceC5122Z20;
        InterfaceC5122Z interfaceC5122Z21;
        InterfaceC5122Z interfaceC5122Z22;
        int i22;
        C5112U c5112u;
        InterfaceC5122Z interfaceC5122Z23;
        List list15;
        InterfaceC5122Z interfaceC5122Z24;
        C5130d0 c5130d04;
        C9295g7 c9295g73;
        List list16;
        C5130d0 c5130d05;
        Integer num6;
        boolean z29;
        final EnumC2941u enumC2941u5;
        int i23;
        List list17;
        List list18;
        C0396I c0396i2;
        int i24;
        InterfaceC5122Z interfaceC5122Z25;
        C4148g c4148g3;
        Object[] objArr2;
        InterfaceC5122Z interfaceC5122Z26;
        int i25;
        Object m8497O23;
        C5155q c5155q3;
        C9181U7 c9181u73;
        C5411w c5411w2;
        final int i26 = i8;
        int i27 = 4;
        c5155q.m8509a0(-1379697038);
        int i28 = (c5155q.m8520g(c9181u7) ? 4 : 2) | i9 | (c5155q.m8516e(i26) ? 32 : 16);
        if ((i28 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
            c9181u73 = c9181u7;
        } else {
            C9132P2 m15345m = c9181u7.f38640b.m15345m(i26);
            if (m15345m == null) {
                C5154p0 m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new C9915k(c9181u7, i26, i9, i27);
                    return;
                }
                return;
            }
            final C9180U6 c9180u6 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
            Context context2 = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            boolean z30 = c9181u7.f38639a == EnumC9062H4.f37938s;
            C2880c2 c2880c2 = C2880c2.f10210a;
            EnumC2941u enumC2941u6 = z30 ? (EnumC2941u) AbstractC5157r.m8606z(C2880c2.f10157P1, c5155q).getValue() : (EnumC2941u) AbstractC5157r.m8606z(C2880c2.f10147N1, c5155q).getValue();
            C9071I4 c9071i4 = c9181u7.f38641c;
            C9295g7 c9295g74 = (C9295g7) c9071i4.f37998f.get(Integer.valueOf(i26));
            Long valueOf2 = c9295g74 != null ? Long.valueOf(c9295g74.f39194c) : null;
            c5155q.m8506Y(-1633490746);
            int i29 = i28 & 112;
            boolean m8520g10 = (i29 == 32) | c5155q.m8520g(valueOf2);
            Object m8497O24 = c5155q.m8497O();
            C5112U c5112u2 = C5145l.f20694a;
            if (m8520g10 || m8497O24 == c5112u2) {
                if (z30) {
                    Iterator it4 = new C5274J(context2).m8792f().iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            obj = it4.next();
                            if (((C5399s2) obj).f21973a.f21844a == i26) {
                                break;
                            }
                        } else {
                            obj = null;
                            break;
                        }
                    }
                    m8497O24 = (C5399s2) obj;
                } else {
                    m8497O24 = null;
                }
                c5155q.m8525i0(m8497O24);
            }
            C5399s2 c5399s22 = (C5399s2) m8497O24;
            c5155q.m8536q(false);
            String str5 = "skeleton-anime-detail-" + i26;
            c5155q.m8507Z(1729797275);
            InterfaceC6210d0 m5542a = AbstractC3166b.m5542a(c5155q);
            if (m5542a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            boolean z31 = z30;
            AbstractC6201Y m7883a0 = AbstractC4759u.m7883a0(AbstractC5458y.m9035a(C4077H0.class), m5542a, str5, null, m5542a instanceof InterfaceC6217j ? ((InterfaceC6217j) m5542a).mo3694e() : C2996a.f10825b, c5155q);
            c5155q.m8536q(false);
            C4077H0 c4077h05 = (C4077H0) m7883a0;
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(c4077h05.f14940f, c5155q);
            InterfaceC3532w interfaceC3532w = (InterfaceC3532w) m8606z.getValue();
            C3531v c3531v = interfaceC3532w instanceof C3531v ? (C3531v) interfaceC3532w : null;
            C4148g c4148g4 = c3531v != null ? (C4148g) c3531v.f12820a : null;
            if (!z31) {
                if (c4148g4 != null ? AbstractC4092M0.m7266e(c4148g4.m7335d()) : m15345m.f38368s) {
                    z8 = true;
                    c5155q.m8506Y(-1633490746);
                    boolean z32 = i29 != 32;
                    i10 = m15345m.f38357h;
                    m8516e = z32 | c5155q.m8516e(i10);
                    Object m8497O25 = c5155q.m8497O();
                    if (!m8516e || m8497O25 == c5112u2) {
                        if (i10 < 1) {
                            i10 = 1;
                        }
                        C6434f c6434f = new C6434f(1, i10, 1);
                        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(c6434f, 10));
                        it = c6434f.iterator();
                        while (it.f25940o) {
                            int mo2221a = it.mo2221a();
                            arrayList.add(new EpisodeItem(AbstractC0203L.m509j(i26, mo2221a, "skeleton:", ":"), mo2221a, (String) null, (String) null, false, (String) null, (String) null, (Integer) null, (Double) null, false, (Long) null, 2016, (AbstractC5439f) null));
                            it = it;
                            c4077h05 = c4077h05;
                        }
                        c4077h0 = c4077h05;
                        c5155q.m8525i0(arrayList);
                        obj2 = arrayList;
                    } else {
                        c4077h0 = c4077h05;
                        obj2 = m8497O25;
                    }
                    list = (List) obj2;
                    c5155q.m8536q(false);
                    list2 = C1157z.f3959m;
                    if (!z31 || z8) {
                        list = list2;
                    } else if (c4148g4 != null) {
                        list = c4148g4.f15381b;
                    }
                    c5155q.m8506Y(5004770);
                    z9 = i29 != 32;
                    m8497O = c5155q.m8497O();
                    C5112U c5112u3 = C5112U.f20651r;
                    if (!z9 || m8497O == c5112u2) {
                        c5359i2 = (C5359i2) c9181u7.f38643e.get(Integer.valueOf(i26));
                        if (c5359i2 == null) {
                            c5359i2 = c5399s22 != null ? c5399s22.f21974b : null;
                        }
                        m8497O = AbstractC5157r.m8564S(c5359i2, c5112u3);
                        c5155q.m8525i0(m8497O);
                    }
                    InterfaceC5122Z interfaceC5122Z27 = (InterfaceC5122Z) m8497O;
                    c5155q.m8536q(false);
                    c5155q.m8506Y(5004770);
                    z10 = i29 != 32;
                    m8497O2 = c5155q.m8497O();
                    if (!z10 || m8497O2 == c5112u2) {
                        l8 = (Long) c9181u7.f38648j.get(Integer.valueOf(i26));
                        if (l8 != null) {
                            if (SystemClock.elapsedRealtime() - l8.longValue() < 60000) {
                                z11 = true;
                                z12 = z11;
                                list3 = (List) c9181u7.f38645g.get(Integer.valueOf(i26));
                                if (list3 == null) {
                                    list3 = list2;
                                }
                                if (z12) {
                                    C5359i2 c5359i23 = (C5359i2) interfaceC5122Z27.getValue();
                                    list4 = list3;
                                    z13 = z8;
                                    if (AbstractC5444k.m9023c(c5359i23 != null ? c5359i23.f21756b : null, c9181u7.f38646h.get(Integer.valueOf(i26)))) {
                                        C5359i2 c5359i24 = (C5359i2) interfaceC5122Z27.getValue();
                                        String str6 = c5359i24 != null ? c5359i24.f21756b : null;
                                        List list19 = (List) c9181u7.f38644f.get(Integer.valueOf(i26));
                                        if (AbstractC5444k.m9023c(str6, (list19 == null || (c5359i22 = (C5359i2) AbstractC1147p.m2301M0(list19)) == null) ? null : c5359i22.f21756b)) {
                                            C5359i2 c5359i25 = (C5359i2) interfaceC5122Z27.getValue();
                                            if (c5359i25 != null) {
                                                C5371l2 c5371l2 = C5371l2.f21793a;
                                                if (C5371l2.m8862b(c5359i25.f21757c)) {
                                                    z15 = true;
                                                    if (z15) {
                                                        z14 = true;
                                                        if (!z14) {
                                                            list4 = null;
                                                        }
                                                        m8497O2 = AbstractC5157r.m8564S(list4 != null ? list2 : list4, c5112u3);
                                                        c5155q.m8525i0(m8497O2);
                                                    }
                                                }
                                            }
                                            z15 = false;
                                            if (z15) {
                                            }
                                        }
                                    }
                                } else {
                                    list4 = list3;
                                    z13 = z8;
                                }
                                z14 = false;
                                if (!z14) {
                                }
                                m8497O2 = AbstractC5157r.m8564S(list4 != null ? list2 : list4, c5112u3);
                                c5155q.m8525i0(m8497O2);
                            }
                        }
                        z11 = false;
                        z12 = z11;
                        list3 = (List) c9181u7.f38645g.get(Integer.valueOf(i26));
                        if (list3 == null) {
                        }
                        if (z12) {
                        }
                        z14 = false;
                        if (!z14) {
                        }
                        m8497O2 = AbstractC5157r.m8564S(list4 != null ? list2 : list4, c5112u3);
                        c5155q.m8525i0(m8497O2);
                    } else {
                        z13 = z8;
                    }
                    interfaceC5122Z = (InterfaceC5122Z) m8497O2;
                    c5155q.m8536q(false);
                    C5371l2 c5371l22 = C5371l2.f21793a;
                    int m8389f = C5371l2.f21798f.m8389f();
                    c5155q.m8506Y(5004770);
                    z16 = i29 != 32;
                    m8497O3 = c5155q.m8497O();
                    if (!z16 || m8497O3 == c5112u2) {
                        m8497O3 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u3);
                        c5155q.m8525i0(m8497O3);
                    }
                    interfaceC5122Z2 = (InterfaceC5122Z) m8497O3;
                    c5155q.m8536q(false);
                    c5155q.m8506Y(5004770);
                    z17 = i29 != 32;
                    m8497O4 = c5155q.m8497O();
                    if (!z17 || m8497O4 == c5112u2) {
                        m8497O4 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u3);
                        c5155q.m8525i0(m8497O4);
                    }
                    InterfaceC5122Z interfaceC5122Z28 = (InterfaceC5122Z) m8497O4;
                    c5155q.m8536q(false);
                    c5155q.m8506Y(5004770);
                    z18 = i29 != 32;
                    Object m8497O26 = c5155q.m8497O();
                    if (!z18 || m8497O26 == c5112u2) {
                        interfaceC5122Z3 = interfaceC5122Z2;
                        m8564S = AbstractC5157r.m8564S(null, c5112u3);
                        c5155q.m8525i0(m8564S);
                    } else {
                        interfaceC5122Z3 = interfaceC5122Z2;
                        m8564S = m8497O26;
                    }
                    InterfaceC5122Z interfaceC5122Z29 = (InterfaceC5122Z) m8564S;
                    c5155q.m8536q(false);
                    c5155q.m8506Y(5004770);
                    z19 = i29 != 32;
                    Object m8497O27 = c5155q.m8497O();
                    if (!z19 || m8497O27 == c5112u2) {
                        z20 = false;
                        m8562Q = AbstractC5157r.m8562Q(0);
                        c5155q.m8525i0(m8562Q);
                    } else {
                        m8562Q = m8497O27;
                        z20 = false;
                    }
                    c5130d0 = (C5130d0) m8562Q;
                    c5155q.m8536q(z20);
                    c5155q.m8506Y(5004770);
                    z21 = i29 != 32;
                    m8497O5 = c5155q.m8497O();
                    if (!z21 || m8497O5 == c5112u2) {
                        m8497O5 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u3);
                        c5155q.m8525i0(m8497O5);
                    }
                    InterfaceC5122Z interfaceC5122Z30 = (InterfaceC5122Z) m8497O5;
                    c5155q.m8536q(false);
                    int i30 = c4148g4 == null ? c4148g4.f15387h : i26;
                    int i31 = !z31 ? i26 : i30;
                    C0812O c0812o = C0812O.f2913a;
                    InterfaceC5122Z m8606z2 = AbstractC5157r.m8606z(C0812O.f2922j, c5155q);
                    List list20 = (List) m8606z2.getValue();
                    C4148g c4148g5 = c4148g4;
                    c5155q.m8506Y(-1633490746);
                    m8520g = c5155q.m8520g(list20) | c5155q.m8516e(i30);
                    m8497O6 = c5155q.m8497O();
                    set = C1120B.f3914m;
                    if (!m8520g || m8497O6 == c5112u2) {
                        it2 = ((List) m8606z2.getValue()).iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                obj3 = null;
                                break;
                            }
                            obj3 = it2.next();
                            it3 = it2;
                            if (((C0799B) obj3).f2861a == i30) {
                                break;
                            } else {
                                it2 = it3;
                            }
                        }
                        C0799B c0799b = (C0799B) obj3;
                        Set set4 = c0799b == null ? c0799b.f2871k : null;
                        m8497O6 = set4 != null ? set : set4;
                        c5155q.m8525i0(m8497O6);
                    }
                    Set set5 = (Set) m8497O6;
                    m7239y = AbstractC4069E1.m7239y(c5155q, false, 5004770, list);
                    m8497O7 = c5155q.m8497O();
                    if (!m7239y || m8497O7 == c5112u2) {
                        List<EpisodeItem> list21 = list;
                        c5130d02 = c5130d0;
                        interfaceC5122Z4 = interfaceC5122Z;
                        ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(list21, 10));
                        for (EpisodeItem episodeItem : list21) {
                            arrayList2.add(new C0862x(episodeItem.getNumber(), episodeItem.getDistinctTitle()));
                            i28 = i28;
                        }
                        i11 = i28;
                        c5155q.m8525i0(arrayList2);
                        m8497O7 = arrayList2;
                    } else {
                        c5130d02 = c5130d0;
                        interfaceC5122Z4 = interfaceC5122Z;
                        i11 = i28;
                    }
                    List list22 = (List) m8497O7;
                    c5155q.m8536q(false);
                    C9295g7 c9295g75 = (C9295g7) c9071i4.f37998f.get(Integer.valueOf(i31));
                    InterfaceC10248g interfaceC10248g2 = (InterfaceC10248g) c5155q.m8530l(AbstractC1652w0.f5727g);
                    InterfaceC1599e1 interfaceC1599e12 = (InterfaceC1599e1) c5155q.m8530l(AbstractC1652w0.f5734n);
                    List list23 = (List) interfaceC5122Z4.getValue();
                    c5155q.m8506Y(-1633490746);
                    m8520g2 = c5155q.m8520g(list23) | c5155q.m8516e(enumC2941u6.ordinal());
                    Object m8497O28 = c5155q.m8497O();
                    if (!m8520g2 || m8497O28 == c5112u2) {
                        enumC2941u = enumC2941u6;
                        m15659d = AbstractC9433v4.m15659d((List) interfaceC5122Z4.getValue(), enumC2941u);
                        c5155q.m8525i0(m15659d);
                    } else {
                        m15659d = m8497O28;
                        enumC2941u = enumC2941u6;
                    }
                    list5 = (List) m15659d;
                    m7239y2 = AbstractC4069E1.m7239y(c5155q, false, 5004770, list5);
                    m8497O8 = c5155q.m8497O();
                    if (!m7239y2 || m8497O8 == c5112u2) {
                        m8497O8 = AbstractC9433v4.m15658c(list5);
                        c5155q.m8525i0(m8497O8);
                    }
                    List list24 = (List) m8497O8;
                    c5155q.m8536q(false);
                    List list25 = (List) interfaceC5122Z4.getValue();
                    C5359i2 c5359i26 = (C5359i2) interfaceC5122Z27.getValue();
                    String str7 = c5359i26 == null ? c5359i26.f21756b : null;
                    String str8 = (c5399s22 != null || (c5411w2 = c5399s22.f21975c) == null) ? null : c5411w2.f22018b;
                    int i32 = i30;
                    c5155q.m8506Y(-1746271574);
                    m8520g3 = c5155q.m8520g(str7) | c5155q.m8520g(list25) | c5155q.m8520g(str8);
                    m8497O9 = c5155q.m8497O();
                    if (!m8520g3 || m8497O9 == c5112u2) {
                        if (c5399s22 != null) {
                            String str9 = c5399s22.f21974b.f21756b;
                            C5359i2 c5359i27 = (C5359i2) interfaceC5122Z27.getValue();
                            if (AbstractC5444k.m9023c(str9, c5359i27 != null ? c5359i27.f21756b : null)) {
                                List list26 = (List) interfaceC5122Z4.getValue();
                                if (!(list26 instanceof Collection) || !list26.isEmpty()) {
                                    Iterator it5 = list26.iterator();
                                    while (it5.hasNext()) {
                                        if (AbstractC5444k.m9023c(((C5411w) it5.next()).f22018b, c5399s22.m8874a().m8876a())) {
                                            z22 = true;
                                            break;
                                        }
                                    }
                                }
                                z22 = false;
                                if (z22) {
                                    str = c5399s22.m8874a().m8876a();
                                    c5155q.m8525i0(str);
                                    m8497O9 = str;
                                }
                            }
                            BigDecimal m15694a = AbstractC9460y4.m15694a(c5399s22.m8874a());
                            if (m15694a != null) {
                                Iterator it6 = m11416k(interfaceC5122Z4).iterator();
                                while (true) {
                                    if (!it6.hasNext()) {
                                        obj4 = null;
                                        break;
                                    }
                                    obj4 = it6.next();
                                    BigDecimal m15694a2 = AbstractC9460y4.m15694a((C5411w) obj4);
                                    if (m15694a2 != null && m15694a2.compareTo(m15694a) == 0) {
                                        break;
                                    }
                                }
                                C5411w c5411w3 = (C5411w) obj4;
                                if (c5411w3 != null) {
                                    str = c5411w3.m8876a();
                                    c5155q.m8525i0(str);
                                    m8497O9 = str;
                                }
                            }
                        }
                        str = null;
                        c5155q.m8525i0(str);
                        m8497O9 = str;
                    }
                    str2 = (String) m8497O9;
                    c5155q.m8539t();
                    List m11416k = m11416k(interfaceC5122Z4);
                    c5155q.m8506Y(-1633490746);
                    m8520g4 = c5155q.m8520g(m11416k) | c5155q.m8520g(str2);
                    m8497O10 = c5155q.m8497O();
                    if (!m8520g4 || m8497O10 == c5112u2) {
                        if (str2 != null) {
                            Iterator it7 = m11416k(interfaceC5122Z4).iterator();
                            int i33 = 0;
                            while (true) {
                                if (!it7.hasNext()) {
                                    i33 = -1;
                                    break;
                                } else if (AbstractC5444k.m9023c(((C5411w) it7.next()).m8876a(), str2)) {
                                    break;
                                } else {
                                    i33++;
                                }
                            }
                            num = Integer.valueOf(i33);
                        }
                        num = null;
                        c5155q.m8525i0(num);
                        m8497O10 = num;
                    }
                    Integer num7 = (Integer) m8497O10;
                    c5155q.m8539t();
                    if (enumC2941u != EnumC2941u.f10624p) {
                        C9442w4 c9442w4 = (C9442w4) AbstractC1147p.m2308T0(list5);
                        if (c9442w4 != null) {
                            valueOf = Integer.valueOf(c9442w4.f39868a);
                            if (num7 != null) {
                                num2 = c9295g75 != null ? Integer.valueOf(c9295g75.m15449a() - 1) : null;
                                if (num2 == null) {
                                    num2 = valueOf;
                                }
                            } else {
                                num2 = num7;
                            }
                            if (num2 == null) {
                                num3 = valueOf;
                                c5411w = (C5411w) AbstractC1147p.m2302N0(num2.intValue(), m11416k(interfaceC5122Z4));
                            } else {
                                num3 = valueOf;
                                c5411w = null;
                            }
                            Boolean valueOf3 = Boolean.valueOf(z31);
                            Integer valueOf4 = Integer.valueOf(i26);
                            C5359i2 m11417l = m11417l(interfaceC5122Z27);
                            Object[] objArr3 = {valueOf3, valueOf4, m11417l == null ? m11417l.m8841a() : null, c5411w == null ? c5411w.m8876a() : null};
                            c5155q.m8506Y(-1224400529);
                            boolean m8522h4 = c5155q.m8522h(z31) | c5155q.m8520g(interfaceC5122Z27) | c5155q.m8520g(c5411w) | c5155q.m8520g(num7) | c5155q.m8524i(c5399s22) | c5155q.m8520g(num2);
                            Integer num8 = num2;
                            i12 = i11 & 14;
                            m8524i = m8522h4 | (i12 != 4) | (i29 != 32) | c5155q.m8524i(context2) | c5155q.m8520g(c9295g75);
                            C5411w c5411w4 = c5411w;
                            m8497O11 = c5155q.m8497O();
                            if (!m8524i || m8497O11 == c5112u2) {
                                c5155q2 = c5155q;
                                z23 = z31;
                                i13 = i29;
                                list6 = list5;
                                i14 = i12;
                                c9132p2 = m15345m;
                                interfaceC5122Z5 = interfaceC5122Z3;
                                interfaceC5122Z6 = interfaceC5122Z4;
                                str3 = str2;
                                list7 = list22;
                                interfaceC10248g = interfaceC10248g2;
                                z24 = z13;
                                interfaceC5122Z7 = interfaceC5122Z28;
                                interfaceC5122Z8 = interfaceC5122Z30;
                                c4148g = c4148g5;
                                set2 = set5;
                                interfaceC5122Z9 = interfaceC5122Z29;
                                interfaceC5122Z10 = m8606z;
                                c4077h02 = c4077h0;
                                interfaceC1599e1 = interfaceC1599e12;
                                list8 = list24;
                                i15 = i32;
                                num4 = num3;
                                r20 = null;
                                c6 = 1;
                                enumC2941u2 = enumC2941u;
                                list9 = list;
                                i16 = -1633490746;
                                m8497O11 = new C10000t3(z23, c5411w4, num7, c5399s22, num8, c9181u7, context2, c9295g75, interfaceC5122Z27, i8, null);
                                num5 = num7;
                                c5399s2 = c5399s22;
                                context = context2;
                                c9295g7 = c9295g75;
                                interfaceC5122Z11 = interfaceC5122Z27;
                                i17 = i8;
                                c9181u72 = c9181u7;
                                c5155q2.m8525i0(m8497O11);
                            } else {
                                c9295g7 = c9295g75;
                                c5399s2 = c5399s22;
                                interfaceC5122Z11 = interfaceC5122Z27;
                                c5155q2 = c5155q;
                                z23 = z31;
                                i13 = i29;
                                list6 = list5;
                                i14 = i12;
                                c9132p2 = m15345m;
                                interfaceC5122Z5 = interfaceC5122Z3;
                                interfaceC5122Z6 = interfaceC5122Z4;
                                str3 = str2;
                                list7 = list22;
                                interfaceC10248g = interfaceC10248g2;
                                z24 = z13;
                                interfaceC5122Z7 = interfaceC5122Z28;
                                interfaceC5122Z8 = interfaceC5122Z30;
                                c4148g = c4148g5;
                                set2 = set5;
                                interfaceC5122Z9 = interfaceC5122Z29;
                                interfaceC5122Z10 = m8606z;
                                c4077h02 = c4077h0;
                                interfaceC1599e1 = interfaceC1599e12;
                                list8 = list24;
                                i15 = i32;
                                num4 = num3;
                                r20 = null;
                                c6 = 1;
                                i17 = i8;
                                num5 = num7;
                                context = context2;
                                enumC2941u2 = enumC2941u;
                                list9 = list;
                                i16 = -1633490746;
                                c9181u72 = c9181u7;
                            }
                            c5155q2.m8539t();
                            AbstractC5157r.m8590j(objArr3, (InterfaceC5044e) m8497O11, c5155q2);
                            C5359i2 m11417l2 = m11417l(interfaceC5122Z11);
                            String m8841a = m11417l2 == null ? m11417l2.m8841a() : r20;
                            c5155q2.m8506Y(i16);
                            int i34 = i13;
                            m8520g5 = c5155q2.m8520g(m8841a) | (i34 != 32);
                            m8497O12 = c5155q2.m8497O();
                            if (!m8520g5 || m8497O12 == c5112u2) {
                                m8497O12 = AbstractC5157r.m8564S("", C5112U.f20651r);
                                c5155q2.m8525i0(m8497O12);
                            }
                            interfaceC5122Z12 = (InterfaceC5122Z) m8497O12;
                            c5155q2.m8539t();
                            C5359i2 m11417l3 = m11417l(interfaceC5122Z11);
                            String m8841a2 = m11417l3 == null ? m11417l3.m8841a() : r20;
                            c5155q2.m8506Y(-1746271574);
                            list10 = list8;
                            m8520g6 = c5155q2.m8520g(m8841a2) | (i34 != 32) | c5155q2.m8520g(list10);
                            Object m8497O29 = c5155q2.m8497O();
                            if (!m8520g6 || m8497O29 == c5112u2) {
                                Integer valueOf5 = c9295g7 == null ? Integer.valueOf(c9295g7.m15449a() - 1) : r20;
                                if (!(c5399s2 != null)) {
                                    valueOf5 = r20;
                                }
                                str4 = str3;
                                m8562Q2 = AbstractC5157r.m8562Q(AbstractC9433v4.m15657b(list10, str4, valueOf5));
                                c5155q2.m8525i0(m8562Q2);
                            } else {
                                m8562Q2 = m8497O29;
                                str4 = str3;
                            }
                            C5130d0 c5130d06 = (C5130d0) m8562Q2;
                            c5155q2.m8539t();
                            c9295g72 = c9295g7;
                            m6301E = AbstractC3487a.m6301E(c5130d06.m8389f(), 0, AbstractC3487a.m6297A(list10.size() - 1, 0));
                            String str10 = (String) interfaceC5122Z12.getValue();
                            c5155q2.m8506Y(-1224400529);
                            List list27 = list6;
                            m8520g7 = c5155q2.m8520g(list27) | c5155q2.m8520g(list10) | c5155q2.m8516e(m6301E) | c5155q2.m8520g(str10);
                            m8497O13 = c5155q2.m8497O();
                            if (!m8520g7 || m8497O13 == c5112u2) {
                                if (AbstractC7049p.m12354c1((String) interfaceC5122Z12.getValue())) {
                                    m8497O13 = AbstractC9433v4.m15656a((String) interfaceC5122Z12.getValue(), list27);
                                } else {
                                    C9424u4 c9424u4 = (C9424u4) AbstractC1147p.m2302N0(m6301E, list10);
                                    m8497O13 = c9424u4 != null ? c9424u4.f39792b : r20;
                                    if (m8497O13 == null) {
                                        m8497O13 = list2;
                                    }
                                }
                                c5155q2.m8525i0(m8497O13);
                            }
                            List list28 = (List) m8497O13;
                            c5155q2.m8539t();
                            Integer num9 = num5;
                            m974a = AbstractC0400M.m974a(0, 3, c5155q2);
                            C5359i2 m11417l4 = m11417l(interfaceC5122Z11);
                            String m8841a3 = m11417l4 == null ? m11417l4.m8841a() : r20;
                            Integer valueOf6 = Integer.valueOf(m6301E);
                            Integer valueOf7 = Integer.valueOf(list10.size());
                            Boolean valueOf8 = Boolean.valueOf(AbstractC7049p.m12354c1((String) interfaceC5122Z12.getValue()));
                            String str11 = m8841a3;
                            final String str12 = str4;
                            Object[] objArr4 = new Object[4];
                            objArr4[0] = str11;
                            objArr4[c6] = valueOf6;
                            objArr4[2] = valueOf7;
                            objArr4[3] = valueOf8;
                            c5155q2.m8506Y(-1224400529);
                            m8524i2 = c5155q2.m8524i(list10) | c5155q2.m8520g(interfaceC5122Z12) | c5155q2.m8520g(m974a) | c5155q2.m8516e(m6301E);
                            m8497O14 = c5155q2.m8497O();
                            if (!m8524i2 || m8497O14 == c5112u2) {
                                i18 = m6301E;
                                interfaceC5122Z13 = interfaceC5122Z12;
                                list11 = list10;
                                c0396i = m974a;
                                m8497O14 = new C10009u3(list11, c0396i, i18, interfaceC5122Z13, null);
                                c5155q2.m8525i0(m8497O14);
                            } else {
                                i18 = m6301E;
                                interfaceC5122Z13 = interfaceC5122Z12;
                                list11 = list10;
                                c0396i = m974a;
                            }
                            c5155q2.m8539t();
                            AbstractC5157r.m8590j(objArr4, (InterfaceC5044e) m8497O14, c5155q2);
                            c5155q2.m8506Y(5004770);
                            int i35 = i15;
                            m8516e2 = c5155q2.m8516e(i35);
                            m8497O15 = c5155q2.m8497O();
                            if (!m8516e2 || m8497O15 == c5112u2) {
                                m8497O15 = AbstractC5157r.m8564S(r20, C5112U.f20651r);
                                c5155q2.m8525i0(m8497O15);
                            }
                            InterfaceC5122Z interfaceC5122Z31 = (InterfaceC5122Z) m8497O15;
                            c5155q2.m8539t();
                            c5155q2.m8506Y(5004770);
                            m8516e3 = c5155q2.m8516e(i35);
                            m8497O16 = c5155q2.m8497O();
                            if (!m8516e3 || m8497O16 == c5112u2) {
                                m8497O16 = AbstractC5157r.m8562Q(0);
                                c5155q2.m8525i0(m8497O16);
                            }
                            C5130d0 c5130d07 = (C5130d0) m8497O16;
                            c5155q2.m8539t();
                            if (!z23) {
                                C12201f c12201f = C12201f.f51503a;
                                if (C12201f.m19383c(i35)) {
                                    z25 = true;
                                    C9703M6 c9703m6 = (C9703M6) interfaceC5122Z31.getValue();
                                    c5155q2.m8506Y(-1633490746);
                                    list12 = list9;
                                    m8520g8 = c5155q2.m8520g(list12) | c5155q2.m8520g(c9703m6);
                                    m8497O17 = c5155q2.m8497O();
                                    if (!m8520g8 || m8497O17 == c5112u2) {
                                        C1332j c1332j = new C1332j();
                                        ArrayList arrayList3 = new ArrayList();
                                        for (Object obj5 : list12) {
                                            boolean z33 = z25;
                                            if (((EpisodeItem) obj5).getDubbed()) {
                                                arrayList3.add(obj5);
                                            }
                                            z25 = z33;
                                        }
                                        z26 = z25;
                                        size = arrayList3.size();
                                        c5130d03 = c5130d07;
                                        i19 = 0;
                                        while (i19 < size) {
                                            Object obj6 = arrayList3.get(i19);
                                            i19++;
                                            c1332j.add(Double.valueOf(((EpisodeItem) obj6).getNumber()));
                                            arrayList3 = arrayList3;
                                        }
                                        C9703M6 c9703m62 = (C9703M6) interfaceC5122Z31.getValue();
                                        set3 = c9703m62 != null ? c9703m62.f41000b : r20;
                                        if (set3 != null) {
                                            set = set3;
                                        }
                                        c1332j.addAll(set);
                                        m8497O17 = AbstractC12295c.m19531h(c1332j);
                                        c5155q2.m8525i0(m8497O17);
                                    } else {
                                        z26 = z25;
                                        c5130d03 = c5130d07;
                                    }
                                    final Set set6 = (Set) m8497O17;
                                    c5155q2.m8539t();
                                    c5155q2.m8506Y(-1633490746);
                                    m8520g9 = c5155q2.m8520g(list12) | c5155q2.m8516e(enumC2941u2.ordinal());
                                    Object m8497O30 = c5155q2.m8497O();
                                    if (!m8520g9 || m8497O30 == c5112u2) {
                                        enumC2941u3 = enumC2941u2;
                                        m6468k0 = AbstractC3489c.m6468k0(AbstractC3489c.m6435O(list12), enumC2941u3);
                                        c5155q2.m8525i0(m6468k0);
                                    } else {
                                        m6468k0 = m8497O30;
                                        enumC2941u3 = enumC2941u2;
                                    }
                                    List list29 = (List) m6468k0;
                                    c5155q2.m8539t();
                                    c5155q2.m8506Y(5004770);
                                    m8516e4 = c5155q2.m8516e(i35);
                                    m8497O18 = c5155q2.m8497O();
                                    if (!m8516e4 || m8497O18 == c5112u2) {
                                        m8497O18 = AbstractC5157r.m8564S("", C5112U.f20651r);
                                        c5155q2.m8525i0(m8497O18);
                                    }
                                    interfaceC5122Z14 = (InterfaceC5122Z) m8497O18;
                                    c5155q2.m8539t();
                                    int size2 = list12.size();
                                    c5155q2.m8506Y(-1746271574);
                                    m8516e5 = c5155q2.m8516e(size2) | c5155q2.m8516e(i35) | c5155q2.m8516e(enumC2941u3.ordinal());
                                    Object m8497O31 = c5155q2.m8497O();
                                    if (!m8516e5 || m8497O31 == c5112u2) {
                                        if (c9295g72 != null) {
                                            interfaceC5122Z15 = interfaceC5122Z11;
                                            i20 = AbstractC3489c.m6485v(Double.valueOf(c9295g72.m15449a()), list29);
                                        } else {
                                            interfaceC5122Z15 = interfaceC5122Z11;
                                            i20 = 0;
                                        }
                                        m8562Q3 = AbstractC5157r.m8562Q(i20);
                                        c5155q2.m8525i0(m8562Q3);
                                    } else {
                                        m8562Q3 = m8497O31;
                                        interfaceC5122Z15 = interfaceC5122Z11;
                                    }
                                    C5130d0 c5130d08 = (C5130d0) m8562Q3;
                                    c5155q2.m8539t();
                                    InterfaceC5122Z interfaceC5122Z32 = interfaceC5122Z15;
                                    int m6301E2 = AbstractC3487a.m6301E(c5130d08.m8389f(), 0, AbstractC3487a.m6297A(list29.size() - 1, 0));
                                    if (AbstractC7049p.m12354c1((String) interfaceC5122Z14.getValue())) {
                                        C3934p1 c3934p1 = (C3934p1) AbstractC1147p.m2302N0(m6301E2, list29);
                                        List list30 = c3934p1 != null ? c3934p1.f14394b : r20;
                                        if (list30 != null) {
                                            list13 = list30;
                                            Integer valueOf9 = Integer.valueOf(i17);
                                            Boolean valueOf10 = Boolean.valueOf(z23);
                                            enumC2941u4 = enumC2941u3;
                                            c5155q2.m8506Y(-1746271574);
                                            c4077h03 = c4077h02;
                                            m8522h = c5155q2.m8522h(z23) | c5155q2.m8524i(c4077h03) | (i34 != 32);
                                            m8497O19 = c5155q2.m8497O();
                                            if (!m8522h || m8497O19 == c5112u2) {
                                                list14 = list12;
                                                ?? r11 = r20;
                                                m8497O19 = new C10018v3(z23, c4077h03, i17, r11);
                                                c5155q2.m8525i0(m8497O19);
                                                media = r11;
                                            } else {
                                                list14 = list12;
                                                media = r20;
                                            }
                                            c5155q2.m8539t();
                                            AbstractC5157r.m8586h(valueOf9, valueOf10, (InterfaceC5044e) m8497O19, c5155q2);
                                            Boolean valueOf11 = Boolean.valueOf(z23);
                                            c4148g2 = c4148g;
                                            Media m7335d = c4148g2 == null ? c4148g2.m7335d() : media;
                                            c5155q2.m8506Y(-1746271574);
                                            final List list31 = list13;
                                            int i36 = i14;
                                            m8524i3 = (i36 != 4) | c5155q2.m8524i(c4148g2) | c5155q2.m8522h(z23);
                                            m8497O20 = c5155q2.m8497O();
                                            if (!m8524i3 || m8497O20 == c5112u2) {
                                                m8497O20 = new C10027w3(c4148g2, z23, c9181u72, null);
                                                c5155q2.m8525i0(m8497O20);
                                            }
                                            c5155q2.m8539t();
                                            Media.Companion companion = Media.Companion;
                                            AbstractC5157r.m8586h(valueOf11, m7335d, (InterfaceC5044e) m8497O20, c5155q2);
                                            Boolean valueOf12 = Boolean.valueOf(z23);
                                            Boolean valueOf13 = Boolean.valueOf(z24);
                                            Integer valueOf14 = Integer.valueOf(i35);
                                            Integer valueOf15 = Integer.valueOf(c5130d03.m8389f());
                                            Object[] objArr5 = new Object[4];
                                            objArr5[0] = valueOf12;
                                            objArr5[c6] = valueOf13;
                                            objArr5[2] = valueOf14;
                                            objArr5[3] = valueOf15;
                                            c5155q2.m8506Y(-1224400529);
                                            z27 = z24;
                                            m8522h2 = c5155q2.m8522h(z23) | c5155q2.m8522h(z27) | c5155q2.m8520g(interfaceC5122Z31) | c5155q2.m8524i(c4077h03) | c5155q2.m8516e(i35);
                                            m8497O21 = c5155q2.m8497O();
                                            if (!m8522h2 || m8497O21 == c5112u2) {
                                                interfaceC5122Z16 = interfaceC5122Z31;
                                                z28 = z27;
                                                m8497O21 = new C10045y3(z23, z28, interfaceC5122Z16, c4077h03, i35, null);
                                                c5155q2.m8525i0(m8497O21);
                                            } else {
                                                interfaceC5122Z16 = interfaceC5122Z31;
                                                z28 = z27;
                                            }
                                            c5155q2.m8539t();
                                            AbstractC5157r.m8590j(objArr5, (InterfaceC5044e) m8497O21, c5155q2);
                                            Integer valueOf16 = Integer.valueOf(i8);
                                            Integer valueOf17 = Integer.valueOf(c5130d02.m8389f());
                                            Boolean valueOf18 = Boolean.valueOf(z23);
                                            Integer valueOf19 = Integer.valueOf(m8389f);
                                            objArr = new Object[4];
                                            objArr[0] = valueOf16;
                                            objArr[c6] = valueOf17;
                                            objArr[2] = valueOf18;
                                            objArr[3] = valueOf19;
                                            c5155q2.m8506Y(-1224400529);
                                            interfaceC5122Z17 = interfaceC5122Z5;
                                            interfaceC5122Z18 = interfaceC5122Z6;
                                            interfaceC5122Z19 = interfaceC5122Z9;
                                            c9132p22 = c9132p2;
                                            m8522h3 = (i34 != 32) | c5155q2.m8522h(z23) | c5155q2.m8520g(interfaceC5122Z17) | c5155q2.m8520g(interfaceC5122Z18) | c5155q2.m8520g(interfaceC5122Z19) | c5155q2.m8524i(c5399s2) | c5155q2.m8520g(interfaceC5122Z32) | c5155q2.m8524i(context) | c5155q2.m8520g(c9132p22) | (i36 != 4) | c5155q2.m8520g(interfaceC5122Z7);
                                            m8497O22 = c5155q2.m8497O();
                                            if (!m8522h3 || m8497O22 == c5112u2) {
                                                c4077h04 = c4077h03;
                                                c9132p23 = c9132p22;
                                                i21 = i35;
                                                interfaceC5122Z20 = interfaceC5122Z17;
                                                interfaceC5122Z21 = interfaceC5122Z18;
                                                interfaceC5122Z22 = interfaceC5122Z19;
                                                i22 = i34;
                                                c5112u = c5112u2;
                                                interfaceC5122Z23 = interfaceC5122Z16;
                                                list15 = list29;
                                                interfaceC5122Z24 = interfaceC5122Z14;
                                                c5130d04 = c5130d06;
                                                c9295g73 = c9295g72;
                                                list16 = list28;
                                                c5130d05 = c5130d08;
                                                num6 = num9;
                                                z29 = z26;
                                                enumC2941u5 = enumC2941u4;
                                                i23 = m6301E2;
                                                list17 = list14;
                                                list18 = list11;
                                                c0396i2 = c0396i;
                                                i24 = i18;
                                                interfaceC5122Z25 = interfaceC5122Z13;
                                                c4148g3 = c4148g2;
                                                objArr2 = objArr;
                                                interfaceC5122Z26 = interfaceC5122Z7;
                                                m8497O22 = new C9592A3(z23, c5399s2, context, c9132p23, interfaceC5122Z21, interfaceC5122Z20, interfaceC5122Z22, interfaceC5122Z32, i8, c9181u72, interfaceC5122Z26, null);
                                                c5155q2.m8525i0(m8497O22);
                                            } else {
                                                c4077h04 = c4077h03;
                                                c9132p23 = c9132p22;
                                                i21 = i35;
                                                interfaceC5122Z20 = interfaceC5122Z17;
                                                interfaceC5122Z21 = interfaceC5122Z18;
                                                interfaceC5122Z22 = interfaceC5122Z19;
                                                c5112u = c5112u2;
                                                i22 = i34;
                                                interfaceC5122Z23 = interfaceC5122Z16;
                                                list15 = list29;
                                                interfaceC5122Z24 = interfaceC5122Z14;
                                                c5130d04 = c5130d06;
                                                c9295g73 = c9295g72;
                                                list16 = list28;
                                                c5130d05 = c5130d08;
                                                num6 = num9;
                                                z29 = z26;
                                                enumC2941u5 = enumC2941u4;
                                                i23 = m6301E2;
                                                list17 = list14;
                                                list18 = list11;
                                                c0396i2 = c0396i;
                                                i24 = i18;
                                                interfaceC5122Z25 = interfaceC5122Z13;
                                                c4148g3 = c4148g2;
                                                objArr2 = objArr;
                                                interfaceC5122Z26 = interfaceC5122Z7;
                                            }
                                            c5155q2.m8539t();
                                            AbstractC5157r.m8590j(objArr2, (InterfaceC5044e) m8497O22, c5155q2);
                                            FillElement fillElement = AbstractC6079e.f24408c;
                                            WeakHashMap weakHashMap = C0194G0.f664w;
                                            InterfaceC7738q m493a = AbstractC0200J0.m493a(fillElement, C0222c.m557f(c5155q2).f675k);
                                            C0253r0 m10192c = AbstractC6075a.m10192c(0.0f, 0.0f, 0.0f, 28, 7);
                                            C0230g m577h = AbstractC0240l.m577h(10);
                                            c5155q2.m8506Y(-1224400529);
                                            char c8 = i36 != 4 ? (char) 1 : (char) 0;
                                            final Integer num10 = num4;
                                            final List list32 = list17;
                                            final boolean z34 = z28;
                                            final C9295g7 c9295g76 = c9295g73;
                                            final Integer num11 = num6;
                                            int i37 = c8 | (c5155q2.m8520g(c9132p23) ? 1 : 0) | (c5155q2.m8520g(c9180u6) ? 1 : 0) | (c5155q2.m8522h(z23) ? 1 : 0) | (c5155q2.m8520g(num10) ? 1 : 0) | (c5155q2.m8524i(list32) ? 1 : 0) | (c5155q2.m8522h(z34) ? 1 : 0) | (c5155q2.m8520g(c9295g76) ? 1 : 0) | (c5155q2.m8520g(num11) ? 1 : 0) | (c5155q2.m8520g(interfaceC5122Z21) ? 1 : 0) | (c5155q2.m8524i(c5399s2) ? 1 : 0);
                                            if (i22 != 32) {
                                                c6 = 0;
                                            }
                                            final int i38 = i31;
                                            int i39 = i37 | c6 | (c5155q2.m8516e(i38) ? 1 : 0);
                                            final InterfaceC5122Z interfaceC5122Z33 = interfaceC5122Z8;
                                            int i40 = i39 | (c5155q2.m8520g(interfaceC5122Z33) ? 1 : 0) | (c5155q2.m8516e(enumC2941u5.ordinal()) ? 1 : 0) | (c5155q2.m8520g(interfaceC5122Z26) ? 1 : 0) | (c5155q2.m8520g(interfaceC5122Z20) ? 1 : 0);
                                            final InterfaceC5122Z interfaceC5122Z34 = interfaceC5122Z25;
                                            int i41 = i40 | (c5155q2.m8520g(interfaceC5122Z34) ? 1 : 0);
                                            final List list33 = list16;
                                            int i42 = i41 | (c5155q2.m8524i(list33) ? 1 : 0);
                                            final List list34 = list18;
                                            int i43 = i42 | (c5155q2.m8524i(list34) ? 1 : 0);
                                            final C0396I c0396i3 = c0396i2;
                                            int i44 = i43 | (c5155q2.m8520g(c0396i3) ? 1 : 0);
                                            final int i45 = i24;
                                            int i46 = i44 | (c5155q2.m8516e(i45) ? 1 : 0);
                                            final C5130d0 c5130d09 = c5130d04;
                                            int i47 = i46 | (c5155q2.m8520g(c5130d09) ? 1 : 0) | (c5155q2.m8520g(str12) ? 1 : 0);
                                            final InterfaceC10248g interfaceC10248g3 = interfaceC10248g;
                                            int i48 = i47 | (c5155q2.m8524i(interfaceC10248g3) ? 1 : 0) | (c5155q2.m8520g(interfaceC1599e1) ? 1 : 0);
                                            final C4148g c4148g6 = c4148g3;
                                            int i49 = i48 | (c5155q2.m8524i(c4148g6) ? 1 : 0);
                                            final C4077H0 c4077h06 = c4077h04;
                                            int i50 = i49 | (c5155q2.m8524i(c4077h06) ? 1 : 0);
                                            final int i51 = i21;
                                            int i52 = i50 | (c5155q2.m8516e(i51) ? 1 : 0);
                                            final InterfaceC5122Z interfaceC5122Z35 = interfaceC5122Z23;
                                            int i53 = i52 | (c5155q2.m8520g(interfaceC5122Z35) ? 1 : 0) | (c5155q2.m8524i(set6) ? 1 : 0);
                                            final boolean z35 = z29;
                                            int i54 = i53 | (c5155q2.m8522h(z35) ? 1 : 0) | (c5155q2.m8520g(c5130d03) ? 1 : 0) | (c5155q2.m8520g(interfaceC5122Z24) ? 1 : 0) | (c5155q2.m8524i(list31) ? 1 : 0);
                                            final List list35 = list15;
                                            int i55 = i54 | (c5155q2.m8524i(list35) ? 1 : 0) | (c5155q2.m8516e(i23) ? 1 : 0);
                                            final C5130d0 c5130d010 = c5130d05;
                                            int i56 = i55 | (c5155q2.m8520g(c5130d010) ? 1 : 0) | (c5155q2.m8524i(set2) ? 1 : 0);
                                            final List list36 = list7;
                                            i25 = i56 | (c5155q2.m8524i(list36) ? 1 : 0) | (c5155q2.m8520g(interfaceC5122Z22) ? 1 : 0) | (c5155q2.m8520g(interfaceC5122Z10) ? 1 : 0) | (c5155q2.m8520g(c5130d02) ? 1 : 0);
                                            m8497O23 = c5155q2.m8497O();
                                            final boolean z36 = z23;
                                            if (i25 == 0 || m8497O23 == c5112u) {
                                                final InterfaceC5122Z interfaceC5122Z36 = interfaceC5122Z22;
                                                final C5130d0 c5130d011 = c5130d03;
                                                final C5399s2 c5399s23 = c5399s2;
                                                final InterfaceC5122Z interfaceC5122Z37 = interfaceC5122Z26;
                                                final InterfaceC5122Z interfaceC5122Z38 = interfaceC5122Z10;
                                                final int i57 = i23;
                                                final C9132P2 c9132p24 = c9132p23;
                                                final InterfaceC5122Z interfaceC5122Z39 = interfaceC5122Z21;
                                                final C5130d0 c5130d012 = c5130d02;
                                                final Set set7 = set2;
                                                final InterfaceC1599e1 interfaceC1599e13 = interfaceC1599e1;
                                                final InterfaceC5122Z interfaceC5122Z40 = interfaceC5122Z24;
                                                i26 = i8;
                                                final InterfaceC5122Z interfaceC5122Z41 = interfaceC5122Z20;
                                                m8497O23 = new InterfaceC5042c() { // from class: l5.s3
                                                    /* JADX WARN: Removed duplicated region for block: B:27:0x03af  */
                                                    @Override // p186V6.InterfaceC5042c
                                                    /* renamed from: c */
                                                    /*
                                                        Code decompiled incorrectly, please refer to instructions dump.
                                                    */
                                                    public final Object mo350c(Object obj7) {
                                                        int i58;
                                                        String preferred;
                                                        MediaTitle title;
                                                        InterfaceC5122Z interfaceC5122Z42;
                                                        C4077H0 c4077h07;
                                                        List list37;
                                                        Set set8;
                                                        C9295g7 c9295g77;
                                                        C9181U7 c9181u74;
                                                        C9180U6 c9180u62;
                                                        String str13;
                                                        C9180U6 c9180u63;
                                                        InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj7;
                                                        AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyColumn");
                                                        C9181U7 c9181u75 = c9181u7;
                                                        C9132P2 c9132p25 = c9132p24;
                                                        AbstractC0203L.m501b(interfaceC0425y, "heading", new C6928a(new C9749S(c9181u75, c9132p25, 3), true, -884444922), 2);
                                                        List list38 = list32;
                                                        InterfaceC5122Z interfaceC5122Z43 = interfaceC5122Z39;
                                                        int i59 = i38;
                                                        C9180U6 c9180u64 = c9180u6;
                                                        boolean z37 = z36;
                                                        int i60 = i26;
                                                        InterfaceC5122Z interfaceC5122Z44 = interfaceC5122Z33;
                                                        Integer num12 = num10;
                                                        boolean z38 = z34;
                                                        C9295g7 c9295g78 = c9295g76;
                                                        Integer num13 = num11;
                                                        C5399s2 c5399s24 = c5399s23;
                                                        AbstractC0203L.m501b(interfaceC0425y, "metadata", new C6928a(new C9655H3(c9132p25, c9180u64, z37, c9181u75, i60, interfaceC5122Z44, num12, list38, z38, c9295g78, num13, interfaceC5122Z43, c5399s24, i59), true, -1039708611), 2);
                                                        C4077H0 c4077h08 = c4077h06;
                                                        EnumC2941u enumC2941u7 = enumC2941u5;
                                                        String str14 = null;
                                                        if (!z37) {
                                                            i58 = i60;
                                                            C4148g c4148g7 = c4148g6;
                                                            if (c4148g7 != null && c4148g7.m7334c().size() > 1) {
                                                                AbstractC0203L.m501b(interfaceC0425y, "season-title", new C6928a(new C4097O(c4148g7, 1), true, -1121623035), 2);
                                                                AbstractC0203L.m501b(interfaceC0425y, "season-picker", new C6928a(new C4079I(enumC2941u7, c4148g7, c4077h08, 20), true, 107086204), 2);
                                                            }
                                                            if (!z38) {
                                                                int i61 = i51;
                                                                if (c4148g7 == null || (preferred = (String) c4148g7.m7333b().get(Integer.valueOf(i61))) == null) {
                                                                    preferred = (c4148g7 == null || (title = c4148g7.m7335d().getTitle()) == null) ? null : title.getPreferred();
                                                                }
                                                                AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(i61, "episode-title-"), new C6928a(new C3016L(list38, preferred, 23), true, -985665622), 2);
                                                                if (list38.size() > 1) {
                                                                    AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(i61, "episode-order-"), new C6928a(new C3933p0(16, enumC2941u7), true, 1996401789), 2);
                                                                }
                                                                boolean isEmpty = list38.isEmpty();
                                                                InterfaceC5122Z interfaceC5122Z45 = interfaceC5122Z35;
                                                                Set set9 = set6;
                                                                if (isEmpty) {
                                                                    interfaceC5122Z42 = interfaceC5122Z45;
                                                                    c4077h07 = c4077h08;
                                                                    list37 = list38;
                                                                    set8 = set9;
                                                                } else {
                                                                    String m16467u = AbstractC10303E.m16467u(i61, "audio-");
                                                                    c4077h07 = c4077h08;
                                                                    C4772H c4772h = new C4772H(list38, z35, interfaceC5122Z45, set9, c5130d011, 5);
                                                                    interfaceC5122Z42 = interfaceC5122Z45;
                                                                    list37 = list38;
                                                                    set8 = set9;
                                                                    AbstractC0203L.m501b(interfaceC0425y, m16467u, new C6928a(c4772h, true, 1293805950), 2);
                                                                }
                                                                int size3 = list37.size();
                                                                List list39 = list37;
                                                                List list40 = list31;
                                                                InterfaceC5122Z interfaceC5122Z46 = interfaceC5122Z40;
                                                                if (size3 > 12) {
                                                                    c9295g77 = c9295g78;
                                                                    AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(i61, "episode-search-"), new C6928a(new C10007u1(1, interfaceC5122Z46, list40), true, 591210111), 2);
                                                                } else {
                                                                    c9295g77 = c9295g78;
                                                                }
                                                                List list41 = list35;
                                                                if (list41.size() <= 1 || !AbstractC7049p.m12354c1((String) interfaceC5122Z46.getValue())) {
                                                                    c9181u74 = c9181u75;
                                                                    c9180u62 = c9180u64;
                                                                } else {
                                                                    c9180u62 = c9180u64;
                                                                    c9181u74 = c9181u75;
                                                                    AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(i61, "episode-ranges-"), new C6928a(new C9619D3(list41, c9180u64, i57, c5130d010, 0), true, -111385728), 2);
                                                                }
                                                                if (c4148g7 != null && c4148g7.f15388i && list39.isEmpty()) {
                                                                    AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(i61, "episode-loading-"), new C6928a(new C9669J(6, c9180u62), true, -813981567), 2);
                                                                }
                                                                if (!AbstractC7049p.m12354c1((String) interfaceC5122Z46.getValue()) && list40.isEmpty()) {
                                                                    AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(i61, "episode-empty-search-"), new C6928a(new C9696M(2, interfaceC5122Z46, c9180u62), true, -1516577406), 2);
                                                                }
                                                                interfaceC0425y.mo988c(list40.size(), new C8382d(new C5965X(i61), 12, list40), new C7295r1(25, list40, false), new C6928a(new C9673J3(list40, c9295g77, c9181u74, i61, interfaceC5122Z42, set8, set7, c9132p25, list36), true, -1091073711));
                                                            }
                                                            return C0900B.f3255a;
                                                        }
                                                        AbstractC0203L.m501b(interfaceC0425y, "reader-connection", new C6928a(new C9669J(7, c9180u64), true, -464949151), 2);
                                                        AbstractC0203L.m501b(interfaceC0425y, "chapter-title", new C6928a(new C7206H0(7, interfaceC5122Z43), true, 1895462104), 2);
                                                        int size4 = ((List) interfaceC5122Z43.getValue()).size();
                                                        InterfaceC5122Z interfaceC5122Z47 = interfaceC5122Z37;
                                                        if (size4 > 1) {
                                                            AbstractC0203L.m501b(interfaceC0425y, "chapter-order", new C6928a(new C3016L(enumC2941u7, 24, interfaceC5122Z47), true, 2023963132), 2);
                                                        }
                                                        if (((Boolean) interfaceC5122Z41.getValue()).booleanValue()) {
                                                            AbstractC0203L.m501b(interfaceC0425y, "chapter-loading", new C6928a(new C9669J(8, c9180u64), true, 1443382195), 2);
                                                        }
                                                        int size5 = ((List) interfaceC5122Z43.getValue()).size();
                                                        InterfaceC5122Z interfaceC5122Z48 = interfaceC5122Z34;
                                                        List list42 = list33;
                                                        if (size5 > 12) {
                                                            AbstractC0203L.m501b(interfaceC0425y, "chapter-search", new C6928a(new C4079I(interfaceC5122Z47, interfaceC5122Z48, list42, 21), true, 558646388), 2);
                                                        }
                                                        List list43 = list34;
                                                        if (list43.size() <= 1 || !AbstractC7049p.m12354c1((String) interfaceC5122Z48.getValue())) {
                                                            c9180u63 = c9180u64;
                                                        } else {
                                                            c9180u63 = c9180u64;
                                                            AbstractC0203L.m501b(interfaceC0425y, "chapter-ranges", new C6928a(new C7245b(list43, c9180u64, c0396i3, i45, interfaceC5122Z47, c5130d09), true, -326089419), 2);
                                                        }
                                                        if (!AbstractC7049p.m12354c1((String) interfaceC5122Z48.getValue()) && list42.isEmpty()) {
                                                            AbstractC0203L.m501b(interfaceC0425y, "chapter-empty-search", new C6928a(new C9696M(3, interfaceC5122Z48, c9180u63), true, -1210825226), 2);
                                                        }
                                                        i58 = i60;
                                                        interfaceC0425y.mo988c(list42.size(), new C8382d(new C6976W(22), 11, list42), new C7295r1(24, list42, false), new C6928a(new C9664I3(list42, str12, c5399s24, c9295g78, interfaceC10248g3, interfaceC1599e13, c9181u75, i58), true, -1091073711));
                                                        c4077h07 = c4077h08;
                                                        c9180u62 = c9180u63;
                                                        if (z37) {
                                                            str14 = (String) interfaceC5122Z36.getValue();
                                                        } else {
                                                            InterfaceC3532w interfaceC3532w2 = (InterfaceC3532w) interfaceC5122Z38.getValue();
                                                            C3529t c3529t = interfaceC3532w2 instanceof C3529t ? (C3529t) interfaceC3532w2 : null;
                                                            if (c3529t != null) {
                                                                str13 = c3529t.f12818a.f11450b;
                                                                if (str13 != null) {
                                                                    AbstractC0203L.m501b(interfaceC0425y, "error", new C6928a(new C9767U(c9180u62, str13, z37, c5130d012, c4077h07, i58), true, -1631198504), 2);
                                                                }
                                                                return C0900B.f3255a;
                                                            }
                                                        }
                                                        str13 = str14;
                                                        if (str13 != null) {
                                                        }
                                                        return C0900B.f3255a;
                                                    }
                                                };
                                                c5155q3 = c5155q;
                                                c9181u73 = c9181u7;
                                                c5155q3.m8525i0(m8497O23);
                                            } else {
                                                c9181u73 = c9181u7;
                                                i26 = i8;
                                                c5155q3 = c5155q2;
                                            }
                                            c5155q3.m8539t();
                                            AbstractC12295c.m19526c(m493a, null, m10192c, m577h, null, null, false, (InterfaceC5042c) m8497O23, c5155q, 24960, 234);
                                        }
                                    } else {
                                        list2 = AbstractC3489c.m6470l0(AbstractC3489c.m6438R((String) interfaceC5122Z14.getValue(), list12), enumC2941u3);
                                    }
                                    list13 = list2;
                                    Integer valueOf92 = Integer.valueOf(i17);
                                    Boolean valueOf102 = Boolean.valueOf(z23);
                                    enumC2941u4 = enumC2941u3;
                                    c5155q2.m8506Y(-1746271574);
                                    c4077h03 = c4077h02;
                                    m8522h = c5155q2.m8522h(z23) | c5155q2.m8524i(c4077h03) | (i34 != 32);
                                    m8497O19 = c5155q2.m8497O();
                                    if (m8522h) {
                                    }
                                    list14 = list12;
                                    ?? r112 = r20;
                                    m8497O19 = new C10018v3(z23, c4077h03, i17, r112);
                                    c5155q2.m8525i0(m8497O19);
                                    media = r112;
                                    c5155q2.m8539t();
                                    AbstractC5157r.m8586h(valueOf92, valueOf102, (InterfaceC5044e) m8497O19, c5155q2);
                                    Boolean valueOf112 = Boolean.valueOf(z23);
                                    c4148g2 = c4148g;
                                    if (c4148g2 == null) {
                                    }
                                    c5155q2.m8506Y(-1746271574);
                                    final List list312 = list13;
                                    int i362 = i14;
                                    m8524i3 = (i362 != 4) | c5155q2.m8524i(c4148g2) | c5155q2.m8522h(z23);
                                    m8497O20 = c5155q2.m8497O();
                                    if (!m8524i3) {
                                    }
                                    m8497O20 = new C10027w3(c4148g2, z23, c9181u72, null);
                                    c5155q2.m8525i0(m8497O20);
                                    c5155q2.m8539t();
                                    Media.Companion companion2 = Media.Companion;
                                    AbstractC5157r.m8586h(valueOf112, m7335d, (InterfaceC5044e) m8497O20, c5155q2);
                                    Boolean valueOf122 = Boolean.valueOf(z23);
                                    Boolean valueOf132 = Boolean.valueOf(z24);
                                    Integer valueOf142 = Integer.valueOf(i35);
                                    Integer valueOf152 = Integer.valueOf(c5130d03.m8389f());
                                    Object[] objArr52 = new Object[4];
                                    objArr52[0] = valueOf122;
                                    objArr52[c6] = valueOf132;
                                    objArr52[2] = valueOf142;
                                    objArr52[3] = valueOf152;
                                    c5155q2.m8506Y(-1224400529);
                                    z27 = z24;
                                    m8522h2 = c5155q2.m8522h(z23) | c5155q2.m8522h(z27) | c5155q2.m8520g(interfaceC5122Z31) | c5155q2.m8524i(c4077h03) | c5155q2.m8516e(i35);
                                    m8497O21 = c5155q2.m8497O();
                                    if (m8522h2) {
                                    }
                                    interfaceC5122Z16 = interfaceC5122Z31;
                                    z28 = z27;
                                    m8497O21 = new C10045y3(z23, z28, interfaceC5122Z16, c4077h03, i35, null);
                                    c5155q2.m8525i0(m8497O21);
                                    c5155q2.m8539t();
                                    AbstractC5157r.m8590j(objArr52, (InterfaceC5044e) m8497O21, c5155q2);
                                    Integer valueOf162 = Integer.valueOf(i8);
                                    Integer valueOf172 = Integer.valueOf(c5130d02.m8389f());
                                    Boolean valueOf182 = Boolean.valueOf(z23);
                                    Integer valueOf192 = Integer.valueOf(m8389f);
                                    objArr = new Object[4];
                                    objArr[0] = valueOf162;
                                    objArr[c6] = valueOf172;
                                    objArr[2] = valueOf182;
                                    objArr[3] = valueOf192;
                                    c5155q2.m8506Y(-1224400529);
                                    interfaceC5122Z17 = interfaceC5122Z5;
                                    interfaceC5122Z18 = interfaceC5122Z6;
                                    interfaceC5122Z19 = interfaceC5122Z9;
                                    c9132p22 = c9132p2;
                                    m8522h3 = (i34 != 32) | c5155q2.m8522h(z23) | c5155q2.m8520g(interfaceC5122Z17) | c5155q2.m8520g(interfaceC5122Z18) | c5155q2.m8520g(interfaceC5122Z19) | c5155q2.m8524i(c5399s2) | c5155q2.m8520g(interfaceC5122Z32) | c5155q2.m8524i(context) | c5155q2.m8520g(c9132p22) | (i362 != 4) | c5155q2.m8520g(interfaceC5122Z7);
                                    m8497O22 = c5155q2.m8497O();
                                    if (m8522h3) {
                                    }
                                    c4077h04 = c4077h03;
                                    c9132p23 = c9132p22;
                                    i21 = i35;
                                    interfaceC5122Z20 = interfaceC5122Z17;
                                    interfaceC5122Z21 = interfaceC5122Z18;
                                    interfaceC5122Z22 = interfaceC5122Z19;
                                    i22 = i34;
                                    c5112u = c5112u2;
                                    interfaceC5122Z23 = interfaceC5122Z16;
                                    list15 = list29;
                                    interfaceC5122Z24 = interfaceC5122Z14;
                                    c5130d04 = c5130d06;
                                    c9295g73 = c9295g72;
                                    list16 = list28;
                                    c5130d05 = c5130d08;
                                    num6 = num9;
                                    z29 = z26;
                                    enumC2941u5 = enumC2941u4;
                                    i23 = m6301E2;
                                    list17 = list14;
                                    list18 = list11;
                                    c0396i2 = c0396i;
                                    i24 = i18;
                                    interfaceC5122Z25 = interfaceC5122Z13;
                                    c4148g3 = c4148g2;
                                    objArr2 = objArr;
                                    interfaceC5122Z26 = interfaceC5122Z7;
                                    m8497O22 = new C9592A3(z23, c5399s2, context, c9132p23, interfaceC5122Z21, interfaceC5122Z20, interfaceC5122Z22, interfaceC5122Z32, i8, c9181u72, interfaceC5122Z26, null);
                                    c5155q2.m8525i0(m8497O22);
                                    c5155q2.m8539t();
                                    AbstractC5157r.m8590j(objArr2, (InterfaceC5044e) m8497O22, c5155q2);
                                    FillElement fillElement2 = AbstractC6079e.f24408c;
                                    WeakHashMap weakHashMap2 = C0194G0.f664w;
                                    InterfaceC7738q m493a2 = AbstractC0200J0.m493a(fillElement2, C0222c.m557f(c5155q2).f675k);
                                    C0253r0 m10192c2 = AbstractC6075a.m10192c(0.0f, 0.0f, 0.0f, 28, 7);
                                    C0230g m577h2 = AbstractC0240l.m577h(10);
                                    c5155q2.m8506Y(-1224400529);
                                    if (i362 != 4) {
                                    }
                                    final Integer num102 = num4;
                                    final List list322 = list17;
                                    final boolean z342 = z28;
                                    final C9295g7 c9295g762 = c9295g73;
                                    final Integer num112 = num6;
                                    int i372 = c8 | (c5155q2.m8520g(c9132p23) ? 1 : 0) | (c5155q2.m8520g(c9180u6) ? 1 : 0) | (c5155q2.m8522h(z23) ? 1 : 0) | (c5155q2.m8520g(num102) ? 1 : 0) | (c5155q2.m8524i(list322) ? 1 : 0) | (c5155q2.m8522h(z342) ? 1 : 0) | (c5155q2.m8520g(c9295g762) ? 1 : 0) | (c5155q2.m8520g(num112) ? 1 : 0) | (c5155q2.m8520g(interfaceC5122Z21) ? 1 : 0) | (c5155q2.m8524i(c5399s2) ? 1 : 0);
                                    if (i22 != 32) {
                                    }
                                    final int i382 = i31;
                                    int i392 = i372 | c6 | (c5155q2.m8516e(i382) ? 1 : 0);
                                    final InterfaceC5122Z interfaceC5122Z332 = interfaceC5122Z8;
                                    int i402 = i392 | (c5155q2.m8520g(interfaceC5122Z332) ? 1 : 0) | (c5155q2.m8516e(enumC2941u5.ordinal()) ? 1 : 0) | (c5155q2.m8520g(interfaceC5122Z26) ? 1 : 0) | (c5155q2.m8520g(interfaceC5122Z20) ? 1 : 0);
                                    final InterfaceC5122Z interfaceC5122Z342 = interfaceC5122Z25;
                                    int i412 = i402 | (c5155q2.m8520g(interfaceC5122Z342) ? 1 : 0);
                                    final List list332 = list16;
                                    int i422 = i412 | (c5155q2.m8524i(list332) ? 1 : 0);
                                    final List list342 = list18;
                                    int i432 = i422 | (c5155q2.m8524i(list342) ? 1 : 0);
                                    final C0396I c0396i32 = c0396i2;
                                    int i442 = i432 | (c5155q2.m8520g(c0396i32) ? 1 : 0);
                                    final int i452 = i24;
                                    int i462 = i442 | (c5155q2.m8516e(i452) ? 1 : 0);
                                    final C5130d0 c5130d092 = c5130d04;
                                    int i472 = i462 | (c5155q2.m8520g(c5130d092) ? 1 : 0) | (c5155q2.m8520g(str12) ? 1 : 0);
                                    final InterfaceC10248g interfaceC10248g32 = interfaceC10248g;
                                    int i482 = i472 | (c5155q2.m8524i(interfaceC10248g32) ? 1 : 0) | (c5155q2.m8520g(interfaceC1599e1) ? 1 : 0);
                                    final C4148g c4148g62 = c4148g3;
                                    int i492 = i482 | (c5155q2.m8524i(c4148g62) ? 1 : 0);
                                    final C4077H0 c4077h062 = c4077h04;
                                    int i502 = i492 | (c5155q2.m8524i(c4077h062) ? 1 : 0);
                                    final int i512 = i21;
                                    int i522 = i502 | (c5155q2.m8516e(i512) ? 1 : 0);
                                    final InterfaceC5122Z interfaceC5122Z352 = interfaceC5122Z23;
                                    int i532 = i522 | (c5155q2.m8520g(interfaceC5122Z352) ? 1 : 0) | (c5155q2.m8524i(set6) ? 1 : 0);
                                    final boolean z352 = z29;
                                    int i542 = i532 | (c5155q2.m8522h(z352) ? 1 : 0) | (c5155q2.m8520g(c5130d03) ? 1 : 0) | (c5155q2.m8520g(interfaceC5122Z24) ? 1 : 0) | (c5155q2.m8524i(list312) ? 1 : 0);
                                    final List list352 = list15;
                                    int i552 = i542 | (c5155q2.m8524i(list352) ? 1 : 0) | (c5155q2.m8516e(i23) ? 1 : 0);
                                    final C5130d0 c5130d0102 = c5130d05;
                                    int i562 = i552 | (c5155q2.m8520g(c5130d0102) ? 1 : 0) | (c5155q2.m8524i(set2) ? 1 : 0);
                                    final List list362 = list7;
                                    i25 = i562 | (c5155q2.m8524i(list362) ? 1 : 0) | (c5155q2.m8520g(interfaceC5122Z22) ? 1 : 0) | (c5155q2.m8520g(interfaceC5122Z10) ? 1 : 0) | (c5155q2.m8520g(c5130d02) ? 1 : 0);
                                    m8497O23 = c5155q2.m8497O();
                                    final boolean z362 = z23;
                                    if (i25 == 0) {
                                    }
                                    final InterfaceC5122Z interfaceC5122Z362 = interfaceC5122Z22;
                                    final C5130d0 c5130d0112 = c5130d03;
                                    final C5399s2 c5399s232 = c5399s2;
                                    final InterfaceC5122Z interfaceC5122Z372 = interfaceC5122Z26;
                                    final InterfaceC5122Z interfaceC5122Z382 = interfaceC5122Z10;
                                    final int i572 = i23;
                                    final C9132P2 c9132p242 = c9132p23;
                                    final InterfaceC5122Z interfaceC5122Z392 = interfaceC5122Z21;
                                    final C5130d0 c5130d0122 = c5130d02;
                                    final Set set72 = set2;
                                    final InterfaceC1599e1 interfaceC1599e132 = interfaceC1599e1;
                                    final InterfaceC5122Z interfaceC5122Z402 = interfaceC5122Z24;
                                    i26 = i8;
                                    final InterfaceC5122Z interfaceC5122Z412 = interfaceC5122Z20;
                                    m8497O23 = new InterfaceC5042c() { // from class: l5.s3
                                        /* JADX WARN: Removed duplicated region for block: B:27:0x03af  */
                                        @Override // p186V6.InterfaceC5042c
                                        /* renamed from: c */
                                        /*
                                            Code decompiled incorrectly, please refer to instructions dump.
                                        */
                                        public final Object mo350c(Object obj7) {
                                            int i58;
                                            String preferred;
                                            MediaTitle title;
                                            InterfaceC5122Z interfaceC5122Z42;
                                            C4077H0 c4077h07;
                                            List list37;
                                            Set set8;
                                            C9295g7 c9295g77;
                                            C9181U7 c9181u74;
                                            C9180U6 c9180u62;
                                            String str13;
                                            C9180U6 c9180u63;
                                            InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj7;
                                            AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyColumn");
                                            C9181U7 c9181u75 = c9181u7;
                                            C9132P2 c9132p25 = c9132p242;
                                            AbstractC0203L.m501b(interfaceC0425y, "heading", new C6928a(new C9749S(c9181u75, c9132p25, 3), true, -884444922), 2);
                                            List list38 = list322;
                                            InterfaceC5122Z interfaceC5122Z43 = interfaceC5122Z392;
                                            int i59 = i382;
                                            C9180U6 c9180u64 = c9180u6;
                                            boolean z37 = z362;
                                            int i60 = i26;
                                            InterfaceC5122Z interfaceC5122Z44 = interfaceC5122Z332;
                                            Integer num12 = num102;
                                            boolean z38 = z342;
                                            C9295g7 c9295g78 = c9295g762;
                                            Integer num13 = num112;
                                            C5399s2 c5399s24 = c5399s232;
                                            AbstractC0203L.m501b(interfaceC0425y, "metadata", new C6928a(new C9655H3(c9132p25, c9180u64, z37, c9181u75, i60, interfaceC5122Z44, num12, list38, z38, c9295g78, num13, interfaceC5122Z43, c5399s24, i59), true, -1039708611), 2);
                                            C4077H0 c4077h08 = c4077h062;
                                            EnumC2941u enumC2941u7 = enumC2941u5;
                                            String str14 = null;
                                            if (!z37) {
                                                i58 = i60;
                                                C4148g c4148g7 = c4148g62;
                                                if (c4148g7 != null && c4148g7.m7334c().size() > 1) {
                                                    AbstractC0203L.m501b(interfaceC0425y, "season-title", new C6928a(new C4097O(c4148g7, 1), true, -1121623035), 2);
                                                    AbstractC0203L.m501b(interfaceC0425y, "season-picker", new C6928a(new C4079I(enumC2941u7, c4148g7, c4077h08, 20), true, 107086204), 2);
                                                }
                                                if (!z38) {
                                                    int i61 = i512;
                                                    if (c4148g7 == null || (preferred = (String) c4148g7.m7333b().get(Integer.valueOf(i61))) == null) {
                                                        preferred = (c4148g7 == null || (title = c4148g7.m7335d().getTitle()) == null) ? null : title.getPreferred();
                                                    }
                                                    AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(i61, "episode-title-"), new C6928a(new C3016L(list38, preferred, 23), true, -985665622), 2);
                                                    if (list38.size() > 1) {
                                                        AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(i61, "episode-order-"), new C6928a(new C3933p0(16, enumC2941u7), true, 1996401789), 2);
                                                    }
                                                    boolean isEmpty = list38.isEmpty();
                                                    InterfaceC5122Z interfaceC5122Z45 = interfaceC5122Z352;
                                                    Set set9 = set6;
                                                    if (isEmpty) {
                                                        interfaceC5122Z42 = interfaceC5122Z45;
                                                        c4077h07 = c4077h08;
                                                        list37 = list38;
                                                        set8 = set9;
                                                    } else {
                                                        String m16467u = AbstractC10303E.m16467u(i61, "audio-");
                                                        c4077h07 = c4077h08;
                                                        C4772H c4772h = new C4772H(list38, z352, interfaceC5122Z45, set9, c5130d0112, 5);
                                                        interfaceC5122Z42 = interfaceC5122Z45;
                                                        list37 = list38;
                                                        set8 = set9;
                                                        AbstractC0203L.m501b(interfaceC0425y, m16467u, new C6928a(c4772h, true, 1293805950), 2);
                                                    }
                                                    int size3 = list37.size();
                                                    List list39 = list37;
                                                    List list40 = list312;
                                                    InterfaceC5122Z interfaceC5122Z46 = interfaceC5122Z402;
                                                    if (size3 > 12) {
                                                        c9295g77 = c9295g78;
                                                        AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(i61, "episode-search-"), new C6928a(new C10007u1(1, interfaceC5122Z46, list40), true, 591210111), 2);
                                                    } else {
                                                        c9295g77 = c9295g78;
                                                    }
                                                    List list41 = list352;
                                                    if (list41.size() <= 1 || !AbstractC7049p.m12354c1((String) interfaceC5122Z46.getValue())) {
                                                        c9181u74 = c9181u75;
                                                        c9180u62 = c9180u64;
                                                    } else {
                                                        c9180u62 = c9180u64;
                                                        c9181u74 = c9181u75;
                                                        AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(i61, "episode-ranges-"), new C6928a(new C9619D3(list41, c9180u64, i572, c5130d0102, 0), true, -111385728), 2);
                                                    }
                                                    if (c4148g7 != null && c4148g7.f15388i && list39.isEmpty()) {
                                                        AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(i61, "episode-loading-"), new C6928a(new C9669J(6, c9180u62), true, -813981567), 2);
                                                    }
                                                    if (!AbstractC7049p.m12354c1((String) interfaceC5122Z46.getValue()) && list40.isEmpty()) {
                                                        AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(i61, "episode-empty-search-"), new C6928a(new C9696M(2, interfaceC5122Z46, c9180u62), true, -1516577406), 2);
                                                    }
                                                    interfaceC0425y.mo988c(list40.size(), new C8382d(new C5965X(i61), 12, list40), new C7295r1(25, list40, false), new C6928a(new C9673J3(list40, c9295g77, c9181u74, i61, interfaceC5122Z42, set8, set72, c9132p25, list362), true, -1091073711));
                                                }
                                                return C0900B.f3255a;
                                            }
                                            AbstractC0203L.m501b(interfaceC0425y, "reader-connection", new C6928a(new C9669J(7, c9180u64), true, -464949151), 2);
                                            AbstractC0203L.m501b(interfaceC0425y, "chapter-title", new C6928a(new C7206H0(7, interfaceC5122Z43), true, 1895462104), 2);
                                            int size4 = ((List) interfaceC5122Z43.getValue()).size();
                                            InterfaceC5122Z interfaceC5122Z47 = interfaceC5122Z372;
                                            if (size4 > 1) {
                                                AbstractC0203L.m501b(interfaceC0425y, "chapter-order", new C6928a(new C3016L(enumC2941u7, 24, interfaceC5122Z47), true, 2023963132), 2);
                                            }
                                            if (((Boolean) interfaceC5122Z412.getValue()).booleanValue()) {
                                                AbstractC0203L.m501b(interfaceC0425y, "chapter-loading", new C6928a(new C9669J(8, c9180u64), true, 1443382195), 2);
                                            }
                                            int size5 = ((List) interfaceC5122Z43.getValue()).size();
                                            InterfaceC5122Z interfaceC5122Z48 = interfaceC5122Z342;
                                            List list42 = list332;
                                            if (size5 > 12) {
                                                AbstractC0203L.m501b(interfaceC0425y, "chapter-search", new C6928a(new C4079I(interfaceC5122Z47, interfaceC5122Z48, list42, 21), true, 558646388), 2);
                                            }
                                            List list43 = list342;
                                            if (list43.size() <= 1 || !AbstractC7049p.m12354c1((String) interfaceC5122Z48.getValue())) {
                                                c9180u63 = c9180u64;
                                            } else {
                                                c9180u63 = c9180u64;
                                                AbstractC0203L.m501b(interfaceC0425y, "chapter-ranges", new C6928a(new C7245b(list43, c9180u64, c0396i32, i452, interfaceC5122Z47, c5130d092), true, -326089419), 2);
                                            }
                                            if (!AbstractC7049p.m12354c1((String) interfaceC5122Z48.getValue()) && list42.isEmpty()) {
                                                AbstractC0203L.m501b(interfaceC0425y, "chapter-empty-search", new C6928a(new C9696M(3, interfaceC5122Z48, c9180u63), true, -1210825226), 2);
                                            }
                                            i58 = i60;
                                            interfaceC0425y.mo988c(list42.size(), new C8382d(new C6976W(22), 11, list42), new C7295r1(24, list42, false), new C6928a(new C9664I3(list42, str12, c5399s24, c9295g78, interfaceC10248g32, interfaceC1599e132, c9181u75, i58), true, -1091073711));
                                            c4077h07 = c4077h08;
                                            c9180u62 = c9180u63;
                                            if (z37) {
                                                str14 = (String) interfaceC5122Z362.getValue();
                                            } else {
                                                InterfaceC3532w interfaceC3532w2 = (InterfaceC3532w) interfaceC5122Z382.getValue();
                                                C3529t c3529t = interfaceC3532w2 instanceof C3529t ? (C3529t) interfaceC3532w2 : null;
                                                if (c3529t != null) {
                                                    str13 = c3529t.f12818a.f11450b;
                                                    if (str13 != null) {
                                                        AbstractC0203L.m501b(interfaceC0425y, "error", new C6928a(new C9767U(c9180u62, str13, z37, c5130d0122, c4077h07, i58), true, -1631198504), 2);
                                                    }
                                                    return C0900B.f3255a;
                                                }
                                            }
                                            str13 = str14;
                                            if (str13 != null) {
                                            }
                                            return C0900B.f3255a;
                                        }
                                    };
                                    c5155q3 = c5155q;
                                    c9181u73 = c9181u7;
                                    c5155q3.m8525i0(m8497O23);
                                    c5155q3.m8539t();
                                    AbstractC12295c.m19526c(m493a2, null, m10192c2, m577h2, null, null, false, (InterfaceC5042c) m8497O23, c5155q, 24960, 234);
                                }
                            }
                            z25 = false;
                            C9703M6 c9703m63 = (C9703M6) interfaceC5122Z31.getValue();
                            c5155q2.m8506Y(-1633490746);
                            list12 = list9;
                            m8520g8 = c5155q2.m8520g(list12) | c5155q2.m8520g(c9703m63);
                            m8497O17 = c5155q2.m8497O();
                            if (m8520g8) {
                            }
                            C1332j c1332j2 = new C1332j();
                            ArrayList arrayList32 = new ArrayList();
                            while (r18.hasNext()) {
                            }
                            z26 = z25;
                            size = arrayList32.size();
                            c5130d03 = c5130d07;
                            i19 = 0;
                            while (i19 < size) {
                            }
                            C9703M6 c9703m622 = (C9703M6) interfaceC5122Z31.getValue();
                            if (c9703m622 != null) {
                            }
                            if (set3 != null) {
                            }
                            c1332j2.addAll(set);
                            m8497O17 = AbstractC12295c.m19531h(c1332j2);
                            c5155q2.m8525i0(m8497O17);
                            final Set set62 = (Set) m8497O17;
                            c5155q2.m8539t();
                            c5155q2.m8506Y(-1633490746);
                            m8520g9 = c5155q2.m8520g(list12) | c5155q2.m8516e(enumC2941u2.ordinal());
                            Object m8497O302 = c5155q2.m8497O();
                            if (m8520g9) {
                            }
                            enumC2941u3 = enumC2941u2;
                            m6468k0 = AbstractC3489c.m6468k0(AbstractC3489c.m6435O(list12), enumC2941u3);
                            c5155q2.m8525i0(m6468k0);
                            List list292 = (List) m6468k0;
                            c5155q2.m8539t();
                            c5155q2.m8506Y(5004770);
                            m8516e4 = c5155q2.m8516e(i35);
                            m8497O18 = c5155q2.m8497O();
                            if (!m8516e4) {
                            }
                            m8497O18 = AbstractC5157r.m8564S("", C5112U.f20651r);
                            c5155q2.m8525i0(m8497O18);
                            interfaceC5122Z14 = (InterfaceC5122Z) m8497O18;
                            c5155q2.m8539t();
                            int size22 = list12.size();
                            c5155q2.m8506Y(-1746271574);
                            m8516e5 = c5155q2.m8516e(size22) | c5155q2.m8516e(i35) | c5155q2.m8516e(enumC2941u3.ordinal());
                            Object m8497O312 = c5155q2.m8497O();
                            if (m8516e5) {
                            }
                            if (c9295g72 != null) {
                            }
                            m8562Q3 = AbstractC5157r.m8562Q(i20);
                            c5155q2.m8525i0(m8562Q3);
                            C5130d0 c5130d082 = (C5130d0) m8562Q3;
                            c5155q2.m8539t();
                            InterfaceC5122Z interfaceC5122Z322 = interfaceC5122Z15;
                            int m6301E22 = AbstractC3487a.m6301E(c5130d082.m8389f(), 0, AbstractC3487a.m6297A(list292.size() - 1, 0));
                            if (AbstractC7049p.m12354c1((String) interfaceC5122Z14.getValue())) {
                            }
                            list13 = list2;
                            Integer valueOf922 = Integer.valueOf(i17);
                            Boolean valueOf1022 = Boolean.valueOf(z23);
                            enumC2941u4 = enumC2941u3;
                            c5155q2.m8506Y(-1746271574);
                            c4077h03 = c4077h02;
                            m8522h = c5155q2.m8522h(z23) | c5155q2.m8524i(c4077h03) | (i34 != 32);
                            m8497O19 = c5155q2.m8497O();
                            if (m8522h) {
                            }
                            list14 = list12;
                            ?? r1122 = r20;
                            m8497O19 = new C10018v3(z23, c4077h03, i17, r1122);
                            c5155q2.m8525i0(m8497O19);
                            media = r1122;
                            c5155q2.m8539t();
                            AbstractC5157r.m8586h(valueOf922, valueOf1022, (InterfaceC5044e) m8497O19, c5155q2);
                            Boolean valueOf1122 = Boolean.valueOf(z23);
                            c4148g2 = c4148g;
                            if (c4148g2 == null) {
                            }
                            c5155q2.m8506Y(-1746271574);
                            final List list3122 = list13;
                            int i3622 = i14;
                            m8524i3 = (i3622 != 4) | c5155q2.m8524i(c4148g2) | c5155q2.m8522h(z23);
                            m8497O20 = c5155q2.m8497O();
                            if (!m8524i3) {
                            }
                            m8497O20 = new C10027w3(c4148g2, z23, c9181u72, null);
                            c5155q2.m8525i0(m8497O20);
                            c5155q2.m8539t();
                            Media.Companion companion22 = Media.Companion;
                            AbstractC5157r.m8586h(valueOf1122, m7335d, (InterfaceC5044e) m8497O20, c5155q2);
                            Boolean valueOf1222 = Boolean.valueOf(z23);
                            Boolean valueOf1322 = Boolean.valueOf(z24);
                            Integer valueOf1422 = Integer.valueOf(i35);
                            Integer valueOf1522 = Integer.valueOf(c5130d03.m8389f());
                            Object[] objArr522 = new Object[4];
                            objArr522[0] = valueOf1222;
                            objArr522[c6] = valueOf1322;
                            objArr522[2] = valueOf1422;
                            objArr522[3] = valueOf1522;
                            c5155q2.m8506Y(-1224400529);
                            z27 = z24;
                            m8522h2 = c5155q2.m8522h(z23) | c5155q2.m8522h(z27) | c5155q2.m8520g(interfaceC5122Z31) | c5155q2.m8524i(c4077h03) | c5155q2.m8516e(i35);
                            m8497O21 = c5155q2.m8497O();
                            if (m8522h2) {
                            }
                            interfaceC5122Z16 = interfaceC5122Z31;
                            z28 = z27;
                            m8497O21 = new C10045y3(z23, z28, interfaceC5122Z16, c4077h03, i35, null);
                            c5155q2.m8525i0(m8497O21);
                            c5155q2.m8539t();
                            AbstractC5157r.m8590j(objArr522, (InterfaceC5044e) m8497O21, c5155q2);
                            Integer valueOf1622 = Integer.valueOf(i8);
                            Integer valueOf1722 = Integer.valueOf(c5130d02.m8389f());
                            Boolean valueOf1822 = Boolean.valueOf(z23);
                            Integer valueOf1922 = Integer.valueOf(m8389f);
                            objArr = new Object[4];
                            objArr[0] = valueOf1622;
                            objArr[c6] = valueOf1722;
                            objArr[2] = valueOf1822;
                            objArr[3] = valueOf1922;
                            c5155q2.m8506Y(-1224400529);
                            interfaceC5122Z17 = interfaceC5122Z5;
                            interfaceC5122Z18 = interfaceC5122Z6;
                            interfaceC5122Z19 = interfaceC5122Z9;
                            c9132p22 = c9132p2;
                            m8522h3 = (i34 != 32) | c5155q2.m8522h(z23) | c5155q2.m8520g(interfaceC5122Z17) | c5155q2.m8520g(interfaceC5122Z18) | c5155q2.m8520g(interfaceC5122Z19) | c5155q2.m8524i(c5399s2) | c5155q2.m8520g(interfaceC5122Z322) | c5155q2.m8524i(context) | c5155q2.m8520g(c9132p22) | (i3622 != 4) | c5155q2.m8520g(interfaceC5122Z7);
                            m8497O22 = c5155q2.m8497O();
                            if (m8522h3) {
                            }
                            c4077h04 = c4077h03;
                            c9132p23 = c9132p22;
                            i21 = i35;
                            interfaceC5122Z20 = interfaceC5122Z17;
                            interfaceC5122Z21 = interfaceC5122Z18;
                            interfaceC5122Z22 = interfaceC5122Z19;
                            i22 = i34;
                            c5112u = c5112u2;
                            interfaceC5122Z23 = interfaceC5122Z16;
                            list15 = list292;
                            interfaceC5122Z24 = interfaceC5122Z14;
                            c5130d04 = c5130d06;
                            c9295g73 = c9295g72;
                            list16 = list28;
                            c5130d05 = c5130d082;
                            num6 = num9;
                            z29 = z26;
                            enumC2941u5 = enumC2941u4;
                            i23 = m6301E22;
                            list17 = list14;
                            list18 = list11;
                            c0396i2 = c0396i;
                            i24 = i18;
                            interfaceC5122Z25 = interfaceC5122Z13;
                            c4148g3 = c4148g2;
                            objArr2 = objArr;
                            interfaceC5122Z26 = interfaceC5122Z7;
                            m8497O22 = new C9592A3(z23, c5399s2, context, c9132p23, interfaceC5122Z21, interfaceC5122Z20, interfaceC5122Z22, interfaceC5122Z322, i8, c9181u72, interfaceC5122Z26, null);
                            c5155q2.m8525i0(m8497O22);
                            c5155q2.m8539t();
                            AbstractC5157r.m8590j(objArr2, (InterfaceC5044e) m8497O22, c5155q2);
                            FillElement fillElement22 = AbstractC6079e.f24408c;
                            WeakHashMap weakHashMap22 = C0194G0.f664w;
                            InterfaceC7738q m493a22 = AbstractC0200J0.m493a(fillElement22, C0222c.m557f(c5155q2).f675k);
                            C0253r0 m10192c22 = AbstractC6075a.m10192c(0.0f, 0.0f, 0.0f, 28, 7);
                            C0230g m577h22 = AbstractC0240l.m577h(10);
                            c5155q2.m8506Y(-1224400529);
                            if (i3622 != 4) {
                            }
                            final Integer num1022 = num4;
                            final List list3222 = list17;
                            final boolean z3422 = z28;
                            final C9295g7 c9295g7622 = c9295g73;
                            final Integer num1122 = num6;
                            int i3722 = c8 | (c5155q2.m8520g(c9132p23) ? 1 : 0) | (c5155q2.m8520g(c9180u6) ? 1 : 0) | (c5155q2.m8522h(z23) ? 1 : 0) | (c5155q2.m8520g(num1022) ? 1 : 0) | (c5155q2.m8524i(list3222) ? 1 : 0) | (c5155q2.m8522h(z3422) ? 1 : 0) | (c5155q2.m8520g(c9295g7622) ? 1 : 0) | (c5155q2.m8520g(num1122) ? 1 : 0) | (c5155q2.m8520g(interfaceC5122Z21) ? 1 : 0) | (c5155q2.m8524i(c5399s2) ? 1 : 0);
                            if (i22 != 32) {
                            }
                            final int i3822 = i31;
                            int i3922 = i3722 | c6 | (c5155q2.m8516e(i3822) ? 1 : 0);
                            final InterfaceC5122Z interfaceC5122Z3322 = interfaceC5122Z8;
                            int i4022 = i3922 | (c5155q2.m8520g(interfaceC5122Z3322) ? 1 : 0) | (c5155q2.m8516e(enumC2941u5.ordinal()) ? 1 : 0) | (c5155q2.m8520g(interfaceC5122Z26) ? 1 : 0) | (c5155q2.m8520g(interfaceC5122Z20) ? 1 : 0);
                            final InterfaceC5122Z interfaceC5122Z3422 = interfaceC5122Z25;
                            int i4122 = i4022 | (c5155q2.m8520g(interfaceC5122Z3422) ? 1 : 0);
                            final List list3322 = list16;
                            int i4222 = i4122 | (c5155q2.m8524i(list3322) ? 1 : 0);
                            final List list3422 = list18;
                            int i4322 = i4222 | (c5155q2.m8524i(list3422) ? 1 : 0);
                            final C0396I c0396i322 = c0396i2;
                            int i4422 = i4322 | (c5155q2.m8520g(c0396i322) ? 1 : 0);
                            final int i4522 = i24;
                            int i4622 = i4422 | (c5155q2.m8516e(i4522) ? 1 : 0);
                            final C5130d0 c5130d0922 = c5130d04;
                            int i4722 = i4622 | (c5155q2.m8520g(c5130d0922) ? 1 : 0) | (c5155q2.m8520g(str12) ? 1 : 0);
                            final InterfaceC10248g interfaceC10248g322 = interfaceC10248g;
                            int i4822 = i4722 | (c5155q2.m8524i(interfaceC10248g322) ? 1 : 0) | (c5155q2.m8520g(interfaceC1599e1) ? 1 : 0);
                            final C4148g c4148g622 = c4148g3;
                            int i4922 = i4822 | (c5155q2.m8524i(c4148g622) ? 1 : 0);
                            final C4077H0 c4077h0622 = c4077h04;
                            int i5022 = i4922 | (c5155q2.m8524i(c4077h0622) ? 1 : 0);
                            final int i5122 = i21;
                            int i5222 = i5022 | (c5155q2.m8516e(i5122) ? 1 : 0);
                            final InterfaceC5122Z interfaceC5122Z3522 = interfaceC5122Z23;
                            int i5322 = i5222 | (c5155q2.m8520g(interfaceC5122Z3522) ? 1 : 0) | (c5155q2.m8524i(set62) ? 1 : 0);
                            final boolean z3522 = z29;
                            int i5422 = i5322 | (c5155q2.m8522h(z3522) ? 1 : 0) | (c5155q2.m8520g(c5130d03) ? 1 : 0) | (c5155q2.m8520g(interfaceC5122Z24) ? 1 : 0) | (c5155q2.m8524i(list3122) ? 1 : 0);
                            final List list3522 = list15;
                            int i5522 = i5422 | (c5155q2.m8524i(list3522) ? 1 : 0) | (c5155q2.m8516e(i23) ? 1 : 0);
                            final C5130d0 c5130d01022 = c5130d05;
                            int i5622 = i5522 | (c5155q2.m8520g(c5130d01022) ? 1 : 0) | (c5155q2.m8524i(set2) ? 1 : 0);
                            final List list3622 = list7;
                            i25 = i5622 | (c5155q2.m8524i(list3622) ? 1 : 0) | (c5155q2.m8520g(interfaceC5122Z22) ? 1 : 0) | (c5155q2.m8520g(interfaceC5122Z10) ? 1 : 0) | (c5155q2.m8520g(c5130d02) ? 1 : 0);
                            m8497O23 = c5155q2.m8497O();
                            final boolean z3622 = z23;
                            if (i25 == 0) {
                            }
                            final InterfaceC5122Z interfaceC5122Z3622 = interfaceC5122Z22;
                            final C5130d0 c5130d01122 = c5130d03;
                            final C5399s2 c5399s2322 = c5399s2;
                            final InterfaceC5122Z interfaceC5122Z3722 = interfaceC5122Z26;
                            final InterfaceC5122Z interfaceC5122Z3822 = interfaceC5122Z10;
                            final int i5722 = i23;
                            final C9132P2 c9132p2422 = c9132p23;
                            final InterfaceC5122Z interfaceC5122Z3922 = interfaceC5122Z21;
                            final C5130d0 c5130d01222 = c5130d02;
                            final Set set722 = set2;
                            final InterfaceC1599e1 interfaceC1599e1322 = interfaceC1599e1;
                            final InterfaceC5122Z interfaceC5122Z4022 = interfaceC5122Z24;
                            i26 = i8;
                            final InterfaceC5122Z interfaceC5122Z4122 = interfaceC5122Z20;
                            m8497O23 = new InterfaceC5042c() { // from class: l5.s3
                                /* JADX WARN: Removed duplicated region for block: B:27:0x03af  */
                                @Override // p186V6.InterfaceC5042c
                                /* renamed from: c */
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final Object mo350c(Object obj7) {
                                    int i58;
                                    String preferred;
                                    MediaTitle title;
                                    InterfaceC5122Z interfaceC5122Z42;
                                    C4077H0 c4077h07;
                                    List list37;
                                    Set set8;
                                    C9295g7 c9295g77;
                                    C9181U7 c9181u74;
                                    C9180U6 c9180u62;
                                    String str13;
                                    C9180U6 c9180u63;
                                    InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj7;
                                    AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyColumn");
                                    C9181U7 c9181u75 = c9181u7;
                                    C9132P2 c9132p25 = c9132p2422;
                                    AbstractC0203L.m501b(interfaceC0425y, "heading", new C6928a(new C9749S(c9181u75, c9132p25, 3), true, -884444922), 2);
                                    List list38 = list3222;
                                    InterfaceC5122Z interfaceC5122Z43 = interfaceC5122Z3922;
                                    int i59 = i3822;
                                    C9180U6 c9180u64 = c9180u6;
                                    boolean z37 = z3622;
                                    int i60 = i26;
                                    InterfaceC5122Z interfaceC5122Z44 = interfaceC5122Z3322;
                                    Integer num12 = num1022;
                                    boolean z38 = z3422;
                                    C9295g7 c9295g78 = c9295g7622;
                                    Integer num13 = num1122;
                                    C5399s2 c5399s24 = c5399s2322;
                                    AbstractC0203L.m501b(interfaceC0425y, "metadata", new C6928a(new C9655H3(c9132p25, c9180u64, z37, c9181u75, i60, interfaceC5122Z44, num12, list38, z38, c9295g78, num13, interfaceC5122Z43, c5399s24, i59), true, -1039708611), 2);
                                    C4077H0 c4077h08 = c4077h0622;
                                    EnumC2941u enumC2941u7 = enumC2941u5;
                                    String str14 = null;
                                    if (!z37) {
                                        i58 = i60;
                                        C4148g c4148g7 = c4148g622;
                                        if (c4148g7 != null && c4148g7.m7334c().size() > 1) {
                                            AbstractC0203L.m501b(interfaceC0425y, "season-title", new C6928a(new C4097O(c4148g7, 1), true, -1121623035), 2);
                                            AbstractC0203L.m501b(interfaceC0425y, "season-picker", new C6928a(new C4079I(enumC2941u7, c4148g7, c4077h08, 20), true, 107086204), 2);
                                        }
                                        if (!z38) {
                                            int i61 = i5122;
                                            if (c4148g7 == null || (preferred = (String) c4148g7.m7333b().get(Integer.valueOf(i61))) == null) {
                                                preferred = (c4148g7 == null || (title = c4148g7.m7335d().getTitle()) == null) ? null : title.getPreferred();
                                            }
                                            AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(i61, "episode-title-"), new C6928a(new C3016L(list38, preferred, 23), true, -985665622), 2);
                                            if (list38.size() > 1) {
                                                AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(i61, "episode-order-"), new C6928a(new C3933p0(16, enumC2941u7), true, 1996401789), 2);
                                            }
                                            boolean isEmpty = list38.isEmpty();
                                            InterfaceC5122Z interfaceC5122Z45 = interfaceC5122Z3522;
                                            Set set9 = set62;
                                            if (isEmpty) {
                                                interfaceC5122Z42 = interfaceC5122Z45;
                                                c4077h07 = c4077h08;
                                                list37 = list38;
                                                set8 = set9;
                                            } else {
                                                String m16467u = AbstractC10303E.m16467u(i61, "audio-");
                                                c4077h07 = c4077h08;
                                                C4772H c4772h = new C4772H(list38, z3522, interfaceC5122Z45, set9, c5130d01122, 5);
                                                interfaceC5122Z42 = interfaceC5122Z45;
                                                list37 = list38;
                                                set8 = set9;
                                                AbstractC0203L.m501b(interfaceC0425y, m16467u, new C6928a(c4772h, true, 1293805950), 2);
                                            }
                                            int size3 = list37.size();
                                            List list39 = list37;
                                            List list40 = list3122;
                                            InterfaceC5122Z interfaceC5122Z46 = interfaceC5122Z4022;
                                            if (size3 > 12) {
                                                c9295g77 = c9295g78;
                                                AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(i61, "episode-search-"), new C6928a(new C10007u1(1, interfaceC5122Z46, list40), true, 591210111), 2);
                                            } else {
                                                c9295g77 = c9295g78;
                                            }
                                            List list41 = list3522;
                                            if (list41.size() <= 1 || !AbstractC7049p.m12354c1((String) interfaceC5122Z46.getValue())) {
                                                c9181u74 = c9181u75;
                                                c9180u62 = c9180u64;
                                            } else {
                                                c9180u62 = c9180u64;
                                                c9181u74 = c9181u75;
                                                AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(i61, "episode-ranges-"), new C6928a(new C9619D3(list41, c9180u64, i5722, c5130d01022, 0), true, -111385728), 2);
                                            }
                                            if (c4148g7 != null && c4148g7.f15388i && list39.isEmpty()) {
                                                AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(i61, "episode-loading-"), new C6928a(new C9669J(6, c9180u62), true, -813981567), 2);
                                            }
                                            if (!AbstractC7049p.m12354c1((String) interfaceC5122Z46.getValue()) && list40.isEmpty()) {
                                                AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(i61, "episode-empty-search-"), new C6928a(new C9696M(2, interfaceC5122Z46, c9180u62), true, -1516577406), 2);
                                            }
                                            interfaceC0425y.mo988c(list40.size(), new C8382d(new C5965X(i61), 12, list40), new C7295r1(25, list40, false), new C6928a(new C9673J3(list40, c9295g77, c9181u74, i61, interfaceC5122Z42, set8, set722, c9132p25, list3622), true, -1091073711));
                                        }
                                        return C0900B.f3255a;
                                    }
                                    AbstractC0203L.m501b(interfaceC0425y, "reader-connection", new C6928a(new C9669J(7, c9180u64), true, -464949151), 2);
                                    AbstractC0203L.m501b(interfaceC0425y, "chapter-title", new C6928a(new C7206H0(7, interfaceC5122Z43), true, 1895462104), 2);
                                    int size4 = ((List) interfaceC5122Z43.getValue()).size();
                                    InterfaceC5122Z interfaceC5122Z47 = interfaceC5122Z3722;
                                    if (size4 > 1) {
                                        AbstractC0203L.m501b(interfaceC0425y, "chapter-order", new C6928a(new C3016L(enumC2941u7, 24, interfaceC5122Z47), true, 2023963132), 2);
                                    }
                                    if (((Boolean) interfaceC5122Z4122.getValue()).booleanValue()) {
                                        AbstractC0203L.m501b(interfaceC0425y, "chapter-loading", new C6928a(new C9669J(8, c9180u64), true, 1443382195), 2);
                                    }
                                    int size5 = ((List) interfaceC5122Z43.getValue()).size();
                                    InterfaceC5122Z interfaceC5122Z48 = interfaceC5122Z3422;
                                    List list42 = list3322;
                                    if (size5 > 12) {
                                        AbstractC0203L.m501b(interfaceC0425y, "chapter-search", new C6928a(new C4079I(interfaceC5122Z47, interfaceC5122Z48, list42, 21), true, 558646388), 2);
                                    }
                                    List list43 = list3422;
                                    if (list43.size() <= 1 || !AbstractC7049p.m12354c1((String) interfaceC5122Z48.getValue())) {
                                        c9180u63 = c9180u64;
                                    } else {
                                        c9180u63 = c9180u64;
                                        AbstractC0203L.m501b(interfaceC0425y, "chapter-ranges", new C6928a(new C7245b(list43, c9180u64, c0396i322, i4522, interfaceC5122Z47, c5130d0922), true, -326089419), 2);
                                    }
                                    if (!AbstractC7049p.m12354c1((String) interfaceC5122Z48.getValue()) && list42.isEmpty()) {
                                        AbstractC0203L.m501b(interfaceC0425y, "chapter-empty-search", new C6928a(new C9696M(3, interfaceC5122Z48, c9180u63), true, -1210825226), 2);
                                    }
                                    i58 = i60;
                                    interfaceC0425y.mo988c(list42.size(), new C8382d(new C6976W(22), 11, list42), new C7295r1(24, list42, false), new C6928a(new C9664I3(list42, str12, c5399s24, c9295g78, interfaceC10248g322, interfaceC1599e1322, c9181u75, i58), true, -1091073711));
                                    c4077h07 = c4077h08;
                                    c9180u62 = c9180u63;
                                    if (z37) {
                                        str14 = (String) interfaceC5122Z3622.getValue();
                                    } else {
                                        InterfaceC3532w interfaceC3532w2 = (InterfaceC3532w) interfaceC5122Z3822.getValue();
                                        C3529t c3529t = interfaceC3532w2 instanceof C3529t ? (C3529t) interfaceC3532w2 : null;
                                        if (c3529t != null) {
                                            str13 = c3529t.f12818a.f11450b;
                                            if (str13 != null) {
                                                AbstractC0203L.m501b(interfaceC0425y, "error", new C6928a(new C9767U(c9180u62, str13, z37, c5130d01222, c4077h07, i58), true, -1631198504), 2);
                                            }
                                            return C0900B.f3255a;
                                        }
                                    }
                                    str13 = str14;
                                    if (str13 != null) {
                                    }
                                    return C0900B.f3255a;
                                }
                            };
                            c5155q3 = c5155q;
                            c9181u73 = c9181u7;
                            c5155q3.m8525i0(m8497O23);
                            c5155q3.m8539t();
                            AbstractC12295c.m19526c(m493a22, null, m10192c22, m577h22, null, null, false, (InterfaceC5042c) m8497O23, c5155q, 24960, 234);
                        }
                        valueOf = null;
                        if (num7 != null) {
                        }
                        if (num2 == null) {
                        }
                        Boolean valueOf32 = Boolean.valueOf(z31);
                        Integer valueOf42 = Integer.valueOf(i26);
                        C5359i2 m11417l5 = m11417l(interfaceC5122Z27);
                        Object[] objArr32 = {valueOf32, valueOf42, m11417l5 == null ? m11417l5.m8841a() : null, c5411w == null ? c5411w.m8876a() : null};
                        c5155q.m8506Y(-1224400529);
                        boolean m8522h42 = c5155q.m8522h(z31) | c5155q.m8520g(interfaceC5122Z27) | c5155q.m8520g(c5411w) | c5155q.m8520g(num7) | c5155q.m8524i(c5399s22) | c5155q.m8520g(num2);
                        Integer num82 = num2;
                        i12 = i11 & 14;
                        m8524i = m8522h42 | (i12 != 4) | (i29 != 32) | c5155q.m8524i(context2) | c5155q.m8520g(c9295g75);
                        C5411w c5411w42 = c5411w;
                        m8497O11 = c5155q.m8497O();
                        if (m8524i) {
                        }
                        c5155q2 = c5155q;
                        z23 = z31;
                        i13 = i29;
                        list6 = list5;
                        i14 = i12;
                        c9132p2 = m15345m;
                        interfaceC5122Z5 = interfaceC5122Z3;
                        interfaceC5122Z6 = interfaceC5122Z4;
                        str3 = str2;
                        list7 = list22;
                        interfaceC10248g = interfaceC10248g2;
                        z24 = z13;
                        interfaceC5122Z7 = interfaceC5122Z28;
                        interfaceC5122Z8 = interfaceC5122Z30;
                        c4148g = c4148g5;
                        set2 = set5;
                        interfaceC5122Z9 = interfaceC5122Z29;
                        interfaceC5122Z10 = m8606z;
                        c4077h02 = c4077h0;
                        interfaceC1599e1 = interfaceC1599e12;
                        list8 = list24;
                        i15 = i32;
                        num4 = num3;
                        r20 = null;
                        c6 = 1;
                        enumC2941u2 = enumC2941u;
                        list9 = list;
                        i16 = -1633490746;
                        m8497O11 = new C10000t3(z23, c5411w42, num7, c5399s22, num82, c9181u7, context2, c9295g75, interfaceC5122Z27, i8, null);
                        num5 = num7;
                        c5399s2 = c5399s22;
                        context = context2;
                        c9295g7 = c9295g75;
                        interfaceC5122Z11 = interfaceC5122Z27;
                        i17 = i8;
                        c9181u72 = c9181u7;
                        c5155q2.m8525i0(m8497O11);
                        c5155q2.m8539t();
                        AbstractC5157r.m8590j(objArr32, (InterfaceC5044e) m8497O11, c5155q2);
                        C5359i2 m11417l22 = m11417l(interfaceC5122Z11);
                        if (m11417l22 == null) {
                        }
                        c5155q2.m8506Y(i16);
                        int i342 = i13;
                        m8520g5 = c5155q2.m8520g(m8841a) | (i342 != 32);
                        m8497O12 = c5155q2.m8497O();
                        if (!m8520g5) {
                        }
                        m8497O12 = AbstractC5157r.m8564S("", C5112U.f20651r);
                        c5155q2.m8525i0(m8497O12);
                        interfaceC5122Z12 = (InterfaceC5122Z) m8497O12;
                        c5155q2.m8539t();
                        C5359i2 m11417l32 = m11417l(interfaceC5122Z11);
                        if (m11417l32 == null) {
                        }
                        c5155q2.m8506Y(-1746271574);
                        list10 = list8;
                        m8520g6 = c5155q2.m8520g(m8841a2) | (i342 != 32) | c5155q2.m8520g(list10);
                        Object m8497O292 = c5155q2.m8497O();
                        if (m8520g6) {
                        }
                        if (c9295g7 == null) {
                        }
                        if (!(c5399s2 != null)) {
                        }
                        str4 = str3;
                        m8562Q2 = AbstractC5157r.m8562Q(AbstractC9433v4.m15657b(list10, str4, valueOf5));
                        c5155q2.m8525i0(m8562Q2);
                        C5130d0 c5130d062 = (C5130d0) m8562Q2;
                        c5155q2.m8539t();
                        c9295g72 = c9295g7;
                        m6301E = AbstractC3487a.m6301E(c5130d062.m8389f(), 0, AbstractC3487a.m6297A(list10.size() - 1, 0));
                        String str102 = (String) interfaceC5122Z12.getValue();
                        c5155q2.m8506Y(-1224400529);
                        List list272 = list6;
                        m8520g7 = c5155q2.m8520g(list272) | c5155q2.m8520g(list10) | c5155q2.m8516e(m6301E) | c5155q2.m8520g(str102);
                        m8497O13 = c5155q2.m8497O();
                        if (!m8520g7) {
                        }
                        if (AbstractC7049p.m12354c1((String) interfaceC5122Z12.getValue())) {
                        }
                        c5155q2.m8525i0(m8497O13);
                        List list282 = (List) m8497O13;
                        c5155q2.m8539t();
                        Integer num92 = num5;
                        m974a = AbstractC0400M.m974a(0, 3, c5155q2);
                        C5359i2 m11417l42 = m11417l(interfaceC5122Z11);
                        if (m11417l42 == null) {
                        }
                        Integer valueOf62 = Integer.valueOf(m6301E);
                        Integer valueOf72 = Integer.valueOf(list10.size());
                        Boolean valueOf82 = Boolean.valueOf(AbstractC7049p.m12354c1((String) interfaceC5122Z12.getValue()));
                        String str112 = m8841a3;
                        final String str122 = str4;
                        Object[] objArr42 = new Object[4];
                        objArr42[0] = str112;
                        objArr42[c6] = valueOf62;
                        objArr42[2] = valueOf72;
                        objArr42[3] = valueOf82;
                        c5155q2.m8506Y(-1224400529);
                        m8524i2 = c5155q2.m8524i(list10) | c5155q2.m8520g(interfaceC5122Z12) | c5155q2.m8520g(m974a) | c5155q2.m8516e(m6301E);
                        m8497O14 = c5155q2.m8497O();
                        if (m8524i2) {
                        }
                        i18 = m6301E;
                        interfaceC5122Z13 = interfaceC5122Z12;
                        list11 = list10;
                        c0396i = m974a;
                        m8497O14 = new C10009u3(list11, c0396i, i18, interfaceC5122Z13, null);
                        c5155q2.m8525i0(m8497O14);
                        c5155q2.m8539t();
                        AbstractC5157r.m8590j(objArr42, (InterfaceC5044e) m8497O14, c5155q2);
                        c5155q2.m8506Y(5004770);
                        int i352 = i15;
                        m8516e2 = c5155q2.m8516e(i352);
                        m8497O15 = c5155q2.m8497O();
                        if (!m8516e2) {
                        }
                        m8497O15 = AbstractC5157r.m8564S(r20, C5112U.f20651r);
                        c5155q2.m8525i0(m8497O15);
                        InterfaceC5122Z interfaceC5122Z312 = (InterfaceC5122Z) m8497O15;
                        c5155q2.m8539t();
                        c5155q2.m8506Y(5004770);
                        m8516e3 = c5155q2.m8516e(i352);
                        m8497O16 = c5155q2.m8497O();
                        if (!m8516e3) {
                        }
                        m8497O16 = AbstractC5157r.m8562Q(0);
                        c5155q2.m8525i0(m8497O16);
                        C5130d0 c5130d072 = (C5130d0) m8497O16;
                        c5155q2.m8539t();
                        if (!z23) {
                        }
                        z25 = false;
                        C9703M6 c9703m632 = (C9703M6) interfaceC5122Z312.getValue();
                        c5155q2.m8506Y(-1633490746);
                        list12 = list9;
                        m8520g8 = c5155q2.m8520g(list12) | c5155q2.m8520g(c9703m632);
                        m8497O17 = c5155q2.m8497O();
                        if (m8520g8) {
                        }
                        C1332j c1332j22 = new C1332j();
                        ArrayList arrayList322 = new ArrayList();
                        while (r18.hasNext()) {
                        }
                        z26 = z25;
                        size = arrayList322.size();
                        c5130d03 = c5130d072;
                        i19 = 0;
                        while (i19 < size) {
                        }
                        C9703M6 c9703m6222 = (C9703M6) interfaceC5122Z312.getValue();
                        if (c9703m6222 != null) {
                        }
                        if (set3 != null) {
                        }
                        c1332j22.addAll(set);
                        m8497O17 = AbstractC12295c.m19531h(c1332j22);
                        c5155q2.m8525i0(m8497O17);
                        final Set set622 = (Set) m8497O17;
                        c5155q2.m8539t();
                        c5155q2.m8506Y(-1633490746);
                        m8520g9 = c5155q2.m8520g(list12) | c5155q2.m8516e(enumC2941u2.ordinal());
                        Object m8497O3022 = c5155q2.m8497O();
                        if (m8520g9) {
                        }
                        enumC2941u3 = enumC2941u2;
                        m6468k0 = AbstractC3489c.m6468k0(AbstractC3489c.m6435O(list12), enumC2941u3);
                        c5155q2.m8525i0(m6468k0);
                        List list2922 = (List) m6468k0;
                        c5155q2.m8539t();
                        c5155q2.m8506Y(5004770);
                        m8516e4 = c5155q2.m8516e(i352);
                        m8497O18 = c5155q2.m8497O();
                        if (!m8516e4) {
                        }
                        m8497O18 = AbstractC5157r.m8564S("", C5112U.f20651r);
                        c5155q2.m8525i0(m8497O18);
                        interfaceC5122Z14 = (InterfaceC5122Z) m8497O18;
                        c5155q2.m8539t();
                        int size222 = list12.size();
                        c5155q2.m8506Y(-1746271574);
                        m8516e5 = c5155q2.m8516e(size222) | c5155q2.m8516e(i352) | c5155q2.m8516e(enumC2941u3.ordinal());
                        Object m8497O3122 = c5155q2.m8497O();
                        if (m8516e5) {
                        }
                        if (c9295g72 != null) {
                        }
                        m8562Q3 = AbstractC5157r.m8562Q(i20);
                        c5155q2.m8525i0(m8562Q3);
                        C5130d0 c5130d0822 = (C5130d0) m8562Q3;
                        c5155q2.m8539t();
                        InterfaceC5122Z interfaceC5122Z3222 = interfaceC5122Z15;
                        int m6301E222 = AbstractC3487a.m6301E(c5130d0822.m8389f(), 0, AbstractC3487a.m6297A(list2922.size() - 1, 0));
                        if (AbstractC7049p.m12354c1((String) interfaceC5122Z14.getValue())) {
                        }
                        list13 = list2;
                        Integer valueOf9222 = Integer.valueOf(i17);
                        Boolean valueOf10222 = Boolean.valueOf(z23);
                        enumC2941u4 = enumC2941u3;
                        c5155q2.m8506Y(-1746271574);
                        c4077h03 = c4077h02;
                        m8522h = c5155q2.m8522h(z23) | c5155q2.m8524i(c4077h03) | (i342 != 32);
                        m8497O19 = c5155q2.m8497O();
                        if (m8522h) {
                        }
                        list14 = list12;
                        ?? r11222 = r20;
                        m8497O19 = new C10018v3(z23, c4077h03, i17, r11222);
                        c5155q2.m8525i0(m8497O19);
                        media = r11222;
                        c5155q2.m8539t();
                        AbstractC5157r.m8586h(valueOf9222, valueOf10222, (InterfaceC5044e) m8497O19, c5155q2);
                        Boolean valueOf11222 = Boolean.valueOf(z23);
                        c4148g2 = c4148g;
                        if (c4148g2 == null) {
                        }
                        c5155q2.m8506Y(-1746271574);
                        final List list31222 = list13;
                        int i36222 = i14;
                        m8524i3 = (i36222 != 4) | c5155q2.m8524i(c4148g2) | c5155q2.m8522h(z23);
                        m8497O20 = c5155q2.m8497O();
                        if (!m8524i3) {
                        }
                        m8497O20 = new C10027w3(c4148g2, z23, c9181u72, null);
                        c5155q2.m8525i0(m8497O20);
                        c5155q2.m8539t();
                        Media.Companion companion222 = Media.Companion;
                        AbstractC5157r.m8586h(valueOf11222, m7335d, (InterfaceC5044e) m8497O20, c5155q2);
                        Boolean valueOf12222 = Boolean.valueOf(z23);
                        Boolean valueOf13222 = Boolean.valueOf(z24);
                        Integer valueOf14222 = Integer.valueOf(i352);
                        Integer valueOf15222 = Integer.valueOf(c5130d03.m8389f());
                        Object[] objArr5222 = new Object[4];
                        objArr5222[0] = valueOf12222;
                        objArr5222[c6] = valueOf13222;
                        objArr5222[2] = valueOf14222;
                        objArr5222[3] = valueOf15222;
                        c5155q2.m8506Y(-1224400529);
                        z27 = z24;
                        m8522h2 = c5155q2.m8522h(z23) | c5155q2.m8522h(z27) | c5155q2.m8520g(interfaceC5122Z312) | c5155q2.m8524i(c4077h03) | c5155q2.m8516e(i352);
                        m8497O21 = c5155q2.m8497O();
                        if (m8522h2) {
                        }
                        interfaceC5122Z16 = interfaceC5122Z312;
                        z28 = z27;
                        m8497O21 = new C10045y3(z23, z28, interfaceC5122Z16, c4077h03, i352, null);
                        c5155q2.m8525i0(m8497O21);
                        c5155q2.m8539t();
                        AbstractC5157r.m8590j(objArr5222, (InterfaceC5044e) m8497O21, c5155q2);
                        Integer valueOf16222 = Integer.valueOf(i8);
                        Integer valueOf17222 = Integer.valueOf(c5130d02.m8389f());
                        Boolean valueOf18222 = Boolean.valueOf(z23);
                        Integer valueOf19222 = Integer.valueOf(m8389f);
                        objArr = new Object[4];
                        objArr[0] = valueOf16222;
                        objArr[c6] = valueOf17222;
                        objArr[2] = valueOf18222;
                        objArr[3] = valueOf19222;
                        c5155q2.m8506Y(-1224400529);
                        interfaceC5122Z17 = interfaceC5122Z5;
                        interfaceC5122Z18 = interfaceC5122Z6;
                        interfaceC5122Z19 = interfaceC5122Z9;
                        c9132p22 = c9132p2;
                        m8522h3 = (i342 != 32) | c5155q2.m8522h(z23) | c5155q2.m8520g(interfaceC5122Z17) | c5155q2.m8520g(interfaceC5122Z18) | c5155q2.m8520g(interfaceC5122Z19) | c5155q2.m8524i(c5399s2) | c5155q2.m8520g(interfaceC5122Z3222) | c5155q2.m8524i(context) | c5155q2.m8520g(c9132p22) | (i36222 != 4) | c5155q2.m8520g(interfaceC5122Z7);
                        m8497O22 = c5155q2.m8497O();
                        if (m8522h3) {
                        }
                        c4077h04 = c4077h03;
                        c9132p23 = c9132p22;
                        i21 = i352;
                        interfaceC5122Z20 = interfaceC5122Z17;
                        interfaceC5122Z21 = interfaceC5122Z18;
                        interfaceC5122Z22 = interfaceC5122Z19;
                        i22 = i342;
                        c5112u = c5112u2;
                        interfaceC5122Z23 = interfaceC5122Z16;
                        list15 = list2922;
                        interfaceC5122Z24 = interfaceC5122Z14;
                        c5130d04 = c5130d062;
                        c9295g73 = c9295g72;
                        list16 = list282;
                        c5130d05 = c5130d0822;
                        num6 = num92;
                        z29 = z26;
                        enumC2941u5 = enumC2941u4;
                        i23 = m6301E222;
                        list17 = list14;
                        list18 = list11;
                        c0396i2 = c0396i;
                        i24 = i18;
                        interfaceC5122Z25 = interfaceC5122Z13;
                        c4148g3 = c4148g2;
                        objArr2 = objArr;
                        interfaceC5122Z26 = interfaceC5122Z7;
                        m8497O22 = new C9592A3(z23, c5399s2, context, c9132p23, interfaceC5122Z21, interfaceC5122Z20, interfaceC5122Z22, interfaceC5122Z3222, i8, c9181u72, interfaceC5122Z26, null);
                        c5155q2.m8525i0(m8497O22);
                        c5155q2.m8539t();
                        AbstractC5157r.m8590j(objArr2, (InterfaceC5044e) m8497O22, c5155q2);
                        FillElement fillElement222 = AbstractC6079e.f24408c;
                        WeakHashMap weakHashMap222 = C0194G0.f664w;
                        InterfaceC7738q m493a222 = AbstractC0200J0.m493a(fillElement222, C0222c.m557f(c5155q2).f675k);
                        C0253r0 m10192c222 = AbstractC6075a.m10192c(0.0f, 0.0f, 0.0f, 28, 7);
                        C0230g m577h222 = AbstractC0240l.m577h(10);
                        c5155q2.m8506Y(-1224400529);
                        if (i36222 != 4) {
                        }
                        final Integer num10222 = num4;
                        final List list32222 = list17;
                        final boolean z34222 = z28;
                        final C9295g7 c9295g76222 = c9295g73;
                        final Integer num11222 = num6;
                        int i37222 = c8 | (c5155q2.m8520g(c9132p23) ? 1 : 0) | (c5155q2.m8520g(c9180u6) ? 1 : 0) | (c5155q2.m8522h(z23) ? 1 : 0) | (c5155q2.m8520g(num10222) ? 1 : 0) | (c5155q2.m8524i(list32222) ? 1 : 0) | (c5155q2.m8522h(z34222) ? 1 : 0) | (c5155q2.m8520g(c9295g76222) ? 1 : 0) | (c5155q2.m8520g(num11222) ? 1 : 0) | (c5155q2.m8520g(interfaceC5122Z21) ? 1 : 0) | (c5155q2.m8524i(c5399s2) ? 1 : 0);
                        if (i22 != 32) {
                        }
                        final int i38222 = i31;
                        int i39222 = i37222 | c6 | (c5155q2.m8516e(i38222) ? 1 : 0);
                        final InterfaceC5122Z interfaceC5122Z33222 = interfaceC5122Z8;
                        int i40222 = i39222 | (c5155q2.m8520g(interfaceC5122Z33222) ? 1 : 0) | (c5155q2.m8516e(enumC2941u5.ordinal()) ? 1 : 0) | (c5155q2.m8520g(interfaceC5122Z26) ? 1 : 0) | (c5155q2.m8520g(interfaceC5122Z20) ? 1 : 0);
                        final InterfaceC5122Z interfaceC5122Z34222 = interfaceC5122Z25;
                        int i41222 = i40222 | (c5155q2.m8520g(interfaceC5122Z34222) ? 1 : 0);
                        final List list33222 = list16;
                        int i42222 = i41222 | (c5155q2.m8524i(list33222) ? 1 : 0);
                        final List list34222 = list18;
                        int i43222 = i42222 | (c5155q2.m8524i(list34222) ? 1 : 0);
                        final C0396I c0396i3222 = c0396i2;
                        int i44222 = i43222 | (c5155q2.m8520g(c0396i3222) ? 1 : 0);
                        final int i45222 = i24;
                        int i46222 = i44222 | (c5155q2.m8516e(i45222) ? 1 : 0);
                        final C5130d0 c5130d09222 = c5130d04;
                        int i47222 = i46222 | (c5155q2.m8520g(c5130d09222) ? 1 : 0) | (c5155q2.m8520g(str122) ? 1 : 0);
                        final InterfaceC10248g interfaceC10248g3222 = interfaceC10248g;
                        int i48222 = i47222 | (c5155q2.m8524i(interfaceC10248g3222) ? 1 : 0) | (c5155q2.m8520g(interfaceC1599e1) ? 1 : 0);
                        final C4148g c4148g6222 = c4148g3;
                        int i49222 = i48222 | (c5155q2.m8524i(c4148g6222) ? 1 : 0);
                        final C4077H0 c4077h06222 = c4077h04;
                        int i50222 = i49222 | (c5155q2.m8524i(c4077h06222) ? 1 : 0);
                        final int i51222 = i21;
                        int i52222 = i50222 | (c5155q2.m8516e(i51222) ? 1 : 0);
                        final InterfaceC5122Z interfaceC5122Z35222 = interfaceC5122Z23;
                        int i53222 = i52222 | (c5155q2.m8520g(interfaceC5122Z35222) ? 1 : 0) | (c5155q2.m8524i(set622) ? 1 : 0);
                        final boolean z35222 = z29;
                        int i54222 = i53222 | (c5155q2.m8522h(z35222) ? 1 : 0) | (c5155q2.m8520g(c5130d03) ? 1 : 0) | (c5155q2.m8520g(interfaceC5122Z24) ? 1 : 0) | (c5155q2.m8524i(list31222) ? 1 : 0);
                        final List list35222 = list15;
                        int i55222 = i54222 | (c5155q2.m8524i(list35222) ? 1 : 0) | (c5155q2.m8516e(i23) ? 1 : 0);
                        final C5130d0 c5130d010222 = c5130d05;
                        int i56222 = i55222 | (c5155q2.m8520g(c5130d010222) ? 1 : 0) | (c5155q2.m8524i(set2) ? 1 : 0);
                        final List list36222 = list7;
                        i25 = i56222 | (c5155q2.m8524i(list36222) ? 1 : 0) | (c5155q2.m8520g(interfaceC5122Z22) ? 1 : 0) | (c5155q2.m8520g(interfaceC5122Z10) ? 1 : 0) | (c5155q2.m8520g(c5130d02) ? 1 : 0);
                        m8497O23 = c5155q2.m8497O();
                        final boolean z36222 = z23;
                        if (i25 == 0) {
                        }
                        final InterfaceC5122Z interfaceC5122Z36222 = interfaceC5122Z22;
                        final C5130d0 c5130d011222 = c5130d03;
                        final C5399s2 c5399s23222 = c5399s2;
                        final InterfaceC5122Z interfaceC5122Z37222 = interfaceC5122Z26;
                        final InterfaceC5122Z interfaceC5122Z38222 = interfaceC5122Z10;
                        final int i57222 = i23;
                        final C9132P2 c9132p24222 = c9132p23;
                        final InterfaceC5122Z interfaceC5122Z39222 = interfaceC5122Z21;
                        final C5130d0 c5130d012222 = c5130d02;
                        final Set set7222 = set2;
                        final InterfaceC1599e1 interfaceC1599e13222 = interfaceC1599e1;
                        final InterfaceC5122Z interfaceC5122Z40222 = interfaceC5122Z24;
                        i26 = i8;
                        final InterfaceC5122Z interfaceC5122Z41222 = interfaceC5122Z20;
                        m8497O23 = new InterfaceC5042c() { // from class: l5.s3
                            /* JADX WARN: Removed duplicated region for block: B:27:0x03af  */
                            @Override // p186V6.InterfaceC5042c
                            /* renamed from: c */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final Object mo350c(Object obj7) {
                                int i58;
                                String preferred;
                                MediaTitle title;
                                InterfaceC5122Z interfaceC5122Z42;
                                C4077H0 c4077h07;
                                List list37;
                                Set set8;
                                C9295g7 c9295g77;
                                C9181U7 c9181u74;
                                C9180U6 c9180u62;
                                String str13;
                                C9180U6 c9180u63;
                                InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj7;
                                AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyColumn");
                                C9181U7 c9181u75 = c9181u7;
                                C9132P2 c9132p25 = c9132p24222;
                                AbstractC0203L.m501b(interfaceC0425y, "heading", new C6928a(new C9749S(c9181u75, c9132p25, 3), true, -884444922), 2);
                                List list38 = list32222;
                                InterfaceC5122Z interfaceC5122Z43 = interfaceC5122Z39222;
                                int i59 = i38222;
                                C9180U6 c9180u64 = c9180u6;
                                boolean z37 = z36222;
                                int i60 = i26;
                                InterfaceC5122Z interfaceC5122Z44 = interfaceC5122Z33222;
                                Integer num12 = num10222;
                                boolean z38 = z34222;
                                C9295g7 c9295g78 = c9295g76222;
                                Integer num13 = num11222;
                                C5399s2 c5399s24 = c5399s23222;
                                AbstractC0203L.m501b(interfaceC0425y, "metadata", new C6928a(new C9655H3(c9132p25, c9180u64, z37, c9181u75, i60, interfaceC5122Z44, num12, list38, z38, c9295g78, num13, interfaceC5122Z43, c5399s24, i59), true, -1039708611), 2);
                                C4077H0 c4077h08 = c4077h06222;
                                EnumC2941u enumC2941u7 = enumC2941u5;
                                String str14 = null;
                                if (!z37) {
                                    i58 = i60;
                                    C4148g c4148g7 = c4148g6222;
                                    if (c4148g7 != null && c4148g7.m7334c().size() > 1) {
                                        AbstractC0203L.m501b(interfaceC0425y, "season-title", new C6928a(new C4097O(c4148g7, 1), true, -1121623035), 2);
                                        AbstractC0203L.m501b(interfaceC0425y, "season-picker", new C6928a(new C4079I(enumC2941u7, c4148g7, c4077h08, 20), true, 107086204), 2);
                                    }
                                    if (!z38) {
                                        int i61 = i51222;
                                        if (c4148g7 == null || (preferred = (String) c4148g7.m7333b().get(Integer.valueOf(i61))) == null) {
                                            preferred = (c4148g7 == null || (title = c4148g7.m7335d().getTitle()) == null) ? null : title.getPreferred();
                                        }
                                        AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(i61, "episode-title-"), new C6928a(new C3016L(list38, preferred, 23), true, -985665622), 2);
                                        if (list38.size() > 1) {
                                            AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(i61, "episode-order-"), new C6928a(new C3933p0(16, enumC2941u7), true, 1996401789), 2);
                                        }
                                        boolean isEmpty = list38.isEmpty();
                                        InterfaceC5122Z interfaceC5122Z45 = interfaceC5122Z35222;
                                        Set set9 = set622;
                                        if (isEmpty) {
                                            interfaceC5122Z42 = interfaceC5122Z45;
                                            c4077h07 = c4077h08;
                                            list37 = list38;
                                            set8 = set9;
                                        } else {
                                            String m16467u = AbstractC10303E.m16467u(i61, "audio-");
                                            c4077h07 = c4077h08;
                                            C4772H c4772h = new C4772H(list38, z35222, interfaceC5122Z45, set9, c5130d011222, 5);
                                            interfaceC5122Z42 = interfaceC5122Z45;
                                            list37 = list38;
                                            set8 = set9;
                                            AbstractC0203L.m501b(interfaceC0425y, m16467u, new C6928a(c4772h, true, 1293805950), 2);
                                        }
                                        int size3 = list37.size();
                                        List list39 = list37;
                                        List list40 = list31222;
                                        InterfaceC5122Z interfaceC5122Z46 = interfaceC5122Z40222;
                                        if (size3 > 12) {
                                            c9295g77 = c9295g78;
                                            AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(i61, "episode-search-"), new C6928a(new C10007u1(1, interfaceC5122Z46, list40), true, 591210111), 2);
                                        } else {
                                            c9295g77 = c9295g78;
                                        }
                                        List list41 = list35222;
                                        if (list41.size() <= 1 || !AbstractC7049p.m12354c1((String) interfaceC5122Z46.getValue())) {
                                            c9181u74 = c9181u75;
                                            c9180u62 = c9180u64;
                                        } else {
                                            c9180u62 = c9180u64;
                                            c9181u74 = c9181u75;
                                            AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(i61, "episode-ranges-"), new C6928a(new C9619D3(list41, c9180u64, i57222, c5130d010222, 0), true, -111385728), 2);
                                        }
                                        if (c4148g7 != null && c4148g7.f15388i && list39.isEmpty()) {
                                            AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(i61, "episode-loading-"), new C6928a(new C9669J(6, c9180u62), true, -813981567), 2);
                                        }
                                        if (!AbstractC7049p.m12354c1((String) interfaceC5122Z46.getValue()) && list40.isEmpty()) {
                                            AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(i61, "episode-empty-search-"), new C6928a(new C9696M(2, interfaceC5122Z46, c9180u62), true, -1516577406), 2);
                                        }
                                        interfaceC0425y.mo988c(list40.size(), new C8382d(new C5965X(i61), 12, list40), new C7295r1(25, list40, false), new C6928a(new C9673J3(list40, c9295g77, c9181u74, i61, interfaceC5122Z42, set8, set7222, c9132p25, list36222), true, -1091073711));
                                    }
                                    return C0900B.f3255a;
                                }
                                AbstractC0203L.m501b(interfaceC0425y, "reader-connection", new C6928a(new C9669J(7, c9180u64), true, -464949151), 2);
                                AbstractC0203L.m501b(interfaceC0425y, "chapter-title", new C6928a(new C7206H0(7, interfaceC5122Z43), true, 1895462104), 2);
                                int size4 = ((List) interfaceC5122Z43.getValue()).size();
                                InterfaceC5122Z interfaceC5122Z47 = interfaceC5122Z37222;
                                if (size4 > 1) {
                                    AbstractC0203L.m501b(interfaceC0425y, "chapter-order", new C6928a(new C3016L(enumC2941u7, 24, interfaceC5122Z47), true, 2023963132), 2);
                                }
                                if (((Boolean) interfaceC5122Z41222.getValue()).booleanValue()) {
                                    AbstractC0203L.m501b(interfaceC0425y, "chapter-loading", new C6928a(new C9669J(8, c9180u64), true, 1443382195), 2);
                                }
                                int size5 = ((List) interfaceC5122Z43.getValue()).size();
                                InterfaceC5122Z interfaceC5122Z48 = interfaceC5122Z34222;
                                List list42 = list33222;
                                if (size5 > 12) {
                                    AbstractC0203L.m501b(interfaceC0425y, "chapter-search", new C6928a(new C4079I(interfaceC5122Z47, interfaceC5122Z48, list42, 21), true, 558646388), 2);
                                }
                                List list43 = list34222;
                                if (list43.size() <= 1 || !AbstractC7049p.m12354c1((String) interfaceC5122Z48.getValue())) {
                                    c9180u63 = c9180u64;
                                } else {
                                    c9180u63 = c9180u64;
                                    AbstractC0203L.m501b(interfaceC0425y, "chapter-ranges", new C6928a(new C7245b(list43, c9180u64, c0396i3222, i45222, interfaceC5122Z47, c5130d09222), true, -326089419), 2);
                                }
                                if (!AbstractC7049p.m12354c1((String) interfaceC5122Z48.getValue()) && list42.isEmpty()) {
                                    AbstractC0203L.m501b(interfaceC0425y, "chapter-empty-search", new C6928a(new C9696M(3, interfaceC5122Z48, c9180u63), true, -1210825226), 2);
                                }
                                i58 = i60;
                                interfaceC0425y.mo988c(list42.size(), new C8382d(new C6976W(22), 11, list42), new C7295r1(24, list42, false), new C6928a(new C9664I3(list42, str122, c5399s24, c9295g78, interfaceC10248g3222, interfaceC1599e13222, c9181u75, i58), true, -1091073711));
                                c4077h07 = c4077h08;
                                c9180u62 = c9180u63;
                                if (z37) {
                                    str14 = (String) interfaceC5122Z36222.getValue();
                                } else {
                                    InterfaceC3532w interfaceC3532w2 = (InterfaceC3532w) interfaceC5122Z38222.getValue();
                                    C3529t c3529t = interfaceC3532w2 instanceof C3529t ? (C3529t) interfaceC3532w2 : null;
                                    if (c3529t != null) {
                                        str13 = c3529t.f12818a.f11450b;
                                        if (str13 != null) {
                                            AbstractC0203L.m501b(interfaceC0425y, "error", new C6928a(new C9767U(c9180u62, str13, z37, c5130d012222, c4077h07, i58), true, -1631198504), 2);
                                        }
                                        return C0900B.f3255a;
                                    }
                                }
                                str13 = str14;
                                if (str13 != null) {
                                }
                                return C0900B.f3255a;
                            }
                        };
                        c5155q3 = c5155q;
                        c9181u73 = c9181u7;
                        c5155q3.m8525i0(m8497O23);
                        c5155q3.m8539t();
                        AbstractC12295c.m19526c(m493a222, null, m10192c222, m577h222, null, null, false, (InterfaceC5042c) m8497O23, c5155q, 24960, 234);
                    } else {
                        C9442w4 c9442w42 = (C9442w4) AbstractC1147p.m2301M0(list5);
                        if (c9442w42 != null) {
                            valueOf = Integer.valueOf(c9442w42.f39868a);
                            if (num7 != null) {
                            }
                            if (num2 == null) {
                            }
                            Boolean valueOf322 = Boolean.valueOf(z31);
                            Integer valueOf422 = Integer.valueOf(i26);
                            C5359i2 m11417l52 = m11417l(interfaceC5122Z27);
                            Object[] objArr322 = {valueOf322, valueOf422, m11417l52 == null ? m11417l52.m8841a() : null, c5411w == null ? c5411w.m8876a() : null};
                            c5155q.m8506Y(-1224400529);
                            boolean m8522h422 = c5155q.m8522h(z31) | c5155q.m8520g(interfaceC5122Z27) | c5155q.m8520g(c5411w) | c5155q.m8520g(num7) | c5155q.m8524i(c5399s22) | c5155q.m8520g(num2);
                            Integer num822 = num2;
                            i12 = i11 & 14;
                            m8524i = m8522h422 | (i12 != 4) | (i29 != 32) | c5155q.m8524i(context2) | c5155q.m8520g(c9295g75);
                            C5411w c5411w422 = c5411w;
                            m8497O11 = c5155q.m8497O();
                            if (m8524i) {
                            }
                            c5155q2 = c5155q;
                            z23 = z31;
                            i13 = i29;
                            list6 = list5;
                            i14 = i12;
                            c9132p2 = m15345m;
                            interfaceC5122Z5 = interfaceC5122Z3;
                            interfaceC5122Z6 = interfaceC5122Z4;
                            str3 = str2;
                            list7 = list22;
                            interfaceC10248g = interfaceC10248g2;
                            z24 = z13;
                            interfaceC5122Z7 = interfaceC5122Z28;
                            interfaceC5122Z8 = interfaceC5122Z30;
                            c4148g = c4148g5;
                            set2 = set5;
                            interfaceC5122Z9 = interfaceC5122Z29;
                            interfaceC5122Z10 = m8606z;
                            c4077h02 = c4077h0;
                            interfaceC1599e1 = interfaceC1599e12;
                            list8 = list24;
                            i15 = i32;
                            num4 = num3;
                            r20 = null;
                            c6 = 1;
                            enumC2941u2 = enumC2941u;
                            list9 = list;
                            i16 = -1633490746;
                            m8497O11 = new C10000t3(z23, c5411w422, num7, c5399s22, num822, c9181u7, context2, c9295g75, interfaceC5122Z27, i8, null);
                            num5 = num7;
                            c5399s2 = c5399s22;
                            context = context2;
                            c9295g7 = c9295g75;
                            interfaceC5122Z11 = interfaceC5122Z27;
                            i17 = i8;
                            c9181u72 = c9181u7;
                            c5155q2.m8525i0(m8497O11);
                            c5155q2.m8539t();
                            AbstractC5157r.m8590j(objArr322, (InterfaceC5044e) m8497O11, c5155q2);
                            C5359i2 m11417l222 = m11417l(interfaceC5122Z11);
                            if (m11417l222 == null) {
                            }
                            c5155q2.m8506Y(i16);
                            int i3422 = i13;
                            m8520g5 = c5155q2.m8520g(m8841a) | (i3422 != 32);
                            m8497O12 = c5155q2.m8497O();
                            if (!m8520g5) {
                            }
                            m8497O12 = AbstractC5157r.m8564S("", C5112U.f20651r);
                            c5155q2.m8525i0(m8497O12);
                            interfaceC5122Z12 = (InterfaceC5122Z) m8497O12;
                            c5155q2.m8539t();
                            C5359i2 m11417l322 = m11417l(interfaceC5122Z11);
                            if (m11417l322 == null) {
                            }
                            c5155q2.m8506Y(-1746271574);
                            list10 = list8;
                            m8520g6 = c5155q2.m8520g(m8841a2) | (i3422 != 32) | c5155q2.m8520g(list10);
                            Object m8497O2922 = c5155q2.m8497O();
                            if (m8520g6) {
                            }
                            if (c9295g7 == null) {
                            }
                            if (!(c5399s2 != null)) {
                            }
                            str4 = str3;
                            m8562Q2 = AbstractC5157r.m8562Q(AbstractC9433v4.m15657b(list10, str4, valueOf5));
                            c5155q2.m8525i0(m8562Q2);
                            C5130d0 c5130d0622 = (C5130d0) m8562Q2;
                            c5155q2.m8539t();
                            c9295g72 = c9295g7;
                            m6301E = AbstractC3487a.m6301E(c5130d0622.m8389f(), 0, AbstractC3487a.m6297A(list10.size() - 1, 0));
                            String str1022 = (String) interfaceC5122Z12.getValue();
                            c5155q2.m8506Y(-1224400529);
                            List list2722 = list6;
                            m8520g7 = c5155q2.m8520g(list2722) | c5155q2.m8520g(list10) | c5155q2.m8516e(m6301E) | c5155q2.m8520g(str1022);
                            m8497O13 = c5155q2.m8497O();
                            if (!m8520g7) {
                            }
                            if (AbstractC7049p.m12354c1((String) interfaceC5122Z12.getValue())) {
                            }
                            c5155q2.m8525i0(m8497O13);
                            List list2822 = (List) m8497O13;
                            c5155q2.m8539t();
                            Integer num922 = num5;
                            m974a = AbstractC0400M.m974a(0, 3, c5155q2);
                            C5359i2 m11417l422 = m11417l(interfaceC5122Z11);
                            if (m11417l422 == null) {
                            }
                            Integer valueOf622 = Integer.valueOf(m6301E);
                            Integer valueOf722 = Integer.valueOf(list10.size());
                            Boolean valueOf822 = Boolean.valueOf(AbstractC7049p.m12354c1((String) interfaceC5122Z12.getValue()));
                            String str1122 = m8841a3;
                            final String str1222 = str4;
                            Object[] objArr422 = new Object[4];
                            objArr422[0] = str1122;
                            objArr422[c6] = valueOf622;
                            objArr422[2] = valueOf722;
                            objArr422[3] = valueOf822;
                            c5155q2.m8506Y(-1224400529);
                            m8524i2 = c5155q2.m8524i(list10) | c5155q2.m8520g(interfaceC5122Z12) | c5155q2.m8520g(m974a) | c5155q2.m8516e(m6301E);
                            m8497O14 = c5155q2.m8497O();
                            if (m8524i2) {
                            }
                            i18 = m6301E;
                            interfaceC5122Z13 = interfaceC5122Z12;
                            list11 = list10;
                            c0396i = m974a;
                            m8497O14 = new C10009u3(list11, c0396i, i18, interfaceC5122Z13, null);
                            c5155q2.m8525i0(m8497O14);
                            c5155q2.m8539t();
                            AbstractC5157r.m8590j(objArr422, (InterfaceC5044e) m8497O14, c5155q2);
                            c5155q2.m8506Y(5004770);
                            int i3522 = i15;
                            m8516e2 = c5155q2.m8516e(i3522);
                            m8497O15 = c5155q2.m8497O();
                            if (!m8516e2) {
                            }
                            m8497O15 = AbstractC5157r.m8564S(r20, C5112U.f20651r);
                            c5155q2.m8525i0(m8497O15);
                            InterfaceC5122Z interfaceC5122Z3122 = (InterfaceC5122Z) m8497O15;
                            c5155q2.m8539t();
                            c5155q2.m8506Y(5004770);
                            m8516e3 = c5155q2.m8516e(i3522);
                            m8497O16 = c5155q2.m8497O();
                            if (!m8516e3) {
                            }
                            m8497O16 = AbstractC5157r.m8562Q(0);
                            c5155q2.m8525i0(m8497O16);
                            C5130d0 c5130d0722 = (C5130d0) m8497O16;
                            c5155q2.m8539t();
                            if (!z23) {
                            }
                            z25 = false;
                            C9703M6 c9703m6322 = (C9703M6) interfaceC5122Z3122.getValue();
                            c5155q2.m8506Y(-1633490746);
                            list12 = list9;
                            m8520g8 = c5155q2.m8520g(list12) | c5155q2.m8520g(c9703m6322);
                            m8497O17 = c5155q2.m8497O();
                            if (m8520g8) {
                            }
                            C1332j c1332j222 = new C1332j();
                            ArrayList arrayList3222 = new ArrayList();
                            while (r18.hasNext()) {
                            }
                            z26 = z25;
                            size = arrayList3222.size();
                            c5130d03 = c5130d0722;
                            i19 = 0;
                            while (i19 < size) {
                            }
                            C9703M6 c9703m62222 = (C9703M6) interfaceC5122Z3122.getValue();
                            if (c9703m62222 != null) {
                            }
                            if (set3 != null) {
                            }
                            c1332j222.addAll(set);
                            m8497O17 = AbstractC12295c.m19531h(c1332j222);
                            c5155q2.m8525i0(m8497O17);
                            final Set set6222 = (Set) m8497O17;
                            c5155q2.m8539t();
                            c5155q2.m8506Y(-1633490746);
                            m8520g9 = c5155q2.m8520g(list12) | c5155q2.m8516e(enumC2941u2.ordinal());
                            Object m8497O30222 = c5155q2.m8497O();
                            if (m8520g9) {
                            }
                            enumC2941u3 = enumC2941u2;
                            m6468k0 = AbstractC3489c.m6468k0(AbstractC3489c.m6435O(list12), enumC2941u3);
                            c5155q2.m8525i0(m6468k0);
                            List list29222 = (List) m6468k0;
                            c5155q2.m8539t();
                            c5155q2.m8506Y(5004770);
                            m8516e4 = c5155q2.m8516e(i3522);
                            m8497O18 = c5155q2.m8497O();
                            if (!m8516e4) {
                            }
                            m8497O18 = AbstractC5157r.m8564S("", C5112U.f20651r);
                            c5155q2.m8525i0(m8497O18);
                            interfaceC5122Z14 = (InterfaceC5122Z) m8497O18;
                            c5155q2.m8539t();
                            int size2222 = list12.size();
                            c5155q2.m8506Y(-1746271574);
                            m8516e5 = c5155q2.m8516e(size2222) | c5155q2.m8516e(i3522) | c5155q2.m8516e(enumC2941u3.ordinal());
                            Object m8497O31222 = c5155q2.m8497O();
                            if (m8516e5) {
                            }
                            if (c9295g72 != null) {
                            }
                            m8562Q3 = AbstractC5157r.m8562Q(i20);
                            c5155q2.m8525i0(m8562Q3);
                            C5130d0 c5130d08222 = (C5130d0) m8562Q3;
                            c5155q2.m8539t();
                            InterfaceC5122Z interfaceC5122Z32222 = interfaceC5122Z15;
                            int m6301E2222 = AbstractC3487a.m6301E(c5130d08222.m8389f(), 0, AbstractC3487a.m6297A(list29222.size() - 1, 0));
                            if (AbstractC7049p.m12354c1((String) interfaceC5122Z14.getValue())) {
                            }
                            list13 = list2;
                            Integer valueOf92222 = Integer.valueOf(i17);
                            Boolean valueOf102222 = Boolean.valueOf(z23);
                            enumC2941u4 = enumC2941u3;
                            c5155q2.m8506Y(-1746271574);
                            c4077h03 = c4077h02;
                            m8522h = c5155q2.m8522h(z23) | c5155q2.m8524i(c4077h03) | (i3422 != 32);
                            m8497O19 = c5155q2.m8497O();
                            if (m8522h) {
                            }
                            list14 = list12;
                            ?? r112222 = r20;
                            m8497O19 = new C10018v3(z23, c4077h03, i17, r112222);
                            c5155q2.m8525i0(m8497O19);
                            media = r112222;
                            c5155q2.m8539t();
                            AbstractC5157r.m8586h(valueOf92222, valueOf102222, (InterfaceC5044e) m8497O19, c5155q2);
                            Boolean valueOf112222 = Boolean.valueOf(z23);
                            c4148g2 = c4148g;
                            if (c4148g2 == null) {
                            }
                            c5155q2.m8506Y(-1746271574);
                            final List list312222 = list13;
                            int i362222 = i14;
                            m8524i3 = (i362222 != 4) | c5155q2.m8524i(c4148g2) | c5155q2.m8522h(z23);
                            m8497O20 = c5155q2.m8497O();
                            if (!m8524i3) {
                            }
                            m8497O20 = new C10027w3(c4148g2, z23, c9181u72, null);
                            c5155q2.m8525i0(m8497O20);
                            c5155q2.m8539t();
                            Media.Companion companion2222 = Media.Companion;
                            AbstractC5157r.m8586h(valueOf112222, m7335d, (InterfaceC5044e) m8497O20, c5155q2);
                            Boolean valueOf122222 = Boolean.valueOf(z23);
                            Boolean valueOf132222 = Boolean.valueOf(z24);
                            Integer valueOf142222 = Integer.valueOf(i3522);
                            Integer valueOf152222 = Integer.valueOf(c5130d03.m8389f());
                            Object[] objArr52222 = new Object[4];
                            objArr52222[0] = valueOf122222;
                            objArr52222[c6] = valueOf132222;
                            objArr52222[2] = valueOf142222;
                            objArr52222[3] = valueOf152222;
                            c5155q2.m8506Y(-1224400529);
                            z27 = z24;
                            m8522h2 = c5155q2.m8522h(z23) | c5155q2.m8522h(z27) | c5155q2.m8520g(interfaceC5122Z3122) | c5155q2.m8524i(c4077h03) | c5155q2.m8516e(i3522);
                            m8497O21 = c5155q2.m8497O();
                            if (m8522h2) {
                            }
                            interfaceC5122Z16 = interfaceC5122Z3122;
                            z28 = z27;
                            m8497O21 = new C10045y3(z23, z28, interfaceC5122Z16, c4077h03, i3522, null);
                            c5155q2.m8525i0(m8497O21);
                            c5155q2.m8539t();
                            AbstractC5157r.m8590j(objArr52222, (InterfaceC5044e) m8497O21, c5155q2);
                            Integer valueOf162222 = Integer.valueOf(i8);
                            Integer valueOf172222 = Integer.valueOf(c5130d02.m8389f());
                            Boolean valueOf182222 = Boolean.valueOf(z23);
                            Integer valueOf192222 = Integer.valueOf(m8389f);
                            objArr = new Object[4];
                            objArr[0] = valueOf162222;
                            objArr[c6] = valueOf172222;
                            objArr[2] = valueOf182222;
                            objArr[3] = valueOf192222;
                            c5155q2.m8506Y(-1224400529);
                            interfaceC5122Z17 = interfaceC5122Z5;
                            interfaceC5122Z18 = interfaceC5122Z6;
                            interfaceC5122Z19 = interfaceC5122Z9;
                            c9132p22 = c9132p2;
                            m8522h3 = (i3422 != 32) | c5155q2.m8522h(z23) | c5155q2.m8520g(interfaceC5122Z17) | c5155q2.m8520g(interfaceC5122Z18) | c5155q2.m8520g(interfaceC5122Z19) | c5155q2.m8524i(c5399s2) | c5155q2.m8520g(interfaceC5122Z32222) | c5155q2.m8524i(context) | c5155q2.m8520g(c9132p22) | (i362222 != 4) | c5155q2.m8520g(interfaceC5122Z7);
                            m8497O22 = c5155q2.m8497O();
                            if (m8522h3) {
                            }
                            c4077h04 = c4077h03;
                            c9132p23 = c9132p22;
                            i21 = i3522;
                            interfaceC5122Z20 = interfaceC5122Z17;
                            interfaceC5122Z21 = interfaceC5122Z18;
                            interfaceC5122Z22 = interfaceC5122Z19;
                            i22 = i3422;
                            c5112u = c5112u2;
                            interfaceC5122Z23 = interfaceC5122Z16;
                            list15 = list29222;
                            interfaceC5122Z24 = interfaceC5122Z14;
                            c5130d04 = c5130d0622;
                            c9295g73 = c9295g72;
                            list16 = list2822;
                            c5130d05 = c5130d08222;
                            num6 = num922;
                            z29 = z26;
                            enumC2941u5 = enumC2941u4;
                            i23 = m6301E2222;
                            list17 = list14;
                            list18 = list11;
                            c0396i2 = c0396i;
                            i24 = i18;
                            interfaceC5122Z25 = interfaceC5122Z13;
                            c4148g3 = c4148g2;
                            objArr2 = objArr;
                            interfaceC5122Z26 = interfaceC5122Z7;
                            m8497O22 = new C9592A3(z23, c5399s2, context, c9132p23, interfaceC5122Z21, interfaceC5122Z20, interfaceC5122Z22, interfaceC5122Z32222, i8, c9181u72, interfaceC5122Z26, null);
                            c5155q2.m8525i0(m8497O22);
                            c5155q2.m8539t();
                            AbstractC5157r.m8590j(objArr2, (InterfaceC5044e) m8497O22, c5155q2);
                            FillElement fillElement2222 = AbstractC6079e.f24408c;
                            WeakHashMap weakHashMap2222 = C0194G0.f664w;
                            InterfaceC7738q m493a2222 = AbstractC0200J0.m493a(fillElement2222, C0222c.m557f(c5155q2).f675k);
                            C0253r0 m10192c2222 = AbstractC6075a.m10192c(0.0f, 0.0f, 0.0f, 28, 7);
                            C0230g m577h2222 = AbstractC0240l.m577h(10);
                            c5155q2.m8506Y(-1224400529);
                            if (i362222 != 4) {
                            }
                            final Integer num102222 = num4;
                            final List list322222 = list17;
                            final boolean z342222 = z28;
                            final C9295g7 c9295g762222 = c9295g73;
                            final Integer num112222 = num6;
                            int i372222 = c8 | (c5155q2.m8520g(c9132p23) ? 1 : 0) | (c5155q2.m8520g(c9180u6) ? 1 : 0) | (c5155q2.m8522h(z23) ? 1 : 0) | (c5155q2.m8520g(num102222) ? 1 : 0) | (c5155q2.m8524i(list322222) ? 1 : 0) | (c5155q2.m8522h(z342222) ? 1 : 0) | (c5155q2.m8520g(c9295g762222) ? 1 : 0) | (c5155q2.m8520g(num112222) ? 1 : 0) | (c5155q2.m8520g(interfaceC5122Z21) ? 1 : 0) | (c5155q2.m8524i(c5399s2) ? 1 : 0);
                            if (i22 != 32) {
                            }
                            final int i382222 = i31;
                            int i392222 = i372222 | c6 | (c5155q2.m8516e(i382222) ? 1 : 0);
                            final InterfaceC5122Z interfaceC5122Z332222 = interfaceC5122Z8;
                            int i402222 = i392222 | (c5155q2.m8520g(interfaceC5122Z332222) ? 1 : 0) | (c5155q2.m8516e(enumC2941u5.ordinal()) ? 1 : 0) | (c5155q2.m8520g(interfaceC5122Z26) ? 1 : 0) | (c5155q2.m8520g(interfaceC5122Z20) ? 1 : 0);
                            final InterfaceC5122Z interfaceC5122Z342222 = interfaceC5122Z25;
                            int i412222 = i402222 | (c5155q2.m8520g(interfaceC5122Z342222) ? 1 : 0);
                            final List list332222 = list16;
                            int i422222 = i412222 | (c5155q2.m8524i(list332222) ? 1 : 0);
                            final List list342222 = list18;
                            int i432222 = i422222 | (c5155q2.m8524i(list342222) ? 1 : 0);
                            final C0396I c0396i32222 = c0396i2;
                            int i442222 = i432222 | (c5155q2.m8520g(c0396i32222) ? 1 : 0);
                            final int i452222 = i24;
                            int i462222 = i442222 | (c5155q2.m8516e(i452222) ? 1 : 0);
                            final C5130d0 c5130d092222 = c5130d04;
                            int i472222 = i462222 | (c5155q2.m8520g(c5130d092222) ? 1 : 0) | (c5155q2.m8520g(str1222) ? 1 : 0);
                            final InterfaceC10248g interfaceC10248g32222 = interfaceC10248g;
                            int i482222 = i472222 | (c5155q2.m8524i(interfaceC10248g32222) ? 1 : 0) | (c5155q2.m8520g(interfaceC1599e1) ? 1 : 0);
                            final C4148g c4148g62222 = c4148g3;
                            int i492222 = i482222 | (c5155q2.m8524i(c4148g62222) ? 1 : 0);
                            final C4077H0 c4077h062222 = c4077h04;
                            int i502222 = i492222 | (c5155q2.m8524i(c4077h062222) ? 1 : 0);
                            final int i512222 = i21;
                            int i522222 = i502222 | (c5155q2.m8516e(i512222) ? 1 : 0);
                            final InterfaceC5122Z interfaceC5122Z352222 = interfaceC5122Z23;
                            int i532222 = i522222 | (c5155q2.m8520g(interfaceC5122Z352222) ? 1 : 0) | (c5155q2.m8524i(set6222) ? 1 : 0);
                            final boolean z352222 = z29;
                            int i542222 = i532222 | (c5155q2.m8522h(z352222) ? 1 : 0) | (c5155q2.m8520g(c5130d03) ? 1 : 0) | (c5155q2.m8520g(interfaceC5122Z24) ? 1 : 0) | (c5155q2.m8524i(list312222) ? 1 : 0);
                            final List list352222 = list15;
                            int i552222 = i542222 | (c5155q2.m8524i(list352222) ? 1 : 0) | (c5155q2.m8516e(i23) ? 1 : 0);
                            final C5130d0 c5130d0102222 = c5130d05;
                            int i562222 = i552222 | (c5155q2.m8520g(c5130d0102222) ? 1 : 0) | (c5155q2.m8524i(set2) ? 1 : 0);
                            final List list362222 = list7;
                            i25 = i562222 | (c5155q2.m8524i(list362222) ? 1 : 0) | (c5155q2.m8520g(interfaceC5122Z22) ? 1 : 0) | (c5155q2.m8520g(interfaceC5122Z10) ? 1 : 0) | (c5155q2.m8520g(c5130d02) ? 1 : 0);
                            m8497O23 = c5155q2.m8497O();
                            final boolean z362222 = z23;
                            if (i25 == 0) {
                            }
                            final InterfaceC5122Z interfaceC5122Z362222 = interfaceC5122Z22;
                            final C5130d0 c5130d0112222 = c5130d03;
                            final C5399s2 c5399s232222 = c5399s2;
                            final InterfaceC5122Z interfaceC5122Z372222 = interfaceC5122Z26;
                            final InterfaceC5122Z interfaceC5122Z382222 = interfaceC5122Z10;
                            final int i572222 = i23;
                            final C9132P2 c9132p242222 = c9132p23;
                            final InterfaceC5122Z interfaceC5122Z392222 = interfaceC5122Z21;
                            final C5130d0 c5130d0122222 = c5130d02;
                            final Set set72222 = set2;
                            final InterfaceC1599e1 interfaceC1599e132222 = interfaceC1599e1;
                            final InterfaceC5122Z interfaceC5122Z402222 = interfaceC5122Z24;
                            i26 = i8;
                            final InterfaceC5122Z interfaceC5122Z412222 = interfaceC5122Z20;
                            m8497O23 = new InterfaceC5042c() { // from class: l5.s3
                                /* JADX WARN: Removed duplicated region for block: B:27:0x03af  */
                                @Override // p186V6.InterfaceC5042c
                                /* renamed from: c */
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final Object mo350c(Object obj7) {
                                    int i58;
                                    String preferred;
                                    MediaTitle title;
                                    InterfaceC5122Z interfaceC5122Z42;
                                    C4077H0 c4077h07;
                                    List list37;
                                    Set set8;
                                    C9295g7 c9295g77;
                                    C9181U7 c9181u74;
                                    C9180U6 c9180u62;
                                    String str13;
                                    C9180U6 c9180u63;
                                    InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj7;
                                    AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyColumn");
                                    C9181U7 c9181u75 = c9181u7;
                                    C9132P2 c9132p25 = c9132p242222;
                                    AbstractC0203L.m501b(interfaceC0425y, "heading", new C6928a(new C9749S(c9181u75, c9132p25, 3), true, -884444922), 2);
                                    List list38 = list322222;
                                    InterfaceC5122Z interfaceC5122Z43 = interfaceC5122Z392222;
                                    int i59 = i382222;
                                    C9180U6 c9180u64 = c9180u6;
                                    boolean z37 = z362222;
                                    int i60 = i26;
                                    InterfaceC5122Z interfaceC5122Z44 = interfaceC5122Z332222;
                                    Integer num12 = num102222;
                                    boolean z38 = z342222;
                                    C9295g7 c9295g78 = c9295g762222;
                                    Integer num13 = num112222;
                                    C5399s2 c5399s24 = c5399s232222;
                                    AbstractC0203L.m501b(interfaceC0425y, "metadata", new C6928a(new C9655H3(c9132p25, c9180u64, z37, c9181u75, i60, interfaceC5122Z44, num12, list38, z38, c9295g78, num13, interfaceC5122Z43, c5399s24, i59), true, -1039708611), 2);
                                    C4077H0 c4077h08 = c4077h062222;
                                    EnumC2941u enumC2941u7 = enumC2941u5;
                                    String str14 = null;
                                    if (!z37) {
                                        i58 = i60;
                                        C4148g c4148g7 = c4148g62222;
                                        if (c4148g7 != null && c4148g7.m7334c().size() > 1) {
                                            AbstractC0203L.m501b(interfaceC0425y, "season-title", new C6928a(new C4097O(c4148g7, 1), true, -1121623035), 2);
                                            AbstractC0203L.m501b(interfaceC0425y, "season-picker", new C6928a(new C4079I(enumC2941u7, c4148g7, c4077h08, 20), true, 107086204), 2);
                                        }
                                        if (!z38) {
                                            int i61 = i512222;
                                            if (c4148g7 == null || (preferred = (String) c4148g7.m7333b().get(Integer.valueOf(i61))) == null) {
                                                preferred = (c4148g7 == null || (title = c4148g7.m7335d().getTitle()) == null) ? null : title.getPreferred();
                                            }
                                            AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(i61, "episode-title-"), new C6928a(new C3016L(list38, preferred, 23), true, -985665622), 2);
                                            if (list38.size() > 1) {
                                                AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(i61, "episode-order-"), new C6928a(new C3933p0(16, enumC2941u7), true, 1996401789), 2);
                                            }
                                            boolean isEmpty = list38.isEmpty();
                                            InterfaceC5122Z interfaceC5122Z45 = interfaceC5122Z352222;
                                            Set set9 = set6222;
                                            if (isEmpty) {
                                                interfaceC5122Z42 = interfaceC5122Z45;
                                                c4077h07 = c4077h08;
                                                list37 = list38;
                                                set8 = set9;
                                            } else {
                                                String m16467u = AbstractC10303E.m16467u(i61, "audio-");
                                                c4077h07 = c4077h08;
                                                C4772H c4772h = new C4772H(list38, z352222, interfaceC5122Z45, set9, c5130d0112222, 5);
                                                interfaceC5122Z42 = interfaceC5122Z45;
                                                list37 = list38;
                                                set8 = set9;
                                                AbstractC0203L.m501b(interfaceC0425y, m16467u, new C6928a(c4772h, true, 1293805950), 2);
                                            }
                                            int size3 = list37.size();
                                            List list39 = list37;
                                            List list40 = list312222;
                                            InterfaceC5122Z interfaceC5122Z46 = interfaceC5122Z402222;
                                            if (size3 > 12) {
                                                c9295g77 = c9295g78;
                                                AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(i61, "episode-search-"), new C6928a(new C10007u1(1, interfaceC5122Z46, list40), true, 591210111), 2);
                                            } else {
                                                c9295g77 = c9295g78;
                                            }
                                            List list41 = list352222;
                                            if (list41.size() <= 1 || !AbstractC7049p.m12354c1((String) interfaceC5122Z46.getValue())) {
                                                c9181u74 = c9181u75;
                                                c9180u62 = c9180u64;
                                            } else {
                                                c9180u62 = c9180u64;
                                                c9181u74 = c9181u75;
                                                AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(i61, "episode-ranges-"), new C6928a(new C9619D3(list41, c9180u64, i572222, c5130d0102222, 0), true, -111385728), 2);
                                            }
                                            if (c4148g7 != null && c4148g7.f15388i && list39.isEmpty()) {
                                                AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(i61, "episode-loading-"), new C6928a(new C9669J(6, c9180u62), true, -813981567), 2);
                                            }
                                            if (!AbstractC7049p.m12354c1((String) interfaceC5122Z46.getValue()) && list40.isEmpty()) {
                                                AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(i61, "episode-empty-search-"), new C6928a(new C9696M(2, interfaceC5122Z46, c9180u62), true, -1516577406), 2);
                                            }
                                            interfaceC0425y.mo988c(list40.size(), new C8382d(new C5965X(i61), 12, list40), new C7295r1(25, list40, false), new C6928a(new C9673J3(list40, c9295g77, c9181u74, i61, interfaceC5122Z42, set8, set72222, c9132p25, list362222), true, -1091073711));
                                        }
                                        return C0900B.f3255a;
                                    }
                                    AbstractC0203L.m501b(interfaceC0425y, "reader-connection", new C6928a(new C9669J(7, c9180u64), true, -464949151), 2);
                                    AbstractC0203L.m501b(interfaceC0425y, "chapter-title", new C6928a(new C7206H0(7, interfaceC5122Z43), true, 1895462104), 2);
                                    int size4 = ((List) interfaceC5122Z43.getValue()).size();
                                    InterfaceC5122Z interfaceC5122Z47 = interfaceC5122Z372222;
                                    if (size4 > 1) {
                                        AbstractC0203L.m501b(interfaceC0425y, "chapter-order", new C6928a(new C3016L(enumC2941u7, 24, interfaceC5122Z47), true, 2023963132), 2);
                                    }
                                    if (((Boolean) interfaceC5122Z412222.getValue()).booleanValue()) {
                                        AbstractC0203L.m501b(interfaceC0425y, "chapter-loading", new C6928a(new C9669J(8, c9180u64), true, 1443382195), 2);
                                    }
                                    int size5 = ((List) interfaceC5122Z43.getValue()).size();
                                    InterfaceC5122Z interfaceC5122Z48 = interfaceC5122Z342222;
                                    List list42 = list332222;
                                    if (size5 > 12) {
                                        AbstractC0203L.m501b(interfaceC0425y, "chapter-search", new C6928a(new C4079I(interfaceC5122Z47, interfaceC5122Z48, list42, 21), true, 558646388), 2);
                                    }
                                    List list43 = list342222;
                                    if (list43.size() <= 1 || !AbstractC7049p.m12354c1((String) interfaceC5122Z48.getValue())) {
                                        c9180u63 = c9180u64;
                                    } else {
                                        c9180u63 = c9180u64;
                                        AbstractC0203L.m501b(interfaceC0425y, "chapter-ranges", new C6928a(new C7245b(list43, c9180u64, c0396i32222, i452222, interfaceC5122Z47, c5130d092222), true, -326089419), 2);
                                    }
                                    if (!AbstractC7049p.m12354c1((String) interfaceC5122Z48.getValue()) && list42.isEmpty()) {
                                        AbstractC0203L.m501b(interfaceC0425y, "chapter-empty-search", new C6928a(new C9696M(3, interfaceC5122Z48, c9180u63), true, -1210825226), 2);
                                    }
                                    i58 = i60;
                                    interfaceC0425y.mo988c(list42.size(), new C8382d(new C6976W(22), 11, list42), new C7295r1(24, list42, false), new C6928a(new C9664I3(list42, str1222, c5399s24, c9295g78, interfaceC10248g32222, interfaceC1599e132222, c9181u75, i58), true, -1091073711));
                                    c4077h07 = c4077h08;
                                    c9180u62 = c9180u63;
                                    if (z37) {
                                        str14 = (String) interfaceC5122Z362222.getValue();
                                    } else {
                                        InterfaceC3532w interfaceC3532w2 = (InterfaceC3532w) interfaceC5122Z382222.getValue();
                                        C3529t c3529t = interfaceC3532w2 instanceof C3529t ? (C3529t) interfaceC3532w2 : null;
                                        if (c3529t != null) {
                                            str13 = c3529t.f12818a.f11450b;
                                            if (str13 != null) {
                                                AbstractC0203L.m501b(interfaceC0425y, "error", new C6928a(new C9767U(c9180u62, str13, z37, c5130d0122222, c4077h07, i58), true, -1631198504), 2);
                                            }
                                            return C0900B.f3255a;
                                        }
                                    }
                                    str13 = str14;
                                    if (str13 != null) {
                                    }
                                    return C0900B.f3255a;
                                }
                            };
                            c5155q3 = c5155q;
                            c9181u73 = c9181u7;
                            c5155q3.m8525i0(m8497O23);
                            c5155q3.m8539t();
                            AbstractC12295c.m19526c(m493a2222, null, m10192c2222, m577h2222, null, null, false, (InterfaceC5042c) m8497O23, c5155q, 24960, 234);
                        }
                        valueOf = null;
                        if (num7 != null) {
                        }
                        if (num2 == null) {
                        }
                        Boolean valueOf3222 = Boolean.valueOf(z31);
                        Integer valueOf4222 = Integer.valueOf(i26);
                        C5359i2 m11417l522 = m11417l(interfaceC5122Z27);
                        Object[] objArr3222 = {valueOf3222, valueOf4222, m11417l522 == null ? m11417l522.m8841a() : null, c5411w == null ? c5411w.m8876a() : null};
                        c5155q.m8506Y(-1224400529);
                        boolean m8522h4222 = c5155q.m8522h(z31) | c5155q.m8520g(interfaceC5122Z27) | c5155q.m8520g(c5411w) | c5155q.m8520g(num7) | c5155q.m8524i(c5399s22) | c5155q.m8520g(num2);
                        Integer num8222 = num2;
                        i12 = i11 & 14;
                        m8524i = m8522h4222 | (i12 != 4) | (i29 != 32) | c5155q.m8524i(context2) | c5155q.m8520g(c9295g75);
                        C5411w c5411w4222 = c5411w;
                        m8497O11 = c5155q.m8497O();
                        if (m8524i) {
                        }
                        c5155q2 = c5155q;
                        z23 = z31;
                        i13 = i29;
                        list6 = list5;
                        i14 = i12;
                        c9132p2 = m15345m;
                        interfaceC5122Z5 = interfaceC5122Z3;
                        interfaceC5122Z6 = interfaceC5122Z4;
                        str3 = str2;
                        list7 = list22;
                        interfaceC10248g = interfaceC10248g2;
                        z24 = z13;
                        interfaceC5122Z7 = interfaceC5122Z28;
                        interfaceC5122Z8 = interfaceC5122Z30;
                        c4148g = c4148g5;
                        set2 = set5;
                        interfaceC5122Z9 = interfaceC5122Z29;
                        interfaceC5122Z10 = m8606z;
                        c4077h02 = c4077h0;
                        interfaceC1599e1 = interfaceC1599e12;
                        list8 = list24;
                        i15 = i32;
                        num4 = num3;
                        r20 = null;
                        c6 = 1;
                        enumC2941u2 = enumC2941u;
                        list9 = list;
                        i16 = -1633490746;
                        m8497O11 = new C10000t3(z23, c5411w4222, num7, c5399s22, num8222, c9181u7, context2, c9295g75, interfaceC5122Z27, i8, null);
                        num5 = num7;
                        c5399s2 = c5399s22;
                        context = context2;
                        c9295g7 = c9295g75;
                        interfaceC5122Z11 = interfaceC5122Z27;
                        i17 = i8;
                        c9181u72 = c9181u7;
                        c5155q2.m8525i0(m8497O11);
                        c5155q2.m8539t();
                        AbstractC5157r.m8590j(objArr3222, (InterfaceC5044e) m8497O11, c5155q2);
                        C5359i2 m11417l2222 = m11417l(interfaceC5122Z11);
                        if (m11417l2222 == null) {
                        }
                        c5155q2.m8506Y(i16);
                        int i34222 = i13;
                        m8520g5 = c5155q2.m8520g(m8841a) | (i34222 != 32);
                        m8497O12 = c5155q2.m8497O();
                        if (!m8520g5) {
                        }
                        m8497O12 = AbstractC5157r.m8564S("", C5112U.f20651r);
                        c5155q2.m8525i0(m8497O12);
                        interfaceC5122Z12 = (InterfaceC5122Z) m8497O12;
                        c5155q2.m8539t();
                        C5359i2 m11417l3222 = m11417l(interfaceC5122Z11);
                        if (m11417l3222 == null) {
                        }
                        c5155q2.m8506Y(-1746271574);
                        list10 = list8;
                        m8520g6 = c5155q2.m8520g(m8841a2) | (i34222 != 32) | c5155q2.m8520g(list10);
                        Object m8497O29222 = c5155q2.m8497O();
                        if (m8520g6) {
                        }
                        if (c9295g7 == null) {
                        }
                        if (!(c5399s2 != null)) {
                        }
                        str4 = str3;
                        m8562Q2 = AbstractC5157r.m8562Q(AbstractC9433v4.m15657b(list10, str4, valueOf5));
                        c5155q2.m8525i0(m8562Q2);
                        C5130d0 c5130d06222 = (C5130d0) m8562Q2;
                        c5155q2.m8539t();
                        c9295g72 = c9295g7;
                        m6301E = AbstractC3487a.m6301E(c5130d06222.m8389f(), 0, AbstractC3487a.m6297A(list10.size() - 1, 0));
                        String str10222 = (String) interfaceC5122Z12.getValue();
                        c5155q2.m8506Y(-1224400529);
                        List list27222 = list6;
                        m8520g7 = c5155q2.m8520g(list27222) | c5155q2.m8520g(list10) | c5155q2.m8516e(m6301E) | c5155q2.m8520g(str10222);
                        m8497O13 = c5155q2.m8497O();
                        if (!m8520g7) {
                        }
                        if (AbstractC7049p.m12354c1((String) interfaceC5122Z12.getValue())) {
                        }
                        c5155q2.m8525i0(m8497O13);
                        List list28222 = (List) m8497O13;
                        c5155q2.m8539t();
                        Integer num9222 = num5;
                        m974a = AbstractC0400M.m974a(0, 3, c5155q2);
                        C5359i2 m11417l4222 = m11417l(interfaceC5122Z11);
                        if (m11417l4222 == null) {
                        }
                        Integer valueOf6222 = Integer.valueOf(m6301E);
                        Integer valueOf7222 = Integer.valueOf(list10.size());
                        Boolean valueOf8222 = Boolean.valueOf(AbstractC7049p.m12354c1((String) interfaceC5122Z12.getValue()));
                        String str11222 = m8841a3;
                        final String str12222 = str4;
                        Object[] objArr4222 = new Object[4];
                        objArr4222[0] = str11222;
                        objArr4222[c6] = valueOf6222;
                        objArr4222[2] = valueOf7222;
                        objArr4222[3] = valueOf8222;
                        c5155q2.m8506Y(-1224400529);
                        m8524i2 = c5155q2.m8524i(list10) | c5155q2.m8520g(interfaceC5122Z12) | c5155q2.m8520g(m974a) | c5155q2.m8516e(m6301E);
                        m8497O14 = c5155q2.m8497O();
                        if (m8524i2) {
                        }
                        i18 = m6301E;
                        interfaceC5122Z13 = interfaceC5122Z12;
                        list11 = list10;
                        c0396i = m974a;
                        m8497O14 = new C10009u3(list11, c0396i, i18, interfaceC5122Z13, null);
                        c5155q2.m8525i0(m8497O14);
                        c5155q2.m8539t();
                        AbstractC5157r.m8590j(objArr4222, (InterfaceC5044e) m8497O14, c5155q2);
                        c5155q2.m8506Y(5004770);
                        int i35222 = i15;
                        m8516e2 = c5155q2.m8516e(i35222);
                        m8497O15 = c5155q2.m8497O();
                        if (!m8516e2) {
                        }
                        m8497O15 = AbstractC5157r.m8564S(r20, C5112U.f20651r);
                        c5155q2.m8525i0(m8497O15);
                        InterfaceC5122Z interfaceC5122Z31222 = (InterfaceC5122Z) m8497O15;
                        c5155q2.m8539t();
                        c5155q2.m8506Y(5004770);
                        m8516e3 = c5155q2.m8516e(i35222);
                        m8497O16 = c5155q2.m8497O();
                        if (!m8516e3) {
                        }
                        m8497O16 = AbstractC5157r.m8562Q(0);
                        c5155q2.m8525i0(m8497O16);
                        C5130d0 c5130d07222 = (C5130d0) m8497O16;
                        c5155q2.m8539t();
                        if (!z23) {
                        }
                        z25 = false;
                        C9703M6 c9703m63222 = (C9703M6) interfaceC5122Z31222.getValue();
                        c5155q2.m8506Y(-1633490746);
                        list12 = list9;
                        m8520g8 = c5155q2.m8520g(list12) | c5155q2.m8520g(c9703m63222);
                        m8497O17 = c5155q2.m8497O();
                        if (m8520g8) {
                        }
                        C1332j c1332j2222 = new C1332j();
                        ArrayList arrayList32222 = new ArrayList();
                        while (r18.hasNext()) {
                        }
                        z26 = z25;
                        size = arrayList32222.size();
                        c5130d03 = c5130d07222;
                        i19 = 0;
                        while (i19 < size) {
                        }
                        C9703M6 c9703m622222 = (C9703M6) interfaceC5122Z31222.getValue();
                        if (c9703m622222 != null) {
                        }
                        if (set3 != null) {
                        }
                        c1332j2222.addAll(set);
                        m8497O17 = AbstractC12295c.m19531h(c1332j2222);
                        c5155q2.m8525i0(m8497O17);
                        final Set set62222 = (Set) m8497O17;
                        c5155q2.m8539t();
                        c5155q2.m8506Y(-1633490746);
                        m8520g9 = c5155q2.m8520g(list12) | c5155q2.m8516e(enumC2941u2.ordinal());
                        Object m8497O302222 = c5155q2.m8497O();
                        if (m8520g9) {
                        }
                        enumC2941u3 = enumC2941u2;
                        m6468k0 = AbstractC3489c.m6468k0(AbstractC3489c.m6435O(list12), enumC2941u3);
                        c5155q2.m8525i0(m6468k0);
                        List list292222 = (List) m6468k0;
                        c5155q2.m8539t();
                        c5155q2.m8506Y(5004770);
                        m8516e4 = c5155q2.m8516e(i35222);
                        m8497O18 = c5155q2.m8497O();
                        if (!m8516e4) {
                        }
                        m8497O18 = AbstractC5157r.m8564S("", C5112U.f20651r);
                        c5155q2.m8525i0(m8497O18);
                        interfaceC5122Z14 = (InterfaceC5122Z) m8497O18;
                        c5155q2.m8539t();
                        int size22222 = list12.size();
                        c5155q2.m8506Y(-1746271574);
                        m8516e5 = c5155q2.m8516e(size22222) | c5155q2.m8516e(i35222) | c5155q2.m8516e(enumC2941u3.ordinal());
                        Object m8497O312222 = c5155q2.m8497O();
                        if (m8516e5) {
                        }
                        if (c9295g72 != null) {
                        }
                        m8562Q3 = AbstractC5157r.m8562Q(i20);
                        c5155q2.m8525i0(m8562Q3);
                        C5130d0 c5130d082222 = (C5130d0) m8562Q3;
                        c5155q2.m8539t();
                        InterfaceC5122Z interfaceC5122Z322222 = interfaceC5122Z15;
                        int m6301E22222 = AbstractC3487a.m6301E(c5130d082222.m8389f(), 0, AbstractC3487a.m6297A(list292222.size() - 1, 0));
                        if (AbstractC7049p.m12354c1((String) interfaceC5122Z14.getValue())) {
                        }
                        list13 = list2;
                        Integer valueOf922222 = Integer.valueOf(i17);
                        Boolean valueOf1022222 = Boolean.valueOf(z23);
                        enumC2941u4 = enumC2941u3;
                        c5155q2.m8506Y(-1746271574);
                        c4077h03 = c4077h02;
                        m8522h = c5155q2.m8522h(z23) | c5155q2.m8524i(c4077h03) | (i34222 != 32);
                        m8497O19 = c5155q2.m8497O();
                        if (m8522h) {
                        }
                        list14 = list12;
                        ?? r1122222 = r20;
                        m8497O19 = new C10018v3(z23, c4077h03, i17, r1122222);
                        c5155q2.m8525i0(m8497O19);
                        media = r1122222;
                        c5155q2.m8539t();
                        AbstractC5157r.m8586h(valueOf922222, valueOf1022222, (InterfaceC5044e) m8497O19, c5155q2);
                        Boolean valueOf1122222 = Boolean.valueOf(z23);
                        c4148g2 = c4148g;
                        if (c4148g2 == null) {
                        }
                        c5155q2.m8506Y(-1746271574);
                        final List list3122222 = list13;
                        int i3622222 = i14;
                        m8524i3 = (i3622222 != 4) | c5155q2.m8524i(c4148g2) | c5155q2.m8522h(z23);
                        m8497O20 = c5155q2.m8497O();
                        if (!m8524i3) {
                        }
                        m8497O20 = new C10027w3(c4148g2, z23, c9181u72, null);
                        c5155q2.m8525i0(m8497O20);
                        c5155q2.m8539t();
                        Media.Companion companion22222 = Media.Companion;
                        AbstractC5157r.m8586h(valueOf1122222, m7335d, (InterfaceC5044e) m8497O20, c5155q2);
                        Boolean valueOf1222222 = Boolean.valueOf(z23);
                        Boolean valueOf1322222 = Boolean.valueOf(z24);
                        Integer valueOf1422222 = Integer.valueOf(i35222);
                        Integer valueOf1522222 = Integer.valueOf(c5130d03.m8389f());
                        Object[] objArr522222 = new Object[4];
                        objArr522222[0] = valueOf1222222;
                        objArr522222[c6] = valueOf1322222;
                        objArr522222[2] = valueOf1422222;
                        objArr522222[3] = valueOf1522222;
                        c5155q2.m8506Y(-1224400529);
                        z27 = z24;
                        m8522h2 = c5155q2.m8522h(z23) | c5155q2.m8522h(z27) | c5155q2.m8520g(interfaceC5122Z31222) | c5155q2.m8524i(c4077h03) | c5155q2.m8516e(i35222);
                        m8497O21 = c5155q2.m8497O();
                        if (m8522h2) {
                        }
                        interfaceC5122Z16 = interfaceC5122Z31222;
                        z28 = z27;
                        m8497O21 = new C10045y3(z23, z28, interfaceC5122Z16, c4077h03, i35222, null);
                        c5155q2.m8525i0(m8497O21);
                        c5155q2.m8539t();
                        AbstractC5157r.m8590j(objArr522222, (InterfaceC5044e) m8497O21, c5155q2);
                        Integer valueOf1622222 = Integer.valueOf(i8);
                        Integer valueOf1722222 = Integer.valueOf(c5130d02.m8389f());
                        Boolean valueOf1822222 = Boolean.valueOf(z23);
                        Integer valueOf1922222 = Integer.valueOf(m8389f);
                        objArr = new Object[4];
                        objArr[0] = valueOf1622222;
                        objArr[c6] = valueOf1722222;
                        objArr[2] = valueOf1822222;
                        objArr[3] = valueOf1922222;
                        c5155q2.m8506Y(-1224400529);
                        interfaceC5122Z17 = interfaceC5122Z5;
                        interfaceC5122Z18 = interfaceC5122Z6;
                        interfaceC5122Z19 = interfaceC5122Z9;
                        c9132p22 = c9132p2;
                        m8522h3 = (i34222 != 32) | c5155q2.m8522h(z23) | c5155q2.m8520g(interfaceC5122Z17) | c5155q2.m8520g(interfaceC5122Z18) | c5155q2.m8520g(interfaceC5122Z19) | c5155q2.m8524i(c5399s2) | c5155q2.m8520g(interfaceC5122Z322222) | c5155q2.m8524i(context) | c5155q2.m8520g(c9132p22) | (i3622222 != 4) | c5155q2.m8520g(interfaceC5122Z7);
                        m8497O22 = c5155q2.m8497O();
                        if (m8522h3) {
                        }
                        c4077h04 = c4077h03;
                        c9132p23 = c9132p22;
                        i21 = i35222;
                        interfaceC5122Z20 = interfaceC5122Z17;
                        interfaceC5122Z21 = interfaceC5122Z18;
                        interfaceC5122Z22 = interfaceC5122Z19;
                        i22 = i34222;
                        c5112u = c5112u2;
                        interfaceC5122Z23 = interfaceC5122Z16;
                        list15 = list292222;
                        interfaceC5122Z24 = interfaceC5122Z14;
                        c5130d04 = c5130d06222;
                        c9295g73 = c9295g72;
                        list16 = list28222;
                        c5130d05 = c5130d082222;
                        num6 = num9222;
                        z29 = z26;
                        enumC2941u5 = enumC2941u4;
                        i23 = m6301E22222;
                        list17 = list14;
                        list18 = list11;
                        c0396i2 = c0396i;
                        i24 = i18;
                        interfaceC5122Z25 = interfaceC5122Z13;
                        c4148g3 = c4148g2;
                        objArr2 = objArr;
                        interfaceC5122Z26 = interfaceC5122Z7;
                        m8497O22 = new C9592A3(z23, c5399s2, context, c9132p23, interfaceC5122Z21, interfaceC5122Z20, interfaceC5122Z22, interfaceC5122Z322222, i8, c9181u72, interfaceC5122Z26, null);
                        c5155q2.m8525i0(m8497O22);
                        c5155q2.m8539t();
                        AbstractC5157r.m8590j(objArr2, (InterfaceC5044e) m8497O22, c5155q2);
                        FillElement fillElement22222 = AbstractC6079e.f24408c;
                        WeakHashMap weakHashMap22222 = C0194G0.f664w;
                        InterfaceC7738q m493a22222 = AbstractC0200J0.m493a(fillElement22222, C0222c.m557f(c5155q2).f675k);
                        C0253r0 m10192c22222 = AbstractC6075a.m10192c(0.0f, 0.0f, 0.0f, 28, 7);
                        C0230g m577h22222 = AbstractC0240l.m577h(10);
                        c5155q2.m8506Y(-1224400529);
                        if (i3622222 != 4) {
                        }
                        final Integer num1022222 = num4;
                        final List list3222222 = list17;
                        final boolean z3422222 = z28;
                        final C9295g7 c9295g7622222 = c9295g73;
                        final Integer num1122222 = num6;
                        int i3722222 = c8 | (c5155q2.m8520g(c9132p23) ? 1 : 0) | (c5155q2.m8520g(c9180u6) ? 1 : 0) | (c5155q2.m8522h(z23) ? 1 : 0) | (c5155q2.m8520g(num1022222) ? 1 : 0) | (c5155q2.m8524i(list3222222) ? 1 : 0) | (c5155q2.m8522h(z3422222) ? 1 : 0) | (c5155q2.m8520g(c9295g7622222) ? 1 : 0) | (c5155q2.m8520g(num1122222) ? 1 : 0) | (c5155q2.m8520g(interfaceC5122Z21) ? 1 : 0) | (c5155q2.m8524i(c5399s2) ? 1 : 0);
                        if (i22 != 32) {
                        }
                        final int i3822222 = i31;
                        int i3922222 = i3722222 | c6 | (c5155q2.m8516e(i3822222) ? 1 : 0);
                        final InterfaceC5122Z interfaceC5122Z3322222 = interfaceC5122Z8;
                        int i4022222 = i3922222 | (c5155q2.m8520g(interfaceC5122Z3322222) ? 1 : 0) | (c5155q2.m8516e(enumC2941u5.ordinal()) ? 1 : 0) | (c5155q2.m8520g(interfaceC5122Z26) ? 1 : 0) | (c5155q2.m8520g(interfaceC5122Z20) ? 1 : 0);
                        final InterfaceC5122Z interfaceC5122Z3422222 = interfaceC5122Z25;
                        int i4122222 = i4022222 | (c5155q2.m8520g(interfaceC5122Z3422222) ? 1 : 0);
                        final List list3322222 = list16;
                        int i4222222 = i4122222 | (c5155q2.m8524i(list3322222) ? 1 : 0);
                        final List list3422222 = list18;
                        int i4322222 = i4222222 | (c5155q2.m8524i(list3422222) ? 1 : 0);
                        final C0396I c0396i322222 = c0396i2;
                        int i4422222 = i4322222 | (c5155q2.m8520g(c0396i322222) ? 1 : 0);
                        final int i4522222 = i24;
                        int i4622222 = i4422222 | (c5155q2.m8516e(i4522222) ? 1 : 0);
                        final C5130d0 c5130d0922222 = c5130d04;
                        int i4722222 = i4622222 | (c5155q2.m8520g(c5130d0922222) ? 1 : 0) | (c5155q2.m8520g(str12222) ? 1 : 0);
                        final InterfaceC10248g interfaceC10248g322222 = interfaceC10248g;
                        int i4822222 = i4722222 | (c5155q2.m8524i(interfaceC10248g322222) ? 1 : 0) | (c5155q2.m8520g(interfaceC1599e1) ? 1 : 0);
                        final C4148g c4148g622222 = c4148g3;
                        int i4922222 = i4822222 | (c5155q2.m8524i(c4148g622222) ? 1 : 0);
                        final C4077H0 c4077h0622222 = c4077h04;
                        int i5022222 = i4922222 | (c5155q2.m8524i(c4077h0622222) ? 1 : 0);
                        final int i5122222 = i21;
                        int i5222222 = i5022222 | (c5155q2.m8516e(i5122222) ? 1 : 0);
                        final InterfaceC5122Z interfaceC5122Z3522222 = interfaceC5122Z23;
                        int i5322222 = i5222222 | (c5155q2.m8520g(interfaceC5122Z3522222) ? 1 : 0) | (c5155q2.m8524i(set62222) ? 1 : 0);
                        final boolean z3522222 = z29;
                        int i5422222 = i5322222 | (c5155q2.m8522h(z3522222) ? 1 : 0) | (c5155q2.m8520g(c5130d03) ? 1 : 0) | (c5155q2.m8520g(interfaceC5122Z24) ? 1 : 0) | (c5155q2.m8524i(list3122222) ? 1 : 0);
                        final List list3522222 = list15;
                        int i5522222 = i5422222 | (c5155q2.m8524i(list3522222) ? 1 : 0) | (c5155q2.m8516e(i23) ? 1 : 0);
                        final C5130d0 c5130d01022222 = c5130d05;
                        int i5622222 = i5522222 | (c5155q2.m8520g(c5130d01022222) ? 1 : 0) | (c5155q2.m8524i(set2) ? 1 : 0);
                        final List list3622222 = list7;
                        i25 = i5622222 | (c5155q2.m8524i(list3622222) ? 1 : 0) | (c5155q2.m8520g(interfaceC5122Z22) ? 1 : 0) | (c5155q2.m8520g(interfaceC5122Z10) ? 1 : 0) | (c5155q2.m8520g(c5130d02) ? 1 : 0);
                        m8497O23 = c5155q2.m8497O();
                        final boolean z3622222 = z23;
                        if (i25 == 0) {
                        }
                        final InterfaceC5122Z interfaceC5122Z3622222 = interfaceC5122Z22;
                        final C5130d0 c5130d01122222 = c5130d03;
                        final C5399s2 c5399s2322222 = c5399s2;
                        final InterfaceC5122Z interfaceC5122Z3722222 = interfaceC5122Z26;
                        final InterfaceC5122Z interfaceC5122Z3822222 = interfaceC5122Z10;
                        final int i5722222 = i23;
                        final C9132P2 c9132p2422222 = c9132p23;
                        final InterfaceC5122Z interfaceC5122Z3922222 = interfaceC5122Z21;
                        final C5130d0 c5130d01222222 = c5130d02;
                        final Set set722222 = set2;
                        final InterfaceC1599e1 interfaceC1599e1322222 = interfaceC1599e1;
                        final InterfaceC5122Z interfaceC5122Z4022222 = interfaceC5122Z24;
                        i26 = i8;
                        final InterfaceC5122Z interfaceC5122Z4122222 = interfaceC5122Z20;
                        m8497O23 = new InterfaceC5042c() { // from class: l5.s3
                            /* JADX WARN: Removed duplicated region for block: B:27:0x03af  */
                            @Override // p186V6.InterfaceC5042c
                            /* renamed from: c */
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final Object mo350c(Object obj7) {
                                int i58;
                                String preferred;
                                MediaTitle title;
                                InterfaceC5122Z interfaceC5122Z42;
                                C4077H0 c4077h07;
                                List list37;
                                Set set8;
                                C9295g7 c9295g77;
                                C9181U7 c9181u74;
                                C9180U6 c9180u62;
                                String str13;
                                C9180U6 c9180u63;
                                InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj7;
                                AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyColumn");
                                C9181U7 c9181u75 = c9181u7;
                                C9132P2 c9132p25 = c9132p2422222;
                                AbstractC0203L.m501b(interfaceC0425y, "heading", new C6928a(new C9749S(c9181u75, c9132p25, 3), true, -884444922), 2);
                                List list38 = list3222222;
                                InterfaceC5122Z interfaceC5122Z43 = interfaceC5122Z3922222;
                                int i59 = i3822222;
                                C9180U6 c9180u64 = c9180u6;
                                boolean z37 = z3622222;
                                int i60 = i26;
                                InterfaceC5122Z interfaceC5122Z44 = interfaceC5122Z3322222;
                                Integer num12 = num1022222;
                                boolean z38 = z3422222;
                                C9295g7 c9295g78 = c9295g7622222;
                                Integer num13 = num1122222;
                                C5399s2 c5399s24 = c5399s2322222;
                                AbstractC0203L.m501b(interfaceC0425y, "metadata", new C6928a(new C9655H3(c9132p25, c9180u64, z37, c9181u75, i60, interfaceC5122Z44, num12, list38, z38, c9295g78, num13, interfaceC5122Z43, c5399s24, i59), true, -1039708611), 2);
                                C4077H0 c4077h08 = c4077h0622222;
                                EnumC2941u enumC2941u7 = enumC2941u5;
                                String str14 = null;
                                if (!z37) {
                                    i58 = i60;
                                    C4148g c4148g7 = c4148g622222;
                                    if (c4148g7 != null && c4148g7.m7334c().size() > 1) {
                                        AbstractC0203L.m501b(interfaceC0425y, "season-title", new C6928a(new C4097O(c4148g7, 1), true, -1121623035), 2);
                                        AbstractC0203L.m501b(interfaceC0425y, "season-picker", new C6928a(new C4079I(enumC2941u7, c4148g7, c4077h08, 20), true, 107086204), 2);
                                    }
                                    if (!z38) {
                                        int i61 = i5122222;
                                        if (c4148g7 == null || (preferred = (String) c4148g7.m7333b().get(Integer.valueOf(i61))) == null) {
                                            preferred = (c4148g7 == null || (title = c4148g7.m7335d().getTitle()) == null) ? null : title.getPreferred();
                                        }
                                        AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(i61, "episode-title-"), new C6928a(new C3016L(list38, preferred, 23), true, -985665622), 2);
                                        if (list38.size() > 1) {
                                            AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(i61, "episode-order-"), new C6928a(new C3933p0(16, enumC2941u7), true, 1996401789), 2);
                                        }
                                        boolean isEmpty = list38.isEmpty();
                                        InterfaceC5122Z interfaceC5122Z45 = interfaceC5122Z3522222;
                                        Set set9 = set62222;
                                        if (isEmpty) {
                                            interfaceC5122Z42 = interfaceC5122Z45;
                                            c4077h07 = c4077h08;
                                            list37 = list38;
                                            set8 = set9;
                                        } else {
                                            String m16467u = AbstractC10303E.m16467u(i61, "audio-");
                                            c4077h07 = c4077h08;
                                            C4772H c4772h = new C4772H(list38, z3522222, interfaceC5122Z45, set9, c5130d01122222, 5);
                                            interfaceC5122Z42 = interfaceC5122Z45;
                                            list37 = list38;
                                            set8 = set9;
                                            AbstractC0203L.m501b(interfaceC0425y, m16467u, new C6928a(c4772h, true, 1293805950), 2);
                                        }
                                        int size3 = list37.size();
                                        List list39 = list37;
                                        List list40 = list3122222;
                                        InterfaceC5122Z interfaceC5122Z46 = interfaceC5122Z4022222;
                                        if (size3 > 12) {
                                            c9295g77 = c9295g78;
                                            AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(i61, "episode-search-"), new C6928a(new C10007u1(1, interfaceC5122Z46, list40), true, 591210111), 2);
                                        } else {
                                            c9295g77 = c9295g78;
                                        }
                                        List list41 = list3522222;
                                        if (list41.size() <= 1 || !AbstractC7049p.m12354c1((String) interfaceC5122Z46.getValue())) {
                                            c9181u74 = c9181u75;
                                            c9180u62 = c9180u64;
                                        } else {
                                            c9180u62 = c9180u64;
                                            c9181u74 = c9181u75;
                                            AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(i61, "episode-ranges-"), new C6928a(new C9619D3(list41, c9180u64, i5722222, c5130d01022222, 0), true, -111385728), 2);
                                        }
                                        if (c4148g7 != null && c4148g7.f15388i && list39.isEmpty()) {
                                            AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(i61, "episode-loading-"), new C6928a(new C9669J(6, c9180u62), true, -813981567), 2);
                                        }
                                        if (!AbstractC7049p.m12354c1((String) interfaceC5122Z46.getValue()) && list40.isEmpty()) {
                                            AbstractC0203L.m501b(interfaceC0425y, AbstractC10303E.m16467u(i61, "episode-empty-search-"), new C6928a(new C9696M(2, interfaceC5122Z46, c9180u62), true, -1516577406), 2);
                                        }
                                        interfaceC0425y.mo988c(list40.size(), new C8382d(new C5965X(i61), 12, list40), new C7295r1(25, list40, false), new C6928a(new C9673J3(list40, c9295g77, c9181u74, i61, interfaceC5122Z42, set8, set722222, c9132p25, list3622222), true, -1091073711));
                                    }
                                    return C0900B.f3255a;
                                }
                                AbstractC0203L.m501b(interfaceC0425y, "reader-connection", new C6928a(new C9669J(7, c9180u64), true, -464949151), 2);
                                AbstractC0203L.m501b(interfaceC0425y, "chapter-title", new C6928a(new C7206H0(7, interfaceC5122Z43), true, 1895462104), 2);
                                int size4 = ((List) interfaceC5122Z43.getValue()).size();
                                InterfaceC5122Z interfaceC5122Z47 = interfaceC5122Z3722222;
                                if (size4 > 1) {
                                    AbstractC0203L.m501b(interfaceC0425y, "chapter-order", new C6928a(new C3016L(enumC2941u7, 24, interfaceC5122Z47), true, 2023963132), 2);
                                }
                                if (((Boolean) interfaceC5122Z4122222.getValue()).booleanValue()) {
                                    AbstractC0203L.m501b(interfaceC0425y, "chapter-loading", new C6928a(new C9669J(8, c9180u64), true, 1443382195), 2);
                                }
                                int size5 = ((List) interfaceC5122Z43.getValue()).size();
                                InterfaceC5122Z interfaceC5122Z48 = interfaceC5122Z3422222;
                                List list42 = list3322222;
                                if (size5 > 12) {
                                    AbstractC0203L.m501b(interfaceC0425y, "chapter-search", new C6928a(new C4079I(interfaceC5122Z47, interfaceC5122Z48, list42, 21), true, 558646388), 2);
                                }
                                List list43 = list3422222;
                                if (list43.size() <= 1 || !AbstractC7049p.m12354c1((String) interfaceC5122Z48.getValue())) {
                                    c9180u63 = c9180u64;
                                } else {
                                    c9180u63 = c9180u64;
                                    AbstractC0203L.m501b(interfaceC0425y, "chapter-ranges", new C6928a(new C7245b(list43, c9180u64, c0396i322222, i4522222, interfaceC5122Z47, c5130d0922222), true, -326089419), 2);
                                }
                                if (!AbstractC7049p.m12354c1((String) interfaceC5122Z48.getValue()) && list42.isEmpty()) {
                                    AbstractC0203L.m501b(interfaceC0425y, "chapter-empty-search", new C6928a(new C9696M(3, interfaceC5122Z48, c9180u63), true, -1210825226), 2);
                                }
                                i58 = i60;
                                interfaceC0425y.mo988c(list42.size(), new C8382d(new C6976W(22), 11, list42), new C7295r1(24, list42, false), new C6928a(new C9664I3(list42, str12222, c5399s24, c9295g78, interfaceC10248g322222, interfaceC1599e1322222, c9181u75, i58), true, -1091073711));
                                c4077h07 = c4077h08;
                                c9180u62 = c9180u63;
                                if (z37) {
                                    str14 = (String) interfaceC5122Z3622222.getValue();
                                } else {
                                    InterfaceC3532w interfaceC3532w2 = (InterfaceC3532w) interfaceC5122Z3822222.getValue();
                                    C3529t c3529t = interfaceC3532w2 instanceof C3529t ? (C3529t) interfaceC3532w2 : null;
                                    if (c3529t != null) {
                                        str13 = c3529t.f12818a.f11450b;
                                        if (str13 != null) {
                                            AbstractC0203L.m501b(interfaceC0425y, "error", new C6928a(new C9767U(c9180u62, str13, z37, c5130d01222222, c4077h07, i58), true, -1631198504), 2);
                                        }
                                        return C0900B.f3255a;
                                    }
                                }
                                str13 = str14;
                                if (str13 != null) {
                                }
                                return C0900B.f3255a;
                            }
                        };
                        c5155q3 = c5155q;
                        c9181u73 = c9181u7;
                        c5155q3.m8525i0(m8497O23);
                        c5155q3.m8539t();
                        AbstractC12295c.m19526c(m493a22222, null, m10192c22222, m577h22222, null, null, false, (InterfaceC5042c) m8497O23, c5155q, 24960, 234);
                    }
                }
            }
            z8 = false;
            c5155q.m8506Y(-1633490746);
            if (i29 != 32) {
            }
            i10 = m15345m.f38357h;
            m8516e = z32 | c5155q.m8516e(i10);
            Object m8497O252 = c5155q.m8497O();
            if (m8516e) {
            }
            if (i10 < 1) {
            }
            C6434f c6434f2 = new C6434f(1, i10, 1);
            ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(c6434f2, 10));
            it = c6434f2.iterator();
            while (it.f25940o) {
            }
            c4077h0 = c4077h05;
            c5155q.m8525i0(arrayList4);
            obj2 = arrayList4;
            list = (List) obj2;
            c5155q.m8536q(false);
            list2 = C1157z.f3959m;
            if (z31) {
            }
            list = list2;
            c5155q.m8506Y(5004770);
            if (i29 != 32) {
            }
            m8497O = c5155q.m8497O();
            C5112U c5112u32 = C5112U.f20651r;
            if (!z9) {
            }
            c5359i2 = (C5359i2) c9181u7.f38643e.get(Integer.valueOf(i26));
            if (c5359i2 == null) {
            }
            m8497O = AbstractC5157r.m8564S(c5359i2, c5112u32);
            c5155q.m8525i0(m8497O);
            InterfaceC5122Z interfaceC5122Z272 = (InterfaceC5122Z) m8497O;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            if (i29 != 32) {
            }
            m8497O2 = c5155q.m8497O();
            if (z10) {
            }
            l8 = (Long) c9181u7.f38648j.get(Integer.valueOf(i26));
            if (l8 != null) {
            }
            z11 = false;
            z12 = z11;
            list3 = (List) c9181u7.f38645g.get(Integer.valueOf(i26));
            if (list3 == null) {
            }
            if (z12) {
            }
            z14 = false;
            if (!z14) {
            }
            m8497O2 = AbstractC5157r.m8564S(list4 != null ? list2 : list4, c5112u32);
            c5155q.m8525i0(m8497O2);
            interfaceC5122Z = (InterfaceC5122Z) m8497O2;
            c5155q.m8536q(false);
            C5371l2 c5371l222 = C5371l2.f21793a;
            int m8389f2 = C5371l2.f21798f.m8389f();
            c5155q.m8506Y(5004770);
            if (i29 != 32) {
            }
            m8497O3 = c5155q.m8497O();
            if (!z16) {
            }
            m8497O3 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u32);
            c5155q.m8525i0(m8497O3);
            interfaceC5122Z2 = (InterfaceC5122Z) m8497O3;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            if (i29 != 32) {
            }
            m8497O4 = c5155q.m8497O();
            if (!z17) {
            }
            m8497O4 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u32);
            c5155q.m8525i0(m8497O4);
            InterfaceC5122Z interfaceC5122Z282 = (InterfaceC5122Z) m8497O4;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            if (i29 != 32) {
            }
            Object m8497O262 = c5155q.m8497O();
            if (z18) {
            }
            interfaceC5122Z3 = interfaceC5122Z2;
            m8564S = AbstractC5157r.m8564S(null, c5112u32);
            c5155q.m8525i0(m8564S);
            InterfaceC5122Z interfaceC5122Z292 = (InterfaceC5122Z) m8564S;
            c5155q.m8536q(false);
            c5155q.m8506Y(5004770);
            if (i29 != 32) {
            }
            Object m8497O272 = c5155q.m8497O();
            if (z19) {
            }
            z20 = false;
            m8562Q = AbstractC5157r.m8562Q(0);
            c5155q.m8525i0(m8562Q);
            c5130d0 = (C5130d0) m8562Q;
            c5155q.m8536q(z20);
            c5155q.m8506Y(5004770);
            if (i29 != 32) {
            }
            m8497O5 = c5155q.m8497O();
            if (!z21) {
            }
            m8497O5 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u32);
            c5155q.m8525i0(m8497O5);
            InterfaceC5122Z interfaceC5122Z302 = (InterfaceC5122Z) m8497O5;
            c5155q.m8536q(false);
            if (c4148g4 == null) {
            }
            if (!z31) {
            }
            C0812O c0812o2 = C0812O.f2913a;
            InterfaceC5122Z m8606z22 = AbstractC5157r.m8606z(C0812O.f2922j, c5155q);
            List list202 = (List) m8606z22.getValue();
            C4148g c4148g52 = c4148g4;
            c5155q.m8506Y(-1633490746);
            m8520g = c5155q.m8520g(list202) | c5155q.m8516e(i30);
            m8497O6 = c5155q.m8497O();
            set = C1120B.f3914m;
            if (!m8520g) {
            }
            it2 = ((List) m8606z22.getValue()).iterator();
            while (true) {
                if (it2.hasNext()) {
                }
                it2 = it3;
            }
            C0799B c0799b2 = (C0799B) obj3;
            if (c0799b2 == null) {
            }
            if (set4 != null) {
            }
            c5155q.m8525i0(m8497O6);
            Set set52 = (Set) m8497O6;
            m7239y = AbstractC4069E1.m7239y(c5155q, false, 5004770, list);
            m8497O7 = c5155q.m8497O();
            if (m7239y) {
            }
            List<EpisodeItem> list212 = list;
            c5130d02 = c5130d0;
            interfaceC5122Z4 = interfaceC5122Z;
            ArrayList arrayList22 = new ArrayList(AbstractC1149r.m2354q0(list212, 10));
            while (r0.hasNext()) {
            }
            i11 = i28;
            c5155q.m8525i0(arrayList22);
            m8497O7 = arrayList22;
            List list222 = (List) m8497O7;
            c5155q.m8536q(false);
            C9295g7 c9295g752 = (C9295g7) c9071i4.f37998f.get(Integer.valueOf(i31));
            InterfaceC10248g interfaceC10248g22 = (InterfaceC10248g) c5155q.m8530l(AbstractC1652w0.f5727g);
            InterfaceC1599e1 interfaceC1599e122 = (InterfaceC1599e1) c5155q.m8530l(AbstractC1652w0.f5734n);
            List list232 = (List) interfaceC5122Z4.getValue();
            c5155q.m8506Y(-1633490746);
            m8520g2 = c5155q.m8520g(list232) | c5155q.m8516e(enumC2941u6.ordinal());
            Object m8497O282 = c5155q.m8497O();
            if (m8520g2) {
            }
            enumC2941u = enumC2941u6;
            m15659d = AbstractC9433v4.m15659d((List) interfaceC5122Z4.getValue(), enumC2941u);
            c5155q.m8525i0(m15659d);
            list5 = (List) m15659d;
            m7239y2 = AbstractC4069E1.m7239y(c5155q, false, 5004770, list5);
            m8497O8 = c5155q.m8497O();
            if (!m7239y2) {
            }
            m8497O8 = AbstractC9433v4.m15658c(list5);
            c5155q.m8525i0(m8497O8);
            List list242 = (List) m8497O8;
            c5155q.m8536q(false);
            List list252 = (List) interfaceC5122Z4.getValue();
            C5359i2 c5359i262 = (C5359i2) interfaceC5122Z272.getValue();
            if (c5359i262 == null) {
            }
            if (c5399s22 != null) {
            }
            int i322 = i30;
            c5155q.m8506Y(-1746271574);
            m8520g3 = c5155q.m8520g(str7) | c5155q.m8520g(list252) | c5155q.m8520g(str8);
            m8497O9 = c5155q.m8497O();
            if (!m8520g3) {
            }
            if (c5399s22 != null) {
            }
            str = null;
            c5155q.m8525i0(str);
            m8497O9 = str;
            str2 = (String) m8497O9;
            c5155q.m8539t();
            List m11416k2 = m11416k(interfaceC5122Z4);
            c5155q.m8506Y(-1633490746);
            m8520g4 = c5155q.m8520g(m11416k2) | c5155q.m8520g(str2);
            m8497O10 = c5155q.m8497O();
            if (!m8520g4) {
            }
            if (str2 != null) {
            }
            num = null;
            c5155q.m8525i0(num);
            m8497O10 = num;
            Integer num72 = (Integer) m8497O10;
            c5155q.m8539t();
            if (enumC2941u != EnumC2941u.f10624p) {
            }
        }
        C5154p0 m8541v2 = c5155q.m8541v();
        if (m8541v2 != null) {
            m8541v2.m8481f(new C9915k(c9181u73, i26, i9, 5));
        }
    }

    /* renamed from: k */
    public static final List m11416k(InterfaceC5122Z interfaceC5122Z) {
        return (List) interfaceC5122Z.getValue();
    }

    /* renamed from: l */
    public static final C5359i2 m11417l(InterfaceC5122Z interfaceC5122Z) {
        return (C5359i2) interfaceC5122Z.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x005d  */
    /* JADX WARN: Type inference failed for: r2v12, types: [e0.a] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11418m(String str, String str2, boolean z8, InterfaceC7738q interfaceC7738q, C6928a c6928a, InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8, int i9) {
        C6928a c6928a2;
        int i10;
        int i11;
        C1386i c1386i;
        C5155q c5155q2;
        C6928a c6928a3;
        C5155q c5155q3 = c5155q;
        c5155q3.m8509a0(-1557217074);
        int i12 = (c5155q3.m8520g(str) ? 4 : 2) | i8;
        if ((i8 & 48) == 0) {
            i12 |= c5155q3.m8520g(str2) ? 32 : 16;
        }
        int i13 = i12 | (c5155q3.m8522h(z8) ? 256 : 128);
        int i14 = i9 & 16;
        if (i14 != 0) {
            i13 |= 24576;
        } else if ((i8 & 24576) == 0) {
            C6928a c6928a4 = c6928a;
            i13 |= c5155q3.m8524i(c6928a4) ? 16384 : 8192;
            c6928a2 = c6928a4;
            i10 = i13 | (!c5155q3.m8524i(interfaceC5040a) ? 131072 : 65536);
            if ((i10 & 74899) == 74898 || !c5155q3.m8487E()) {
                C6928a c6928a5 = i14 == 0 ? null : c6928a2;
                C9180U6 c9180u6 = (C9180U6) c5155q3.m8530l(AbstractC9778V1.f41423a);
                float f8 = 10;
                InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6065a.m10179e(AbstractC9778V1.m15964z(AbstractC6079e.m10214e(interfaceC7738q, 1.0f), c9180u6, f8, !z8 ? C10548x.m17061c(0.15f, c9180u6.f38620a) : c9180u6.f38627h, !z8 ? c9180u6.f38620a : c9180u6.f38629j, z8, false, 224), false, null, null, interfaceC5040a, 7), 15, f8);
                C0265x0 m589b = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q3, 48);
                i11 = c5155q3.f20740P;
                InterfaceC5142j0 m8533n = c5155q3.m8533n();
                InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q3, m10198i);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j = C1390k.f4891b;
                c5155q3.m8513c0();
                if (c5155q3.f20739O) {
                    c5155q3.m8531l0();
                } else {
                    c5155q3.m8532m(c1388j);
                }
                C1386i c1386i2 = C1390k.f4895f;
                AbstractC5157r.m8579d0(c1386i2, c5155q3, m589b);
                C1386i c1386i3 = C1390k.f4894e;
                AbstractC5157r.m8579d0(c1386i3, c5155q3, m8533n);
                c1386i = C1390k.f4896g;
                if (!c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i11))) {
                    AbstractC10303E.m16437A(i11, c5155q3, i11, c1386i);
                }
                C1386i c1386i4 = C1390k.f4893d;
                AbstractC5157r.m8579d0(c1386i4, c5155q3, m13360c);
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException(AbstractC10303E.m16469w("invalid weight ", 1.0f, "; must be greater than zero").toString());
                }
                LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true);
                C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.f808c, C7723b.f31611y, c5155q3, 0);
                int i15 = c5155q3.f20740P;
                InterfaceC5142j0 m8533n2 = c5155q3.m8533n();
                InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q3, layoutWeightElement);
                c5155q3.m8513c0();
                if (c5155q3.f20739O) {
                    c5155q3.m8532m(c1388j);
                } else {
                    c5155q3.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i2, c5155q3, m591a);
                AbstractC5157r.m8579d0(c1386i3, c5155q3, m8533n2);
                if (c5155q3.f20739O || !AbstractC5444k.m9023c(c5155q3.m8497O(), Integer.valueOf(i15))) {
                    AbstractC10303E.m16437A(i15, c5155q3, i15, c1386i);
                }
                AbstractC5157r.m8579d0(c1386i4, c5155q3, m13360c2);
                C6928a c6928a6 = c6928a5;
                AbstractC4237E3.m7395b(str, null, z8 ? c9180u6.f38620a : c9180u6.f38630k, 0L, null, null, 0L, null, 0L, 2, false, 2, 0, null, C3617M.m6723a(AbstractC9820Z7.f41705d, 0L, AbstractC3488b.m6368I(15), null, null, 0L, null, null, 0, 0L, null, 16777213), c5155q, i10 & 14, 3120, 55290);
                C5155q c5155q4 = c5155q;
                c5155q4.m8506Y(1250399328);
                C5155q c5155q5 = c5155q4;
                if (!AbstractC7049p.m12354c1(str2)) {
                    AbstractC4237E3.m7395b(str2, null, c9180u6.f38631l, 0L, null, null, 0L, null, 0L, 2, false, 1, 0, null, AbstractC9820Z7.f41708g, c5155q, (i10 >> 3) & 14, 1575984, 55290);
                    c5155q5 = c5155q;
                }
                c5155q5.m8536q(false);
                c5155q5.m8536q(true);
                c5155q5.m8506Y(1183585906);
                ?? r22 = c6928a6;
                if (r22 != 0) {
                    r22.mo3i(c5155q5, Integer.valueOf((i10 >> 12) & 14));
                }
                c5155q5.m8536q(false);
                c5155q5.m8536q(true);
                c6928a3 = r22;
                c5155q2 = c5155q5;
            } else {
                c5155q3.m8500S();
                c6928a3 = c6928a2;
                c5155q2 = c5155q3;
            }
            C6928a c6928a7 = c6928a3;
            C5154p0 m8541v = c5155q2.m8541v();
            if (m8541v != null) {
                m8541v.f20721d = new C3943r0(str, str2, z8, interfaceC7738q, c6928a7, interfaceC5040a, i8, i9);
                return;
            }
            return;
        }
        c6928a2 = c6928a;
        i10 = i13 | (!c5155q3.m8524i(interfaceC5040a) ? 131072 : 65536);
        if ((i10 & 74899) == 74898) {
        }
        if (i14 == 0) {
        }
        C9180U6 c9180u62 = (C9180U6) c5155q3.m8530l(AbstractC9778V1.f41423a);
        float f82 = 10;
        InterfaceC7738q m10198i2 = AbstractC6075a.m10198i(AbstractC6065a.m10179e(AbstractC9778V1.m15964z(AbstractC6079e.m10214e(interfaceC7738q, 1.0f), c9180u62, f82, !z8 ? C10548x.m17061c(0.15f, c9180u62.f38620a) : c9180u62.f38627h, !z8 ? c9180u62.f38620a : c9180u62.f38629j, z8, false, 224), false, null, null, interfaceC5040a, 7), 15, f82);
        C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.f806a, C7723b.f31609w, c5155q3, 48);
        i11 = c5155q3.f20740P;
        InterfaceC5142j0 m8533n3 = c5155q3.m8533n();
        InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q3, m10198i2);
        InterfaceC1392l.f4899d.getClass();
        C1388j c1388j2 = C1390k.f4891b;
        c5155q3.m8513c0();
        if (c5155q3.f20739O) {
        }
        C1386i c1386i22 = C1390k.f4895f;
        AbstractC5157r.m8579d0(c1386i22, c5155q3, m589b2);
        C1386i c1386i32 = C1390k.f4894e;
        AbstractC5157r.m8579d0(c1386i32, c5155q3, m8533n3);
        c1386i = C1390k.f4896g;
        if (!c5155q3.f20739O) {
        }
        AbstractC10303E.m16437A(i11, c5155q3, i11, c1386i);
        C1386i c1386i42 = C1390k.f4893d;
        AbstractC5157r.m8579d0(c1386i42, c5155q3, m13360c3);
        if (1.0f > 0.0d) {
        }
    }

    /* renamed from: n */
    public static final void m11419n(int i8, int i9, InterfaceC5040a interfaceC5040a, C5155q c5155q, InterfaceC7738q interfaceC7738q, String str, boolean z8) {
        int i10;
        int i11;
        InterfaceC7738q interfaceC7738q2;
        c5155q.m8509a0(-196012784);
        if ((i8 & 6) == 0) {
            i10 = i8 | (c5155q.m8520g(str) ? 4 : 2);
        } else {
            i10 = i8;
        }
        int i12 = i10 | (c5155q.m8524i(interfaceC5040a) ? 256 : 128);
        int i13 = i9 & 8;
        if (i13 != 0) {
            i11 = i12 | 3072;
        } else {
            i11 = i12 | (c5155q.m8520g(interfaceC7738q) ? 2048 : 1024);
        }
        int i14 = i11;
        if ((i14 & 1171) == 1170 && c5155q.m8487E()) {
            c5155q.m8500S();
            interfaceC7738q2 = interfaceC7738q;
        } else {
            InterfaceC7738q interfaceC7738q3 = C7735n.f31624m;
            InterfaceC7738q interfaceC7738q4 = i13 != 0 ? interfaceC7738q3 : interfaceC7738q;
            C1522f m3266b = AbstractC1523g.m3266b(10);
            C3693q m6858c = AbstractC3692p.m6858c(c5155q);
            C3617M c3617m = ((C4272L3) c5155q.m8530l(AbstractC4277M3.f16205a)).f16152m;
            C4871t c4871t = C4871t.f19474u;
            long j8 = C10548x.f44717e;
            long m6864f = m6858c.m6864f(j8);
            InterfaceC7738q interfaceC7738q5 = interfaceC7738q4;
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(AbstractC10102f.m16047N(AbstractC3692p.m6856a(interfaceC7738q4, m6858c, m3266b, 0.0f, c5155q, (i14 >> 9) & 14, 4), m3266b), m6858c.m6859a(C10548x.m17061c(z8 ? 0.24f : 0.12f, j8)), m3266b);
            if (!z8) {
                interfaceC7738q3 = AbstractC10102f.m16044K(interfaceC7738q3, 1, C10548x.m17061c(0.22f, j8), m3266b);
            }
            InterfaceC7738q m10198i = AbstractC6075a.m10198i(AbstractC6065a.m10179e(m10176b.mo483j(interfaceC7738q3), false, null, null, interfaceC5040a, 7), 14, 9);
            c5155q.m8506Y(5004770);
            int i15 = i14 & 14;
            boolean z9 = i15 == 4;
            Object m8497O = c5155q.m8497O();
            if (z9 || m8497O == C5145l.f20694a) {
                m8497O = new C1995A1(str, 19);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            AbstractC4237E3.m7395b(str, AbstractC3225m.m5612a(m10198i, false, (InterfaceC5042c) m8497O), m6864f, 0L, c4871t, null, 0L, null, 0L, 0, false, 0, 0, null, c3617m, c5155q, i15 | 196608, 0, 65496);
            interfaceC7738q2 = interfaceC7738q5;
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C8223s2(str, z8, interfaceC5040a, interfaceC7738q2, i8, i9, 0);
        }
    }

    /* renamed from: o */
    public static final void m11420o(boolean z8, int i8, String str, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, InterfaceC7738q interfaceC7738q, C10257p c10257p, C5155q c5155q, int i9) {
        int i10 = 1;
        AbstractC5444k.m9028h(str, "nextEpisodeLabel");
        AbstractC5444k.m9028h(interfaceC5040a, "onPlayNow");
        AbstractC5444k.m9028h(interfaceC5040a2, "onCancel");
        c5155q.m8509a0(1397866867);
        int i11 = i9 | (c5155q.m8522h(z8) ? 4 : 2) | (c5155q.m8516e(i8) ? 32 : 16) | (c5155q.m8520g(str) ? 256 : 128) | (c5155q.m8524i(interfaceC5040a) ? 2048 : 1024) | (c5155q.m8524i(interfaceC5040a2) ? 16384 : 8192) | (c5155q.m8520g(interfaceC7738q) ? 131072 : 65536) | (c5155q.m8520g(c10257p) ? 1048576 : 524288);
        if ((599187 & i11) == 599186 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C11160N m18401b = AbstractC11155I.m18401b(null, 3);
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8497O == c5112u) {
                m8497O = new C8103g2(i10);
                c5155q.m8525i0(m8497O);
            }
            c5155q.m8536q(false);
            Object obj = AbstractC11344K0.f48129a;
            C11160N m18405a = m18401b.m18405a(new C11160N(new C11183f0((C11162P) null, new C11179d0(new C10100d((InterfaceC5042c) m8497O, 4), AbstractC11365d.m18586q(0.0f, 400.0f, 1, new C6454i(AbstractC3489c.m6465j(1, 1)))), (C11147A) null, (C11167V) null, (LinkedHashMap) null, 61)));
            C11161O m18402c = AbstractC11155I.m18402c(null, 3);
            c5155q.m8506Y(1849434622);
            Object m8497O2 = c5155q.m8497O();
            if (m8497O2 == c5112u) {
                m8497O2 = new C8103g2(2);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC6063a.m10171d(z8, interfaceC7738q, m18405a, m18402c.m18406a(new C11161O(new C11183f0((C11162P) null, new C11179d0(new C10100d((InterfaceC5042c) m8497O2, 6), AbstractC11365d.m18586q(0.0f, 400.0f, 1, new C6454i(AbstractC3489c.m6465j(1, 1)))), (C11147A) null, (C11167V) null, (LinkedHashMap) null, 61))), null, AbstractC6929b.m12224b(1082259867, new C5772o(str, i8, interfaceC5040a, c10257p, interfaceC5040a2), c5155q), c5155q, (i11 & 14) | 200064 | ((i11 >> 12) & 112), 16);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C4565i(z8, i8, str, interfaceC5040a, interfaceC5040a2, interfaceC7738q, c10257p, i9, 2);
        }
    }

    /* renamed from: p */
    public static final void m11421p(String str, String str2, InterfaceC7738q interfaceC7738q, C5155q c5155q, int i8) {
        c5155q.m8509a0(-1466759789);
        int i9 = i8 | (c5155q.m8520g(str) ? 4 : 2) | (c5155q.m8520g(str2) ? 32 : 16);
        if ((i9 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            C9180U6 c9180u6 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
            InterfaceC7738q m10176b = AbstractC6065a.m10176b(AbstractC6075a.m10197h(AbstractC9778V1.m15959u(interfaceC7738q, c9180u6, 0L, 0L, false, 30), 2), c9180u6.f38628i, AbstractC10513V.f44630a);
            InterfaceC0997J m587e = AbstractC0254s.m587e(C7723b.f31603q, false);
            int i10 = c5155q.f20740P;
            InterfaceC5142j0 m8533n = c5155q.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q, m10176b);
            InterfaceC1392l.f4899d.getClass();
            InterfaceC5040a interfaceC5040a = C1390k.f4891b;
            c5155q.m8513c0();
            if (c5155q.f20739O) {
                c5155q.m8532m(interfaceC5040a);
            } else {
                c5155q.m8531l0();
            }
            AbstractC5157r.m8579d0(C1390k.f4895f, c5155q, m587e);
            AbstractC5157r.m8579d0(C1390k.f4894e, c5155q, m8533n);
            C1386i c1386i = C1390k.f4896g;
            if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i10))) {
                AbstractC10303E.m16437A(i10, c5155q, i10, c1386i);
            }
            AbstractC5157r.m8579d0(C1390k.f4893d, c5155q, m13360c);
            boolean m12354c1 = AbstractC7049p.m12354c1(str);
            C7735n c7735n = C7735n.f31624m;
            if (m12354c1) {
                c5155q.m8506Y(-1075746025);
                C11428g c11428g = AbstractC4002a.f14699g;
                if (c11428g == null) {
                    C11427f c11427f = new C11427f("Filled.Person", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i11 = AbstractC11418H.f48460a;
                    C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
                    C5144k0 m504e = AbstractC0203L.m504e(12.0f, 12.0f);
                    m504e.m8407k(2.21f, 0.0f, 4.0f, -1.79f, 4.0f, -4.0f);
                    m504e.m8415s(-1.79f, -4.0f, -4.0f, -4.0f);
                    m504e.m8415s(-4.0f, 1.79f, -4.0f, 4.0f);
                    m504e.m8415s(1.79f, 4.0f, 4.0f, 4.0f);
                    m504e.m8405i();
                    m504e.m8413q(12.0f, 14.0f);
                    m504e.m8407k(-2.67f, 0.0f, -8.0f, 1.34f, -8.0f, 4.0f);
                    m504e.m8421y(2.0f);
                    m504e.m8410n(16.0f);
                    m504e.m8421y(-2.0f);
                    m504e.m8407k(0.0f, -2.66f, -5.33f, -4.0f, -8.0f, -4.0f);
                    m504e.m8405i();
                    C11427f.m18650a(c11427f, m504e.f20693a, 0, c10525d0);
                    c11428g = c11427f.m18651b();
                    AbstractC4002a.f14699g = c11428g;
                }
                AbstractC4239F0.m7398b(c11428g, null, AbstractC6079e.m10221l(c7735n, 44), c9180u6.f38631l, c5155q, 432, 0);
                c5155q.m8536q(false);
            } else {
                c5155q.m8506Y(-1075645368);
                Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
                c5155q.m8506Y(-1633490746);
                boolean m8520g = ((i9 & 14) == 4) | c5155q.m8520g(context);
                Object m8497O = c5155q.m8497O();
                if (m8520g || m8497O == C5145l.f20694a) {
                    m8497O = AbstractC9778V1.m15960v(context, str, null, null);
                    c5155q.m8525i0(m8497O);
                }
                c5155q.m8536q(false);
                AbstractC7585p.m13184c((C10781h) m8497O, str2, AbstractC6079e.f24408c, null, C1029i.f3680b, c5155q, (i9 & 112) | 1573248, 4024);
                c5155q.m8536q(false);
            }
            c5155q.m8536q(true);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C7877I2(str, str2, interfaceC7738q, i8, 1);
        }
    }

    /* renamed from: q */
    public static final void m11422q(C9181U7 c9181u7, C9038E7 c9038e7, C5155q c5155q, int i8) {
        C9181U7 c9181u72;
        C9038E7 c9038e72;
        AbstractC5444k.m9028h(c9038e7, "route");
        c5155q.m8509a0(902925750);
        int i9 = (c5155q.m8520g(c9181u7) ? 4 : 2) | i8 | (c5155q.m8520g(c9038e7) ? 32 : 16);
        if ((i9 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
            c9181u72 = c9181u7;
            c9038e72 = c9038e7;
        } else {
            C9180U6 c9180u6 = (C9180U6) c5155q.m8530l(AbstractC9778V1.f41423a);
            C9402s0 c9402s0 = (C9402s0) c5155q.m8530l(AbstractC9778V1.f41425c);
            c5155q.m8506Y(5004770);
            int i10 = c9038e7.f37817a;
            boolean m8516e = c5155q.m8516e(i10);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            C5112U c5112u = C5112U.f20651r;
            if (m8516e || m8497O == obj) {
                m8497O = AbstractC5157r.m8564S(null, c5112u);
                c5155q.m8525i0(m8497O);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O;
            boolean m17939u = AbstractC10980c.m17939u(5004770, i10, c5155q, false);
            Object m8497O2 = c5155q.m8497O();
            if (m17939u || m8497O2 == obj) {
                m8497O2 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m8497O2;
            boolean m17939u2 = AbstractC10980c.m17939u(5004770, i10, c5155q, false);
            Object m8497O3 = c5155q.m8497O();
            if (m17939u2 || m8497O3 == obj) {
                m8497O3 = AbstractC5157r.m8562Q(0);
                c5155q.m8525i0(m8497O3);
            }
            C5130d0 c5130d0 = (C5130d0) m8497O3;
            boolean m17939u3 = AbstractC10980c.m17939u(5004770, i10, c5155q, false);
            Object m8497O4 = c5155q.m8497O();
            if (m17939u3 || m8497O4 == obj) {
                m8497O4 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q.m8525i0(m8497O4);
            }
            InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) m8497O4;
            c5155q.m8536q(false);
            Integer valueOf = Integer.valueOf(i10);
            Integer m7229o = AbstractC4069E1.m7229o(c5130d0, c5155q, -1746271574);
            int i11 = i9 & 112;
            boolean m8520g = c5155q.m8520g(interfaceC5122Z2) | c5155q.m8520g(interfaceC5122Z) | (i11 == 32);
            Object m8497O5 = c5155q.m8497O();
            if (m8520g || m8497O5 == obj) {
                m8497O5 = new C9640F6(c9038e7, interfaceC5122Z2, interfaceC5122Z, null);
                c5155q.m8525i0(m8497O5);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8586h(valueOf, m7229o, (InterfaceC5044e) m8497O5, c5155q);
            c5155q.m8506Y(5004770);
            int i12 = i9 & 14;
            boolean z8 = i12 == 4;
            Object m8497O6 = c5155q.m8497O();
            if (z8 || m8497O6 == obj) {
                m8497O6 = new C9897i(15, c9181u7);
                c5155q.m8525i0(m8497O6);
            }
            c5155q.m8536q(false);
            AbstractC3489c.m6447a(false, (InterfaceC5040a) m8497O6, c5155q, 0, 1);
            FillElement fillElement = AbstractC6079e.f24408c;
            WeakHashMap weakHashMap = C0194G0.f664w;
            InterfaceC7738q m493a = AbstractC0200J0.m493a(fillElement, C0222c.m557f(c5155q).f675k);
            C0253r0 m10192c = AbstractC6075a.m10192c(0.0f, 0.0f, 0.0f, 30, 7);
            C0230g m577h = AbstractC0240l.m577h(16);
            c5155q.m8506Y(-1224400529);
            boolean m8520g2 = (i12 == 4) | c5155q.m8520g(interfaceC5122Z) | (i11 == 32) | c5155q.m8520g(c9180u6) | c5155q.m8520g(interfaceC5122Z2) | c5155q.m8520g(c5130d0) | c5155q.m8520g(interfaceC5122Z3) | c5155q.m8520g(c9402s0);
            Object m8497O7 = c5155q.m8497O();
            if (m8520g2 || m8497O7 == obj) {
                Object c9837b5 = new C9837b5(c9181u7, c9038e7, c9180u6, interfaceC5122Z, interfaceC5122Z2, c5130d0, interfaceC5122Z3, c9402s0);
                c9181u72 = c9181u7;
                c9038e72 = c9038e7;
                c5155q.m8525i0(c9837b5);
                m8497O7 = c9837b5;
            } else {
                c9181u72 = c9181u7;
                c9038e72 = c9038e7;
            }
            c5155q.m8536q(false);
            AbstractC12295c.m19526c(m493a, null, m10192c, m577h, null, null, false, (InterfaceC5042c) m8497O7, c5155q, 24960, 234);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3859a1(c9181u72, c9038e72, i8, 23);
        }
    }

    /* renamed from: r */
    public static final void m11423r(InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, C5155q c5155q, int i8) {
        int i9;
        c5155q.m8509a0(-1470520466);
        if ((i8 & 6) == 0) {
            i9 = (c5155q.m8524i(interfaceC5040a) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q.m8524i(interfaceC5040a2) ? 32 : 16;
        }
        int i10 = i9;
        if ((i10 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            c5155q.m8506Y(1849434622);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8497O == obj) {
                m8497O = new C1466s(context, C2889f.f10384b);
                c5155q.m8525i0(m8497O);
            }
            C1466s c1466s = (C1466s) m8497O;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            C5112U c5112u = C5112U.f20651r;
            if (m507h == obj) {
                m507h = AbstractC5157r.m8564S(null, c5112u);
                c5155q.m8525i0(m507h);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m507h;
            Object m507h2 = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h2 == obj) {
                m507h2 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q.m8525i0(m507h2);
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m507h2;
            c5155q.m8536q(false);
            InterfaceC5122Z m8606z = AbstractC5157r.m8606z(c1466s.f5118s, c5155q);
            c5155q.m8506Y(5004770);
            boolean m8524i = c5155q.m8524i(c1466s);
            Object m8497O2 = c5155q.m8497O();
            if (m8524i || m8497O2 == obj) {
                m8497O2 = new C6352C(c1466s, 1);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8576c(c1466s, (InterfaceC5042c) m8497O2, c5155q);
            c5155q.m8506Y(-1746271574);
            boolean m8524i2 = c5155q.m8524i(c1466s);
            Object m8497O3 = c5155q.m8497O();
            if (m8524i2 || m8497O3 == obj) {
                m8497O3 = new C7263h(c1466s, interfaceC5122Z2, interfaceC5122Z, null);
                c5155q.m8525i0(m8497O3);
            }
            c5155q.m8536q(false);
            AbstractC5157r.m8584g((InterfaceC5044e) m8497O3, c5155q, c1466s);
            InterfaceC1459l interfaceC1459l = (InterfaceC1459l) m8606z.getValue();
            C1456i c1456i = interfaceC1459l instanceof C1456i ? (C1456i) interfaceC1459l : null;
            String str = c1456i != null ? c1456i.f5092a : null;
            AbstractC4582z.m7608g(interfaceC5040a, null, false, AbstractC6929b.m12224b(160051936, new C3958u0(str, interfaceC5040a, 5), c5155q), AbstractC6929b.m12224b(566899309, new C3963v0(7, interfaceC5040a), c5155q), null, AbstractC6929b.m12224b(1242059435, new C4801z(str, c1466s, interfaceC5040a2, interfaceC5122Z2, interfaceC5122Z, m8606z), c5155q), c5155q, (i10 & 14) | 1600512, 38);
        }
        C5154p0 m8541v = c5155q.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C3939q1(interfaceC5040a, (Object) interfaceC5040a2, i8, 10);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:124:0x03b5, code lost:
    
        if (r8 == r7) goto L134;
     */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m11424s(EnumC8040a enumC8040a, InterfaceC5042c interfaceC5042c, List list, String str, InterfaceC5042c interfaceC5042c2, boolean z8, C7735n c7735n, C5155q c5155q, int i8) {
        int i9;
        C1386i c1386i;
        C1386i c1386i2;
        C1388j c1388j;
        C1386i c1386i3;
        C7735n c7735n2;
        C5112U c5112u;
        boolean z9;
        boolean z10;
        C7735n c7735n3;
        C5155q c5155q2 = c5155q;
        AbstractC5444k.m9028h(enumC8040a, "audio");
        AbstractC5444k.m9028h(interfaceC5042c, "onAudioChange");
        AbstractC5444k.m9028h(list, "languages");
        AbstractC5444k.m9028h(interfaceC5042c2, "onLanguageChange");
        c5155q2.m8509a0(829763142);
        if ((i8 & 6) == 0) {
            i9 = (c5155q2.m8516e(enumC8040a.ordinal()) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= c5155q2.m8524i(interfaceC5042c) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= c5155q2.m8524i(list) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i9 |= c5155q2.m8520g(str) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i9 |= c5155q2.m8524i(interfaceC5042c2) ? 16384 : 8192;
        }
        if ((196608 & i8) == 0) {
            i9 |= c5155q2.m8522h(z8) ? 131072 : 65536;
        }
        int i10 = i9 | 14155776;
        if ((4793491 & i10) == 4793490 && c5155q2.m8487E()) {
            c5155q2.m8500S();
            c7735n3 = c7735n;
        } else {
            C7735n c7735n4 = C7735n.f31624m;
            InterfaceC7738q m10214e = AbstractC6079e.m10214e(c7735n4, 1.0f);
            float f8 = 8;
            C0181A m591a = AbstractC0266y.m591a(AbstractC0240l.m577h(f8), C7723b.f31611y, c5155q2, 6);
            int i11 = c5155q2.f20740P;
            InterfaceC5142j0 m8533n = c5155q2.m8533n();
            InterfaceC7738q m13360c = AbstractC7739r.m13360c(c5155q2, m10214e);
            InterfaceC1392l.f4899d.getClass();
            C1388j c1388j2 = C1390k.f4891b;
            c5155q2.m8513c0();
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j2);
            } else {
                c5155q2.m8531l0();
            }
            C1386i c1386i4 = C1390k.f4895f;
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m591a);
            C1386i c1386i5 = C1390k.f4894e;
            AbstractC5157r.m8579d0(c1386i5, c5155q2, m8533n);
            C1386i c1386i6 = C1390k.f4896g;
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i11))) {
                AbstractC10303E.m16437A(i11, c5155q2, i11, c1386i6);
            }
            C1386i c1386i7 = C1390k.f4893d;
            AbstractC5157r.m8579d0(c1386i7, c5155q2, m13360c);
            InterfaceC7738q m10182a = AbstractC6070f.m10182a(AbstractC6079e.m10214e(c7735n4, 1.0f));
            c5155q2.m8506Y(-54942744);
            C5112U c5112u2 = C5145l.f20694a;
            c5155q2.m8536q(false);
            InterfaceC7738q mo483j = m10182a.mo483j(c7735n4);
            C0230g m577h = AbstractC0240l.m577h(f8);
            float f9 = f8;
            C7729h c7729h = C7723b.f31608v;
            C0265x0 m589b = AbstractC0261v0.m589b(m577h, c7729h, c5155q2, 6);
            int i12 = c5155q2.f20740P;
            C7735n c7735n5 = c7735n4;
            InterfaceC5142j0 m8533n2 = c5155q2.m8533n();
            InterfaceC7738q m13360c2 = AbstractC7739r.m13360c(c5155q2, mo483j);
            c5155q2.m8513c0();
            int i13 = i10;
            if (c5155q2.f20739O) {
                c5155q2.m8532m(c1388j2);
            } else {
                c5155q2.m8531l0();
            }
            AbstractC5157r.m8579d0(c1386i4, c5155q2, m589b);
            AbstractC5157r.m8579d0(c1386i5, c5155q2, m8533n2);
            if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i12))) {
                AbstractC10303E.m16437A(i12, c5155q2, i12, c1386i6);
            }
            AbstractC5157r.m8579d0(c1386i7, c5155q2, m13360c2);
            c5155q2.m8506Y(-1876130358);
            C3208b c3208b = EnumC8040a.f33827q;
            C1134c m16464r = AbstractC10303E.m16464r(c3208b, c3208b);
            while (m16464r.hasNext()) {
                EnumC8040a enumC8040a2 = (EnumC8040a) m16464r.next();
                C3693q m6858c = AbstractC3692p.m6858c(c5155q2);
                C4417r2 m6863e = m6858c.m6863e(AbstractC4219B0.m7373b(c5155q2));
                boolean z11 = enumC8040a == enumC8040a2;
                C7729h c7729h2 = c7729h;
                float f10 = f9;
                C7735n c7735n6 = c7735n5;
                int i14 = i13;
                InterfaceC7738q m6856a = AbstractC3692p.m6856a(c7735n6, m6858c, AbstractC1523g.m3266b(f9), 0.0f, c5155q2, 6, 4);
                c5155q2.m8506Y(-1633490746);
                boolean m8516e = ((i14 & 112) == 32) | c5155q2.m8516e(enumC8040a2.ordinal());
                Object m8497O = c5155q2.m8497O();
                if (m8516e || m8497O == c5112u2) {
                    m8497O = new C6971Q(interfaceC5042c, 18, enumC8040a2);
                    c5155q2.m8525i0(m8497O);
                }
                c5155q2.m8536q(false);
                c7735n5 = c7735n6;
                AbstractC4365h0.m7478c(z11, (InterfaceC5040a) m8497O, AbstractC6929b.m12224b(697384162, new C3964v1(12, enumC8040a2), c5155q2), m6856a, false, null, null, null, m6863e, null, null, c5155q, 384, 3824);
                i13 = i14;
                c5155q2 = c5155q;
                f9 = f10;
                c7729h = c7729h2;
                c5112u2 = c5112u2;
            }
            C7729h c7729h3 = c7729h;
            C5112U c5112u3 = c5112u2;
            float f11 = f9;
            C7735n c7735n7 = c7735n5;
            int i15 = i13;
            c5155q2.m8536q(false);
            c5155q2.m8536q(true);
            c5155q2.m8506Y(-54913120);
            if (!list.isEmpty() || z8) {
                C0265x0 m589b2 = AbstractC0261v0.m589b(AbstractC0240l.m577h(6), C7723b.f31609w, c5155q2, 54);
                int i16 = c5155q2.f20740P;
                InterfaceC5142j0 m8533n3 = c5155q2.m8533n();
                InterfaceC7738q m13360c3 = AbstractC7739r.m13360c(c5155q2, c7735n7);
                InterfaceC1392l.f4899d.getClass();
                C1388j c1388j3 = C1390k.f4891b;
                c5155q2.m8513c0();
                if (c5155q2.f20739O) {
                    c5155q2.m8532m(c1388j3);
                } else {
                    c5155q2.m8531l0();
                }
                C1386i c1386i8 = C1390k.f4895f;
                AbstractC5157r.m8579d0(c1386i8, c5155q2, m589b2);
                C1386i c1386i9 = C1390k.f4894e;
                AbstractC5157r.m8579d0(c1386i9, c5155q2, m8533n3);
                C1386i c1386i10 = C1390k.f4896g;
                if (c5155q2.f20739O || !AbstractC5444k.m9023c(c5155q2.m8497O(), Integer.valueOf(i16))) {
                    AbstractC10303E.m16437A(i16, c5155q2, i16, c1386i10);
                }
                C1386i c1386i11 = C1390k.f4893d;
                AbstractC5157r.m8579d0(c1386i11, c5155q2, m13360c3);
                c5155q2.m8506Y(-377002426);
                if (z8) {
                    c1386i3 = c1386i8;
                    c1386i2 = c1386i10;
                    c1386i = c1386i11;
                    c1388j = c1388j3;
                    AbstractC4352e2.m7457b((float) 1.5d, 0, 390, 24, ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16768a, 0L, c5155q, AbstractC6079e.m10221l(c7735n7, 12));
                    c5155q2 = c5155q;
                } else {
                    c1386i = c1386i11;
                    c1386i2 = c1386i10;
                    c1388j = c1388j3;
                    c1386i3 = c1386i8;
                }
                c5155q2.m8536q(false);
                AbstractC4237E3.m7395b(z8 ? "Checking servers for languages…" : "Language", null, ((C4370i0) c5155q2.m8530l(AbstractC4380k0.f16860a)).f16786s, 0L, C4871t.f19473t, null, 0L, null, 0L, 0, false, 0, 0, null, ((C4272L3) c5155q2.m8530l(AbstractC4277M3.f16205a)).f16154o, c5155q, 196608, 0, 65498);
                c5155q.m8536q(true);
                InterfaceC7738q m10182a2 = AbstractC6070f.m10182a(AbstractC8970b.m15002C(AbstractC6079e.m10214e(c7735n7, 1.0f), AbstractC8970b.m15009J(c5155q)));
                C0265x0 m589b3 = AbstractC0261v0.m589b(AbstractC0240l.m577h(f11), c7729h3, c5155q, 6);
                int i17 = c5155q.f20740P;
                InterfaceC5142j0 m8533n4 = c5155q.m8533n();
                InterfaceC7738q m13360c4 = AbstractC7739r.m13360c(c5155q, m10182a2);
                c5155q.m8513c0();
                if (c5155q.f20739O) {
                    c5155q.m8532m(c1388j);
                } else {
                    c5155q.m8531l0();
                }
                AbstractC5157r.m8579d0(c1386i3, c5155q, m589b3);
                AbstractC5157r.m8579d0(c1386i9, c5155q, m8533n4);
                if (c5155q.f20739O || !AbstractC5444k.m9023c(c5155q.m8497O(), Integer.valueOf(i17))) {
                    AbstractC10303E.m16437A(i17, c5155q, i17, c1386i2);
                }
                AbstractC5157r.m8579d0(c1386i, c5155q, m13360c4);
                C3693q m6858c2 = AbstractC3692p.m6858c(c5155q);
                C4417r2 m6863e2 = m6858c2.m6863e(AbstractC4219B0.m7373b(c5155q));
                boolean z12 = str == null;
                InterfaceC7738q m6856a2 = AbstractC3692p.m6856a(c7735n7, m6858c2, AbstractC1523g.m3266b(f11), 0.0f, c5155q, 6, 4);
                c7735n2 = c7735n7;
                c5155q.m8506Y(5004770);
                int i18 = 57344 & i15;
                boolean z13 = i18 == 16384;
                Object m8497O2 = c5155q.m8497O();
                if (z13) {
                    c5112u = c5112u3;
                } else {
                    c5112u = c5112u3;
                }
                m8497O2 = new C3974x1(interfaceC5042c2, 25);
                c5155q.m8525i0(m8497O2);
                c5155q.m8536q(false);
                C5112U c5112u4 = c5112u;
                AbstractC4365h0.m7478c(z12, (InterfaceC5040a) m8497O2, AbstractC8260w.f35556a, m6856a2, false, null, null, null, m6863e2, null, null, c5155q, 384, 3824);
                c5155q2 = c5155q;
                c5155q2.m8506Y(755479692);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str2 = (String) it.next();
                    C3693q m6858c3 = AbstractC3692p.m6858c(c5155q2);
                    C4417r2 m6863e3 = m6858c3.m6863e(AbstractC4219B0.m7373b(c5155q2));
                    boolean m9023c = AbstractC5444k.m9023c(str, str2);
                    C7735n c7735n8 = c7735n2;
                    c7735n2 = c7735n8;
                    InterfaceC7738q m6856a3 = AbstractC3692p.m6856a(AbstractC6075a.m10201l(c7735n8, 0.0f, 0.0f, 0, 0.0f, 11), m6858c3, AbstractC1523g.m3266b(f11), 0.0f, c5155q2, 6, 4);
                    c5155q2.m8506Y(-1746271574);
                    boolean m8520g = (i18 == 16384) | ((i15 & 7168) == 2048) | c5155q2.m8520g(str2);
                    Object m8497O3 = c5155q2.m8497O();
                    if (m8520g || m8497O3 == c5112u4) {
                        m8497O3 = new C7854G(interfaceC5042c2, str, str2);
                        c5155q2.m8525i0(m8497O3);
                    }
                    c5155q2.m8536q(false);
                    AbstractC4365h0.m7478c(m9023c, (InterfaceC5040a) m8497O3, AbstractC6929b.m12224b(1536052157, new C3018N(str2, 14), c5155q2), m6856a3, false, null, null, null, m6863e3, null, null, c5155q, 384, 3824);
                    c5155q2 = c5155q;
                }
                z9 = false;
                c5155q2.m8536q(false);
                z10 = true;
                c5155q2.m8536q(true);
            } else {
                c7735n2 = c7735n7;
                z10 = true;
                z9 = false;
            }
            c5155q2.m8536q(z9);
            c5155q2.m8536q(z10);
            c7735n3 = c7735n2;
        }
        C5154p0 m8541v = c5155q2.m8541v();
        if (m8541v != null) {
            m8541v.f20721d = new C7930N5(enumC8040a, interfaceC5042c, list, str, interfaceC5042c2, z8, c7735n3, i8);
        }
    }

    /* renamed from: t */
    public static final void m11425t(InterfaceC5040a interfaceC5040a, C5155q c5155q, int i8) {
        Object c3034c;
        InterfaceC5040a interfaceC5040a2;
        InterfaceC5040a interfaceC5040a3 = interfaceC5040a;
        AbstractC5444k.m9028h(interfaceC5040a3, "onDismiss");
        c5155q.m8509a0(-833649132);
        if ((i8 & 3) == 2 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            Context context = (Context) c5155q.m8530l(AndroidCompositionLocals_androidKt.f24548b);
            Object m8497O = c5155q.m8497O();
            Object obj = C5145l.f20694a;
            if (m8497O == obj) {
                m8497O = AbstractC5147m.m8440k(AbstractC5157r.m8548C(c5155q), c5155q);
            }
            C10207e c10207e = ((C5171y) m8497O).f20858m;
            c5155q.m8506Y(1849434622);
            Object m8497O2 = c5155q.m8497O();
            C5112U c5112u = C5112U.f20651r;
            if (m8497O2 == obj) {
                m8497O2 = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q.m8525i0(m8497O2);
            }
            InterfaceC5122Z interfaceC5122Z = (InterfaceC5122Z) m8497O2;
            Object m507h = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h == obj) {
                m507h = AbstractC5157r.m8564S(Boolean.FALSE, c5112u);
                c5155q.m8525i0(m507h);
            }
            InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) m507h;
            Object m507h2 = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h2 == obj) {
                m507h2 = AbstractC5157r.m8564S(null, c5112u);
                c5155q.m8525i0(m507h2);
            }
            InterfaceC5122Z interfaceC5122Z3 = (InterfaceC5122Z) m507h2;
            Object m507h3 = AbstractC0203L.m507h(1849434622, c5155q, false);
            if (m507h3 == obj) {
                m507h3 = Boolean.valueOf(new Intent("android.intent.action.GET_CONTENT").addCategory("android.intent.category.OPENABLE").setType("image/*").resolveActivity(context.getPackageManager()) != null);
                c5155q.m8525i0(m507h3);
            }
            boolean booleanValue = ((Boolean) m507h3).booleanValue();
            c5155q.m8536q(false);
            C7521b c7521b = new C7521b(0);
            c5155q.m8506Y(-1224400529);
            boolean m8524i = c5155q.m8524i(c10207e) | c5155q.m8524i(context);
            Object m8497O3 = c5155q.m8497O();
            if (m8524i || m8497O3 == obj) {
                interfaceC5040a2 = interfaceC5040a;
                c3034c = new C3034c(c10207e, interfaceC5122Z2, context, interfaceC5040a2, interfaceC5122Z3);
                c5155q.m8525i0(c3034c);
            } else {
                interfaceC5040a2 = interfaceC5040a3;
                c3034c = m8497O3;
            }
            c5155q.m8536q(false);
            C6922j m6382Y = AbstractC3488b.m6382Y(c7521b, (InterfaceC5042c) c3034c, c5155q, 0);
            c5155q.m8506Y(2022105449);
            if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                c5155q.m8506Y(5004770);
                Object m8497O4 = c5155q.m8497O();
                if (m8497O4 == obj) {
                    m8497O4 = new C6946B(7, interfaceC5122Z);
                    c5155q.m8525i0(m8497O4);
                }
                c5155q.m8536q(false);
                m11423r((InterfaceC5040a) m8497O4, interfaceC5040a2, c5155q, 54);
                c5155q.m8536q(false);
                C5154p0 m8541v = c5155q.m8541v();
                if (m8541v != null) {
                    m8541v.f20721d = new C6364O(i8, 4, interfaceC5040a2);
                    return;
                }
                return;
            }
            c5155q.m8536q(false);
            interfaceC5040a3 = interfaceC5040a2;
            AbstractC4582z.m7608g(interfaceC5040a3, null, false, AbstractC6929b.m12224b(1052223366, new C7251d(1, interfaceC5040a2), c5155q), AbstractC6929b.m12224b(-1478327277, new C3963v0(8, interfaceC5040a2), c5155q), null, AbstractC6929b.m12224b(766231121, new C4772H(booleanValue, m6382Y, interfaceC5122Z3, interfaceC5122Z, interfaceC5122Z2), c5155q), c5155q, 1600518, 38);
        }
        C5154p0 m8541v2 = c5155q.m8541v();
        if (m8541v2 != null) {
            m8541v2.f20721d = new C6364O(i8, 5, interfaceC5040a3);
        }
    }

    /* renamed from: u */
    public static final InterfaceC7738q m11426u(InterfaceC7738q interfaceC7738q, float f8) {
        return f8 == 1.0f ? interfaceC7738q : AbstractC6096a.m10267b(interfaceC7738q, 0.0f, 0.0f, f8, 0.0f, 0.0f, null, true, 126971);
    }

    /* renamed from: v */
    public static C5889m m11427v(AbstractC8984m abstractC8984m, String str, C8981j c8981j, int i8) {
        C8364s0 c8364s0 = C8364s0.f35999s;
        Map map = Collections.EMPTY_MAP;
        Uri m9326F = AbstractC5619b.m9326F(str, c8981j.f37610c);
        String mo15074a = abstractC8984m.mo15074a();
        if (mo15074a == null) {
            mo15074a = AbstractC5619b.m9326F(((C8973b) abstractC8984m.f37616n.get(0)).f37563a, c8981j.f37610c).toString();
        }
        String str2 = mo15074a;
        AbstractC3489c.m6428H(m9326F, "The uri must be set.");
        return new C5889m(m9326F, 0L, 1, null, c8364s0, c8981j.f37608a, c8981j.f37609b, str2, i8);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0055, code lost:
    
        if (p129P.AbstractC3488b.m6410u(r9, r1, p195W6.AbstractC5444k.m9023c(r7, r2) ? r0.getWidth() : p412v4.AbstractC11539e.m18816d(r7.f46293a, r8), p195W6.AbstractC5444k.m9023c(r7, r2) ? r0.getHeight() : p412v4.AbstractC11539e.m18816d(r7.f46294b, r8), r8) == 1.0d) goto L24;
     */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap m11429x(Drawable drawable, Bitmap.Config config, C10886h c10886h, EnumC10885g enumC10885g, boolean z8) {
        Bitmap bitmap;
        Bitmap bitmap2;
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap3 = ((BitmapDrawable) drawable).getBitmap();
            if (bitmap3.getConfig() == ((config == null || AbstractC8970b.m15007H(config)) ? Bitmap.Config.ARGB_8888 : config)) {
                if (!z8) {
                    int width = bitmap3.getWidth();
                    int height = bitmap3.getHeight();
                    C10886h c10886h2 = C10886h.f46292c;
                }
                return bitmap3;
            }
        }
        Drawable mutate = drawable.mutate();
        Bitmap.Config[] configArr = AbstractC11539e.f49124a;
        boolean z9 = mutate instanceof BitmapDrawable;
        BitmapDrawable bitmapDrawable = z9 ? (BitmapDrawable) mutate : null;
        int intrinsicWidth = (bitmapDrawable == null || (bitmap2 = bitmapDrawable.getBitmap()) == null) ? mutate.getIntrinsicWidth() : bitmap2.getWidth();
        int i8 = Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
        if (intrinsicWidth <= 0) {
            intrinsicWidth = Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN;
        }
        BitmapDrawable bitmapDrawable2 = z9 ? (BitmapDrawable) mutate : null;
        int intrinsicHeight = (bitmapDrawable2 == null || (bitmap = bitmapDrawable2.getBitmap()) == null) ? mutate.getIntrinsicHeight() : bitmap.getHeight();
        if (intrinsicHeight > 0) {
            i8 = intrinsicHeight;
        }
        C10886h c10886h3 = C10886h.f46292c;
        double m6410u = AbstractC3488b.m6410u(intrinsicWidth, i8, AbstractC5444k.m9023c(c10886h, c10886h3) ? intrinsicWidth : AbstractC11539e.m18816d(c10886h.f46293a, enumC10885g), AbstractC5444k.m9023c(c10886h, c10886h3) ? i8 : AbstractC11539e.m18816d(c10886h.f46294b, enumC10885g), enumC10885g);
        int m9569L = AbstractC5779a.m9569L(intrinsicWidth * m6410u);
        int m9569L2 = AbstractC5779a.m9569L(m6410u * i8);
        if (config == null || AbstractC8970b.m15007H(config)) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap createBitmap = Bitmap.createBitmap(m9569L, m9569L2, config);
        Rect bounds = mutate.getBounds();
        int i9 = bounds.left;
        int i10 = bounds.top;
        int i11 = bounds.right;
        int i12 = bounds.bottom;
        mutate.setBounds(0, 0, m9569L, m9569L2);
        mutate.draw(new Canvas(createBitmap));
        mutate.setBounds(i9, i10, i11, i12);
        return createBitmap;
    }

    /* renamed from: y */
    public static final C7494k m11430y(Context context) {
        return new C1497g(context).m3219e();
    }

    /* renamed from: z */
    public static ExecutorC10553c m11431z(Handler handler) {
        return new ExecutorC10553c(handler, 1);
    }

    /* renamed from: K */
    public abstract C6587E1 mo11432K(AbstractC6611K1 abstractC6611K1);

    /* renamed from: L */
    public abstract C6607J1 mo11433L(AbstractC6611K1 abstractC6611K1);

    /* renamed from: M */
    public abstract void mo11434M(C6607J1 c6607j1, C6607J1 c6607j12);

    /* renamed from: N */
    public abstract void mo11435N(C6607J1 c6607j1, Thread thread);

    /* renamed from: O */
    public abstract boolean mo11436O(AbstractC6611K1 abstractC6611K1, C6587E1 c6587e1, C6587E1 c6587e12);

    /* renamed from: P */
    public abstract boolean mo11437P(AbstractC6611K1 abstractC6611K1, Object obj, Object obj2);

    /* renamed from: Q */
    public abstract boolean mo11438Q(AbstractC6611K1 abstractC6611K1, C6607J1 c6607j1, C6607J1 c6607j12);
}
