package p329l5;

import com.anilili.data.model.EpisodesResult;
import com.anilili.data.model.ProviderData;
import java.util.Collection;
import java.util.List;
import p008B.AbstractC0203L;
import p012B3.C0331a;
import p017C.InterfaceC0425y;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p186V6.InterfaceC5042c;
import p188W.InterfaceC5122Z;
import p193W4.C5398s1;
import p195W6.AbstractC5444k;
import p261e0.C6928a;
import p304j$.time.format.DateTimeFormatter;
import p304j$.util.concurrent.ConcurrentHashMap;
import p320k5.C9180U6;
import p320k5.C9181U7;
import p320k5.C9193W1;

/* renamed from: l5.n7 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9950n7 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f42554m;

    /* renamed from: n */
    public final /* synthetic */ Object f42555n;

    /* renamed from: o */
    public final /* synthetic */ Object f42556o;

    public /* synthetic */ C9950n7(Object obj, int i8, Object obj2) {
        this.f42554m = i8;
        this.f42555n = obj;
        this.f42556o = obj2;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        Object obj2 = this.f42556o;
        Object obj3 = this.f42555n;
        switch (this.f42554m) {
            case 0:
                InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyRow");
                List list = (List) obj3;
                interfaceC0425y.mo988c(list.size(), new C9631E6(new C9894h5(23), 3, list), new C9647G4(16, list), new C6928a(new C5398s1(list, (C9180U6) obj2, 6), true, -632812321));
                break;
            case 1:
                InterfaceC0425y interfaceC0425y2 = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y2, "$this$LazyRow");
                AbstractC0203L.m501b(interfaceC0425y2, "all", AbstractC9882g2.f42110a, 2);
                List list2 = ((C9193W1) obj3).f38718C;
                interfaceC0425y2.mo988c(list2.size(), new C9631E6(new C9894h5(27), 7, list2), new C9647G4(18, list2), new C6928a(new C9812Z(list2, (C9181U7) obj2, 11), true, -632812321));
                break;
            case 2:
                String str = (String) obj;
                AbstractC5444k.m9028h(str, "term");
                DateTimeFormatter dateTimeFormatter = AbstractC9802X7.f41586a;
                ((InterfaceC5122Z) obj2).setValue(str);
                ((C9181U7) obj3).m15326w(str);
                break;
            default:
                ProviderData providerData = (ProviderData) obj;
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) obj3;
                concurrentHashMap.put(providerData.getName(), providerData);
                Collection values = concurrentHashMap.values();
                AbstractC5444k.m9027g(values, "<get-values>(...)");
                ((InterfaceC5042c) obj2).mo350c(new EpisodesResult(AbstractC1147p.m2324j1(values, new C0331a(20)), null, 2, null));
                break;
        }
        return c0900b;
    }
}
