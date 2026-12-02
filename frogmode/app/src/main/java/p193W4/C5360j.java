package p193W4;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p241b7.C6433e;
import p241b7.C6434f;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;

/* renamed from: W4.j */
/* loaded from: classes3.dex */
public final class C5360j extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f21758q;

    /* renamed from: r */
    public /* synthetic */ Object f21759r;

    /* renamed from: s */
    public final /* synthetic */ String f21760s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5360j(String str, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f21760s = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5360j) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5360j c5360j = new C5360j(this.f21760s, interfaceC2717d);
        c5360j.f21759r = obj;
        return c5360j;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f21758q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f21759r;
            String str = this.f21760s;
            if (!str.equals("createdAt") && !str.equals("latestUploadedChapter")) {
                throw new IllegalStateException("Unsupported MangaDex home order");
            }
            String str2 = "https://api.mangadex.org/manga?limit=" + AbstractC3487a.m6301E(12, 1, 100) + "&availableTranslatedLanguage%5B%5D=en&hasAvailableChapters=true&contentRating%5B%5D=safe&contentRating%5B%5D=suggestive&order%5B" + str + "%5D=desc&includes%5B%5D=cover_art";
            C5364k c5364k = C5364k.f21771a;
            JSONArray optJSONArray = new JSONObject(C5364k.m8849h(str2)).optJSONArray("data");
            if (optJSONArray == null) {
                return C1157z.f3959m;
            }
            int i9 = 0;
            C6434f m6345m0 = AbstractC3487a.m6345m0(0, optJSONArray.length());
            ArrayList arrayList = new ArrayList();
            C6433e it = m6345m0.iterator();
            while (it.f25940o) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(it.mo2221a());
                if (optJSONObject != null) {
                    arrayList.add(optJSONObject);
                }
            }
            ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(arrayList, 10));
            int size = arrayList.size();
            while (i9 < size) {
                Object obj2 = arrayList.get(i9);
                i9++;
                arrayList2.add(AbstractC7635F.m13224e(interfaceC7631D, AbstractC7655P.f31476b, null, new C5356i((JSONObject) obj2, null), 2));
            }
            this.f21758q = 1;
            obj = AbstractC7635F.m13225f(arrayList2, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return AbstractC1147p.m2297I0((Iterable) obj);
    }
}
