package p005A4;

import com.anilili.data.model.ContentAdvisoryKt;
import com.anilili.data.model.Media;
import com.anilili.data.model.MediaListEntry;
import com.anilili.data.model.MediaListGroup;
import com.anilili.data.model.MediaTag;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Map;
import org.chromium.net.UrlRequest;
import p039E4.C0799B;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.C1150s;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p259d7.AbstractC6904o;
import p266e7.AbstractC7049p;
import p423w7.C11852i;
import p442z0.AbstractC12295c;

/* renamed from: A4.a */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0153a implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f561m;

    public /* synthetic */ C0153a(int i8) {
        this.f561m = i8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        boolean contentAdvisory$lambda$0;
        boolean contentAdvisory$lambda$1;
        String contentAdvisory$lambda$2;
        Object m7903z;
        C0900B c0900b = C0900B.f3255a;
        switch (this.f561m) {
            case 0:
                C11852i c11852i = (C11852i) obj;
                AbstractC5444k.m9028h(c11852i, "$this$Json");
                c11852i.f50154c = true;
                c11852i.f50152a = true;
                c11852i.f50156e = true;
                return c0900b;
            case 1:
                C11852i c11852i2 = (C11852i) obj;
                AbstractC5444k.m9028h(c11852i2, "$this$Json");
                c11852i2.f50154c = true;
                c11852i2.f50152a = true;
                return c0900b;
            case 2:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 3:
                C11852i c11852i3 = (C11852i) obj;
                AbstractC5444k.m9028h(c11852i3, "$this$Json");
                c11852i3.f50154c = true;
                c11852i3.f50152a = true;
                return c0900b;
            case 4:
                MediaListGroup mediaListGroup = (MediaListGroup) obj;
                AbstractC5444k.m9028h(mediaListGroup, "it");
                return mediaListGroup.getEntries();
            case 5:
                MediaListEntry mediaListEntry = (MediaListEntry) obj;
                AbstractC5444k.m9028h(mediaListEntry, "it");
                return Boolean.valueOf(mediaListEntry.getMedia() != null);
            case 6:
                MediaListEntry mediaListEntry2 = (MediaListEntry) obj;
                AbstractC5444k.m9028h(mediaListEntry2, "it");
                Media media = mediaListEntry2.getMedia();
                AbstractC5444k.m9025e(media);
                return Integer.valueOf(media.getId());
            case 7:
                return Double.valueOf(((Double) obj).doubleValue() + 1.0d);
            case 8:
                return Double.valueOf(((Double) obj).doubleValue() + 1.0d);
            case 9:
                C0799B c0799b = (C0799B) obj;
                AbstractC5444k.m9028h(c0799b, "it");
                return String.valueOf(c0799b.f2861a);
            case 10:
                return Double.valueOf(((Double) obj).doubleValue() + 1.0d);
            case 11:
                C11852i c11852i4 = (C11852i) obj;
                AbstractC5444k.m9028h(c11852i4, "$this$Json");
                c11852i4.f50154c = true;
                c11852i4.f50152a = true;
                return c0900b;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C11852i c11852i5 = (C11852i) obj;
                AbstractC5444k.m9028h(c11852i5, "$this$Json");
                c11852i5.f50154c = true;
                return c0900b;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                contentAdvisory$lambda$0 = ContentAdvisoryKt.contentAdvisory$lambda$0((MediaTag) obj);
                return Boolean.valueOf(contentAdvisory$lambda$0);
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                contentAdvisory$lambda$1 = ContentAdvisoryKt.contentAdvisory$lambda$1((MediaTag) obj);
                return Boolean.valueOf(contentAdvisory$lambda$1);
            case AbstractC12295c.f51960e /* 15 */:
                contentAdvisory$lambda$2 = ContentAdvisoryKt.contentAdvisory$lambda$2((MediaTag) obj);
                return contentAdvisory$lambda$2;
            case 16:
                C11852i c11852i6 = (C11852i) obj;
                AbstractC5444k.m9028h(c11852i6, "$this$Json");
                c11852i6.f50159h = "kind";
                c11852i6.f50154c = true;
                c11852i6.f50152a = true;
                return c0900b;
            case 17:
                NetworkInterface networkInterface = (NetworkInterface) obj;
                try {
                    if (networkInterface.isUp() && !networkInterface.isLoopback()) {
                        r3 = true;
                    }
                    m7903z = Boolean.valueOf(r3);
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                Object obj2 = Boolean.FALSE;
                if (m7903z instanceof C0913l) {
                    m7903z = obj2;
                }
                return (Boolean) m7903z;
            case 18:
                NetworkInterface networkInterface2 = (NetworkInterface) obj;
                Enumeration<InetAddress> inetAddresses = networkInterface2.getInetAddresses();
                AbstractC5444k.m9027g(inetAddresses, "getInetAddresses(...)");
                return AbstractC6904o.m12210w0(AbstractC6904o.m12205r0(AbstractC6904o.m12202o0(new C1150s(inetAddresses)), new C0153a(20)), new C0158f(6, networkInterface2));
            case 19:
                AbstractC5444k.m9028h((C0911j) obj, "it");
                return Boolean.valueOf(!AbstractC7049p.m12354c1((CharSequence) r10.f3269n));
            case 20:
                InetAddress inetAddress = (InetAddress) obj;
                if ((inetAddress instanceof Inet4Address) && ((Inet4Address) inetAddress).isSiteLocalAddress()) {
                    r3 = true;
                }
                return Boolean.valueOf(r3);
            case 21:
                String str = (String) obj;
                AbstractC5444k.m9028h(str, "it");
                return str.concat(".x");
            case 22:
                C11852i c11852i7 = (C11852i) obj;
                AbstractC5444k.m9028h(c11852i7, "$this$Json");
                c11852i7.f50154c = true;
                return c0900b;
            case 23:
                Byte b8 = (Byte) obj;
                b8.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b8}, 1));
            case 24:
                Byte b9 = (Byte) obj;
                b9.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b9}, 1));
            case 25:
                C11852i c11852i8 = (C11852i) obj;
                AbstractC5444k.m9028h(c11852i8, "$this$Json");
                c11852i8.f50154c = true;
                c11852i8.f50152a = true;
                return c0900b;
            case 26:
                C11852i c11852i9 = (C11852i) obj;
                AbstractC5444k.m9028h(c11852i9, "$this$Json");
                c11852i9.f50154c = true;
                return c0900b;
            case 27:
                Map.Entry entry = (Map.Entry) obj;
                AbstractC5444k.m9028h(entry, "it");
                return entry.getKey() + "=" + entry.getValue();
            case 28:
                Throwable th2 = (Throwable) obj;
                AbstractC5444k.m9028h(th2, "it");
                return th2.getCause();
            default:
                Throwable th3 = (Throwable) obj;
                AbstractC5444k.m9028h(th3, "it");
                String message = th3.getMessage();
                return message == null ? "" : message;
        }
    }
}
