package p300i5;

import com.anilili.data.model.SubtitleItem;
import java.util.Map;
import p041E6.C0900B;
import p041E6.C0913l;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p125O4.AbstractC3265D2;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;

/* renamed from: i5.Q5 */
/* loaded from: classes3.dex */
public final class C7957Q5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public /* synthetic */ Object f33240q;

    /* renamed from: r */
    public final /* synthetic */ SubtitleItem f33241r;

    /* renamed from: s */
    public final /* synthetic */ String f33242s;

    /* renamed from: t */
    public final /* synthetic */ C12470D f33243t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7957Q5(SubtitleItem subtitleItem, String str, C12470D c12470d, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f33241r = subtitleItem;
        this.f33242s = str;
        this.f33243t = c12470d;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7957Q5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C7957Q5 c7957q5 = new C7957Q5(this.f33241r, this.f33242s, this.f33243t, interfaceC2717d);
        c7957q5.f33240q = obj;
        return c7957q5;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        SubtitleItem subtitleItem = this.f33241r;
        String referer = subtitleItem.getReferer();
        if (referer == null) {
            referer = this.f33242s;
        }
        Map m5781L = AbstractC3265D2.m5781L(referer, "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/137.0.0.0 Mobile Safari/537.36", subtitleItem.getHeaders(), 8);
        C12472F c12472f = new C12472F();
        c12472f.m19719i(subtitleItem.getUrl());
        c12472f.m19717g("HEAD", null);
        c12472f.m19715e("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/137.0.0.0 Mobile Safari/537.36");
        for (Map.Entry entry : m5781L.entrySet()) {
            c12472f.m19715e((String) entry.getKey(), (String) entry.getValue());
        }
        try {
            C12476J m2010f = this.f33243t.m19710b(c12472f.m19712b()).m2010f();
            try {
                int i8 = m2010f.f52603p;
                m2010f.close();
                m7903z = new Integer(i8);
            } finally {
            }
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        Integer num = (Integer) m7903z;
        String url = subtitleItem.getUrl();
        if (num == null) {
            return null;
        }
        int intValue = num.intValue();
        if (intValue == 404 || intValue == 410) {
            return url;
        }
        return null;
    }
}
