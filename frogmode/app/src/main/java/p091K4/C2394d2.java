package p091K4;

import com.anilili.data.model.MediaTag;
import com.anilili.data.model.SubtitleItem;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import org.chromium.net.UrlRequest;
import p041E6.C0911j;
import p050F6.C1127I;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p311j5.AbstractC8939a;
import p442z0.AbstractC12295c;

/* renamed from: K4.d2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2394d2 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f8676m;

    public /* synthetic */ C2394d2(int i8) {
        this.f8676m = i8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        r6 = null;
        Integer num = null;
        switch (this.f8676m) {
            case 0:
                C2408e2 c2408e2 = (C2408e2) obj;
                AbstractC5444k.m9028h(c2408e2, "it");
                return c2408e2.f8720b;
            case 1:
                C7045l c7045l = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l, "it");
                return AbstractC7056w.m12394L0(c7045l.m12319c());
            case 2:
                AbstractC5444k.m9028h((Exception) obj, "it");
                return Boolean.FALSE;
            case 3:
                Exception exc = (Exception) obj;
                AbstractC5444k.m9028h(exc, "it");
                return Boolean.valueOf(exc instanceof C2487jb);
            case 4:
                C7045l c7045l2 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l2, "it");
                return (String) ((C1127I) c7045l2.m12317a()).get(1);
            case 5:
                C7045l c7045l3 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l3, "match");
                C7047n c7047n = AbstractC2017B9.f7277a;
                C7045l m12323b = AbstractC8939a.m14907a("/watch/([^/?#\"']+)").m12323b(AbstractC2017B9.m4164d((String) ((C1127I) c7045l3.m12317a()).get(1), "href"), 0);
                if (m12323b == null || (str = (String) ((C1127I) m12323b.m12317a()).get(1)) == null) {
                    return null;
                }
                String m4174n = AbstractC2017B9.m4174n((String) ((C1127I) c7045l3.m12317a()).get(2));
                if (AbstractC7049p.m12354c1(m4174n)) {
                    m4174n = AbstractC7056w.m12389G0(str, '-', ' ');
                }
                return new C2590r2(str, m4174n);
            case 6:
                C7045l c7045l4 = (C7045l) obj;
                C7047n c7047n2 = AbstractC2017B9.f7277a;
                C7045l m12323b2 = AbstractC8939a.m14907a("/watch/([^/?#]+)").m12323b(AbstractC2017B9.m4164d((String) ((C1127I) c7045l4.m12317a()).get(1), "href"), 0);
                if (m12323b2 == null || (str2 = (String) ((C1127I) m12323b2.m12317a()).get(1)) == null) {
                    return null;
                }
                String m4174n2 = AbstractC2017B9.m4174n((String) ((C1127I) c7045l4.m12317a()).get(2));
                if (AbstractC7049p.m12354c1(m4174n2)) {
                    m4174n2 = AbstractC7056w.m12389G0(str2, '-', ' ');
                }
                return new C2590r2(str2, m4174n2);
            case 7:
                C7045l c7045l5 = (C7045l) obj;
                C7047n c7047n3 = AbstractC2017B9.f7277a;
                C7045l m12323b3 = AbstractC8939a.m14907a("^/series/([^/?#]+)").m12323b(AbstractC2017B9.m4164d((String) ((C1127I) c7045l5.m12317a()).get(1), "href"), 0);
                if (m12323b3 == null || (str3 = (String) ((C1127I) m12323b3.m12317a()).get(1)) == null) {
                    return null;
                }
                EnumC7048o enumC7048o = EnumC7048o.f28389n;
                C7045l m12323b4 = AbstractC8939a.m14909c("<strong[^>]*>([\\s\\S]*?)</strong>").m12323b((CharSequence) ((C1127I) c7045l5.m12317a()).get(2), 0);
                String str5 = m12323b4 != null ? (String) ((C1127I) m12323b4.m12317a()).get(1) : null;
                return new C2590r2(str3, str5 != null ? AbstractC2017B9.m4174n(str5) : AbstractC7056w.m12389G0(str3, '-', ' '));
            case 8:
                return ((C2590r2) obj).f9321a;
            case 9:
                C7045l c7045l6 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l6, "match");
                return (String) ((C1127I) c7045l6.m12317a()).get(1);
            case 10:
                C7045l c7045l7 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l7, "it");
                return (String) ((C1127I) c7045l7.m12317a()).get(1);
            case 11:
                C7045l c7045l8 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l8, "it");
                return new C0911j(((C1127I) c7045l8.m12317a()).get(1), ((C1127I) c7045l8.m12317a()).get(2));
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C7045l c7045l9 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l9, "it");
                return c7045l9.m12319c();
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C7045l c7045l10 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l10, "it");
                return (String) ((C1127I) c7045l10.m12317a()).get(1);
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                AbstractC5444k.m9028h((Map) obj, "it");
                return Boolean.valueOf(!r0.isEmpty());
            case AbstractC12295c.f51960e /* 15 */:
                String str6 = (String) obj;
                AbstractC5444k.m9028h(str6, "it");
                return new MediaTag(str6, (String) null, (String) null, true, (Integer) null, false, false, 118, (AbstractC5439f) null);
            case 16:
                AbstractC5444k.m9028h((List) obj, "it");
                return Boolean.valueOf(!r0.isEmpty());
            case 17:
                C7045l c7045l11 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l11, "it");
                return (String) ((C1127I) c7045l11.m12317a()).get(1);
            case 18:
                C2636u6 c2636u6 = (C2636u6) obj;
                AbstractC5444k.m9028h(c2636u6, "it");
                C7045l m12323b5 = AbstractC2317X6.f8386f.m12323b(AbstractC7049p.m12333E1(c2636u6.f9458a).toString(), 0);
                if (m12323b5 != null && (str4 = (String) ((C1127I) m12323b5.m12317a()).get(1)) != null) {
                    num = AbstractC7056w.m12394L0(str4);
                }
                if (num != null) {
                    return num;
                }
                return Integer.MAX_VALUE;
            case 19:
                C2636u6 c2636u62 = (C2636u6) obj;
                AbstractC5444k.m9028h(c2636u62, "it");
                return c2636u62.f9458a;
            case 20:
                C2636u6 c2636u63 = (C2636u6) obj;
                AbstractC5444k.m9028h(c2636u63, "it");
                return c2636u63.f9459b;
            case 21:
                AbstractC5444k.m9028h((Integer) obj, "it");
                return new ReentrantLock();
            case 22:
                C2182N6 c2182n6 = (C2182N6) obj;
                AbstractC5444k.m9028h(c2182n6, "it");
                return String.valueOf(c2182n6.f7948b);
            case 23:
                C7045l c7045l12 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l12, "match");
                CharSequence charSequence = (CharSequence) ((C1127I) c7045l12.m12317a()).get(1);
                boolean m12354c1 = AbstractC7049p.m12354c1(charSequence);
                CharSequence charSequence2 = charSequence;
                if (m12354c1) {
                    charSequence2 = "und";
                }
                String str7 = (String) charSequence2;
                CharSequence charSequence3 = (CharSequence) ((C1127I) c7045l12.m12317a()).get(2);
                if (AbstractC7049p.m12354c1(charSequence3)) {
                    charSequence3 = str7;
                }
                return new SubtitleItem((String) ((C1127I) c7045l12.m12317a()).get(3), (String) charSequence3, str7, (String) null, (String) null, (Map) null, 56, (AbstractC5439f) null);
            case 24:
                return Boolean.valueOf(!((C2369b5) obj).f8539b.isEmpty());
            case 25:
                return Boolean.valueOf(!((C2496k6) obj).f9021b.isEmpty());
            case 26:
                Throwable th = (Throwable) obj;
                AbstractC5444k.m9028h(th, "it");
                return th.getCause();
            case 27:
                C7045l c7045l13 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l13, "m");
                Integer m12394L0 = AbstractC7056w.m12394L0((String) ((C1127I) c7045l13.m12317a()).get(1));
                if (m12394L0 == null) {
                    return c7045l13.m12319c();
                }
                char[] chars = Character.toChars(m12394L0.intValue());
                AbstractC5444k.m9027g(chars, "toChars(...)");
                return new String(chars);
            case 28:
                C7045l c7045l14 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l14, "m");
                Integer m12393K0 = AbstractC7056w.m12393K0(16, (String) ((C1127I) c7045l14.m12317a()).get(1));
                if (m12393K0 == null) {
                    return c7045l14.m12319c();
                }
                char[] chars2 = Character.toChars(m12393K0.intValue());
                AbstractC5444k.m9027g(chars2, "toChars(...)");
                return new String(chars2);
            default:
                C2157L9 c2157l9 = (C2157L9) obj;
                AbstractC5444k.m9028h(c2157l9, "it");
                return Boolean.valueOf(c2157l9.f7836c);
        }
    }
}
