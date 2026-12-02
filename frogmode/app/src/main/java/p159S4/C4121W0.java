package p159S4;

import android.content.Context;
import com.anilili.data.model.Category;
import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.Media;
import java.util.List;
import java.util.Set;
import p026D.C0507o;
import p041E6.C0900B;
import p050F6.AbstractC1130L;
import p184V4.C5000n1;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p228a5.C5963W;
import p239b5.C6382d0;
import p261e0.C6928a;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p342n0.C10257p;

/* renamed from: S4.W0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4121W0 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f15211m = 0;

    /* renamed from: n */
    public final /* synthetic */ int f15212n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5042c f15213o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f15214p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f15215q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5122Z f15216r;

    /* renamed from: s */
    public final /* synthetic */ Object f15217s;

    /* renamed from: t */
    public final /* synthetic */ Object f15218t;

    /* renamed from: u */
    public final /* synthetic */ Object f15219u;

    /* renamed from: v */
    public final /* synthetic */ Object f15220v;

    /* renamed from: w */
    public final /* synthetic */ Object f15221w;

    /* renamed from: x */
    public final /* synthetic */ Object f15222x;

    public /* synthetic */ C4121W0(InterfaceC5042c interfaceC5042c, InterfaceC7631D interfaceC7631D, InterfaceC5122Z interfaceC5122Z, Context context, int i8, Media media, Category category, InterfaceC5044e interfaceC5044e, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4) {
        this.f15213o = interfaceC5042c;
        this.f15217s = interfaceC7631D;
        this.f15214p = interfaceC5122Z;
        this.f15219u = context;
        this.f15212n = i8;
        this.f15220v = media;
        this.f15221w = category;
        this.f15222x = interfaceC5044e;
        this.f15215q = interfaceC5122Z2;
        this.f15216r = interfaceC5122Z3;
        this.f15218t = interfaceC5122Z4;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        switch (this.f15211m) {
            case 0:
                EpisodeItem episodeItem = (EpisodeItem) obj;
                AbstractC5444k.m9028h(episodeItem, "episode");
                String str = (String) this.f15213o.mo350c(episodeItem);
                InterfaceC5122Z interfaceC5122Z = this.f15214p;
                interfaceC5122Z.setValue(AbstractC1130L.m2243V((Set) interfaceC5122Z.getValue(), str));
                AbstractC7635F.m13243x((InterfaceC7631D) this.f15217s, null, null, new C4147f1(str, (Context) this.f15219u, this.f15212n, (Media) this.f15220v, (Category) this.f15221w, episodeItem, (InterfaceC5044e) this.f15222x, interfaceC5122Z, this.f15215q, this.f15216r, (InterfaceC5122Z) this.f15218t, null), 3);
                break;
            default:
                C0507o c0507o = (C0507o) obj;
                AbstractC5444k.m9028h(c0507o, "$this$LazyVerticalGrid");
                C5963W c5963w = new C5963W(7);
                List list = (List) this.f15217s;
                c0507o.m1269r(list.size(), new C5000n1(c5963w, 15, list), new C4108S(21, list, false), new C6928a(new C6382d0(list, (C10257p) this.f15218t, (InterfaceC5040a) this.f15219u, (String) this.f15220v, (String) this.f15221w, (C10257p) this.f15222x, this.f15212n, this.f15213o, this.f15214p, this.f15215q, this.f15216r), true, 699646206));
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C4121W0(List list, C10257p c10257p, InterfaceC5040a interfaceC5040a, String str, String str2, C10257p c10257p2, int i8, InterfaceC5042c interfaceC5042c, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3) {
        this.f15217s = list;
        this.f15218t = c10257p;
        this.f15219u = interfaceC5040a;
        this.f15220v = str;
        this.f15221w = str2;
        this.f15222x = c10257p2;
        this.f15212n = i8;
        this.f15213o = interfaceC5042c;
        this.f15214p = interfaceC5122Z;
        this.f15215q = interfaceC5122Z2;
        this.f15216r = interfaceC5122Z3;
    }
}
