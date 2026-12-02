package p012B3;

import androidx.recyclerview.widget.RecyclerView;
import com.anilili.data.model.ProviderData;
import java.io.File;
import java.util.Comparator;
import java.util.Map;
import org.chromium.net.CronetProvider;
import org.chromium.net.UrlRequest;
import p015B6.C0364b;
import p038E3.C0786o;
import p041E6.C0911j;
import p074I4.C1763a;
import p074I4.C1765c;
import p144Q7.C3710f;
import p199X1.AbstractC5617G;
import p304j$.util.concurrent.ConcurrentHashMap;
import p437y4.C12132F1;
import p437y4.C12144J1;
import p437y4.C12243t;
import p437y4.C12263z1;
import p442z0.AbstractC12295c;

/* renamed from: B3.a */
/* loaded from: classes3.dex */
public final class C0331a implements Comparator {

    /* renamed from: m */
    public final /* synthetic */ int f1089m;

    public /* synthetic */ C0331a(int i8) {
        this.f1089m = i8;
    }

    /* renamed from: a */
    public int m841a(CronetProvider cronetProvider) {
        String name = cronetProvider.getName();
        if (CronetProvider.PROVIDER_NAME_APP_PACKAGED.equals(name)) {
            return 1;
        }
        return "Google-Play-Services-Cronet-Provider".equals(name) ? 0 : 3;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f1089m) {
            case 0:
                return ((C0332b) obj2).m843b() - ((C0332b) obj).m843b();
            case 1:
                return AbstractC12295c.m19535l((Long) ((C0911j) obj).f3269n, (Long) ((C0911j) obj2).f3269n);
            case 2:
                return AbstractC12295c.m19535l(Float.valueOf(((C0364b) obj).f1248c.m8386f()), Float.valueOf(((C0364b) obj2).f1248c.m8386f()));
            case 3:
                C0786o c0786o = (C0786o) obj;
                C0786o c0786o2 = (C0786o) obj2;
                RecyclerView recyclerView = c0786o.f2809d;
                if ((recyclerView == null) == (c0786o2.f2809d == null)) {
                    boolean z8 = c0786o.f2806a;
                    if (z8 == c0786o2.f2806a) {
                        int i8 = c0786o2.f2807b - c0786o.f2807b;
                        if (i8 != 0) {
                            return i8;
                        }
                        int i9 = c0786o.f2808c - c0786o2.f2808c;
                        if (i9 != 0) {
                            return i9;
                        }
                        return 0;
                    }
                    if (!z8) {
                        return 1;
                    }
                } else if (recyclerView == null) {
                    return 1;
                }
                return -1;
            case 4:
                return AbstractC12295c.m19535l(Long.valueOf(((C1763a) obj2).f6294d), Long.valueOf(((C1763a) obj).f6294d));
            case 5:
                return AbstractC12295c.m19535l(Long.valueOf(((C1765c) obj2).f6304c), Long.valueOf(((C1765c) obj).f6304c));
            case 6:
                return AbstractC12295c.m19535l((Double) ((Map.Entry) obj2).getValue(), (Double) ((Map.Entry) obj).getValue());
            case 7:
                return AbstractC12295c.m19535l((Long) ((Map.Entry) obj2).getValue(), (Long) ((Map.Entry) obj).getValue());
            case 8:
                return AbstractC12295c.m19535l(Long.valueOf(((File) obj2).lastModified()), Long.valueOf(((File) obj).lastModified()));
            case 9:
                return AbstractC12295c.m19535l(Integer.valueOf(((Number) ((Map.Entry) obj).getKey()).intValue()), Integer.valueOf(((Number) ((Map.Entry) obj2).getKey()).intValue()));
            case 10:
                return AbstractC12295c.m19535l(((C3710f) obj).f13445a, ((C3710f) obj2).f13445a);
            case 11:
                CronetProvider cronetProvider = (CronetProvider) obj;
                CronetProvider cronetProvider2 = (CronetProvider) obj2;
                int m841a = m841a(cronetProvider) - m841a(cronetProvider2);
                if (m841a != 0) {
                    return m841a;
                }
                String version = cronetProvider.getVersion();
                String version2 = cronetProvider2.getVersion();
                if (version != null && version2 != null) {
                    String str = AbstractC5617G.f22445a;
                    String[] split = version.split("\\.", -1);
                    String[] split2 = version2.split("\\.", -1);
                    int min = Math.min(split.length, split2.length);
                    int i10 = 0;
                    while (true) {
                        if (i10 < min) {
                            if (split[i10].equals(split2[i10])) {
                                i10++;
                            } else {
                                try {
                                    r2 = Integer.parseInt(split[i10]) - Integer.parseInt(split2[i10]);
                                } catch (NumberFormatException unused) {
                                }
                            }
                        }
                    }
                }
                return -r2;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                return AbstractC12295c.m19535l((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                int i11 = ((C12243t) obj2).f51737i;
                if (i11 == null) {
                    i11 = 0;
                }
                int i12 = ((C12243t) obj).f51737i;
                if (i12 == null) {
                    i12 = 0;
                }
                return AbstractC12295c.m19535l(i11, i12);
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                int i13 = ((C12243t) obj2).f51733e;
                if (i13 == null) {
                    i13 = 0;
                }
                int i14 = ((C12243t) obj).f51733e;
                if (i14 == null) {
                    i14 = 0;
                }
                return AbstractC12295c.m19535l(i13, i14);
            case AbstractC12295c.f51960e /* 15 */:
                Integer num = ((C12243t) obj2).f51738j;
                Integer valueOf = Integer.valueOf(num != null ? num.intValue() : 0);
                Integer num2 = ((C12243t) obj).f51738j;
                return AbstractC12295c.m19535l(valueOf, Integer.valueOf(num2 != null ? num2.intValue() : 0));
            case 16:
                int i15 = ((C12243t) obj2).f51733e;
                if (i15 == null) {
                    i15 = 0;
                }
                int i16 = ((C12243t) obj).f51733e;
                if (i16 == null) {
                    i16 = 0;
                }
                return AbstractC12295c.m19535l(i15, i16);
            case 17:
                int i17 = ((C12243t) obj2).f51737i;
                if (i17 == null) {
                    i17 = 0;
                }
                int i18 = ((C12243t) obj).f51737i;
                if (i18 == null) {
                    i18 = 0;
                }
                return AbstractC12295c.m19535l(i17, i18);
            case 18:
                Integer num3 = ((C12243t) obj2).f51738j;
                Integer valueOf2 = Integer.valueOf(num3 != null ? num3.intValue() : 0);
                Integer num4 = ((C12243t) obj).f51738j;
                return AbstractC12295c.m19535l(valueOf2, Integer.valueOf(num4 != null ? num4.intValue() : 0));
            case 19:
                return AbstractC12295c.m19535l((Comparable) ((C0911j) obj).f3268m, (Comparable) ((C0911j) obj2).f3268m);
            case 20:
                C12263z1 c12263z1 = C12263z1.f51811a;
                return AbstractC12295c.m19535l(Integer.valueOf(C12263z1.m19481i(((ProviderData) obj).getName())), Integer.valueOf(C12263z1.m19481i(((ProviderData) obj2).getName())));
            case 21:
                C12263z1 c12263z12 = C12263z1.f51811a;
                return AbstractC12295c.m19535l(Integer.valueOf(C12263z1.m19481i(((ProviderData) obj).getName())), Integer.valueOf(C12263z1.m19481i(((ProviderData) obj2).getName())));
            case 22:
                C12263z1 c12263z13 = C12263z1.f51811a;
                return AbstractC12295c.m19535l(Integer.valueOf(C12263z1.m19481i((String) obj)), Integer.valueOf(C12263z1.m19481i((String) obj2)));
            case 23:
                ConcurrentHashMap concurrentHashMap = C12144J1.f51229d;
                C12132F1 c12132f1 = (C12132F1) concurrentHashMap.get((String) obj);
                Long valueOf3 = Long.valueOf(c12132f1 != null ? c12132f1.f51186b : 0L);
                C12132F1 c12132f12 = (C12132F1) concurrentHashMap.get((String) obj2);
                return AbstractC12295c.m19535l(valueOf3, Long.valueOf(c12132f12 != null ? c12132f12.f51186b : 0L));
            default:
                C12144J1 c12144j1 = C12144J1.f51226a;
                return AbstractC12295c.m19535l(Double.valueOf(C12144J1.m19373f((String) obj)), Double.valueOf(C12144J1.m19373f((String) obj2)));
        }
    }
}
