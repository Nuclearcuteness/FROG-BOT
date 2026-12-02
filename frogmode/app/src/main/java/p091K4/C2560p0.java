package p091K4;

import java.util.Comparator;
import p041E6.C0911j;
import p195W6.AbstractC5444k;
import p442z0.AbstractC12295c;

/* renamed from: K4.p0 */
/* loaded from: classes3.dex */
public final class C2560p0 implements Comparator {

    /* renamed from: m */
    public final /* synthetic */ int f9227m;

    /* renamed from: n */
    public final /* synthetic */ Integer f9228n;

    public /* synthetic */ C2560p0(int i8, Integer num) {
        this.f9227m = i8;
        this.f9228n = num;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0045, code lost:
    
        if (p091K4.AbstractC2017B9.m4173m(r6.f7714b) == null) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0031  */
    @Override // java.util.Comparator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int compare(Object obj, Object obj2) {
        int i8;
        switch (this.f9227m) {
            case 0:
                Integer num = ((C2518m0) ((C0911j) obj).f3268m).f9090d;
                int i9 = 0;
                Integer num2 = this.f9228n;
                Integer valueOf = Integer.valueOf((num2 == null || num == null) ? 0 : Math.abs(num2.intValue() - num.intValue()));
                Integer num3 = ((C2518m0) ((C0911j) obj2).f3268m).f9090d;
                if (num2 != null && num3 != null) {
                    i9 = Math.abs(num2.intValue() - num3.intValue());
                }
                return AbstractC12295c.m19535l(valueOf, Integer.valueOf(i9));
            default:
                C2130Ja c2130Ja = (C2130Ja) obj2;
                int i10 = 0;
                Integer num4 = this.f9228n;
                if (num4 != null) {
                    if (AbstractC5444k.m9023c(AbstractC2017B9.m4173m(c2130Ja.f7714b), num4)) {
                        i8 = 2;
                    } else if (AbstractC2017B9.m4173m(c2130Ja.f7714b) != null) {
                        i8 = 0;
                    }
                    Integer valueOf2 = Integer.valueOf(i8);
                    C2130Ja c2130Ja2 = (C2130Ja) obj;
                    if (num4 != null) {
                        if (!AbstractC5444k.m9023c(AbstractC2017B9.m4173m(c2130Ja2.f7714b), num4)) {
                            break;
                        } else {
                            i10 = 2;
                        }
                        return AbstractC12295c.m19535l(valueOf2, Integer.valueOf(i10));
                    }
                    i10 = 1;
                    return AbstractC12295c.m19535l(valueOf2, Integer.valueOf(i10));
                }
                i8 = 1;
                Integer valueOf22 = Integer.valueOf(i8);
                C2130Ja c2130Ja22 = (C2130Ja) obj;
                if (num4 != null) {
                }
                i10 = 1;
                return AbstractC12295c.m19535l(valueOf22, Integer.valueOf(i10));
        }
    }
}
