package p329l5;

import java.util.Iterator;
import java.util.Map;
import p186V6.InterfaceC5040a;
import p277g0.C7373z;
import p320k5.C9071I4;
import p320k5.C9181U7;
import p320k5.C9295g7;

/* renamed from: l5.s7 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9995s7 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f42825m = 0;

    /* renamed from: n */
    public final /* synthetic */ C9181U7 f42826n;

    /* renamed from: o */
    public final /* synthetic */ C9071I4 f42827o;

    public /* synthetic */ C9995s7(C9071I4 c9071i4, C9181U7 c9181u7) {
        this.f42827o = c9071i4;
        this.f42826n = c9181u7;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        int ordinal;
        double d8;
        int size;
        switch (this.f42825m) {
            case 0:
                Iterator it = this.f42827o.f37998f.f30205n.iterator();
                double d9 = 0.0d;
                while (((C7373z) it).hasNext()) {
                    Map.Entry entry = (Map.Entry) ((C7373z) it).next();
                    int intValue = ((Number) entry.getKey()).intValue();
                    C9295g7 c9295g7 = (C9295g7) entry.getValue();
                    C9181U7 c9181u7 = this.f42826n;
                    if (c9181u7.f38640b.m15345m(intValue) == null || (ordinal = c9181u7.f38639a.ordinal()) == 1) {
                        d8 = 0.0d;
                    } else {
                        d8 = ((ordinal == 2 || ordinal == 3) ? c9295g7.f39193b : (c9295g7.f39192a - 1) + c9295g7.f39193b) * r6.f38358i;
                    }
                    d9 += d8;
                }
                return Double.valueOf(d9);
            default:
                int ordinal2 = this.f42826n.f38639a.ordinal();
                C9071I4 c9071i4 = this.f42827o;
                switch (ordinal2) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        size = c9071i4.f37998f.size();
                        break;
                    default:
                        Iterator it2 = c9071i4.f37998f.f30207p.iterator();
                        size = 0;
                        while (((C7373z) it2).hasNext()) {
                            C9295g7 c9295g72 = (C9295g7) ((C7373z) it2).next();
                            int i8 = 1;
                            int i9 = c9295g72.f39192a - 1;
                            if (c9295g72.f39193b < 0.95f) {
                                i8 = 0;
                            }
                            size += i9 + i8;
                        }
                        break;
                }
                return Integer.valueOf(size);
        }
    }

    public /* synthetic */ C9995s7(C9181U7 c9181u7, C9071I4 c9071i4) {
        this.f42826n = c9181u7;
        this.f42827o = c9071i4;
    }
}
