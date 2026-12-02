package p300i5;

import com.anilili.data.model.SourceVariant;
import com.anilili.data.model.SourcesResult;
import com.anilili.data.model.StreamItem;
import com.anilili.data.model.SubtitleItem;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p125O4.AbstractC3362b3;
import p133P4.C3531v;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p333m0.AbstractC10102f;
import p449z7.C12470D;

/* renamed from: i5.j8 */
/* loaded from: classes3.dex */
public final class C8139j8 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f34675q;

    /* renamed from: r */
    public final /* synthetic */ SourcesResult f34676r;

    /* renamed from: s */
    public final /* synthetic */ StreamItem f34677s;

    /* renamed from: t */
    public final /* synthetic */ C7893J8 f34678t;

    /* renamed from: u */
    public final /* synthetic */ double f34679u;

    /* renamed from: v */
    public final /* synthetic */ String f34680v;

    /* renamed from: w */
    public final /* synthetic */ SourceVariant f34681w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8139j8(SourcesResult sourcesResult, StreamItem streamItem, C7893J8 c7893j8, double d8, String str, SourceVariant sourceVariant, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f34676r = sourcesResult;
        this.f34677s = streamItem;
        this.f34678t = c7893j8;
        this.f34679u = d8;
        this.f34680v = str;
        this.f34681w = sourceVariant;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8139j8) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8139j8(this.f34676r, this.f34677s, this.f34678t, this.f34679u, this.f34680v, this.f34681w, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m13774a;
        C7851F6 c7851f6;
        boolean z8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f34675q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C8160m c8160m = C8160m.f34783c;
            C12470D c12470d = AbstractC10102f.f43270b;
            if (c12470d == null) {
                AbstractC5444k.m9032l("httpClient");
                throw null;
            }
            List<SubtitleItem> subtitles = this.f34676r.getSubtitles();
            String referer = this.f34677s.getReferer();
            this.f34675q = 1;
            m13774a = c8160m.m13774a(c12470d, subtitles, referer, 2500L, this);
            if (m13774a == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            m13774a = obj;
        }
        Set set = (Set) m13774a;
        boolean isEmpty = set.isEmpty();
        C0900B c0900b = C0900B.f3255a;
        if (!isEmpty) {
            C7893J8 c7893j8 = this.f34678t;
            Object value = c7893j8.f32587c.getValue();
            C3531v c3531v = value instanceof C3531v ? (C3531v) value : null;
            if (c3531v != null && (c7851f6 = (C7851F6) c3531v.f12820a) != null) {
                double number = c7851f6.m13462g().getNumber();
                double d8 = this.f34679u;
                if (number == d8) {
                    String str = c7851f6.f32265c;
                    String str2 = this.f34680v;
                    if (AbstractC5444k.m9023c(str, str2)) {
                        SourceVariant sourceVariant = c7851f6.f32267e;
                        SourceVariant sourceVariant2 = this.f34681w;
                        if (sourceVariant == sourceVariant2) {
                            SourcesResult sourcesResult = c7851f6.f32270h;
                            List<SubtitleItem> subtitles2 = sourcesResult.getSubtitles();
                            ArrayList arrayList = new ArrayList();
                            for (Object obj2 : subtitles2) {
                                if (!set.contains(((SubtitleItem) obj2).getUrl())) {
                                    arrayList.add(obj2);
                                }
                            }
                            if (arrayList.size() != sourcesResult.getSubtitles().size()) {
                                C3057n0 c3057n0 = C3057n0.f11008a;
                                String m13486N = C7893J8.m13486N(d8);
                                int size = set.size();
                                int size2 = arrayList.size();
                                StringBuilder m519t = AbstractC0203L.m519t("Watch subtitle tracks dropped provider=", str2, " episode=", m13486N, " missing=");
                                m519t.append(size);
                                m519t.append(" kept=");
                                m519t.append(size2);
                                c3057n0.m5415e(m519t.toString());
                                LinkedHashMap linkedHashMap = c7893j8.f32578U;
                                C7910L5 c7910l5 = (C7910L5) linkedHashMap.get(new C0911j(str2, sourceVariant2));
                                if (c7910l5 != null) {
                                    C0911j c0911j = new C0911j(str2, sourceVariant2);
                                    if (!arrayList.isEmpty()) {
                                        int size3 = arrayList.size();
                                        int i9 = 0;
                                        while (i9 < size3) {
                                            Object obj3 = arrayList.get(i9);
                                            i9++;
                                            if (AbstractC3362b3.m6003g(((SubtitleItem) obj3).getLabel())) {
                                                z8 = true;
                                                break;
                                            }
                                        }
                                    }
                                    z8 = false;
                                    Set set2 = c7910l5.f32786a;
                                    AbstractC5444k.m9028h(set2, "audioLanguages");
                                    Set set3 = c7910l5.f32787b;
                                    AbstractC5444k.m9028h(set3, "subtitleLanguages");
                                    linkedHashMap.put(c0911j, new C7910L5(set2, set3, c7910l5.f32788c, z8, c7910l5.f32790e));
                                }
                                C3531v c3531v2 = new C3531v(C7851F6.m13456b(c7851f6, null, 0, null, SourcesResult.copy$default(sourcesResult, null, arrayList, null, null, 0L, 29, null), null, null, null, 0L, null, 0, null, false, false, false, AbstractC1125G.m2233l0(linkedHashMap), null, 234880895));
                                C9528m0 c9528m0 = c7893j8.f32587c;
                                c9528m0.getClass();
                                c9528m0.m15773k(null, c3531v2);
                            }
                        }
                    }
                }
            }
        }
        return c0900b;
    }
}
