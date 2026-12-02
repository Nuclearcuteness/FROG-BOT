package p193W4;

import com.anilili.data.model.Media;
import java.util.Map;
import p041E6.C0900B;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;

/* renamed from: W4.j1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5362j1 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f21763m;

    /* renamed from: n */
    public final /* synthetic */ Map f21764n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5042c f21765o;

    public /* synthetic */ C5362j1(Map map, InterfaceC5042c interfaceC5042c, int i8) {
        this.f21763m = i8;
        this.f21764n = map;
        this.f21765o = interfaceC5042c;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f21763m) {
            case 0:
                Integer num = (Integer) obj;
                num.intValue();
                C5379n2 c5379n2 = (C5379n2) this.f21764n.get(num);
                if (c5379n2 != null) {
                    this.f21765o.mo350c(c5379n2);
                }
                break;
            case 1:
                Integer num2 = (Integer) obj;
                num2.intValue();
                C5379n2 c5379n22 = (C5379n2) this.f21764n.get(num2);
                if (c5379n22 != null) {
                    this.f21765o.mo350c(c5379n22);
                }
                break;
            default:
                Media media = (Media) obj;
                AbstractC5444k.m9028h(media, "media");
                C5379n2 c5379n23 = (C5379n2) this.f21764n.get(Integer.valueOf(media.getId()));
                if (c5379n23 != null) {
                    this.f21765o.mo350c(c5379n23);
                }
                break;
        }
        return C0900B.f3255a;
    }
}
