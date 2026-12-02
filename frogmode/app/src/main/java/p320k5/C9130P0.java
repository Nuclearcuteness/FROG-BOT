package p320k5;

import android.content.Context;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.C1146o;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p259d7.AbstractC6904o;
import p259d7.C6897h;
import p259d7.C6898i;
import p266e7.AbstractC7034a;
import p293h7.InterfaceC7631D;
import p300i5.C8077d6;

/* renamed from: k5.P0 */
/* loaded from: classes3.dex */
public final class C9130P0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ String f38345q;

    /* renamed from: r */
    public final /* synthetic */ Context f38346r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9130P0(InterfaceC2717d interfaceC2717d, Context context, String str) {
        super(2, interfaceC2717d);
        this.f38345q = str;
        this.f38346r = context;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9130P0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9130P0(interfaceC2717d, this.f38346r, this.f38345q);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        Charset charset = AbstractC7034a.f28352a;
        String str = this.f38345q;
        byte[] bytes = str.getBytes(charset);
        AbstractC5444k.m9027g(bytes, "getBytes(...)");
        int i8 = messageDigest.digest(bytes)[0] & 63;
        Map map = (Map) C9156S0.f38492e.m17402b(new Integer(i8));
        if (map == null) {
            InputStream open = this.f38346r.getAssets().open(String.format(Locale.ROOT, "artist-accounts/%02x.tsv", Arrays.copyOf(new Object[]{new Integer(i8)}, 1)));
            AbstractC5444k.m9027g(open, "open(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(open, charset), 8192);
            try {
                C6898i m12211x0 = AbstractC6904o.m12211x0(AbstractC6904o.m12203p0(new C1146o(1, bufferedReader)), new C8077d6(26));
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C6897h c6897h = new C6897h(m12211x0);
                while (c6897h.hasNext()) {
                    C0911j c0911j = (C0911j) c6897h.next();
                    linkedHashMap.put(c0911j.f3268m, c0911j.f3269n);
                }
                map = AbstractC1125G.m2228g0(linkedHashMap);
                bufferedReader.close();
                C9156S0.f38492e.m17403c(new Integer(i8), map);
            } finally {
            }
        }
        C9156S0 c9156s0 = C9156S0.f38488a;
        List list = (List) map.get(str);
        if (list == null) {
            list = C1157z.f3959m;
        }
        return C9156S0.m15289b(list);
    }
}
