package p125O4;

import com.anilili.data.model.StreamItem;
import java.io.File;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p190W1.C5214b;
import p442z0.AbstractC12295c;

/* renamed from: O4.c0 */
/* loaded from: classes3.dex */
public final class C3364c0 implements Comparator {

    /* renamed from: m */
    public final /* synthetic */ int f12128m;

    public /* synthetic */ C3364c0(int i8) {
        this.f12128m = i8;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f12128m) {
            case 0:
                return AbstractC12295c.m19535l(Boolean.valueOf(!AbstractC3369d0.m6022e(((StreamItem) obj).getAudio())), Boolean.valueOf(!AbstractC3369d0.m6022e(((StreamItem) obj2).getAudio())));
            case 1:
                return AbstractC12295c.m19535l(Long.valueOf(((C3374e0) obj2).f12182h), Long.valueOf(((C3374e0) obj).f12182h));
            case 2:
                return AbstractC12295c.m19535l(Long.valueOf(((C3395i1) obj2).f12275f), Long.valueOf(((C3395i1) obj).f12275f));
            case 3:
                return AbstractC12295c.m19535l(Long.valueOf(((File) obj2).lastModified()), Long.valueOf(((File) obj).lastModified()));
            case 4:
                return AbstractC12295c.m19535l(Double.valueOf(AbstractC12295c.m19541r(((C3356a2) obj).m5990b().f12234c)), Double.valueOf(AbstractC12295c.m19541r(((C3356a2) obj2).m5990b().f12234c)));
            case 5:
                Iterator it = ((C3366c2) obj2).f12137d.iterator();
                if (!it.hasNext()) {
                    throw new NoSuchElementException();
                }
                Long valueOf = Long.valueOf(((C3356a2) it.next()).m5992d());
                while (it.hasNext()) {
                    Long valueOf2 = Long.valueOf(((C3356a2) it.next()).m5992d());
                    if (valueOf.compareTo(valueOf2) < 0) {
                        valueOf = valueOf2;
                    }
                }
                Iterator it2 = ((C3366c2) obj).f12137d.iterator();
                if (!it2.hasNext()) {
                    throw new NoSuchElementException();
                }
                Long valueOf3 = Long.valueOf(((C3356a2) it2.next()).m5992d());
                while (it2.hasNext()) {
                    Long valueOf4 = Long.valueOf(((C3356a2) it2.next()).m5992d());
                    if (valueOf3.compareTo(valueOf4) < 0) {
                        valueOf3 = valueOf4;
                    }
                }
                return AbstractC12295c.m19535l(valueOf, valueOf3);
            case 6:
                return AbstractC12295c.m19535l(Float.valueOf(((C5214b) obj2).f21005e), Float.valueOf(((C5214b) obj).f21005e));
            case 7:
                return AbstractC12295c.m19535l(Long.valueOf(((C3324S2) obj).f11959a), Long.valueOf(((C3324S2) obj2).f11959a));
            case 8:
                return AbstractC12295c.m19535l(Long.valueOf(((C3324S2) obj).f11959a), Long.valueOf(((C3324S2) obj2).f11959a));
            case 9:
                return AbstractC12295c.m19535l(Long.valueOf(((C3372d3) obj).f12169a), Long.valueOf(((C3372d3) obj2).f12169a));
            case 10:
                return AbstractC12295c.m19535l(Long.valueOf(((C3372d3) obj).f12169a), Long.valueOf(((C3372d3) obj2).f12169a));
            default:
                return AbstractC12295c.m19535l(Long.valueOf(((C3372d3) obj).f12169a), Long.valueOf(((C3372d3) obj2).f12169a));
        }
    }
}
