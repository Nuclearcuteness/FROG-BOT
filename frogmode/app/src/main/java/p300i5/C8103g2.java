package p300i5;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.chromium.net.UrlRequest;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p100L4.C2880c2;
import p100L4.EnumC2956z;
import p109M4.C3057n0;
import p121O0.AbstractC3234v;
import p121O0.C3223k;
import p125O4.AbstractC3305N2;
import p125O4.C3285I2;
import p125O4.C3289J2;
import p125O4.C3301M2;
import p125O4.C3429p0;
import p129P.AbstractC3487a;
import p172U1.C4720w0;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p188W.C5089I;
import p195W6.AbstractC5444k;
import p241b7.C6433e;
import p241b7.C6434f;
import p259d7.AbstractC6904o;
import p273f5.C7200F0;
import p293h7.AbstractC7635F;
import p322k7.C9528m0;
import p342n0.C10243b;
import p342n0.C10257p;
import p342n0.InterfaceC10251j;
import p349o.AbstractC10303E;
import p442z0.AbstractC12295c;

/* renamed from: i5.g2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C8103g2 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f34301m;

    public /* synthetic */ C8103g2(int i8) {
        this.f34301m = i8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        int i8 = 4;
        C0900B c0900b = C0900B.f3255a;
        switch (this.f34301m) {
            case 0:
                return C10257p.f43721c;
            case 1:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 2:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 3:
                InterfaceC10251j interfaceC10251j = (InterfaceC10251j) obj;
                AbstractC5444k.m9028h(interfaceC10251j, "$this$focusProperties");
                interfaceC10251j.mo3059h(new C8103g2(i8));
                return c0900b;
            case 4:
                C10243b c10243b = (C10243b) obj;
                return ((c10243b != null && c10243b.f43688a == 3) || (c10243b != null && c10243b.f43688a == 4)) ? C10257p.f43721c : C10257p.f43720b;
            case 5:
                InterfaceC10251j interfaceC10251j2 = (InterfaceC10251j) obj;
                AbstractC5444k.m9028h(interfaceC10251j2, "$this$focusProperties");
                interfaceC10251j2.mo3059h(new C8103g2(6));
                return c0900b;
            case 6:
                return C10257p.f43721c;
            case 7:
                C3223k c3223k = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k, "$this$semantics");
                AbstractC3234v.m5635f(c3223k, "Live");
                return c0900b;
            case 8:
                C3223k c3223k2 = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k2, "$this$semantics");
                AbstractC3234v.m5635f(c3223k2, "Volume");
                return c0900b;
            case 9:
                C3223k c3223k3 = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k3, "$this$semantics");
                AbstractC3234v.m5635f(c3223k3, "Unlock screen");
                return c0900b;
            case 10:
                C3223k c3223k4 = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k4, "$this$semantics");
                AbstractC3234v.m5635f(c3223k4, "Seek");
                return c0900b;
            case 11:
                ((Long) obj).getClass();
                float f8 = AbstractC7937O3.f33126a;
                return c0900b;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                EnumC2956z enumC2956z = (EnumC2956z) obj;
                AbstractC5444k.m9028h(enumC2956z, "it");
                return enumC2956z.f10685n;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                ((Boolean) obj).getClass();
                float f9 = AbstractC7937O3.f33126a;
                return c0900b;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                AbstractC5444k.m9028h((C7992U5) obj, "it");
                return c0900b;
            case AbstractC12295c.f51960e /* 15 */:
                AbstractC5444k.m9028h((EnumC2956z) obj, "it");
                return c0900b;
            case 16:
                InterfaceC10251j interfaceC10251j3 = (InterfaceC10251j) obj;
                AbstractC5444k.m9028h(interfaceC10251j3, "$this$focusProperties");
                interfaceC10251j3.mo3059h(new C8103g2(17));
                return c0900b;
            case 17:
                return C10257p.f43721c;
            case 18:
                C3223k c3223k5 = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k5, "$this$semantics");
                AbstractC3234v.m5635f(c3223k5, "Video quality");
                return c0900b;
            case 19:
                C3223k c3223k6 = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k6, "$this$semantics");
                AbstractC3234v.m5635f(c3223k6, "Playback speed");
                return c0900b;
            case 20:
                C3223k c3223k7 = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k7, "$this$semantics");
                AbstractC3234v.m5636g(c3223k7);
                return c0900b;
            case 21:
                int intValue = ((Integer) obj).intValue();
                if (intValue == 0) {
                    AbstractC3305N2.m5860a();
                } else {
                    List list = AbstractC3305N2.f11882a;
                    if (intValue <= 0) {
                        throw new IllegalArgumentException("Sleep timer needs a positive duration");
                    }
                    long elapsedRealtime = (intValue * 60000) + SystemClock.elapsedRealtime();
                    AbstractC10303E.m16439C("SleepTimer start minutes=", intValue, C3057n0.f11008a);
                    C9528m0 c9528m0 = AbstractC3305N2.f11885d;
                    C3285I2 c3285i2 = new C3285I2(intValue, elapsedRealtime);
                    c9528m0.getClass();
                    c9528m0.m15773k(null, c3285i2);
                    AbstractC3305N2.m5864e();
                    AbstractC3305N2.f11884c = AbstractC7635F.m13243x(AbstractC3305N2.f11883b, null, null, new C3301M2(elapsedRealtime, null), 3);
                }
                return c0900b;
            case 22:
                if (((Boolean) obj).booleanValue()) {
                    List list2 = AbstractC3305N2.f11882a;
                    C3057n0.f11008a.m5415e("SleepTimer end-of-episode");
                    AbstractC3305N2.m5864e();
                    C9528m0 c9528m02 = AbstractC3305N2.f11885d;
                    C3289J2 c3289j2 = C3289J2.f11838a;
                    c9528m02.getClass();
                    c9528m02.m15773k(null, c3289j2);
                } else {
                    AbstractC3305N2.m5860a();
                }
                return c0900b;
            case 23:
                C4720w0 c4720w0 = (C4720w0) obj;
                int i9 = c4720w0.f18698b.f18451c;
                String m16467u = i9 != 1 ? i9 != 2 ? i9 != 3 ? AbstractC10303E.m16467u(i9, "type") : "text" : "video" : "audio";
                C6434f m6345m0 = AbstractC3487a.m6345m0(0, c4720w0.f18697a);
                ArrayList arrayList = new ArrayList();
                C6433e it = m6345m0.iterator();
                while (it.f25940o) {
                    Object next = it.next();
                    if (c4720w0.m7821d(((Number) next).intValue(), false)) {
                        arrayList.add(next);
                    }
                }
                return AbstractC5147m.m8428G(m16467u, "=", AbstractC1147p.m2306R0(arrayList, ",", null, null, 12, "…", new C3429p0(c4720w0, 2), 6));
            case 24:
                C4720w0 c4720w02 = (C4720w0) obj;
                return Boolean.valueOf(c4720w02.f18698b.f18451c == 2 && c4720w02.m7820c());
            case 25:
                C4720w0 c4720w03 = (C4720w0) obj;
                return AbstractC6904o.m12210w0(AbstractC6904o.m12205r0(AbstractC1147p.m2292D0(AbstractC3487a.m6345m0(0, c4720w03.f18697a)), new C7200F0(1, c4720w03, C4720w0.class, "isTrackSupported", "isTrackSupported(I)Z", 0, 13)), new C3429p0(c4720w03, 1));
            case 26:
                AbstractC5444k.m9028h((C7837E2) obj, "it");
                return c0900b;
            case 27:
                EnumC2956z enumC2956z2 = (EnumC2956z) obj;
                AbstractC5444k.m9028h(enumC2956z2, "scale");
                C2880c2 c2880c2 = C2880c2.f10210a;
                C2880c2.m5188s0(enumC2956z2);
                return c0900b;
            case 28:
                AbstractC5444k.m9028h((C5089I) obj, "$this$DisposableEffect");
                return new C8130j(5);
            default:
                String str = (String) obj;
                AbstractC5444k.m9028h(str, "word");
                if (str.length() <= 0) {
                    return str;
                }
                StringBuilder sb = new StringBuilder();
                char charAt = str.charAt(0);
                Locale locale = Locale.US;
                AbstractC5444k.m9027g(locale, "US");
                sb.append((Object) AbstractC3487a.m6333g0(charAt, locale));
                String substring = str.substring(1);
                AbstractC5444k.m9027g(substring, "substring(...)");
                sb.append(substring);
                return sb.toString();
        }
    }
}
