package p091K4;

import android.os.SystemClock;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p349o.AbstractC10303E;
import p449z7.C12470D;

/* renamed from: K4.t9 */
/* loaded from: classes3.dex */
public final class C2625t9 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ long f9427q;

    /* renamed from: r */
    public final /* synthetic */ String f9428r;

    /* renamed from: s */
    public final /* synthetic */ Map f9429s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2625t9(long j8, String str, Map map, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f9427q = j8;
        this.f9428r = str;
        this.f9429s = map;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2625t9) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2625t9(this.f9427q, this.f9428r, this.f9429s, interfaceC2717d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.IOException] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v6, types: [K4.s9, java.lang.Throwable] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        List<String> list;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        String str = C2639u9.f9462c;
        if (str != null) {
            List m7871M = AbstractC4759u.m7871M(str);
            List list2 = AbstractC2653v9.f9502a;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list2) {
                if (!AbstractC5444k.m9023c((String) obj2, str)) {
                    arrayList.add(obj2);
                }
            }
            list = AbstractC1147p.m2317c1(m7871M, arrayList);
        } else {
            list = AbstractC2653v9.f9502a;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime() + this.f9427q;
        Throwable th = null;
        for (String str2 : list) {
            long elapsedRealtime2 = elapsedRealtime - SystemClock.elapsedRealtime();
            if (elapsedRealtime2 <= 0) {
                break;
            }
            try {
                C12470D c12470d = C2639u9.f9460a;
                String m4881a = C2639u9.m4881a(str2, this.f9428r, this.f9429s, elapsedRealtime2);
                if (!AbstractC5444k.m9023c(C2639u9.f9462c, str2)) {
                    C2639u9.f9462c = str2;
                    C3057n0.f11008a.m5415e("MiruroCatalogApi serving from " + str2);
                }
                return m4881a;
            } catch (C2611s9 e3) {
                e = e3;
                if (e.f9376m < 500) {
                    throw e;
                }
                AbstractC10303E.m16442F(AbstractC0203L.m519t("MiruroCatalogApi ", str2, " failed path=", this.f9428r, ": "), e.getMessage(), C3057n0.f11008a);
                th = e;
            } catch (IOException e8) {
                e = e8;
                AbstractC10303E.m16442F(AbstractC0203L.m519t("MiruroCatalogApi ", str2, " failed path=", this.f9428r, ": "), e.getMessage(), C3057n0.f11008a);
                th = e;
            }
        }
        if (th != null) {
            throw th;
        }
        throw new IOException(AbstractC0203L.m512m(this.f9427q, "Miruro catalog budget of ", "ms spent"));
    }
}
