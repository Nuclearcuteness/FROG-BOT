package p159S4;

import com.anilili.data.model.Media;
import com.anilili.data.model.MediaListEntry;
import java.util.List;
import java.util.Set;
import p015B6.C0377o;
import p039E4.C0799B;
import p041E6.C0900B;
import p167T4.AbstractC4582z;
import p184V4.AbstractC4912E0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p228a5.AbstractC5988i;
import p241b7.AbstractC6437i;
import p244c1.AbstractC6463r;
import p264e5.AbstractC7027x0;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC7985T7;
import p300i5.C7851F6;
import p320k5.C9132P2;
import p320k5.C9181U7;
import p320k5.C9295g7;
import p320k5.C9426u6;
import p329l5.AbstractC9802X7;
import p408v0.C11428g;
import p446z4.EnumC12436d;

/* renamed from: S4.w1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4198w1 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f15729m;

    /* renamed from: n */
    public final /* synthetic */ Object f15730n;

    /* renamed from: o */
    public final /* synthetic */ int f15731o;

    /* renamed from: p */
    public final /* synthetic */ Object f15732p;

    /* renamed from: q */
    public final /* synthetic */ Object f15733q;

    /* renamed from: r */
    public final /* synthetic */ Object f15734r;

    public /* synthetic */ C4198w1(InterfaceC5042c interfaceC5042c, String str, InterfaceC7738q interfaceC7738q, C0377o c0377o, int i8) {
        this.f15729m = 2;
        this.f15733q = interfaceC5042c;
        this.f15730n = str;
        this.f15734r = interfaceC7738q;
        this.f15732p = c0377o;
        this.f15731o = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f15729m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(this.f15731o | 1);
                Media media = (Media) this.f15732p;
                InterfaceC5042c interfaceC5042c = (InterfaceC5042c) this.f15733q;
                InterfaceC7738q interfaceC7738q = (InterfaceC7738q) this.f15734r;
                AbstractC4107R1.m7286o(media, (String) this.f15730n, interfaceC5042c, interfaceC7738q, (C5155q) obj, m8587h0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(this.f15731o | 1);
                String str = (String) this.f15733q;
                C7735n c7735n = (C7735n) this.f15734r;
                AbstractC4582z.m7613l((String) this.f15730n, (String) this.f15732p, str, c7735n, (C5155q) obj, m8587h02);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int m8587h03 = AbstractC5157r.m8587h0(this.f15731o | 1);
                InterfaceC7738q interfaceC7738q2 = (InterfaceC7738q) this.f15734r;
                C0377o c0377o = (C0377o) this.f15732p;
                AbstractC4912E0.m8166c((InterfaceC5042c) this.f15733q, (String) this.f15730n, interfaceC7738q2, c0377o, (C5155q) obj, m8587h03);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int m8587h04 = AbstractC5157r.m8587h0(this.f15731o | 1);
                C0799B c0799b = (C0799B) this.f15732p;
                InterfaceC5042c interfaceC5042c2 = (InterfaceC5042c) this.f15733q;
                InterfaceC7738q interfaceC7738q3 = (InterfaceC7738q) this.f15734r;
                AbstractC5988i.m9866j(c0799b, (MediaListEntry) this.f15730n, interfaceC5042c2, interfaceC7738q3, (C5155q) obj, m8587h04);
                break;
            case 4:
                ((Integer) obj2).intValue();
                AbstractC5988i.m9858b((EnumC12436d) this.f15732p, (InterfaceC5040a) this.f15730n, (InterfaceC5040a) this.f15733q, (InterfaceC5040a) this.f15734r, (C5155q) obj, AbstractC5157r.m8587h0(this.f15731o | 1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                int m8587h05 = AbstractC5157r.m8587h0(this.f15731o | 1);
                C11428g c11428g = (C11428g) this.f15732p;
                InterfaceC5040a interfaceC5040a = (InterfaceC5040a) this.f15733q;
                InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) this.f15734r;
                AbstractC7027x0.m12303n((String) this.f15730n, c11428g, interfaceC5040a, interfaceC5040a2, (C5155q) obj, m8587h05);
                break;
            case 6:
                ((Integer) obj2).intValue();
                AbstractC7985T7.m13656j((C7851F6) this.f15732p, (List) this.f15730n, (Set) this.f15734r, (InterfaceC5042c) this.f15733q, (C5155q) obj, AbstractC5157r.m8587h0(this.f15731o | 1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                int m8587h06 = AbstractC5157r.m8587h0(1);
                C9181U7 c9181u7 = (C9181U7) this.f15732p;
                String str2 = (String) this.f15734r;
                AbstractC6437i.m11029e(c9181u7, (String) this.f15730n, (String) this.f15733q, str2, (C5155q) obj, m8587h06, this.f15731o);
                break;
            case 8:
                ((Integer) obj2).getClass();
                int m8587h07 = AbstractC5157r.m8587h0(1);
                C9132P2 c9132p2 = (C9132P2) this.f15732p;
                C9426u6 c9426u6 = (C9426u6) this.f15730n;
                List list = (List) this.f15734r;
                InterfaceC5042c interfaceC5042c3 = (InterfaceC5042c) this.f15733q;
                AbstractC6463r.m11183c(c9132p2, this.f15731o, c9426u6, list, interfaceC5042c3, (C5155q) obj, m8587h07);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h08 = AbstractC5157r.m8587h0(this.f15731o | 1);
                C9295g7 c9295g7 = (C9295g7) this.f15733q;
                InterfaceC7738q interfaceC7738q4 = (InterfaceC7738q) this.f15734r;
                AbstractC9802X7.m15997j((C9181U7) this.f15732p, (C9132P2) this.f15730n, c9295g7, interfaceC7738q4, (C5155q) obj, m8587h08);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C4198w1(C7851F6 c7851f6, List list, Set set, InterfaceC5042c interfaceC5042c, int i8) {
        this.f15729m = 6;
        this.f15732p = c7851f6;
        this.f15730n = list;
        this.f15734r = set;
        this.f15733q = interfaceC5042c;
        this.f15731o = i8;
    }

    public /* synthetic */ C4198w1(Object obj, Object obj2, Object obj3, Object obj4, int i8, int i9) {
        this.f15729m = i9;
        this.f15732p = obj;
        this.f15730n = obj2;
        this.f15733q = obj3;
        this.f15734r = obj4;
        this.f15731o = i8;
    }

    public /* synthetic */ C4198w1(String str, Object obj, Object obj2, Object obj3, int i8, int i9) {
        this.f15729m = i9;
        this.f15730n = str;
        this.f15732p = obj;
        this.f15733q = obj2;
        this.f15734r = obj3;
        this.f15731o = i8;
    }

    public /* synthetic */ C4198w1(C9132P2 c9132p2, int i8, C9426u6 c9426u6, List list, InterfaceC5042c interfaceC5042c, int i9) {
        this.f15729m = 8;
        this.f15732p = c9132p2;
        this.f15731o = i8;
        this.f15730n = c9426u6;
        this.f15734r = list;
        this.f15733q = interfaceC5042c;
    }

    public /* synthetic */ C4198w1(C9181U7 c9181u7, String str, String str2, String str3, int i8, int i9) {
        this.f15729m = 7;
        this.f15732p = c9181u7;
        this.f15730n = str;
        this.f15733q = str2;
        this.f15734r = str3;
        this.f15731o = i9;
    }
}
