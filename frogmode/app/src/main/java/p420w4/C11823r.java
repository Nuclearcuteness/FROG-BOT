package p420w4;

import android.net.Uri;
import com.anilili.data.model.StudioNode;
import java.util.Set;
import p039E4.AbstractC0802E;
import p039E4.C0799B;
import p039E4.C0812O;
import p041E6.C0900B;
import p100L4.C2880c2;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p202X4.C5664j;
import p266e7.AbstractC7049p;
import p322k7.C9528m0;
import p413v6.C11552e;
import p445z3.C12363D;

/* renamed from: w4.r */
/* loaded from: classes3.dex */
public final /* synthetic */ class C11823r implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f50091m;

    /* renamed from: n */
    public final /* synthetic */ C12363D f50092n;

    public /* synthetic */ C11823r(C12363D c12363d, int i8) {
        this.f50091m = i8;
        this.f50092n = c12363d;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        C12363D c12363d = this.f50092n;
        switch (this.f50091m) {
            case 0:
                C12363D.m19579p(c12363d, C5664j.m9465a(((Integer) obj).intValue(), null), null, 6);
                break;
            case 1:
                C0799B c0799b = (C0799B) obj;
                AbstractC5444k.m9028h(c0799b, "e");
                Set set = C5664j.f22576a;
                C12363D.m19579p(c12363d, C5664j.m9465a(c0799b.f2861a, null), null, 6);
                break;
            case 2:
                String str = (String) obj;
                if (str != null) {
                    Set set2 = C5664j.f22576a;
                    c12363d.m19593n(new C11552e(29), AbstractC5147m.m8427F("search?genre=", Uri.encode(str)));
                    break;
                } else {
                    AbstractC11802e0.m19023h(c12363d, "search");
                    break;
                }
            case 3:
                String str2 = (String) obj;
                AbstractC5444k.m9028h(str2, "downloadId");
                Set set3 = C5664j.f22576a;
                C12363D.m19579p(c12363d, C5664j.m9466b(str2), null, 6);
                break;
            case 4:
                StudioNode studioNode = (StudioNode) obj;
                AbstractC5444k.m9028h(studioNode, "studio");
                String name = studioNode.getName();
                if (studioNode.getId() > 0 && name != null && !AbstractC7049p.m12354c1(name)) {
                    Set set4 = C5664j.f22576a;
                    c12363d.m19593n(new C11826u(1), "search?studioId=" + studioNode.getId() + "&studioName=" + Uri.encode(name));
                    break;
                }
                break;
            case 5:
                int intValue = ((Integer) obj).intValue();
                C0812O c0812o = C0812O.f2913a;
                C0799B m1853i = C0812O.m1853i(intValue);
                if (m1853i == null) {
                    Set set5 = C5664j.f22576a;
                    C12363D.m19579p(c12363d, C5664j.m9467c(intValue, "auto", ((Boolean) ((C9528m0) C2880c2.f10319t.f40064m).getValue()).booleanValue() ? "dub" : "sub", "1"), null, 6);
                    break;
                } else {
                    Set set6 = C5664j.f22576a;
                    C12363D.m19579p(c12363d, C5664j.m9467c(intValue, m1853i.f2866f, m1853i.f2867g, AbstractC0802E.m1836b(m1853i.f2864d)), null, 6);
                    break;
                }
            case 6:
                C12363D.m19579p(c12363d, C5664j.m9465a(((Integer) obj).intValue(), null), null, 6);
                break;
            case 7:
                C12363D.m19579p(c12363d, C5664j.m9465a(((Integer) obj).intValue(), null), null, 6);
                break;
            case 8:
                C12363D.m19579p(c12363d, C5664j.m9465a(((Integer) obj).intValue(), null), null, 6);
                break;
            case 9:
                C12363D.m19579p(c12363d, C5664j.m9465a(((Integer) obj).intValue(), null), null, 6);
                break;
            case 10:
                C0799B c0799b2 = (C0799B) obj;
                AbstractC5444k.m9028h(c0799b2, "e");
                Set set7 = C5664j.f22576a;
                C12363D.m19579p(c12363d, C5664j.m9465a(c0799b2.f2861a, null), null, 6);
                break;
            default:
                String str3 = (String) obj;
                AbstractC5444k.m9028h(str3, "downloadId");
                Set set8 = C5664j.f22576a;
                C12363D.m19579p(c12363d, C5664j.m9466b(str3), null, 6);
                break;
        }
        return c0900b;
    }
}
